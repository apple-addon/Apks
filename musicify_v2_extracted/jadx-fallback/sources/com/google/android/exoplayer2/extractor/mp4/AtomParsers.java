package com.google.android.exoplayer2.extractor.mp4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class AtomParsers {
    private static final int MAX_GAPLESS_TRIM_SIZE_SAMPLES = 4;
    private static final java.lang.String TAG = "AtomParsers";
    private static final int TYPE_clcp = 1668047728;
    private static final int TYPE_mdta = 1835299937;
    private static final int TYPE_meta = 1835365473;
    private static final int TYPE_sbtl = 1935832172;
    private static final int TYPE_soun = 1936684398;
    private static final int TYPE_subt = 1937072756;
    private static final int TYPE_text = 1952807028;
    private static final int TYPE_vide = 1986618469;
    private static final byte[] opusMagic = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class ChunkIterator {
        private final com.google.android.exoplayer2.util.ParsableByteArray chunkOffsets;
        private final boolean chunkOffsetsAreLongs;
        public int index;
        public final int length;
        private int nextSamplesPerChunkChangeIndex;
        public int numSamples;
        public long offset;
        private int remainingSamplesPerChunkChanges;
        private final com.google.android.exoplayer2.util.ParsableByteArray stsc;

        public ChunkIterator(com.google.android.exoplayer2.util.ParsableByteArray r1, com.google.android.exoplayer2.util.ParsableByteArray r2, boolean r3) {
                r0 = this;
                r0.<init>()
                r0.stsc = r1
                r0.chunkOffsets = r2
                r0.chunkOffsetsAreLongs = r3
                r3 = 12
                r2.setPosition(r3)
                int r2 = r2.readUnsignedIntToInt()
                r0.length = r2
                r1.setPosition(r3)
                int r2 = r1.readUnsignedIntToInt()
                r0.remainingSamplesPerChunkChanges = r2
                int r1 = r1.readInt()
                r2 = 1
                if (r1 != r2) goto L25
                goto L26
            L25:
                r2 = 0
            L26:
                java.lang.String r1 = "first_chunk must be 1"
                com.google.android.exoplayer2.util.Assertions.checkState(r2, r1)
                r1 = -1
                r0.index = r1
                return
        }

        public boolean moveNext() {
                r4 = this;
                int r0 = r4.index
                r1 = 1
                int r0 = r0 + r1
                r4.index = r0
                int r2 = r4.length
                if (r0 != r2) goto Lc
                r4 = 0
                return r4
            Lc:
                boolean r0 = r4.chunkOffsetsAreLongs
                if (r0 == 0) goto L17
                com.google.android.exoplayer2.util.ParsableByteArray r0 = r4.chunkOffsets
                long r2 = r0.readUnsignedLongToLong()
                goto L1d
            L17:
                com.google.android.exoplayer2.util.ParsableByteArray r0 = r4.chunkOffsets
                long r2 = r0.readUnsignedInt()
            L1d:
                r4.offset = r2
                int r0 = r4.index
                int r2 = r4.nextSamplesPerChunkChangeIndex
                if (r0 != r2) goto L45
                com.google.android.exoplayer2.util.ParsableByteArray r0 = r4.stsc
                int r0 = r0.readUnsignedIntToInt()
                r4.numSamples = r0
                com.google.android.exoplayer2.util.ParsableByteArray r0 = r4.stsc
                r2 = 4
                r0.skipBytes(r2)
                int r0 = r4.remainingSamplesPerChunkChanges
                int r0 = r0 - r1
                r4.remainingSamplesPerChunkChanges = r0
                if (r0 <= 0) goto L42
                com.google.android.exoplayer2.util.ParsableByteArray r0 = r4.stsc
                int r0 = r0.readUnsignedIntToInt()
                int r0 = r0 - r1
                goto L43
            L42:
                r0 = -1
            L43:
                r4.nextSamplesPerChunkChangeIndex = r0
            L45:
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class LudtData {
        com.google.android.exoplayer2.extractor.mp4.AtomParsers.LudtData.LoudnessInfo[] albumLoudnessInfo;
        com.google.android.exoplayer2.extractor.mp4.AtomParsers.LudtData.LoudnessInfo[] trackLoudnessInfo;

        /* JADX INFO: compiled from: MusicApp */
        public static final class LoudnessInfo {
            private float loudness;
            private int loudnessType;
            private float samplePeak;
            private float truePeak;

            public LoudnessInfo(int r1, float r2, float r3, float r4) {
                    r0 = this;
                    r0.<init>()
                    r0.loudnessType = r1
                    r0.loudness = r2
                    r0.truePeak = r3
                    r0.samplePeak = r4
                    return
            }

            public static /* synthetic */ int access$300(com.google.android.exoplayer2.extractor.mp4.AtomParsers.LudtData.LoudnessInfo r0) {
                    int r0 = r0.loudnessType
                    return r0
            }

            public static /* synthetic */ float access$400(com.google.android.exoplayer2.extractor.mp4.AtomParsers.LudtData.LoudnessInfo r0) {
                    float r0 = r0.loudness
                    return r0
            }
        }

        public LudtData() {
                r2 = this;
                r2.<init>()
                r0 = 1
                com.google.android.exoplayer2.extractor.mp4.AtomParsers$LudtData$LoudnessInfo[] r1 = new com.google.android.exoplayer2.extractor.mp4.AtomParsers.LudtData.LoudnessInfo[r0]
                r2.trackLoudnessInfo = r1
                com.google.android.exoplayer2.extractor.mp4.AtomParsers$LudtData$LoudnessInfo[] r0 = new com.google.android.exoplayer2.extractor.mp4.AtomParsers.LudtData.LoudnessInfo[r0]
                r2.albumLoudnessInfo = r0
                return
        }

        public float getTrackLoudness() {
                r1 = this;
                com.google.android.exoplayer2.extractor.mp4.AtomParsers$LudtData$LoudnessInfo[] r1 = r1.trackLoudnessInfo
                if (r1 == 0) goto L10
                int r0 = r1.length
                if (r0 != 0) goto L8
                goto L10
            L8:
                r0 = 0
                r1 = r1[r0]
                float r1 = com.google.android.exoplayer2.extractor.mp4.AtomParsers.LudtData.LoudnessInfo.access$400(r1)
                return r1
            L10:
                r1 = 2143289344(0x7fc00000, float:NaN)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface SampleSizeBox {
        int getSampleCount();

        boolean isFixedSampleSize();

        int readNextSampleSize();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class StsdData {
        public static final int STSD_HEADER_SIZE = 8;
        public com.google.android.exoplayer2.Format format;
        public int nalUnitLengthFieldLength;
        public int requiredSampleTransformation;
        public final com.google.android.exoplayer2.extractor.mp4.TrackEncryptionBox[] trackEncryptionBoxes;

        public StsdData(int r1) {
                r0 = this;
                r0.<init>()
                com.google.android.exoplayer2.extractor.mp4.TrackEncryptionBox[] r1 = new com.google.android.exoplayer2.extractor.mp4.TrackEncryptionBox[r1]
                r0.trackEncryptionBoxes = r1
                r1 = 0
                r0.requiredSampleTransformation = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class StszSampleSizeBox implements com.google.android.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox {
        private final com.google.android.exoplayer2.util.ParsableByteArray data;
        private final int fixedSampleSize;
        private final int sampleCount;

        public StszSampleSizeBox(com.google.android.exoplayer2.extractor.mp4.Atom.LeafAtom r2) {
                r1 = this;
                r1.<init>()
                com.google.android.exoplayer2.util.ParsableByteArray r2 = r2.data
                r1.data = r2
                r0 = 12
                r2.setPosition(r0)
                int r0 = r2.readUnsignedIntToInt()
                r1.fixedSampleSize = r0
                int r2 = r2.readUnsignedIntToInt()
                r1.sampleCount = r2
                return
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public int getSampleCount() {
                r0 = this;
                int r0 = r0.sampleCount
                return r0
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public boolean isFixedSampleSize() {
                r0 = this;
                int r0 = r0.fixedSampleSize
                if (r0 == 0) goto L6
                r0 = 1
                return r0
            L6:
                r0 = 0
                return r0
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public int readNextSampleSize() {
                r1 = this;
                int r0 = r1.fixedSampleSize
                if (r0 != 0) goto Lb
                com.google.android.exoplayer2.util.ParsableByteArray r1 = r1.data
                int r1 = r1.readUnsignedIntToInt()
                return r1
            Lb:
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class Stz2SampleSizeBox implements com.google.android.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox {
        private int currentByte;
        private final com.google.android.exoplayer2.util.ParsableByteArray data;
        private final int fieldSize;
        private final int sampleCount;
        private int sampleIndex;

        public Stz2SampleSizeBox(com.google.android.exoplayer2.extractor.mp4.Atom.LeafAtom r2) {
                r1 = this;
                r1.<init>()
                com.google.android.exoplayer2.util.ParsableByteArray r2 = r2.data
                r1.data = r2
                r0 = 12
                r2.setPosition(r0)
                int r0 = r2.readUnsignedIntToInt()
                r0 = r0 & 255(0xff, float:3.57E-43)
                r1.fieldSize = r0
                int r2 = r2.readUnsignedIntToInt()
                r1.sampleCount = r2
                return
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public int getSampleCount() {
                r0 = this;
                int r0 = r0.sampleCount
                return r0
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public boolean isFixedSampleSize() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public int readNextSampleSize() {
                r2 = this;
                int r0 = r2.fieldSize
                r1 = 8
                if (r0 != r1) goto Ld
                com.google.android.exoplayer2.util.ParsableByteArray r2 = r2.data
                int r2 = r2.readUnsignedByte()
                return r2
            Ld:
                r1 = 16
                if (r0 != r1) goto L18
                com.google.android.exoplayer2.util.ParsableByteArray r2 = r2.data
                int r2 = r2.readUnsignedShort()
                return r2
            L18:
                int r0 = r2.sampleIndex
                int r1 = r0 + 1
                r2.sampleIndex = r1
                int r0 = r0 % 2
                if (r0 != 0) goto L2f
                com.google.android.exoplayer2.util.ParsableByteArray r0 = r2.data
                int r0 = r0.readUnsignedByte()
                r2.currentByte = r0
                r2 = r0 & 240(0xf0, float:3.36E-43)
                int r2 = r2 >> 4
                return r2
            L2f:
                int r2 = r2.currentByte
                r2 = r2 & 15
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class TkhdData {
        private final long duration;

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        private final int f52514id;
        private final int rotationDegrees;

        public TkhdData(int r1, long r2, int r4) {
                r0 = this;
                r0.<init>()
                r0.f52514id = r1
                r0.duration = r2
                r0.rotationDegrees = r4
                return
        }

        public static /* synthetic */ long access$000(com.google.android.exoplayer2.extractor.mp4.AtomParsers.TkhdData r2) {
                long r0 = r2.duration
                return r0
        }

        public static /* synthetic */ int access$100(com.google.android.exoplayer2.extractor.mp4.AtomParsers.TkhdData r0) {
                int r0 = r0.f52514id
                return r0
        }

        public static /* synthetic */ int access$200(com.google.android.exoplayer2.extractor.mp4.AtomParsers.TkhdData r0) {
                int r0 = r0.rotationDegrees
                return r0
        }
    }

    static {
            java.lang.String r0 = "OpusHead"
            byte[] r0 = com.google.android.exoplayer2.util.Util.getUtf8Bytes(r0)
            com.google.android.exoplayer2.extractor.mp4.AtomParsers.opusMagic = r0
            return
    }

    private AtomParsers() {
            r0 = this;
            r0.<init>()
            return
    }

    private static boolean canApplyEditWithGaplessInfo(long[] r7, long r8, long r10, long r12) {
            int r0 = r7.length
            r1 = 1
            int r0 = r0 - r1
            r2 = 4
            r3 = 0
            int r4 = com.google.android.exoplayer2.util.Util.constrainValue(r2, r3, r0)
            int r5 = r7.length
            int r5 = r5 - r2
            int r0 = com.google.android.exoplayer2.util.Util.constrainValue(r5, r3, r0)
            r5 = r7[r3]
            int r2 = (r5 > r10 ? 1 : (r5 == r10 ? 0 : -1))
            if (r2 > 0) goto L26
            r4 = r7[r4]
            int r10 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r10 >= 0) goto L26
            r10 = r7[r0]
            int r7 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r7 >= 0) goto L26
            int r7 = (r12 > r8 ? 1 : (r12 == r8 ? 0 : -1))
            if (r7 > 0) goto L26
            return r1
        L26:
            return r3
    }

    private static int findEsdsPosition(com.google.android.exoplayer2.util.ParsableByteArray r4, int r5, int r6) {
            int r0 = r4.getPosition()
        L4:
            int r1 = r0 - r5
            if (r1 >= r6) goto L25
            r4.setPosition(r0)
            int r1 = r4.readInt()
            if (r1 <= 0) goto L13
            r2 = 1
            goto L14
        L13:
            r2 = 0
        L14:
            java.lang.String r3 = "childAtomSize should be positive"
            com.google.android.exoplayer2.util.Assertions.checkArgument(r2, r3)
            int r2 = r4.readInt()
            r3 = 1702061171(0x65736473, float:7.183675E22)
            if (r2 != r3) goto L23
            return r0
        L23:
            int r0 = r0 + r1
            goto L4
        L25:
            r4 = -1
            return r4
    }

    private static float fixedPointFromBits(int r3, int r4, int r5) {
            r0 = 1
            int r1 = r0 << r5
            int r2 = r1 + (-1)
            int r4 = r0 << r4
            int r4 = r4 - r0
            int r4 = r4 - r2
            r4 = r4 & r3
            int r4 = r4 >> r5
            r3 = r3 & r2
            float r3 = (float) r3
            float r5 = (float) r1
            float r3 = r3 / r5
            float r4 = (float) r4
            float r4 = r4 + r3
            return r4
    }

    private static int getTrackTypeForHdlr(int r1) {
            r0 = 1936684398(0x736f756e, float:1.8971874E31)
            if (r1 != r0) goto L7
            r1 = 1
            return r1
        L7:
            r0 = 1986618469(0x76696465, float:1.1834389E33)
            if (r1 != r0) goto Le
            r1 = 2
            return r1
        Le:
            r0 = 1952807028(0x74657874, float:7.272211E31)
            if (r1 == r0) goto L2c
            r0 = 1935832172(0x7362746c, float:1.7941596E31)
            if (r1 == r0) goto L2c
            r0 = 1937072756(0x73756274, float:1.944137E31)
            if (r1 == r0) goto L2c
            r0 = 1668047728(0x636c6370, float:4.3605968E21)
            if (r1 != r0) goto L23
            goto L2c
        L23:
            r0 = 1835365473(0x6d657461, float:4.4382975E27)
            if (r1 != r0) goto L2a
            r1 = 4
            return r1
        L2a:
            r1 = -1
            return r1
        L2c:
            r1 = 3
            return r1
    }

    private static void parseAudioSampleEntry(com.google.android.exoplayer2.util.ParsableByteArray r25, int r26, int r27, int r28, int r29, java.lang.String r30, boolean r31, com.google.android.exoplayer2.drm.DrmInitData r32, com.google.android.exoplayer2.extractor.mp4.AtomParsers.StsdData r33, int r34) throws com.google.android.exoplayer2.ParserException {
            r0 = r25
            r1 = r26
            r2 = r27
            r3 = r28
            r11 = r30
            r4 = r32
            r15 = r33
            int r5 = r2 + 16
            r0.setPosition(r5)
            r5 = 6
            if (r31 == 0) goto L1e
            int r7 = r0.readUnsignedShort()
            r0.skipBytes(r5)
            goto L24
        L1e:
            r7 = 8
            r0.skipBytes(r7)
            r7 = 0
        L24:
            r8 = 2
            r9 = 1
            r10 = 16
            if (r7 == 0) goto L45
            if (r7 != r9) goto L2d
            goto L45
        L2d:
            if (r7 != r8) goto L305
            r0.skipBytes(r10)
            double r12 = r0.readDouble()
            long r12 = java.lang.Math.round(r12)
            int r5 = (int) r12
            int r7 = r0.readUnsignedIntToInt()
            r10 = 20
            r0.skipBytes(r10)
            goto L56
        L45:
            int r12 = r0.readUnsignedShort()
            r0.skipBytes(r5)
            int r5 = r0.readUnsignedFixedPoint1616()
            if (r7 != r9) goto L55
            r0.skipBytes(r10)
        L55:
            r7 = r12
        L56:
            int r10 = r0.getPosition()
            r12 = 1701733217(0x656e6361, float:7.0359778E22)
            r16 = 0
            if (r1 == r12) goto L69
            r12 = 1685220723(0x64726d73, float:1.7887995E22)
            if (r1 != r12) goto L67
            goto L69
        L67:
            r12 = r4
            goto L92
        L69:
            android.util.Pair r12 = parseSampleEntryEncryptionData(r0, r2, r3)
            if (r12 == 0) goto L8e
            java.lang.Object r1 = r12.first
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            if (r4 != 0) goto L7c
            r4 = r16
            goto L86
        L7c:
            java.lang.Object r13 = r12.second
            com.google.android.exoplayer2.extractor.mp4.TrackEncryptionBox r13 = (com.google.android.exoplayer2.extractor.mp4.TrackEncryptionBox) r13
            java.lang.String r13 = r13.schemeType
            com.google.android.exoplayer2.drm.DrmInitData r4 = r4.copyWithSchemeType(r13)
        L86:
            com.google.android.exoplayer2.extractor.mp4.TrackEncryptionBox[] r13 = r15.trackEncryptionBoxes
            java.lang.Object r12 = r12.second
            com.google.android.exoplayer2.extractor.mp4.TrackEncryptionBox r12 = (com.google.android.exoplayer2.extractor.mp4.TrackEncryptionBox) r12
            r13[r34] = r12
        L8e:
            r0.setPosition(r10)
            goto L67
        L92:
            r4 = 1633889587(0x61632d33, float:2.6191674E20)
            r13 = 1634492771(0x616c6163, float:2.7252807E20)
            r14 = -1
            if (r1 != r4) goto La2
            java.lang.String r1 = "audio/ac3"
        L9d:
            r17 = r1
            r1 = r14
            goto L12b
        La2:
            r4 = 1700998451(0x65632d33, float:6.7050686E22)
            if (r1 != r4) goto Laa
            java.lang.String r1 = "audio/eac3"
            goto L9d
        Laa:
            r4 = 1633889588(0x61632d34, float:2.6191676E20)
            if (r1 != r4) goto Lb2
            java.lang.String r1 = "audio/ac4"
            goto L9d
        Lb2:
            r4 = 1685353315(0x64747363, float:1.803728E22)
            if (r1 != r4) goto Lba
            java.lang.String r1 = "audio/vnd.dts"
            goto L9d
        Lba:
            r4 = 1685353320(0x64747368, float:1.8037286E22)
            if (r1 == r4) goto L127
            r4 = 1685353324(0x6474736c, float:1.803729E22)
            if (r1 != r4) goto Lc6
            goto L127
        Lc6:
            r4 = 1685353317(0x64747365, float:1.8037282E22)
            if (r1 != r4) goto Lce
            java.lang.String r1 = "audio/vnd.dts.hd;profile=lbr"
            goto L9d
        Lce:
            r4 = 1935764850(0x73616d72, float:1.7860208E31)
            if (r1 != r4) goto Ld6
            java.lang.String r1 = "audio/3gpp"
            goto L9d
        Ld6:
            r4 = 1935767394(0x73617762, float:1.7863284E31)
            if (r1 != r4) goto Lde
            java.lang.String r1 = "audio/amr-wb"
            goto L9d
        Lde:
            r4 = 1819304813(0x6c70636d, float:1.1624469E27)
            java.lang.String r17 = "audio/raw"
            if (r1 == r4) goto L125
            r4 = 1936684916(0x736f7774, float:1.89725E31)
            if (r1 != r4) goto Leb
            goto L125
        Leb:
            r4 = 1953984371(0x74776f73, float:7.841539E31)
            if (r1 != r4) goto Lf3
            r1 = 268435456(0x10000000, float:2.524355E-29)
            goto L12b
        Lf3:
            r4 = 778924083(0x2e6d7033, float:5.3987214E-11)
            if (r1 != r4) goto Lfb
            java.lang.String r1 = "audio/mpeg"
            goto L9d
        Lfb:
            if (r1 != r13) goto L100
            java.lang.String r1 = "audio/alac"
            goto L9d
        L100:
            r4 = 1634492791(0x616c6177, float:2.7252842E20)
            if (r1 != r4) goto L108
            java.lang.String r1 = "audio/g711-alaw"
            goto L9d
        L108:
            r4 = 1970037111(0x756c6177, float:2.9964816E32)
            if (r1 != r4) goto L110
            java.lang.String r1 = "audio/g711-mlaw"
            goto L9d
        L110:
            r4 = 1332770163(0x4f707573, float:4.034229E9)
            if (r1 != r4) goto L118
            java.lang.String r1 = "audio/opus"
            goto L9d
        L118:
            r4 = 1716281667(0x664c6143, float:2.4128923E23)
            if (r1 != r4) goto L121
            java.lang.String r1 = "audio/flac"
            goto L9d
        L121:
            r1 = r14
            r17 = r16
            goto L12b
        L125:
            r1 = r8
            goto L12b
        L127:
            java.lang.String r1 = "audio/vnd.dts.hd"
            goto L9d
        L12b:
            r4 = r10
            r18 = r16
            r10 = r5
            r5 = r7
            r7 = 0
        L131:
            int r6 = r4 - r2
            if (r6 >= r3) goto L2d7
            r0.setPosition(r4)
            int r6 = r0.readInt()
            if (r6 <= 0) goto L140
            r8 = r9
            goto L141
        L140:
            r8 = 0
        L141:
            java.lang.String r9 = "childAtomSize should be positive"
            com.google.android.exoplayer2.util.Assertions.checkArgument(r8, r9)
            int r8 = r0.readInt()
            r9 = 1702061171(0x65736473, float:7.183675E22)
            if (r8 == r9) goto L286
            if (r31 == 0) goto L167
            r13 = 2002876005(0x77617665, float:4.5729223E33)
            if (r8 != r13) goto L167
            r32 = r1
            r1 = r4
            r4 = 1634492771(0x616c6163, float:2.7252807E20)
        L15c:
            r2 = r6
            r24 = r7
            r6 = r10
            r10 = 0
            r20 = 2
            r21 = 1
            goto L28c
        L167:
            r9 = 1684103987(0x64616333, float:1.6630662E22)
            if (r8 != r9) goto L18c
            int r8 = r4 + 8
            r0.setPosition(r8)
            java.lang.String r8 = java.lang.Integer.toString(r29)
            com.google.android.exoplayer2.Format r8 = com.google.android.exoplayer2.audio.Ac3Util.parseAc3AnnexFFormat(r0, r8, r11, r12)
            r15.format = r8
        L17b:
            r32 = r1
            r1 = r4
            r2 = r6
            r24 = r7
            r6 = r10
            r4 = 1634492771(0x616c6163, float:2.7252807E20)
            r10 = 0
            r20 = 2
            r21 = 1
            goto L283
        L18c:
            r9 = 1684366131(0x64656333, float:1.692581E22)
            if (r8 != r9) goto L1a1
            int r8 = r4 + 8
            r0.setPosition(r8)
            java.lang.String r8 = java.lang.Integer.toString(r29)
            com.google.android.exoplayer2.Format r8 = com.google.android.exoplayer2.audio.Ac3Util.parseEAc3AnnexFFormat(r0, r8, r11, r12)
            r15.format = r8
            goto L17b
        L1a1:
            r9 = 1684103988(0x64616334, float:1.6630663E22)
            if (r8 != r9) goto L1b6
            int r8 = r4 + 8
            r0.setPosition(r8)
            java.lang.String r8 = java.lang.Integer.toString(r29)
            com.google.android.exoplayer2.Format r8 = com.google.android.exoplayer2.audio.Ac4Util.parseAc4AnnexEFormat(r0, r8, r11, r12)
            r15.format = r8
            goto L17b
        L1b6:
            r9 = 1684305011(0x64647473, float:1.6856995E22)
            if (r8 != r9) goto L1e8
            r9 = r4
            java.lang.String r4 = java.lang.Integer.toString(r29)
            r11 = 0
            r13 = 0
            r8 = r6
            r6 = 0
            r22 = r7
            r7 = -1
            r23 = r8
            r8 = -1
            r14 = r30
            r32 = r1
            r1 = r9
            r24 = r22
            r2 = r23
            r20 = 2
            r21 = 1
            r9 = r5
            r5 = r17
            com.google.android.exoplayer2.Format r4 = com.google.android.exoplayer2.Format.createAudioSampleFormat(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r5 = r9
            r6 = r10
            r15.format = r4
            r4 = 1634492771(0x616c6163, float:2.7252807E20)
        L1e5:
            r10 = 0
            goto L283
        L1e8:
            r32 = r1
            r1 = r4
            r2 = r6
            r24 = r7
            r6 = r10
            r20 = 2
            r21 = 1
            r4 = 1682927731(0x644f7073, float:1.5306315E22)
            if (r8 != r4) goto L219
            int r4 = r2 + (-8)
            byte[] r7 = com.google.android.exoplayer2.extractor.mp4.AtomParsers.opusMagic
            int r8 = r7.length
            int r8 = r8 + r4
            byte[] r8 = new byte[r8]
            int r9 = r7.length
            r10 = 0
            java.lang.System.arraycopy(r7, r10, r8, r10, r9)
            int r9 = r1 + 8
            r0.setPosition(r9)
            int r7 = r7.length
            r0.readBytes(r8, r7, r4)
            r18 = r8
        L210:
            r7 = r24
            r4 = 1634492771(0x616c6163, float:2.7252807E20)
            r8 = -1
            r10 = 0
            goto L2c6
        L219:
            r4 = 1684425825(0x64664c61, float:1.6993019E22)
            if (r8 != r4) goto L243
            int r4 = r2 + (-12)
            int r7 = r2 + (-8)
            byte[] r7 = new byte[r7]
            r8 = 102(0x66, float:1.43E-43)
            r19 = 0
            r7[r19] = r8
            r8 = 76
            r7[r21] = r8
            r8 = 97
            r7[r20] = r8
            r8 = 3
            r9 = 67
            r7[r8] = r9
            int r8 = r1 + 12
            r0.setPosition(r8)
            r8 = 4
            r0.readBytes(r7, r8, r4)
            r18 = r7
            goto L210
        L243:
            r4 = 1634492771(0x616c6163, float:2.7252807E20)
            if (r8 != r4) goto L1e5
            int r6 = r2 + (-12)
            byte[] r5 = new byte[r6]
            int r7 = r1 + 12
            r0.setPosition(r7)
            r10 = 0
            r0.readBytes(r5, r10, r6)
            android.util.Pair r6 = com.google.android.exoplayer2.util.CodecSpecificDataUtil.parseAlacAudioSpecificConfig(r5)
            java.lang.Object r7 = r6.first
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
            java.lang.Object r8 = r6.second
            android.util.Pair r8 = (android.util.Pair) r8
            java.lang.Object r8 = r8.first
            java.lang.Integer r8 = (java.lang.Integer) r8
            int r8 = r8.intValue()
            java.lang.Object r6 = r6.second
            android.util.Pair r6 = (android.util.Pair) r6
            java.lang.Object r6 = r6.second
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            r18 = r7
            r7 = r6
            r6 = r18
            r18 = r5
            r5 = r8
        L281:
            r8 = -1
            goto L2c6
        L283:
            r7 = r24
            goto L281
        L286:
            r32 = r1
            r1 = r4
            r4 = r13
            goto L15c
        L28c:
            if (r8 != r9) goto L291
            r7 = r1
        L28f:
            r8 = -1
            goto L296
        L291:
            int r7 = findEsdsPosition(r0, r1, r2)
            goto L28f
        L296:
            if (r7 == r8) goto L2c4
            android.util.Pair r7 = parseEsdsFromParent(r0, r7)
            java.lang.Object r9 = r7.first
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r7 = r7.second
            r18 = r7
            byte[] r18 = (byte[]) r18
            java.lang.String r7 = "audio/mp4a-latm"
            boolean r7 = r7.equals(r9)
            if (r7 == 0) goto L2c2
            android.util.Pair r5 = com.google.android.exoplayer2.util.CodecSpecificDataUtil.parseAacAudioSpecificConfig(r18)
            java.lang.Object r6 = r5.first
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            java.lang.Object r5 = r5.second
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
        L2c2:
            r17 = r9
        L2c4:
            r7 = r24
        L2c6:
            int r1 = r1 + r2
            r2 = r27
            r11 = r30
            r13 = r4
            r10 = r6
            r14 = r8
            r8 = r20
            r9 = r21
            r4 = r1
            r1 = r32
            goto L131
        L2d7:
            r32 = r1
            r24 = r7
            r6 = r10
            com.google.android.exoplayer2.Format r0 = r15.format
            if (r0 != 0) goto L305
            if (r17 == 0) goto L305
            java.lang.String r0 = java.lang.Integer.toString(r29)
            if (r18 != 0) goto L2eb
        L2e8:
            r8 = r16
            goto L2f0
        L2eb:
            java.util.List r16 = java.util.Collections.singletonList(r18)
            goto L2e8
        L2f0:
            r10 = 0
            r2 = 0
            r3 = -1
            r4 = -1
            r11 = r30
            r7 = r32
            r9 = r12
            r1 = r17
            com.google.android.exoplayer2.Format r0 = com.google.android.exoplayer2.Format.createAudioSampleFormat(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r15.format = r0
            r6 = r24
            r0.bitDepth = r6
        L305:
            return
    }

    public static android.util.Pair<java.lang.Integer, com.google.android.exoplayer2.extractor.mp4.TrackEncryptionBox> parseCommonEncryptionSinfFromParent(com.google.android.exoplayer2.util.ParsableByteArray r13, int r14, int r15) {
            int r0 = r14 + 8
            r1 = -1
            r2 = 0
            r3 = 0
            r4 = r1
            r5 = r2
            r6 = r3
            r12 = r6
        L9:
            int r7 = r0 - r14
            if (r7 >= r15) goto L3d
            r13.setPosition(r0)
            int r7 = r13.readInt()
            int r8 = r13.readInt()
            r9 = 1718775137(0x66726d61, float:2.862076E23)
            if (r8 != r9) goto L26
            int r8 = r13.readInt()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r8)
            goto L3b
        L26:
            r9 = 1935894637(0x7363686d, float:1.8017111E31)
            if (r8 != r9) goto L34
            r6 = 4
            r13.skipBytes(r6)
            java.lang.String r6 = r13.readString(r6)
            goto L3b
        L34:
            r9 = 1935894633(0x73636869, float:1.8017106E31)
            if (r8 != r9) goto L3b
            r4 = r0
            r5 = r7
        L3b:
            int r0 = r0 + r7
            goto L9
        L3d:
            java.lang.String r14 = "cenc"
            boolean r14 = r14.equals(r6)
            if (r14 != 0) goto L79
            java.lang.String r14 = "cbc1"
            boolean r14 = r14.equals(r6)
            if (r14 != 0) goto L79
            java.lang.String r14 = "cens"
            boolean r14 = r14.equals(r6)
            if (r14 != 0) goto L79
            java.lang.String r14 = "cbcs"
            boolean r14 = r14.equals(r6)
            if (r14 == 0) goto L5e
            goto L79
        L5e:
            java.lang.String r13 = "itun"
            boolean r13 = r13.equals(r6)
            if (r13 == 0) goto L78
            com.google.android.exoplayer2.extractor.mp4.TrackEncryptionBox r4 = new com.google.android.exoplayer2.extractor.mp4.TrackEncryptionBox
            byte[] r8 = new byte[r2]
            r10 = 0
            byte[] r11 = new byte[r2]
            r5 = 1
            r7 = 0
            r9 = 0
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)
            android.util.Pair r13 = android.util.Pair.create(r12, r4)
            return r13
        L78:
            return r3
        L79:
            r14 = 1
            if (r12 == 0) goto L7e
            r15 = r14
            goto L7f
        L7e:
            r15 = r2
        L7f:
            java.lang.String r0 = "frma atom is mandatory"
            com.google.android.exoplayer2.util.Assertions.checkArgument(r15, r0)
            if (r4 == r1) goto L88
            r15 = r14
            goto L89
        L88:
            r15 = r2
        L89:
            java.lang.String r0 = "schi atom is mandatory"
            com.google.android.exoplayer2.util.Assertions.checkArgument(r15, r0)
            com.google.android.exoplayer2.extractor.mp4.TrackEncryptionBox r13 = parseSchiFromParent(r13, r4, r5, r6)
            if (r13 == 0) goto L95
            r2 = r14
        L95:
            java.lang.String r14 = "tenc atom is mandatory"
            com.google.android.exoplayer2.util.Assertions.checkArgument(r2, r14)
            android.util.Pair r13 = android.util.Pair.create(r12, r13)
            return r13
    }

    private static android.util.Pair<long[], long[]> parseEdts(com.google.android.exoplayer2.extractor.mp4.Atom.ContainerAtom r8) {
            if (r8 == 0) goto L5c
            r0 = 1701606260(0x656c7374, float:6.9788014E22)
            com.google.android.exoplayer2.extractor.mp4.Atom$LeafAtom r8 = r8.getLeafAtomOfType(r0)
            if (r8 != 0) goto Lc
            goto L5c
        Lc:
            com.google.android.exoplayer2.util.ParsableByteArray r8 = r8.data
            r0 = 8
            r8.setPosition(r0)
            int r0 = r8.readInt()
            int r0 = com.google.android.exoplayer2.extractor.mp4.Atom.parseFullAtomVersion(r0)
            int r1 = r8.readUnsignedIntToInt()
            long[] r2 = new long[r1]
            long[] r3 = new long[r1]
            r4 = 0
        L24:
            if (r4 >= r1) goto L57
            r5 = 1
            if (r0 != r5) goto L2e
            long r6 = r8.readUnsignedLongToLong()
            goto L32
        L2e:
            long r6 = r8.readUnsignedInt()
        L32:
            r2[r4] = r6
            if (r0 != r5) goto L3b
            long r6 = r8.readLong()
            goto L40
        L3b:
            int r6 = r8.readInt()
            long r6 = (long) r6
        L40:
            r3[r4] = r6
            short r6 = r8.readShort()
            if (r6 != r5) goto L4f
            r5 = 2
            r8.skipBytes(r5)
            int r4 = r4 + 1
            goto L24
        L4f:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Unsupported media rate."
            r8.<init>(r0)
            throw r8
        L57:
            android.util.Pair r8 = android.util.Pair.create(r2, r3)
            return r8
        L5c:
            r8 = 0
            android.util.Pair r8 = android.util.Pair.create(r8, r8)
            return r8
    }

    private static java.lang.String parseElng(com.google.android.exoplayer2.extractor.mp4.Atom.LeafAtom r1) {
            if (r1 != 0) goto L4
            r1 = 0
            return r1
        L4:
            com.google.android.exoplayer2.util.ParsableByteArray r1 = r1.data
            r0 = 8
            r1.setPosition(r0)
            r0 = 4
            r1.skipBytes(r0)
            java.lang.String r1 = r1.readNullTerminatedString()
            return r1
    }

    private static android.util.Pair<java.lang.String, byte[]> parseEsdsFromParent(com.google.android.exoplayer2.util.ParsableByteArray r4, int r5) {
            r0 = 12
            int r5 = r5 + r0
            r4.setPosition(r5)
            r5 = 1
            r4.skipBytes(r5)
            parseExpandableClassSize(r4)
            r1 = 2
            r4.skipBytes(r1)
            int r2 = r4.readUnsignedByte()
            r3 = r2 & 128(0x80, float:1.8E-43)
            if (r3 == 0) goto L1c
            r4.skipBytes(r1)
        L1c:
            r3 = r2 & 64
            if (r3 == 0) goto L27
            int r3 = r4.readUnsignedShort()
            r4.skipBytes(r3)
        L27:
            r2 = r2 & 32
            if (r2 == 0) goto L2e
            r4.skipBytes(r1)
        L2e:
            r4.skipBytes(r5)
            parseExpandableClassSize(r4)
            int r1 = r4.readUnsignedByte()
            java.lang.String r1 = com.google.android.exoplayer2.util.MimeTypes.getMimeTypeFromMp4ObjectType(r1)
            java.lang.String r2 = "audio/mpeg"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L6a
            java.lang.String r2 = "audio/vnd.dts"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L6a
            java.lang.String r2 = "audio/vnd.dts.hd"
            boolean r2 = r2.equals(r1)
            if (r2 == 0) goto L55
            goto L6a
        L55:
            r4.skipBytes(r0)
            r4.skipBytes(r5)
            int r5 = parseExpandableClassSize(r4)
            byte[] r0 = new byte[r5]
            r2 = 0
            r4.readBytes(r0, r2, r5)
            android.util.Pair r4 = android.util.Pair.create(r1, r0)
            return r4
        L6a:
            r4 = 0
            android.util.Pair r4 = android.util.Pair.create(r1, r4)
            return r4
    }

    private static int parseExpandableClassSize(com.google.android.exoplayer2.util.ParsableByteArray r3) {
            int r0 = r3.readUnsignedByte()
            r1 = r0 & 127(0x7f, float:1.78E-43)
        L6:
            r2 = 128(0x80, float:1.8E-43)
            r0 = r0 & r2
            if (r0 != r2) goto L15
            int r0 = r3.readUnsignedByte()
            int r1 = r1 << 7
            r2 = r0 & 127(0x7f, float:1.78E-43)
            r1 = r1 | r2
            goto L6
        L15:
            return r1
    }

    private static int parseHdlr(com.google.android.exoplayer2.util.ParsableByteArray r1) {
            r0 = 16
            r1.setPosition(r0)
            int r1 = r1.readInt()
            return r1
    }

    private static com.google.android.exoplayer2.metadata.Metadata parseIlst(com.google.android.exoplayer2.util.ParsableByteArray r2, int r3) {
            r0 = 8
            r2.skipBytes(r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        La:
            int r1 = r2.getPosition()
            if (r1 >= r3) goto L1a
            com.google.android.exoplayer2.metadata.Metadata$Entry r1 = com.google.android.exoplayer2.extractor.mp4.MetadataUtil.parseIlstElement(r2)
            if (r1 == 0) goto La
            r0.add(r1)
            goto La
        L1a:
            boolean r2 = r0.isEmpty()
            if (r2 == 0) goto L22
            r2 = 0
            return r2
        L22:
            com.google.android.exoplayer2.metadata.Metadata r2 = new com.google.android.exoplayer2.metadata.Metadata
            r2.<init>(r0)
            return r2
    }

    private static com.google.android.exoplayer2.extractor.mp4.AtomParsers.LudtData.LoudnessInfo parseLoudnessInfo(com.google.android.exoplayer2.util.ParsableByteArray r14) {
            int r0 = r14.readInt()
            com.google.android.exoplayer2.extractor.mp4.Atom.getAtomTypeString(r0)
            int r1 = r14.readInt()
            int r1 = com.google.android.exoplayer2.extractor.mp4.Atom.parseFullAtomVersion(r1)
            r2 = 1
            r3 = 2
            if (r1 < r3) goto L14
            goto L1d
        L14:
            if (r1 != r2) goto L1d
            int r4 = r14.readUnsignedByte()
            r4 = r4 & 63
            goto L1e
        L1d:
            r4 = r2
        L1e:
            r5 = 0
            r6 = r2
        L20:
            if (r6 > r4) goto L7b
            if (r1 < r2) goto L27
            r14.skipBytes(r2)
        L27:
            r14.skipBytes(r3)
            int r7 = r14.readUnsignedInt24()
            r8 = 16773120(0xfff000, float:2.3504147E-38)
            r8 = r8 & r7
            r9 = 12
            int r8 = r8 >> r9
            r7 = r7 & 4095(0xfff, float:5.738E-42)
            r10 = 5
            r11 = 1101004800(0x41a00000, float:20.0)
            r12 = 2143289344(0x7fc00000, float:NaN)
            if (r8 != 0) goto L40
            r8 = r12
            goto L46
        L40:
            float r8 = fixedPointFromBits(r8, r9, r10)
            float r8 = r11 - r8
        L46:
            if (r7 != 0) goto L49
            goto L4f
        L49:
            float r7 = fixedPointFromBits(r7, r9, r10)
            float r12 = r11 - r7
        L4f:
            r14.skipBytes(r2)
            int r7 = r14.readUnsignedByte()
            r9 = r2
        L57:
            if (r9 > r7) goto L78
            int r10 = r14.readUnsignedByte()
            int r11 = r14.readUnsignedByte()
            float r11 = parseLoudnessMethodValue(r10, r11)
            int r13 = r14.readUnsignedByte()
            r13 = r13 & 15
            if (r10 != r2) goto L75
            r10 = 3
            if (r13 != r10) goto L75
            com.google.android.exoplayer2.extractor.mp4.AtomParsers$LudtData$LoudnessInfo r5 = new com.google.android.exoplayer2.extractor.mp4.AtomParsers$LudtData$LoudnessInfo
            r5.<init>(r0, r11, r8, r12)
        L75:
            int r9 = r9 + 1
            goto L57
        L78:
            int r6 = r6 + 1
            goto L20
        L7b:
            return r5
    }

    private static float parseLoudnessMethodValue(int r3, int r4) {
            r0 = 8
            r1 = 1
            if (r3 < r1) goto L11
            r2 = 5
            if (r3 > r2) goto L11
            r3 = 2
            float r3 = fixedPointFromBits(r4, r0, r3)
            r4 = -1033437184(0xffffffffc2670000, float:-57.75)
            float r3 = r3 + r4
            return r3
        L11:
            r2 = 6
            if (r3 != r2) goto L19
            float r3 = parseLoudnessRange(r4)
            return r3
        L19:
            r2 = 7
            if (r3 != r2) goto L22
            int r4 = r4 + 80
            r3 = r4 & 31
            float r3 = (float) r3
            return r3
        L22:
            if (r3 != r0) goto L28
            r3 = r4 & 3
            float r3 = (float) r3
            return r3
        L28:
            r2 = 9
            if (r3 != r2) goto L34
            r3 = -1024983040(0xffffffffc2e80000, float:-116.0)
            float r4 = fixedPointFromBits(r4, r0, r1)
            float r4 = r4 + r3
            return r4
        L34:
            java.lang.String r4 = "parseLoudnessMethodValue() Unexpected methodDefinition: "
            java.lang.String r0 = "AtomParsers"
            J3.C1344j.g(r3, r4, r0)
            r3 = 0
            return r3
    }

    private static float parseLoudnessRange(int r0) {
            r0 = 0
            return r0
    }

    private static com.google.android.exoplayer2.extractor.mp4.AtomParsers.LudtData parseLudt(com.google.android.exoplayer2.util.ParsableByteArray r7) {
            r0 = 8
            r7.skipBytes(r0)
            r1 = 0
        L6:
            int r2 = r7.getPosition()
            int r3 = r7.limit()
            if (r2 >= r3) goto L49
            int r2 = r7.getPosition()
            int r3 = r7.readInt()
            if (r3 >= r0) goto L1b
            goto L49
        L1b:
            int r2 = r2 + r3
            com.google.android.exoplayer2.extractor.mp4.AtomParsers$LudtData$LoudnessInfo r3 = parseLoudnessInfo(r7)
            if (r3 == 0) goto L45
            if (r1 != 0) goto L29
            com.google.android.exoplayer2.extractor.mp4.AtomParsers$LudtData r1 = new com.google.android.exoplayer2.extractor.mp4.AtomParsers$LudtData
            r1.<init>()
        L29:
            int r4 = com.google.android.exoplayer2.extractor.mp4.AtomParsers.LudtData.LoudnessInfo.access$300(r3)
            r5 = 1953263477(0x746c6f75, float:7.4929363E31)
            r6 = 0
            if (r4 != r5) goto L38
            com.google.android.exoplayer2.extractor.mp4.AtomParsers$LudtData$LoudnessInfo[] r4 = r1.trackLoudnessInfo
            r4[r6] = r3
            goto L45
        L38:
            int r4 = com.google.android.exoplayer2.extractor.mp4.AtomParsers.LudtData.LoudnessInfo.access$300(r3)
            r5 = 1634496373(0x616c6f75, float:2.7259143E20)
            if (r4 != r5) goto L45
            com.google.android.exoplayer2.extractor.mp4.AtomParsers$LudtData$LoudnessInfo[] r4 = r1.albumLoudnessInfo
            r4[r6] = r3
        L45:
            r7.setPosition(r2)
            goto L6
        L49:
            return r1
    }

    private static android.util.Pair<java.lang.Long, java.lang.String> parseMdhd(com.google.android.exoplayer2.util.ParsableByteArray r4) {
            r0 = 8
            r4.setPosition(r0)
            int r1 = r4.readInt()
            int r1 = com.google.android.exoplayer2.extractor.mp4.Atom.parseFullAtomVersion(r1)
            if (r1 != 0) goto L11
            r2 = r0
            goto L13
        L11:
            r2 = 16
        L13:
            r4.skipBytes(r2)
            long r2 = r4.readUnsignedInt()
            if (r1 != 0) goto L1d
            r0 = 4
        L1d:
            r4.skipBytes(r0)
            int r4 = r4.readUnsignedShort()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = ""
            r0.<init>(r1)
            int r1 = r4 >> 10
            r1 = r1 & 31
            int r1 = r1 + 96
            char r1 = (char) r1
            r0.append(r1)
            int r1 = r4 >> 5
            r1 = r1 & 31
            int r1 = r1 + 96
            char r1 = (char) r1
            r0.append(r1)
            r4 = r4 & 31
            int r4 = r4 + 96
            char r4 = (char) r4
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            android.util.Pair r4 = android.util.Pair.create(r0, r4)
            return r4
    }

    public static com.google.android.exoplayer2.metadata.Metadata parseMdtaFromMeta(com.google.android.exoplayer2.extractor.mp4.Atom.ContainerAtom r10) {
            r0 = 1751411826(0x68646c72, float:4.3148E24)
            com.google.android.exoplayer2.extractor.mp4.Atom$LeafAtom r0 = r10.getLeafAtomOfType(r0)
            r1 = 1801812339(0x6b657973, float:2.7741754E26)
            com.google.android.exoplayer2.extractor.mp4.Atom$LeafAtom r1 = r10.getLeafAtomOfType(r1)
            r2 = 1768715124(0x696c7374, float:1.7865732E25)
            com.google.android.exoplayer2.extractor.mp4.Atom$LeafAtom r10 = r10.getLeafAtomOfType(r2)
            r2 = 0
            if (r0 == 0) goto L95
            if (r1 == 0) goto L95
            if (r10 == 0) goto L95
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r0.data
            int r0 = parseHdlr(r0)
            r3 = 1835299937(0x6d647461, float:4.4189547E27)
            if (r0 == r3) goto L28
            goto L95
        L28:
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r1.data
            r1 = 12
            r0.setPosition(r1)
            int r1 = r0.readInt()
            java.lang.String[] r3 = new java.lang.String[r1]
            r4 = 0
        L36:
            r5 = 8
            if (r4 >= r1) goto L4c
            int r6 = r0.readInt()
            r7 = 4
            r0.skipBytes(r7)
            int r6 = r6 - r5
            java.lang.String r5 = r0.readString(r6)
            r3[r4] = r5
            int r4 = r4 + 1
            goto L36
        L4c:
            com.google.android.exoplayer2.util.ParsableByteArray r10 = r10.data
            r10.setPosition(r5)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L56:
            int r4 = r10.bytesLeft()
            if (r4 <= r5) goto L88
            int r4 = r10.getPosition()
            int r6 = r10.readInt()
            int r7 = r10.readInt()
            int r7 = r7 + (-1)
            if (r7 < 0) goto L7c
            if (r7 >= r1) goto L7c
            r7 = r3[r7]
            int r8 = r4 + r6
            com.google.android.exoplayer2.extractor.mp4.MdtaMetadataEntry r7 = com.google.android.exoplayer2.extractor.mp4.MetadataUtil.parseMdtaMetadataEntryFromIlst(r10, r8, r7)
            if (r7 == 0) goto L83
            r0.add(r7)
            goto L83
        L7c:
            java.lang.String r8 = "Skipped metadata with unknown key index: "
            java.lang.String r9 = "AtomParsers"
            J3.C1344j.g(r7, r8, r9)
        L83:
            int r4 = r4 + r6
            r10.setPosition(r4)
            goto L56
        L88:
            boolean r10 = r0.isEmpty()
            if (r10 == 0) goto L8f
            return r2
        L8f:
            com.google.android.exoplayer2.metadata.Metadata r10 = new com.google.android.exoplayer2.metadata.Metadata
            r10.<init>(r0)
            return r10
        L95:
            return r2
    }

    private static long parseMvhd(com.google.android.exoplayer2.util.ParsableByteArray r2) {
            r0 = 8
            r2.setPosition(r0)
            int r1 = r2.readInt()
            int r1 = com.google.android.exoplayer2.extractor.mp4.Atom.parseFullAtomVersion(r1)
            if (r1 != 0) goto L10
            goto L12
        L10:
            r0 = 16
        L12:
            r2.skipBytes(r0)
            long r0 = r2.readUnsignedInt()
            return r0
    }

    private static float parsePaspFromParent(com.google.android.exoplayer2.util.ParsableByteArray r0, int r1) {
            int r1 = r1 + 8
            r0.setPosition(r1)
            int r1 = r0.readUnsignedIntToInt()
            int r0 = r0.readUnsignedIntToInt()
            float r1 = (float) r1
            float r0 = (float) r0
            float r1 = r1 / r0
            return r1
    }

    private static byte[] parseProjFromParent(com.google.android.exoplayer2.util.ParsableByteArray r4, int r5, int r6) {
            int r0 = r5 + 8
        L2:
            int r1 = r0 - r5
            if (r1 >= r6) goto L20
            r4.setPosition(r0)
            int r1 = r4.readInt()
            int r2 = r4.readInt()
            r3 = 1886547818(0x70726f6a, float:3.0012025E29)
            if (r2 != r3) goto L1e
            byte[] r4 = r4.data
            int r1 = r1 + r0
            byte[] r4 = java.util.Arrays.copyOfRange(r4, r0, r1)
            return r4
        L1e:
            int r0 = r0 + r1
            goto L2
        L20:
            r4 = 0
            return r4
    }

    private static int parseRoleFlagsFromTagc(java.lang.String r2) {
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            java.lang.String r0 = ","
            java.lang.String[] r2 = com.google.android.exoplayer2.util.Util.split(r2, r0)
            java.lang.String r0 = "public.accessibility.describes-video"
            boolean r0 = com.google.android.exoplayer2.util.Util.contains(r2, r0)
            if (r0 == 0) goto L18
            r1 = 512(0x200, float:7.17E-43)
        L18:
            java.lang.String r0 = "public.accessibility.transcribes-spoken-dialog"
            boolean r0 = com.google.android.exoplayer2.util.Util.contains(r2, r0)
            if (r0 == 0) goto L22
            r1 = r1 | 4096(0x1000, float:5.74E-42)
        L22:
            java.lang.String r0 = "public.accessibility.describes-music-and-sound"
            boolean r0 = com.google.android.exoplayer2.util.Util.contains(r2, r0)
            if (r0 == 0) goto L2c
            r1 = r1 | 1024(0x400, float:1.435E-42)
        L2c:
            java.lang.String r0 = "public.easy-to-read"
            boolean r2 = com.google.android.exoplayer2.util.Util.contains(r2, r0)
            if (r2 == 0) goto L37
            r2 = r1 | 8192(0x2000, float:1.148E-41)
            return r2
        L37:
            return r1
    }

    private static android.util.Pair<java.lang.Integer, com.google.android.exoplayer2.extractor.mp4.TrackEncryptionBox> parseSampleEntryEncryptionData(com.google.android.exoplayer2.util.ParsableByteArray r4, int r5, int r6) {
            int r0 = r4.getPosition()
        L4:
            int r1 = r0 - r5
            if (r1 >= r6) goto L2b
            r4.setPosition(r0)
            int r1 = r4.readInt()
            if (r1 <= 0) goto L13
            r2 = 1
            goto L14
        L13:
            r2 = 0
        L14:
            java.lang.String r3 = "childAtomSize should be positive"
            com.google.android.exoplayer2.util.Assertions.checkArgument(r2, r3)
            int r2 = r4.readInt()
            r3 = 1936289382(0x73696e66, float:1.8494329E31)
            if (r2 != r3) goto L29
            android.util.Pair r2 = parseCommonEncryptionSinfFromParent(r4, r0, r1)
            if (r2 == 0) goto L29
            return r2
        L29:
            int r0 = r0 + r1
            goto L4
        L2b:
            r4 = 0
            return r4
    }

    private static com.google.android.exoplayer2.extractor.mp4.TrackEncryptionBox parseSchiFromParent(com.google.android.exoplayer2.util.ParsableByteArray r11, int r12, int r13, java.lang.String r14) {
            int r0 = r12 + 8
        L2:
            int r1 = r0 - r12
            r2 = 0
            if (r1 >= r13) goto L64
            r11.setPosition(r0)
            int r1 = r11.readInt()
            int r3 = r11.readInt()
            r4 = 1952804451(0x74656e63, float:7.270965E31)
            if (r3 != r4) goto L61
            int r12 = r11.readInt()
            int r12 = com.google.android.exoplayer2.extractor.mp4.Atom.parseFullAtomVersion(r12)
            r13 = 1
            r11.skipBytes(r13)
            r0 = 0
            if (r12 != 0) goto L2c
            r11.skipBytes(r13)
            r8 = r0
            r9 = r8
            goto L38
        L2c:
            int r12 = r11.readUnsignedByte()
            r1 = r12 & 240(0xf0, float:3.36E-43)
            int r1 = r1 >> 4
            r12 = r12 & 15
            r9 = r12
            r8 = r1
        L38:
            int r12 = r11.readUnsignedByte()
            if (r12 != r13) goto L40
            r4 = r13
            goto L41
        L40:
            r4 = r0
        L41:
            int r6 = r11.readUnsignedByte()
            r12 = 16
            byte[] r7 = new byte[r12]
            r11.readBytes(r7, r0, r12)
            if (r4 == 0) goto L59
            if (r6 != 0) goto L59
            int r12 = r11.readUnsignedByte()
            byte[] r2 = new byte[r12]
            r11.readBytes(r2, r0, r12)
        L59:
            r10 = r2
            com.google.android.exoplayer2.extractor.mp4.TrackEncryptionBox r3 = new com.google.android.exoplayer2.extractor.mp4.TrackEncryptionBox
            r5 = r14
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            return r3
        L61:
            r5 = r14
            int r0 = r0 + r1
            goto L2
        L64:
            return r2
    }

    public static com.google.android.exoplayer2.extractor.mp4.TrackSampleTable parseStbl(com.google.android.exoplayer2.extractor.mp4.Track r36, com.google.android.exoplayer2.extractor.mp4.Atom.ContainerAtom r37, com.google.android.exoplayer2.extractor.GaplessInfoHolder r38) throws com.google.android.exoplayer2.ParserException {
            r0 = r37
            r2 = 1937011578(0x7374737a, float:1.936741E31)
            com.google.android.exoplayer2.extractor.mp4.Atom$LeafAtom r2 = r0.getLeafAtomOfType(r2)
            if (r2 == 0) goto L11
            com.google.android.exoplayer2.extractor.mp4.AtomParsers$StszSampleSizeBox r3 = new com.google.android.exoplayer2.extractor.mp4.AtomParsers$StszSampleSizeBox
            r3.<init>(r2)
            goto L1f
        L11:
            r2 = 1937013298(0x73747a32, float:1.9369489E31)
            com.google.android.exoplayer2.extractor.mp4.Atom$LeafAtom r2 = r0.getLeafAtomOfType(r2)
            if (r2 == 0) goto L473
            com.google.android.exoplayer2.extractor.mp4.AtomParsers$Stz2SampleSizeBox r3 = new com.google.android.exoplayer2.extractor.mp4.AtomParsers$Stz2SampleSizeBox
            r3.<init>(r2)
        L1f:
            int r2 = r3.getSampleCount()
            r4 = 0
            if (r2 != 0) goto L3c
            com.google.android.exoplayer2.extractor.mp4.TrackSampleTable r0 = new com.google.android.exoplayer2.extractor.mp4.TrackSampleTable
            long[] r2 = new long[r4]
            int[] r3 = new int[r4]
            long[] r5 = new long[r4]
            int[] r6 = new int[r4]
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r4 = 0
            r1 = r36
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r0
        L3c:
            r1 = r36
            r6 = 1937007471(0x7374636f, float:1.9362445E31)
            com.google.android.exoplayer2.extractor.mp4.Atom$LeafAtom r6 = r0.getLeafAtomOfType(r6)
            r7 = 1
            if (r6 != 0) goto L51
            r6 = 1668232756(0x636f3634, float:4.4126776E21)
            com.google.android.exoplayer2.extractor.mp4.Atom$LeafAtom r6 = r0.getLeafAtomOfType(r6)
            r8 = r7
            goto L52
        L51:
            r8 = r4
        L52:
            com.google.android.exoplayer2.util.ParsableByteArray r6 = r6.data
            r9 = 1937011555(0x73747363, float:1.9367382E31)
            com.google.android.exoplayer2.extractor.mp4.Atom$LeafAtom r9 = r0.getLeafAtomOfType(r9)
            com.google.android.exoplayer2.util.ParsableByteArray r9 = r9.data
            r10 = 1937011827(0x73747473, float:1.9367711E31)
            com.google.android.exoplayer2.extractor.mp4.Atom$LeafAtom r10 = r0.getLeafAtomOfType(r10)
            com.google.android.exoplayer2.util.ParsableByteArray r10 = r10.data
            r11 = 1937011571(0x73747373, float:1.9367401E31)
            com.google.android.exoplayer2.extractor.mp4.Atom$LeafAtom r11 = r0.getLeafAtomOfType(r11)
            r12 = 0
            if (r11 == 0) goto L73
            com.google.android.exoplayer2.util.ParsableByteArray r11 = r11.data
            goto L74
        L73:
            r11 = r12
        L74:
            r13 = 1668576371(0x63747473, float:4.5093966E21)
            com.google.android.exoplayer2.extractor.mp4.Atom$LeafAtom r0 = r0.getLeafAtomOfType(r13)
            if (r0 == 0) goto L80
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r0.data
            goto L81
        L80:
            r0 = r12
        L81:
            com.google.android.exoplayer2.extractor.mp4.AtomParsers$ChunkIterator r13 = new com.google.android.exoplayer2.extractor.mp4.AtomParsers$ChunkIterator
            r13.<init>(r9, r6, r8)
            r6 = 12
            r10.setPosition(r6)
            int r8 = r10.readUnsignedIntToInt()
            int r8 = r8 - r7
            int r9 = r10.readUnsignedIntToInt()
            int r14 = r10.readUnsignedIntToInt()
            if (r0 == 0) goto La2
            r0.setPosition(r6)
            int r15 = r0.readUnsignedIntToInt()
            goto La3
        La2:
            r15 = r4
        La3:
            r16 = -1
            if (r11 == 0) goto Lb8
            r11.setPosition(r6)
            int r6 = r11.readUnsignedIntToInt()
            if (r6 <= 0) goto Lba
            int r12 = r11.readUnsignedIntToInt()
            int r16 = r12 + (-1)
        Lb6:
            r12 = r11
            goto Lba
        Lb8:
            r6 = r4
            goto Lb6
        Lba:
            boolean r11 = r3.isFixedSampleSize()
            if (r11 == 0) goto Ld6
            com.google.android.exoplayer2.Format r11 = r1.format
            java.lang.String r11 = r11.sampleMimeType
            r17 = r4
            java.lang.String r4 = "audio/raw"
            boolean r4 = r4.equals(r11)
            if (r4 == 0) goto Ld8
            if (r8 != 0) goto Ld8
            if (r15 != 0) goto Ld8
            if (r6 != 0) goto Ld8
            r4 = r7
            goto Lda
        Ld6:
            r17 = r4
        Ld8:
            r4 = r17
        Lda:
            r18 = 0
            if (r4 != 0) goto L21c
            long[] r4 = new long[r2]
            int[] r11 = new int[r2]
            r20 = r7
            long[] r7 = new long[r2]
            r37 = r0
            int[] r0 = new int[r2]
            r21 = r16
            r16 = r3
            r3 = r21
            r21 = r10
            r22 = r12
            r28 = r15
            r10 = r17
            r12 = r10
            r15 = r12
            r25 = r15
            r29 = r25
            r23 = r18
            r26 = r23
        L102:
            java.lang.String r5 = "AtomParsers"
            if (r10 >= r2) goto L1b3
            r30 = r26
            r26 = r25
            r25 = r20
        L10c:
            if (r26 != 0) goto L129
            boolean r25 = r13.moveNext()
            if (r25 == 0) goto L129
            r27 = r8
            r32 = r9
            long r8 = r13.offset
            r33 = r2
            int r2 = r13.numSamples
            r26 = r2
            r30 = r8
            r8 = r27
            r9 = r32
            r2 = r33
            goto L10c
        L129:
            r33 = r2
            r27 = r8
            r32 = r9
            if (r25 != 0) goto L14b
            java.lang.String r2 = "Unexpected end of chunk data"
            com.google.android.exoplayer2.util.Log.w(r5, r2)
            long[] r4 = java.util.Arrays.copyOf(r4, r10)
            int[] r11 = java.util.Arrays.copyOf(r11, r10)
            long[] r7 = java.util.Arrays.copyOf(r7, r10)
            int[] r0 = java.util.Arrays.copyOf(r0, r10)
            r2 = r10
            r3 = r26
            goto L1bb
        L14b:
            if (r37 == 0) goto L162
            r5 = r29
        L14f:
            if (r5 != 0) goto L15e
            if (r28 <= 0) goto L15e
            int r5 = r37.readUnsignedIntToInt()
            int r12 = r37.readInt()
            int r28 = r28 + (-1)
            goto L14f
        L15e:
            int r5 = r5 + (-1)
            r29 = r5
        L162:
            r4[r10] = r30
            int r2 = r16.readNextSampleSize()
            r11[r10] = r2
            if (r2 <= r15) goto L16d
            r15 = r2
        L16d:
            long r8 = (long) r12
            long r8 = r23 + r8
            r7[r10] = r8
            if (r22 != 0) goto L177
            r2 = r20
            goto L179
        L177:
            r2 = r17
        L179:
            r0[r10] = r2
            if (r10 != r3) goto L18a
            r0[r10] = r20
            int r6 = r6 + (-1)
            if (r6 <= 0) goto L18a
            int r2 = r22.readUnsignedIntToInt()
            int r2 = r2 + (-1)
            r3 = r2
        L18a:
            long r8 = (long) r14
            long r23 = r23 + r8
            int r9 = r32 + (-1)
            if (r9 != 0) goto L1a0
            if (r27 <= 0) goto L1a0
            int r2 = r21.readUnsignedIntToInt()
            int r5 = r21.readInt()
            int r8 = r27 + (-1)
            r9 = r2
            r14 = r5
            goto L1a2
        L1a0:
            r8 = r27
        L1a2:
            r2 = r11[r10]
            r5 = r3
            long r2 = (long) r2
            long r2 = r30 + r2
            int r25 = r26 + (-1)
            int r10 = r10 + 1
            r26 = r2
            r3 = r5
            r2 = r33
            goto L102
        L1b3:
            r33 = r2
            r27 = r8
            r32 = r9
            r3 = r25
        L1bb:
            long r8 = (long) r12
            long r23 = r23 + r8
        L1be:
            if (r28 <= 0) goto L1cf
            int r8 = r37.readUnsignedIntToInt()
            if (r8 == 0) goto L1c9
            r8 = r17
            goto L1d1
        L1c9:
            r37.readInt()
            int r28 = r28 + (-1)
            goto L1be
        L1cf:
            r8 = r20
        L1d1:
            if (r6 != 0) goto L1dd
            if (r32 != 0) goto L1dd
            if (r3 != 0) goto L1dd
            if (r27 != 0) goto L1dd
            if (r29 != 0) goto L1dd
            if (r8 != 0) goto L216
        L1dd:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "Inconsistent stbl box for track "
            r9.<init>(r10)
            int r10 = r1.f52515id
            java.lang.String r12 = ": remainingSynchronizationSamples "
            java.lang.String r13 = ", remainingSamplesAtTimestampDelta "
            I3.C1283d.f(r9, r10, r12, r6, r13)
            java.lang.String r6 = ", remainingSamplesInChunk "
            java.lang.String r10 = ", remainingTimestampDeltaChanges "
            r12 = r32
            I3.C1283d.f(r9, r12, r6, r3, r10)
            r3 = r27
            r9.append(r3)
            java.lang.String r3 = ", remainingSamplesAtTimestampOffset "
            r9.append(r3)
            r3 = r29
            r9.append(r3)
            if (r8 != 0) goto L20a
            java.lang.String r3 = ", ctts invalid"
            goto L20c
        L20a:
            java.lang.String r3 = ""
        L20c:
            r9.append(r3)
            java.lang.String r3 = r9.toString()
            com.google.android.exoplayer2.util.Log.w(r5, r3)
        L216:
            r6 = r0
            r5 = r7
            r7 = r23
        L21a:
            r3 = r11
            goto L25b
        L21c:
            r33 = r2
            r20 = r7
            int r0 = r13.length
            long[] r2 = new long[r0]
            int[] r0 = new int[r0]
        L226:
            boolean r3 = r13.moveNext()
            if (r3 == 0) goto L237
            int r3 = r13.index
            long r4 = r13.offset
            r2[r3] = r4
            int r4 = r13.numSamples
            r0[r3] = r4
            goto L226
        L237:
            com.google.android.exoplayer2.Format r3 = r1.format
            int r4 = r3.pcmEncoding
            int r3 = r3.channelCount
            int r3 = com.google.android.exoplayer2.util.Util.getPcmFrameSize(r4, r3)
            long r4 = (long) r14
            com.google.android.exoplayer2.extractor.mp4.FixedSampleSizeRechunker$Results r0 = com.google.android.exoplayer2.extractor.mp4.FixedSampleSizeRechunker.rechunk(r3, r2, r0, r4)
            long[] r4 = r0.offsets
            int[] r11 = r0.sizes
            int r15 = r0.maximumSize
            long[] r7 = r0.timestamps
            int[] r2 = r0.flags
            long r5 = r0.duration
            r34 = r5
            r5 = r7
            r7 = r34
            r6 = r2
            r2 = r33
            goto L21a
        L25b:
            long r11 = r1.timescale
            r9 = 1000000(0xf4240, double:4.940656E-318)
            long r9 = com.google.android.exoplayer2.util.Util.scaleLargeTimestamp(r7, r9, r11)
            long[] r0 = r1.editListDurations
            r11 = 1000000(0xf4240, double:4.940656E-318)
            if (r0 != 0) goto L279
            long r7 = r1.timescale
            com.google.android.exoplayer2.util.Util.scaleLargeTimestampsInPlace(r5, r11, r7)
            com.google.android.exoplayer2.extractor.mp4.TrackSampleTable r0 = new com.google.android.exoplayer2.extractor.mp4.TrackSampleTable
            r2 = r4
            r7 = r9
            r4 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r0
        L279:
            r14 = r2
            r2 = r4
            r4 = r15
            int r9 = r0.length
            r10 = r20
            if (r9 != r10) goto L314
            int r9 = r1.type
            if (r9 != r10) goto L314
            int r9 = r5.length
            r10 = 2
            if (r9 < r10) goto L314
            long[] r9 = r1.editListMediaTimes
            r9 = r9[r17]
            r21 = r0[r17]
            long r11 = r1.timescale
            r37 = r2
            r0 = r3
            long r2 = r1.movieTimescale
            r25 = r2
            r23 = r11
            long r2 = com.google.android.exoplayer2.util.Util.scaleLargeTimestamp(r21, r23, r25)
            long r12 = r9 + r2
            r10 = r9
            r2 = 1000000(0xf4240, double:4.940656E-318)
            r8 = r7
            r7 = r5
            boolean r5 = canApplyEditWithGaplessInfo(r7, r8, r10, r12)
            r34 = r8
            r9 = r5
            r5 = r7
            r7 = r34
            if (r9 == 0) goto L2df
            long r21 = r7 - r12
            r12 = r5[r17]
            long r23 = r10 - r12
            com.google.android.exoplayer2.Format r9 = r1.format
            int r9 = r9.sampleRate
            long r9 = (long) r9
            long r11 = r1.timescale
            r25 = r9
            r27 = r11
            long r9 = com.google.android.exoplayer2.util.Util.scaleLargeTimestamp(r23, r25, r27)
            com.google.android.exoplayer2.Format r11 = r1.format
            int r11 = r11.sampleRate
            long r11 = (long) r11
            long r2 = r1.timescale
            r25 = r2
            r23 = r11
            long r2 = com.google.android.exoplayer2.util.Util.scaleLargeTimestamp(r21, r23, r25)
            int r11 = (r9 > r18 ? 1 : (r9 == r18 ? 0 : -1))
            if (r11 != 0) goto L2e3
            int r11 = (r2 > r18 ? 1 : (r2 == r18 ? 0 : -1))
            if (r11 == 0) goto L2df
            goto L2e3
        L2df:
            r2 = r37
            r3 = r0
            goto L314
        L2e3:
            r11 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r13 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r13 > 0) goto L2df
            int r11 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            if (r11 > 0) goto L2df
            int r7 = (int) r9
            r8 = r38
            r8.encoderDelay = r7
            int r2 = (int) r2
            r8.encoderPadding = r2
            long r2 = r1.timescale
            r7 = 1000000(0xf4240, double:4.940656E-318)
            com.google.android.exoplayer2.util.Util.scaleLargeTimestampsInPlace(r5, r7, r2)
            long[] r2 = r1.editListDurations
            r7 = r2[r17]
            r9 = 1000000(0xf4240, double:4.940656E-318)
            long r11 = r1.movieTimescale
            long r7 = com.google.android.exoplayer2.util.Util.scaleLargeTimestamp(r7, r9, r11)
            r3 = r0
            com.google.android.exoplayer2.extractor.mp4.TrackSampleTable r0 = new com.google.android.exoplayer2.extractor.mp4.TrackSampleTable
            r2 = r37
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r0
        L314:
            long[] r0 = r1.editListDurations
            int r9 = r0.length
            r10 = 1
            if (r9 != r10) goto L34f
            r9 = r0[r17]
            int r9 = (r9 > r18 ? 1 : (r9 == r18 ? 0 : -1))
            if (r9 != 0) goto L34f
            long[] r0 = r1.editListMediaTimes
            r9 = r0[r17]
            r0 = r17
        L326:
            int r11 = r5.length
            if (r0 >= r11) goto L33d
            r11 = r5[r0]
            long r13 = r11 - r9
            r15 = 1000000(0xf4240, double:4.940656E-318)
            long r11 = r1.timescale
            r17 = r11
            long r11 = com.google.android.exoplayer2.util.Util.scaleLargeTimestamp(r13, r15, r17)
            r5[r0] = r11
            int r0 = r0 + 1
            goto L326
        L33d:
            long r11 = r7 - r9
            r13 = 1000000(0xf4240, double:4.940656E-318)
            long r7 = r1.timescale
            r15 = r7
            long r7 = com.google.android.exoplayer2.util.Util.scaleLargeTimestamp(r11, r13, r15)
            com.google.android.exoplayer2.extractor.mp4.TrackSampleTable r0 = new com.google.android.exoplayer2.extractor.mp4.TrackSampleTable
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r0
        L34f:
            int r7 = r1.type
            r10 = 1
            if (r7 != r10) goto L356
            r10 = 1
            goto L358
        L356:
            r10 = r17
        L358:
            int r7 = r0.length
            int[] r7 = new int[r7]
            int r0 = r0.length
            int[] r0 = new int[r0]
            r8 = r17
            r9 = r8
            r11 = r9
            r12 = r11
        L363:
            long[] r13 = r1.editListDurations
            int r15 = r13.length
            if (r8 >= r15) goto L3c2
            long[] r15 = r1.editListMediaTimes
            r16 = r7
            r21 = r8
            r7 = r15[r21]
            r22 = -1
            int r15 = (r7 > r22 ? 1 : (r7 == r22 ? 0 : -1))
            if (r15 == 0) goto L3b2
            r22 = r13[r21]
            r13 = r3
            r37 = r4
            long r3 = r1.timescale
            r24 = r3
            long r3 = r1.movieTimescale
            r26 = r3
            long r3 = com.google.android.exoplayer2.util.Util.scaleLargeTimestamp(r22, r24, r26)
            r15 = 1
            int r20 = com.google.android.exoplayer2.util.Util.binarySearchCeil(r5, r7, r15, r15)
            r16[r21] = r20
            long r7 = r7 + r3
            r3 = r17
            int r4 = com.google.android.exoplayer2.util.Util.binarySearchCeil(r5, r7, r10, r3)
            r0[r21] = r4
        L397:
            r4 = r16[r21]
            r7 = r0[r21]
            if (r4 >= r7) goto L3a7
            r8 = r6[r4]
            r8 = r8 & r15
            if (r8 != 0) goto L3a7
            int r4 = r4 + 1
            r16[r21] = r4
            goto L397
        L3a7:
            int r8 = r7 - r4
            int r11 = r11 + r8
            if (r12 == r4) goto L3ae
            r4 = r15
            goto L3af
        L3ae:
            r4 = r3
        L3af:
            r9 = r9 | r4
            r12 = r7
            goto L3b8
        L3b2:
            r13 = r3
            r37 = r4
            r3 = r17
            r15 = 1
        L3b8:
            int r8 = r21 + 1
            r4 = r37
            r17 = r3
            r3 = r13
            r7 = r16
            goto L363
        L3c2:
            r13 = r3
            r37 = r4
            r16 = r7
            r3 = r17
            r15 = 1
            if (r11 == r14) goto L3ce
            r7 = r15
            goto L3cf
        L3ce:
            r7 = r3
        L3cf:
            r4 = r9 | r7
            if (r4 == 0) goto L3d6
            long[] r7 = new long[r11]
            goto L3d7
        L3d6:
            r7 = r2
        L3d7:
            if (r4 == 0) goto L3df
            int[] r8 = new int[r11]
            r17 = r3
            r3 = r8
            goto L3e2
        L3df:
            r17 = r3
            r3 = r13
        L3e2:
            if (r4 == 0) goto L3e7
            r15 = r17
            goto L3e9
        L3e7:
            r15 = r37
        L3e9:
            if (r4 == 0) goto L3ee
            int[] r8 = new int[r11]
            goto L3ef
        L3ee:
            r8 = r6
        L3ef:
            long[] r9 = new long[r11]
            r10 = r17
            r11 = r10
            r17 = r18
        L3f6:
            long[] r12 = r1.editListDurations
            int r12 = r12.length
            if (r10 >= r12) goto L458
            long[] r12 = r1.editListMediaTimes
            r23 = r12[r10]
            r12 = r16[r10]
            r14 = r0[r10]
            r25 = r0
            if (r4 == 0) goto L412
            int r0 = r14 - r12
            java.lang.System.arraycopy(r2, r12, r7, r11, r0)
            java.lang.System.arraycopy(r13, r12, r3, r11, r0)
            java.lang.System.arraycopy(r6, r12, r8, r11, r0)
        L412:
            if (r12 >= r14) goto L447
            r19 = 1000000(0xf4240, double:4.940656E-318)
            r37 = r2
            r0 = r3
            long r2 = r1.movieTimescale
            r21 = r2
            long r2 = com.google.android.exoplayer2.util.Util.scaleLargeTimestamp(r17, r19, r21)
            r19 = r5[r12]
            long r26 = r19 - r23
            r28 = 1000000(0xf4240, double:4.940656E-318)
            r19 = r2
            long r2 = r1.timescale
            r30 = r2
            long r2 = com.google.android.exoplayer2.util.Util.scaleLargeTimestamp(r26, r28, r30)
            long r2 = r19 + r2
            r9[r11] = r2
            if (r4 == 0) goto L43f
            r2 = r0[r11]
            if (r2 <= r15) goto L43f
            r15 = r13[r12]
        L43f:
            int r11 = r11 + 1
            int r12 = r12 + 1
            r2 = r37
            r3 = r0
            goto L412
        L447:
            r37 = r2
            r0 = r3
            long[] r2 = r1.editListDurations
            r2 = r2[r10]
            long r17 = r17 + r2
            int r10 = r10 + 1
            r2 = r37
            r3 = r0
            r0 = r25
            goto L3f6
        L458:
            r0 = r3
            r19 = 1000000(0xf4240, double:4.940656E-318)
            long r2 = r1.movieTimescale
            r21 = r2
            long r2 = com.google.android.exoplayer2.util.Util.scaleLargeTimestamp(r17, r19, r21)
            r6 = r8
            r34 = r2
            r3 = r0
            r2 = r7
            r7 = r34
            com.google.android.exoplayer2.extractor.mp4.TrackSampleTable r0 = new com.google.android.exoplayer2.extractor.mp4.TrackSampleTable
            r5 = r9
            r4 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r0
        L473:
            com.google.android.exoplayer2.ParserException r0 = new com.google.android.exoplayer2.ParserException
            java.lang.String r1 = "Track has no sample table size information"
            r0.<init>(r1)
            throw r0
    }

    private static com.google.android.exoplayer2.extractor.mp4.AtomParsers.StsdData parseStsd(com.google.android.exoplayer2.util.ParsableByteArray r12, int r13, int r14, java.lang.String r15, com.google.android.exoplayer2.drm.DrmInitData r16, boolean r17) throws com.google.android.exoplayer2.ParserException {
            r0 = 12
            r12.setPosition(r0)
            int r0 = r12.readInt()
            com.google.android.exoplayer2.extractor.mp4.AtomParsers$StsdData r7 = new com.google.android.exoplayer2.extractor.mp4.AtomParsers$StsdData
            r7.<init>(r0)
            r11 = 0
            r10 = r11
        L10:
            if (r10 >= r0) goto L144
            int r3 = r12.getPosition()
            int r4 = r12.readInt()
            if (r4 <= 0) goto L1e
            r1 = 1
            goto L1f
        L1e:
            r1 = r11
        L1f:
            java.lang.String r2 = "childAtomSize should be positive"
            com.google.android.exoplayer2.util.Assertions.checkArgument(r1, r2)
            int r2 = r12.readInt()
            r1 = 1635148593(0x61766331, float:2.840654E20)
            if (r2 == r1) goto L73
            r1 = 1635148595(0x61766333, float:2.8406544E20)
            if (r2 == r1) goto L73
            r1 = 1701733238(0x656e6376, float:7.035987E22)
            if (r2 == r1) goto L73
            r1 = 1836070006(0x6d703476, float:4.646239E27)
            if (r2 == r1) goto L73
            r1 = 1752589105(0x68766331, float:4.6541277E24)
            if (r2 == r1) goto L73
            r1 = 1751479857(0x68657631, float:4.3344087E24)
            if (r2 == r1) goto L73
            r1 = 1932670515(0x73323633, float:1.4119387E31)
            if (r2 == r1) goto L73
            r1 = 1987063864(0x76703038, float:1.21789965E33)
            if (r2 == r1) goto L73
            r1 = 1987063865(0x76703039, float:1.2178997E33)
            if (r2 == r1) goto L73
            r1 = 1635135537(0x61763031, float:2.8383572E20)
            if (r2 == r1) goto L73
            r1 = 1685479798(0x64766176, float:1.8179687E22)
            if (r2 == r1) goto L73
            r1 = 1685479729(0x64766131, float:1.817961E22)
            if (r2 == r1) goto L73
            r1 = 1685481573(0x64766865, float:1.8181686E22)
            if (r2 == r1) goto L73
            r1 = 1685481521(0x64766831, float:1.8181627E22)
            if (r2 == r1) goto L73
            r1 = 1685220713(0x64726d69, float:1.7887984E22)
            if (r2 != r1) goto L7c
        L73:
            r1 = r12
            r5 = r13
            r6 = r14
            r8 = r7
            r9 = r10
            r7 = r16
            goto L137
        L7c:
            r1 = 1836069985(0x6d703461, float:4.6462328E27)
            if (r2 == r1) goto Le5
            r1 = 1701733217(0x656e6361, float:7.0359778E22)
            if (r2 == r1) goto Le5
            r1 = 1633889587(0x61632d33, float:2.6191674E20)
            if (r2 == r1) goto Le5
            r1 = 1700998451(0x65632d33, float:6.7050686E22)
            if (r2 == r1) goto Le5
            r1 = 1633889588(0x61632d34, float:2.6191676E20)
            if (r2 == r1) goto Le5
            r1 = 1685353315(0x64747363, float:1.803728E22)
            if (r2 == r1) goto Le5
            r1 = 1685353317(0x64747365, float:1.8037282E22)
            if (r2 == r1) goto Le5
            r1 = 1685353320(0x64747368, float:1.8037286E22)
            if (r2 == r1) goto Le5
            r1 = 1685353324(0x6474736c, float:1.803729E22)
            if (r2 == r1) goto Le5
            r1 = 1935764850(0x73616d72, float:1.7860208E31)
            if (r2 == r1) goto Le5
            r1 = 1935767394(0x73617762, float:1.7863284E31)
            if (r2 == r1) goto Le5
            r1 = 1819304813(0x6c70636d, float:1.1624469E27)
            if (r2 == r1) goto Le5
            r1 = 1936684916(0x736f7774, float:1.89725E31)
            if (r2 == r1) goto Le5
            r1 = 1953984371(0x74776f73, float:7.841539E31)
            if (r2 == r1) goto Le5
            r1 = 778924083(0x2e6d7033, float:5.3987214E-11)
            if (r2 == r1) goto Le5
            r1 = 1634492771(0x616c6163, float:2.7252807E20)
            if (r2 == r1) goto Le5
            r1 = 1634492791(0x616c6177, float:2.7252842E20)
            if (r2 == r1) goto Le5
            r1 = 1970037111(0x756c6177, float:2.9964816E32)
            if (r2 == r1) goto Le5
            r1 = 1332770163(0x4f707573, float:4.034229E9)
            if (r2 == r1) goto Le5
            r1 = 1716281667(0x664c6143, float:2.4128923E23)
            if (r2 == r1) goto Le5
            r1 = 1685220723(0x64726d73, float:1.7887995E22)
            if (r2 != r1) goto Lee
        Le5:
            r1 = r12
            r5 = r13
            r6 = r15
            r8 = r16
            r9 = r7
            r7 = r17
            goto L132
        Lee:
            r1 = 1414810956(0x54544d4c, float:3.6473196E12)
            if (r2 == r1) goto L116
            r1 = 1954034535(0x74783367, float:7.865797E31)
            if (r2 == r1) goto L116
            r1 = 2004251764(0x77767474, float:4.998699E33)
            if (r2 == r1) goto L116
            r1 = 1937010800(0x73747070, float:1.9366469E31)
            if (r2 == r1) goto L116
            r1 = 1664495672(0x63363038, float:3.360782E21)
            if (r2 == r1) goto L116
            r1 = 1882599480(0x70363038, float:2.2553826E29)
            if (r2 == r1) goto L116
            r1 = 1685220724(0x64726d74, float:1.7887996E22)
            if (r2 == r1) goto L116
            r1 = 1937142900(0x73767474, float:1.9526168E31)
            if (r2 != r1) goto L11a
        L116:
            r1 = r12
            r5 = r13
            r6 = r15
            goto L12e
        L11a:
            r1 = 1667329389(0x63616d6d, float:4.1584024E21)
            if (r2 != r1) goto L13c
            java.lang.String r1 = java.lang.Integer.toString(r13)
            java.lang.String r2 = "application/x-camera-motion"
            r5 = -1
            r6 = 0
            com.google.android.exoplayer2.Format r1 = com.google.android.exoplayer2.Format.createSampleFormat(r1, r2, r6, r5, r6)
            r7.format = r1
            goto L13c
        L12e:
            parseTextSampleEntry(r1, r2, r3, r4, r5, r6, r7)
            goto L13c
        L132:
            parseAudioSampleEntry(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r7 = r9
            goto L13c
        L137:
            parseVideoSampleEntry(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r7 = r8
            r10 = r9
        L13c:
            int r3 = r3 + r4
            r12.setPosition(r3)
            int r10 = r10 + 1
            goto L10
        L144:
            return r7
    }

    private static java.lang.String parseTagc(com.google.android.exoplayer2.util.ParsableByteArray r0, int r1) {
            int r1 = r1 + (-8)
            if (r1 <= 0) goto L9
            java.lang.String r0 = r0.readNullTerminatedString(r1)
            return r0
        L9:
            r0 = 0
            return r0
    }

    private static void parseTextSampleEntry(com.google.android.exoplayer2.util.ParsableByteArray r19, int r20, int r21, int r22, int r23, java.lang.String r24, com.google.android.exoplayer2.extractor.mp4.AtomParsers.StsdData r25) throws com.google.android.exoplayer2.ParserException {
            r0 = r19
            r1 = r20
            r2 = r25
            int r3 = r21 + 16
            r0.setPosition(r3)
            r3 = 1414810956(0x54544d4c, float:3.6473196E12)
            java.lang.String r4 = "application/ttml+xml"
            r5 = 0
            r6 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            if (r1 != r3) goto L1e
        L18:
            r9 = r4
            r18 = r5
            r16 = r6
            goto L65
        L1e:
            r3 = 1954034535(0x74783367, float:7.865797E31)
            if (r1 == r3) goto L56
            r3 = 1685220724(0x64726d74, float:1.7887996E22)
            if (r1 != r3) goto L29
            goto L56
        L29:
            r0 = 2004251764(0x77767474, float:4.998699E33)
            if (r1 == r0) goto L53
            r0 = 1937142900(0x73767474, float:1.9526168E31)
            if (r1 != r0) goto L34
            goto L53
        L34:
            r0 = 1937010800(0x73747070, float:1.9366469E31)
            if (r1 != r0) goto L3c
            r6 = 0
            goto L18
        L3c:
            r0 = 1664495672(0x63363038, float:3.360782E21)
            if (r1 == r0) goto L4d
            r0 = 1882599480(0x70363038, float:2.2553826E29)
            if (r1 != r0) goto L47
            goto L4d
        L47:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        L4d:
            r0 = 1
            r2.requiredSampleTransformation = r0
            java.lang.String r4 = "application/x-mp4-cea-608"
            goto L18
        L53:
            java.lang.String r4 = "application/x-mp4-vtt"
            goto L18
        L56:
            int r1 = r22 + (-16)
            byte[] r3 = new byte[r1]
            r4 = 0
            r0.readBytes(r3, r4, r1)
            java.util.List r5 = java.util.Collections.singletonList(r3)
            java.lang.String r4 = "application/x-quicktime-tx3g"
            goto L18
        L65:
            java.lang.String r8 = java.lang.Integer.toString(r23)
            r14 = -1
            r15 = 0
            r10 = 0
            r11 = -1
            r12 = 0
            r13 = r24
            com.google.android.exoplayer2.Format r0 = com.google.android.exoplayer2.Format.createTextSampleFormat(r8, r9, r10, r11, r12, r13, r14, r15, r16, r18)
            r2.format = r0
            return
    }

    private static com.google.android.exoplayer2.extractor.mp4.AtomParsers.TkhdData parseTkhd(com.google.android.exoplayer2.util.ParsableByteArray r12) {
            r0 = 8
            r12.setPosition(r0)
            int r1 = r12.readInt()
            int r1 = com.google.android.exoplayer2.extractor.mp4.Atom.parseFullAtomVersion(r1)
            r2 = 16
            if (r1 != 0) goto L13
            r3 = r0
            goto L14
        L13:
            r3 = r2
        L14:
            r12.skipBytes(r3)
            int r3 = r12.readInt()
            r4 = 4
            r12.skipBytes(r4)
            int r5 = r12.getPosition()
            if (r1 != 0) goto L26
            r0 = r4
        L26:
            r6 = 0
            r7 = r6
        L28:
            r8 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r7 >= r0) goto L4f
            byte[] r10 = r12.data
            int r11 = r5 + r7
            r10 = r10[r11]
            r11 = -1
            if (r10 == r11) goto L4c
            if (r1 != 0) goto L3f
            long r0 = r12.readUnsignedInt()
            goto L43
        L3f:
            long r0 = r12.readUnsignedLongToLong()
        L43:
            r10 = 0
            int r5 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            if (r5 != 0) goto L4a
            goto L52
        L4a:
            r8 = r0
            goto L52
        L4c:
            int r7 = r7 + 1
            goto L28
        L4f:
            r12.skipBytes(r0)
        L52:
            r12.skipBytes(r2)
            int r0 = r12.readInt()
            int r1 = r12.readInt()
            r12.skipBytes(r4)
            int r2 = r12.readInt()
            int r12 = r12.readInt()
            r4 = -65536(0xffffffffffff0000, float:NaN)
            r5 = 65536(0x10000, float:9.1835E-41)
            if (r0 != 0) goto L77
            if (r1 != r5) goto L77
            if (r2 != r4) goto L77
            if (r12 != 0) goto L77
            r6 = 90
            goto L8c
        L77:
            if (r0 != 0) goto L82
            if (r1 != r4) goto L82
            if (r2 != r5) goto L82
            if (r12 != 0) goto L82
            r6 = 270(0x10e, float:3.78E-43)
            goto L8c
        L82:
            if (r0 != r4) goto L8c
            if (r1 != 0) goto L8c
            if (r2 != 0) goto L8c
            if (r12 != r4) goto L8c
            r6 = 180(0xb4, float:2.52E-43)
        L8c:
            com.google.android.exoplayer2.extractor.mp4.AtomParsers$TkhdData r12 = new com.google.android.exoplayer2.extractor.mp4.AtomParsers$TkhdData
            r12.<init>(r3, r8, r6)
            return r12
    }

    public static com.google.android.exoplayer2.extractor.mp4.Track parseTrak(com.google.android.exoplayer2.extractor.mp4.Atom.ContainerAtom r22, com.google.android.exoplayer2.extractor.mp4.Atom.LeafAtom r23, long r24, com.google.android.exoplayer2.drm.DrmInitData r26, boolean r27, boolean r28) throws com.google.android.exoplayer2.ParserException {
            r0 = r22
            r1 = 1835297121(0x6d646961, float:4.4181236E27)
            com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom r1 = r0.getContainerAtomOfType(r1)
            r2 = 1751411826(0x68646c72, float:4.3148E24)
            com.google.android.exoplayer2.extractor.mp4.Atom$LeafAtom r2 = r1.getLeafAtomOfType(r2)
            com.google.android.exoplayer2.util.ParsableByteArray r2 = r2.data
            int r2 = parseHdlr(r2)
            int r5 = getTrackTypeForHdlr(r2)
            r2 = -1
            r3 = 0
            if (r5 != r2) goto L1f
            return r3
        L1f:
            r2 = 1953196132(0x746b6864, float:7.46037E31)
            com.google.android.exoplayer2.extractor.mp4.Atom$LeafAtom r2 = r0.getLeafAtomOfType(r2)
            com.google.android.exoplayer2.util.ParsableByteArray r2 = r2.data
            com.google.android.exoplayer2.extractor.mp4.AtomParsers$TkhdData r2 = parseTkhd(r2)
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r4 = (r24 > r6 ? 1 : (r24 == r6 ? 0 : -1))
            if (r4 != 0) goto L3d
            long r8 = com.google.android.exoplayer2.extractor.mp4.AtomParsers.TkhdData.access$000(r2)
            r10 = r8
        L3a:
            r4 = r23
            goto L40
        L3d:
            r10 = r24
            goto L3a
        L40:
            com.google.android.exoplayer2.util.ParsableByteArray r4 = r4.data
            long r14 = parseMvhd(r4)
            int r4 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r4 != 0) goto L4c
        L4a:
            r10 = r6
            goto L54
        L4c:
            r12 = 1000000(0xf4240, double:4.940656E-318)
            long r6 = com.google.android.exoplayer2.util.Util.scaleLargeTimestamp(r10, r12, r14)
            goto L4a
        L54:
            r4 = 1835626086(0x6d696e66, float:4.515217E27)
            com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom r4 = r1.getContainerAtomOfType(r4)
            r6 = 1937007212(0x7374626c, float:1.9362132E31)
            com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom r4 = r4.getContainerAtomOfType(r6)
            r6 = 1835296868(0x6d646864, float:4.418049E27)
            com.google.android.exoplayer2.extractor.mp4.Atom$LeafAtom r6 = r1.getLeafAtomOfType(r6)
            com.google.android.exoplayer2.util.ParsableByteArray r6 = r6.data
            android.util.Pair r6 = parseMdhd(r6)
            r7 = 1701604967(0x656c6e67, float:6.978219E22)
            com.google.android.exoplayer2.extractor.mp4.Atom$LeafAtom r1 = r1.getLeafAtomOfType(r7)
            java.lang.String r1 = parseElng(r1)
            if (r1 != 0) goto L80
            java.lang.Object r1 = r6.second
            java.lang.String r1 = (java.lang.String) r1
        L80:
            r19 = r1
            r1 = 1937011556(0x73747364, float:1.9367383E31)
            com.google.android.exoplayer2.extractor.mp4.Atom$LeafAtom r1 = r4.getLeafAtomOfType(r1)
            com.google.android.exoplayer2.util.ParsableByteArray r1 = r1.data
            int r17 = com.google.android.exoplayer2.extractor.mp4.AtomParsers.TkhdData.access$100(r2)
            int r18 = com.google.android.exoplayer2.extractor.mp4.AtomParsers.TkhdData.access$200(r2)
            r20 = r26
            r21 = r28
            r16 = r1
            com.google.android.exoplayer2.extractor.mp4.AtomParsers$StsdData r1 = parseStsd(r16, r17, r18, r19, r20, r21)
            if (r27 != 0) goto Lb7
            r4 = 1701082227(0x65647473, float:6.742798E22)
            com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom r4 = r0.getContainerAtomOfType(r4)
            android.util.Pair r4 = parseEdts(r4)
            java.lang.Object r7 = r4.first
            long[] r7 = (long[]) r7
            java.lang.Object r4 = r4.second
            long[] r4 = (long[]) r4
            r17 = r4
            r16 = r7
            goto Lbb
        Lb7:
            r16 = r3
            r17 = r16
        Lbb:
            r4 = 1969517665(0x75647461, float:2.8960062E32)
            com.google.android.exoplayer2.extractor.mp4.Atom$LeafAtom r4 = r0.getLeafAtomOfType(r4)
            if (r4 == 0) goto L154
            com.google.android.exoplayer2.util.ParsableByteArray r4 = r4.data
            r7 = 8
            r4.setPosition(r7)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r9 = 2143289344(0x7fc00000, float:NaN)
        Ld2:
            int r12 = r4.bytesLeft()
            if (r12 < r7) goto L113
            int r12 = r4.getPosition()
            int r13 = r4.readInt()
            r18 = r3
            int r3 = r4.readInt()
            r7 = 1819632756(0x6c756474, float:1.1866448E27)
            if (r3 != r7) goto Lf9
            r4.setPosition(r12)
            com.google.android.exoplayer2.extractor.mp4.AtomParsers$LudtData r3 = parseLudt(r4)
            if (r3 == 0) goto L10a
            float r9 = r3.getTrackLoudness()
            goto L10a
        Lf9:
            r7 = 1952540515(0x74616763, float:7.1433333E31)
            if (r3 != r7) goto L10a
            java.lang.String r3 = parseTagc(r4, r13)
            r8.append(r3)
            java.lang.String r3 = ","
            r8.append(r3)
        L10a:
            int r12 = r12 + r13
            r4.setPosition(r12)
            r3 = r18
            r7 = 8
            goto Ld2
        L113:
            r18 = r3
            boolean r3 = java.lang.Float.isNaN(r9)
            if (r3 != 0) goto L125
            com.google.android.exoplayer2.Format r3 = r1.format
            if (r3 == 0) goto L125
            com.google.android.exoplayer2.Format r3 = r3.copyWithLoudness(r9)
            r1.format = r3
        L125:
            java.lang.String r3 = r8.toString()
            int r3 = parseRoleFlagsFromTagc(r3)
            com.google.android.exoplayer2.Format r4 = r1.format
            int r4 = r4.roleFlags
            java.lang.String r7 = "parseTrak() preRoleFlags: "
            java.lang.String r9 = " roleFlags: "
            java.lang.String r12 = " tagc: "
            java.lang.StringBuilder r4 = A.e.d(r7, r4, r9, r3, r12)
            r4.append(r8)
            java.lang.String r4 = r4.toString()
            java.lang.String r7 = "AtomParsers"
            com.google.android.exoplayer2.util.Log.d(r7, r4)
            if (r3 == 0) goto L156
            com.google.android.exoplayer2.Format r4 = r1.format
            if (r4 == 0) goto L156
            com.google.android.exoplayer2.Format r3 = r4.copyWithRoleFlags(r3)
            r1.format = r3
            goto L156
        L154:
            r18 = r3
        L156:
            r3 = 1953654118(0x74726566, float:7.6818386E31)
            com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom r0 = r0.getContainerAtomOfType(r3)
            int[] r0 = parseTref(r0)
            com.google.android.exoplayer2.Format r3 = r1.format
            if (r3 != 0) goto L166
            return r18
        L166:
            com.google.android.exoplayer2.extractor.mp4.Track r3 = new com.google.android.exoplayer2.extractor.mp4.Track
            int r4 = com.google.android.exoplayer2.extractor.mp4.AtomParsers.TkhdData.access$100(r2)
            java.lang.Object r2 = r6.first
            java.lang.Long r2 = (java.lang.Long) r2
            long r6 = r2.longValue()
            com.google.android.exoplayer2.Format r12 = r1.format
            int r13 = r1.requiredSampleTransformation
            r8 = r14
            com.google.android.exoplayer2.extractor.mp4.TrackEncryptionBox[] r14 = r1.trackEncryptionBoxes
            int r15 = r1.nalUnitLengthFieldLength
            r18 = r0
            r3.<init>(r4, r5, r6, r8, r10, r12, r13, r14, r15, r16, r17, r18)
            return r3
    }

    private static int[] parseTref(com.google.android.exoplayer2.extractor.mp4.Atom.ContainerAtom r4) {
            r0 = 0
            if (r4 != 0) goto L4
            return r0
        L4:
            r1 = 1667785072(0x63686170, float:4.2866657E21)
            com.google.android.exoplayer2.extractor.mp4.Atom$LeafAtom r4 = r4.getLeafAtomOfType(r1)
            if (r4 != 0) goto Le
            return r0
        Le:
            com.google.android.exoplayer2.util.ParsableByteArray r4 = r4.data
            r1 = 8
            r4.setPosition(r1)
            int r1 = r4.bytesLeft()
            int r1 = r1 / 4
            if (r1 != 0) goto L1e
            return r0
        L1e:
            int[] r0 = new int[r1]
            r2 = 0
        L21:
            if (r2 >= r1) goto L2c
            int r3 = r4.readInt()
            r0[r2] = r3
            int r2 = r2 + 1
            goto L21
        L2c:
            return r0
    }

    public static com.google.android.exoplayer2.metadata.Metadata parseUdta(com.google.android.exoplayer2.extractor.mp4.Atom.LeafAtom r5, boolean r6) {
            r0 = 0
            if (r6 == 0) goto L4
            return r0
        L4:
            com.google.android.exoplayer2.util.ParsableByteArray r5 = r5.data
            r6 = 8
            r5.setPosition(r6)
        Lb:
            int r1 = r5.bytesLeft()
            if (r1 < r6) goto L30
            int r1 = r5.getPosition()
            int r2 = r5.readInt()
            int r3 = r5.readInt()
            r4 = 1835365473(0x6d657461, float:4.4382975E27)
            if (r3 != r4) goto L2b
            r5.setPosition(r1)
            int r1 = r1 + r2
            com.google.android.exoplayer2.metadata.Metadata r5 = parseUdtaMeta(r5, r1)
            return r5
        L2b:
            int r1 = r1 + r2
            r5.setPosition(r1)
            goto Lb
        L30:
            return r0
    }

    private static com.google.android.exoplayer2.metadata.Metadata parseUdtaMeta(com.google.android.exoplayer2.util.ParsableByteArray r4, int r5) {
            r0 = 12
            r4.skipBytes(r0)
        L5:
            int r0 = r4.getPosition()
            if (r0 >= r5) goto L2a
            int r0 = r4.getPosition()
            int r1 = r4.readInt()
            int r2 = r4.readInt()
            r3 = 1768715124(0x696c7374, float:1.7865732E25)
            if (r2 != r3) goto L25
            r4.setPosition(r0)
            int r0 = r0 + r1
            com.google.android.exoplayer2.metadata.Metadata r4 = parseIlst(r4, r0)
            return r4
        L25:
            int r0 = r0 + r1
            r4.setPosition(r0)
            goto L5
        L2a:
            r4 = 0
            return r4
    }

    private static void parseVideoSampleEntry(com.google.android.exoplayer2.util.ParsableByteArray r22, int r23, int r24, int r25, int r26, int r27, com.google.android.exoplayer2.drm.DrmInitData r28, com.google.android.exoplayer2.extractor.mp4.AtomParsers.StsdData r29, int r30) throws com.google.android.exoplayer2.ParserException {
            r0 = r22
            r1 = r23
            r2 = r24
            r3 = r25
            r4 = r28
            r5 = r29
            int r6 = r2 + 16
            r0.setPosition(r6)
            r6 = 16
            r0.skipBytes(r6)
            int r12 = r0.readUnsignedShort()
            int r13 = r0.readUnsignedShort()
            r6 = 50
            r0.skipBytes(r6)
            int r6 = r0.getPosition()
            r7 = 1701733238(0x656e6376, float:7.035987E22)
            r8 = 1685220713(0x64726d69, float:1.7887984E22)
            r9 = 0
            if (r1 == r7) goto L36
            if (r1 != r8) goto L33
            goto L36
        L33:
            r21 = r4
            goto L5e
        L36:
            android.util.Pair r7 = parseSampleEntryEncryptionData(r0, r2, r3)
            if (r7 == 0) goto L5a
            java.lang.Object r1 = r7.first
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            if (r4 != 0) goto L48
            r4 = r9
            goto L52
        L48:
            java.lang.Object r10 = r7.second
            com.google.android.exoplayer2.extractor.mp4.TrackEncryptionBox r10 = (com.google.android.exoplayer2.extractor.mp4.TrackEncryptionBox) r10
            java.lang.String r10 = r10.schemeType
            com.google.android.exoplayer2.drm.DrmInitData r4 = r4.copyWithSchemeType(r10)
        L52:
            com.google.android.exoplayer2.extractor.mp4.TrackEncryptionBox[] r10 = r5.trackEncryptionBoxes
            java.lang.Object r7 = r7.second
            com.google.android.exoplayer2.extractor.mp4.TrackEncryptionBox r7 = (com.google.android.exoplayer2.extractor.mp4.TrackEncryptionBox) r7
            r10[r30] = r7
        L5a:
            r0.setPosition(r6)
            goto L33
        L5e:
            r7 = 1065353216(0x3f800000, float:1.0)
            r10 = -1
            r17 = r7
            r7 = r9
            r15 = r7
            r18 = r15
            r19 = r10
            r10 = 0
        L6a:
            int r11 = r6 - r2
            if (r11 >= r3) goto L197
            r0.setPosition(r6)
            int r11 = r0.getPosition()
            int r14 = r0.readInt()
            if (r14 != 0) goto L85
            int r16 = r0.getPosition()
            int r4 = r16 - r2
            if (r4 != r3) goto L85
            goto L197
        L85:
            if (r14 <= 0) goto L89
            r4 = 1
            goto L8a
        L89:
            r4 = 0
        L8a:
            java.lang.String r8 = "childAtomSize should be positive"
            com.google.android.exoplayer2.util.Assertions.checkArgument(r4, r8)
            int r4 = r0.readInt()
            r8 = 1635148611(0x61766343, float:2.8406573E20)
            if (r4 == r8) goto L9d
            r8 = 1685220713(0x64726d69, float:1.7887984E22)
            if (r4 != r8) goto La0
        L9d:
            r4 = 1
            goto L171
        La0:
            r8 = 1752589123(0x68766343, float:4.6541328E24)
            if (r4 != r8) goto Lc2
            if (r7 != 0) goto La9
            r4 = 1
            goto Laa
        La9:
            r4 = 0
        Laa:
            com.google.android.exoplayer2.util.Assertions.checkState(r4)
            int r11 = r11 + 8
            r0.setPosition(r11)
            com.google.android.exoplayer2.video.HevcConfig r4 = com.google.android.exoplayer2.video.HevcConfig.parse(r0)
            java.util.List<byte[]> r7 = r4.initializationData
            int r4 = r4.nalUnitLengthFieldLength
            r5.nalUnitLengthFieldLength = r4
            java.lang.String r4 = "video/hevc"
        Lbe:
            r15 = r7
        Lbf:
            r7 = r4
            goto L191
        Lc2:
            r8 = 1685480259(0x64766343, float:1.8180206E22)
            if (r4 == r8) goto L166
            r8 = 1685485123(0x64767643, float:1.8185683E22)
            if (r4 != r8) goto Lce
            goto L166
        Lce:
            r8 = 1987076931(0x76706343, float:1.21891066E33)
            if (r4 != r8) goto Le6
            if (r7 != 0) goto Ld7
            r4 = 1
            goto Ld8
        Ld7:
            r4 = 0
        Ld8:
            com.google.android.exoplayer2.util.Assertions.checkState(r4)
            r4 = 1987063864(0x76703038, float:1.21789965E33)
            if (r1 != r4) goto Le3
            java.lang.String r4 = "video/x-vnd.on2.vp8"
            goto Lbf
        Le3:
            java.lang.String r4 = "video/x-vnd.on2.vp9"
            goto Lbf
        Le6:
            r8 = 1635135811(0x61763143, float:2.8384055E20)
            if (r4 != r8) goto Lf6
            if (r7 != 0) goto Lef
            r4 = 1
            goto Lf0
        Lef:
            r4 = 0
        Lf0:
            com.google.android.exoplayer2.util.Assertions.checkState(r4)
            java.lang.String r4 = "video/av01"
            goto Lbf
        Lf6:
            r8 = 1681012275(0x64323633, float:1.3149704E22)
            if (r4 != r8) goto L106
            if (r7 != 0) goto Lff
            r4 = 1
            goto L100
        Lff:
            r4 = 0
        L100:
            com.google.android.exoplayer2.util.Assertions.checkState(r4)
            java.lang.String r4 = "video/3gpp"
            goto Lbf
        L106:
            r8 = 1702061171(0x65736473, float:7.183675E22)
            if (r4 != r8) goto L126
            if (r7 != 0) goto L10f
            r4 = 1
            goto L110
        L10f:
            r4 = 0
        L110:
            com.google.android.exoplayer2.util.Assertions.checkState(r4)
            android.util.Pair r4 = parseEsdsFromParent(r0, r11)
            java.lang.Object r7 = r4.first
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r4 = r4.second
            byte[] r4 = (byte[]) r4
            java.util.List r4 = java.util.Collections.singletonList(r4)
            r15 = r4
            goto L191
        L126:
            r8 = 1885434736(0x70617370, float:2.7909473E29)
            if (r4 != r8) goto L133
            float r4 = parsePaspFromParent(r0, r11)
            r17 = r4
            r10 = 1
            goto L191
        L133:
            r8 = 1937126244(0x73763364, float:1.9506033E31)
            if (r4 != r8) goto L13f
            byte[] r4 = parseProjFromParent(r0, r11, r14)
            r18 = r4
            goto L191
        L13f:
            r8 = 1936995172(0x73743364, float:1.9347576E31)
            if (r4 != r8) goto L191
            int r4 = r0.readUnsignedByte()
            r8 = 3
            r0.skipBytes(r8)
            if (r4 != 0) goto L191
            int r4 = r0.readUnsignedByte()
            if (r4 == 0) goto L163
            r11 = 1
            if (r4 == r11) goto L160
            r11 = 2
            if (r4 == r11) goto L160
            if (r4 == r8) goto L15d
            goto L191
        L15d:
            r19 = r8
            goto L191
        L160:
            r19 = r11
            goto L191
        L163:
            r19 = 0
            goto L191
        L166:
            com.google.android.exoplayer2.video.DolbyVisionConfig r4 = com.google.android.exoplayer2.video.DolbyVisionConfig.parse(r0)
            if (r4 == 0) goto L191
            java.lang.String r9 = r4.codecs
            java.lang.String r7 = "video/dolby-vision"
            goto L191
        L171:
            if (r7 != 0) goto L174
            goto L175
        L174:
            r4 = 0
        L175:
            com.google.android.exoplayer2.util.Assertions.checkState(r4)
            int r11 = r11 + 8
            r0.setPosition(r11)
            com.google.android.exoplayer2.video.AvcConfig r4 = com.google.android.exoplayer2.video.AvcConfig.parse(r0)
            java.util.List<byte[]> r7 = r4.initializationData
            int r8 = r4.nalUnitLengthFieldLength
            r5.nalUnitLengthFieldLength = r8
            if (r10 != 0) goto L18d
            float r4 = r4.pixelWidthAspectRatio
            r17 = r4
        L18d:
            java.lang.String r4 = "video/avc"
            goto Lbe
        L191:
            int r6 = r6 + r14
            r8 = 1685220713(0x64726d69, float:1.7887984E22)
            goto L6a
        L197:
            if (r7 != 0) goto L19a
            return
        L19a:
            java.lang.String r0 = java.lang.Integer.toString(r26)
            r14 = -1082130432(0xffffffffbf800000, float:-1.0)
            r20 = 0
            r10 = -1
            r11 = -1
            r16 = r27
            r8 = r7
            r7 = r0
            com.google.android.exoplayer2.Format r0 = com.google.android.exoplayer2.Format.createVideoSampleFormat(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            r5.format = r0
            return
    }
}
