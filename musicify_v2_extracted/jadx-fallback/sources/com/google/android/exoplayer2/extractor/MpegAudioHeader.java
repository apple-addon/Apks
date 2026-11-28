package com.google.android.exoplayer2.extractor;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class MpegAudioHeader {
    private static final int[] BITRATE_V1_L1 = null;
    private static final int[] BITRATE_V1_L2 = null;
    private static final int[] BITRATE_V1_L3 = null;
    private static final int[] BITRATE_V2 = null;
    private static final int[] BITRATE_V2_L1 = null;
    public static final int MAX_FRAME_SIZE_BYTES = 4096;
    private static final java.lang.String[] MIME_TYPE_BY_LAYER = null;
    private static final int SAMPLES_PER_FRAME_L1 = 384;
    private static final int SAMPLES_PER_FRAME_L2 = 1152;
    private static final int SAMPLES_PER_FRAME_L3_V1 = 1152;
    private static final int SAMPLES_PER_FRAME_L3_V2 = 576;
    private static final int[] SAMPLING_RATE_V1 = null;
    public int bitrate;
    public int channels;
    public int frameSize;
    public java.lang.String mimeType;
    public int sampleRate;
    public int samplesPerFrame;
    public int version;

    static {
            java.lang.String r0 = "audio/mpeg-L2"
            java.lang.String r1 = "audio/mpeg"
            java.lang.String r2 = "audio/mpeg-L1"
            java.lang.String[] r0 = new java.lang.String[]{r2, r0, r1}
            com.google.android.exoplayer2.extractor.MpegAudioHeader.MIME_TYPE_BY_LAYER = r0
            r0 = 48000(0xbb80, float:6.7262E-41)
            r1 = 32000(0x7d00, float:4.4842E-41)
            r2 = 44100(0xac44, float:6.1797E-41)
            int[] r0 = new int[]{r2, r0, r1}
            com.google.android.exoplayer2.extractor.MpegAudioHeader.SAMPLING_RATE_V1 = r0
            r0 = 14
            int[] r1 = new int[r0]
            r1 = {x0040: FILL_ARRAY_DATA , data: [32000, 64000, 96000, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000} // fill-array
            com.google.android.exoplayer2.extractor.MpegAudioHeader.BITRATE_V1_L1 = r1
            int[] r1 = new int[r0]
            r1 = {x0060: FILL_ARRAY_DATA , data: [32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000} // fill-array
            com.google.android.exoplayer2.extractor.MpegAudioHeader.BITRATE_V2_L1 = r1
            int[] r1 = new int[r0]
            r1 = {x0080: FILL_ARRAY_DATA , data: [32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000} // fill-array
            com.google.android.exoplayer2.extractor.MpegAudioHeader.BITRATE_V1_L2 = r1
            int[] r1 = new int[r0]
            r1 = {x00a0: FILL_ARRAY_DATA , data: [32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000} // fill-array
            com.google.android.exoplayer2.extractor.MpegAudioHeader.BITRATE_V1_L3 = r1
            int[] r0 = new int[r0]
            r0 = {x00c0: FILL_ARRAY_DATA , data: [8000, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000} // fill-array
            com.google.android.exoplayer2.extractor.MpegAudioHeader.BITRATE_V2 = r0
            return
    }

    public MpegAudioHeader() {
            r0 = this;
            r0.<init>()
            return
    }

    public static int getFrameSampleCount(int r6) {
            boolean r0 = isMagicPresent(r6)
            r1 = -1
            if (r0 != 0) goto L8
            return r1
        L8:
            int r0 = r6 >>> 19
            r2 = 3
            r0 = r0 & r2
            r3 = 1
            if (r0 != r3) goto L10
            return r1
        L10:
            int r3 = r6 >>> 17
            r3 = r3 & r2
            if (r3 != 0) goto L16
            return r1
        L16:
            int r4 = r6 >>> 12
            r5 = 15
            r4 = r4 & r5
            int r6 = r6 >>> 10
            r6 = r6 & r2
            if (r4 == 0) goto L2a
            if (r4 == r5) goto L2a
            if (r6 != r2) goto L25
            goto L2a
        L25:
            int r6 = getFrameSizeInSamples(r0, r3)
            return r6
        L2a:
            return r1
    }

    public static int getFrameSize(int r7) {
            boolean r0 = isMagicPresent(r7)
            r1 = -1
            if (r0 != 0) goto L8
            return r1
        L8:
            int r0 = r7 >>> 19
            r2 = 3
            r0 = r0 & r2
            r3 = 1
            if (r0 != r3) goto L10
            return r1
        L10:
            int r4 = r7 >>> 17
            r4 = r4 & r2
            if (r4 != 0) goto L16
            return r1
        L16:
            int r5 = r7 >>> 12
            r6 = 15
            r5 = r5 & r6
            if (r5 == 0) goto L74
            if (r5 != r6) goto L20
            goto L74
        L20:
            int r6 = r7 >>> 10
            r6 = r6 & r2
            if (r6 != r2) goto L26
            return r1
        L26:
            int[] r1 = com.google.android.exoplayer2.extractor.MpegAudioHeader.SAMPLING_RATE_V1
            r1 = r1[r6]
            r6 = 2
            if (r0 != r6) goto L30
            int r1 = r1 / 2
            goto L34
        L30:
            if (r0 != 0) goto L34
            int r1 = r1 / 4
        L34:
            int r7 = r7 >>> 9
            r7 = r7 & r3
            if (r4 != r2) goto L4d
            if (r0 != r2) goto L41
            int[] r0 = com.google.android.exoplayer2.extractor.MpegAudioHeader.BITRATE_V1_L1
            int r5 = r5 - r3
            r0 = r0[r5]
            goto L46
        L41:
            int[] r0 = com.google.android.exoplayer2.extractor.MpegAudioHeader.BITRATE_V2_L1
            int r5 = r5 - r3
            r0 = r0[r5]
        L46:
            int r0 = r0 * 12
            int r0 = r0 / r1
            int r0 = r0 + r7
            int r0 = r0 * 4
            return r0
        L4d:
            if (r0 != r2) goto L5d
            if (r4 != r6) goto L57
            int[] r6 = com.google.android.exoplayer2.extractor.MpegAudioHeader.BITRATE_V1_L2
            int r5 = r5 - r3
            r5 = r6[r5]
            goto L62
        L57:
            int[] r6 = com.google.android.exoplayer2.extractor.MpegAudioHeader.BITRATE_V1_L3
            int r5 = r5 - r3
            r5 = r6[r5]
            goto L62
        L5d:
            int[] r6 = com.google.android.exoplayer2.extractor.MpegAudioHeader.BITRATE_V2
            int r5 = r5 - r3
            r5 = r6[r5]
        L62:
            r6 = 144(0x90, float:2.02E-43)
            if (r0 != r2) goto L6b
            int r7 = J3.F.a(r5, r6, r1, r7)
            return r7
        L6b:
            if (r4 != r3) goto L6f
            r6 = 72
        L6f:
            int r7 = J3.F.a(r6, r5, r1, r7)
            return r7
        L74:
            return r1
    }

    private static int getFrameSizeInSamples(int r3, int r4) {
            r0 = 1
            r1 = 1152(0x480, float:1.614E-42)
            r2 = 3
            if (r4 == r0) goto L15
            r3 = 2
            if (r4 == r3) goto L14
            if (r4 != r2) goto Le
            r3 = 384(0x180, float:5.38E-43)
            return r3
        Le:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            r3.<init>()
            throw r3
        L14:
            return r1
        L15:
            if (r3 != r2) goto L18
            return r1
        L18:
            r3 = 576(0x240, float:8.07E-43)
            return r3
    }

    private static boolean isMagicPresent(int r1) {
            r0 = -2097152(0xffffffffffe00000, float:NaN)
            r1 = r1 & r0
            if (r1 != r0) goto L7
            r1 = 1
            return r1
        L7:
            r1 = 0
            return r1
    }

    public static boolean populateHeader(int r11, com.google.android.exoplayer2.extractor.MpegAudioHeader r12) {
            boolean r0 = isMagicPresent(r11)
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            int r0 = r11 >>> 19
            r2 = 3
            r4 = r0 & 3
            r0 = 1
            if (r4 != r0) goto L11
            return r1
        L11:
            int r3 = r11 >>> 17
            r3 = r3 & r2
            if (r3 != 0) goto L17
            return r1
        L17:
            int r5 = r11 >>> 12
            r6 = 15
            r5 = r5 & r6
            if (r5 == 0) goto L94
            if (r5 != r6) goto L22
            goto L94
        L22:
            int r6 = r11 >>> 10
            r6 = r6 & r2
            if (r6 != r2) goto L28
            return r1
        L28:
            int[] r1 = com.google.android.exoplayer2.extractor.MpegAudioHeader.SAMPLING_RATE_V1
            r1 = r1[r6]
            r6 = 2
            if (r4 != r6) goto L33
            int r1 = r1 / 2
        L31:
            r7 = r1
            goto L38
        L33:
            if (r4 != 0) goto L31
            int r1 = r1 / 4
            goto L31
        L38:
            int r1 = r11 >>> 9
            r1 = r1 & r0
            int r10 = getFrameSizeInSamples(r4, r3)
            if (r3 != r2) goto L56
            if (r4 != r2) goto L49
            int[] r8 = com.google.android.exoplayer2.extractor.MpegAudioHeader.BITRATE_V1_L1
            int r5 = r5 - r0
            r5 = r8[r5]
            goto L4e
        L49:
            int[] r8 = com.google.android.exoplayer2.extractor.MpegAudioHeader.BITRATE_V2_L1
            int r5 = r5 - r0
            r5 = r8[r5]
        L4e:
            int r8 = r5 * 12
            int r8 = r8 / r7
            int r8 = r8 + r1
            int r8 = r8 * 4
        L54:
            r9 = r5
            goto L7d
        L56:
            if (r4 != r2) goto L6c
            if (r3 != r6) goto L60
            int[] r8 = com.google.android.exoplayer2.extractor.MpegAudioHeader.BITRATE_V1_L2
            int r5 = r5 - r0
            r5 = r8[r5]
            goto L65
        L60:
            int[] r8 = com.google.android.exoplayer2.extractor.MpegAudioHeader.BITRATE_V1_L3
            int r5 = r5 - r0
            r5 = r8[r5]
        L65:
            r8 = 144(0x90, float:2.02E-43)
            int r8 = J3.F.a(r5, r8, r7, r1)
            goto L54
        L6c:
            int[] r8 = com.google.android.exoplayer2.extractor.MpegAudioHeader.BITRATE_V2
            int r5 = r5 - r0
            r5 = r8[r5]
            if (r3 != r0) goto L76
            r8 = 72
            goto L78
        L76:
            r8 = 144(0x90, float:2.02E-43)
        L78:
            int r8 = J3.F.a(r8, r5, r7, r1)
            goto L54
        L7d:
            java.lang.String[] r1 = com.google.android.exoplayer2.extractor.MpegAudioHeader.MIME_TYPE_BY_LAYER
            int r3 = 3 - r3
            r5 = r1[r3]
            int r11 = r11 >> 6
            r11 = r11 & r2
            if (r11 != r2) goto L8c
            r6 = r8
            r8 = r0
        L8a:
            r3 = r12
            goto L90
        L8c:
            r3 = r8
            r8 = r6
            r6 = r3
            goto L8a
        L90:
            r3.setValues(r4, r5, r6, r7, r8, r9, r10)
            return r0
        L94:
            return r1
    }

    private void setValues(int r1, java.lang.String r2, int r3, int r4, int r5, int r6, int r7) {
            r0 = this;
            r0.version = r1
            r0.mimeType = r2
            r0.frameSize = r3
            r0.sampleRate = r4
            r0.channels = r5
            r0.bitrate = r6
            r0.samplesPerFrame = r7
            return
    }
}
