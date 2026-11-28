package com.google.android.exoplayer2.audio;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Ac4Util {
    public static final int AC40_SYNCWORD = 44096;
    public static final int AC41_SYNCWORD = 44097;
    private static final int CHANNEL_COUNT_2 = 2;
    public static final int HEADER_SIZE_FOR_PARSER = 16;
    private static final int[] SAMPLE_COUNT = null;
    public static final int SAMPLE_HEADER_SIZE = 7;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.audio.Ac4Util$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class AnonymousClass1 {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class SyncFrameInfo {
        public final int bitstreamVersion;
        public final int channelCount;
        public final int frameSize;
        public final int sampleCount;
        public final int sampleRate;

        private SyncFrameInfo(int r1, int r2, int r3, int r4, int r5) {
                r0 = this;
                r0.<init>()
                r0.bitstreamVersion = r1
                r0.channelCount = r2
                r0.sampleRate = r3
                r0.frameSize = r4
                r0.sampleCount = r5
                return
        }

        public /* synthetic */ SyncFrameInfo(int r1, int r2, int r3, int r4, int r5, com.google.android.exoplayer2.audio.Ac4Util.AnonymousClass1 r6) {
                r0 = this;
                r0.<init>(r1, r2, r3, r4, r5)
                return
        }
    }

    static {
            r0 = 14
            int[] r0 = new int[r0]
            r0 = {x000a: FILL_ARRAY_DATA , data: [2002, 2000, 1920, 1601, 1600, 1001, 1000, 960, 800, 800, 480, 400, 400, 2048} // fill-array
            com.google.android.exoplayer2.audio.Ac4Util.SAMPLE_COUNT = r0
            return
    }

    private Ac4Util() {
            r0 = this;
            r0.<init>()
            return
    }

    public static void getAc4SampleHeader(int r2, com.google.android.exoplayer2.util.ParsableByteArray r3) {
            r0 = 7
            r3.reset(r0)
            byte[] r3 = r3.data
            r0 = 0
            r1 = -84
            r3[r0] = r1
            r0 = 1
            r1 = 64
            r3[r0] = r1
            r0 = 2
            r1 = -1
            r3[r0] = r1
            r0 = 3
            r3[r0] = r1
            int r0 = r2 >> 16
            r0 = r0 & 255(0xff, float:3.57E-43)
            byte r0 = (byte) r0
            r1 = 4
            r3[r1] = r0
            int r0 = r2 >> 8
            r0 = r0 & 255(0xff, float:3.57E-43)
            byte r0 = (byte) r0
            r1 = 5
            r3[r1] = r0
            r2 = r2 & 255(0xff, float:3.57E-43)
            byte r2 = (byte) r2
            r0 = 6
            r3[r0] = r2
            return
    }

    public static com.google.android.exoplayer2.Format parseAc4AnnexEFormat(com.google.android.exoplayer2.util.ParsableByteArray r11, java.lang.String r12, java.lang.String r13, com.google.android.exoplayer2.drm.DrmInitData r14) {
            r0 = 1
            r11.skipBytes(r0)
            int r11 = r11.readUnsignedByte()
            r11 = r11 & 32
            int r11 = r11 >> 5
            if (r11 != r0) goto L13
            r11 = 48000(0xbb80, float:6.7262E-41)
        L11:
            r6 = r11
            goto L17
        L13:
            r11 = 44100(0xac44, float:6.1797E-41)
            goto L11
        L17:
            r7 = 0
            r9 = 0
            java.lang.String r1 = "audio/ac4"
            r2 = 0
            r3 = -1
            r4 = -1
            r5 = 2
            r0 = r12
            r10 = r13
            r8 = r14
            com.google.android.exoplayer2.Format r11 = com.google.android.exoplayer2.Format.createAudioSampleFormat(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return r11
    }

    public static int parseAc4SyncframeAudioSampleCount(java.nio.ByteBuffer r2) {
            r0 = 16
            byte[] r0 = new byte[r0]
            int r1 = r2.position()
            r2.get(r0)
            r2.position(r1)
            com.google.android.exoplayer2.util.ParsableBitArray r2 = new com.google.android.exoplayer2.util.ParsableBitArray
            r2.<init>(r0)
            com.google.android.exoplayer2.audio.Ac4Util$SyncFrameInfo r2 = parseAc4SyncframeInfo(r2)
            int r2 = r2.sampleCount
            return r2
    }

    public static com.google.android.exoplayer2.audio.Ac4Util.SyncFrameInfo parseAc4SyncframeInfo(com.google.android.exoplayer2.util.ParsableBitArray r11) {
            r0 = 16
            int r1 = r11.readBits(r0)
            int r0 = r11.readBits(r0)
            r2 = 65535(0xffff, float:9.1834E-41)
            r3 = 4
            if (r0 != r2) goto L18
            r0 = 24
            int r0 = r11.readBits(r0)
            r2 = 7
            goto L19
        L18:
            r2 = r3
        L19:
            int r0 = r0 + r2
            r2 = 44097(0xac41, float:6.1793E-41)
            if (r1 != r2) goto L21
            int r0 = r0 + 2
        L21:
            r8 = r0
            r0 = 2
            int r1 = r11.readBits(r0)
            r2 = 3
            if (r1 != r2) goto L2f
            int r4 = readVariableBits(r11, r0)
            int r1 = r1 + r4
        L2f:
            r5 = r1
            r1 = 10
            int r1 = r11.readBits(r1)
            boolean r4 = r11.readBit()
            if (r4 == 0) goto L45
            int r4 = r11.readBits(r2)
            if (r4 <= 0) goto L45
            r11.skipBits(r0)
        L45:
            boolean r4 = r11.readBit()
            r6 = 44100(0xac44, float:6.1797E-41)
            r7 = 48000(0xbb80, float:6.7262E-41)
            if (r4 == 0) goto L53
            r4 = r7
            goto L55
        L53:
            r4 = r7
            r7 = r6
        L55:
            int r11 = r11.readBits(r3)
            if (r7 != r6) goto L65
            r6 = 13
            if (r11 != r6) goto L65
            int[] r0 = com.google.android.exoplayer2.audio.Ac4Util.SAMPLE_COUNT
            r11 = r0[r11]
        L63:
            r9 = r11
            goto L95
        L65:
            if (r7 != r4) goto L93
            int[] r4 = com.google.android.exoplayer2.audio.Ac4Util.SAMPLE_COUNT
            int r6 = r4.length
            if (r11 >= r6) goto L93
            r4 = r4[r11]
            int r1 = r1 % 5
            r6 = 8
            r9 = 1
            if (r1 == r9) goto L8c
            r9 = 11
            if (r1 == r0) goto L87
            if (r1 == r2) goto L8c
            if (r1 == r3) goto L7e
            goto L91
        L7e:
            if (r11 == r2) goto L84
            if (r11 == r6) goto L84
            if (r11 != r9) goto L91
        L84:
            int r11 = r4 + 1
            goto L63
        L87:
            if (r11 == r6) goto L84
            if (r11 != r9) goto L91
            goto L84
        L8c:
            if (r11 == r2) goto L84
            if (r11 != r6) goto L91
            goto L84
        L91:
            r9 = r4
            goto L95
        L93:
            r11 = 0
            goto L63
        L95:
            com.google.android.exoplayer2.audio.Ac4Util$SyncFrameInfo r4 = new com.google.android.exoplayer2.audio.Ac4Util$SyncFrameInfo
            r6 = 2
            r10 = 0
            r4.<init>(r5, r6, r7, r8, r9, r10)
            return r4
    }

    public static int parseAc4SyncframeSize(byte[] r4, int r5) {
            int r0 = r4.length
            r1 = 7
            if (r0 >= r1) goto L6
            r4 = -1
            return r4
        L6:
            r0 = 2
            r0 = r4[r0]
            r0 = r0 & 255(0xff, float:3.57E-43)
            int r0 = r0 << 8
            r2 = 3
            r2 = r4[r2]
            r2 = r2 & 255(0xff, float:3.57E-43)
            r0 = r0 | r2
            r2 = 65535(0xffff, float:9.1834E-41)
            r3 = 4
            if (r0 != r2) goto L2e
            r0 = r4[r3]
            r0 = r0 & 255(0xff, float:3.57E-43)
            int r0 = r0 << 16
            r2 = 5
            r2 = r4[r2]
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r2 = r2 << 8
            r0 = r0 | r2
            r2 = 6
            r4 = r4[r2]
            r4 = r4 & 255(0xff, float:3.57E-43)
            r0 = r0 | r4
            goto L2f
        L2e:
            r1 = r3
        L2f:
            r4 = 44097(0xac41, float:6.1793E-41)
            if (r5 != r4) goto L36
            int r1 = r1 + 2
        L36:
            int r0 = r0 + r1
            return r0
    }

    private static int readVariableBits(com.google.android.exoplayer2.util.ParsableBitArray r2, int r3) {
            r0 = 0
        L1:
            int r1 = r2.readBits(r3)
            int r1 = r1 + r0
            boolean r0 = r2.readBit()
            if (r0 != 0) goto Ld
            return r1
        Ld:
            int r1 = r1 + 1
            int r0 = r1 << r3
            goto L1
    }
}
