package com.google.android.exoplayer2.extractor.ts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class TsExtractor implements com.google.android.exoplayer2.extractor.Extractor {
    private static final long AC3_FORMAT_IDENTIFIER = 1094921523;
    private static final long AC4_FORMAT_IDENTIFIER = 1094921524;
    private static final int BUFFER_SIZE = 9400;
    private static final long E_AC3_FORMAT_IDENTIFIER = 1161904947;
    public static final com.google.android.exoplayer2.extractor.ExtractorsFactory FACTORY = null;
    private static final long HEVC_FORMAT_IDENTIFIER = 1212503619;
    private static final int MAX_PID_PLUS_ONE = 8192;
    public static final int MODE_HLS = 2;
    public static final int MODE_MULTI_PMT = 0;
    public static final int MODE_SINGLE_PMT = 1;
    private static final int SNIFF_TS_PACKET_COUNT = 5;
    public static final int TS_PACKET_SIZE = 188;
    private static final int TS_PAT_PID = 0;
    public static final int TS_STREAM_TYPE_AAC_ADTS = 15;
    public static final int TS_STREAM_TYPE_AAC_LATM = 17;
    public static final int TS_STREAM_TYPE_AC3 = 129;
    public static final int TS_STREAM_TYPE_AC4 = 172;
    public static final int TS_STREAM_TYPE_DTS = 138;
    public static final int TS_STREAM_TYPE_DVBSUBS = 89;
    public static final int TS_STREAM_TYPE_ENCRYPTED_AAC_ADTS = 207;
    public static final int TS_STREAM_TYPE_ENCRYPTED_H264 = 219;
    public static final int TS_STREAM_TYPE_E_AC3 = 135;
    public static final int TS_STREAM_TYPE_H262 = 2;
    public static final int TS_STREAM_TYPE_H264 = 27;
    public static final int TS_STREAM_TYPE_H265 = 36;
    public static final int TS_STREAM_TYPE_HDMV_DTS = 130;
    public static final int TS_STREAM_TYPE_ID3 = 21;
    public static final int TS_STREAM_TYPE_MPA = 3;
    public static final int TS_STREAM_TYPE_MPA_LSF = 4;
    public static final int TS_STREAM_TYPE_SPLICE_INFO = 134;
    public static final int TS_SYNC_BYTE = 71;
    private int bytesSinceLastSync;
    private final android.util.SparseIntArray continuityCounters;
    private final com.google.android.exoplayer2.extractor.ts.TsDurationReader durationReader;
    private boolean hasOutputSeekMap;
    private com.google.android.exoplayer2.extractor.ts.TsPayloadReader id3Reader;
    private final int mode;
    private com.google.android.exoplayer2.extractor.ExtractorOutput output;
    private final com.google.android.exoplayer2.extractor.ts.TsPayloadReader.Factory payloadReaderFactory;
    private int pcrPid;
    private boolean pendingSeekToStart;
    private int remainingPmts;
    private final java.util.List<com.google.android.exoplayer2.util.TimestampAdjuster> timestampAdjusters;
    private final android.util.SparseBooleanArray trackIds;
    private final android.util.SparseBooleanArray trackPids;
    private boolean tracksEnded;
    private com.google.android.exoplayer2.extractor.ts.TsBinarySearchSeeker tsBinarySearchSeeker;
    private final com.google.android.exoplayer2.util.ParsableByteArray tsPacketBuffer;
    private final android.util.SparseArray<com.google.android.exoplayer2.extractor.ts.TsPayloadReader> tsPayloadReaders;

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.annotation.Documented
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface Mode {
    }

    /* JADX INFO: compiled from: MusicApp */
    public class PatReader implements com.google.android.exoplayer2.extractor.ts.SectionPayloadReader {
        private final com.google.android.exoplayer2.util.ParsableBitArray patScratch;
        final /* synthetic */ com.google.android.exoplayer2.extractor.ts.TsExtractor this$0;

        public PatReader(com.google.android.exoplayer2.extractor.ts.TsExtractor r2) {
                r1 = this;
                r1.this$0 = r2
                r1.<init>()
                com.google.android.exoplayer2.util.ParsableBitArray r2 = new com.google.android.exoplayer2.util.ParsableBitArray
                r0 = 4
                byte[] r0 = new byte[r0]
                r2.<init>(r0)
                r1.patScratch = r2
                return
        }

        @Override // com.google.android.exoplayer2.extractor.ts.SectionPayloadReader
        public void consume(com.google.android.exoplayer2.util.ParsableByteArray r10) {
                r9 = this;
                int r0 = r10.readUnsignedByte()
                if (r0 == 0) goto L7
                goto L67
            L7:
                r0 = 7
                r10.skipBytes(r0)
                int r0 = r10.bytesLeft()
                r1 = 4
                int r0 = r0 / r1
                r2 = 0
                r3 = r2
            L13:
                if (r3 >= r0) goto L55
                com.google.android.exoplayer2.util.ParsableBitArray r4 = r9.patScratch
                r10.readBytes(r4, r1)
                com.google.android.exoplayer2.util.ParsableBitArray r4 = r9.patScratch
                r5 = 16
                int r4 = r4.readBits(r5)
                com.google.android.exoplayer2.util.ParsableBitArray r5 = r9.patScratch
                r6 = 3
                r5.skipBits(r6)
                r5 = 13
                if (r4 != 0) goto L32
                com.google.android.exoplayer2.util.ParsableBitArray r4 = r9.patScratch
                r4.skipBits(r5)
                goto L52
            L32:
                com.google.android.exoplayer2.util.ParsableBitArray r4 = r9.patScratch
                int r4 = r4.readBits(r5)
                com.google.android.exoplayer2.extractor.ts.TsExtractor r5 = r9.this$0
                android.util.SparseArray r5 = com.google.android.exoplayer2.extractor.ts.TsExtractor.access$000(r5)
                com.google.android.exoplayer2.extractor.ts.SectionReader r6 = new com.google.android.exoplayer2.extractor.ts.SectionReader
                com.google.android.exoplayer2.extractor.ts.TsExtractor$PmtReader r7 = new com.google.android.exoplayer2.extractor.ts.TsExtractor$PmtReader
                com.google.android.exoplayer2.extractor.ts.TsExtractor r8 = r9.this$0
                r7.<init>(r8, r4)
                r6.<init>(r7)
                r5.put(r4, r6)
                com.google.android.exoplayer2.extractor.ts.TsExtractor r4 = r9.this$0
                com.google.android.exoplayer2.extractor.ts.TsExtractor.access$108(r4)
            L52:
                int r3 = r3 + 1
                goto L13
            L55:
                com.google.android.exoplayer2.extractor.ts.TsExtractor r10 = r9.this$0
                int r10 = com.google.android.exoplayer2.extractor.ts.TsExtractor.access$200(r10)
                r0 = 2
                if (r10 == r0) goto L67
                com.google.android.exoplayer2.extractor.ts.TsExtractor r9 = r9.this$0
                android.util.SparseArray r9 = com.google.android.exoplayer2.extractor.ts.TsExtractor.access$000(r9)
                r9.remove(r2)
            L67:
                return
        }

        @Override // com.google.android.exoplayer2.extractor.ts.SectionPayloadReader
        public void init(com.google.android.exoplayer2.util.TimestampAdjuster r1, com.google.android.exoplayer2.extractor.ExtractorOutput r2, com.google.android.exoplayer2.extractor.ts.TsPayloadReader.TrackIdGenerator r3) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class PmtReader implements com.google.android.exoplayer2.extractor.ts.SectionPayloadReader {
        private static final int TS_PMT_DESC_AC3 = 106;
        private static final int TS_PMT_DESC_DTS = 123;
        private static final int TS_PMT_DESC_DVBSUBS = 89;
        private static final int TS_PMT_DESC_DVB_EXT = 127;
        private static final int TS_PMT_DESC_DVB_EXT_AC4 = 21;
        private static final int TS_PMT_DESC_EAC3 = 122;
        private static final int TS_PMT_DESC_ISO639_LANG = 10;
        private static final int TS_PMT_DESC_REGISTRATION = 5;
        private final int pid;
        private final com.google.android.exoplayer2.util.ParsableBitArray pmtScratch;
        final /* synthetic */ com.google.android.exoplayer2.extractor.ts.TsExtractor this$0;
        private final android.util.SparseIntArray trackIdToPidScratch;
        private final android.util.SparseArray<com.google.android.exoplayer2.extractor.ts.TsPayloadReader> trackIdToReaderScratch;

        public PmtReader(com.google.android.exoplayer2.extractor.ts.TsExtractor r2, int r3) {
                r1 = this;
                r1.this$0 = r2
                r1.<init>()
                com.google.android.exoplayer2.util.ParsableBitArray r2 = new com.google.android.exoplayer2.util.ParsableBitArray
                r0 = 5
                byte[] r0 = new byte[r0]
                r2.<init>(r0)
                r1.pmtScratch = r2
                android.util.SparseArray r2 = new android.util.SparseArray
                r2.<init>()
                r1.trackIdToReaderScratch = r2
                android.util.SparseIntArray r2 = new android.util.SparseIntArray
                r2.<init>()
                r1.trackIdToPidScratch = r2
                r1.pid = r3
                return
        }

        private com.google.android.exoplayer2.extractor.ts.TsPayloadReader.EsInfo readEsInfo(com.google.android.exoplayer2.util.ParsableByteArray r12, int r13) {
                r11 = this;
                int r11 = r12.getPosition()
                int r13 = r13 + r11
                r0 = -1
                r1 = 0
                r2 = r1
            L8:
                int r3 = r12.getPosition()
                if (r3 >= r13) goto Lb1
                int r3 = r12.readUnsignedByte()
                int r4 = r12.readUnsignedByte()
                int r5 = r12.getPosition()
                int r5 = r5 + r4
                r4 = 5
                r6 = 172(0xac, float:2.41E-43)
                r7 = 135(0x87, float:1.89E-43)
                r8 = 129(0x81, float:1.81E-43)
                if (r3 != r4) goto L4c
                long r3 = r12.readUnsignedInt()
                r9 = 1094921523(0x41432d33, double:5.409631094E-315)
                int r9 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
                if (r9 != 0) goto L30
                goto L50
            L30:
                r8 = 1161904947(0x45414333, double:5.74057318E-315)
                int r8 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
                if (r8 != 0) goto L38
                goto L56
            L38:
                r7 = 1094921524(0x41432d34, double:5.4096311E-315)
                int r7 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
                if (r7 != 0) goto L42
            L3f:
                r0 = r6
                goto La7
            L42:
                r6 = 1212503619(0x48455643, double:5.990563836E-315)
                int r3 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
                if (r3 != 0) goto La7
                r0 = 36
                goto La7
            L4c:
                r4 = 106(0x6a, float:1.49E-43)
                if (r3 != r4) goto L52
            L50:
                r0 = r8
                goto La7
            L52:
                r4 = 122(0x7a, float:1.71E-43)
                if (r3 != r4) goto L58
            L56:
                r0 = r7
                goto La7
            L58:
                r4 = 127(0x7f, float:1.78E-43)
                if (r3 != r4) goto L65
                int r3 = r12.readUnsignedByte()
                r4 = 21
                if (r3 != r4) goto La7
                goto L3f
            L65:
                r4 = 123(0x7b, float:1.72E-43)
                if (r3 != r4) goto L6c
                r0 = 138(0x8a, float:1.93E-43)
                goto La7
            L6c:
                r4 = 10
                r6 = 3
                if (r3 != r4) goto L7a
                java.lang.String r1 = r12.readString(r6)
                java.lang.String r1 = r1.trim()
                goto La7
            L7a:
                r4 = 89
                if (r3 != r4) goto La7
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
            L83:
                int r2 = r12.getPosition()
                if (r2 >= r5) goto La5
                java.lang.String r2 = r12.readString(r6)
                java.lang.String r2 = r2.trim()
                int r3 = r12.readUnsignedByte()
                r7 = 4
                byte[] r8 = new byte[r7]
                r9 = 0
                r12.readBytes(r8, r9, r7)
                com.google.android.exoplayer2.extractor.ts.TsPayloadReader$DvbSubtitleInfo r7 = new com.google.android.exoplayer2.extractor.ts.TsPayloadReader$DvbSubtitleInfo
                r7.<init>(r2, r3, r8)
                r0.add(r7)
                goto L83
            La5:
                r2 = r0
                r0 = r4
            La7:
                int r3 = r12.getPosition()
                int r5 = r5 - r3
                r12.skipBytes(r5)
                goto L8
            Lb1:
                r12.setPosition(r13)
                com.google.android.exoplayer2.extractor.ts.TsPayloadReader$EsInfo r3 = new com.google.android.exoplayer2.extractor.ts.TsPayloadReader$EsInfo
                byte[] r12 = r12.data
                byte[] r11 = java.util.Arrays.copyOfRange(r12, r11, r13)
                r3.<init>(r0, r1, r2, r11)
                return r3
        }

        @Override // com.google.android.exoplayer2.extractor.ts.SectionPayloadReader
        public void consume(com.google.android.exoplayer2.util.ParsableByteArray r17) {
                r16 = this;
                r0 = r16
                r1 = r17
                int r2 = r1.readUnsignedByte()
                r3 = 2
                if (r2 == r3) goto Ld
                goto L207
            Ld:
                com.google.android.exoplayer2.extractor.ts.TsExtractor r2 = r0.this$0
                int r2 = com.google.android.exoplayer2.extractor.ts.TsExtractor.access$200(r2)
                r4 = 0
                r5 = 1
                if (r2 == r5) goto L47
                com.google.android.exoplayer2.extractor.ts.TsExtractor r2 = r0.this$0
                int r2 = com.google.android.exoplayer2.extractor.ts.TsExtractor.access$200(r2)
                if (r2 == r3) goto L47
                com.google.android.exoplayer2.extractor.ts.TsExtractor r2 = r0.this$0
                int r2 = com.google.android.exoplayer2.extractor.ts.TsExtractor.access$100(r2)
                if (r2 != r5) goto L28
                goto L47
            L28:
                com.google.android.exoplayer2.util.TimestampAdjuster r2 = new com.google.android.exoplayer2.util.TimestampAdjuster
                com.google.android.exoplayer2.extractor.ts.TsExtractor r6 = r0.this$0
                java.util.List r6 = com.google.android.exoplayer2.extractor.ts.TsExtractor.access$300(r6)
                java.lang.Object r6 = r6.get(r4)
                com.google.android.exoplayer2.util.TimestampAdjuster r6 = (com.google.android.exoplayer2.util.TimestampAdjuster) r6
                long r6 = r6.getFirstSampleTimestampUs()
                r2.<init>(r6)
                com.google.android.exoplayer2.extractor.ts.TsExtractor r6 = r0.this$0
                java.util.List r6 = com.google.android.exoplayer2.extractor.ts.TsExtractor.access$300(r6)
                r6.add(r2)
                goto L53
            L47:
                com.google.android.exoplayer2.extractor.ts.TsExtractor r2 = r0.this$0
                java.util.List r2 = com.google.android.exoplayer2.extractor.ts.TsExtractor.access$300(r2)
                java.lang.Object r2 = r2.get(r4)
                com.google.android.exoplayer2.util.TimestampAdjuster r2 = (com.google.android.exoplayer2.util.TimestampAdjuster) r2
            L53:
                r1.skipBytes(r3)
                int r6 = r1.readUnsignedShort()
                r7 = 3
                r1.skipBytes(r7)
                com.google.android.exoplayer2.util.ParsableBitArray r8 = r0.pmtScratch
                r1.readBytes(r8, r3)
                com.google.android.exoplayer2.util.ParsableBitArray r8 = r0.pmtScratch
                r8.skipBits(r7)
                com.google.android.exoplayer2.extractor.ts.TsExtractor r8 = r0.this$0
                com.google.android.exoplayer2.util.ParsableBitArray r9 = r0.pmtScratch
                r10 = 13
                int r9 = r9.readBits(r10)
                com.google.android.exoplayer2.extractor.ts.TsExtractor.access$402(r8, r9)
                com.google.android.exoplayer2.util.ParsableBitArray r8 = r0.pmtScratch
                r1.readBytes(r8, r3)
                com.google.android.exoplayer2.util.ParsableBitArray r8 = r0.pmtScratch
                r9 = 4
                r8.skipBits(r9)
                com.google.android.exoplayer2.util.ParsableBitArray r8 = r0.pmtScratch
                r11 = 12
                int r8 = r8.readBits(r11)
                r1.skipBytes(r8)
                com.google.android.exoplayer2.extractor.ts.TsExtractor r8 = r0.this$0
                int r8 = com.google.android.exoplayer2.extractor.ts.TsExtractor.access$200(r8)
                r12 = 8192(0x2000, float:1.148E-41)
                r13 = 21
                if (r8 != r3) goto Lc8
                com.google.android.exoplayer2.extractor.ts.TsExtractor r8 = r0.this$0
                com.google.android.exoplayer2.extractor.ts.TsPayloadReader r8 = com.google.android.exoplayer2.extractor.ts.TsExtractor.access$500(r8)
                if (r8 != 0) goto Lc8
                com.google.android.exoplayer2.extractor.ts.TsPayloadReader$EsInfo r8 = new com.google.android.exoplayer2.extractor.ts.TsPayloadReader$EsInfo
                byte[] r14 = com.google.android.exoplayer2.util.Util.EMPTY_BYTE_ARRAY
                r15 = 0
                r8.<init>(r13, r15, r15, r14)
                com.google.android.exoplayer2.extractor.ts.TsExtractor r14 = r0.this$0
                com.google.android.exoplayer2.extractor.ts.TsPayloadReader$Factory r15 = com.google.android.exoplayer2.extractor.ts.TsExtractor.access$600(r14)
                com.google.android.exoplayer2.extractor.ts.TsPayloadReader r8 = r15.createPayloadReader(r13, r8)
                com.google.android.exoplayer2.extractor.ts.TsExtractor.access$502(r14, r8)
                com.google.android.exoplayer2.extractor.ts.TsExtractor r8 = r0.this$0
                com.google.android.exoplayer2.extractor.ts.TsPayloadReader r8 = com.google.android.exoplayer2.extractor.ts.TsExtractor.access$500(r8)
                com.google.android.exoplayer2.extractor.ts.TsExtractor r14 = r0.this$0
                com.google.android.exoplayer2.extractor.ExtractorOutput r14 = com.google.android.exoplayer2.extractor.ts.TsExtractor.access$700(r14)
                com.google.android.exoplayer2.extractor.ts.TsPayloadReader$TrackIdGenerator r15 = new com.google.android.exoplayer2.extractor.ts.TsPayloadReader$TrackIdGenerator
                r15.<init>(r6, r13, r12)
                r8.init(r2, r14, r15)
            Lc8:
                android.util.SparseArray<com.google.android.exoplayer2.extractor.ts.TsPayloadReader> r8 = r0.trackIdToReaderScratch
                r8.clear()
                android.util.SparseIntArray r8 = r0.trackIdToPidScratch
                r8.clear()
                int r8 = r1.bytesLeft()
            Ld6:
                if (r8 <= 0) goto L15b
                com.google.android.exoplayer2.util.ParsableBitArray r14 = r0.pmtScratch
                r15 = 5
                r1.readBytes(r14, r15)
                com.google.android.exoplayer2.util.ParsableBitArray r14 = r0.pmtScratch
                r15 = 8
                int r14 = r14.readBits(r15)
                com.google.android.exoplayer2.util.ParsableBitArray r15 = r0.pmtScratch
                r15.skipBits(r7)
                com.google.android.exoplayer2.util.ParsableBitArray r15 = r0.pmtScratch
                int r15 = r15.readBits(r10)
                com.google.android.exoplayer2.util.ParsableBitArray r7 = r0.pmtScratch
                r7.skipBits(r9)
                com.google.android.exoplayer2.util.ParsableBitArray r7 = r0.pmtScratch
                int r7 = r7.readBits(r11)
                com.google.android.exoplayer2.extractor.ts.TsPayloadReader$EsInfo r9 = r0.readEsInfo(r1, r7)
                r10 = 6
                if (r14 != r10) goto L105
                int r14 = r9.streamType
            L105:
                int r7 = r7 + 5
                int r8 = r8 - r7
                com.google.android.exoplayer2.extractor.ts.TsExtractor r7 = r0.this$0
                int r7 = com.google.android.exoplayer2.extractor.ts.TsExtractor.access$200(r7)
                if (r7 != r3) goto L112
                r7 = r14
                goto L113
            L112:
                r7 = r15
            L113:
                com.google.android.exoplayer2.extractor.ts.TsExtractor r10 = r0.this$0
                android.util.SparseBooleanArray r10 = com.google.android.exoplayer2.extractor.ts.TsExtractor.access$800(r10)
                boolean r10 = r10.get(r7)
                if (r10 == 0) goto L120
                goto L155
            L120:
                com.google.android.exoplayer2.extractor.ts.TsExtractor r10 = r0.this$0
                int r10 = com.google.android.exoplayer2.extractor.ts.TsExtractor.access$200(r10)
                if (r10 != r3) goto L131
                if (r14 != r13) goto L131
                com.google.android.exoplayer2.extractor.ts.TsExtractor r9 = r0.this$0
                com.google.android.exoplayer2.extractor.ts.TsPayloadReader r9 = com.google.android.exoplayer2.extractor.ts.TsExtractor.access$500(r9)
                goto L13b
            L131:
                com.google.android.exoplayer2.extractor.ts.TsExtractor r10 = r0.this$0
                com.google.android.exoplayer2.extractor.ts.TsPayloadReader$Factory r10 = com.google.android.exoplayer2.extractor.ts.TsExtractor.access$600(r10)
                com.google.android.exoplayer2.extractor.ts.TsPayloadReader r9 = r10.createPayloadReader(r14, r9)
            L13b:
                com.google.android.exoplayer2.extractor.ts.TsExtractor r10 = r0.this$0
                int r10 = com.google.android.exoplayer2.extractor.ts.TsExtractor.access$200(r10)
                if (r10 != r3) goto L14b
                android.util.SparseIntArray r10 = r0.trackIdToPidScratch
                int r10 = r10.get(r7, r12)
                if (r15 >= r10) goto L155
            L14b:
                android.util.SparseIntArray r10 = r0.trackIdToPidScratch
                r10.put(r7, r15)
                android.util.SparseArray<com.google.android.exoplayer2.extractor.ts.TsPayloadReader> r10 = r0.trackIdToReaderScratch
                r10.put(r7, r9)
            L155:
                r7 = 3
                r9 = 4
                r10 = 13
                goto Ld6
            L15b:
                android.util.SparseIntArray r1 = r0.trackIdToPidScratch
                int r1 = r1.size()
                r7 = r4
            L162:
                if (r7 >= r1) goto L1ae
                android.util.SparseIntArray r8 = r0.trackIdToPidScratch
                int r8 = r8.keyAt(r7)
                android.util.SparseIntArray r9 = r0.trackIdToPidScratch
                int r9 = r9.valueAt(r7)
                com.google.android.exoplayer2.extractor.ts.TsExtractor r10 = r0.this$0
                android.util.SparseBooleanArray r10 = com.google.android.exoplayer2.extractor.ts.TsExtractor.access$800(r10)
                r10.put(r8, r5)
                com.google.android.exoplayer2.extractor.ts.TsExtractor r10 = r0.this$0
                android.util.SparseBooleanArray r10 = com.google.android.exoplayer2.extractor.ts.TsExtractor.access$900(r10)
                r10.put(r9, r5)
                android.util.SparseArray<com.google.android.exoplayer2.extractor.ts.TsPayloadReader> r10 = r0.trackIdToReaderScratch
                java.lang.Object r10 = r10.valueAt(r7)
                com.google.android.exoplayer2.extractor.ts.TsPayloadReader r10 = (com.google.android.exoplayer2.extractor.ts.TsPayloadReader) r10
                if (r10 == 0) goto L1ab
                com.google.android.exoplayer2.extractor.ts.TsExtractor r11 = r0.this$0
                com.google.android.exoplayer2.extractor.ts.TsPayloadReader r11 = com.google.android.exoplayer2.extractor.ts.TsExtractor.access$500(r11)
                if (r10 == r11) goto L1a2
                com.google.android.exoplayer2.extractor.ts.TsExtractor r11 = r0.this$0
                com.google.android.exoplayer2.extractor.ExtractorOutput r11 = com.google.android.exoplayer2.extractor.ts.TsExtractor.access$700(r11)
                com.google.android.exoplayer2.extractor.ts.TsPayloadReader$TrackIdGenerator r13 = new com.google.android.exoplayer2.extractor.ts.TsPayloadReader$TrackIdGenerator
                r13.<init>(r6, r8, r12)
                r10.init(r2, r11, r13)
            L1a2:
                com.google.android.exoplayer2.extractor.ts.TsExtractor r8 = r0.this$0
                android.util.SparseArray r8 = com.google.android.exoplayer2.extractor.ts.TsExtractor.access$000(r8)
                r8.put(r9, r10)
            L1ab:
                int r7 = r7 + 1
                goto L162
            L1ae:
                com.google.android.exoplayer2.extractor.ts.TsExtractor r1 = r0.this$0
                int r1 = com.google.android.exoplayer2.extractor.ts.TsExtractor.access$200(r1)
                if (r1 != r3) goto L1d2
                com.google.android.exoplayer2.extractor.ts.TsExtractor r1 = r0.this$0
                boolean r1 = com.google.android.exoplayer2.extractor.ts.TsExtractor.access$1000(r1)
                if (r1 != 0) goto L207
                com.google.android.exoplayer2.extractor.ts.TsExtractor r1 = r0.this$0
                com.google.android.exoplayer2.extractor.ExtractorOutput r1 = com.google.android.exoplayer2.extractor.ts.TsExtractor.access$700(r1)
                r1.endTracks()
                com.google.android.exoplayer2.extractor.ts.TsExtractor r1 = r0.this$0
                com.google.android.exoplayer2.extractor.ts.TsExtractor.access$102(r1, r4)
                com.google.android.exoplayer2.extractor.ts.TsExtractor r0 = r0.this$0
                com.google.android.exoplayer2.extractor.ts.TsExtractor.access$1002(r0, r5)
                return
            L1d2:
                com.google.android.exoplayer2.extractor.ts.TsExtractor r1 = r0.this$0
                android.util.SparseArray r1 = com.google.android.exoplayer2.extractor.ts.TsExtractor.access$000(r1)
                int r2 = r0.pid
                r1.remove(r2)
                com.google.android.exoplayer2.extractor.ts.TsExtractor r1 = r0.this$0
                int r2 = com.google.android.exoplayer2.extractor.ts.TsExtractor.access$200(r1)
                if (r2 != r5) goto L1e6
                goto L1ee
            L1e6:
                com.google.android.exoplayer2.extractor.ts.TsExtractor r2 = r0.this$0
                int r2 = com.google.android.exoplayer2.extractor.ts.TsExtractor.access$100(r2)
                int r4 = r2 + (-1)
            L1ee:
                com.google.android.exoplayer2.extractor.ts.TsExtractor.access$102(r1, r4)
                com.google.android.exoplayer2.extractor.ts.TsExtractor r1 = r0.this$0
                int r1 = com.google.android.exoplayer2.extractor.ts.TsExtractor.access$100(r1)
                if (r1 != 0) goto L207
                com.google.android.exoplayer2.extractor.ts.TsExtractor r1 = r0.this$0
                com.google.android.exoplayer2.extractor.ExtractorOutput r1 = com.google.android.exoplayer2.extractor.ts.TsExtractor.access$700(r1)
                r1.endTracks()
                com.google.android.exoplayer2.extractor.ts.TsExtractor r0 = r0.this$0
                com.google.android.exoplayer2.extractor.ts.TsExtractor.access$1002(r0, r5)
            L207:
                return
        }

        @Override // com.google.android.exoplayer2.extractor.ts.SectionPayloadReader
        public void init(com.google.android.exoplayer2.util.TimestampAdjuster r1, com.google.android.exoplayer2.extractor.ExtractorOutput r2, com.google.android.exoplayer2.extractor.ts.TsPayloadReader.TrackIdGenerator r3) {
                r0 = this;
                return
        }
    }

    static {
            F9.e r0 = new F9.e
            r1 = 4
            r0.<init>(r1)
            com.google.android.exoplayer2.extractor.ts.TsExtractor.FACTORY = r0
            return
    }

    public TsExtractor() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            return
    }

    public TsExtractor(int r2) {
            r1 = this;
            r0 = 1
            r1.<init>(r0, r2)
            return
    }

    public TsExtractor(int r4, int r5) {
            r3 = this;
            com.google.android.exoplayer2.util.TimestampAdjuster r0 = new com.google.android.exoplayer2.util.TimestampAdjuster
            r1 = 0
            r0.<init>(r1)
            com.google.android.exoplayer2.extractor.ts.DefaultTsPayloadReaderFactory r1 = new com.google.android.exoplayer2.extractor.ts.DefaultTsPayloadReaderFactory
            r1.<init>(r5)
            r3.<init>(r4, r0, r1)
            return
    }

    public TsExtractor(int r1, com.google.android.exoplayer2.util.TimestampAdjuster r2, com.google.android.exoplayer2.extractor.ts.TsPayloadReader.Factory r3) {
            r0 = this;
            r0.<init>()
            java.lang.Object r3 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r3)
            com.google.android.exoplayer2.extractor.ts.TsPayloadReader$Factory r3 = (com.google.android.exoplayer2.extractor.ts.TsPayloadReader.Factory) r3
            r0.payloadReaderFactory = r3
            r0.mode = r1
            r3 = 1
            if (r1 == r3) goto L1f
            r3 = 2
            if (r1 != r3) goto L14
            goto L1f
        L14:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.timestampAdjusters = r1
            r1.add(r2)
            goto L25
        L1f:
            java.util.List r1 = java.util.Collections.singletonList(r2)
            r0.timestampAdjusters = r1
        L25:
            com.google.android.exoplayer2.util.ParsableByteArray r1 = new com.google.android.exoplayer2.util.ParsableByteArray
            r2 = 9400(0x24b8, float:1.3172E-41)
            byte[] r2 = new byte[r2]
            r3 = 0
            r1.<init>(r2, r3)
            r0.tsPacketBuffer = r1
            android.util.SparseBooleanArray r1 = new android.util.SparseBooleanArray
            r1.<init>()
            r0.trackIds = r1
            android.util.SparseBooleanArray r1 = new android.util.SparseBooleanArray
            r1.<init>()
            r0.trackPids = r1
            android.util.SparseArray r1 = new android.util.SparseArray
            r1.<init>()
            r0.tsPayloadReaders = r1
            android.util.SparseIntArray r1 = new android.util.SparseIntArray
            r1.<init>()
            r0.continuityCounters = r1
            com.google.android.exoplayer2.extractor.ts.TsDurationReader r1 = new com.google.android.exoplayer2.extractor.ts.TsDurationReader
            r1.<init>()
            r0.durationReader = r1
            r1 = -1
            r0.pcrPid = r1
            r0.resetPayloadReaders()
            return
    }

    public static /* synthetic */ com.google.android.exoplayer2.extractor.Extractor[] a() {
            com.google.android.exoplayer2.extractor.Extractor[] r0 = lambda$static$0()
            return r0
    }

    public static /* synthetic */ android.util.SparseArray access$000(com.google.android.exoplayer2.extractor.ts.TsExtractor r0) {
            android.util.SparseArray<com.google.android.exoplayer2.extractor.ts.TsPayloadReader> r0 = r0.tsPayloadReaders
            return r0
    }

    public static /* synthetic */ int access$100(com.google.android.exoplayer2.extractor.ts.TsExtractor r0) {
            int r0 = r0.remainingPmts
            return r0
    }

    public static /* synthetic */ boolean access$1000(com.google.android.exoplayer2.extractor.ts.TsExtractor r0) {
            boolean r0 = r0.tracksEnded
            return r0
    }

    public static /* synthetic */ boolean access$1002(com.google.android.exoplayer2.extractor.ts.TsExtractor r0, boolean r1) {
            r0.tracksEnded = r1
            return r1
    }

    public static /* synthetic */ int access$102(com.google.android.exoplayer2.extractor.ts.TsExtractor r0, int r1) {
            r0.remainingPmts = r1
            return r1
    }

    public static /* synthetic */ int access$108(com.google.android.exoplayer2.extractor.ts.TsExtractor r2) {
            int r0 = r2.remainingPmts
            int r1 = r0 + 1
            r2.remainingPmts = r1
            return r0
    }

    public static /* synthetic */ int access$200(com.google.android.exoplayer2.extractor.ts.TsExtractor r0) {
            int r0 = r0.mode
            return r0
    }

    public static /* synthetic */ java.util.List access$300(com.google.android.exoplayer2.extractor.ts.TsExtractor r0) {
            java.util.List<com.google.android.exoplayer2.util.TimestampAdjuster> r0 = r0.timestampAdjusters
            return r0
    }

    public static /* synthetic */ int access$402(com.google.android.exoplayer2.extractor.ts.TsExtractor r0, int r1) {
            r0.pcrPid = r1
            return r1
    }

    public static /* synthetic */ com.google.android.exoplayer2.extractor.ts.TsPayloadReader access$500(com.google.android.exoplayer2.extractor.ts.TsExtractor r0) {
            com.google.android.exoplayer2.extractor.ts.TsPayloadReader r0 = r0.id3Reader
            return r0
    }

    public static /* synthetic */ com.google.android.exoplayer2.extractor.ts.TsPayloadReader access$502(com.google.android.exoplayer2.extractor.ts.TsExtractor r0, com.google.android.exoplayer2.extractor.ts.TsPayloadReader r1) {
            r0.id3Reader = r1
            return r1
    }

    public static /* synthetic */ com.google.android.exoplayer2.extractor.ts.TsPayloadReader.Factory access$600(com.google.android.exoplayer2.extractor.ts.TsExtractor r0) {
            com.google.android.exoplayer2.extractor.ts.TsPayloadReader$Factory r0 = r0.payloadReaderFactory
            return r0
    }

    public static /* synthetic */ com.google.android.exoplayer2.extractor.ExtractorOutput access$700(com.google.android.exoplayer2.extractor.ts.TsExtractor r0) {
            com.google.android.exoplayer2.extractor.ExtractorOutput r0 = r0.output
            return r0
    }

    public static /* synthetic */ android.util.SparseBooleanArray access$800(com.google.android.exoplayer2.extractor.ts.TsExtractor r0) {
            android.util.SparseBooleanArray r0 = r0.trackIds
            return r0
    }

    public static /* synthetic */ android.util.SparseBooleanArray access$900(com.google.android.exoplayer2.extractor.ts.TsExtractor r0) {
            android.util.SparseBooleanArray r0 = r0.trackPids
            return r0
    }

    private boolean fillBufferWithAtLeastOnePacket(com.google.android.exoplayer2.extractor.ExtractorInput r7) throws java.io.IOException, java.lang.InterruptedException {
            r6 = this;
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r6.tsPacketBuffer
            byte[] r1 = r0.data
            int r0 = r0.getPosition()
            int r0 = 9400 - r0
            r2 = 0
            r3 = 188(0xbc, float:2.63E-43)
            if (r0 >= r3) goto L25
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r6.tsPacketBuffer
            int r0 = r0.bytesLeft()
            if (r0 <= 0) goto L20
            com.google.android.exoplayer2.util.ParsableByteArray r4 = r6.tsPacketBuffer
            int r4 = r4.getPosition()
            java.lang.System.arraycopy(r1, r4, r1, r2, r0)
        L20:
            com.google.android.exoplayer2.util.ParsableByteArray r4 = r6.tsPacketBuffer
            r4.reset(r1, r0)
        L25:
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r6.tsPacketBuffer
            int r0 = r0.bytesLeft()
            if (r0 >= r3) goto L44
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r6.tsPacketBuffer
            int r0 = r0.limit()
            int r4 = 9400 - r0
            int r4 = r7.read(r1, r0, r4)
            r5 = -1
            if (r4 != r5) goto L3d
            return r2
        L3d:
            com.google.android.exoplayer2.util.ParsableByteArray r5 = r6.tsPacketBuffer
            int r0 = r0 + r4
            r5.setLimit(r0)
            goto L25
        L44:
            r6 = 1
            return r6
    }

    private int findEndOfFirstTsPacketInBuffer() throws com.google.android.exoplayer2.ParserException {
            r4 = this;
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r4.tsPacketBuffer
            int r0 = r0.getPosition()
            com.google.android.exoplayer2.util.ParsableByteArray r1 = r4.tsPacketBuffer
            int r1 = r1.limit()
            com.google.android.exoplayer2.util.ParsableByteArray r2 = r4.tsPacketBuffer
            byte[] r2 = r2.data
            int r2 = com.google.android.exoplayer2.extractor.ts.TsUtil.findSyncBytePosition(r2, r0, r1)
            com.google.android.exoplayer2.util.ParsableByteArray r3 = r4.tsPacketBuffer
            r3.setPosition(r2)
            int r3 = r2 + 188
            if (r3 <= r1) goto L36
            int r1 = r4.bytesSinceLastSync
            int r2 = r2 - r0
            int r2 = r2 + r1
            r4.bytesSinceLastSync = r2
            int r4 = r4.mode
            r0 = 2
            if (r4 != r0) goto L35
            r4 = 376(0x178, float:5.27E-43)
            if (r2 > r4) goto L2d
            goto L35
        L2d:
            com.google.android.exoplayer2.ParserException r4 = new com.google.android.exoplayer2.ParserException
            java.lang.String r0 = "Cannot find sync byte. Most likely not a Transport Stream."
            r4.<init>(r0)
            throw r4
        L35:
            return r3
        L36:
            r0 = 0
            r4.bytesSinceLastSync = r0
            return r3
    }

    private static /* synthetic */ com.google.android.exoplayer2.extractor.Extractor[] lambda$static$0() {
            com.google.android.exoplayer2.extractor.ts.TsExtractor r0 = new com.google.android.exoplayer2.extractor.ts.TsExtractor
            r0.<init>()
            r1 = 1
            com.google.android.exoplayer2.extractor.Extractor[] r1 = new com.google.android.exoplayer2.extractor.Extractor[r1]
            r2 = 0
            r1[r2] = r0
            return r1
    }

    private void maybeOutputSeekMap(long r9) {
            r8 = this;
            boolean r0 = r8.hasOutputSeekMap
            if (r0 != 0) goto L46
            r0 = 1
            r8.hasOutputSeekMap = r0
            com.google.android.exoplayer2.extractor.ts.TsDurationReader r0 = r8.durationReader
            long r0 = r0.getDurationUs()
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L36
            com.google.android.exoplayer2.extractor.ts.TsBinarySearchSeeker r1 = new com.google.android.exoplayer2.extractor.ts.TsBinarySearchSeeker
            com.google.android.exoplayer2.extractor.ts.TsDurationReader r0 = r8.durationReader
            com.google.android.exoplayer2.util.TimestampAdjuster r2 = r0.getPcrTimestampAdjuster()
            com.google.android.exoplayer2.extractor.ts.TsDurationReader r0 = r8.durationReader
            long r3 = r0.getDurationUs()
            int r7 = r8.pcrPid
            r5 = r9
            r1.<init>(r2, r3, r5, r7)
            r8.tsBinarySearchSeeker = r1
            com.google.android.exoplayer2.extractor.ExtractorOutput r8 = r8.output
            com.google.android.exoplayer2.extractor.SeekMap r9 = r1.getSeekMap()
            r8.seekMap(r9)
            return
        L36:
            com.google.android.exoplayer2.extractor.ExtractorOutput r9 = r8.output
            com.google.android.exoplayer2.extractor.SeekMap$Unseekable r10 = new com.google.android.exoplayer2.extractor.SeekMap$Unseekable
            com.google.android.exoplayer2.extractor.ts.TsDurationReader r8 = r8.durationReader
            long r0 = r8.getDurationUs()
            r10.<init>(r0)
            r9.seekMap(r10)
        L46:
            return
    }

    private void resetPayloadReaders() {
            r7 = this;
            android.util.SparseBooleanArray r0 = r7.trackIds
            r0.clear()
            android.util.SparseArray<com.google.android.exoplayer2.extractor.ts.TsPayloadReader> r0 = r7.tsPayloadReaders
            r0.clear()
            com.google.android.exoplayer2.extractor.ts.TsPayloadReader$Factory r0 = r7.payloadReaderFactory
            android.util.SparseArray r0 = r0.createInitialPayloadReaders()
            int r1 = r0.size()
            r2 = 0
            r3 = r2
        L16:
            if (r3 >= r1) goto L2a
            android.util.SparseArray<com.google.android.exoplayer2.extractor.ts.TsPayloadReader> r4 = r7.tsPayloadReaders
            int r5 = r0.keyAt(r3)
            java.lang.Object r6 = r0.valueAt(r3)
            com.google.android.exoplayer2.extractor.ts.TsPayloadReader r6 = (com.google.android.exoplayer2.extractor.ts.TsPayloadReader) r6
            r4.put(r5, r6)
            int r3 = r3 + 1
            goto L16
        L2a:
            android.util.SparseArray<com.google.android.exoplayer2.extractor.ts.TsPayloadReader> r0 = r7.tsPayloadReaders
            com.google.android.exoplayer2.extractor.ts.SectionReader r1 = new com.google.android.exoplayer2.extractor.ts.SectionReader
            com.google.android.exoplayer2.extractor.ts.TsExtractor$PatReader r3 = new com.google.android.exoplayer2.extractor.ts.TsExtractor$PatReader
            r3.<init>(r7)
            r1.<init>(r3)
            r0.put(r2, r1)
            r0 = 0
            r7.id3Reader = r0
            return
    }

    private boolean shouldConsumePacketPayload(int r3) {
            r2 = this;
            int r0 = r2.mode
            r1 = 2
            if (r0 == r1) goto L14
            boolean r0 = r2.tracksEnded
            if (r0 != 0) goto L14
            android.util.SparseBooleanArray r2 = r2.trackPids
            r0 = 0
            boolean r2 = r2.get(r3, r0)
            if (r2 != 0) goto L13
            goto L14
        L13:
            return r0
        L14:
            r2 = 1
            return r2
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void init(com.google.android.exoplayer2.extractor.ExtractorOutput r1) {
            r0 = this;
            r0.output = r1
            return
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public int read(com.google.android.exoplayer2.extractor.ExtractorInput r19, com.google.android.exoplayer2.extractor.PositionHolder r20) throws java.io.IOException, java.lang.InterruptedException {
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r20
            long r3 = r1.getLength()
            boolean r5 = r0.tracksEnded
            r6 = -1
            r8 = 2
            r9 = 1
            r10 = 0
            if (r5 == 0) goto L56
            int r5 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r5 == 0) goto L2c
            int r5 = r0.mode
            if (r5 == r8) goto L2c
            com.google.android.exoplayer2.extractor.ts.TsDurationReader r5 = r0.durationReader
            boolean r5 = r5.isDurationReadFinished()
            if (r5 != 0) goto L2c
            com.google.android.exoplayer2.extractor.ts.TsDurationReader r3 = r0.durationReader
            int r0 = r0.pcrPid
            int r0 = r3.readDuration(r1, r2, r0)
            return r0
        L2c:
            r0.maybeOutputSeekMap(r3)
            boolean r5 = r0.pendingSeekToStart
            if (r5 == 0) goto L45
            r0.pendingSeekToStart = r10
            r11 = 0
            r0.seek(r11, r11)
            long r13 = r1.getPosition()
            int r5 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r5 == 0) goto L45
            r2.position = r11
            return r9
        L45:
            com.google.android.exoplayer2.extractor.ts.TsBinarySearchSeeker r5 = r0.tsBinarySearchSeeker
            if (r5 == 0) goto L56
            boolean r5 = r5.isSeeking()
            if (r5 == 0) goto L56
            com.google.android.exoplayer2.extractor.ts.TsBinarySearchSeeker r0 = r0.tsBinarySearchSeeker
            int r0 = r0.handlePendingSeek(r1, r2)
            return r0
        L56:
            boolean r1 = r18.fillBufferWithAtLeastOnePacket(r19)
            if (r1 != 0) goto L5e
            r0 = -1
            return r0
        L5e:
            int r1 = r0.findEndOfFirstTsPacketInBuffer()
            com.google.android.exoplayer2.util.ParsableByteArray r2 = r0.tsPacketBuffer
            int r2 = r2.limit()
            if (r1 <= r2) goto L6b
            return r10
        L6b:
            com.google.android.exoplayer2.util.ParsableByteArray r5 = r0.tsPacketBuffer
            int r5 = r5.readInt()
            r11 = 8388608(0x800000, float:1.1754944E-38)
            r11 = r11 & r5
            if (r11 == 0) goto L7c
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r0.tsPacketBuffer
            r0.setPosition(r1)
            return r10
        L7c:
            r11 = 4194304(0x400000, float:5.877472E-39)
            r11 = r11 & r5
            if (r11 == 0) goto L83
            r11 = r9
            goto L84
        L83:
            r11 = r10
        L84:
            r12 = 2096896(0x1fff00, float:2.938377E-39)
            r12 = r12 & r5
            int r12 = r12 >> 8
            r13 = r5 & 32
            if (r13 == 0) goto L90
            r13 = r9
            goto L91
        L90:
            r13 = r10
        L91:
            r14 = r5 & 16
            if (r14 == 0) goto L9e
            android.util.SparseArray<com.google.android.exoplayer2.extractor.ts.TsPayloadReader> r14 = r0.tsPayloadReaders
            java.lang.Object r14 = r14.get(r12)
            com.google.android.exoplayer2.extractor.ts.TsPayloadReader r14 = (com.google.android.exoplayer2.extractor.ts.TsPayloadReader) r14
            goto L9f
        L9e:
            r14 = 0
        L9f:
            if (r14 != 0) goto La7
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r0.tsPacketBuffer
            r0.setPosition(r1)
            return r10
        La7:
            int r15 = r0.mode
            if (r15 == r8) goto Lcd
            r5 = r5 & 15
            android.util.SparseIntArray r15 = r0.continuityCounters
            r16 = r6
            int r6 = r5 + (-1)
            int r6 = r15.get(r12, r6)
            android.util.SparseIntArray r7 = r0.continuityCounters
            r7.put(r12, r5)
            if (r6 != r5) goto Lc4
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r0.tsPacketBuffer
            r0.setPosition(r1)
            return r10
        Lc4:
            int r6 = r6 + r9
            r6 = r6 & 15
            if (r5 == r6) goto Lcf
            r14.seek()
            goto Lcf
        Lcd:
            r16 = r6
        Lcf:
            if (r13 == 0) goto Leb
            com.google.android.exoplayer2.util.ParsableByteArray r5 = r0.tsPacketBuffer
            int r5 = r5.readUnsignedByte()
            com.google.android.exoplayer2.util.ParsableByteArray r6 = r0.tsPacketBuffer
            int r6 = r6.readUnsignedByte()
            r6 = r6 & 64
            if (r6 == 0) goto Le3
            r6 = r8
            goto Le4
        Le3:
            r6 = r10
        Le4:
            r11 = r11 | r6
            com.google.android.exoplayer2.util.ParsableByteArray r6 = r0.tsPacketBuffer
            int r5 = r5 - r9
            r6.skipBytes(r5)
        Leb:
            boolean r5 = r0.tracksEnded
            boolean r6 = r0.shouldConsumePacketPayload(r12)
            if (r6 == 0) goto L102
            com.google.android.exoplayer2.util.ParsableByteArray r6 = r0.tsPacketBuffer
            r6.setLimit(r1)
            com.google.android.exoplayer2.util.ParsableByteArray r6 = r0.tsPacketBuffer
            r14.consume(r6, r11)
            com.google.android.exoplayer2.util.ParsableByteArray r6 = r0.tsPacketBuffer
            r6.setLimit(r2)
        L102:
            int r2 = r0.mode
            if (r2 == r8) goto L112
            if (r5 != 0) goto L112
            boolean r2 = r0.tracksEnded
            if (r2 == 0) goto L112
            int r2 = (r3 > r16 ? 1 : (r3 == r16 ? 0 : -1))
            if (r2 == 0) goto L112
            r0.pendingSeekToStart = r9
        L112:
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r0.tsPacketBuffer
            r0.setPosition(r1)
            return r10
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void seek(long r9, long r11) {
            r8 = this;
            int r9 = r8.mode
            r10 = 2
            r0 = 0
            if (r9 == r10) goto L8
            r9 = 1
            goto L9
        L8:
            r9 = r0
        L9:
            com.google.android.exoplayer2.util.Assertions.checkState(r9)
            java.util.List<com.google.android.exoplayer2.util.TimestampAdjuster> r9 = r8.timestampAdjusters
            int r9 = r9.size()
            r10 = r0
        L13:
            r1 = 0
            if (r10 >= r9) goto L46
            java.util.List<com.google.android.exoplayer2.util.TimestampAdjuster> r3 = r8.timestampAdjusters
            java.lang.Object r3 = r3.get(r10)
            com.google.android.exoplayer2.util.TimestampAdjuster r3 = (com.google.android.exoplayer2.util.TimestampAdjuster) r3
            long r4 = r3.getTimestampOffsetUs()
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 != 0) goto L2d
            goto L3d
        L2d:
            long r4 = r3.getTimestampOffsetUs()
            int r1 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r1 == 0) goto L43
            long r1 = r3.getFirstSampleTimestampUs()
            int r1 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r1 == 0) goto L43
        L3d:
            r3.reset()
            r3.setFirstSampleTimestampUs(r11)
        L43:
            int r10 = r10 + 1
            goto L13
        L46:
            int r9 = (r11 > r1 ? 1 : (r11 == r1 ? 0 : -1))
            if (r9 == 0) goto L51
            com.google.android.exoplayer2.extractor.ts.TsBinarySearchSeeker r9 = r8.tsBinarySearchSeeker
            if (r9 == 0) goto L51
            r9.setSeekTargetUs(r11)
        L51:
            com.google.android.exoplayer2.util.ParsableByteArray r9 = r8.tsPacketBuffer
            r9.reset()
            android.util.SparseIntArray r9 = r8.continuityCounters
            r9.clear()
            r9 = r0
        L5c:
            android.util.SparseArray<com.google.android.exoplayer2.extractor.ts.TsPayloadReader> r10 = r8.tsPayloadReaders
            int r10 = r10.size()
            if (r9 >= r10) goto L72
            android.util.SparseArray<com.google.android.exoplayer2.extractor.ts.TsPayloadReader> r10 = r8.tsPayloadReaders
            java.lang.Object r10 = r10.valueAt(r9)
            com.google.android.exoplayer2.extractor.ts.TsPayloadReader r10 = (com.google.android.exoplayer2.extractor.ts.TsPayloadReader) r10
            r10.seek()
            int r9 = r9 + 1
            goto L5c
        L72:
            r8.bytesSinceLastSync = r0
            return
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public boolean sniff(com.google.android.exoplayer2.extractor.ExtractorInput r6) throws java.io.IOException, java.lang.InterruptedException {
            r5 = this;
            com.google.android.exoplayer2.util.ParsableByteArray r5 = r5.tsPacketBuffer
            byte[] r5 = r5.data
            r0 = 940(0x3ac, float:1.317E-42)
            r1 = 0
            r6.peekFully(r5, r1, r0)
            r0 = r1
        Lb:
            r2 = 188(0xbc, float:2.63E-43)
            if (r0 >= r2) goto L27
            r2 = r1
        L10:
            r3 = 5
            if (r2 >= r3) goto L22
            int r3 = r2 * 188
            int r3 = r3 + r0
            r3 = r5[r3]
            r4 = 71
            if (r3 == r4) goto L1f
            int r0 = r0 + 1
            goto Lb
        L1f:
            int r2 = r2 + 1
            goto L10
        L22:
            r6.skipFully(r0)
            r5 = 1
            return r5
        L27:
            return r1
    }
}
