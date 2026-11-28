package com.google.android.exoplayer2.extractor.ts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class H262Reader implements com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader {
    private static final double[] FRAME_RATE_VALUES = null;
    private static final int START_EXTENSION = 181;
    private static final int START_GROUP = 184;
    private static final int START_PICTURE = 0;
    private static final int START_SEQUENCE_HEADER = 179;
    private static final int START_USER_DATA = 178;
    private final com.google.android.exoplayer2.extractor.ts.H262Reader.CsdBuffer csdBuffer;
    private java.lang.String formatId;
    private long frameDurationUs;
    private boolean hasOutputFormat;
    private com.google.android.exoplayer2.extractor.TrackOutput output;
    private long pesTimeUs;
    private final boolean[] prefixFlags;
    private boolean sampleHasPicture;
    private boolean sampleIsKeyframe;
    private long samplePosition;
    private long sampleTimeUs;
    private boolean startedFirstSample;
    private long totalBytesWritten;
    private final com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer userData;
    private final com.google.android.exoplayer2.util.ParsableByteArray userDataParsable;
    private final com.google.android.exoplayer2.extractor.ts.UserDataReader userDataReader;

    /* JADX INFO: compiled from: MusicApp */
    public static final class CsdBuffer {
        private static final byte[] START_CODE = null;
        public byte[] data;
        private boolean isFilling;
        public int length;
        public int sequenceExtensionPosition;

        static {
                r0 = 3
                byte[] r0 = new byte[r0]
                r0 = {x000a: FILL_ARRAY_DATA , data: [0, 0, 1} // fill-array
                com.google.android.exoplayer2.extractor.ts.H262Reader.CsdBuffer.START_CODE = r0
                return
        }

        public CsdBuffer(int r1) {
                r0 = this;
                r0.<init>()
                byte[] r1 = new byte[r1]
                r0.data = r1
                return
        }

        public void onData(byte[] r5, int r6, int r7) {
                r4 = this;
                boolean r0 = r4.isFilling
                if (r0 != 0) goto L5
                return
            L5:
                int r7 = r7 - r6
                byte[] r0 = r4.data
                int r1 = r0.length
                int r2 = r4.length
                int r3 = r2 + r7
                if (r1 >= r3) goto L18
                int r2 = r2 + r7
                int r2 = r2 * 2
                byte[] r0 = java.util.Arrays.copyOf(r0, r2)
                r4.data = r0
            L18:
                byte[] r0 = r4.data
                int r1 = r4.length
                java.lang.System.arraycopy(r5, r6, r0, r1, r7)
                int r5 = r4.length
                int r5 = r5 + r7
                r4.length = r5
                return
        }

        public boolean onStartCode(int r4, int r5) {
                r3 = this;
                boolean r0 = r3.isFilling
                r1 = 1
                r2 = 0
                if (r0 == 0) goto L19
                int r0 = r3.length
                int r0 = r0 - r5
                r3.length = r0
                int r5 = r3.sequenceExtensionPosition
                if (r5 != 0) goto L16
                r5 = 181(0xb5, float:2.54E-43)
                if (r4 != r5) goto L16
                r3.sequenceExtensionPosition = r0
                goto L1f
            L16:
                r3.isFilling = r2
                return r1
            L19:
                r5 = 179(0xb3, float:2.51E-43)
                if (r4 != r5) goto L1f
                r3.isFilling = r1
            L1f:
                byte[] r4 = com.google.android.exoplayer2.extractor.ts.H262Reader.CsdBuffer.START_CODE
                int r5 = r4.length
                r3.onData(r4, r2, r5)
                return r2
        }

        public void reset() {
                r1 = this;
                r0 = 0
                r1.isFilling = r0
                r1.length = r0
                r1.sequenceExtensionPosition = r0
                return
        }
    }

    static {
            r0 = 8
            double[] r0 = new double[r0]
            r0 = {x000a: FILL_ARRAY_DATA , data: [4627441868472394375, 4627448617123184640, 4627730092099895296, 4629129031169960744, 4629137466983448576, 4632233691727265792, 4633632630797331240, 4633641066610819072} // fill-array
            com.google.android.exoplayer2.extractor.ts.H262Reader.FRAME_RATE_VALUES = r0
            return
    }

    public H262Reader() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            return
    }

    public H262Reader(com.google.android.exoplayer2.extractor.ts.UserDataReader r3) {
            r2 = this;
            r2.<init>()
            r2.userDataReader = r3
            r0 = 4
            boolean[] r0 = new boolean[r0]
            r2.prefixFlags = r0
            com.google.android.exoplayer2.extractor.ts.H262Reader$CsdBuffer r0 = new com.google.android.exoplayer2.extractor.ts.H262Reader$CsdBuffer
            r1 = 128(0x80, float:1.8E-43)
            r0.<init>(r1)
            r2.csdBuffer = r0
            if (r3 == 0) goto L26
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r3 = new com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer
            r0 = 178(0xb2, float:2.5E-43)
            r3.<init>(r0, r1)
            r2.userData = r3
            com.google.android.exoplayer2.util.ParsableByteArray r3 = new com.google.android.exoplayer2.util.ParsableByteArray
            r3.<init>()
            r2.userDataParsable = r3
            return
        L26:
            r3 = 0
            r2.userData = r3
            r2.userDataParsable = r3
            return
    }

    private static android.util.Pair<com.google.android.exoplayer2.Format, java.lang.Long> parseCsdBuffer(com.google.android.exoplayer2.extractor.ts.H262Reader.CsdBuffer r20, java.lang.String r21) {
            r0 = r20
            byte[] r1 = r0.data
            int r2 = r0.length
            byte[] r1 = java.util.Arrays.copyOf(r1, r2)
            r2 = 4
            r3 = r1[r2]
            r3 = r3 & 255(0xff, float:3.57E-43)
            r4 = 5
            r5 = r1[r4]
            r6 = r5 & 255(0xff, float:3.57E-43)
            r7 = 6
            r7 = r1[r7]
            r7 = r7 & 255(0xff, float:3.57E-43)
            int r3 = r3 << r2
            int r6 = r6 >> r2
            r13 = r3 | r6
            r3 = r5 & 15
            int r3 = r3 << 8
            r14 = r3 | r7
            r3 = 7
            r5 = r1[r3]
            r5 = r5 & 240(0xf0, float:3.36E-43)
            int r5 = r5 >> r2
            r6 = 2
            if (r5 == r6) goto L44
            r6 = 3
            if (r5 == r6) goto L3e
            if (r5 == r2) goto L36
            r2 = 1065353216(0x3f800000, float:1.0)
        L33:
            r18 = r2
            goto L4a
        L36:
            int r2 = r14 * 121
            float r2 = (float) r2
            int r5 = r13 * 100
        L3b:
            float r5 = (float) r5
            float r2 = r2 / r5
            goto L33
        L3e:
            int r2 = r14 * 16
            float r2 = (float) r2
            int r5 = r13 * 9
            goto L3b
        L44:
            int r2 = r14 * 4
            float r2 = (float) r2
            int r5 = r13 * 3
            goto L3b
        L4a:
            java.util.List r16 = java.util.Collections.singletonList(r1)
            r17 = -1
            r19 = 0
            java.lang.String r9 = "video/mpeg2"
            r10 = 0
            r11 = -1
            r12 = -1
            r15 = -1082130432(0xffffffffbf800000, float:-1.0)
            r8 = r21
            com.google.android.exoplayer2.Format r2 = com.google.android.exoplayer2.Format.createVideoSampleFormat(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r3 = r1[r3]
            r3 = r3 & 15
            int r3 = r3 + (-1)
            if (r3 < 0) goto L8c
            double[] r5 = com.google.android.exoplayer2.extractor.ts.H262Reader.FRAME_RATE_VALUES
            int r6 = r5.length
            if (r3 >= r6) goto L8c
            r5 = r5[r3]
            int r0 = r0.sequenceExtensionPosition
            int r0 = r0 + 9
            r0 = r1[r0]
            r1 = r0 & 96
            int r1 = r1 >> r4
            r0 = r0 & 31
            if (r1 == r0) goto L84
            double r3 = (double) r1
            r7 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r3 = r3 + r7
            int r0 = r0 + 1
            double r0 = (double) r0
            double r3 = r3 / r0
            double r5 = r5 * r3
        L84:
            r0 = 4696837146684686336(0x412e848000000000, double:1000000.0)
            double r0 = r0 / r5
            long r0 = (long) r0
            goto L8e
        L8c:
            r0 = 0
        L8e:
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            android.util.Pair r0 = android.util.Pair.create(r2, r0)
            return r0
    }

    @Override // com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader
    public void consume(com.google.android.exoplayer2.util.ParsableByteArray r20) {
            r19 = this;
            r0 = r19
            r1 = r20
            int r2 = r1.getPosition()
            int r3 = r1.limit()
            byte[] r4 = r1.data
            long r5 = r0.totalBytesWritten
            int r7 = r1.bytesLeft()
            long r7 = (long) r7
            long r5 = r5 + r7
            r0.totalBytesWritten = r5
            com.google.android.exoplayer2.extractor.TrackOutput r5 = r0.output
            int r6 = r1.bytesLeft()
            r5.sampleData(r1, r6)
        L21:
            boolean[] r5 = r0.prefixFlags
            int r5 = com.google.android.exoplayer2.util.NalUnitUtil.findNalUnit(r4, r2, r3, r5)
            if (r5 != r3) goto L3c
            boolean r1 = r0.hasOutputFormat
            if (r1 != 0) goto L32
            com.google.android.exoplayer2.extractor.ts.H262Reader$CsdBuffer r1 = r0.csdBuffer
            r1.onData(r4, r2, r3)
        L32:
            com.google.android.exoplayer2.extractor.ts.UserDataReader r1 = r0.userDataReader
            if (r1 == 0) goto L3b
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r0 = r0.userData
            r0.appendToNalUnit(r4, r2, r3)
        L3b:
            return
        L3c:
            byte[] r6 = r1.data
            int r7 = r5 + 3
            r6 = r6[r7]
            r6 = r6 & 255(0xff, float:3.57E-43)
            int r8 = r5 - r2
            boolean r9 = r0.hasOutputFormat
            r10 = 0
            r11 = 1
            if (r9 != 0) goto L7d
            if (r8 <= 0) goto L53
            com.google.android.exoplayer2.extractor.ts.H262Reader$CsdBuffer r9 = r0.csdBuffer
            r9.onData(r4, r2, r5)
        L53:
            if (r8 >= 0) goto L57
            int r9 = -r8
            goto L58
        L57:
            r9 = r10
        L58:
            com.google.android.exoplayer2.extractor.ts.H262Reader$CsdBuffer r12 = r0.csdBuffer
            boolean r9 = r12.onStartCode(r6, r9)
            if (r9 == 0) goto L7d
            com.google.android.exoplayer2.extractor.ts.H262Reader$CsdBuffer r9 = r0.csdBuffer
            java.lang.String r12 = r0.formatId
            android.util.Pair r9 = parseCsdBuffer(r9, r12)
            com.google.android.exoplayer2.extractor.TrackOutput r12 = r0.output
            java.lang.Object r13 = r9.first
            com.google.android.exoplayer2.Format r13 = (com.google.android.exoplayer2.Format) r13
            r12.format(r13)
            java.lang.Object r9 = r9.second
            java.lang.Long r9 = (java.lang.Long) r9
            long r12 = r9.longValue()
            r0.frameDurationUs = r12
            r0.hasOutputFormat = r11
        L7d:
            com.google.android.exoplayer2.extractor.ts.UserDataReader r9 = r0.userDataReader
            if (r9 == 0) goto Lc0
            if (r8 <= 0) goto L8a
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r8 = r0.userData
            r8.appendToNalUnit(r4, r2, r5)
            r2 = r10
            goto L8b
        L8a:
            int r2 = -r8
        L8b:
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r8 = r0.userData
            boolean r2 = r8.endNalUnit(r2)
            if (r2 == 0) goto Laf
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r2 = r0.userData
            byte[] r8 = r2.nalData
            int r2 = r2.nalLength
            int r2 = com.google.android.exoplayer2.util.NalUnitUtil.unescapeStream(r8, r2)
            com.google.android.exoplayer2.util.ParsableByteArray r8 = r0.userDataParsable
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r9 = r0.userData
            byte[] r9 = r9.nalData
            r8.reset(r9, r2)
            com.google.android.exoplayer2.extractor.ts.UserDataReader r2 = r0.userDataReader
            long r8 = r0.sampleTimeUs
            com.google.android.exoplayer2.util.ParsableByteArray r12 = r0.userDataParsable
            r2.consume(r8, r12)
        Laf:
            r2 = 178(0xb2, float:2.5E-43)
            if (r6 != r2) goto Lc0
            byte[] r2 = r1.data
            int r8 = r5 + 2
            r2 = r2[r8]
            if (r2 != r11) goto Lc0
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r2 = r0.userData
            r2.startNalUnit(r6)
        Lc0:
            if (r6 == 0) goto Lce
            r2 = 179(0xb3, float:2.51E-43)
            if (r6 != r2) goto Lc7
            goto Lce
        Lc7:
            r2 = 184(0xb8, float:2.58E-43)
            if (r6 != r2) goto L122
            r0.sampleIsKeyframe = r11
            goto L122
        Lce:
            int r17 = r3 - r5
            boolean r2 = r0.startedFirstSample
            if (r2 == 0) goto Lef
            boolean r2 = r0.sampleHasPicture
            if (r2 == 0) goto Lef
            boolean r2 = r0.hasOutputFormat
            if (r2 == 0) goto Lef
            boolean r15 = r0.sampleIsKeyframe
            long r8 = r0.totalBytesWritten
            long r12 = r0.samplePosition
            long r8 = r8 - r12
            int r2 = (int) r8
            int r16 = r2 - r17
            com.google.android.exoplayer2.extractor.TrackOutput r12 = r0.output
            long r13 = r0.sampleTimeUs
            r18 = 0
            r12.sampleMetadata(r13, r15, r16, r17, r18)
        Lef:
            r2 = r17
            boolean r5 = r0.startedFirstSample
            if (r5 == 0) goto Lf9
            boolean r8 = r0.sampleHasPicture
            if (r8 == 0) goto L11d
        Lf9:
            long r8 = r0.totalBytesWritten
            long r12 = (long) r2
            long r8 = r8 - r12
            r0.samplePosition = r8
            long r8 = r0.pesTimeUs
            r12 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r2 = (r8 > r12 ? 1 : (r8 == r12 ? 0 : -1))
            if (r2 == 0) goto L10b
            goto L115
        L10b:
            if (r5 == 0) goto L113
            long r8 = r0.sampleTimeUs
            long r14 = r0.frameDurationUs
            long r8 = r8 + r14
            goto L115
        L113:
            r8 = 0
        L115:
            r0.sampleTimeUs = r8
            r0.sampleIsKeyframe = r10
            r0.pesTimeUs = r12
            r0.startedFirstSample = r11
        L11d:
            if (r6 != 0) goto L120
            r10 = r11
        L120:
            r0.sampleHasPicture = r10
        L122:
            r2 = r7
            goto L21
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
            com.google.android.exoplayer2.extractor.ts.UserDataReader r2 = r2.userDataReader
            if (r2 == 0) goto L1b
            r2.createTracks(r3, r4)
        L1b:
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
            com.google.android.exoplayer2.extractor.ts.H262Reader$CsdBuffer r0 = r2.csdBuffer
            r0.reset()
            com.google.android.exoplayer2.extractor.ts.UserDataReader r0 = r2.userDataReader
            if (r0 == 0) goto L13
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r0 = r2.userData
            r0.reset()
        L13:
            r0 = 0
            r2.totalBytesWritten = r0
            r0 = 0
            r2.startedFirstSample = r0
            return
    }
}
