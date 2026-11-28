package com.google.android.exoplayer2.extractor.ogg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class VorbisReader extends com.google.android.exoplayer2.extractor.ogg.StreamReader {
    private com.google.android.exoplayer2.extractor.VorbisUtil.CommentHeader commentHeader;
    private int previousPacketBlockSize;
    private boolean seenFirstAudioPacket;
    private com.google.android.exoplayer2.extractor.VorbisUtil.VorbisIdHeader vorbisIdHeader;
    private com.google.android.exoplayer2.extractor.ogg.VorbisReader.VorbisSetup vorbisSetup;

    /* JADX INFO: compiled from: MusicApp */
    public static final class VorbisSetup {
        public final com.google.android.exoplayer2.extractor.VorbisUtil.CommentHeader commentHeader;
        public final int iLogModes;
        public final com.google.android.exoplayer2.extractor.VorbisUtil.VorbisIdHeader idHeader;
        public final com.google.android.exoplayer2.extractor.VorbisUtil.Mode[] modes;
        public final byte[] setupHeaderData;

        public VorbisSetup(com.google.android.exoplayer2.extractor.VorbisUtil.VorbisIdHeader r1, com.google.android.exoplayer2.extractor.VorbisUtil.CommentHeader r2, byte[] r3, com.google.android.exoplayer2.extractor.VorbisUtil.Mode[] r4, int r5) {
                r0 = this;
                r0.<init>()
                r0.idHeader = r1
                r0.commentHeader = r2
                r0.setupHeaderData = r3
                r0.modes = r4
                r0.iLogModes = r5
                return
        }
    }

    public VorbisReader() {
            r0 = this;
            r0.<init>()
            return
    }

    public static void appendNumberOfSamples(com.google.android.exoplayer2.util.ParsableByteArray r6, long r7) {
            int r0 = r6.limit()
            int r0 = r0 + 4
            r6.setLimit(r0)
            byte[] r0 = r6.data
            int r1 = r6.limit()
            int r1 = r1 + (-4)
            r2 = 255(0xff, double:1.26E-321)
            long r4 = r7 & r2
            int r4 = (int) r4
            byte r4 = (byte) r4
            r0[r1] = r4
            byte[] r0 = r6.data
            int r1 = r6.limit()
            int r1 = r1 + (-3)
            r4 = 8
            long r4 = r7 >>> r4
            long r4 = r4 & r2
            int r4 = (int) r4
            byte r4 = (byte) r4
            r0[r1] = r4
            byte[] r0 = r6.data
            int r1 = r6.limit()
            int r1 = r1 + (-2)
            r4 = 16
            long r4 = r7 >>> r4
            long r4 = r4 & r2
            int r4 = (int) r4
            byte r4 = (byte) r4
            r0[r1] = r4
            byte[] r0 = r6.data
            int r6 = r6.limit()
            int r6 = r6 + (-1)
            r1 = 24
            long r7 = r7 >>> r1
            long r7 = r7 & r2
            int r7 = (int) r7
            byte r7 = (byte) r7
            r0[r6] = r7
            return
    }

    private static int decodeBlockSize(byte r2, com.google.android.exoplayer2.extractor.ogg.VorbisReader.VorbisSetup r3) {
            int r0 = r3.iLogModes
            r1 = 1
            int r2 = readBits(r2, r0, r1)
            com.google.android.exoplayer2.extractor.VorbisUtil$Mode[] r0 = r3.modes
            r2 = r0[r2]
            boolean r2 = r2.blockFlag
            if (r2 != 0) goto L14
            com.google.android.exoplayer2.extractor.VorbisUtil$VorbisIdHeader r2 = r3.idHeader
            int r2 = r2.blockSize0
            return r2
        L14:
            com.google.android.exoplayer2.extractor.VorbisUtil$VorbisIdHeader r2 = r3.idHeader
            int r2 = r2.blockSize1
            return r2
    }

    public static int readBits(byte r0, int r1, int r2) {
            int r0 = r0 >> r2
            int r1 = 8 - r1
            r2 = 255(0xff, float:3.57E-43)
            int r1 = r2 >>> r1
            r0 = r0 & r1
            return r0
    }

    public static boolean verifyBitstreamType(com.google.android.exoplayer2.util.ParsableByteArray r1) {
            r0 = 1
            boolean r1 = com.google.android.exoplayer2.extractor.VorbisUtil.verifyVorbisHeaderCapturePattern(r0, r1, r0)     // Catch: com.google.android.exoplayer2.ParserException -> L6
            return r1
        L6:
            r1 = 0
            return r1
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.StreamReader
    public void onSeekEnd(long r3) {
            r2 = this;
            super.onSeekEnd(r3)
            r0 = 0
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            r4 = 0
            if (r3 == 0) goto Lc
            r3 = 1
            goto Ld
        Lc:
            r3 = r4
        Ld:
            r2.seenFirstAudioPacket = r3
            com.google.android.exoplayer2.extractor.VorbisUtil$VorbisIdHeader r3 = r2.vorbisIdHeader
            if (r3 == 0) goto L15
            int r4 = r3.blockSize0
        L15:
            r2.previousPacketBlockSize = r4
            return
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.StreamReader
    public long preparePayload(com.google.android.exoplayer2.util.ParsableByteArray r5) {
            r4 = this;
            byte[] r0 = r5.data
            r1 = 0
            r0 = r0[r1]
            r2 = r0 & 1
            r3 = 1
            if (r2 != r3) goto Ld
            r4 = -1
            return r4
        Ld:
            com.google.android.exoplayer2.extractor.ogg.VorbisReader$VorbisSetup r2 = r4.vorbisSetup
            int r0 = decodeBlockSize(r0, r2)
            boolean r2 = r4.seenFirstAudioPacket
            if (r2 == 0) goto L1c
            int r1 = r4.previousPacketBlockSize
            int r1 = r1 + r0
            int r1 = r1 / 4
        L1c:
            long r1 = (long) r1
            appendNumberOfSamples(r5, r1)
            r4.seenFirstAudioPacket = r3
            r4.previousPacketBlockSize = r0
            return r1
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.StreamReader
    public boolean readHeaders(com.google.android.exoplayer2.util.ParsableByteArray r12, long r13, com.google.android.exoplayer2.extractor.ogg.StreamReader.SetupData r15) throws java.io.IOException, java.lang.InterruptedException {
            r11 = this;
            com.google.android.exoplayer2.extractor.ogg.VorbisReader$VorbisSetup r13 = r11.vorbisSetup
            if (r13 == 0) goto L6
            r11 = 0
            return r11
        L6:
            com.google.android.exoplayer2.extractor.ogg.VorbisReader$VorbisSetup r12 = r11.readSetupHeaders(r12)
            r11.vorbisSetup = r12
            r13 = 1
            if (r12 != 0) goto L10
            return r13
        L10:
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            com.google.android.exoplayer2.extractor.ogg.VorbisReader$VorbisSetup r12 = r11.vorbisSetup
            com.google.android.exoplayer2.extractor.VorbisUtil$VorbisIdHeader r12 = r12.idHeader
            byte[] r12 = r12.data
            r7.add(r12)
            com.google.android.exoplayer2.extractor.ogg.VorbisReader$VorbisSetup r12 = r11.vorbisSetup
            byte[] r12 = r12.setupHeaderData
            r7.add(r12)
            com.google.android.exoplayer2.extractor.ogg.VorbisReader$VorbisSetup r11 = r11.vorbisSetup
            com.google.android.exoplayer2.extractor.VorbisUtil$VorbisIdHeader r11 = r11.idHeader
            int r3 = r11.bitrateNominal
            int r5 = r11.channels
            long r11 = r11.sampleRate
            int r6 = (int) r11
            r9 = 0
            r10 = 0
            r0 = 0
            java.lang.String r1 = "audio/vorbis"
            r2 = 0
            r4 = -1
            r8 = 0
            com.google.android.exoplayer2.Format r11 = com.google.android.exoplayer2.Format.createAudioSampleFormat(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r15.format = r11
            return r13
    }

    public com.google.android.exoplayer2.extractor.ogg.VorbisReader.VorbisSetup readSetupHeaders(com.google.android.exoplayer2.util.ParsableByteArray r8) throws java.io.IOException {
            r7 = this;
            com.google.android.exoplayer2.extractor.VorbisUtil$VorbisIdHeader r0 = r7.vorbisIdHeader
            r1 = 0
            if (r0 != 0) goto Lc
            com.google.android.exoplayer2.extractor.VorbisUtil$VorbisIdHeader r8 = com.google.android.exoplayer2.extractor.VorbisUtil.readVorbisIdentificationHeader(r8)
            r7.vorbisIdHeader = r8
            return r1
        Lc:
            com.google.android.exoplayer2.extractor.VorbisUtil$CommentHeader r0 = r7.commentHeader
            if (r0 != 0) goto L17
            com.google.android.exoplayer2.extractor.VorbisUtil$CommentHeader r8 = com.google.android.exoplayer2.extractor.VorbisUtil.readVorbisCommentHeader(r8)
            r7.commentHeader = r8
            return r1
        L17:
            int r0 = r8.limit()
            byte[] r4 = new byte[r0]
            byte[] r0 = r8.data
            int r1 = r8.limit()
            r2 = 0
            java.lang.System.arraycopy(r0, r2, r4, r2, r1)
            com.google.android.exoplayer2.extractor.VorbisUtil$VorbisIdHeader r0 = r7.vorbisIdHeader
            int r0 = r0.channels
            com.google.android.exoplayer2.extractor.VorbisUtil$Mode[] r5 = com.google.android.exoplayer2.extractor.VorbisUtil.readVorbisModes(r8, r0)
            int r8 = r5.length
            int r8 = r8 + (-1)
            int r6 = com.google.android.exoplayer2.extractor.VorbisUtil.iLog(r8)
            com.google.android.exoplayer2.extractor.ogg.VorbisReader$VorbisSetup r1 = new com.google.android.exoplayer2.extractor.ogg.VorbisReader$VorbisSetup
            com.google.android.exoplayer2.extractor.VorbisUtil$VorbisIdHeader r2 = r7.vorbisIdHeader
            com.google.android.exoplayer2.extractor.VorbisUtil$CommentHeader r3 = r7.commentHeader
            r1.<init>(r2, r3, r4, r5, r6)
            return r1
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.StreamReader
    public void reset(boolean r1) {
            r0 = this;
            super.reset(r1)
            if (r1 == 0) goto Lc
            r1 = 0
            r0.vorbisSetup = r1
            r0.vorbisIdHeader = r1
            r0.commentHeader = r1
        Lc:
            r1 = 0
            r0.previousPacketBlockSize = r1
            r0.seenFirstAudioPacket = r1
            return
    }
}
