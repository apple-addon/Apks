package com.google.android.exoplayer2.util;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class NalUnitUtil {
    public static final float[] ASPECT_RATIO_IDC_VALUES = null;
    public static final int EXTENDED_SAR = 255;
    private static final int H264_NAL_UNIT_TYPE_SEI = 6;
    private static final int H264_NAL_UNIT_TYPE_SPS = 7;
    private static final int H265_NAL_UNIT_TYPE_PREFIX_SEI = 39;
    public static final byte[] NAL_START_CODE = null;
    private static final java.lang.String TAG = "NalUnitUtil";
    private static int[] scratchEscapePositions;
    private static final java.lang.Object scratchEscapePositionsLock = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class PpsData {
        public final boolean bottomFieldPicOrderInFramePresentFlag;
        public final int picParameterSetId;
        public final int seqParameterSetId;

        public PpsData(int r1, int r2, boolean r3) {
                r0 = this;
                r0.<init>()
                r0.picParameterSetId = r1
                r0.seqParameterSetId = r2
                r0.bottomFieldPicOrderInFramePresentFlag = r3
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class SpsData {
        public final int constraintsFlagsAndReservedZero2Bits;
        public final boolean deltaPicOrderAlwaysZeroFlag;
        public final boolean frameMbsOnlyFlag;
        public final int frameNumLength;
        public final int height;
        public final int levelIdc;
        public final int picOrderCntLsbLength;
        public final int picOrderCountType;
        public final float pixelWidthAspectRatio;
        public final int profileIdc;
        public final boolean separateColorPlaneFlag;
        public final int seqParameterSetId;
        public final int width;

        public SpsData(int r1, int r2, int r3, int r4, int r5, int r6, float r7, boolean r8, boolean r9, int r10, int r11, int r12, boolean r13) {
                r0 = this;
                r0.<init>()
                r0.profileIdc = r1
                r0.constraintsFlagsAndReservedZero2Bits = r2
                r0.levelIdc = r3
                r0.seqParameterSetId = r4
                r0.width = r5
                r0.height = r6
                r0.pixelWidthAspectRatio = r7
                r0.separateColorPlaneFlag = r8
                r0.frameMbsOnlyFlag = r9
                r0.frameNumLength = r10
                r0.picOrderCountType = r11
                r0.picOrderCntLsbLength = r12
                r0.deltaPicOrderAlwaysZeroFlag = r13
                return
        }
    }

    static {
            r0 = 4
            byte[] r0 = new byte[r0]
            r0 = {x0020: FILL_ARRAY_DATA , data: [0, 0, 0, 1} // fill-array
            com.google.android.exoplayer2.util.NalUnitUtil.NAL_START_CODE = r0
            r0 = 17
            float[] r0 = new float[r0]
            r0 = {x0026: FILL_ARRAY_DATA , data: [1065353216, 1065353216, 1066115817, 1063828015, 1069166220, 1067132618, 1074504425, 1072216623, 1077554828, 1075521226, 1070691421, 1068403619, 1073233424, 1070521954, 1068149419, 1069547520, 1073741824} // fill-array
            com.google.android.exoplayer2.util.NalUnitUtil.ASPECT_RATIO_IDC_VALUES = r0
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            com.google.android.exoplayer2.util.NalUnitUtil.scratchEscapePositionsLock = r0
            r0 = 10
            int[] r0 = new int[r0]
            com.google.android.exoplayer2.util.NalUnitUtil.scratchEscapePositions = r0
            return
    }

    private NalUnitUtil() {
            r0 = this;
            r0.<init>()
            return
    }

    public static void clearPrefixFlags(boolean[] r2) {
            r0 = 0
            r2[r0] = r0
            r1 = 1
            r2[r1] = r0
            r1 = 2
            r2[r1] = r0
            return
    }

    public static void discardToSps(java.nio.ByteBuffer r9) {
            int r0 = r9.position()
            r1 = 0
            r2 = r1
            r3 = r2
        L7:
            int r4 = r2 + 1
            if (r4 >= r0) goto L3b
            byte r5 = r9.get(r2)
            r5 = r5 & 255(0xff, float:3.57E-43)
            r6 = 3
            if (r3 != r6) goto L32
            r7 = 1
            if (r5 != r7) goto L36
            byte r7 = r9.get(r4)
            r7 = r7 & 31
            r8 = 7
            if (r7 != r8) goto L36
            java.nio.ByteBuffer r3 = r9.duplicate()
            int r2 = r2 - r6
            r3.position(r2)
            r3.limit(r0)
            r9.position(r1)
            r9.put(r3)
            return
        L32:
            if (r5 != 0) goto L36
            int r3 = r3 + 1
        L36:
            if (r5 == 0) goto L39
            r3 = r1
        L39:
            r2 = r4
            goto L7
        L3b:
            r9.clear()
            return
    }

    public static int findNalUnit(byte[] r8, int r9, int r10, boolean[] r11) {
            int r0 = r10 - r9
            r1 = 0
            r2 = 1
            if (r0 < 0) goto L8
            r3 = r2
            goto L9
        L8:
            r3 = r1
        L9:
            com.google.android.exoplayer2.util.Assertions.checkState(r3)
            if (r0 != 0) goto L10
            goto Lbc
        L10:
            r3 = 2
            if (r11 == 0) goto L41
            boolean r4 = r11[r1]
            if (r4 == 0) goto L1d
            clearPrefixFlags(r11)
            int r9 = r9 + (-3)
            return r9
        L1d:
            if (r0 <= r2) goto L2c
            boolean r4 = r11[r2]
            if (r4 == 0) goto L2c
            r4 = r8[r9]
            if (r4 != r2) goto L2c
            clearPrefixFlags(r11)
            int r9 = r9 - r3
            return r9
        L2c:
            if (r0 <= r3) goto L41
            boolean r4 = r11[r3]
            if (r4 == 0) goto L41
            r4 = r8[r9]
            if (r4 != 0) goto L41
            int r4 = r9 + 1
            r4 = r8[r4]
            if (r4 != r2) goto L41
            clearPrefixFlags(r11)
            int r9 = r9 - r2
            return r9
        L41:
            int r4 = r10 + (-1)
            int r9 = r9 + r3
        L44:
            if (r9 >= r4) goto L66
            r5 = r8[r9]
            r6 = r5 & 254(0xfe, float:3.56E-43)
            if (r6 == 0) goto L4d
            goto L63
        L4d:
            int r6 = r9 + (-2)
            r7 = r8[r6]
            if (r7 != 0) goto L61
            int r7 = r9 + (-1)
            r7 = r8[r7]
            if (r7 != 0) goto L61
            if (r5 != r2) goto L61
            if (r11 == 0) goto L60
            clearPrefixFlags(r11)
        L60:
            return r6
        L61:
            int r9 = r9 + (-2)
        L63:
            int r9 = r9 + 3
            goto L44
        L66:
            if (r11 == 0) goto Lbc
            if (r0 <= r3) goto L7e
            int r9 = r10 + (-3)
            r9 = r8[r9]
            if (r9 != 0) goto L7c
            int r9 = r10 + (-2)
            r9 = r8[r9]
            if (r9 != 0) goto L7c
            r9 = r8[r4]
            if (r9 != r2) goto L7c
        L7a:
            r9 = r2
            goto L98
        L7c:
            r9 = r1
            goto L98
        L7e:
            if (r0 != r3) goto L8f
            boolean r9 = r11[r3]
            if (r9 == 0) goto L7c
            int r9 = r10 + (-2)
            r9 = r8[r9]
            if (r9 != 0) goto L7c
            r9 = r8[r4]
            if (r9 != r2) goto L7c
            goto L7a
        L8f:
            boolean r9 = r11[r2]
            if (r9 == 0) goto L7c
            r9 = r8[r4]
            if (r9 != r2) goto L7c
            goto L7a
        L98:
            r11[r1] = r9
            if (r0 <= r2) goto Laa
            int r9 = r10 + (-2)
            r9 = r8[r9]
            if (r9 != 0) goto La8
            r9 = r8[r4]
            if (r9 != 0) goto La8
        La6:
            r9 = r2
            goto Lb3
        La8:
            r9 = r1
            goto Lb3
        Laa:
            boolean r9 = r11[r3]
            if (r9 == 0) goto La8
            r9 = r8[r4]
            if (r9 != 0) goto La8
            goto La6
        Lb3:
            r11[r2] = r9
            r8 = r8[r4]
            if (r8 != 0) goto Lba
            r1 = r2
        Lba:
            r11[r3] = r1
        Lbc:
            return r10
    }

    private static int findNextUnescapeIndex(byte[] r2, int r3, int r4) {
        L0:
            int r0 = r4 + (-2)
            if (r3 >= r0) goto L19
            r0 = r2[r3]
            if (r0 != 0) goto L16
            int r0 = r3 + 1
            r0 = r2[r0]
            if (r0 != 0) goto L16
            int r0 = r3 + 2
            r0 = r2[r0]
            r1 = 3
            if (r0 != r1) goto L16
            return r3
        L16:
            int r3 = r3 + 1
            goto L0
        L19:
            return r4
    }

    public static int getH265NalUnitType(byte[] r0, int r1) {
            int r1 = r1 + 3
            r0 = r0[r1]
            r0 = r0 & 126(0x7e, float:1.77E-43)
            int r0 = r0 >> 1
            return r0
    }

    public static int getNalUnitType(byte[] r0, int r1) {
            int r1 = r1 + 3
            r0 = r0[r1]
            r0 = r0 & 31
            return r0
    }

    public static boolean isNalUnitSei(java.lang.String r3, byte r4) {
            java.lang.String r0 = "video/avc"
            boolean r0 = r0.equals(r3)
            r1 = 1
            if (r0 == 0) goto Le
            r0 = r4 & 31
            r2 = 6
            if (r0 == r2) goto L1d
        Le:
            java.lang.String r0 = "video/hevc"
            boolean r3 = r0.equals(r3)
            if (r3 == 0) goto L1e
            r3 = r4 & 126(0x7e, float:1.77E-43)
            int r3 = r3 >> r1
            r4 = 39
            if (r3 != r4) goto L1e
        L1d:
            return r1
        L1e:
            r3 = 0
            return r3
    }

    public static com.google.android.exoplayer2.util.NalUnitUtil.PpsData parsePpsNalUnit(byte[] r1, int r2, int r3) {
            com.google.android.exoplayer2.util.ParsableNalUnitBitArray r0 = new com.google.android.exoplayer2.util.ParsableNalUnitBitArray
            r0.<init>(r1, r2, r3)
            r1 = 8
            r0.skipBits(r1)
            int r1 = r0.readUnsignedExpGolombCodedInt()
            int r2 = r0.readUnsignedExpGolombCodedInt()
            r0.skipBit()
            boolean r3 = r0.readBit()
            com.google.android.exoplayer2.util.NalUnitUtil$PpsData r0 = new com.google.android.exoplayer2.util.NalUnitUtil$PpsData
            r0.<init>(r1, r2, r3)
            return r0
    }

    public static com.google.android.exoplayer2.util.NalUnitUtil.SpsData parseSpsNalUnit(byte[] r21, int r22, int r23) {
            com.google.android.exoplayer2.util.ParsableNalUnitBitArray r0 = new com.google.android.exoplayer2.util.ParsableNalUnitBitArray
            r1 = r21
            r2 = r22
            r3 = r23
            r0.<init>(r1, r2, r3)
            r1 = 8
            r0.skipBits(r1)
            int r3 = r0.readBits(r1)
            int r4 = r0.readBits(r1)
            int r5 = r0.readBits(r1)
            int r6 = r0.readUnsignedExpGolombCodedInt()
            r2 = 100
            r7 = 3
            r9 = 1
            if (r3 == r2) goto L4e
            r2 = 110(0x6e, float:1.54E-43)
            if (r3 == r2) goto L4e
            r2 = 122(0x7a, float:1.71E-43)
            if (r3 == r2) goto L4e
            r2 = 244(0xf4, float:3.42E-43)
            if (r3 == r2) goto L4e
            r2 = 44
            if (r3 == r2) goto L4e
            r2 = 83
            if (r3 == r2) goto L4e
            r2 = 86
            if (r3 == r2) goto L4e
            r2 = 118(0x76, float:1.65E-43)
            if (r3 == r2) goto L4e
            r2 = 128(0x80, float:1.8E-43)
            if (r3 == r2) goto L4e
            r2 = 138(0x8a, float:1.93E-43)
            if (r3 != r2) goto L4b
            goto L4e
        L4b:
            r2 = r9
            r11 = 0
            goto L86
        L4e:
            int r2 = r0.readUnsignedExpGolombCodedInt()
            if (r2 != r7) goto L59
            boolean r11 = r0.readBit()
            goto L5a
        L59:
            r11 = 0
        L5a:
            r0.readUnsignedExpGolombCodedInt()
            r0.readUnsignedExpGolombCodedInt()
            r0.skipBit()
            boolean r12 = r0.readBit()
            if (r12 == 0) goto L86
            if (r2 == r7) goto L6d
            r12 = r1
            goto L6f
        L6d:
            r12 = 12
        L6f:
            r13 = 0
        L70:
            if (r13 >= r12) goto L86
            boolean r14 = r0.readBit()
            if (r14 == 0) goto L83
            r14 = 6
            if (r13 >= r14) goto L7e
            r14 = 16
            goto L80
        L7e:
            r14 = 64
        L80:
            skipScalingList(r0, r14)
        L83:
            int r13 = r13 + 1
            goto L70
        L86:
            int r12 = r0.readUnsignedExpGolombCodedInt()
            int r12 = r12 + 4
            int r13 = r0.readUnsignedExpGolombCodedInt()
            if (r13 != 0) goto La0
            int r14 = r0.readUnsignedExpGolombCodedInt()
            int r14 = r14 + 4
            r16 = r9
            r22 = r11
            r23 = 16
        L9e:
            r15 = 0
            goto Lce
        La0:
            if (r13 != r9) goto Lc6
            boolean r14 = r0.readBit()
            r0.readSignedExpGolombCodedInt()
            r0.readSignedExpGolombCodedInt()
            int r15 = r0.readUnsignedExpGolombCodedInt()
            r22 = r11
            long r10 = (long) r15
            r16 = r9
            r23 = 16
            r15 = 0
        Lb8:
            long r8 = (long) r15
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 >= 0) goto Lc3
            r0.readUnsignedExpGolombCodedInt()
            int r15 = r15 + 1
            goto Lb8
        Lc3:
            r15 = r14
            r14 = 0
            goto Lce
        Lc6:
            r16 = r9
            r22 = r11
            r23 = 16
            r14 = 0
            goto L9e
        Lce:
            r0.readUnsignedExpGolombCodedInt()
            r0.skipBit()
            int r8 = r0.readUnsignedExpGolombCodedInt()
            int r8 = r8 + 1
            int r9 = r0.readUnsignedExpGolombCodedInt()
            int r9 = r9 + 1
            boolean r11 = r0.readBit()
            int r10 = 2 - r11
            int r10 = r10 * r9
            if (r11 != 0) goto Lec
            r0.skipBit()
        Lec:
            r0.skipBit()
            int r8 = r8 * 16
            int r10 = r10 * 16
            boolean r9 = r0.readBit()
            if (r9 == 0) goto L12d
            int r9 = r0.readUnsignedExpGolombCodedInt()
            int r17 = r0.readUnsignedExpGolombCodedInt()
            int r18 = r0.readUnsignedExpGolombCodedInt()
            int r19 = r0.readUnsignedExpGolombCodedInt()
            if (r2 != 0) goto L10e
            int r2 = 2 - r11
            goto L122
        L10e:
            r20 = 2
            if (r2 != r7) goto L115
            r7 = r16
            goto L119
        L115:
            r7 = r16
            r16 = r20
        L119:
            if (r2 != r7) goto L11c
            goto L11e
        L11c:
            r20 = r7
        L11e:
            int r2 = 2 - r11
            int r2 = r2 * r20
        L122:
            int r9 = r9 + r17
            int r9 = r9 * r16
            int r8 = r8 - r9
            int r18 = r18 + r19
            int r18 = r18 * r2
            int r10 = r10 - r18
        L12d:
            r7 = r8
            r8 = r10
            boolean r2 = r0.readBit()
            r9 = 1065353216(0x3f800000, float:1.0)
            if (r2 == 0) goto L167
            boolean r2 = r0.readBit()
            if (r2 == 0) goto L167
            int r1 = r0.readBits(r1)
            r2 = 255(0xff, float:3.57E-43)
            if (r1 != r2) goto L158
            r2 = r23
            int r1 = r0.readBits(r2)
            int r0 = r0.readBits(r2)
            if (r1 == 0) goto L167
            if (r0 == 0) goto L167
            float r1 = (float) r1
            float r0 = (float) r0
            float r9 = r1 / r0
            goto L167
        L158:
            float[] r0 = com.google.android.exoplayer2.util.NalUnitUtil.ASPECT_RATIO_IDC_VALUES
            int r2 = r0.length
            if (r1 >= r2) goto L160
            r9 = r0[r1]
            goto L167
        L160:
            java.lang.String r0 = "Unexpected aspect_ratio_idc value: "
            java.lang.String r2 = "NalUnitUtil"
            J3.C1344j.g(r1, r0, r2)
        L167:
            com.google.android.exoplayer2.util.NalUnitUtil$SpsData r2 = new com.google.android.exoplayer2.util.NalUnitUtil$SpsData
            r10 = r22
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return r2
    }

    private static void skipScalingList(com.google.android.exoplayer2.util.ParsableNalUnitBitArray r3, int r4) {
            r0 = 8
            r1 = 0
            r2 = r1
            r1 = r0
        L5:
            if (r2 >= r4) goto L19
            if (r0 == 0) goto L12
            int r0 = r3.readSignedExpGolombCodedInt()
            int r0 = r0 + r1
            int r0 = r0 + 256
            int r0 = r0 % 256
        L12:
            if (r0 != 0) goto L15
            goto L16
        L15:
            r1 = r0
        L16:
            int r2 = r2 + 1
            goto L5
        L19:
            return
    }

    public static int unescapeStream(byte[] r8, int r9) {
            java.lang.Object r0 = com.google.android.exoplayer2.util.NalUnitUtil.scratchEscapePositionsLock
            monitor-enter(r0)
            r1 = 0
            r2 = r1
            r3 = r2
        L6:
            if (r2 >= r9) goto L29
            int r2 = findNextUnescapeIndex(r8, r2, r9)     // Catch: java.lang.Throwable -> L1d
            if (r2 >= r9) goto L6
            int[] r4 = com.google.android.exoplayer2.util.NalUnitUtil.scratchEscapePositions     // Catch: java.lang.Throwable -> L1d
            int r5 = r4.length     // Catch: java.lang.Throwable -> L1d
            if (r5 > r3) goto L1f
            int r5 = r4.length     // Catch: java.lang.Throwable -> L1d
            int r5 = r5 * 2
            int[] r4 = java.util.Arrays.copyOf(r4, r5)     // Catch: java.lang.Throwable -> L1d
            com.google.android.exoplayer2.util.NalUnitUtil.scratchEscapePositions = r4     // Catch: java.lang.Throwable -> L1d
            goto L1f
        L1d:
            r8 = move-exception
            goto L4d
        L1f:
            int[] r4 = com.google.android.exoplayer2.util.NalUnitUtil.scratchEscapePositions     // Catch: java.lang.Throwable -> L1d
            int r5 = r3 + 1
            r4[r3] = r2     // Catch: java.lang.Throwable -> L1d
            int r2 = r2 + 3
            r3 = r5
            goto L6
        L29:
            int r9 = r9 - r3
            r2 = r1
            r4 = r2
            r5 = r4
        L2d:
            if (r2 >= r3) goto L46
            int[] r6 = com.google.android.exoplayer2.util.NalUnitUtil.scratchEscapePositions     // Catch: java.lang.Throwable -> L1d
            r6 = r6[r2]     // Catch: java.lang.Throwable -> L1d
            int r6 = r6 - r5
            java.lang.System.arraycopy(r8, r5, r8, r4, r6)     // Catch: java.lang.Throwable -> L1d
            int r4 = r4 + r6
            int r7 = r4 + 1
            r8[r4] = r1     // Catch: java.lang.Throwable -> L1d
            int r4 = r4 + 2
            r8[r7] = r1     // Catch: java.lang.Throwable -> L1d
            int r6 = r6 + 3
            int r5 = r5 + r6
            int r2 = r2 + 1
            goto L2d
        L46:
            int r1 = r9 - r4
            java.lang.System.arraycopy(r8, r5, r8, r4, r1)     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1d
            return r9
        L4d:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1d
            throw r8
    }
}
