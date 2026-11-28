package com.google.android.exoplayer2.audio;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Ac3Util {
    private static final int AC3_SYNCFRAME_AUDIO_SAMPLE_COUNT = 1536;
    private static final int AUDIO_SAMPLES_PER_AUDIO_BLOCK = 256;
    private static final int[] BITRATE_BY_HALF_FRMSIZECOD = null;
    private static final int[] BLOCKS_PER_SYNCFRAME_BY_NUMBLKSCOD = null;
    private static final int[] CHANNEL_COUNT_BY_ACMOD = null;
    private static final int[] SAMPLE_RATE_BY_FSCOD = null;
    private static final int[] SAMPLE_RATE_BY_FSCOD2 = null;
    private static final int[] SYNCFRAME_SIZE_WORDS_BY_HALF_FRMSIZECOD_44_1 = null;
    public static final int TRUEHD_RECHUNK_SAMPLE_COUNT = 16;
    public static final int TRUEHD_SYNCFRAME_PREFIX_LENGTH = 10;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.audio.Ac3Util$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class AnonymousClass1 {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class SyncFrameInfo {
        public static final int STREAM_TYPE_TYPE0 = 0;
        public static final int STREAM_TYPE_TYPE1 = 1;
        public static final int STREAM_TYPE_TYPE2 = 2;
        public static final int STREAM_TYPE_UNDEFINED = -1;
        public final int channelCount;
        public final int frameSize;
        public final java.lang.String mimeType;
        public final int sampleCount;
        public final int sampleRate;
        public final int streamType;

        /* JADX INFO: compiled from: MusicApp */
        @java.lang.annotation.Documented
        @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
        public @interface StreamType {
        }

        private SyncFrameInfo(java.lang.String r1, int r2, int r3, int r4, int r5, int r6) {
                r0 = this;
                r0.<init>()
                r0.mimeType = r1
                r0.streamType = r2
                r0.channelCount = r3
                r0.sampleRate = r4
                r0.frameSize = r5
                r0.sampleCount = r6
                return
        }

        public /* synthetic */ SyncFrameInfo(java.lang.String r1, int r2, int r3, int r4, int r5, int r6, com.google.android.exoplayer2.audio.Ac3Util.AnonymousClass1 r7) {
                r0 = this;
                r0.<init>(r1, r2, r3, r4, r5, r6)
                return
        }
    }

    static {
            r0 = 3
            r1 = 6
            r2 = 1
            r3 = 2
            int[] r0 = new int[]{r2, r3, r0, r1}
            com.google.android.exoplayer2.audio.Ac3Util.BLOCKS_PER_SYNCFRAME_BY_NUMBLKSCOD = r0
            r0 = 44100(0xac44, float:6.1797E-41)
            r1 = 32000(0x7d00, float:4.4842E-41)
            r2 = 48000(0xbb80, float:6.7262E-41)
            int[] r0 = new int[]{r2, r0, r1}
            com.google.android.exoplayer2.audio.Ac3Util.SAMPLE_RATE_BY_FSCOD = r0
            r0 = 22050(0x5622, float:3.0899E-41)
            r1 = 16000(0x3e80, float:2.2421E-41)
            r2 = 24000(0x5dc0, float:3.3631E-41)
            int[] r0 = new int[]{r2, r0, r1}
            com.google.android.exoplayer2.audio.Ac3Util.SAMPLE_RATE_BY_FSCOD2 = r0
            r0 = 8
            int[] r0 = new int[r0]
            r0 = {x003e: FILL_ARRAY_DATA , data: [2, 1, 2, 3, 3, 4, 4, 5} // fill-array
            com.google.android.exoplayer2.audio.Ac3Util.CHANNEL_COUNT_BY_ACMOD = r0
            r0 = 19
            int[] r1 = new int[r0]
            r1 = {x0052: FILL_ARRAY_DATA , data: [32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320, 384, 448, 512, 576, 640} // fill-array
            com.google.android.exoplayer2.audio.Ac3Util.BITRATE_BY_HALF_FRMSIZECOD = r1
            int[] r0 = new int[r0]
            r0 = {x007c: FILL_ARRAY_DATA , data: [69, 87, 104, 121, 139, 174, 208, 243, 278, 348, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393} // fill-array
            com.google.android.exoplayer2.audio.Ac3Util.SYNCFRAME_SIZE_WORDS_BY_HALF_FRMSIZECOD_44_1 = r0
            return
    }

    private Ac3Util() {
            r0 = this;
            r0.<init>()
            return
    }

    public static int findTrueHdSyncframeOffset(java.nio.ByteBuffer r5) {
            int r0 = r5.position()
            int r1 = r5.limit()
            int r1 = r1 + (-10)
            r2 = r0
        Lb:
            if (r2 > r1) goto L21
            int r3 = r2 + 4
            int r3 = r5.getInt(r3)
            r4 = -16777217(0xfffffffffeffffff, float:-1.7014117E38)
            r3 = r3 & r4
            r4 = -1167101192(0xffffffffba6f72f8, float:-9.134258E-4)
            if (r3 != r4) goto L1e
            int r2 = r2 - r0
            return r2
        L1e:
            int r2 = r2 + 1
            goto Lb
        L21:
            r5 = -1
            return r5
    }

    private static int getAc3SyncframeSize(int r4, int r5) {
            int r0 = r5 / 2
            if (r4 < 0) goto L2e
            int[] r1 = com.google.android.exoplayer2.audio.Ac3Util.SAMPLE_RATE_BY_FSCOD
            int r2 = r1.length
            if (r4 >= r2) goto L2e
            if (r5 < 0) goto L2e
            int[] r2 = com.google.android.exoplayer2.audio.Ac3Util.SYNCFRAME_SIZE_WORDS_BY_HALF_FRMSIZECOD_44_1
            int r3 = r2.length
            if (r0 < r3) goto L11
            goto L2e
        L11:
            r4 = r1[r4]
            r1 = 44100(0xac44, float:6.1797E-41)
            if (r4 != r1) goto L20
            r4 = r2[r0]
            int r5 = r5 % 2
            int r5 = r5 + r4
            int r5 = r5 * 2
            return r5
        L20:
            int[] r5 = com.google.android.exoplayer2.audio.Ac3Util.BITRATE_BY_HALF_FRMSIZECOD
            r5 = r5[r0]
            r0 = 32000(0x7d00, float:4.4842E-41)
            if (r4 != r0) goto L2b
            int r5 = r5 * 6
            return r5
        L2b:
            int r5 = r5 * 4
            return r5
        L2e:
            r4 = -1
            return r4
    }

    public static com.google.android.exoplayer2.Format parseAc3AnnexFFormat(com.google.android.exoplayer2.util.ParsableByteArray r13, java.lang.String r14, java.lang.String r15, com.google.android.exoplayer2.drm.DrmInitData r16) {
            int r0 = r13.readUnsignedByte()
            r0 = r0 & 192(0xc0, float:2.69E-43)
            int r0 = r0 >> 6
            int[] r1 = com.google.android.exoplayer2.audio.Ac3Util.SAMPLE_RATE_BY_FSCOD
            r8 = r1[r0]
            int r13 = r13.readUnsignedByte()
            int[] r0 = com.google.android.exoplayer2.audio.Ac3Util.CHANNEL_COUNT_BY_ACMOD
            r1 = r13 & 56
            int r1 = r1 >> 3
            r0 = r0[r1]
            r13 = r13 & 4
            if (r13 == 0) goto L1e
            int r0 = r0 + 1
        L1e:
            r7 = r0
            r9 = 0
            r11 = 0
            java.lang.String r3 = "audio/ac3"
            r4 = 0
            r5 = -1
            r6 = -1
            r2 = r14
            r12 = r15
            r10 = r16
            com.google.android.exoplayer2.Format r13 = com.google.android.exoplayer2.Format.createAudioSampleFormat(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return r13
    }

    public static int parseAc3SyncframeAudioSampleCount(java.nio.ByteBuffer r3) {
            int r0 = r3.position()
            int r0 = r0 + 5
            byte r0 = r3.get(r0)
            r0 = r0 & 248(0xf8, float:3.48E-43)
            r1 = 3
            int r0 = r0 >> r1
            r2 = 10
            if (r0 <= r2) goto L38
            int r0 = r3.position()
            int r0 = r0 + 4
            byte r0 = r3.get(r0)
            r0 = r0 & 192(0xc0, float:2.69E-43)
            int r0 = r0 >> 6
            if (r0 != r1) goto L23
            goto L31
        L23:
            int r0 = r3.position()
            int r0 = r0 + 4
            byte r3 = r3.get(r0)
            r3 = r3 & 48
            int r1 = r3 >> 4
        L31:
            int[] r3 = com.google.android.exoplayer2.audio.Ac3Util.BLOCKS_PER_SYNCFRAME_BY_NUMBLKSCOD
            r3 = r3[r1]
            int r3 = r3 * 256
            return r3
        L38:
            r3 = 1536(0x600, float:2.152E-42)
            return r3
    }

    public static com.google.android.exoplayer2.audio.Ac3Util.SyncFrameInfo parseAc3SyncframeInfo(com.google.android.exoplayer2.util.ParsableBitArray r27) {
            r0 = r27
            int r1 = r0.getPosition()
            r2 = 40
            r0.skipBits(r2)
            r2 = 5
            int r3 = r0.readBits(r2)
            r5 = 1
            r6 = 10
            if (r3 <= r6) goto L17
            r3 = r5
            goto L18
        L17:
            r3 = 0
        L18:
            r0.setPosition(r1)
            r1 = -1
            r7 = 8
            r9 = 3
            r10 = 2
            if (r3 == 0) goto L21c
            r3 = 16
            r0.skipBits(r3)
            int r11 = r0.readBits(r10)
            if (r11 == 0) goto L36
            if (r11 == r5) goto L34
            if (r11 == r10) goto L32
            goto L37
        L32:
            r1 = r10
            goto L37
        L34:
            r1 = r5
            goto L37
        L36:
            r1 = 0
        L37:
            r0.skipBits(r9)
            r11 = 11
            int r11 = r0.readBits(r11)
            int r11 = r11 + r5
            int r11 = r11 * r10
            int r12 = r0.readBits(r10)
            if (r12 != r9) goto L54
            int[] r13 = com.google.android.exoplayer2.audio.Ac3Util.SAMPLE_RATE_BY_FSCOD2
            int r14 = r0.readBits(r10)
            r13 = r13[r14]
            r15 = r13
            r14 = 6
            r13 = r9
            goto L60
        L54:
            int r13 = r0.readBits(r10)
            int[] r14 = com.google.android.exoplayer2.audio.Ac3Util.BLOCKS_PER_SYNCFRAME_BY_NUMBLKSCOD
            r14 = r14[r13]
            int[] r15 = com.google.android.exoplayer2.audio.Ac3Util.SAMPLE_RATE_BY_FSCOD
            r15 = r15[r12]
        L60:
            int r4 = r14 * 256
            int r8 = r0.readBits(r9)
            boolean r17 = r0.readBit()
            int[] r18 = com.google.android.exoplayer2.audio.Ac3Util.CHANNEL_COUNT_BY_ACMOD
            r18 = r18[r8]
            int r18 = r18 + r17
            r0.skipBits(r6)
            boolean r6 = r0.readBit()
            if (r6 == 0) goto L7c
            r0.skipBits(r7)
        L7c:
            if (r8 != 0) goto L8a
            r0.skipBits(r2)
            boolean r6 = r0.readBit()
            if (r6 == 0) goto L8a
            r0.skipBits(r7)
        L8a:
            if (r1 != r5) goto L95
            boolean r6 = r0.readBit()
            if (r6 == 0) goto L95
            r0.skipBits(r3)
        L95:
            boolean r3 = r0.readBit()
            r6 = 4
            if (r3 == 0) goto L1b2
            if (r8 <= r10) goto La1
            r0.skipBits(r10)
        La1:
            r3 = r8 & 1
            if (r3 == 0) goto Lac
            if (r8 <= r10) goto Lac
            r3 = 6
            r0.skipBits(r3)
            goto Lad
        Lac:
            r3 = 6
        Lad:
            r16 = r8 & 4
            if (r16 == 0) goto Lb4
            r0.skipBits(r3)
        Lb4:
            if (r17 == 0) goto Lbf
            boolean r3 = r0.readBit()
            if (r3 == 0) goto Lbf
            r0.skipBits(r2)
        Lbf:
            if (r1 != 0) goto L1b2
            boolean r3 = r0.readBit()
            if (r3 == 0) goto Lcc
            r3 = 6
            r0.skipBits(r3)
            goto Lcd
        Lcc:
            r3 = 6
        Lcd:
            if (r8 != 0) goto Ld8
            boolean r16 = r0.readBit()
            if (r16 == 0) goto Ld8
            r0.skipBits(r3)
        Ld8:
            boolean r16 = r0.readBit()
            if (r16 == 0) goto Le1
            r0.skipBits(r3)
        Le1:
            int r3 = r0.readBits(r10)
            if (r3 != r5) goto Lec
            r0.skipBits(r2)
            goto L17f
        Lec:
            if (r3 != r10) goto Lf5
            r3 = 12
            r0.skipBits(r3)
            goto L17f
        Lf5:
            if (r3 != r9) goto L17f
            int r3 = r0.readBits(r2)
            boolean r17 = r0.readBit()
            if (r17 == 0) goto L15b
            r0.skipBits(r2)
            boolean r17 = r0.readBit()
            if (r17 == 0) goto L10d
            r0.skipBits(r6)
        L10d:
            boolean r17 = r0.readBit()
            if (r17 == 0) goto L116
            r0.skipBits(r6)
        L116:
            boolean r17 = r0.readBit()
            if (r17 == 0) goto L11f
            r0.skipBits(r6)
        L11f:
            boolean r17 = r0.readBit()
            if (r17 == 0) goto L128
            r0.skipBits(r6)
        L128:
            boolean r17 = r0.readBit()
            if (r17 == 0) goto L131
            r0.skipBits(r6)
        L131:
            boolean r17 = r0.readBit()
            if (r17 == 0) goto L13a
            r0.skipBits(r6)
        L13a:
            boolean r17 = r0.readBit()
            if (r17 == 0) goto L143
            r0.skipBits(r6)
        L143:
            boolean r17 = r0.readBit()
            if (r17 == 0) goto L15b
            boolean r17 = r0.readBit()
            if (r17 == 0) goto L152
            r0.skipBits(r6)
        L152:
            boolean r17 = r0.readBit()
            if (r17 == 0) goto L15b
            r0.skipBits(r6)
        L15b:
            boolean r17 = r0.readBit()
            if (r17 == 0) goto L177
            r0.skipBits(r2)
            boolean r17 = r0.readBit()
            if (r17 == 0) goto L177
            r5 = 7
            r0.skipBits(r5)
            boolean r5 = r0.readBit()
            if (r5 == 0) goto L177
            r0.skipBits(r7)
        L177:
            int r3 = r3 + r10
            int r3 = r3 * r7
            r0.skipBits(r3)
            r0.byteAlign()
        L17f:
            if (r8 >= r10) goto L197
            boolean r3 = r0.readBit()
            r5 = 14
            if (r3 == 0) goto L18c
            r0.skipBits(r5)
        L18c:
            if (r8 != 0) goto L197
            boolean r3 = r0.readBit()
            if (r3 == 0) goto L197
            r0.skipBits(r5)
        L197:
            boolean r3 = r0.readBit()
            if (r3 == 0) goto L1b2
            if (r13 != 0) goto L1a3
            r0.skipBits(r2)
            goto L1b2
        L1a3:
            r3 = 0
        L1a4:
            if (r3 >= r14) goto L1b2
            boolean r5 = r0.readBit()
            if (r5 == 0) goto L1af
            r0.skipBits(r2)
        L1af:
            int r3 = r3 + 1
            goto L1a4
        L1b2:
            boolean r3 = r0.readBit()
            if (r3 == 0) goto L1df
            r0.skipBits(r2)
            if (r8 != r10) goto L1c0
            r0.skipBits(r6)
        L1c0:
            r3 = 6
            if (r8 < r3) goto L1c6
            r0.skipBits(r10)
        L1c6:
            boolean r2 = r0.readBit()
            if (r2 == 0) goto L1cf
            r0.skipBits(r7)
        L1cf:
            if (r8 != 0) goto L1da
            boolean r2 = r0.readBit()
            if (r2 == 0) goto L1da
            r0.skipBits(r7)
        L1da:
            if (r12 >= r9) goto L1df
            r0.skipBit()
        L1df:
            if (r1 != 0) goto L1e6
            if (r13 == r9) goto L1e6
            r0.skipBit()
        L1e6:
            if (r1 != r10) goto L1f2
            if (r13 == r9) goto L1f0
            boolean r2 = r0.readBit()
            if (r2 == 0) goto L1f2
        L1f0:
            r3 = 6
            goto L1f4
        L1f2:
            r3 = 6
            goto L1f7
        L1f4:
            r0.skipBits(r3)
        L1f7:
            boolean r2 = r0.readBit()
            if (r2 == 0) goto L20d
            int r2 = r0.readBits(r3)
            r3 = 1
            if (r2 != r3) goto L20d
            int r0 = r0.readBits(r7)
            if (r0 != r3) goto L20d
            java.lang.String r0 = "audio/eac3-joc"
            goto L20f
        L20d:
            java.lang.String r0 = "audio/eac3"
        L20f:
            r20 = r0
        L211:
            r21 = r1
            r25 = r4
            r24 = r11
            r23 = r15
            r22 = r18
            goto L26b
        L21c:
            r2 = 32
            r0.skipBits(r2)
            int r2 = r0.readBits(r10)
            if (r2 != r9) goto L22a
            r3 = 0
        L228:
            r4 = 6
            goto L22d
        L22a:
            java.lang.String r3 = "audio/ac3"
            goto L228
        L22d:
            int r4 = r0.readBits(r4)
            int r11 = getAc3SyncframeSize(r2, r4)
            r0.skipBits(r7)
            int r4 = r0.readBits(r9)
            r5 = r4 & 1
            if (r5 == 0) goto L246
            r5 = 1
            if (r4 == r5) goto L246
            r0.skipBits(r10)
        L246:
            r5 = r4 & 4
            if (r5 == 0) goto L24d
            r0.skipBits(r10)
        L24d:
            if (r4 != r10) goto L252
            r0.skipBits(r10)
        L252:
            int[] r5 = com.google.android.exoplayer2.audio.Ac3Util.SAMPLE_RATE_BY_FSCOD
            int r6 = r5.length
            if (r2 >= r6) goto L25b
            r2 = r5[r2]
            r15 = r2
            goto L25c
        L25b:
            r15 = r1
        L25c:
            boolean r0 = r0.readBit()
            int[] r2 = com.google.android.exoplayer2.audio.Ac3Util.CHANNEL_COUNT_BY_ACMOD
            r2 = r2[r4]
            int r18 = r2 + r0
            r4 = 1536(0x600, float:2.152E-42)
            r20 = r3
            goto L211
        L26b:
            com.google.android.exoplayer2.audio.Ac3Util$SyncFrameInfo r19 = new com.google.android.exoplayer2.audio.Ac3Util$SyncFrameInfo
            r26 = 0
            r19.<init>(r20, r21, r22, r23, r24, r25, r26)
            return r19
    }

    public static int parseAc3SyncframeSize(byte[] r4) {
            int r0 = r4.length
            r1 = 6
            if (r0 >= r1) goto L6
            r4 = -1
            return r4
        L6:
            r0 = 5
            r0 = r4[r0]
            r0 = r0 & 248(0xf8, float:3.48E-43)
            r2 = 3
            int r0 = r0 >> r2
            r3 = 10
            if (r0 <= r3) goto L21
            r0 = 2
            r1 = r4[r0]
            r1 = r1 & 7
            int r1 = r1 << 8
            r4 = r4[r2]
            r4 = r4 & 255(0xff, float:3.57E-43)
            r4 = r4 | r1
            int r4 = r4 + 1
            int r4 = r4 * r0
            return r4
        L21:
            r0 = 4
            r4 = r4[r0]
            r0 = r4 & 192(0xc0, float:2.69E-43)
            int r0 = r0 >> r1
            r4 = r4 & 63
            int r4 = getAc3SyncframeSize(r0, r4)
            return r4
    }

    public static com.google.android.exoplayer2.Format parseEAc3AnnexFFormat(com.google.android.exoplayer2.util.ParsableByteArray r14, java.lang.String r15, java.lang.String r16, com.google.android.exoplayer2.drm.DrmInitData r17) {
            r0 = 2
            r14.skipBytes(r0)
            int r1 = r14.readUnsignedByte()
            r1 = r1 & 192(0xc0, float:2.69E-43)
            int r1 = r1 >> 6
            int[] r2 = com.google.android.exoplayer2.audio.Ac3Util.SAMPLE_RATE_BY_FSCOD
            r9 = r2[r1]
            int r1 = r14.readUnsignedByte()
            int[] r2 = com.google.android.exoplayer2.audio.Ac3Util.CHANNEL_COUNT_BY_ACMOD
            r3 = r1 & 14
            int r3 = r3 >> 1
            r2 = r2[r3]
            r1 = r1 & 1
            if (r1 == 0) goto L22
            int r2 = r2 + 1
        L22:
            int r1 = r14.readUnsignedByte()
            r1 = r1 & 30
            int r1 = r1 >> 1
            if (r1 <= 0) goto L35
            int r1 = r14.readUnsignedByte()
            r0 = r0 & r1
            if (r0 == 0) goto L35
            int r2 = r2 + 2
        L35:
            r8 = r2
            int r0 = r14.bytesLeft()
            if (r0 <= 0) goto L48
            int r14 = r14.readUnsignedByte()
            r14 = r14 & 1
            if (r14 == 0) goto L48
            java.lang.String r14 = "audio/eac3-joc"
        L46:
            r4 = r14
            goto L4b
        L48:
            java.lang.String r14 = "audio/eac3"
            goto L46
        L4b:
            r10 = 0
            r12 = 0
            r5 = 0
            r6 = -1
            r7 = -1
            r3 = r15
            r13 = r16
            r11 = r17
            com.google.android.exoplayer2.Format r14 = com.google.android.exoplayer2.Format.createAudioSampleFormat(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return r14
    }

    public static int parseTrueHdSyncframeAudioSampleCount(java.nio.ByteBuffer r2, int r3) {
            int r0 = r2.position()
            int r0 = r0 + r3
            int r0 = r0 + 7
            byte r0 = r2.get(r0)
            r0 = r0 & 255(0xff, float:3.57E-43)
            r1 = 187(0xbb, float:2.62E-43)
            if (r0 != r1) goto L13
            r0 = 1
            goto L14
        L13:
            r0 = 0
        L14:
            int r1 = r2.position()
            int r1 = r1 + r3
            if (r0 == 0) goto L1e
            r3 = 9
            goto L20
        L1e:
            r3 = 8
        L20:
            int r1 = r1 + r3
            byte r2 = r2.get(r1)
            int r2 = r2 >> 4
            r2 = r2 & 7
            r3 = 40
            int r2 = r3 << r2
            return r2
    }

    public static int parseTrueHdSyncframeAudioSampleCount(byte[] r6) {
            r0 = 4
            r1 = r6[r0]
            r2 = -8
            r3 = 0
            if (r1 != r2) goto L36
            r1 = 5
            r1 = r6[r1]
            r2 = 114(0x72, float:1.6E-43)
            if (r1 != r2) goto L36
            r1 = 6
            r1 = r6[r1]
            r2 = 111(0x6f, float:1.56E-43)
            if (r1 != r2) goto L36
            r1 = 7
            r2 = r6[r1]
            r4 = r2 & 254(0xfe, float:3.56E-43)
            r5 = 186(0xba, float:2.6E-43)
            if (r4 == r5) goto L1f
            goto L36
        L1f:
            r2 = r2 & 255(0xff, float:3.57E-43)
            r4 = 187(0xbb, float:2.62E-43)
            if (r2 != r4) goto L26
            r3 = 1
        L26:
            if (r3 == 0) goto L2b
            r2 = 9
            goto L2d
        L2b:
            r2 = 8
        L2d:
            r6 = r6[r2]
            int r6 = r6 >> r0
            r6 = r6 & r1
            r0 = 40
            int r6 = r0 << r6
            return r6
        L36:
            return r3
    }
}
