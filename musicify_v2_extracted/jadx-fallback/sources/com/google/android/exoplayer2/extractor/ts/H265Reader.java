package com.google.android.exoplayer2.extractor.ts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class H265Reader implements com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader {
    private static final int BLA_W_LP = 16;
    private static final int CRA_NUT = 21;
    private static final int PPS_NUT = 34;
    private static final int PREFIX_SEI_NUT = 39;
    private static final int RASL_R = 9;
    private static final int SPS_NUT = 33;
    private static final int SUFFIX_SEI_NUT = 40;
    private static final java.lang.String TAG = "H265Reader";
    private static final int VPS_NUT = 32;
    private java.lang.String formatId;
    private boolean hasOutputFormat;
    private com.google.android.exoplayer2.extractor.TrackOutput output;
    private long pesTimeUs;
    private final com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer pps;
    private final boolean[] prefixFlags;
    private final com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer prefixSei;
    private com.google.android.exoplayer2.extractor.ts.H265Reader.SampleReader sampleReader;
    private final com.google.android.exoplayer2.extractor.ts.SeiReader seiReader;
    private final com.google.android.exoplayer2.util.ParsableByteArray seiWrapper;
    private final com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer sps;
    private final com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer suffixSei;
    private long totalBytesWritten;
    private final com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer vps;

    /* JADX INFO: compiled from: MusicApp */
    public static final class SampleReader {
        private static final int FIRST_SLICE_FLAG_OFFSET = 2;
        private boolean isFirstParameterSet;
        private boolean isFirstSlice;
        private boolean lookingForFirstSliceFlag;
        private int nalUnitBytesRead;
        private boolean nalUnitHasKeyframeData;
        private long nalUnitStartPosition;
        private long nalUnitTimeUs;
        private final com.google.android.exoplayer2.extractor.TrackOutput output;
        private boolean readingSample;
        private boolean sampleIsKeyframe;
        private long samplePosition;
        private long sampleTimeUs;
        private boolean writingParameterSets;

        public SampleReader(com.google.android.exoplayer2.extractor.TrackOutput r1) {
                r0 = this;
                r0.<init>()
                r0.output = r1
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

        public void endNalUnit(long r3, int r5) {
                r2 = this;
                boolean r0 = r2.writingParameterSets
                if (r0 == 0) goto L10
                boolean r0 = r2.isFirstSlice
                if (r0 == 0) goto L10
                boolean r3 = r2.nalUnitHasKeyframeData
                r2.sampleIsKeyframe = r3
                r3 = 0
                r2.writingParameterSets = r3
                return
            L10:
                boolean r0 = r2.isFirstParameterSet
                if (r0 != 0) goto L1a
                boolean r0 = r2.isFirstSlice
                if (r0 == 0) goto L19
                goto L1a
            L19:
                return
            L1a:
                boolean r0 = r2.readingSample
                if (r0 == 0) goto L26
                long r0 = r2.nalUnitStartPosition
                long r3 = r3 - r0
                int r3 = (int) r3
                int r5 = r5 + r3
                r2.outputSample(r5)
            L26:
                long r3 = r2.nalUnitStartPosition
                r2.samplePosition = r3
                long r3 = r2.nalUnitTimeUs
                r2.sampleTimeUs = r3
                r3 = 1
                r2.readingSample = r3
                boolean r3 = r2.nalUnitHasKeyframeData
                r2.sampleIsKeyframe = r3
                return
        }

        public void readNalUnitData(byte[] r3, int r4, int r5) {
                r2 = this;
                boolean r0 = r2.lookingForFirstSliceFlag
                if (r0 == 0) goto L1e
                int r0 = r4 + 2
                int r1 = r2.nalUnitBytesRead
                int r0 = r0 - r1
                if (r0 >= r5) goto L1a
                r3 = r3[r0]
                r3 = r3 & 128(0x80, float:1.8E-43)
                r4 = 0
                if (r3 == 0) goto L14
                r3 = 1
                goto L15
            L14:
                r3 = r4
            L15:
                r2.isFirstSlice = r3
                r2.lookingForFirstSliceFlag = r4
                return
            L1a:
                int r5 = r5 - r4
                int r5 = r5 + r1
                r2.nalUnitBytesRead = r5
            L1e:
                return
        }

        public void reset() {
                r1 = this;
                r0 = 0
                r1.lookingForFirstSliceFlag = r0
                r1.isFirstSlice = r0
                r1.isFirstParameterSet = r0
                r1.readingSample = r0
                r1.writingParameterSets = r0
                return
        }

        public void startNalUnit(long r2, int r4, int r5, long r6) {
                r1 = this;
                r0 = 0
                r1.isFirstSlice = r0
                r1.isFirstParameterSet = r0
                r1.nalUnitTimeUs = r6
                r1.nalUnitBytesRead = r0
                r1.nalUnitStartPosition = r2
                r2 = 32
                r3 = 1
                if (r5 < r2) goto L28
                boolean r2 = r1.writingParameterSets
                if (r2 != 0) goto L1d
                boolean r2 = r1.readingSample
                if (r2 == 0) goto L1d
                r1.outputSample(r4)
                r1.readingSample = r0
            L1d:
                r2 = 34
                if (r5 > r2) goto L28
                boolean r2 = r1.writingParameterSets
                r2 = r2 ^ r3
                r1.isFirstParameterSet = r2
                r1.writingParameterSets = r3
            L28:
                r2 = 16
                if (r5 < r2) goto L32
                r2 = 21
                if (r5 > r2) goto L32
                r2 = r3
                goto L33
            L32:
                r2 = r0
            L33:
                r1.nalUnitHasKeyframeData = r2
                if (r2 != 0) goto L3b
                r2 = 9
                if (r5 > r2) goto L3c
            L3b:
                r0 = r3
            L3c:
                r1.lookingForFirstSliceFlag = r0
                return
        }
    }

    public H265Reader(com.google.android.exoplayer2.extractor.ts.SeiReader r3) {
            r2 = this;
            r2.<init>()
            r2.seiReader = r3
            r3 = 3
            boolean[] r3 = new boolean[r3]
            r2.prefixFlags = r3
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r3 = new com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer
            r0 = 32
            r1 = 128(0x80, float:1.8E-43)
            r3.<init>(r0, r1)
            r2.vps = r3
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r3 = new com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer
            r0 = 33
            r3.<init>(r0, r1)
            r2.sps = r3
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r3 = new com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer
            r0 = 34
            r3.<init>(r0, r1)
            r2.pps = r3
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r3 = new com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer
            r0 = 39
            r3.<init>(r0, r1)
            r2.prefixSei = r3
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r3 = new com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer
            r0 = 40
            r3.<init>(r0, r1)
            r2.suffixSei = r3
            com.google.android.exoplayer2.util.ParsableByteArray r3 = new com.google.android.exoplayer2.util.ParsableByteArray
            r3.<init>()
            r2.seiWrapper = r3
            return
    }

    private void endNalUnit(long r3, int r5, int r6, long r7) {
            r2 = this;
            boolean r0 = r2.hasOutputFormat
            if (r0 == 0) goto La
            com.google.android.exoplayer2.extractor.ts.H265Reader$SampleReader r0 = r2.sampleReader
            r0.endNalUnit(r3, r5)
            goto L45
        La:
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r3 = r2.vps
            r3.endNalUnit(r6)
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r3 = r2.sps
            r3.endNalUnit(r6)
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r3 = r2.pps
            r3.endNalUnit(r6)
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r3 = r2.vps
            boolean r3 = r3.isCompleted()
            if (r3 == 0) goto L45
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r3 = r2.sps
            boolean r3 = r3.isCompleted()
            if (r3 == 0) goto L45
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r3 = r2.pps
            boolean r3 = r3.isCompleted()
            if (r3 == 0) goto L45
            com.google.android.exoplayer2.extractor.TrackOutput r3 = r2.output
            java.lang.String r4 = r2.formatId
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r5 = r2.vps
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r0 = r2.sps
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r1 = r2.pps
            com.google.android.exoplayer2.Format r4 = parseMediaFormat(r4, r5, r0, r1)
            r3.format(r4)
            r3 = 1
            r2.hasOutputFormat = r3
        L45:
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r3 = r2.prefixSei
            boolean r3 = r3.endNalUnit(r6)
            r4 = 5
            if (r3 == 0) goto L6d
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r3 = r2.prefixSei
            byte[] r5 = r3.nalData
            int r3 = r3.nalLength
            int r3 = com.google.android.exoplayer2.util.NalUnitUtil.unescapeStream(r5, r3)
            com.google.android.exoplayer2.util.ParsableByteArray r5 = r2.seiWrapper
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r0 = r2.prefixSei
            byte[] r0 = r0.nalData
            r5.reset(r0, r3)
            com.google.android.exoplayer2.util.ParsableByteArray r3 = r2.seiWrapper
            r3.skipBytes(r4)
            com.google.android.exoplayer2.extractor.ts.SeiReader r3 = r2.seiReader
            com.google.android.exoplayer2.util.ParsableByteArray r5 = r2.seiWrapper
            r3.consume(r7, r5)
        L6d:
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r3 = r2.suffixSei
            boolean r3 = r3.endNalUnit(r6)
            if (r3 == 0) goto L94
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r3 = r2.suffixSei
            byte[] r5 = r3.nalData
            int r3 = r3.nalLength
            int r3 = com.google.android.exoplayer2.util.NalUnitUtil.unescapeStream(r5, r3)
            com.google.android.exoplayer2.util.ParsableByteArray r5 = r2.seiWrapper
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r6 = r2.suffixSei
            byte[] r6 = r6.nalData
            r5.reset(r6, r3)
            com.google.android.exoplayer2.util.ParsableByteArray r3 = r2.seiWrapper
            r3.skipBytes(r4)
            com.google.android.exoplayer2.extractor.ts.SeiReader r3 = r2.seiReader
            com.google.android.exoplayer2.util.ParsableByteArray r2 = r2.seiWrapper
            r3.consume(r7, r2)
        L94:
            return
    }

    private void nalUnitData(byte[] r2, int r3, int r4) {
            r1 = this;
            boolean r0 = r1.hasOutputFormat
            if (r0 == 0) goto La
            com.google.android.exoplayer2.extractor.ts.H265Reader$SampleReader r0 = r1.sampleReader
            r0.readNalUnitData(r2, r3, r4)
            goto L19
        La:
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r0 = r1.vps
            r0.appendToNalUnit(r2, r3, r4)
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r0 = r1.sps
            r0.appendToNalUnit(r2, r3, r4)
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r0 = r1.pps
            r0.appendToNalUnit(r2, r3, r4)
        L19:
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r0 = r1.prefixSei
            r0.appendToNalUnit(r2, r3, r4)
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r1 = r1.suffixSei
            r1.appendToNalUnit(r2, r3, r4)
            return
    }

    private static com.google.android.exoplayer2.Format parseMediaFormat(java.lang.String r21, com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r22, com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r23, com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r24) {
            r0 = r22
            r1 = r23
            r2 = r24
            int r3 = r0.nalLength
            int r4 = r1.nalLength
            int r4 = r4 + r3
            int r5 = r2.nalLength
            int r4 = r4 + r5
            byte[] r4 = new byte[r4]
            byte[] r5 = r0.nalData
            r6 = 0
            java.lang.System.arraycopy(r5, r6, r4, r6, r3)
            byte[] r3 = r1.nalData
            int r5 = r0.nalLength
            int r7 = r1.nalLength
            java.lang.System.arraycopy(r3, r6, r4, r5, r7)
            byte[] r3 = r2.nalData
            int r0 = r0.nalLength
            int r5 = r1.nalLength
            int r0 = r0 + r5
            int r2 = r2.nalLength
            java.lang.System.arraycopy(r3, r6, r4, r0, r2)
            com.google.android.exoplayer2.util.ParsableNalUnitBitArray r0 = new com.google.android.exoplayer2.util.ParsableNalUnitBitArray
            byte[] r2 = r1.nalData
            int r1 = r1.nalLength
            r0.<init>(r2, r6, r1)
            r1 = 44
            r0.skipBits(r1)
            r1 = 3
            int r2 = r0.readBits(r1)
            r0.skipBit()
            r3 = 88
            r0.skipBits(r3)
            r3 = 8
            r0.skipBits(r3)
            r5 = r6
            r7 = r5
        L4d:
            if (r5 >= r2) goto L62
            boolean r8 = r0.readBit()
            if (r8 == 0) goto L57
            int r7 = r7 + 89
        L57:
            boolean r8 = r0.readBit()
            if (r8 == 0) goto L5f
            int r7 = r7 + 8
        L5f:
            int r5 = r5 + 1
            goto L4d
        L62:
            r0.skipBits(r7)
            r5 = 2
            if (r2 <= 0) goto L6e
            int r7 = 8 - r2
            int r7 = r7 * r5
            r0.skipBits(r7)
        L6e:
            r0.readUnsignedExpGolombCodedInt()
            int r7 = r0.readUnsignedExpGolombCodedInt()
            if (r7 != r1) goto L7a
            r0.skipBit()
        L7a:
            int r1 = r0.readUnsignedExpGolombCodedInt()
            int r8 = r0.readUnsignedExpGolombCodedInt()
            boolean r9 = r0.readBit()
            if (r9 == 0) goto Laa
            int r9 = r0.readUnsignedExpGolombCodedInt()
            int r10 = r0.readUnsignedExpGolombCodedInt()
            int r11 = r0.readUnsignedExpGolombCodedInt()
            int r12 = r0.readUnsignedExpGolombCodedInt()
            r13 = 1
            if (r7 == r13) goto La0
            if (r7 != r5) goto L9e
            goto La0
        L9e:
            r14 = r13
            goto La1
        La0:
            r14 = r5
        La1:
            if (r7 != r13) goto La4
            r13 = r5
        La4:
            int r9 = r9 + r10
            int r9 = r9 * r14
            int r1 = r1 - r9
            int r11 = r11 + r12
            int r11 = r11 * r13
            int r8 = r8 - r11
        Laa:
            r14 = r1
            r15 = r8
            r0.readUnsignedExpGolombCodedInt()
            r0.readUnsignedExpGolombCodedInt()
            int r1 = r0.readUnsignedExpGolombCodedInt()
            boolean r7 = r0.readBit()
            if (r7 == 0) goto Lbe
            r7 = r6
            goto Lbf
        Lbe:
            r7 = r2
        Lbf:
            if (r7 > r2) goto Lcd
            r0.readUnsignedExpGolombCodedInt()
            r0.readUnsignedExpGolombCodedInt()
            r0.readUnsignedExpGolombCodedInt()
            int r7 = r7 + 1
            goto Lbf
        Lcd:
            r0.readUnsignedExpGolombCodedInt()
            r0.readUnsignedExpGolombCodedInt()
            r0.readUnsignedExpGolombCodedInt()
            r0.readUnsignedExpGolombCodedInt()
            r0.readUnsignedExpGolombCodedInt()
            r0.readUnsignedExpGolombCodedInt()
            boolean r2 = r0.readBit()
            if (r2 == 0) goto Lee
            boolean r2 = r0.readBit()
            if (r2 == 0) goto Lee
            skipScalingList(r0)
        Lee:
            r0.skipBits(r5)
            boolean r2 = r0.readBit()
            if (r2 == 0) goto L103
            r0.skipBits(r3)
            r0.readUnsignedExpGolombCodedInt()
            r0.readUnsignedExpGolombCodedInt()
            r0.skipBit()
        L103:
            skipShortTermRefPicSets(r0)
            boolean r2 = r0.readBit()
            if (r2 == 0) goto L11a
        L10c:
            int r2 = r0.readUnsignedExpGolombCodedInt()
            if (r6 >= r2) goto L11a
            int r2 = r1 + 5
            r0.skipBits(r2)
            int r6 = r6 + 1
            goto L10c
        L11a:
            r0.skipBits(r5)
            boolean r1 = r0.readBit()
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r1 == 0) goto L145
            boolean r1 = r0.readBit()
            if (r1 == 0) goto L145
            int r1 = r0.readBits(r3)
            r3 = 255(0xff, float:3.57E-43)
            if (r1 != r3) goto L148
            r1 = 16
            int r3 = r0.readBits(r1)
            int r0 = r0.readBits(r1)
            if (r3 == 0) goto L145
            if (r0 == 0) goto L145
            float r1 = (float) r3
            float r0 = (float) r0
            float r2 = r1 / r0
        L145:
            r19 = r2
            goto L158
        L148:
            float[] r0 = com.google.android.exoplayer2.util.NalUnitUtil.ASPECT_RATIO_IDC_VALUES
            int r3 = r0.length
            if (r1 >= r3) goto L150
            r2 = r0[r1]
            goto L145
        L150:
            java.lang.String r0 = "Unexpected aspect_ratio_idc value: "
            java.lang.String r3 = "H265Reader"
            J3.C1344j.g(r1, r0, r3)
            goto L145
        L158:
            java.util.List r17 = java.util.Collections.singletonList(r4)
            r18 = -1
            r20 = 0
            java.lang.String r10 = "video/hevc"
            r11 = 0
            r12 = -1
            r13 = -1
            r16 = -1082130432(0xffffffffbf800000, float:-1.0)
            r9 = r21
            com.google.android.exoplayer2.Format r0 = com.google.android.exoplayer2.Format.createVideoSampleFormat(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            return r0
    }

    private static void skipScalingList(com.google.android.exoplayer2.util.ParsableNalUnitBitArray r7) {
            r0 = 0
            r1 = r0
        L2:
            r2 = 4
            if (r1 >= r2) goto L36
            r3 = r0
        L6:
            r4 = 6
            if (r3 >= r4) goto L33
            boolean r4 = r7.readBit()
            r5 = 1
            if (r4 != 0) goto L14
            r7.readUnsignedExpGolombCodedInt()
            goto L2d
        L14:
            int r4 = r1 << 1
            int r4 = r4 + r2
            int r4 = r5 << r4
            r6 = 64
            int r4 = java.lang.Math.min(r6, r4)
            if (r1 <= r5) goto L24
            r7.readSignedExpGolombCodedInt()
        L24:
            r6 = r0
        L25:
            if (r6 >= r4) goto L2d
            r7.readSignedExpGolombCodedInt()
            int r6 = r6 + 1
            goto L25
        L2d:
            r4 = 3
            if (r1 != r4) goto L31
            r5 = r4
        L31:
            int r3 = r3 + r5
            goto L6
        L33:
            int r1 = r1 + 1
            goto L2
        L36:
            return
    }

    private static void skipShortTermRefPicSets(com.google.android.exoplayer2.util.ParsableNalUnitBitArray r8) {
            int r0 = r8.readUnsignedExpGolombCodedInt()
            r1 = 0
            r2 = r1
            r3 = r2
            r4 = r3
        L8:
            if (r2 >= r0) goto L4d
            if (r2 == 0) goto L10
            boolean r3 = r8.readBit()
        L10:
            if (r3 == 0) goto L27
            r8.skipBit()
            r8.readUnsignedExpGolombCodedInt()
            r5 = r1
        L19:
            if (r5 > r4) goto L4a
            boolean r6 = r8.readBit()
            if (r6 == 0) goto L24
            r8.skipBit()
        L24:
            int r5 = r5 + 1
            goto L19
        L27:
            int r4 = r8.readUnsignedExpGolombCodedInt()
            int r5 = r8.readUnsignedExpGolombCodedInt()
            int r6 = r4 + r5
            r7 = r1
        L32:
            if (r7 >= r4) goto L3d
            r8.readUnsignedExpGolombCodedInt()
            r8.skipBit()
            int r7 = r7 + 1
            goto L32
        L3d:
            r4 = r1
        L3e:
            if (r4 >= r5) goto L49
            r8.readUnsignedExpGolombCodedInt()
            r8.skipBit()
            int r4 = r4 + 1
            goto L3e
        L49:
            r4 = r6
        L4a:
            int r2 = r2 + 1
            goto L8
        L4d:
            return
    }

    private void startNalUnit(long r9, int r11, int r12, long r13) {
            r8 = this;
            boolean r0 = r8.hasOutputFormat
            if (r0 == 0) goto Le
            com.google.android.exoplayer2.extractor.ts.H265Reader$SampleReader r1 = r8.sampleReader
            r2 = r9
            r4 = r11
            r5 = r12
            r6 = r13
            r1.startNalUnit(r2, r4, r5, r6)
            goto L1e
        Le:
            r5 = r12
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r9 = r8.vps
            r9.startNalUnit(r5)
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r9 = r8.sps
            r9.startNalUnit(r5)
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r9 = r8.pps
            r9.startNalUnit(r5)
        L1e:
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r9 = r8.prefixSei
            r9.startNalUnit(r5)
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r8 = r8.suffixSei
            r8.startNalUnit(r5)
            return
    }

    @Override // com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader
    public void consume(com.google.android.exoplayer2.util.ParsableByteArray r14) {
            r13 = this;
        L0:
            int r1 = r14.bytesLeft()
            if (r1 <= 0) goto L5a
            int r1 = r14.getPosition()
            int r7 = r14.limit()
            byte[] r8 = r14.data
            long r2 = r13.totalBytesWritten
            int r4 = r14.bytesLeft()
            long r4 = (long) r4
            long r2 = r2 + r4
            r13.totalBytesWritten = r2
            com.google.android.exoplayer2.extractor.TrackOutput r2 = r13.output
            int r3 = r14.bytesLeft()
            r2.sampleData(r14, r3)
        L23:
            if (r1 >= r7) goto L0
            boolean[] r2 = r13.prefixFlags
            int r9 = com.google.android.exoplayer2.util.NalUnitUtil.findNalUnit(r8, r1, r7, r2)
            if (r9 != r7) goto L31
            r13.nalUnitData(r8, r1, r7)
            return
        L31:
            int r10 = com.google.android.exoplayer2.util.NalUnitUtil.getH265NalUnitType(r8, r9)
            int r2 = r9 - r1
            if (r2 <= 0) goto L3c
            r13.nalUnitData(r8, r1, r9)
        L3c:
            int r3 = r7 - r9
            long r4 = r13.totalBytesWritten
            long r11 = (long) r3
            long r4 = r4 - r11
            if (r2 >= 0) goto L47
            int r1 = -r2
        L45:
            r11 = r4
            goto L49
        L47:
            r1 = 0
            goto L45
        L49:
            long r5 = r13.pesTimeUs
            r0 = r13
            r4 = r1
            r1 = r11
            r0.endNalUnit(r1, r3, r4, r5)
            long r5 = r13.pesTimeUs
            r4 = r10
            r0.startNalUnit(r1, r3, r4, r5)
            int r1 = r9 + 3
            goto L23
        L5a:
            return
    }

    @Override // com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader
    public void createTracks(com.google.android.exoplayer2.extractor.ExtractorOutput r3, com.google.android.exoplayer2.extractor.ts.TsPayloadReader.TrackIdGenerator r4) {
            r2 = this;
            r4.generateNewId()
            java.lang.String r0 = r4.getFormatId()
            r2.formatId = r0
            int r0 = r4.getTrackId()
            r1 = 2
            com.google.android.exoplayer2.extractor.TrackOutput r0 = r3.track(r0, r1)
            r2.output = r0
            com.google.android.exoplayer2.extractor.ts.H265Reader$SampleReader r1 = new com.google.android.exoplayer2.extractor.ts.H265Reader$SampleReader
            r1.<init>(r0)
            r2.sampleReader = r1
            com.google.android.exoplayer2.extractor.ts.SeiReader r2 = r2.seiReader
            r2.createTracks(r3, r4)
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
            return
    }

    @Override // com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader
    public void seek() {
            r2 = this;
            boolean[] r0 = r2.prefixFlags
            com.google.android.exoplayer2.util.NalUnitUtil.clearPrefixFlags(r0)
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r0 = r2.vps
            r0.reset()
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r0 = r2.sps
            r0.reset()
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r0 = r2.pps
            r0.reset()
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r0 = r2.prefixSei
            r0.reset()
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r0 = r2.suffixSei
            r0.reset()
            com.google.android.exoplayer2.extractor.ts.H265Reader$SampleReader r0 = r2.sampleReader
            r0.reset()
            r0 = 0
            r2.totalBytesWritten = r0
            return
    }
}
