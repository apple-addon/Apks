package com.google.android.exoplayer2.extractor.mp4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class FragmentedMp4Extractor implements com.google.android.exoplayer2.extractor.Extractor {
    private static final com.google.android.exoplayer2.Format EMSG_FORMAT = null;
    public static final com.google.android.exoplayer2.extractor.ExtractorsFactory FACTORY = null;
    public static final int FLAG_ENABLE_EMSG_TRACK = 4;
    private static final int FLAG_SIDELOADED = 8;
    public static final int FLAG_WORKAROUND_EVERY_VIDEO_FRAME_IS_SYNC_FRAME = 1;
    public static final int FLAG_WORKAROUND_IGNORE_EDIT_LISTS = 16;
    public static final int FLAG_WORKAROUND_IGNORE_TFDT_BOX = 2;
    private static final byte[] PIFF_SAMPLE_ENCRYPTION_BOX_EXTENDED_TYPE = null;
    private static final int SAMPLE_GROUP_TYPE_seig = 1936025959;
    private static final int STATE_READING_ATOM_HEADER = 0;
    private static final int STATE_READING_ATOM_PAYLOAD = 1;
    private static final int STATE_READING_ENCRYPTION_DATA = 2;
    private static final int STATE_READING_SAMPLE_CONTINUE = 4;
    private static final int STATE_READING_SAMPLE_START = 3;
    private static final java.lang.String TAG = "FragmentedMp4Extractor";
    private final com.google.android.exoplayer2.extractor.TrackOutput additionalEmsgTrackOutput;
    private com.google.android.exoplayer2.util.ParsableByteArray atomData;
    private final com.google.android.exoplayer2.util.ParsableByteArray atomHeader;
    private int atomHeaderBytesRead;
    private long atomSize;
    private int atomType;
    private com.google.android.exoplayer2.extractor.TrackOutput[] cea608TrackOutputs;
    private final java.util.List<com.google.android.exoplayer2.Format> closedCaptionFormats;
    private final java.util.ArrayDeque<com.google.android.exoplayer2.extractor.mp4.Atom.ContainerAtom> containerAtoms;
    private com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor.TrackBundle currentTrackBundle;
    private long durationUs;
    private com.google.android.exoplayer2.extractor.TrackOutput[] emsgTrackOutputs;
    private long endOfMdatPosition;
    private final com.google.android.exoplayer2.metadata.emsg.EventMessageEncoder eventMessageEncoder;
    private com.google.android.exoplayer2.extractor.ExtractorOutput extractorOutput;
    private final int flags;
    private boolean haveOutputSeekMap;
    private final com.google.android.exoplayer2.util.ParsableByteArray nalBuffer;
    private final com.google.android.exoplayer2.util.ParsableByteArray nalPrefix;
    private final com.google.android.exoplayer2.util.ParsableByteArray nalStartCode;
    private int parserState;
    private int pendingMetadataSampleBytes;
    private final java.util.ArrayDeque<com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor.MetadataSampleInfo> pendingMetadataSampleInfos;
    private long pendingSeekTimeUs;
    private boolean processSeiNalUnitPayload;
    private int sampleBytesWritten;
    private int sampleCurrentNalBytesRemaining;
    private int sampleSize;
    private final com.google.android.exoplayer2.util.ParsableByteArray scratch;
    private final byte[] scratchBytes;
    private long segmentIndexEarliestPresentationTimeUs;
    private final com.google.android.exoplayer2.extractor.mp4.Track sideloadedTrack;
    private final com.google.android.exoplayer2.util.TimestampAdjuster timestampAdjuster;
    private final android.util.SparseArray<com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor.TrackBundle> trackBundles;

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.annotation.Documented
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class MetadataSampleInfo {
        public final long presentationTimeDeltaUs;
        public final int size;

        public MetadataSampleInfo(long r1, int r3) {
                r0 = this;
                r0.<init>()
                r0.presentationTimeDeltaUs = r1
                r0.size = r3
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class TrackBundle {
        private static final int SINGLE_SUBSAMPLE_ENCRYPTION_DATA_LENGTH = 8;
        public int currentSampleInTrackRun;
        public int currentSampleIndex;
        public int currentTrackRunIndex;
        private final com.google.android.exoplayer2.util.ParsableByteArray defaultInitializationVector;
        public com.google.android.exoplayer2.extractor.mp4.DefaultSampleValues defaultSampleValues;
        private final com.google.android.exoplayer2.util.ParsableByteArray encryptionSignalByte;
        public int firstSampleToOutputIndex;
        public final com.google.android.exoplayer2.extractor.mp4.TrackFragment fragment;
        public final com.google.android.exoplayer2.extractor.TrackOutput output;
        public final com.google.android.exoplayer2.util.ParsableByteArray scratch;
        public com.google.android.exoplayer2.extractor.mp4.Track track;

        public TrackBundle(com.google.android.exoplayer2.extractor.TrackOutput r2) {
                r1 = this;
                r1.<init>()
                r1.output = r2
                com.google.android.exoplayer2.extractor.mp4.TrackFragment r2 = new com.google.android.exoplayer2.extractor.mp4.TrackFragment
                r2.<init>()
                r1.fragment = r2
                com.google.android.exoplayer2.util.ParsableByteArray r2 = new com.google.android.exoplayer2.util.ParsableByteArray
                r2.<init>()
                r1.scratch = r2
                com.google.android.exoplayer2.util.ParsableByteArray r2 = new com.google.android.exoplayer2.util.ParsableByteArray
                r0 = 1
                r2.<init>(r0)
                r1.encryptionSignalByte = r2
                com.google.android.exoplayer2.util.ParsableByteArray r2 = new com.google.android.exoplayer2.util.ParsableByteArray
                r2.<init>()
                r1.defaultInitializationVector = r2
                return
        }

        public static /* synthetic */ void access$000(com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor.TrackBundle r0) {
                r0.skipSampleEncryptionData()
                return
        }

        public static /* synthetic */ com.google.android.exoplayer2.extractor.mp4.TrackEncryptionBox access$100(com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor.TrackBundle r0) {
                com.google.android.exoplayer2.extractor.mp4.TrackEncryptionBox r0 = r0.getEncryptionBoxIfEncrypted()
                return r0
        }

        private com.google.android.exoplayer2.extractor.mp4.TrackEncryptionBox getEncryptionBoxIfEncrypted() {
                r2 = this;
                com.google.android.exoplayer2.extractor.mp4.TrackFragment r0 = r2.fragment
                com.google.android.exoplayer2.extractor.mp4.DefaultSampleValues r1 = r0.header
                int r1 = r1.sampleDescriptionIndex
                com.google.android.exoplayer2.extractor.mp4.TrackEncryptionBox r0 = r0.trackEncryptionBox
                if (r0 == 0) goto Lb
                goto L11
            Lb:
                com.google.android.exoplayer2.extractor.mp4.Track r2 = r2.track
                com.google.android.exoplayer2.extractor.mp4.TrackEncryptionBox r0 = r2.getSampleDescriptionEncryptionBox(r1)
            L11:
                if (r0 == 0) goto L18
                boolean r2 = r0.isEncrypted
                if (r2 == 0) goto L18
                return r0
            L18:
                r2 = 0
                return r2
        }

        private void skipSampleEncryptionData() {
                r2 = this;
                com.google.android.exoplayer2.extractor.mp4.TrackEncryptionBox r0 = r2.getEncryptionBoxIfEncrypted()
                if (r0 != 0) goto L7
                goto L25
            L7:
                com.google.android.exoplayer2.extractor.mp4.TrackFragment r1 = r2.fragment
                com.google.android.exoplayer2.util.ParsableByteArray r1 = r1.sampleEncryptionData
                int r0 = r0.perSampleIvSize
                if (r0 == 0) goto L12
                r1.skipBytes(r0)
            L12:
                com.google.android.exoplayer2.extractor.mp4.TrackFragment r0 = r2.fragment
                int r2 = r2.currentSampleIndex
                boolean r2 = r0.sampleHasSubsampleEncryptionTable(r2)
                if (r2 == 0) goto L25
                int r2 = r1.readUnsignedShort()
                int r2 = r2 * 6
                r1.skipBytes(r2)
            L25:
                return
        }

        public void init(com.google.android.exoplayer2.extractor.mp4.Track r2, com.google.android.exoplayer2.extractor.mp4.DefaultSampleValues r3) {
                r1 = this;
                java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r2)
                com.google.android.exoplayer2.extractor.mp4.Track r0 = (com.google.android.exoplayer2.extractor.mp4.Track) r0
                r1.track = r0
                java.lang.Object r3 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r3)
                com.google.android.exoplayer2.extractor.mp4.DefaultSampleValues r3 = (com.google.android.exoplayer2.extractor.mp4.DefaultSampleValues) r3
                r1.defaultSampleValues = r3
                com.google.android.exoplayer2.extractor.TrackOutput r3 = r1.output
                com.google.android.exoplayer2.Format r2 = r2.format
                r3.format(r2)
                r1.reset()
                return
        }

        public boolean next() {
                r4 = this;
                int r0 = r4.currentSampleIndex
                r1 = 1
                int r0 = r0 + r1
                r4.currentSampleIndex = r0
                int r0 = r4.currentSampleInTrackRun
                int r0 = r0 + r1
                r4.currentSampleInTrackRun = r0
                com.google.android.exoplayer2.extractor.mp4.TrackFragment r2 = r4.fragment
                int[] r2 = r2.trunLength
                int r3 = r4.currentTrackRunIndex
                r2 = r2[r3]
                if (r0 != r2) goto L1c
                int r3 = r3 + r1
                r4.currentTrackRunIndex = r3
                r0 = 0
                r4.currentSampleInTrackRun = r0
                return r0
            L1c:
                return r1
        }

        public int outputSampleEncryptionData(int r11, int r12) {
                r10 = this;
                com.google.android.exoplayer2.extractor.mp4.TrackEncryptionBox r0 = r10.getEncryptionBoxIfEncrypted()
                r1 = 0
                if (r0 != 0) goto L8
                return r1
            L8:
                int r2 = r0.perSampleIvSize
                if (r2 == 0) goto L11
                com.google.android.exoplayer2.extractor.mp4.TrackFragment r0 = r10.fragment
                com.google.android.exoplayer2.util.ParsableByteArray r0 = r0.sampleEncryptionData
                goto L1f
            L11:
                byte[] r0 = r0.defaultInitializationVector
                com.google.android.exoplayer2.util.ParsableByteArray r2 = r10.defaultInitializationVector
                int r3 = r0.length
                r2.reset(r0, r3)
                com.google.android.exoplayer2.util.ParsableByteArray r2 = r10.defaultInitializationVector
                int r0 = r0.length
                r9 = r2
                r2 = r0
                r0 = r9
            L1f:
                com.google.android.exoplayer2.extractor.mp4.TrackFragment r3 = r10.fragment
                int r4 = r10.currentSampleIndex
                boolean r3 = r3.sampleHasSubsampleEncryptionTable(r4)
                r4 = 1
                if (r3 != 0) goto L2f
                if (r12 == 0) goto L2d
                goto L2f
            L2d:
                r5 = r1
                goto L30
            L2f:
                r5 = r4
            L30:
                com.google.android.exoplayer2.util.ParsableByteArray r6 = r10.encryptionSignalByte
                byte[] r7 = r6.data
                if (r5 == 0) goto L39
                r8 = 128(0x80, float:1.8E-43)
                goto L3a
            L39:
                r8 = r1
            L3a:
                r8 = r8 | r2
                byte r8 = (byte) r8
                r7[r1] = r8
                r6.setPosition(r1)
                com.google.android.exoplayer2.extractor.TrackOutput r6 = r10.output
                com.google.android.exoplayer2.util.ParsableByteArray r7 = r10.encryptionSignalByte
                r6.sampleData(r7, r4)
                com.google.android.exoplayer2.extractor.TrackOutput r6 = r10.output
                r6.sampleData(r0, r2)
                if (r5 != 0) goto L51
                int r2 = r2 + r4
                return r2
            L51:
                r0 = 6
                r5 = 3
                r6 = 2
                r7 = 8
                if (r3 != 0) goto L96
                com.google.android.exoplayer2.util.ParsableByteArray r3 = r10.scratch
                r3.reset(r7)
                com.google.android.exoplayer2.util.ParsableByteArray r3 = r10.scratch
                byte[] r8 = r3.data
                r8[r1] = r1
                r8[r4] = r4
                int r1 = r12 >> 8
                r1 = r1 & 255(0xff, float:3.57E-43)
                byte r1 = (byte) r1
                r8[r6] = r1
                r12 = r12 & 255(0xff, float:3.57E-43)
                byte r12 = (byte) r12
                r8[r5] = r12
                int r12 = r11 >> 24
                r12 = r12 & 255(0xff, float:3.57E-43)
                byte r12 = (byte) r12
                r1 = 4
                r8[r1] = r12
                int r12 = r11 >> 16
                r12 = r12 & 255(0xff, float:3.57E-43)
                byte r12 = (byte) r12
                r1 = 5
                r8[r1] = r12
                int r12 = r11 >> 8
                r12 = r12 & 255(0xff, float:3.57E-43)
                byte r12 = (byte) r12
                r8[r0] = r12
                r11 = r11 & 255(0xff, float:3.57E-43)
                byte r11 = (byte) r11
                r12 = 7
                r8[r12] = r11
                com.google.android.exoplayer2.extractor.TrackOutput r10 = r10.output
                r10.sampleData(r3, r7)
                int r2 = r2 + 9
                return r2
            L96:
                com.google.android.exoplayer2.extractor.mp4.TrackFragment r11 = r10.fragment
                com.google.android.exoplayer2.util.ParsableByteArray r11 = r11.sampleEncryptionData
                int r3 = r11.readUnsignedShort()
                r8 = -2
                r11.skipBytes(r8)
                int r3 = r3 * r0
                int r3 = r3 + r6
                if (r12 == 0) goto Ld0
                com.google.android.exoplayer2.util.ParsableByteArray r0 = r10.scratch
                r0.reset(r3)
                com.google.android.exoplayer2.util.ParsableByteArray r0 = r10.scratch
                byte[] r8 = r11.data
                r0.readBytes(r8, r1, r3)
                r11.skipBytes(r3)
                com.google.android.exoplayer2.util.ParsableByteArray r11 = r10.scratch
                byte[] r0 = r11.data
                r1 = r0[r6]
                r1 = r1 & 255(0xff, float:3.57E-43)
                int r1 = r1 << r7
                r7 = r0[r5]
                r7 = r7 & 255(0xff, float:3.57E-43)
                r1 = r1 | r7
                int r1 = r1 + r12
                int r12 = r1 >> 8
                r12 = r12 & 255(0xff, float:3.57E-43)
                byte r12 = (byte) r12
                r0[r6] = r12
                r12 = r1 & 255(0xff, float:3.57E-43)
                byte r12 = (byte) r12
                r0[r5] = r12
            Ld0:
                com.google.android.exoplayer2.extractor.TrackOutput r10 = r10.output
                r10.sampleData(r11, r3)
                int r2 = r2 + r4
                int r2 = r2 + r3
                return r2
        }

        public void reset() {
                r1 = this;
                com.google.android.exoplayer2.extractor.mp4.TrackFragment r0 = r1.fragment
                r0.reset()
                r0 = 0
                r1.currentSampleIndex = r0
                r1.currentTrackRunIndex = r0
                r1.currentSampleInTrackRun = r0
                r1.firstSampleToOutputIndex = r0
                return
        }

        public void seek(long r4) {
                r3 = this;
                long r4 = com.google.android.exoplayer2.C.usToMs(r4)
                int r0 = r3.currentSampleIndex
            L6:
                com.google.android.exoplayer2.extractor.mp4.TrackFragment r1 = r3.fragment
                int r2 = r1.sampleCount
                if (r0 >= r2) goto L21
                long r1 = r1.getSamplePresentationTime(r0)
                int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
                if (r1 >= 0) goto L21
                com.google.android.exoplayer2.extractor.mp4.TrackFragment r1 = r3.fragment
                boolean[] r1 = r1.sampleIsSyncFrameTable
                boolean r1 = r1[r0]
                if (r1 == 0) goto L1e
                r3.firstSampleToOutputIndex = r0
            L1e:
                int r0 = r0 + 1
                goto L6
            L21:
                return
        }

        public void updateDrmInitData(com.google.android.exoplayer2.drm.DrmInitData r3) {
                r2 = this;
                com.google.android.exoplayer2.extractor.mp4.Track r0 = r2.track
                com.google.android.exoplayer2.extractor.mp4.TrackFragment r1 = r2.fragment
                com.google.android.exoplayer2.extractor.mp4.DefaultSampleValues r1 = r1.header
                int r1 = r1.sampleDescriptionIndex
                com.google.android.exoplayer2.extractor.mp4.TrackEncryptionBox r0 = r0.getSampleDescriptionEncryptionBox(r1)
                if (r0 == 0) goto L11
                java.lang.String r0 = r0.schemeType
                goto L12
            L11:
                r0 = 0
            L12:
                com.google.android.exoplayer2.extractor.TrackOutput r1 = r2.output
                com.google.android.exoplayer2.extractor.mp4.Track r2 = r2.track
                com.google.android.exoplayer2.Format r2 = r2.format
                com.google.android.exoplayer2.drm.DrmInitData r3 = r3.copyWithSchemeType(r0)
                com.google.android.exoplayer2.Format r2 = r2.copyWithDrmInitData(r3)
                r1.format(r2)
                return
        }
    }

    static {
            J3.H r0 = new J3.H
            r0.<init>()
            com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor.FACTORY = r0
            r0 = 16
            byte[] r0 = new byte[r0]
            r0 = {x0020: FILL_ARRAY_DATA , data: [-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12} // fill-array
            com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor.PIFF_SAMPLE_ENCRYPTION_BOX_EXTENDED_TYPE = r0
            java.lang.String r0 = "application/x-emsg"
            r1 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r3 = 0
            com.google.android.exoplayer2.Format r0 = com.google.android.exoplayer2.Format.createSampleFormat(r3, r0, r1)
            com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor.EMSG_FORMAT = r0
            return
    }

    public FragmentedMp4Extractor() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            return
    }

    public FragmentedMp4Extractor(int r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public FragmentedMp4Extractor(int r3, com.google.android.exoplayer2.util.TimestampAdjuster r4) {
            r2 = this;
            r0 = 0
            java.util.List r1 = java.util.Collections.EMPTY_LIST
            r2.<init>(r3, r4, r0, r1)
            return
    }

    public FragmentedMp4Extractor(int r2, com.google.android.exoplayer2.util.TimestampAdjuster r3, com.google.android.exoplayer2.extractor.mp4.Track r4) {
            r1 = this;
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r1.<init>(r2, r3, r4, r0)
            return
    }

    public FragmentedMp4Extractor(int r7, com.google.android.exoplayer2.util.TimestampAdjuster r8, com.google.android.exoplayer2.extractor.mp4.Track r9, java.util.List<com.google.android.exoplayer2.Format> r10) {
            r6 = this;
            r5 = 0
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public FragmentedMp4Extractor(int r2, com.google.android.exoplayer2.util.TimestampAdjuster r3, com.google.android.exoplayer2.extractor.mp4.Track r4, java.util.List<com.google.android.exoplayer2.Format> r5, com.google.android.exoplayer2.extractor.TrackOutput r6) {
            r1 = this;
            r1.<init>()
            if (r4 == 0) goto L8
            r0 = 8
            goto L9
        L8:
            r0 = 0
        L9:
            r2 = r2 | r0
            r1.flags = r2
            r1.timestampAdjuster = r3
            r1.sideloadedTrack = r4
            java.util.List r2 = java.util.Collections.unmodifiableList(r5)
            r1.closedCaptionFormats = r2
            r1.additionalEmsgTrackOutput = r6
            com.google.android.exoplayer2.metadata.emsg.EventMessageEncoder r2 = new com.google.android.exoplayer2.metadata.emsg.EventMessageEncoder
            r2.<init>()
            r1.eventMessageEncoder = r2
            com.google.android.exoplayer2.util.ParsableByteArray r2 = new com.google.android.exoplayer2.util.ParsableByteArray
            r3 = 16
            r2.<init>(r3)
            r1.atomHeader = r2
            com.google.android.exoplayer2.util.ParsableByteArray r2 = new com.google.android.exoplayer2.util.ParsableByteArray
            byte[] r4 = com.google.android.exoplayer2.util.NalUnitUtil.NAL_START_CODE
            r2.<init>(r4)
            r1.nalStartCode = r2
            com.google.android.exoplayer2.util.ParsableByteArray r2 = new com.google.android.exoplayer2.util.ParsableByteArray
            r4 = 5
            r2.<init>(r4)
            r1.nalPrefix = r2
            com.google.android.exoplayer2.util.ParsableByteArray r2 = new com.google.android.exoplayer2.util.ParsableByteArray
            r2.<init>()
            r1.nalBuffer = r2
            byte[] r2 = new byte[r3]
            r1.scratchBytes = r2
            com.google.android.exoplayer2.util.ParsableByteArray r3 = new com.google.android.exoplayer2.util.ParsableByteArray
            r3.<init>(r2)
            r1.scratch = r3
            java.util.ArrayDeque r2 = new java.util.ArrayDeque
            r2.<init>()
            r1.containerAtoms = r2
            java.util.ArrayDeque r2 = new java.util.ArrayDeque
            r2.<init>()
            r1.pendingMetadataSampleInfos = r2
            android.util.SparseArray r2 = new android.util.SparseArray
            r2.<init>()
            r1.trackBundles = r2
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r1.durationUs = r2
            r1.pendingSeekTimeUs = r2
            r1.segmentIndexEarliestPresentationTimeUs = r2
            r1.enterReadingAtomHeaderState()
            return
    }

    public static /* synthetic */ com.google.android.exoplayer2.extractor.Extractor[] a() {
            com.google.android.exoplayer2.extractor.Extractor[] r0 = lambda$static$0()
            return r0
    }

    private static void applyChapterTrackRoles(android.util.SparseArray<com.google.android.exoplayer2.extractor.mp4.Track> r7) {
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r1 = 0
            r2 = r1
        L7:
            int r3 = r7.size()
            if (r2 >= r3) goto L2a
            java.lang.Object r3 = r7.valueAt(r2)
            com.google.android.exoplayer2.extractor.mp4.Track r3 = (com.google.android.exoplayer2.extractor.mp4.Track) r3
            int[] r3 = r3.chapterTrackIds
            if (r3 == 0) goto L27
            int r4 = r3.length
            r5 = r1
        L19:
            if (r5 >= r4) goto L27
            r6 = r3[r5]
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r0.add(r6)
            int r5 = r5 + 1
            goto L19
        L27:
            int r2 = r2 + 1
            goto L7
        L2a:
            boolean r2 = r0.isEmpty()
            if (r2 != 0) goto L5c
        L30:
            int r2 = r7.size()
            if (r1 >= r2) goto L5c
            java.lang.Object r2 = r7.valueAt(r1)
            com.google.android.exoplayer2.extractor.mp4.Track r2 = (com.google.android.exoplayer2.extractor.mp4.Track) r2
            int r3 = r2.f52515id
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            boolean r3 = r0.contains(r3)
            if (r3 == 0) goto L59
            com.google.android.exoplayer2.Format r3 = r2.format
            int r4 = r3.roleFlags
            r4 = r4 | 16384(0x4000, float:2.2959E-41)
            com.google.android.exoplayer2.Format r3 = r3.copyWithRoleFlags(r4)
            com.google.android.exoplayer2.extractor.mp4.Track r2 = r2.copyWithFormat(r3)
            r7.setValueAt(r1, r2)
        L59:
            int r1 = r1 + 1
            goto L30
        L5c:
            return
    }

    private void enterReadingAtomHeaderState() {
            r1 = this;
            r0 = 0
            r1.parserState = r0
            r1.atomHeaderBytesRead = r0
            return
    }

    private com.google.android.exoplayer2.extractor.mp4.DefaultSampleValues getDefaultSampleValues(android.util.SparseArray<com.google.android.exoplayer2.extractor.mp4.DefaultSampleValues> r2, int r3) {
            r1 = this;
            int r1 = r2.size()
            r0 = 1
            if (r1 != r0) goto Lf
            r1 = 0
            java.lang.Object r1 = r2.valueAt(r1)
            com.google.android.exoplayer2.extractor.mp4.DefaultSampleValues r1 = (com.google.android.exoplayer2.extractor.mp4.DefaultSampleValues) r1
            return r1
        Lf:
            java.lang.Object r1 = r2.get(r3)
            com.google.android.exoplayer2.extractor.mp4.DefaultSampleValues r1 = (com.google.android.exoplayer2.extractor.mp4.DefaultSampleValues) r1
            java.lang.Object r1 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r1)
            com.google.android.exoplayer2.extractor.mp4.DefaultSampleValues r1 = (com.google.android.exoplayer2.extractor.mp4.DefaultSampleValues) r1
            return r1
    }

    private static com.google.android.exoplayer2.drm.DrmInitData getDrmInitDataFromAtoms(java.util.List<com.google.android.exoplayer2.extractor.mp4.Atom.LeafAtom> r8) {
            int r0 = r8.size()
            r1 = 0
            r2 = 0
            r3 = r1
        L7:
            if (r2 >= r0) goto L3c
            java.lang.Object r4 = r8.get(r2)
            com.google.android.exoplayer2.extractor.mp4.Atom$LeafAtom r4 = (com.google.android.exoplayer2.extractor.mp4.Atom.LeafAtom) r4
            int r5 = r4.type
            r6 = 1886614376(0x70737368, float:3.013775E29)
            if (r5 != r6) goto L39
            if (r3 != 0) goto L1d
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
        L1d:
            com.google.android.exoplayer2.util.ParsableByteArray r4 = r4.data
            byte[] r4 = r4.data
            java.util.UUID r5 = com.google.android.exoplayer2.extractor.mp4.PsshAtomUtil.parseUuid(r4)
            if (r5 != 0) goto L2f
            java.lang.String r4 = "FragmentedMp4Extractor"
            java.lang.String r5 = "Skipped pssh atom (failed to extract uuid)"
            com.google.android.exoplayer2.util.Log.w(r4, r5)
            goto L39
        L2f:
            com.google.android.exoplayer2.drm.DrmInitData$SchemeData r6 = new com.google.android.exoplayer2.drm.DrmInitData$SchemeData
            java.lang.String r7 = "video/mp4"
            r6.<init>(r5, r7, r4)
            r3.add(r6)
        L39:
            int r2 = r2 + 1
            goto L7
        L3c:
            if (r3 != 0) goto L3f
            return r1
        L3f:
            com.google.android.exoplayer2.drm.DrmInitData r8 = new com.google.android.exoplayer2.drm.DrmInitData
            r8.<init>(r3)
            return r8
    }

    private static com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor.TrackBundle getNextFragmentRun(android.util.SparseArray<com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor.TrackBundle> r9) {
            int r0 = r9.size()
            r1 = 0
            r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r4 = 0
        Lb:
            if (r4 >= r0) goto L29
            java.lang.Object r5 = r9.valueAt(r4)
            com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor$TrackBundle r5 = (com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor.TrackBundle) r5
            int r6 = r5.currentTrackRunIndex
            com.google.android.exoplayer2.extractor.mp4.TrackFragment r7 = r5.fragment
            int r8 = r7.trunCount
            if (r6 != r8) goto L1c
            goto L26
        L1c:
            long[] r7 = r7.trunDataPosition
            r6 = r7[r6]
            int r8 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r8 >= 0) goto L26
            r1 = r5
            r2 = r6
        L26:
            int r4 = r4 + 1
            goto Lb
        L29:
            return r1
    }

    private static com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor.TrackBundle getTrackBundle(android.util.SparseArray<com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor.TrackBundle> r2, int r3) {
            int r0 = r2.size()
            r1 = 1
            if (r0 != r1) goto Lf
            r3 = 0
            java.lang.Object r2 = r2.valueAt(r3)
            com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor$TrackBundle r2 = (com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor.TrackBundle) r2
            return r2
        Lf:
            java.lang.Object r2 = r2.get(r3)
            com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor$TrackBundle r2 = (com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor.TrackBundle) r2
            return r2
    }

    private static /* synthetic */ com.google.android.exoplayer2.extractor.Extractor[] lambda$static$0() {
            com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor r0 = new com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor
            r0.<init>()
            r1 = 1
            com.google.android.exoplayer2.extractor.Extractor[] r1 = new com.google.android.exoplayer2.extractor.Extractor[r1]
            r2 = 0
            r1[r2] = r0
            return r1
    }

    private void maybeInitExtraTracks() {
            r8 = this;
            com.google.android.exoplayer2.extractor.TrackOutput[] r0 = r8.emsgTrackOutputs
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L43
            r0 = 2
            com.google.android.exoplayer2.extractor.TrackOutput[] r0 = new com.google.android.exoplayer2.extractor.TrackOutput[r0]
            r8.emsgTrackOutputs = r0
            com.google.android.exoplayer2.extractor.TrackOutput r3 = r8.additionalEmsgTrackOutput
            if (r3 == 0) goto L13
            r0[r1] = r3
            r3 = r2
            goto L14
        L13:
            r3 = r1
        L14:
            int r4 = r8.flags
            r5 = 4
            r4 = r4 & r5
            if (r4 == 0) goto L2b
            int r4 = r3 + 1
            com.google.android.exoplayer2.extractor.ExtractorOutput r6 = r8.extractorOutput
            android.util.SparseArray<com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor$TrackBundle> r7 = r8.trackBundles
            int r7 = r7.size()
            com.google.android.exoplayer2.extractor.TrackOutput r5 = r6.track(r7, r5)
            r0[r3] = r5
            r3 = r4
        L2b:
            com.google.android.exoplayer2.extractor.TrackOutput[] r0 = r8.emsgTrackOutputs
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r3)
            com.google.android.exoplayer2.extractor.TrackOutput[] r0 = (com.google.android.exoplayer2.extractor.TrackOutput[]) r0
            r8.emsgTrackOutputs = r0
            int r3 = r0.length
            r4 = r1
        L37:
            if (r4 >= r3) goto L43
            r5 = r0[r4]
            com.google.android.exoplayer2.Format r6 = com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor.EMSG_FORMAT
            r5.format(r6)
            int r4 = r4 + 1
            goto L37
        L43:
            com.google.android.exoplayer2.extractor.TrackOutput[] r0 = r8.cea608TrackOutputs
            if (r0 != 0) goto L77
            java.util.List<com.google.android.exoplayer2.Format> r0 = r8.closedCaptionFormats
            int r0 = r0.size()
            com.google.android.exoplayer2.extractor.TrackOutput[] r0 = new com.google.android.exoplayer2.extractor.TrackOutput[r0]
            r8.cea608TrackOutputs = r0
        L51:
            com.google.android.exoplayer2.extractor.TrackOutput[] r0 = r8.cea608TrackOutputs
            int r0 = r0.length
            if (r1 >= r0) goto L77
            com.google.android.exoplayer2.extractor.ExtractorOutput r0 = r8.extractorOutput
            android.util.SparseArray<com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor$TrackBundle> r3 = r8.trackBundles
            int r3 = r3.size()
            int r3 = r3 + r2
            int r3 = r3 + r1
            r4 = 3
            com.google.android.exoplayer2.extractor.TrackOutput r0 = r0.track(r3, r4)
            java.util.List<com.google.android.exoplayer2.Format> r3 = r8.closedCaptionFormats
            java.lang.Object r3 = r3.get(r1)
            com.google.android.exoplayer2.Format r3 = (com.google.android.exoplayer2.Format) r3
            r0.format(r3)
            com.google.android.exoplayer2.extractor.TrackOutput[] r3 = r8.cea608TrackOutputs
            r3[r1] = r0
            int r1 = r1 + 1
            goto L51
        L77:
            return
    }

    private void onContainerAtomRead(com.google.android.exoplayer2.extractor.mp4.Atom.ContainerAtom r3) throws com.google.android.exoplayer2.ParserException {
            r2 = this;
            int r0 = r3.type
            r1 = 1836019574(0x6d6f6f76, float:4.631354E27)
            if (r0 != r1) goto Lb
            r2.onMoovContainerAtomRead(r3)
            return
        Lb:
            r1 = 1836019558(0x6d6f6f66, float:4.6313494E27)
            if (r0 != r1) goto L14
            r2.onMoofContainerAtomRead(r3)
            return
        L14:
            java.util.ArrayDeque<com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom> r0 = r2.containerAtoms
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L27
            java.util.ArrayDeque<com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom> r2 = r2.containerAtoms
            java.lang.Object r2 = r2.peek()
            com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom r2 = (com.google.android.exoplayer2.extractor.mp4.Atom.ContainerAtom) r2
            r2.add(r3)
        L27:
            return
    }

    private void onEmsgLeafAtomRead(com.google.android.exoplayer2.util.ParsableByteArray r23) {
            r22 = this;
            r0 = r22
            r1 = r23
            com.google.android.exoplayer2.extractor.TrackOutput[] r2 = r0.emsgTrackOutputs
            if (r2 == 0) goto L10e
            int r2 = r2.length
            if (r2 != 0) goto Ld
            goto L10e
        Ld:
            r2 = 8
            r1.setPosition(r2)
            int r2 = r1.readInt()
            int r2 = com.google.android.exoplayer2.extractor.mp4.Atom.parseFullAtomVersion(r2)
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r2 == 0) goto L66
            r5 = 1
            if (r2 == r5) goto L2c
            java.lang.String r0 = "Skipping unsupported emsg version: "
            java.lang.String r1 = "FragmentedMp4Extractor"
            J3.C1344j.g(r2, r0, r1)
            return
        L2c:
            long r9 = r1.readUnsignedInt()
            long r5 = r1.readUnsignedLongToLong()
            r7 = 1000000(0xf4240, double:4.940656E-318)
            long r11 = com.google.android.exoplayer2.util.Util.scaleLargeTimestamp(r5, r7, r9)
            long r5 = r1.readUnsignedInt()
            r7 = 1000(0x3e8, double:4.94E-321)
            long r5 = com.google.android.exoplayer2.util.Util.scaleLargeTimestamp(r5, r7, r9)
            long r7 = r1.readUnsignedInt()
            java.lang.String r2 = r1.readNullTerminatedString()
            java.lang.Object r2 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r2)
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r9 = r1.readNullTerminatedString()
            java.lang.Object r9 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r9)
            java.lang.String r9 = (java.lang.String) r9
            r17 = r5
            r19 = r7
            r5 = r3
        L62:
            r15 = r2
            r16 = r9
            goto La7
        L66:
            java.lang.String r2 = r1.readNullTerminatedString()
            java.lang.Object r2 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r2)
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r5 = r1.readNullTerminatedString()
            java.lang.Object r5 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r5)
            r9 = r5
            java.lang.String r9 = (java.lang.String) r9
            long r14 = r1.readUnsignedInt()
            long r10 = r1.readUnsignedInt()
            r12 = 1000000(0xf4240, double:4.940656E-318)
            long r5 = com.google.android.exoplayer2.util.Util.scaleLargeTimestamp(r10, r12, r14)
            long r7 = r0.segmentIndexEarliestPresentationTimeUs
            int r10 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r10 == 0) goto L92
            long r7 = r7 + r5
            goto L93
        L92:
            r7 = r3
        L93:
            long r10 = r1.readUnsignedInt()
            r12 = 1000(0x3e8, double:4.94E-321)
            long r10 = com.google.android.exoplayer2.util.Util.scaleLargeTimestamp(r10, r12, r14)
            long r12 = r1.readUnsignedInt()
            r17 = r10
            r19 = r12
            r11 = r7
            goto L62
        La7:
            int r2 = r1.bytesLeft()
            byte[] r2 = new byte[r2]
            int r7 = r1.bytesLeft()
            r8 = 0
            r1.readBytes(r2, r8, r7)
            com.google.android.exoplayer2.metadata.emsg.EventMessage r14 = new com.google.android.exoplayer2.metadata.emsg.EventMessage
            r21 = r2
            r14.<init>(r15, r16, r17, r19, r21)
            com.google.android.exoplayer2.util.ParsableByteArray r1 = new com.google.android.exoplayer2.util.ParsableByteArray
            com.google.android.exoplayer2.metadata.emsg.EventMessageEncoder r2 = r0.eventMessageEncoder
            byte[] r2 = r2.encode(r14)
            r1.<init>(r2)
            int r2 = r1.bytesLeft()
            com.google.android.exoplayer2.extractor.TrackOutput[] r7 = r0.emsgTrackOutputs
            int r9 = r7.length
            r10 = r8
        Lcf:
            if (r10 >= r9) goto Ldc
            r13 = r7[r10]
            r1.setPosition(r8)
            r13.sampleData(r1, r2)
            int r10 = r10 + 1
            goto Lcf
        Ldc:
            int r1 = (r11 > r3 ? 1 : (r11 == r3 ? 0 : -1))
            if (r1 != 0) goto Lf0
            java.util.ArrayDeque<com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor$MetadataSampleInfo> r1 = r0.pendingMetadataSampleInfos
            com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor$MetadataSampleInfo r3 = new com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor$MetadataSampleInfo
            r3.<init>(r5, r2)
            r1.addLast(r3)
            int r1 = r0.pendingMetadataSampleBytes
            int r1 = r1 + r2
            r0.pendingMetadataSampleBytes = r1
            return
        Lf0:
            com.google.android.exoplayer2.util.TimestampAdjuster r1 = r0.timestampAdjuster
            if (r1 == 0) goto Lf8
            long r11 = r1.adjustSampleTimestamp(r11)
        Lf8:
            r14 = r11
            com.google.android.exoplayer2.extractor.TrackOutput[] r0 = r0.emsgTrackOutputs
            int r1 = r0.length
        Lfc:
            if (r8 >= r1) goto L10e
            r13 = r0[r8]
            r18 = 0
            r19 = 0
            r16 = 1
            r17 = r2
            r13.sampleMetadata(r14, r16, r17, r18, r19)
            int r8 = r8 + 1
            goto Lfc
        L10e:
            return
    }

    private void onLeafAtomRead(com.google.android.exoplayer2.extractor.mp4.Atom.LeafAtom r3, long r4) throws com.google.android.exoplayer2.ParserException {
            r2 = this;
            java.util.ArrayDeque<com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom> r0 = r2.containerAtoms
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L14
            java.util.ArrayDeque<com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom> r2 = r2.containerAtoms
            java.lang.Object r2 = r2.peek()
            com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom r2 = (com.google.android.exoplayer2.extractor.mp4.Atom.ContainerAtom) r2
            r2.add(r3)
            return
        L14:
            int r0 = r3.type
            r1 = 1936286840(0x73696478, float:1.8491255E31)
            if (r0 != r1) goto L38
            com.google.android.exoplayer2.util.ParsableByteArray r3 = r3.data
            android.util.Pair r3 = parseSidx(r3, r4)
            java.lang.Object r4 = r3.first
            java.lang.Long r4 = (java.lang.Long) r4
            long r4 = r4.longValue()
            r2.segmentIndexEarliestPresentationTimeUs = r4
            com.google.android.exoplayer2.extractor.ExtractorOutput r4 = r2.extractorOutput
            java.lang.Object r3 = r3.second
            com.google.android.exoplayer2.extractor.SeekMap r3 = (com.google.android.exoplayer2.extractor.SeekMap) r3
            r4.seekMap(r3)
            r3 = 1
            r2.haveOutputSeekMap = r3
            return
        L38:
            r4 = 1701671783(0x656d7367, float:7.0083103E22)
            if (r0 != r4) goto L42
            com.google.android.exoplayer2.util.ParsableByteArray r3 = r3.data
            r2.onEmsgLeafAtomRead(r3)
        L42:
            return
    }

    private void onMoofContainerAtomRead(com.google.android.exoplayer2.extractor.mp4.Atom.ContainerAtom r8) throws com.google.android.exoplayer2.ParserException {
            r7 = this;
            android.util.SparseArray<com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor$TrackBundle> r0 = r7.trackBundles
            int r1 = r7.flags
            byte[] r2 = r7.scratchBytes
            parseMoof(r8, r0, r1, r2)
            java.util.List<com.google.android.exoplayer2.extractor.mp4.Atom$LeafAtom> r8 = r8.leafChildren
            com.google.android.exoplayer2.drm.DrmInitData r8 = getDrmInitDataFromAtoms(r8)
            r0 = 0
            if (r8 == 0) goto L29
            android.util.SparseArray<com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor$TrackBundle> r1 = r7.trackBundles
            int r1 = r1.size()
            r2 = r0
        L19:
            if (r2 >= r1) goto L29
            android.util.SparseArray<com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor$TrackBundle> r3 = r7.trackBundles
            java.lang.Object r3 = r3.valueAt(r2)
            com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor$TrackBundle r3 = (com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor.TrackBundle) r3
            r3.updateDrmInitData(r8)
            int r2 = r2 + 1
            goto L19
        L29:
            long r1 = r7.pendingSeekTimeUs
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r8 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r8 == 0) goto L4e
            android.util.SparseArray<com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor$TrackBundle> r8 = r7.trackBundles
            int r8 = r8.size()
        L3a:
            if (r0 >= r8) goto L4c
            android.util.SparseArray<com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor$TrackBundle> r1 = r7.trackBundles
            java.lang.Object r1 = r1.valueAt(r0)
            com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor$TrackBundle r1 = (com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor.TrackBundle) r1
            long r5 = r7.pendingSeekTimeUs
            r1.seek(r5)
            int r0 = r0 + 1
            goto L3a
        L4c:
            r7.pendingSeekTimeUs = r3
        L4e:
            return
    }

    private void onMoovContainerAtomRead(com.google.android.exoplayer2.extractor.mp4.Atom.ContainerAtom r14) throws com.google.android.exoplayer2.ParserException {
            r13 = this;
            com.google.android.exoplayer2.extractor.mp4.Track r0 = r13.sideloadedTrack
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L8
            r0 = r2
            goto L9
        L8:
            r0 = r1
        L9:
            java.lang.String r3 = "Unexpected moov box."
            com.google.android.exoplayer2.util.Assertions.checkState(r0, r3)
            java.util.List<com.google.android.exoplayer2.extractor.mp4.Atom$LeafAtom> r0 = r14.leafChildren
            com.google.android.exoplayer2.drm.DrmInitData r7 = getDrmInitDataFromAtoms(r0)
            r0 = 1836475768(0x6d766578, float:4.7659988E27)
            com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom r0 = r14.getContainerAtomOfType(r0)
            android.util.SparseArray r10 = new android.util.SparseArray
            r10.<init>()
            java.util.List<com.google.android.exoplayer2.extractor.mp4.Atom$LeafAtom> r3 = r0.leafChildren
            int r3 = r3.size()
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5 = r4
            r4 = r1
        L2d:
            if (r4 >= r3) goto L62
            java.util.List<com.google.android.exoplayer2.extractor.mp4.Atom$LeafAtom> r8 = r0.leafChildren
            java.lang.Object r8 = r8.get(r4)
            com.google.android.exoplayer2.extractor.mp4.Atom$LeafAtom r8 = (com.google.android.exoplayer2.extractor.mp4.Atom.LeafAtom) r8
            int r9 = r8.type
            r11 = 1953654136(0x74726578, float:7.6818474E31)
            if (r9 != r11) goto L54
            com.google.android.exoplayer2.util.ParsableByteArray r8 = r8.data
            android.util.Pair r8 = parseTrex(r8)
            java.lang.Object r9 = r8.first
            java.lang.Integer r9 = (java.lang.Integer) r9
            int r9 = r9.intValue()
            java.lang.Object r8 = r8.second
            com.google.android.exoplayer2.extractor.mp4.DefaultSampleValues r8 = (com.google.android.exoplayer2.extractor.mp4.DefaultSampleValues) r8
            r10.put(r9, r8)
            goto L5f
        L54:
            r11 = 1835362404(0x6d656864, float:4.4373917E27)
            if (r9 != r11) goto L5f
            com.google.android.exoplayer2.util.ParsableByteArray r5 = r8.data
            long r5 = parseMehd(r5)
        L5f:
            int r4 = r4 + 1
            goto L2d
        L62:
            android.util.SparseArray r0 = new android.util.SparseArray
            r0.<init>()
            java.util.List<com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom> r3 = r14.containerChildren
            int r11 = r3.size()
            r12 = r1
        L6e:
            if (r12 >= r11) goto La2
            java.util.List<com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom> r3 = r14.containerChildren
            java.lang.Object r3 = r3.get(r12)
            com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom r3 = (com.google.android.exoplayer2.extractor.mp4.Atom.ContainerAtom) r3
            int r4 = r3.type
            r8 = 1953653099(0x7472616b, float:7.681346E31)
            if (r4 != r8) goto L9f
            r4 = 1836476516(0x6d766864, float:4.7662196E27)
            com.google.android.exoplayer2.extractor.mp4.Atom$LeafAtom r4 = r14.getLeafAtomOfType(r4)
            int r8 = r13.flags
            r8 = r8 & 16
            if (r8 == 0) goto L8e
            r8 = r2
            goto L8f
        L8e:
            r8 = r1
        L8f:
            r9 = 0
            com.google.android.exoplayer2.extractor.mp4.Track r3 = com.google.android.exoplayer2.extractor.mp4.AtomParsers.parseTrak(r3, r4, r5, r7, r8, r9)
            com.google.android.exoplayer2.extractor.mp4.Track r3 = r13.modifyTrack(r3)
            if (r3 == 0) goto L9f
            int r4 = r3.f52515id
            r0.put(r4, r3)
        L9f:
            int r12 = r12 + 1
            goto L6e
        La2:
            applyChapterTrackRoles(r0)
            int r14 = r0.size()
            android.util.SparseArray<com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor$TrackBundle> r3 = r13.trackBundles
            int r3 = r3.size()
            if (r3 != 0) goto Lec
        Lb1:
            if (r1 >= r14) goto Le3
            java.lang.Object r2 = r0.valueAt(r1)
            com.google.android.exoplayer2.extractor.mp4.Track r2 = (com.google.android.exoplayer2.extractor.mp4.Track) r2
            com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor$TrackBundle r3 = new com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor$TrackBundle
            com.google.android.exoplayer2.extractor.ExtractorOutput r4 = r13.extractorOutput
            int r5 = r2.type
            com.google.android.exoplayer2.extractor.TrackOutput r4 = r4.track(r1, r5)
            r3.<init>(r4)
            int r4 = r2.f52515id
            com.google.android.exoplayer2.extractor.mp4.DefaultSampleValues r4 = r13.getDefaultSampleValues(r10, r4)
            r3.init(r2, r4)
            android.util.SparseArray<com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor$TrackBundle> r4 = r13.trackBundles
            int r5 = r2.f52515id
            r4.put(r5, r3)
            long r3 = r13.durationUs
            long r5 = r2.durationUs
            long r2 = java.lang.Math.max(r3, r5)
            r13.durationUs = r2
            int r1 = r1 + 1
            goto Lb1
        Le3:
            r13.maybeInitExtraTracks()
            com.google.android.exoplayer2.extractor.ExtractorOutput r13 = r13.extractorOutput
            r13.endTracks()
            return
        Lec:
            android.util.SparseArray<com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor$TrackBundle> r3 = r13.trackBundles
            int r3 = r3.size()
            if (r3 != r14) goto Lf5
            goto Lf6
        Lf5:
            r2 = r1
        Lf6:
            com.google.android.exoplayer2.util.Assertions.checkState(r2)
        Lf9:
            if (r1 >= r14) goto L117
            java.lang.Object r2 = r0.valueAt(r1)
            com.google.android.exoplayer2.extractor.mp4.Track r2 = (com.google.android.exoplayer2.extractor.mp4.Track) r2
            android.util.SparseArray<com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor$TrackBundle> r3 = r13.trackBundles
            int r4 = r2.f52515id
            java.lang.Object r3 = r3.get(r4)
            com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor$TrackBundle r3 = (com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor.TrackBundle) r3
            int r4 = r2.f52515id
            com.google.android.exoplayer2.extractor.mp4.DefaultSampleValues r4 = r13.getDefaultSampleValues(r10, r4)
            r3.init(r2, r4)
            int r1 = r1 + 1
            goto Lf9
        L117:
            return
    }

    private void outputPendingMetadataSamples(long r12) {
            r11 = this;
        L0:
            java.util.ArrayDeque<com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor$MetadataSampleInfo> r0 = r11.pendingMetadataSampleInfos
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L38
            java.util.ArrayDeque<com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor$MetadataSampleInfo> r0 = r11.pendingMetadataSampleInfos
            java.lang.Object r0 = r0.removeFirst()
            com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor$MetadataSampleInfo r0 = (com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor.MetadataSampleInfo) r0
            int r1 = r11.pendingMetadataSampleBytes
            int r2 = r0.size
            int r1 = r1 - r2
            r11.pendingMetadataSampleBytes = r1
            long r1 = r0.presentationTimeDeltaUs
            long r1 = r1 + r12
            com.google.android.exoplayer2.util.TimestampAdjuster r3 = r11.timestampAdjuster
            if (r3 == 0) goto L22
            long r1 = r3.adjustSampleTimestamp(r1)
        L22:
            r4 = r1
            com.google.android.exoplayer2.extractor.TrackOutput[] r1 = r11.emsgTrackOutputs
            int r2 = r1.length
            r3 = 0
            r10 = r3
        L28:
            if (r10 >= r2) goto L0
            r3 = r1[r10]
            int r7 = r0.size
            int r8 = r11.pendingMetadataSampleBytes
            r9 = 0
            r6 = 1
            r3.sampleMetadata(r4, r6, r7, r8, r9)
            int r10 = r10 + 1
            goto L28
        L38:
            return
    }

    private static long parseMehd(com.google.android.exoplayer2.util.ParsableByteArray r2) {
            r0 = 8
            r2.setPosition(r0)
            int r0 = r2.readInt()
            int r0 = com.google.android.exoplayer2.extractor.mp4.Atom.parseFullAtomVersion(r0)
            if (r0 != 0) goto L14
            long r0 = r2.readUnsignedInt()
            return r0
        L14:
            long r0 = r2.readUnsignedLongToLong()
            return r0
    }

    private static void parseMoof(com.google.android.exoplayer2.extractor.mp4.Atom.ContainerAtom r5, android.util.SparseArray<com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor.TrackBundle> r6, int r7, byte[] r8) throws com.google.android.exoplayer2.ParserException {
            java.util.List<com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom> r0 = r5.containerChildren
            int r0 = r0.size()
            r1 = 0
        L7:
            if (r1 >= r0) goto L1e
            java.util.List<com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom> r2 = r5.containerChildren
            java.lang.Object r2 = r2.get(r1)
            com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom r2 = (com.google.android.exoplayer2.extractor.mp4.Atom.ContainerAtom) r2
            int r3 = r2.type
            r4 = 1953653094(0x74726166, float:7.6813435E31)
            if (r3 != r4) goto L1b
            parseTraf(r2, r6, r7, r8)
        L1b:
            int r1 = r1 + 1
            goto L7
        L1e:
            return
    }

    private static void parseSaio(com.google.android.exoplayer2.util.ParsableByteArray r5, com.google.android.exoplayer2.extractor.mp4.TrackFragment r6) throws com.google.android.exoplayer2.ParserException {
            r0 = 8
            r5.setPosition(r0)
            int r1 = r5.readInt()
            int r2 = com.google.android.exoplayer2.extractor.mp4.Atom.parseFullAtomFlags(r1)
            r3 = 1
            r2 = r2 & r3
            if (r2 != r3) goto L14
            r5.skipBytes(r0)
        L14:
            int r0 = r5.readUnsignedIntToInt()
            if (r0 != r3) goto L2f
            int r0 = com.google.android.exoplayer2.extractor.mp4.Atom.parseFullAtomVersion(r1)
            long r1 = r6.auxiliaryDataPosition
            if (r0 != 0) goto L27
            long r3 = r5.readUnsignedInt()
            goto L2b
        L27:
            long r3 = r5.readUnsignedLongToLong()
        L2b:
            long r1 = r1 + r3
            r6.auxiliaryDataPosition = r1
            return
        L2f:
            com.google.android.exoplayer2.ParserException r5 = new com.google.android.exoplayer2.ParserException
            java.lang.String r6 = "Unexpected saio entry count: "
            java.lang.String r6 = F9.c.a(r0, r6)
            r5.<init>(r6)
            throw r5
    }

    private static void parseSaiz(com.google.android.exoplayer2.extractor.mp4.TrackEncryptionBox r7, com.google.android.exoplayer2.util.ParsableByteArray r8, com.google.android.exoplayer2.extractor.mp4.TrackFragment r9) throws com.google.android.exoplayer2.ParserException {
            int r7 = r7.perSampleIvSize
            r0 = 8
            r8.setPosition(r0)
            int r1 = r8.readInt()
            int r1 = com.google.android.exoplayer2.extractor.mp4.Atom.parseFullAtomFlags(r1)
            r2 = 1
            r1 = r1 & r2
            if (r1 != r2) goto L16
            r8.skipBytes(r0)
        L16:
            int r0 = r8.readUnsignedByte()
            int r1 = r8.readUnsignedIntToInt()
            int r3 = r9.sampleCount
            if (r1 > r3) goto L49
            r3 = 0
            if (r0 != 0) goto L3a
            boolean[] r0 = r9.sampleHasSubsampleEncryptionTable
            r4 = r3
            r5 = r4
        L29:
            if (r4 >= r1) goto L45
            int r6 = r8.readUnsignedByte()
            int r5 = r5 + r6
            if (r6 <= r7) goto L34
            r6 = r2
            goto L35
        L34:
            r6 = r3
        L35:
            r0[r4] = r6
            int r4 = r4 + 1
            goto L29
        L3a:
            if (r0 <= r7) goto L3d
            goto L3e
        L3d:
            r2 = r3
        L3e:
            int r5 = r0 * r1
            boolean[] r7 = r9.sampleHasSubsampleEncryptionTable
            java.util.Arrays.fill(r7, r3, r1, r2)
        L45:
            r9.initEncryptionData(r5)
            return
        L49:
            com.google.android.exoplayer2.ParserException r7 = new com.google.android.exoplayer2.ParserException
            java.lang.String r8 = "Length mismatch: "
            java.lang.String r0 = ", "
            java.lang.StringBuilder r8 = J3.C1334e.c(r1, r8, r0)
            int r9 = r9.sampleCount
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
    }

    private static void parseSenc(com.google.android.exoplayer2.util.ParsableByteArray r4, int r5, com.google.android.exoplayer2.extractor.mp4.TrackFragment r6) throws com.google.android.exoplayer2.ParserException {
            int r5 = r5 + 8
            r4.setPosition(r5)
            int r5 = r4.readInt()
            int r5 = com.google.android.exoplayer2.extractor.mp4.Atom.parseFullAtomFlags(r5)
            r0 = r5 & 1
            if (r0 != 0) goto L61
            r5 = r5 & 2
            r0 = 0
            if (r5 == 0) goto L18
            r5 = 1
            goto L19
        L18:
            r5 = r0
        L19:
            int r1 = r4.readUnsignedIntToInt()
            java.lang.String r2 = "parseSenc: sampleCount"
            java.lang.String r3 = " out.sampleCount "
            java.lang.StringBuilder r2 = J3.C1334e.c(r1, r2, r3)
            int r3 = r6.sampleCount
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "FragmentedMp4Extractor"
            com.google.android.exoplayer2.util.Log.d(r3, r2)
            if (r1 != 0) goto L36
            return
        L36:
            int r2 = r6.sampleCount
            if (r1 != r2) goto L4a
            boolean[] r2 = r6.sampleHasSubsampleEncryptionTable
            java.util.Arrays.fill(r2, r0, r1, r5)
            int r5 = r4.bytesLeft()
            r6.initEncryptionData(r5)
            r6.fillEncryptionData(r4)
            return
        L4a:
            com.google.android.exoplayer2.ParserException r4 = new com.google.android.exoplayer2.ParserException
            java.lang.String r5 = "Length mismatch: "
            java.lang.String r0 = ", "
            java.lang.StringBuilder r5 = J3.C1334e.c(r1, r5, r0)
            int r6 = r6.sampleCount
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        L61:
            com.google.android.exoplayer2.ParserException r4 = new com.google.android.exoplayer2.ParserException
            java.lang.String r5 = "Overriding TrackEncryptionBox parameters is unsupported."
            r4.<init>(r5)
            throw r4
    }

    private static void parseSenc(com.google.android.exoplayer2.util.ParsableByteArray r1, com.google.android.exoplayer2.extractor.mp4.TrackFragment r2) throws com.google.android.exoplayer2.ParserException {
            r0 = 0
            parseSenc(r1, r0, r2)
            return
    }

    private static void parseSgpd(com.google.android.exoplayer2.util.ParsableByteArray r16, com.google.android.exoplayer2.util.ParsableByteArray r17, java.lang.String r18, com.google.android.exoplayer2.extractor.mp4.TrackFragment r19) throws com.google.android.exoplayer2.ParserException {
            r0 = r16
            r1 = r17
            r2 = r19
            r3 = 8
            r0.setPosition(r3)
            int r4 = r0.readInt()
            int r5 = r0.readInt()
            r6 = 1936025959(0x73656967, float:1.817587E31)
            if (r5 == r6) goto L19
            goto L7a
        L19:
            int r4 = com.google.android.exoplayer2.extractor.mp4.Atom.parseFullAtomVersion(r4)
            r5 = 4
            r7 = 1
            if (r4 != r7) goto L24
            r0.skipBytes(r5)
        L24:
            int r0 = r0.readInt()
            if (r0 != r7) goto La9
            r1.setPosition(r3)
            int r0 = r1.readInt()
            int r3 = r1.readInt()
            if (r3 == r6) goto L38
            goto L7a
        L38:
            int r0 = com.google.android.exoplayer2.extractor.mp4.Atom.parseFullAtomVersion(r0)
            if (r0 != r7) goto L51
            long r3 = r1.readUnsignedInt()
            r8 = 0
            int r0 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r0 == 0) goto L49
            goto L57
        L49:
            com.google.android.exoplayer2.ParserException r0 = new com.google.android.exoplayer2.ParserException
            java.lang.String r1 = "Variable length description in sgpd found (unsupported)"
            r0.<init>(r1)
            throw r0
        L51:
            r3 = 2
            if (r0 < r3) goto L57
            r1.skipBytes(r5)
        L57:
            long r3 = r1.readUnsignedInt()
            r8 = 1
            int r0 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r0 != 0) goto La1
            r1.skipBytes(r7)
            int r0 = r1.readUnsignedByte()
            r3 = r0 & 240(0xf0, float:3.36E-43)
            int r13 = r3 >> 4
            r14 = r0 & 15
            int r0 = r1.readUnsignedByte()
            r3 = 0
            if (r0 != r7) goto L77
            r9 = r7
            goto L78
        L77:
            r9 = r3
        L78:
            if (r9 != 0) goto L7b
        L7a:
            return
        L7b:
            int r11 = r1.readUnsignedByte()
            r0 = 16
            byte[] r12 = new byte[r0]
            r1.readBytes(r12, r3, r0)
            if (r11 != 0) goto L93
            int r0 = r1.readUnsignedByte()
            byte[] r4 = new byte[r0]
            r1.readBytes(r4, r3, r0)
        L91:
            r15 = r4
            goto L95
        L93:
            r4 = 0
            goto L91
        L95:
            r2.definesEncryptionData = r7
            com.google.android.exoplayer2.extractor.mp4.TrackEncryptionBox r8 = new com.google.android.exoplayer2.extractor.mp4.TrackEncryptionBox
            r10 = r18
            r8.<init>(r9, r10, r11, r12, r13, r14, r15)
            r2.trackEncryptionBox = r8
            return
        La1:
            com.google.android.exoplayer2.ParserException r0 = new com.google.android.exoplayer2.ParserException
            java.lang.String r1 = "Entry count in sgpd != 1 (unsupported)."
            r0.<init>(r1)
            throw r0
        La9:
            com.google.android.exoplayer2.ParserException r0 = new com.google.android.exoplayer2.ParserException
            java.lang.String r1 = "Entry count in sbgp != 1 (unsupported)."
            r0.<init>(r1)
            throw r0
    }

    private static android.util.Pair<java.lang.Long, com.google.android.exoplayer2.extractor.ChunkIndex> parseSidx(com.google.android.exoplayer2.util.ParsableByteArray r22, long r23) throws com.google.android.exoplayer2.ParserException {
            r0 = r22
            r1 = 8
            r0.setPosition(r1)
            int r1 = r0.readInt()
            int r1 = com.google.android.exoplayer2.extractor.mp4.Atom.parseFullAtomVersion(r1)
            r2 = 4
            r0.skipBytes(r2)
            long r7 = r0.readUnsignedInt()
            if (r1 != 0) goto L25
            long r3 = r0.readUnsignedInt()
            long r5 = r0.readUnsignedInt()
        L21:
            long r5 = r5 + r23
            r9 = r5
            goto L2e
        L25:
            long r3 = r0.readUnsignedLongToLong()
            long r5 = r0.readUnsignedLongToLong()
            goto L21
        L2e:
            r5 = 1000000(0xf4240, double:4.940656E-318)
            long r11 = com.google.android.exoplayer2.util.Util.scaleLargeTimestamp(r3, r5, r7)
            r1 = 2
            r0.skipBytes(r1)
            int r1 = r0.readUnsignedShort()
            int[] r13 = new int[r1]
            long[] r14 = new long[r1]
            long[] r15 = new long[r1]
            long[] r5 = new long[r1]
            r6 = 0
            r16 = r9
            r18 = r11
            r9 = r6
        L4b:
            if (r9 >= r1) goto L88
            int r6 = r0.readInt()
            r10 = -2147483648(0xffffffff80000000, float:-0.0)
            r10 = r10 & r6
            if (r10 != 0) goto L80
            long r20 = r0.readUnsignedInt()
            r10 = 2147483647(0x7fffffff, float:NaN)
            r6 = r6 & r10
            r13[r9] = r6
            r14[r9] = r16
            r5[r9] = r18
            long r3 = r3 + r20
            r10 = r5
            r5 = 1000000(0xf4240, double:4.940656E-318)
            long r18 = com.google.android.exoplayer2.util.Util.scaleLargeTimestamp(r3, r5, r7)
            r5 = r10[r9]
            long r5 = r18 - r5
            r15[r9] = r5
            r0.skipBytes(r2)
            r5 = r13[r9]
            long r5 = (long) r5
            long r16 = r16 + r5
            int r9 = r9 + 1
            r5 = r10
            goto L4b
        L80:
            com.google.android.exoplayer2.ParserException r0 = new com.google.android.exoplayer2.ParserException
            java.lang.String r1 = "Unhandled indirect reference"
            r0.<init>(r1)
            throw r0
        L88:
            r10 = r5
            java.lang.Long r0 = java.lang.Long.valueOf(r11)
            com.google.android.exoplayer2.extractor.ChunkIndex r1 = new com.google.android.exoplayer2.extractor.ChunkIndex
            r1.<init>(r13, r14, r15, r10)
            android.util.Pair r0 = android.util.Pair.create(r0, r1)
            return r0
    }

    private static long parseTfdt(com.google.android.exoplayer2.util.ParsableByteArray r2) {
            r0 = 8
            r2.setPosition(r0)
            int r0 = r2.readInt()
            int r0 = com.google.android.exoplayer2.extractor.mp4.Atom.parseFullAtomVersion(r0)
            r1 = 1
            if (r0 != r1) goto L15
            long r0 = r2.readUnsignedLongToLong()
            return r0
        L15:
            long r0 = r2.readUnsignedInt()
            return r0
    }

    private static com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor.TrackBundle parseTfhd(com.google.android.exoplayer2.util.ParsableByteArray r5, android.util.SparseArray<com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor.TrackBundle> r6) {
            r0 = 8
            r5.setPosition(r0)
            int r0 = r5.readInt()
            int r0 = com.google.android.exoplayer2.extractor.mp4.Atom.parseFullAtomFlags(r0)
            int r1 = r5.readInt()
            com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor$TrackBundle r6 = getTrackBundle(r6, r1)
            if (r6 != 0) goto L19
            r5 = 0
            return r5
        L19:
            r1 = r0 & 1
            if (r1 == 0) goto L27
            long r1 = r5.readUnsignedLongToLong()
            com.google.android.exoplayer2.extractor.mp4.TrackFragment r3 = r6.fragment
            r3.dataPosition = r1
            r3.auxiliaryDataPosition = r1
        L27:
            com.google.android.exoplayer2.extractor.mp4.DefaultSampleValues r1 = r6.defaultSampleValues
            r2 = r0 & 2
            if (r2 == 0) goto L34
            int r2 = r5.readUnsignedIntToInt()
            int r2 = r2 + (-1)
            goto L36
        L34:
            int r2 = r1.sampleDescriptionIndex
        L36:
            r3 = r0 & 8
            if (r3 == 0) goto L3f
            int r3 = r5.readUnsignedIntToInt()
            goto L41
        L3f:
            int r3 = r1.duration
        L41:
            r4 = r0 & 16
            if (r4 == 0) goto L4a
            int r4 = r5.readUnsignedIntToInt()
            goto L4c
        L4a:
            int r4 = r1.size
        L4c:
            r0 = r0 & 32
            if (r0 == 0) goto L55
            int r5 = r5.readUnsignedIntToInt()
            goto L57
        L55:
            int r5 = r1.flags
        L57:
            com.google.android.exoplayer2.extractor.mp4.TrackFragment r0 = r6.fragment
            com.google.android.exoplayer2.extractor.mp4.DefaultSampleValues r1 = new com.google.android.exoplayer2.extractor.mp4.DefaultSampleValues
            r1.<init>(r2, r3, r4, r5)
            r0.header = r1
            return r6
    }

    private static void parseTraf(com.google.android.exoplayer2.extractor.mp4.Atom.ContainerAtom r5, android.util.SparseArray<com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor.TrackBundle> r6, int r7, byte[] r8) throws com.google.android.exoplayer2.ParserException {
            r0 = 1952868452(0x74666864, float:7.301914E31)
            com.google.android.exoplayer2.extractor.mp4.Atom$LeafAtom r0 = r5.getLeafAtomOfType(r0)
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r0.data
            com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor$TrackBundle r6 = parseTfhd(r0, r6)
            if (r6 != 0) goto L11
            goto La5
        L11:
            com.google.android.exoplayer2.extractor.mp4.TrackFragment r0 = r6.fragment
            long r1 = r0.nextFragmentDecodeTime
            r6.reset()
            r3 = 1952867444(0x74666474, float:7.3014264E31)
            com.google.android.exoplayer2.extractor.mp4.Atom$LeafAtom r4 = r5.getLeafAtomOfType(r3)
            if (r4 == 0) goto L2f
            r4 = r7 & 2
            if (r4 != 0) goto L2f
            com.google.android.exoplayer2.extractor.mp4.Atom$LeafAtom r1 = r5.getLeafAtomOfType(r3)
            com.google.android.exoplayer2.util.ParsableByteArray r1 = r1.data
            long r1 = parseTfdt(r1)
        L2f:
            parseTruns(r5, r6, r1, r7)
            com.google.android.exoplayer2.extractor.mp4.Track r6 = r6.track
            com.google.android.exoplayer2.extractor.mp4.DefaultSampleValues r7 = r0.header
            int r7 = r7.sampleDescriptionIndex
            com.google.android.exoplayer2.extractor.mp4.TrackEncryptionBox r6 = r6.getSampleDescriptionEncryptionBox(r7)
            r7 = 1935763834(0x7361697a, float:1.785898E31)
            com.google.android.exoplayer2.extractor.mp4.Atom$LeafAtom r7 = r5.getLeafAtomOfType(r7)
            if (r7 == 0) goto L4a
            com.google.android.exoplayer2.util.ParsableByteArray r7 = r7.data
            parseSaiz(r6, r7, r0)
        L4a:
            r7 = 1935763823(0x7361696f, float:1.7858967E31)
            com.google.android.exoplayer2.extractor.mp4.Atom$LeafAtom r7 = r5.getLeafAtomOfType(r7)
            if (r7 == 0) goto L58
            com.google.android.exoplayer2.util.ParsableByteArray r7 = r7.data
            parseSaio(r7, r0)
        L58:
            r7 = 1936027235(0x73656e63, float:1.8177412E31)
            com.google.android.exoplayer2.extractor.mp4.Atom$LeafAtom r7 = r5.getLeafAtomOfType(r7)
            if (r7 == 0) goto L66
            com.google.android.exoplayer2.util.ParsableByteArray r7 = r7.data
            parseSenc(r7, r0)
        L66:
            r7 = 1935828848(0x73626770, float:1.7937577E31)
            com.google.android.exoplayer2.extractor.mp4.Atom$LeafAtom r7 = r5.getLeafAtomOfType(r7)
            r1 = 1936158820(0x73677064, float:1.8336489E31)
            com.google.android.exoplayer2.extractor.mp4.Atom$LeafAtom r1 = r5.getLeafAtomOfType(r1)
            if (r7 == 0) goto L85
            if (r1 == 0) goto L85
            com.google.android.exoplayer2.util.ParsableByteArray r7 = r7.data
            com.google.android.exoplayer2.util.ParsableByteArray r1 = r1.data
            if (r6 == 0) goto L81
            java.lang.String r6 = r6.schemeType
            goto L82
        L81:
            r6 = 0
        L82:
            parseSgpd(r7, r1, r6, r0)
        L85:
            java.util.List<com.google.android.exoplayer2.extractor.mp4.Atom$LeafAtom> r6 = r5.leafChildren
            int r6 = r6.size()
            r7 = 0
        L8c:
            if (r7 >= r6) goto La5
            java.util.List<com.google.android.exoplayer2.extractor.mp4.Atom$LeafAtom> r1 = r5.leafChildren
            java.lang.Object r1 = r1.get(r7)
            com.google.android.exoplayer2.extractor.mp4.Atom$LeafAtom r1 = (com.google.android.exoplayer2.extractor.mp4.Atom.LeafAtom) r1
            int r2 = r1.type
            r3 = 1970628964(0x75756964, float:3.1109627E32)
            if (r2 != r3) goto La2
            com.google.android.exoplayer2.util.ParsableByteArray r1 = r1.data
            parseUuid(r1, r0, r8)
        La2:
            int r7 = r7 + 1
            goto L8c
        La5:
            return
    }

    private static android.util.Pair<java.lang.Integer, com.google.android.exoplayer2.extractor.mp4.DefaultSampleValues> parseTrex(com.google.android.exoplayer2.util.ParsableByteArray r5) {
            r0 = 12
            r5.setPosition(r0)
            int r0 = r5.readInt()
            int r1 = r5.readUnsignedIntToInt()
            int r1 = r1 + (-1)
            int r2 = r5.readUnsignedIntToInt()
            int r3 = r5.readUnsignedIntToInt()
            int r5 = r5.readInt()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            com.google.android.exoplayer2.extractor.mp4.DefaultSampleValues r4 = new com.google.android.exoplayer2.extractor.mp4.DefaultSampleValues
            r4.<init>(r1, r2, r3, r5)
            android.util.Pair r5 = android.util.Pair.create(r0, r4)
            return r5
    }

    private static int parseTrun(com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor.TrackBundle r27, int r28, long r29, int r31, com.google.android.exoplayer2.util.ParsableByteArray r32, int r33) {
            r0 = r27
            r1 = 8
            r2 = r32
            r2.setPosition(r1)
            int r1 = r2.readInt()
            int r1 = com.google.android.exoplayer2.extractor.mp4.Atom.parseFullAtomFlags(r1)
            com.google.android.exoplayer2.extractor.mp4.Track r3 = r0.track
            com.google.android.exoplayer2.extractor.mp4.TrackFragment r0 = r0.fragment
            com.google.android.exoplayer2.extractor.mp4.DefaultSampleValues r4 = r0.header
            int[] r5 = r0.trunLength
            int r6 = r2.readUnsignedIntToInt()
            r5[r28] = r6
            long[] r5 = r0.trunDataPosition
            long r6 = r0.dataPosition
            r5[r28] = r6
            r8 = r1 & 1
            if (r8 == 0) goto L31
            int r8 = r2.readInt()
            long r8 = (long) r8
            long r6 = r6 + r8
            r5[r28] = r6
        L31:
            r5 = r1 & 4
            r6 = 0
            r7 = 1
            if (r5 == 0) goto L39
            r5 = r7
            goto L3a
        L39:
            r5 = r6
        L3a:
            int r8 = r4.flags
            if (r5 == 0) goto L42
            int r8 = r2.readUnsignedIntToInt()
        L42:
            r9 = r1 & 256(0x100, float:3.59E-43)
            if (r9 == 0) goto L48
            r9 = r7
            goto L49
        L48:
            r9 = r6
        L49:
            r10 = r1 & 512(0x200, float:7.17E-43)
            if (r10 == 0) goto L4f
            r10 = r7
            goto L50
        L4f:
            r10 = r6
        L50:
            r11 = r1 & 1024(0x400, float:1.435E-42)
            if (r11 == 0) goto L56
            r11 = r7
            goto L57
        L56:
            r11 = r6
        L57:
            r1 = r1 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L5d
            r1 = r7
            goto L5e
        L5d:
            r1 = r6
        L5e:
            long[] r12 = r3.editListDurations
            r13 = 0
            if (r12 == 0) goto L7f
            int r15 = r12.length
            if (r15 != r7) goto L7f
            r15 = r12[r6]
            int r12 = (r15 > r13 ? 1 : (r15 == r13 ? 0 : -1))
            if (r12 != 0) goto L7f
            long[] r12 = r3.editListMediaTimes
            r13 = r12[r6]
            r15 = 1000(0x3e8, double:4.94E-321)
            r27 = r6
            r12 = r7
            long r6 = r3.timescale
            r17 = r6
            long r13 = com.google.android.exoplayer2.util.Util.scaleLargeTimestamp(r13, r15, r17)
            goto L82
        L7f:
            r27 = r6
            r12 = r7
        L82:
            int[] r6 = r0.sampleSizeTable
            int[] r7 = r0.sampleCompositionTimeOffsetTable
            long[] r15 = r0.sampleDecodingTimeTable
            r16 = r12
            boolean[] r12 = r0.sampleIsSyncFrameTable
            r17 = r1
            int r1 = r3.type
            r2 = 2
            if (r1 != r2) goto L9a
            r1 = r31 & 1
            if (r1 == 0) goto L9a
            r1 = r16
            goto L9c
        L9a:
            r1 = r27
        L9c:
            int[] r2 = r0.trunLength
            r2 = r2[r28]
            int r2 = r33 + r2
            r24 = r5
            r25 = r6
            long r5 = r3.timescale
            r22 = r5
            if (r28 <= 0) goto Laf
            long r5 = r0.nextFragmentDecodeTime
            goto Lb1
        Laf:
            r5 = r29
        Lb1:
            r3 = r33
            r18 = r5
        Lb5:
            if (r3 >= r2) goto L126
            if (r9 == 0) goto Lbe
            int r5 = r32.readUnsignedIntToInt()
            goto Lc0
        Lbe:
            int r5 = r4.duration
        Lc0:
            if (r10 == 0) goto Lc7
            int r6 = r32.readUnsignedIntToInt()
            goto Lc9
        Lc7:
            int r6 = r4.size
        Lc9:
            if (r3 != 0) goto Ld1
            if (r24 == 0) goto Ld1
            r31 = r1
            r1 = r8
            goto Le0
        Ld1:
            if (r11 == 0) goto Ldc
            int r20 = r32.readInt()
            r31 = r1
            r1 = r20
            goto Le0
        Ldc:
            r31 = r1
            int r1 = r4.flags
        Le0:
            if (r17 == 0) goto Lf5
            r28 = r1
            int r1 = r32.readInt()
            r26 = r2
            long r1 = (long) r1
            r20 = 1000(0x3e8, double:4.94E-321)
            long r1 = r1 * r20
            long r1 = r1 / r22
            int r1 = (int) r1
            r7[r3] = r1
            goto Lfb
        Lf5:
            r28 = r1
            r26 = r2
            r7[r3] = r27
        Lfb:
            r20 = 1000(0x3e8, double:4.94E-321)
            long r1 = com.google.android.exoplayer2.util.Util.scaleLargeTimestamp(r18, r20, r22)
            r29 = r1
            r1 = r18
            long r18 = r29 - r13
            r15[r3] = r18
            r25[r3] = r6
            int r6 = r28 >> 16
            r6 = r6 & 1
            if (r6 != 0) goto L118
            if (r31 == 0) goto L115
            if (r3 != 0) goto L118
        L115:
            r6 = r16
            goto L11a
        L118:
            r6 = r27
        L11a:
            r12[r3] = r6
            long r5 = (long) r5
            long r18 = r1 + r5
            int r3 = r3 + 1
            r1 = r31
            r2 = r26
            goto Lb5
        L126:
            r26 = r2
            r1 = r18
            r0.nextFragmentDecodeTime = r1
            return r26
    }

    private static void parseTruns(com.google.android.exoplayer2.extractor.mp4.Atom.ContainerAtom r12, com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor.TrackBundle r13, long r14, int r16) {
            java.util.List<com.google.android.exoplayer2.extractor.mp4.Atom$LeafAtom> r7 = r12.leafChildren
            int r8 = r7.size()
            r1 = 0
            r2 = r1
            r3 = r2
            r4 = r3
        La:
            r9 = 1953658222(0x7472756e, float:7.683823E31)
            if (r2 >= r8) goto L2c
            java.lang.Object r5 = r7.get(r2)
            com.google.android.exoplayer2.extractor.mp4.Atom$LeafAtom r5 = (com.google.android.exoplayer2.extractor.mp4.Atom.LeafAtom) r5
            int r6 = r5.type
            if (r6 != r9) goto L29
            com.google.android.exoplayer2.util.ParsableByteArray r5 = r5.data
            r6 = 12
            r5.setPosition(r6)
            int r5 = r5.readUnsignedIntToInt()
            if (r5 <= 0) goto L29
            int r4 = r4 + r5
            int r3 = r3 + 1
        L29:
            int r2 = r2 + 1
            goto La
        L2c:
            r13.currentTrackRunIndex = r1
            r13.currentSampleInTrackRun = r1
            r13.currentSampleIndex = r1
            com.google.android.exoplayer2.extractor.mp4.TrackFragment r2 = r13.fragment
            r2.initTables(r3, r4)
            r6 = r1
            r10 = r6
        L39:
            if (r10 >= r8) goto L56
            java.lang.Object r2 = r7.get(r10)
            com.google.android.exoplayer2.extractor.mp4.Atom$LeafAtom r2 = (com.google.android.exoplayer2.extractor.mp4.Atom.LeafAtom) r2
            int r3 = r2.type
            if (r3 != r9) goto L53
            int r11 = r1 + 1
            com.google.android.exoplayer2.util.ParsableByteArray r5 = r2.data
            r0 = r13
            r2 = r14
            r4 = r16
            int r1 = parseTrun(r0, r1, r2, r4, r5, r6)
            r6 = r1
            r1 = r11
        L53:
            int r10 = r10 + 1
            goto L39
        L56:
            return
    }

    private static void parseUuid(com.google.android.exoplayer2.util.ParsableByteArray r2, com.google.android.exoplayer2.extractor.mp4.TrackFragment r3, byte[] r4) throws com.google.android.exoplayer2.ParserException {
            r0 = 8
            r2.setPosition(r0)
            r0 = 0
            r1 = 16
            r2.readBytes(r4, r0, r1)
            byte[] r0 = com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor.PIFF_SAMPLE_ENCRYPTION_BOX_EXTENDED_TYPE
            boolean r4 = java.util.Arrays.equals(r4, r0)
            if (r4 != 0) goto L14
            return
        L14:
            parseSenc(r2, r1, r3)
            return
    }

    private void processAtomEnded(long r3) throws com.google.android.exoplayer2.ParserException {
            r2 = this;
        L0:
            java.util.ArrayDeque<com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom> r0 = r2.containerAtoms
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L22
            java.util.ArrayDeque<com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom> r0 = r2.containerAtoms
            java.lang.Object r0 = r0.peek()
            com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom r0 = (com.google.android.exoplayer2.extractor.mp4.Atom.ContainerAtom) r0
            long r0 = r0.endPosition
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 != 0) goto L22
            java.util.ArrayDeque<com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom> r0 = r2.containerAtoms
            java.lang.Object r0 = r0.pop()
            com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom r0 = (com.google.android.exoplayer2.extractor.mp4.Atom.ContainerAtom) r0
            r2.onContainerAtomRead(r0)
            goto L0
        L22:
            r2.enterReadingAtomHeaderState()
            return
    }

    private boolean readAtomHeader(com.google.android.exoplayer2.extractor.ExtractorInput r9) throws java.io.IOException, java.lang.InterruptedException {
            r8 = this;
            int r0 = r8.atomHeaderBytesRead
            r1 = 8
            r2 = 0
            r3 = 1
            if (r0 != 0) goto L2a
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r8.atomHeader
            byte[] r0 = r0.data
            boolean r0 = r9.readFully(r0, r2, r1, r3)
            if (r0 != 0) goto L13
            return r2
        L13:
            r8.atomHeaderBytesRead = r1
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r8.atomHeader
            r0.setPosition(r2)
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r8.atomHeader
            long r4 = r0.readUnsignedInt()
            r8.atomSize = r4
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r8.atomHeader
            int r0 = r0.readInt()
            r8.atomType = r0
        L2a:
            long r4 = r8.atomSize
            r6 = 1
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 != 0) goto L47
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r8.atomHeader
            byte[] r0 = r0.data
            r9.readFully(r0, r1, r1)
            int r0 = r8.atomHeaderBytesRead
            int r0 = r0 + r1
            r8.atomHeaderBytesRead = r0
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r8.atomHeader
            long r4 = r0.readUnsignedLongToLong()
            r8.atomSize = r4
            goto L78
        L47:
            r6 = 0
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 != 0) goto L78
            long r4 = r9.getLength()
            r6 = -1
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 != 0) goto L69
            java.util.ArrayDeque<com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom> r0 = r8.containerAtoms
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L69
            java.util.ArrayDeque<com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom> r0 = r8.containerAtoms
            java.lang.Object r0 = r0.peek()
            com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom r0 = (com.google.android.exoplayer2.extractor.mp4.Atom.ContainerAtom) r0
            long r4 = r0.endPosition
        L69:
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 == 0) goto L78
            long r6 = r9.getPosition()
            long r4 = r4 - r6
            int r0 = r8.atomHeaderBytesRead
            long r6 = (long) r0
            long r4 = r4 + r6
            r8.atomSize = r4
        L78:
            long r4 = r8.atomSize
            int r0 = r8.atomHeaderBytesRead
            long r6 = (long) r0
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 < 0) goto L14a
            long r4 = r9.getPosition()
            int r0 = r8.atomHeaderBytesRead
            long r6 = (long) r0
            long r4 = r4 - r6
            int r0 = r8.atomType
            r6 = 1836019558(0x6d6f6f66, float:4.6313494E27)
            if (r0 != r6) goto Lac
            android.util.SparseArray<com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor$TrackBundle> r0 = r8.trackBundles
            int r0 = r0.size()
            r6 = r2
        L97:
            if (r6 >= r0) goto Lac
            android.util.SparseArray<com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor$TrackBundle> r7 = r8.trackBundles
            java.lang.Object r7 = r7.valueAt(r6)
            com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor$TrackBundle r7 = (com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor.TrackBundle) r7
            com.google.android.exoplayer2.extractor.mp4.TrackFragment r7 = r7.fragment
            r7.atomPosition = r4
            r7.auxiliaryDataPosition = r4
            r7.dataPosition = r4
            int r6 = r6 + 1
            goto L97
        Lac:
            int r0 = r8.atomType
            r6 = 1835295092(0x6d646174, float:4.4175247E27)
            r7 = 0
            if (r0 != r6) goto Ld1
            r8.currentTrackBundle = r7
            long r0 = r8.atomSize
            long r0 = r0 + r4
            r8.endOfMdatPosition = r0
            boolean r9 = r8.haveOutputSeekMap
            if (r9 != 0) goto Lcd
            com.google.android.exoplayer2.extractor.ExtractorOutput r9 = r8.extractorOutput
            com.google.android.exoplayer2.extractor.SeekMap$Unseekable r0 = new com.google.android.exoplayer2.extractor.SeekMap$Unseekable
            long r1 = r8.durationUs
            r0.<init>(r1, r4)
            r9.seekMap(r0)
            r8.haveOutputSeekMap = r3
        Lcd:
            r9 = 2
            r8.parserState = r9
            return r3
        Ld1:
            boolean r0 = shouldParseContainerAtom(r0)
            if (r0 == 0) goto Lfe
            long r0 = r9.getPosition()
            long r4 = r8.atomSize
            long r0 = r0 + r4
            r4 = 8
            long r0 = r0 - r4
            java.util.ArrayDeque<com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom> r9 = r8.containerAtoms
            com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom r2 = new com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom
            int r4 = r8.atomType
            r2.<init>(r4, r0)
            r9.push(r2)
            long r4 = r8.atomSize
            int r9 = r8.atomHeaderBytesRead
            long r6 = (long) r9
            int r9 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r9 != 0) goto Lfa
            r8.processAtomEnded(r0)
            goto L141
        Lfa:
            r8.enterReadingAtomHeaderState()
            goto L141
        Lfe:
            int r9 = r8.atomType
            boolean r9 = shouldParseLeafAtom(r9)
            r4 = 2147483647(0x7fffffff, double:1.060997895E-314)
            if (r9 == 0) goto L137
            int r9 = r8.atomHeaderBytesRead
            if (r9 != r1) goto L12f
            long r6 = r8.atomSize
            int r9 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r9 > 0) goto L127
            com.google.android.exoplayer2.util.ParsableByteArray r9 = new com.google.android.exoplayer2.util.ParsableByteArray
            int r0 = (int) r6
            r9.<init>(r0)
            r8.atomData = r9
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r8.atomHeader
            byte[] r0 = r0.data
            byte[] r9 = r9.data
            java.lang.System.arraycopy(r0, r2, r9, r2, r1)
            r8.parserState = r3
            goto L141
        L127:
            com.google.android.exoplayer2.ParserException r8 = new com.google.android.exoplayer2.ParserException
            java.lang.String r9 = "Leaf atom with length > 2147483647 (unsupported)."
            r8.<init>(r9)
            throw r8
        L12f:
            com.google.android.exoplayer2.ParserException r8 = new com.google.android.exoplayer2.ParserException
            java.lang.String r9 = "Leaf atom defines extended atom size (unsupported)."
            r8.<init>(r9)
            throw r8
        L137:
            long r0 = r8.atomSize
            int r9 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r9 > 0) goto L142
            r8.atomData = r7
            r8.parserState = r3
        L141:
            return r3
        L142:
            com.google.android.exoplayer2.ParserException r8 = new com.google.android.exoplayer2.ParserException
            java.lang.String r9 = "Skipping atom with length > 2147483647 (unsupported)."
            r8.<init>(r9)
            throw r8
        L14a:
            com.google.android.exoplayer2.ParserException r8 = new com.google.android.exoplayer2.ParserException
            java.lang.String r9 = "Atom size less than header length (unsupported)."
            r8.<init>(r9)
            throw r8
    }

    private void readAtomPayload(com.google.android.exoplayer2.extractor.ExtractorInput r4) throws java.io.IOException, java.lang.InterruptedException {
            r3 = this;
            long r0 = r3.atomSize
            int r0 = (int) r0
            int r1 = r3.atomHeaderBytesRead
            int r0 = r0 - r1
            com.google.android.exoplayer2.util.ParsableByteArray r1 = r3.atomData
            if (r1 == 0) goto L22
            byte[] r1 = r1.data
            r2 = 8
            r4.readFully(r1, r2, r0)
            com.google.android.exoplayer2.extractor.mp4.Atom$LeafAtom r0 = new com.google.android.exoplayer2.extractor.mp4.Atom$LeafAtom
            int r1 = r3.atomType
            com.google.android.exoplayer2.util.ParsableByteArray r2 = r3.atomData
            r0.<init>(r1, r2)
            long r1 = r4.getPosition()
            r3.onLeafAtomRead(r0, r1)
            goto L25
        L22:
            r4.skipFully(r0)
        L25:
            long r0 = r4.getPosition()
            r3.processAtomEnded(r0)
            return
    }

    private void readEncryptionData(com.google.android.exoplayer2.extractor.ExtractorInput r9) throws java.io.IOException, java.lang.InterruptedException {
            r8 = this;
            android.util.SparseArray<com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor$TrackBundle> r0 = r8.trackBundles
            int r0 = r0.size()
            r1 = 0
            r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r4 = 0
        Ld:
            if (r4 >= r0) goto L2f
            android.util.SparseArray<com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor$TrackBundle> r5 = r8.trackBundles
            java.lang.Object r5 = r5.valueAt(r4)
            com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor$TrackBundle r5 = (com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor.TrackBundle) r5
            com.google.android.exoplayer2.extractor.mp4.TrackFragment r5 = r5.fragment
            boolean r6 = r5.sampleEncryptionDataNeedsFill
            if (r6 == 0) goto L2c
            long r5 = r5.auxiliaryDataPosition
            int r7 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r7 >= 0) goto L2c
            android.util.SparseArray<com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor$TrackBundle> r1 = r8.trackBundles
            java.lang.Object r1 = r1.valueAt(r4)
            com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor$TrackBundle r1 = (com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor.TrackBundle) r1
            r2 = r5
        L2c:
            int r4 = r4 + 1
            goto Ld
        L2f:
            if (r1 != 0) goto L35
            r9 = 3
            r8.parserState = r9
            return
        L35:
            long r4 = r9.getPosition()
            long r2 = r2 - r4
            int r8 = (int) r2
            if (r8 < 0) goto L46
            r9.skipFully(r8)
            com.google.android.exoplayer2.extractor.mp4.TrackFragment r8 = r1.fragment
            r8.fillEncryptionData(r9)
            return
        L46:
            com.google.android.exoplayer2.ParserException r8 = new com.google.android.exoplayer2.ParserException
            java.lang.String r9 = "Offset to encryption data was negative."
            r8.<init>(r9)
            throw r8
    }

    private boolean readSample(com.google.android.exoplayer2.extractor.ExtractorInput r19) throws java.io.IOException, java.lang.InterruptedException {
            r18 = this;
            r0 = r18
            r1 = r19
            int r2 = r0.parserState
            r3 = 0
            r4 = 4
            r5 = 1
            r6 = 0
            r7 = 3
            if (r2 != r7) goto Lc8
            com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor$TrackBundle r2 = r0.currentTrackBundle
            if (r2 != 0) goto L4f
            android.util.SparseArray<com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor$TrackBundle> r2 = r0.trackBundles
            com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor$TrackBundle r2 = getNextFragmentRun(r2)
            if (r2 != 0) goto L32
            long r2 = r0.endOfMdatPosition
            long r4 = r1.getPosition()
            long r2 = r2 - r4
            int r2 = (int) r2
            if (r2 < 0) goto L2a
            r1.skipFully(r2)
            r0.enterReadingAtomHeaderState()
            return r6
        L2a:
            com.google.android.exoplayer2.ParserException r0 = new com.google.android.exoplayer2.ParserException
            java.lang.String r1 = "Offset to end of mdat was negative."
            r0.<init>(r1)
            throw r0
        L32:
            com.google.android.exoplayer2.extractor.mp4.TrackFragment r8 = r2.fragment
            long[] r8 = r8.trunDataPosition
            int r9 = r2.currentTrackRunIndex
            r8 = r8[r9]
            long r10 = r1.getPosition()
            long r8 = r8 - r10
            int r8 = (int) r8
            if (r8 >= 0) goto L4a
            java.lang.String r8 = "FragmentedMp4Extractor"
            java.lang.String r9 = "Ignoring negative offset to sample data."
            com.google.android.exoplayer2.util.Log.w(r8, r9)
            r8 = r6
        L4a:
            r1.skipFully(r8)
            r0.currentTrackBundle = r2
        L4f:
            com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor$TrackBundle r2 = r0.currentTrackBundle
            com.google.android.exoplayer2.extractor.mp4.TrackFragment r8 = r2.fragment
            int[] r8 = r8.sampleSizeTable
            int r9 = r2.currentSampleIndex
            r8 = r8[r9]
            r0.sampleSize = r8
            int r10 = r2.firstSampleToOutputIndex
            if (r9 >= r10) goto L74
            r1.skipFully(r8)
            com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor$TrackBundle r1 = r0.currentTrackBundle
            com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor.TrackBundle.access$000(r1)
            com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor$TrackBundle r1 = r0.currentTrackBundle
            boolean r1 = r1.next()
            if (r1 != 0) goto L71
            r0.currentTrackBundle = r3
        L71:
            r0.parserState = r7
            return r5
        L74:
            com.google.android.exoplayer2.extractor.mp4.Track r2 = r2.track
            int r2 = r2.sampleTransformation
            if (r2 != r5) goto L82
            r2 = 8
            int r8 = r8 - r2
            r0.sampleSize = r8
            r1.skipFully(r2)
        L82:
            com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor$TrackBundle r2 = r0.currentTrackBundle
            com.google.android.exoplayer2.extractor.mp4.Track r2 = r2.track
            com.google.android.exoplayer2.Format r2 = r2.format
            java.lang.String r2 = r2.sampleMimeType
            java.lang.String r8 = "audio/ac4"
            boolean r2 = r8.equals(r2)
            if (r2 == 0) goto Lb3
            com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor$TrackBundle r2 = r0.currentTrackBundle
            int r8 = r0.sampleSize
            r9 = 7
            int r2 = r2.outputSampleEncryptionData(r8, r9)
            r0.sampleBytesWritten = r2
            int r2 = r0.sampleSize
            com.google.android.exoplayer2.util.ParsableByteArray r8 = r0.scratch
            com.google.android.exoplayer2.audio.Ac4Util.getAc4SampleHeader(r2, r8)
            com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor$TrackBundle r2 = r0.currentTrackBundle
            com.google.android.exoplayer2.extractor.TrackOutput r2 = r2.output
            com.google.android.exoplayer2.util.ParsableByteArray r8 = r0.scratch
            r2.sampleData(r8, r9)
            int r2 = r0.sampleBytesWritten
            int r2 = r2 + r9
            r0.sampleBytesWritten = r2
            goto Lbd
        Lb3:
            com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor$TrackBundle r2 = r0.currentTrackBundle
            int r8 = r0.sampleSize
            int r2 = r2.outputSampleEncryptionData(r8, r6)
            r0.sampleBytesWritten = r2
        Lbd:
            int r2 = r0.sampleSize
            int r8 = r0.sampleBytesWritten
            int r2 = r2 + r8
            r0.sampleSize = r2
            r0.parserState = r4
            r0.sampleCurrentNalBytesRemaining = r6
        Lc8:
            com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor$TrackBundle r2 = r0.currentTrackBundle
            com.google.android.exoplayer2.extractor.mp4.TrackFragment r8 = r2.fragment
            com.google.android.exoplayer2.extractor.mp4.Track r9 = r2.track
            com.google.android.exoplayer2.extractor.TrackOutput r10 = r2.output
            int r2 = r2.currentSampleIndex
            long r11 = r8.getSamplePresentationTime(r2)
            r13 = 1000(0x3e8, double:4.94E-321)
            long r11 = r11 * r13
            com.google.android.exoplayer2.util.TimestampAdjuster r13 = r0.timestampAdjuster
            if (r13 == 0) goto Le1
            long r11 = r13.adjustSampleTimestamp(r11)
        Le1:
            int r13 = r9.nalUnitLengthFieldLength
            if (r13 == 0) goto L1ac
            com.google.android.exoplayer2.util.ParsableByteArray r14 = r0.nalPrefix
            byte[] r14 = r14.data
            r14[r6] = r6
            r14[r5] = r6
            r15 = 2
            r14[r15] = r6
            int r15 = r13 + 1
            int r13 = 4 - r13
        Lf4:
            int r7 = r0.sampleBytesWritten
            int r3 = r0.sampleSize
            if (r7 >= r3) goto L1a9
            int r3 = r0.sampleCurrentNalBytesRemaining
            if (r3 != 0) goto L14c
            r1.readFully(r14, r13, r15)
            com.google.android.exoplayer2.util.ParsableByteArray r3 = r0.nalPrefix
            r3.setPosition(r6)
            com.google.android.exoplayer2.util.ParsableByteArray r3 = r0.nalPrefix
            int r3 = r3.readInt()
            if (r3 < r5) goto L144
            int r3 = r3 + (-1)
            r0.sampleCurrentNalBytesRemaining = r3
            com.google.android.exoplayer2.util.ParsableByteArray r3 = r0.nalStartCode
            r3.setPosition(r6)
            com.google.android.exoplayer2.util.ParsableByteArray r3 = r0.nalStartCode
            r10.sampleData(r3, r4)
            com.google.android.exoplayer2.util.ParsableByteArray r3 = r0.nalPrefix
            r10.sampleData(r3, r5)
            com.google.android.exoplayer2.extractor.TrackOutput[] r3 = r0.cea608TrackOutputs
            int r3 = r3.length
            if (r3 <= 0) goto L134
            com.google.android.exoplayer2.Format r3 = r9.format
            java.lang.String r3 = r3.sampleMimeType
            r7 = r14[r4]
            boolean r3 = com.google.android.exoplayer2.util.NalUnitUtil.isNalUnitSei(r3, r7)
            if (r3 == 0) goto L134
            r3 = r5
            goto L135
        L134:
            r3 = r6
        L135:
            r0.processSeiNalUnitPayload = r3
            int r3 = r0.sampleBytesWritten
            int r3 = r3 + 5
            r0.sampleBytesWritten = r3
            int r3 = r0.sampleSize
            int r3 = r3 + r13
            r0.sampleSize = r3
            r3 = 0
            goto Lf4
        L144:
            com.google.android.exoplayer2.ParserException r0 = new com.google.android.exoplayer2.ParserException
            java.lang.String r1 = "Invalid NAL length"
            r0.<init>(r1)
            throw r0
        L14c:
            boolean r7 = r0.processSeiNalUnitPayload
            if (r7 == 0) goto L191
            com.google.android.exoplayer2.util.ParsableByteArray r7 = r0.nalBuffer
            r7.reset(r3)
            com.google.android.exoplayer2.util.ParsableByteArray r3 = r0.nalBuffer
            byte[] r3 = r3.data
            int r7 = r0.sampleCurrentNalBytesRemaining
            r1.readFully(r3, r6, r7)
            com.google.android.exoplayer2.util.ParsableByteArray r3 = r0.nalBuffer
            int r7 = r0.sampleCurrentNalBytesRemaining
            r10.sampleData(r3, r7)
            int r3 = r0.sampleCurrentNalBytesRemaining
            com.google.android.exoplayer2.util.ParsableByteArray r7 = r0.nalBuffer
            byte[] r4 = r7.data
            int r7 = r7.limit()
            int r4 = com.google.android.exoplayer2.util.NalUnitUtil.unescapeStream(r4, r7)
            com.google.android.exoplayer2.util.ParsableByteArray r7 = r0.nalBuffer
            r17 = r5
            com.google.android.exoplayer2.Format r5 = r9.format
            java.lang.String r5 = r5.sampleMimeType
            java.lang.String r6 = "video/hevc"
            boolean r5 = r6.equals(r5)
            r7.setPosition(r5)
            com.google.android.exoplayer2.util.ParsableByteArray r5 = r0.nalBuffer
            r5.setLimit(r4)
            com.google.android.exoplayer2.util.ParsableByteArray r4 = r0.nalBuffer
            com.google.android.exoplayer2.extractor.TrackOutput[] r5 = r0.cea608TrackOutputs
            com.google.android.exoplayer2.text.cea.CeaUtil.consume(r11, r4, r5)
            goto L198
        L191:
            r17 = r5
            r4 = r6
            int r3 = r10.sampleData(r1, r3, r4)
        L198:
            int r4 = r0.sampleBytesWritten
            int r4 = r4 + r3
            r0.sampleBytesWritten = r4
            int r4 = r0.sampleCurrentNalBytesRemaining
            int r4 = r4 - r3
            r0.sampleCurrentNalBytesRemaining = r4
            r5 = r17
            r3 = 0
            r4 = 4
            r6 = 0
            goto Lf4
        L1a9:
            r17 = r5
            goto L1c0
        L1ac:
            r17 = r5
        L1ae:
            int r3 = r0.sampleBytesWritten
            int r4 = r0.sampleSize
            if (r3 >= r4) goto L1c0
            int r4 = r4 - r3
            r3 = 0
            int r4 = r10.sampleData(r1, r4, r3)
            int r5 = r0.sampleBytesWritten
            int r5 = r5 + r4
            r0.sampleBytesWritten = r5
            goto L1ae
        L1c0:
            boolean[] r1 = r8.sampleIsSyncFrameTable
            boolean r1 = r1[r2]
            com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor$TrackBundle r2 = r0.currentTrackBundle
            com.google.android.exoplayer2.extractor.mp4.TrackEncryptionBox r2 = com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor.TrackBundle.access$100(r2)
            if (r2 == 0) goto L1d5
            r3 = 1073741824(0x40000000, float:2.0)
            r1 = r1 | r3
            com.google.android.exoplayer2.extractor.TrackOutput$CryptoData r2 = r2.cryptoData
            r16 = r2
        L1d3:
            r13 = r1
            goto L1d8
        L1d5:
            r16 = 0
            goto L1d3
        L1d8:
            int r14 = r0.sampleSize
            r15 = 0
            r10.sampleMetadata(r11, r13, r14, r15, r16)
            r0.outputPendingMetadataSamples(r11)
            com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor$TrackBundle r1 = r0.currentTrackBundle
            boolean r1 = r1.next()
            if (r1 != 0) goto L1ec
            r1 = 0
            r0.currentTrackBundle = r1
        L1ec:
            r1 = 3
            r0.parserState = r1
            return r17
    }

    private static boolean shouldParseContainerAtom(int r1) {
            r0 = 1836019574(0x6d6f6f76, float:4.631354E27)
            if (r1 == r0) goto L35
            r0 = 1953653099(0x7472616b, float:7.681346E31)
            if (r1 == r0) goto L35
            r0 = 1835297121(0x6d646961, float:4.4181236E27)
            if (r1 == r0) goto L35
            r0 = 1835626086(0x6d696e66, float:4.515217E27)
            if (r1 == r0) goto L35
            r0 = 1937007212(0x7374626c, float:1.9362132E31)
            if (r1 == r0) goto L35
            r0 = 1836019558(0x6d6f6f66, float:4.6313494E27)
            if (r1 == r0) goto L35
            r0 = 1953653094(0x74726166, float:7.6813435E31)
            if (r1 == r0) goto L35
            r0 = 1836475768(0x6d766578, float:4.7659988E27)
            if (r1 == r0) goto L35
            r0 = 1701082227(0x65647473, float:6.742798E22)
            if (r1 == r0) goto L35
            r0 = 1953654118(0x74726566, float:7.6818386E31)
            if (r1 != r0) goto L33
            goto L35
        L33:
            r1 = 0
            return r1
        L35:
            r1 = 1
            return r1
    }

    private static boolean shouldParseLeafAtom(int r1) {
            r0 = 1751411826(0x68646c72, float:4.3148E24)
            if (r1 == r0) goto L71
            r0 = 1835296868(0x6d646864, float:4.418049E27)
            if (r1 == r0) goto L71
            r0 = 1836476516(0x6d766864, float:4.7662196E27)
            if (r1 == r0) goto L71
            r0 = 1936286840(0x73696478, float:1.8491255E31)
            if (r1 == r0) goto L71
            r0 = 1937011556(0x73747364, float:1.9367383E31)
            if (r1 == r0) goto L71
            r0 = 1952867444(0x74666474, float:7.3014264E31)
            if (r1 == r0) goto L71
            r0 = 1952868452(0x74666864, float:7.301914E31)
            if (r1 == r0) goto L71
            r0 = 1953196132(0x746b6864, float:7.46037E31)
            if (r1 == r0) goto L71
            r0 = 1953654136(0x74726578, float:7.6818474E31)
            if (r1 == r0) goto L71
            r0 = 1953658222(0x7472756e, float:7.683823E31)
            if (r1 == r0) goto L71
            r0 = 1886614376(0x70737368, float:3.013775E29)
            if (r1 == r0) goto L71
            r0 = 1935763834(0x7361697a, float:1.785898E31)
            if (r1 == r0) goto L71
            r0 = 1935763823(0x7361696f, float:1.7858967E31)
            if (r1 == r0) goto L71
            r0 = 1936027235(0x73656e63, float:1.8177412E31)
            if (r1 == r0) goto L71
            r0 = 1970628964(0x75756964, float:3.1109627E32)
            if (r1 == r0) goto L71
            r0 = 1935828848(0x73626770, float:1.7937577E31)
            if (r1 == r0) goto L71
            r0 = 1936158820(0x73677064, float:1.8336489E31)
            if (r1 == r0) goto L71
            r0 = 1701606260(0x656c7374, float:6.9788014E22)
            if (r1 == r0) goto L71
            r0 = 1835362404(0x6d656864, float:4.4373917E27)
            if (r1 == r0) goto L71
            r0 = 1701671783(0x656d7367, float:7.0083103E22)
            if (r1 == r0) goto L71
            r0 = 1969517665(0x75647461, float:2.8960062E32)
            if (r1 == r0) goto L71
            r0 = 1667785072(0x63686170, float:4.2866657E21)
            if (r1 != r0) goto L6f
            goto L71
        L6f:
            r1 = 0
            return r1
        L71:
            r1 = 1
            return r1
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void init(com.google.android.exoplayer2.extractor.ExtractorOutput r4) {
            r3 = this;
            r3.extractorOutput = r4
            com.google.android.exoplayer2.extractor.mp4.Track r0 = r3.sideloadedTrack
            if (r0 == 0) goto L29
            com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor$TrackBundle r1 = new com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor$TrackBundle
            int r0 = r0.type
            r2 = 0
            com.google.android.exoplayer2.extractor.TrackOutput r4 = r4.track(r2, r0)
            r1.<init>(r4)
            com.google.android.exoplayer2.extractor.mp4.Track r4 = r3.sideloadedTrack
            com.google.android.exoplayer2.extractor.mp4.DefaultSampleValues r0 = new com.google.android.exoplayer2.extractor.mp4.DefaultSampleValues
            r0.<init>(r2, r2, r2, r2)
            r1.init(r4, r0)
            android.util.SparseArray<com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor$TrackBundle> r4 = r3.trackBundles
            r4.put(r2, r1)
            r3.maybeInitExtraTracks()
            com.google.android.exoplayer2.extractor.ExtractorOutput r3 = r3.extractorOutput
            r3.endTracks()
        L29:
            return
    }

    public com.google.android.exoplayer2.extractor.mp4.Track modifyTrack(com.google.android.exoplayer2.extractor.mp4.Track r1) {
            r0 = this;
            return r1
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public int read(com.google.android.exoplayer2.extractor.ExtractorInput r2, com.google.android.exoplayer2.extractor.PositionHolder r3) throws java.io.IOException, java.lang.InterruptedException {
            r1 = this;
        L0:
            int r3 = r1.parserState
            if (r3 == 0) goto L1a
            r0 = 1
            if (r3 == r0) goto L16
            r0 = 2
            if (r3 == r0) goto L12
            boolean r3 = r1.readSample(r2)
            if (r3 == 0) goto L0
            r1 = 0
            return r1
        L12:
            r1.readEncryptionData(r2)
            goto L0
        L16:
            r1.readAtomPayload(r2)
            goto L0
        L1a:
            boolean r3 = r1.readAtomHeader(r2)
            if (r3 != 0) goto L0
            r1 = -1
            return r1
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void seek(long r3, long r5) {
            r2 = this;
            android.util.SparseArray<com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor$TrackBundle> r3 = r2.trackBundles
            int r3 = r3.size()
            r4 = 0
            r0 = r4
        L8:
            if (r0 >= r3) goto L18
            android.util.SparseArray<com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor$TrackBundle> r1 = r2.trackBundles
            java.lang.Object r1 = r1.valueAt(r0)
            com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor$TrackBundle r1 = (com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor.TrackBundle) r1
            r1.reset()
            int r0 = r0 + 1
            goto L8
        L18:
            java.util.ArrayDeque<com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor$MetadataSampleInfo> r3 = r2.pendingMetadataSampleInfos
            r3.clear()
            r2.pendingMetadataSampleBytes = r4
            r2.pendingSeekTimeUs = r5
            java.util.ArrayDeque<com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom> r3 = r2.containerAtoms
            r3.clear()
            r2.enterReadingAtomHeaderState()
            return
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public boolean sniff(com.google.android.exoplayer2.extractor.ExtractorInput r1) throws java.io.IOException, java.lang.InterruptedException {
            r0 = this;
            boolean r0 = com.google.android.exoplayer2.extractor.mp4.Sniffer.sniffFragmented(r1)
            return r0
    }
}
