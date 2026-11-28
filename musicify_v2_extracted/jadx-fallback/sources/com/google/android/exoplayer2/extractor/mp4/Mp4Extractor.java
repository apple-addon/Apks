package com.google.android.exoplayer2.extractor.mp4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Mp4Extractor implements com.google.android.exoplayer2.extractor.Extractor, com.google.android.exoplayer2.extractor.SeekMap {
    private static final int BRAND_QUICKTIME = 1903435808;
    public static final com.google.android.exoplayer2.extractor.ExtractorsFactory FACTORY = null;
    public static final int FLAG_WORKAROUND_IGNORE_EDIT_LISTS = 1;
    private static final long MAXIMUM_READ_AHEAD_BYTES_STREAM = 10485760;
    private static final long RELOAD_MINIMUM_SEEK_DISTANCE = 262144;
    private static final int STATE_READING_ATOM_HEADER = 0;
    private static final int STATE_READING_ATOM_PAYLOAD = 1;
    private static final int STATE_READING_SAMPLE = 2;
    private static final java.lang.String TAG = "Mp4Extractor";
    private long[][] accumulatedSampleSizes;
    private com.google.android.exoplayer2.util.ParsableByteArray atomData;
    private final com.google.android.exoplayer2.util.ParsableByteArray atomHeader;
    private int atomHeaderBytesRead;
    private long atomSize;
    private int atomType;
    private final java.util.ArrayDeque<com.google.android.exoplayer2.extractor.mp4.Atom.ContainerAtom> containerAtoms;
    private long durationUs;
    private com.google.android.exoplayer2.extractor.ExtractorOutput extractorOutput;
    private int firstVideoTrackIndex;
    private final int flags;
    private boolean isQuickTime;
    private final com.google.android.exoplayer2.util.ParsableByteArray nalLength;
    private final com.google.android.exoplayer2.util.ParsableByteArray nalStartCode;
    private int parserState;
    private int sampleBytesRead;
    private int sampleBytesWritten;
    private int sampleCurrentNalBytesRemaining;
    private int sampleTrackIndex;
    private final com.google.android.exoplayer2.util.ParsableByteArray scratch;
    private com.google.android.exoplayer2.extractor.mp4.Mp4Extractor.Mp4Track[] tracks;

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.annotation.Documented
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class Mp4Track {
        public int sampleIndex;
        public final com.google.android.exoplayer2.extractor.mp4.TrackSampleTable sampleTable;
        public final com.google.android.exoplayer2.extractor.mp4.Track track;
        public final com.google.android.exoplayer2.extractor.TrackOutput trackOutput;

        public Mp4Track(com.google.android.exoplayer2.extractor.mp4.Track r1, com.google.android.exoplayer2.extractor.mp4.TrackSampleTable r2, com.google.android.exoplayer2.extractor.TrackOutput r3) {
                r0 = this;
                r0.<init>()
                r0.track = r1
                r0.sampleTable = r2
                r0.trackOutput = r3
                return
        }
    }

    static {
            J3.I r0 = new J3.I
            r1 = 5
            r0.<init>(r1)
            com.google.android.exoplayer2.extractor.mp4.Mp4Extractor.FACTORY = r0
            return
    }

    public Mp4Extractor() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            return
    }

    public Mp4Extractor(int r2) {
            r1 = this;
            r1.<init>()
            r1.flags = r2
            com.google.android.exoplayer2.util.ParsableByteArray r2 = new com.google.android.exoplayer2.util.ParsableByteArray
            r0 = 16
            r2.<init>(r0)
            r1.atomHeader = r2
            java.util.ArrayDeque r2 = new java.util.ArrayDeque
            r2.<init>()
            r1.containerAtoms = r2
            com.google.android.exoplayer2.util.ParsableByteArray r2 = new com.google.android.exoplayer2.util.ParsableByteArray
            byte[] r0 = com.google.android.exoplayer2.util.NalUnitUtil.NAL_START_CODE
            r2.<init>(r0)
            r1.nalStartCode = r2
            com.google.android.exoplayer2.util.ParsableByteArray r2 = new com.google.android.exoplayer2.util.ParsableByteArray
            r0 = 4
            r2.<init>(r0)
            r1.nalLength = r2
            com.google.android.exoplayer2.util.ParsableByteArray r2 = new com.google.android.exoplayer2.util.ParsableByteArray
            r2.<init>()
            r1.scratch = r2
            r2 = -1
            r1.sampleTrackIndex = r2
            return
    }

    public static /* synthetic */ com.google.android.exoplayer2.extractor.Extractor[] a() {
            com.google.android.exoplayer2.extractor.Extractor[] r0 = lambda$static$0()
            return r0
    }

    private static long[][] calculateAccumulatedSampleSizes(com.google.android.exoplayer2.extractor.mp4.Mp4Extractor.Mp4Track[] r15) {
            int r0 = r15.length
            long[][] r0 = new long[r0][]
            int r1 = r15.length
            int[] r1 = new int[r1]
            int r2 = r15.length
            long[] r2 = new long[r2]
            int r3 = r15.length
            boolean[] r3 = new boolean[r3]
            r4 = 0
            r5 = r4
        Le:
            int r6 = r15.length
            if (r5 >= r6) goto L28
            r6 = r15[r5]
            com.google.android.exoplayer2.extractor.mp4.TrackSampleTable r6 = r6.sampleTable
            int r6 = r6.sampleCount
            long[] r6 = new long[r6]
            r0[r5] = r6
            r6 = r15[r5]
            com.google.android.exoplayer2.extractor.mp4.TrackSampleTable r6 = r6.sampleTable
            long[] r6 = r6.timestampsUs
            r6 = r6[r4]
            r2[r5] = r6
            int r5 = r5 + 1
            goto Le
        L28:
            r5 = 0
            r7 = r4
        L2b:
            int r8 = r15.length
            if (r7 >= r8) goto L6a
            r8 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r10 = -1
            r11 = r4
        L35:
            int r12 = r15.length
            if (r11 >= r12) goto L47
            boolean r12 = r3[r11]
            if (r12 != 0) goto L44
            r12 = r2[r11]
            int r14 = (r12 > r8 ? 1 : (r12 == r8 ? 0 : -1))
            if (r14 > 0) goto L44
            r10 = r11
            r8 = r12
        L44:
            int r11 = r11 + 1
            goto L35
        L47:
            r8 = r1[r10]
            r9 = r0[r10]
            r9[r8] = r5
            r11 = r15[r10]
            com.google.android.exoplayer2.extractor.mp4.TrackSampleTable r11 = r11.sampleTable
            int[] r12 = r11.sizes
            r12 = r12[r8]
            long r12 = (long) r12
            long r5 = r5 + r12
            r12 = 1
            int r8 = r8 + r12
            r1[r10] = r8
            int r9 = r9.length
            if (r8 >= r9) goto L65
            long[] r9 = r11.timestampsUs
            r8 = r9[r8]
            r2[r10] = r8
            goto L2b
        L65:
            r3[r10] = r12
            int r7 = r7 + 1
            goto L2b
        L6a:
            return r0
    }

    private void enterReadingAtomHeaderState() {
            r1 = this;
            r0 = 0
            r1.parserState = r0
            r1.atomHeaderBytesRead = r0
            return
    }

    private static java.util.Set<java.lang.Integer> getChapterReferencedTrackIds(java.util.ArrayList<com.google.android.exoplayer2.extractor.mp4.TrackSampleTable> r7) {
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r1 = 0
            r2 = r1
        L7:
            int r3 = r7.size()
            if (r2 >= r3) goto L2c
            java.lang.Object r3 = r7.get(r2)
            com.google.android.exoplayer2.extractor.mp4.TrackSampleTable r3 = (com.google.android.exoplayer2.extractor.mp4.TrackSampleTable) r3
            com.google.android.exoplayer2.extractor.mp4.Track r3 = r3.track
            int[] r3 = r3.chapterTrackIds
            if (r3 == 0) goto L29
            int r4 = r3.length
            r5 = r1
        L1b:
            if (r5 >= r4) goto L29
            r6 = r3[r5]
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r0.add(r6)
            int r5 = r5 + 1
            goto L1b
        L29:
            int r2 = r2 + 1
            goto L7
        L2c:
            return r0
    }

    private static int getSynchronizationSampleIndex(com.google.android.exoplayer2.extractor.mp4.TrackSampleTable r2, long r3) {
            int r0 = r2.getIndexOfEarlierOrEqualSynchronizationSample(r3)
            r1 = -1
            if (r0 != r1) goto Lc
            int r2 = r2.getIndexOfLaterOrEqualSynchronizationSample(r3)
            return r2
        Lc:
            return r0
    }

    private int getTrackIndexOfNextReadSample(long r23) {
            r22 = this;
            r0 = r22
            r4 = -1
            r5 = 0
            r6 = r4
            r7 = r5
            r8 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r10 = 1
            r11 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r13 = 1
            r14 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r16 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
        L1c:
            com.google.android.exoplayer2.extractor.mp4.Mp4Extractor$Mp4Track[] r1 = r0.tracks
            int r2 = r1.length
            if (r7 >= r2) goto L62
            r1 = r1[r7]
            int r2 = r1.sampleIndex
            com.google.android.exoplayer2.extractor.mp4.TrackSampleTable r1 = r1.sampleTable
            int r3 = r1.sampleCount
            if (r2 != r3) goto L2c
            goto L5f
        L2c:
            long[] r1 = r1.offsets
            r18 = r1[r2]
            long[][] r1 = r0.accumulatedSampleSizes
            r1 = r1[r7]
            r1 = r1[r2]
            long r18 = r18 - r23
            r20 = 0
            int r3 = (r18 > r20 ? 1 : (r18 == r20 ? 0 : -1))
            if (r3 < 0) goto L48
            r20 = 262144(0x40000, double:1.295163E-318)
            int r3 = (r18 > r20 ? 1 : (r18 == r20 ? 0 : -1))
            if (r3 < 0) goto L46
            goto L48
        L46:
            r3 = r5
            goto L49
        L48:
            r3 = 1
        L49:
            if (r3 != 0) goto L4d
            if (r13 != 0) goto L53
        L4d:
            if (r3 != r13) goto L58
            int r20 = (r18 > r14 ? 1 : (r18 == r14 ? 0 : -1))
            if (r20 >= 0) goto L58
        L53:
            r11 = r1
            r13 = r3
            r6 = r7
            r14 = r18
        L58:
            int r18 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r18 >= 0) goto L5f
            r8 = r1
            r10 = r3
            r4 = r7
        L5f:
            int r7 = r7 + 1
            goto L1c
        L62:
            int r0 = (r8 > r16 ? 1 : (r8 == r16 ? 0 : -1))
            if (r0 == 0) goto L72
            if (r10 == 0) goto L72
            r0 = 10485760(0xa00000, double:5.180654E-317)
            long r8 = r8 + r0
            int r0 = (r11 > r8 ? 1 : (r11 == r8 ? 0 : -1))
            if (r0 >= 0) goto L71
            goto L72
        L71:
            return r4
        L72:
            return r6
    }

    private java.util.ArrayList<com.google.android.exoplayer2.extractor.mp4.TrackSampleTable> getTrackSampleTables(com.google.android.exoplayer2.extractor.mp4.Atom.ContainerAtom r11, com.google.android.exoplayer2.extractor.GaplessInfoHolder r12, boolean r13) throws com.google.android.exoplayer2.ParserException {
            r10 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 0
        L6:
            java.util.List<com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom> r2 = r11.containerChildren
            int r2 = r2.size()
            if (r1 >= r2) goto L5c
            java.util.List<com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom> r2 = r11.containerChildren
            java.lang.Object r2 = r2.get(r1)
            r3 = r2
            com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom r3 = (com.google.android.exoplayer2.extractor.mp4.Atom.ContainerAtom) r3
            int r2 = r3.type
            r4 = 1953653099(0x7472616b, float:7.681346E31)
            if (r2 == r4) goto L20
            r8 = r13
            goto L58
        L20:
            r2 = 1836476516(0x6d766864, float:4.7662196E27)
            com.google.android.exoplayer2.extractor.mp4.Atom$LeafAtom r4 = r11.getLeafAtomOfType(r2)
            r7 = 0
            boolean r9 = r10.isQuickTime
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r8 = r13
            com.google.android.exoplayer2.extractor.mp4.Track r13 = com.google.android.exoplayer2.extractor.mp4.AtomParsers.parseTrak(r3, r4, r5, r7, r8, r9)
            if (r13 != 0) goto L37
            goto L58
        L37:
            r2 = 1835297121(0x6d646961, float:4.4181236E27)
            com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom r2 = r3.getContainerAtomOfType(r2)
            r3 = 1835626086(0x6d696e66, float:4.515217E27)
            com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom r2 = r2.getContainerAtomOfType(r3)
            r3 = 1937007212(0x7374626c, float:1.9362132E31)
            com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom r2 = r2.getContainerAtomOfType(r3)
            com.google.android.exoplayer2.extractor.mp4.TrackSampleTable r13 = com.google.android.exoplayer2.extractor.mp4.AtomParsers.parseStbl(r13, r2, r12)
            int r2 = r13.sampleCount
            if (r2 != 0) goto L55
            goto L58
        L55:
            r0.add(r13)
        L58:
            int r1 = r1 + 1
            r13 = r8
            goto L6
        L5c:
            return r0
    }

    private static /* synthetic */ com.google.android.exoplayer2.extractor.Extractor[] lambda$static$0() {
            com.google.android.exoplayer2.extractor.mp4.Mp4Extractor r0 = new com.google.android.exoplayer2.extractor.mp4.Mp4Extractor
            r0.<init>()
            r1 = 1
            com.google.android.exoplayer2.extractor.Extractor[] r1 = new com.google.android.exoplayer2.extractor.Extractor[r1]
            r2 = 0
            r1[r2] = r0
            return r1
    }

    private static long maybeAdjustSeekOffset(com.google.android.exoplayer2.extractor.mp4.TrackSampleTable r0, long r1, long r3) {
            int r1 = getSynchronizationSampleIndex(r0, r1)
            r2 = -1
            if (r1 != r2) goto L8
            return r3
        L8:
            long[] r0 = r0.offsets
            r0 = r0[r1]
            long r0 = java.lang.Math.min(r0, r3)
            return r0
    }

    private void maybeSkipRemainingMetaAtomHeaderBytes(com.google.android.exoplayer2.extractor.ExtractorInput r4) throws java.io.IOException, java.lang.InterruptedException {
            r3 = this;
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r3.scratch
            r1 = 8
            r0.reset(r1)
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r3.scratch
            byte[] r0 = r0.data
            r2 = 0
            r4.peekFully(r0, r2, r1)
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r3.scratch
            r1 = 4
            r0.skipBytes(r1)
            com.google.android.exoplayer2.util.ParsableByteArray r3 = r3.scratch
            int r3 = r3.readInt()
            r0 = 1751411826(0x68646c72, float:4.3148E24)
            if (r3 != r0) goto L24
            r4.resetPeekPosition()
            return
        L24:
            r4.skipFully(r1)
            return
    }

    private void processAtomEnded(long r5) throws com.google.android.exoplayer2.ParserException {
            r4 = this;
        L0:
            java.util.ArrayDeque<com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom> r0 = r4.containerAtoms
            boolean r0 = r0.isEmpty()
            r1 = 2
            if (r0 != 0) goto L45
            java.util.ArrayDeque<com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom> r0 = r4.containerAtoms
            java.lang.Object r0 = r0.peek()
            com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom r0 = (com.google.android.exoplayer2.extractor.mp4.Atom.ContainerAtom) r0
            long r2 = r0.endPosition
            int r0 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r0 != 0) goto L45
            java.util.ArrayDeque<com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom> r0 = r4.containerAtoms
            java.lang.Object r0 = r0.pop()
            com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom r0 = (com.google.android.exoplayer2.extractor.mp4.Atom.ContainerAtom) r0
            int r2 = r0.type
            r3 = 1836019574(0x6d6f6f76, float:4.631354E27)
            if (r2 != r3) goto L31
            r4.processMoovAtom(r0)
            java.util.ArrayDeque<com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom> r0 = r4.containerAtoms
            r0.clear()
            r4.parserState = r1
            goto L0
        L31:
            java.util.ArrayDeque<com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom> r1 = r4.containerAtoms
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L0
            java.util.ArrayDeque<com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom> r1 = r4.containerAtoms
            java.lang.Object r1 = r1.peek()
            com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom r1 = (com.google.android.exoplayer2.extractor.mp4.Atom.ContainerAtom) r1
            r1.add(r0)
            goto L0
        L45:
            int r5 = r4.parserState
            if (r5 == r1) goto L4c
            r4.enterReadingAtomHeaderState()
        L4c:
            return
    }

    private static boolean processFtypAtom(com.google.android.exoplayer2.util.ParsableByteArray r3) {
            r0 = 8
            r3.setPosition(r0)
            int r0 = r3.readInt()
            r1 = 1
            r2 = 1903435808(0x71742020, float:1.2088509E30)
            if (r0 != r2) goto L10
            return r1
        L10:
            r0 = 4
            r3.skipBytes(r0)
        L14:
            int r0 = r3.bytesLeft()
            if (r0 <= 0) goto L21
            int r0 = r3.readInt()
            if (r0 != r2) goto L14
            return r1
        L21:
            r3 = 0
            return r3
    }

    private void processMoovAtom(com.google.android.exoplayer2.extractor.mp4.Atom.ContainerAtom r29) throws com.google.android.exoplayer2.ParserException {
            r28 = this;
            r0 = r28
            r1 = r29
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            com.google.android.exoplayer2.extractor.GaplessInfoHolder r3 = new com.google.android.exoplayer2.extractor.GaplessInfoHolder
            r3.<init>()
            com.google.android.exoplayer2.extractor.LoudnessInfoHolder r4 = new com.google.android.exoplayer2.extractor.LoudnessInfoHolder
            r4.<init>()
            r5 = 1969517665(0x75647461, float:2.8960062E32)
            com.google.android.exoplayer2.extractor.mp4.Atom$LeafAtom r5 = r1.getLeafAtomOfType(r5)
            r6 = 0
            if (r5 == 0) goto L2c
            boolean r7 = r0.isQuickTime
            com.google.android.exoplayer2.metadata.Metadata r5 = com.google.android.exoplayer2.extractor.mp4.AtomParsers.parseUdta(r5, r7)
            if (r5 == 0) goto L2d
            r3.setFromMetadata(r5)
            r4.setFromMetadata(r5)
            goto L2d
        L2c:
            r5 = r6
        L2d:
            r7 = 1835365473(0x6d657461, float:4.4382975E27)
            com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom r7 = r1.getContainerAtomOfType(r7)
            if (r7 == 0) goto L3a
            com.google.android.exoplayer2.metadata.Metadata r6 = com.google.android.exoplayer2.extractor.mp4.AtomParsers.parseMdtaFromMeta(r7)
        L3a:
            int r7 = r0.flags
            r8 = 1
            r7 = r7 & r8
            if (r7 == 0) goto L42
            r7 = r8
            goto L43
        L42:
            r7 = 0
        L43:
            java.util.ArrayList r1 = r0.getTrackSampleTables(r1, r3, r7)
            int r7 = r1.size()
            java.util.Set r10 = getChapterReferencedTrackIds(r1)
            r12 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r14 = 0
            r15 = -1
            r16 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L5b:
            if (r14 >= r7) goto L12b
            java.lang.Object r18 = r1.get(r14)
            r11 = r18
            com.google.android.exoplayer2.extractor.mp4.TrackSampleTable r11 = (com.google.android.exoplayer2.extractor.mp4.TrackSampleTable) r11
            com.google.android.exoplayer2.extractor.mp4.Track r9 = r11.track
            r20 = r1
            r19 = r2
            long r1 = r9.durationUs
            int r21 = (r1 > r16 ? 1 : (r1 == r16 ? 0 : -1))
            if (r21 == 0) goto L72
            goto L74
        L72:
            long r1 = r11.durationUs
        L74:
            long r12 = java.lang.Math.max(r12, r1)
            com.google.android.exoplayer2.extractor.mp4.Mp4Extractor$Mp4Track r8 = new com.google.android.exoplayer2.extractor.mp4.Mp4Extractor$Mp4Track
            r22 = r4
            com.google.android.exoplayer2.extractor.ExtractorOutput r4 = r0.extractorOutput
            r23 = r7
            int r7 = r9.type
            com.google.android.exoplayer2.extractor.TrackOutput r4 = r4.track(r14, r7)
            r8.<init>(r9, r11, r4)
            int r4 = r11.maximumSize
            int r4 = r4 + 30
            com.google.android.exoplayer2.Format r7 = r9.format
            com.google.android.exoplayer2.Format r4 = r7.copyWithMaxInputSize(r4)
            int r7 = r9.type
            r24 = r12
            r12 = 2
            if (r7 != r12) goto Lb0
            r26 = 0
            int r7 = (r1 > r26 ? 1 : (r1 == r26 ? 0 : -1))
            if (r7 <= 0) goto Lb0
            int r7 = r11.sampleCount
            r11 = 1
            if (r7 <= r11) goto Lb0
            float r7 = (float) r7
            float r1 = (float) r1
            r2 = 1232348160(0x49742400, float:1000000.0)
            float r1 = r1 / r2
            float r7 = r7 / r1
            com.google.android.exoplayer2.Format r4 = r4.copyWithFrameRate(r7)
        Lb0:
            r1 = 0
            com.google.android.exoplayer2.extractor.mp4.TrackEncryptionBox r2 = r9.getSampleDescriptionEncryptionBox(r1)
            if (r2 == 0) goto Lc3
            java.lang.String r1 = "itun"
            java.lang.String r2 = r2.schemeType
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto Lc3
            r11 = 1
            goto Lc4
        Lc3:
            r11 = 0
        Lc4:
            java.util.Objects.toString(r4)
            if (r11 == 0) goto Lcf
            r11 = 1
            com.google.android.exoplayer2.Format r4 = r4.copyWithiTunesEncryption(r11)
            goto Ld0
        Lcf:
            r11 = 1
        Ld0:
            r22.hasLoudnessInfo()
            r22.getLoudness()
            float r1 = r4.loudness
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 == 0) goto Lec
            boolean r1 = r22.hasLoudnessInfo()
            if (r1 == 0) goto Lec
            float r1 = r22.getLoudness()
            com.google.android.exoplayer2.Format r4 = r4.copyWithLoudness(r1)
        Lec:
            int r1 = r9.f52515id
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            boolean r1 = r10.contains(r1)
            if (r1 == 0) goto L100
            int r1 = r4.roleFlags
            r1 = r1 | 16384(0x4000, float:2.2959E-41)
            com.google.android.exoplayer2.Format r4 = r4.copyWithRoleFlags(r1)
        L100:
            int r1 = r9.type
            com.google.android.exoplayer2.Format r1 = com.google.android.exoplayer2.extractor.mp4.MetadataUtil.getFormatWithMetadata(r1, r4, r5, r6, r3)
            com.google.android.exoplayer2.extractor.TrackOutput r2 = r8.trackOutput
            r2.format(r1)
            int r1 = r9.type
            if (r1 != r12) goto L119
            r1 = -1
            if (r15 != r1) goto L116
            int r15 = r19.size()
        L116:
            r2 = r19
            goto L11b
        L119:
            r1 = -1
            goto L116
        L11b:
            r2.add(r8)
            int r14 = r14 + 1
            r8 = r11
            r1 = r20
            r4 = r22
            r7 = r23
            r12 = r24
            goto L5b
        L12b:
            r0.firstVideoTrackIndex = r15
            r0.durationUs = r12
            r1 = 0
            com.google.android.exoplayer2.extractor.mp4.Mp4Extractor$Mp4Track[] r1 = new com.google.android.exoplayer2.extractor.mp4.Mp4Extractor.Mp4Track[r1]
            java.lang.Object[] r1 = r2.toArray(r1)
            com.google.android.exoplayer2.extractor.mp4.Mp4Extractor$Mp4Track[] r1 = (com.google.android.exoplayer2.extractor.mp4.Mp4Extractor.Mp4Track[]) r1
            r0.tracks = r1
            long[][] r1 = calculateAccumulatedSampleSizes(r1)
            r0.accumulatedSampleSizes = r1
            com.google.android.exoplayer2.extractor.ExtractorOutput r1 = r0.extractorOutput
            r1.endTracks()
            com.google.android.exoplayer2.extractor.ExtractorOutput r1 = r0.extractorOutput
            r1.seekMap(r0)
            r2.size()
            return
    }

    private boolean readAtomHeader(com.google.android.exoplayer2.extractor.ExtractorInput r9) throws java.io.IOException, java.lang.InterruptedException {
            r8 = this;
            int r0 = r8.atomHeaderBytesRead
            r1 = 1
            r2 = 8
            r3 = 0
            if (r0 != 0) goto L2a
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r8.atomHeader
            byte[] r0 = r0.data
            boolean r0 = r9.readFully(r0, r3, r2, r1)
            if (r0 != 0) goto L13
            return r3
        L13:
            r8.atomHeaderBytesRead = r2
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r8.atomHeader
            r0.setPosition(r3)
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
            r9.readFully(r0, r2, r2)
            int r0 = r8.atomHeaderBytesRead
            int r0 = r0 + r2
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
            if (r0 < 0) goto Lfd
            int r0 = r8.atomType
            boolean r0 = shouldParseContainerAtom(r0)
            if (r0 == 0) goto Lc0
            long r2 = r9.getPosition()
            long r4 = r8.atomSize
            long r2 = r2 + r4
            int r0 = r8.atomHeaderBytesRead
            long r6 = (long) r0
            long r2 = r2 - r6
            long r6 = (long) r0
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 == 0) goto La3
            int r0 = r8.atomType
            r4 = 1835365473(0x6d657461, float:4.4382975E27)
            if (r0 != r4) goto La3
            r8.maybeSkipRemainingMetaAtomHeaderBytes(r9)
        La3:
            java.util.ArrayDeque<com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom> r9 = r8.containerAtoms
            com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom r0 = new com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom
            int r4 = r8.atomType
            r0.<init>(r4, r2)
            r9.push(r0)
            long r4 = r8.atomSize
            int r9 = r8.atomHeaderBytesRead
            long r6 = (long) r9
            int r9 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r9 != 0) goto Lbc
            r8.processAtomEnded(r2)
            goto Lfc
        Lbc:
            r8.enterReadingAtomHeaderState()
            goto Lfc
        Lc0:
            int r9 = r8.atomType
            boolean r9 = shouldParseLeafAtom(r9)
            if (r9 == 0) goto Lf7
            int r9 = r8.atomHeaderBytesRead
            if (r9 != r2) goto Lce
            r9 = r1
            goto Lcf
        Lce:
            r9 = r3
        Lcf:
            com.google.android.exoplayer2.util.Assertions.checkState(r9)
            long r4 = r8.atomSize
            r6 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r9 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r9 > 0) goto Ldd
            r9 = r1
            goto Lde
        Ldd:
            r9 = r3
        Lde:
            com.google.android.exoplayer2.util.Assertions.checkState(r9)
            com.google.android.exoplayer2.util.ParsableByteArray r9 = new com.google.android.exoplayer2.util.ParsableByteArray
            long r4 = r8.atomSize
            int r0 = (int) r4
            r9.<init>(r0)
            r8.atomData = r9
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r8.atomHeader
            byte[] r0 = r0.data
            byte[] r9 = r9.data
            java.lang.System.arraycopy(r0, r3, r9, r3, r2)
            r8.parserState = r1
            goto Lfc
        Lf7:
            r9 = 0
            r8.atomData = r9
            r8.parserState = r1
        Lfc:
            return r1
        Lfd:
            com.google.android.exoplayer2.ParserException r8 = new com.google.android.exoplayer2.ParserException
            java.lang.String r9 = "Atom size less than header length (unsupported)."
            r8.<init>(r9)
            throw r8
    }

    private boolean readAtomPayload(com.google.android.exoplayer2.extractor.ExtractorInput r10, com.google.android.exoplayer2.extractor.PositionHolder r11) throws java.io.IOException, java.lang.InterruptedException {
            r9 = this;
            long r0 = r9.atomSize
            int r2 = r9.atomHeaderBytesRead
            long r2 = (long) r2
            long r0 = r0 - r2
            long r2 = r10.getPosition()
            long r2 = r2 + r0
            com.google.android.exoplayer2.util.ParsableByteArray r4 = r9.atomData
            r5 = 1
            r6 = 0
            if (r4 == 0) goto L46
            byte[] r11 = r4.data
            int r4 = r9.atomHeaderBytesRead
            int r0 = (int) r0
            r10.readFully(r11, r4, r0)
            int r10 = r9.atomType
            r11 = 1718909296(0x66747970, float:2.8862439E23)
            if (r10 != r11) goto L29
            com.google.android.exoplayer2.util.ParsableByteArray r10 = r9.atomData
            boolean r10 = processFtypAtom(r10)
            r9.isQuickTime = r10
            goto L51
        L29:
            java.util.ArrayDeque<com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom> r10 = r9.containerAtoms
            boolean r10 = r10.isEmpty()
            if (r10 != 0) goto L51
            java.util.ArrayDeque<com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom> r10 = r9.containerAtoms
            java.lang.Object r10 = r10.peek()
            com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom r10 = (com.google.android.exoplayer2.extractor.mp4.Atom.ContainerAtom) r10
            com.google.android.exoplayer2.extractor.mp4.Atom$LeafAtom r11 = new com.google.android.exoplayer2.extractor.mp4.Atom$LeafAtom
            int r0 = r9.atomType
            com.google.android.exoplayer2.util.ParsableByteArray r1 = r9.atomData
            r11.<init>(r0, r1)
            r10.add(r11)
            goto L51
        L46:
            r7 = 262144(0x40000, double:1.295163E-318)
            int r4 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r4 >= 0) goto L53
            int r11 = (int) r0
            r10.skipFully(r11)
        L51:
            r10 = r6
            goto L5b
        L53:
            long r7 = r10.getPosition()
            long r7 = r7 + r0
            r11.position = r7
            r10 = r5
        L5b:
            r9.processAtomEnded(r2)
            if (r10 == 0) goto L66
            int r9 = r9.parserState
            r10 = 2
            if (r9 == r10) goto L66
            return r5
        L66:
            return r6
    }

    private int readSample(com.google.android.exoplayer2.extractor.ExtractorInput r13, com.google.android.exoplayer2.extractor.PositionHolder r14) throws java.io.IOException, java.lang.InterruptedException {
            r12 = this;
            long r0 = r13.getPosition()
            int r2 = r12.sampleTrackIndex
            r3 = -1
            if (r2 != r3) goto L12
            int r2 = r12.getTrackIndexOfNextReadSample(r0)
            r12.sampleTrackIndex = r2
            if (r2 != r3) goto L12
            return r3
        L12:
            com.google.android.exoplayer2.extractor.mp4.Mp4Extractor$Mp4Track[] r2 = r12.tracks
            int r4 = r12.sampleTrackIndex
            r2 = r2[r4]
            com.google.android.exoplayer2.extractor.TrackOutput r4 = r2.trackOutput
            int r5 = r2.sampleIndex
            com.google.android.exoplayer2.extractor.mp4.TrackSampleTable r6 = r2.sampleTable
            long[] r7 = r6.offsets
            r7 = r7[r5]
            int[] r6 = r6.sizes
            r6 = r6[r5]
            long r0 = r7 - r0
            int r9 = r12.sampleBytesRead
            long r9 = (long) r9
            long r0 = r0 + r9
            r9 = 0
            int r9 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            r11 = 1
            if (r9 < 0) goto L119
            r9 = 262144(0x40000, double:1.295163E-318)
            int r9 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            if (r9 < 0) goto L3c
            goto L119
        L3c:
            com.google.android.exoplayer2.extractor.mp4.Track r14 = r2.track
            int r14 = r14.sampleTransformation
            int r14 = (int) r0
            r13.skipFully(r14)
            com.google.android.exoplayer2.extractor.mp4.Track r14 = r2.track
            r0 = 0
            com.google.android.exoplayer2.extractor.mp4.TrackEncryptionBox r14 = r14.getSampleDescriptionEncryptionBox(r0)
            if (r14 == 0) goto L59
            java.lang.String r1 = "itun"
            java.lang.String r14 = r14.schemeType
            boolean r14 = r1.equals(r14)
            if (r14 == 0) goto L59
            r14 = r11
            goto L5a
        L59:
            r14 = r0
        L5a:
            com.google.android.exoplayer2.extractor.mp4.Track r1 = r2.track
            int r7 = r1.nalUnitLengthFieldLength
            if (r7 == 0) goto Lbe
            if (r14 != 0) goto Lbe
            com.google.android.exoplayer2.util.ParsableByteArray r14 = r12.nalLength
            byte[] r14 = r14.data
            r14[r0] = r0
            r14[r11] = r0
            r1 = 2
            r14[r1] = r0
            int r1 = 4 - r7
        L6f:
            int r8 = r12.sampleBytesWritten
            if (r8 >= r6) goto Lbc
            int r8 = r12.sampleCurrentNalBytesRemaining
            if (r8 != 0) goto La8
            r13.readFully(r14, r1, r7)
            int r8 = r12.sampleBytesRead
            int r8 = r8 + r7
            r12.sampleBytesRead = r8
            com.google.android.exoplayer2.util.ParsableByteArray r8 = r12.nalLength
            r8.setPosition(r0)
            com.google.android.exoplayer2.util.ParsableByteArray r8 = r12.nalLength
            int r8 = r8.readInt()
            if (r8 < 0) goto La0
            r12.sampleCurrentNalBytesRemaining = r8
            com.google.android.exoplayer2.util.ParsableByteArray r8 = r12.nalStartCode
            r8.setPosition(r0)
            com.google.android.exoplayer2.util.ParsableByteArray r8 = r12.nalStartCode
            r9 = 4
            r4.sampleData(r8, r9)
            int r8 = r12.sampleBytesWritten
            int r8 = r8 + r9
            r12.sampleBytesWritten = r8
            int r6 = r6 + r1
            goto L6f
        La0:
            com.google.android.exoplayer2.ParserException r12 = new com.google.android.exoplayer2.ParserException
            java.lang.String r13 = "Invalid NAL length"
            r12.<init>(r13)
            throw r12
        La8:
            int r8 = r4.sampleData(r13, r8, r0)
            int r9 = r12.sampleBytesRead
            int r9 = r9 + r8
            r12.sampleBytesRead = r9
            int r9 = r12.sampleBytesWritten
            int r9 = r9 + r8
            r12.sampleBytesWritten = r9
            int r9 = r12.sampleCurrentNalBytesRemaining
            int r9 = r9 - r8
            r12.sampleCurrentNalBytesRemaining = r9
            goto L6f
        Lbc:
            r8 = r6
            goto Lfa
        Lbe:
            com.google.android.exoplayer2.Format r14 = r1.format
            java.lang.String r14 = r14.sampleMimeType
            java.lang.String r1 = "audio/ac4"
            boolean r14 = r1.equals(r14)
            if (r14 == 0) goto Le0
            int r14 = r12.sampleBytesWritten
            if (r14 != 0) goto Lde
            com.google.android.exoplayer2.util.ParsableByteArray r14 = r12.scratch
            com.google.android.exoplayer2.audio.Ac4Util.getAc4SampleHeader(r6, r14)
            com.google.android.exoplayer2.util.ParsableByteArray r14 = r12.scratch
            r1 = 7
            r4.sampleData(r14, r1)
            int r14 = r12.sampleBytesWritten
            int r14 = r14 + r1
            r12.sampleBytesWritten = r14
        Lde:
            int r6 = r6 + 7
        Le0:
            int r14 = r12.sampleBytesWritten
            if (r14 >= r6) goto Lbc
            int r14 = r6 - r14
            int r14 = r4.sampleData(r13, r14, r0)
            int r1 = r12.sampleBytesRead
            int r1 = r1 + r14
            r12.sampleBytesRead = r1
            int r1 = r12.sampleBytesWritten
            int r1 = r1 + r14
            r12.sampleBytesWritten = r1
            int r1 = r12.sampleCurrentNalBytesRemaining
            int r1 = r1 - r14
            r12.sampleCurrentNalBytesRemaining = r1
            goto Le0
        Lfa:
            com.google.android.exoplayer2.extractor.mp4.TrackSampleTable r13 = r2.sampleTable
            long[] r14 = r13.timestampsUs
            r6 = r14[r5]
            int[] r13 = r13.flags
            r13 = r13[r5]
            r9 = 0
            r10 = 0
            r5 = r6
            r7 = r13
            r4.sampleMetadata(r5, r7, r8, r9, r10)
            int r13 = r2.sampleIndex
            int r13 = r13 + r11
            r2.sampleIndex = r13
            r12.sampleTrackIndex = r3
            r12.sampleBytesRead = r0
            r12.sampleBytesWritten = r0
            r12.sampleCurrentNalBytesRemaining = r0
            return r0
        L119:
            r14.position = r7
            return r11
    }

    private static boolean shouldParseContainerAtom(int r1) {
            r0 = 1836019574(0x6d6f6f76, float:4.631354E27)
            if (r1 == r0) goto L2b
            r0 = 1953653099(0x7472616b, float:7.681346E31)
            if (r1 == r0) goto L2b
            r0 = 1835297121(0x6d646961, float:4.4181236E27)
            if (r1 == r0) goto L2b
            r0 = 1835626086(0x6d696e66, float:4.515217E27)
            if (r1 == r0) goto L2b
            r0 = 1937007212(0x7374626c, float:1.9362132E31)
            if (r1 == r0) goto L2b
            r0 = 1701082227(0x65647473, float:6.742798E22)
            if (r1 == r0) goto L2b
            r0 = 1835365473(0x6d657461, float:4.4382975E27)
            if (r1 == r0) goto L2b
            r0 = 1953654118(0x74726566, float:7.6818386E31)
            if (r1 != r0) goto L29
            goto L2b
        L29:
            r1 = 0
            return r1
        L2b:
            r1 = 1
            return r1
    }

    private static boolean shouldParseLeafAtom(int r1) {
            r0 = 1835296868(0x6d646864, float:4.418049E27)
            if (r1 == r0) goto L67
            r0 = 1836476516(0x6d766864, float:4.7662196E27)
            if (r1 == r0) goto L67
            r0 = 1751411826(0x68646c72, float:4.3148E24)
            if (r1 == r0) goto L67
            r0 = 1937011556(0x73747364, float:1.9367383E31)
            if (r1 == r0) goto L67
            r0 = 1937011827(0x73747473, float:1.9367711E31)
            if (r1 == r0) goto L67
            r0 = 1937011571(0x73747373, float:1.9367401E31)
            if (r1 == r0) goto L67
            r0 = 1668576371(0x63747473, float:4.5093966E21)
            if (r1 == r0) goto L67
            r0 = 1701606260(0x656c7374, float:6.9788014E22)
            if (r1 == r0) goto L67
            r0 = 1937011555(0x73747363, float:1.9367382E31)
            if (r1 == r0) goto L67
            r0 = 1937011578(0x7374737a, float:1.936741E31)
            if (r1 == r0) goto L67
            r0 = 1937013298(0x73747a32, float:1.9369489E31)
            if (r1 == r0) goto L67
            r0 = 1937007471(0x7374636f, float:1.9362445E31)
            if (r1 == r0) goto L67
            r0 = 1668232756(0x636f3634, float:4.4126776E21)
            if (r1 == r0) goto L67
            r0 = 1953196132(0x746b6864, float:7.46037E31)
            if (r1 == r0) goto L67
            r0 = 1718909296(0x66747970, float:2.8862439E23)
            if (r1 == r0) goto L67
            r0 = 1969517665(0x75647461, float:2.8960062E32)
            if (r1 == r0) goto L67
            r0 = 1801812339(0x6b657973, float:2.7741754E26)
            if (r1 == r0) goto L67
            r0 = 1768715124(0x696c7374, float:1.7865732E25)
            if (r1 == r0) goto L67
            r0 = 1701604967(0x656c6e67, float:6.978219E22)
            if (r1 == r0) goto L67
            r0 = 1667785072(0x63686170, float:4.2866657E21)
            if (r1 != r0) goto L65
            goto L67
        L65:
            r1 = 0
            return r1
        L67:
            r1 = 1
            return r1
    }

    private void updateSampleIndices(long r7) {
            r6 = this;
            com.google.android.exoplayer2.extractor.mp4.Mp4Extractor$Mp4Track[] r6 = r6.tracks
            int r0 = r6.length
            r1 = 0
        L4:
            if (r1 >= r0) goto L1a
            r2 = r6[r1]
            com.google.android.exoplayer2.extractor.mp4.TrackSampleTable r3 = r2.sampleTable
            int r4 = r3.getIndexOfEarlierOrEqualSynchronizationSample(r7)
            r5 = -1
            if (r4 != r5) goto L15
            int r4 = r3.getIndexOfLaterOrEqualSynchronizationSample(r7)
        L15:
            r2.sampleIndex = r4
            int r1 = r1 + 1
            goto L4
        L1a:
            return
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public long getDurationUs() {
            r2 = this;
            long r0 = r2.durationUs
            return r0
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public com.google.android.exoplayer2.extractor.SeekMap.SeekPoints getSeekPoints(long r13) {
            r12 = this;
            com.google.android.exoplayer2.extractor.mp4.Mp4Extractor$Mp4Track[] r0 = r12.tracks
            int r1 = r0.length
            if (r1 != 0) goto Ld
            com.google.android.exoplayer2.extractor.SeekMap$SeekPoints r12 = new com.google.android.exoplayer2.extractor.SeekMap$SeekPoints
            com.google.android.exoplayer2.extractor.SeekPoint r13 = com.google.android.exoplayer2.extractor.SeekPoint.START
            r12.<init>(r13)
            return r12
        Ld:
            int r1 = r12.firstVideoTrackIndex
            r2 = -1
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5 = -1
            if (r1 == r2) goto L51
            r0 = r0[r1]
            com.google.android.exoplayer2.extractor.mp4.TrackSampleTable r0 = r0.sampleTable
            int r1 = getSynchronizationSampleIndex(r0, r13)
            if (r1 != r2) goto L2b
            com.google.android.exoplayer2.extractor.SeekMap$SeekPoints r12 = new com.google.android.exoplayer2.extractor.SeekMap$SeekPoints
            com.google.android.exoplayer2.extractor.SeekPoint r13 = com.google.android.exoplayer2.extractor.SeekPoint.START
            r12.<init>(r13)
            return r12
        L2b:
            long[] r7 = r0.timestampsUs
            r7 = r7[r1]
            long[] r9 = r0.offsets
            r9 = r9[r1]
            int r11 = (r7 > r13 ? 1 : (r7 == r13 ? 0 : -1))
            if (r11 >= 0) goto L4e
            int r11 = r0.sampleCount
            int r11 = r11 + (-1)
            if (r1 >= r11) goto L4e
            int r13 = r0.getIndexOfLaterOrEqualSynchronizationSample(r13)
            if (r13 == r2) goto L4e
            if (r13 == r1) goto L4e
            long[] r14 = r0.timestampsUs
            r1 = r14[r13]
            long[] r14 = r0.offsets
            r5 = r14[r13]
            goto L4f
        L4e:
            r1 = r3
        L4f:
            r13 = r7
            goto L57
        L51:
            r9 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r1 = r3
        L57:
            r0 = 0
        L58:
            com.google.android.exoplayer2.extractor.mp4.Mp4Extractor$Mp4Track[] r7 = r12.tracks
            int r8 = r7.length
            if (r0 >= r8) goto L75
            int r8 = r12.firstVideoTrackIndex
            if (r0 == r8) goto L72
            r7 = r7[r0]
            com.google.android.exoplayer2.extractor.mp4.TrackSampleTable r7 = r7.sampleTable
            long r8 = maybeAdjustSeekOffset(r7, r13, r9)
            int r10 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r10 == 0) goto L71
            long r5 = maybeAdjustSeekOffset(r7, r1, r5)
        L71:
            r9 = r8
        L72:
            int r0 = r0 + 1
            goto L58
        L75:
            com.google.android.exoplayer2.extractor.SeekPoint r12 = new com.google.android.exoplayer2.extractor.SeekPoint
            r12.<init>(r13, r9)
            int r13 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r13 != 0) goto L84
            com.google.android.exoplayer2.extractor.SeekMap$SeekPoints r13 = new com.google.android.exoplayer2.extractor.SeekMap$SeekPoints
            r13.<init>(r12)
            return r13
        L84:
            com.google.android.exoplayer2.extractor.SeekPoint r13 = new com.google.android.exoplayer2.extractor.SeekPoint
            r13.<init>(r1, r5)
            com.google.android.exoplayer2.extractor.SeekMap$SeekPoints r14 = new com.google.android.exoplayer2.extractor.SeekMap$SeekPoints
            r14.<init>(r12, r13)
            return r14
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void init(com.google.android.exoplayer2.extractor.ExtractorOutput r1) {
            r0 = this;
            r0.extractorOutput = r1
            return
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public boolean isSeekable() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public int read(com.google.android.exoplayer2.extractor.ExtractorInput r3, com.google.android.exoplayer2.extractor.PositionHolder r4) throws java.io.IOException, java.lang.InterruptedException {
            r2 = this;
        L0:
            int r0 = r2.parserState
            if (r0 == 0) goto L1c
            r1 = 1
            if (r0 == r1) goto L15
            r1 = 2
            if (r0 != r1) goto Lf
            int r2 = r2.readSample(r3, r4)
            return r2
        Lf:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            r2.<init>()
            throw r2
        L15:
            boolean r0 = r2.readAtomPayload(r3, r4)
            if (r0 == 0) goto L0
            return r1
        L1c:
            boolean r0 = r2.readAtomHeader(r3)
            if (r0 != 0) goto L0
            r2 = -1
            return r2
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void seek(long r3, long r5) {
            r2 = this;
            java.util.ArrayDeque<com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom> r0 = r2.containerAtoms
            r0.clear()
            r0 = 0
            r2.atomHeaderBytesRead = r0
            r1 = -1
            r2.sampleTrackIndex = r1
            r2.sampleBytesRead = r0
            r2.sampleBytesWritten = r0
            r2.sampleCurrentNalBytesRemaining = r0
            r0 = 0
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 != 0) goto L1b
            r2.enterReadingAtomHeaderState()
            return
        L1b:
            com.google.android.exoplayer2.extractor.mp4.Mp4Extractor$Mp4Track[] r3 = r2.tracks
            if (r3 == 0) goto L22
            r2.updateSampleIndices(r5)
        L22:
            return
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public boolean sniff(com.google.android.exoplayer2.extractor.ExtractorInput r1) throws java.io.IOException, java.lang.InterruptedException {
            r0 = this;
            boolean r0 = com.google.android.exoplayer2.extractor.mp4.Sniffer.sniffUnfragmented(r1)
            return r0
    }
}
