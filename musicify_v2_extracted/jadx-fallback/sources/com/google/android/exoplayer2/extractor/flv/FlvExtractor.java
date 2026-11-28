package com.google.android.exoplayer2.extractor.flv;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class FlvExtractor implements com.google.android.exoplayer2.extractor.Extractor {
    public static final com.google.android.exoplayer2.extractor.ExtractorsFactory FACTORY = null;
    private static final int FLV_HEADER_SIZE = 9;
    private static final int FLV_TAG = 4607062;
    private static final int FLV_TAG_HEADER_SIZE = 11;
    private static final int STATE_READING_FLV_HEADER = 1;
    private static final int STATE_READING_TAG_DATA = 4;
    private static final int STATE_READING_TAG_HEADER = 3;
    private static final int STATE_SKIPPING_TO_TAG_HEADER = 2;
    private static final int TAG_TYPE_AUDIO = 8;
    private static final int TAG_TYPE_SCRIPT_DATA = 18;
    private static final int TAG_TYPE_VIDEO = 9;
    private com.google.android.exoplayer2.extractor.flv.AudioTagPayloadReader audioReader;
    private int bytesToNextTagHeader;
    private com.google.android.exoplayer2.extractor.ExtractorOutput extractorOutput;
    private final com.google.android.exoplayer2.util.ParsableByteArray headerBuffer;
    private long mediaTagTimestampOffsetUs;
    private final com.google.android.exoplayer2.extractor.flv.ScriptTagPayloadReader metadataReader;
    private boolean outputFirstSample;
    private boolean outputSeekMap;
    private final com.google.android.exoplayer2.util.ParsableByteArray scratch;
    private int state;
    private final com.google.android.exoplayer2.util.ParsableByteArray tagData;
    private int tagDataSize;
    private final com.google.android.exoplayer2.util.ParsableByteArray tagHeaderBuffer;
    private long tagTimestampUs;
    private int tagType;
    private com.google.android.exoplayer2.extractor.flv.VideoTagPayloadReader videoReader;

    static {
            A6.m r0 = new A6.m
            r0.<init>()
            com.google.android.exoplayer2.extractor.flv.FlvExtractor.FACTORY = r0
            return
    }

    public FlvExtractor() {
            r2 = this;
            r2.<init>()
            com.google.android.exoplayer2.util.ParsableByteArray r0 = new com.google.android.exoplayer2.util.ParsableByteArray
            r1 = 4
            r0.<init>(r1)
            r2.scratch = r0
            com.google.android.exoplayer2.util.ParsableByteArray r0 = new com.google.android.exoplayer2.util.ParsableByteArray
            r1 = 9
            r0.<init>(r1)
            r2.headerBuffer = r0
            com.google.android.exoplayer2.util.ParsableByteArray r0 = new com.google.android.exoplayer2.util.ParsableByteArray
            r1 = 11
            r0.<init>(r1)
            r2.tagHeaderBuffer = r0
            com.google.android.exoplayer2.util.ParsableByteArray r0 = new com.google.android.exoplayer2.util.ParsableByteArray
            r0.<init>()
            r2.tagData = r0
            com.google.android.exoplayer2.extractor.flv.ScriptTagPayloadReader r0 = new com.google.android.exoplayer2.extractor.flv.ScriptTagPayloadReader
            r0.<init>()
            r2.metadataReader = r0
            r0 = 1
            r2.state = r0
            return
    }

    public static /* synthetic */ com.google.android.exoplayer2.extractor.Extractor[] a() {
            com.google.android.exoplayer2.extractor.Extractor[] r0 = lambda$static$0()
            return r0
    }

    private void ensureReadyForMediaOutput() {
            r4 = this;
            boolean r0 = r4.outputSeekMap
            if (r0 != 0) goto L16
            com.google.android.exoplayer2.extractor.ExtractorOutput r0 = r4.extractorOutput
            com.google.android.exoplayer2.extractor.SeekMap$Unseekable r1 = new com.google.android.exoplayer2.extractor.SeekMap$Unseekable
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r1.<init>(r2)
            r0.seekMap(r1)
            r0 = 1
            r4.outputSeekMap = r0
        L16:
            return
    }

    private long getCurrentTimestampUs() {
            r4 = this;
            boolean r0 = r4.outputFirstSample
            if (r0 == 0) goto La
            long r0 = r4.mediaTagTimestampOffsetUs
            long r2 = r4.tagTimestampUs
            long r0 = r0 + r2
            return r0
        La:
            com.google.android.exoplayer2.extractor.flv.ScriptTagPayloadReader r0 = r4.metadataReader
            long r0 = r0.getDurationUs()
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L1c
            r0 = 0
            return r0
        L1c:
            long r0 = r4.tagTimestampUs
            return r0
    }

    private static /* synthetic */ com.google.android.exoplayer2.extractor.Extractor[] lambda$static$0() {
            com.google.android.exoplayer2.extractor.flv.FlvExtractor r0 = new com.google.android.exoplayer2.extractor.flv.FlvExtractor
            r0.<init>()
            r1 = 1
            com.google.android.exoplayer2.extractor.Extractor[] r1 = new com.google.android.exoplayer2.extractor.Extractor[r1]
            r2 = 0
            r1[r2] = r0
            return r1
    }

    private com.google.android.exoplayer2.util.ParsableByteArray prepareTagData(com.google.android.exoplayer2.extractor.ExtractorInput r5) throws java.io.IOException, java.lang.InterruptedException {
            r4 = this;
            int r0 = r4.tagDataSize
            com.google.android.exoplayer2.util.ParsableByteArray r1 = r4.tagData
            int r1 = r1.capacity()
            r2 = 0
            if (r0 <= r1) goto L1f
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r4.tagData
            int r1 = r0.capacity()
            int r1 = r1 * 2
            int r3 = r4.tagDataSize
            int r1 = java.lang.Math.max(r1, r3)
            byte[] r1 = new byte[r1]
            r0.reset(r1, r2)
            goto L24
        L1f:
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r4.tagData
            r0.setPosition(r2)
        L24:
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r4.tagData
            int r1 = r4.tagDataSize
            r0.setLimit(r1)
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r4.tagData
            byte[] r0 = r0.data
            int r1 = r4.tagDataSize
            r5.readFully(r0, r2, r1)
            com.google.android.exoplayer2.util.ParsableByteArray r4 = r4.tagData
            return r4
    }

    private boolean readFlvHeader(com.google.android.exoplayer2.extractor.ExtractorInput r6) throws java.io.IOException, java.lang.InterruptedException {
            r5 = this;
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r5.headerBuffer
            byte[] r0 = r0.data
            r1 = 0
            r2 = 9
            r3 = 1
            boolean r6 = r6.readFully(r0, r1, r2, r3)
            if (r6 != 0) goto Lf
            return r1
        Lf:
            com.google.android.exoplayer2.util.ParsableByteArray r6 = r5.headerBuffer
            r6.setPosition(r1)
            com.google.android.exoplayer2.util.ParsableByteArray r6 = r5.headerBuffer
            r0 = 4
            r6.skipBytes(r0)
            com.google.android.exoplayer2.util.ParsableByteArray r6 = r5.headerBuffer
            int r6 = r6.readUnsignedByte()
            r0 = r6 & 4
            if (r0 == 0) goto L26
            r0 = r3
            goto L27
        L26:
            r0 = r1
        L27:
            r6 = r6 & r3
            if (r6 == 0) goto L2b
            r1 = r3
        L2b:
            if (r0 == 0) goto L40
            com.google.android.exoplayer2.extractor.flv.AudioTagPayloadReader r6 = r5.audioReader
            if (r6 != 0) goto L40
            com.google.android.exoplayer2.extractor.flv.AudioTagPayloadReader r6 = new com.google.android.exoplayer2.extractor.flv.AudioTagPayloadReader
            com.google.android.exoplayer2.extractor.ExtractorOutput r0 = r5.extractorOutput
            r4 = 8
            com.google.android.exoplayer2.extractor.TrackOutput r0 = r0.track(r4, r3)
            r6.<init>(r0)
            r5.audioReader = r6
        L40:
            r6 = 2
            if (r1 == 0) goto L54
            com.google.android.exoplayer2.extractor.flv.VideoTagPayloadReader r0 = r5.videoReader
            if (r0 != 0) goto L54
            com.google.android.exoplayer2.extractor.flv.VideoTagPayloadReader r0 = new com.google.android.exoplayer2.extractor.flv.VideoTagPayloadReader
            com.google.android.exoplayer2.extractor.ExtractorOutput r1 = r5.extractorOutput
            com.google.android.exoplayer2.extractor.TrackOutput r1 = r1.track(r2, r6)
            r0.<init>(r1)
            r5.videoReader = r0
        L54:
            com.google.android.exoplayer2.extractor.ExtractorOutput r0 = r5.extractorOutput
            r0.endTracks()
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r5.headerBuffer
            int r0 = r0.readInt()
            int r0 = r0 + (-5)
            r5.bytesToNextTagHeader = r0
            r5.state = r6
            return r3
    }

    private boolean readTagData(com.google.android.exoplayer2.extractor.ExtractorInput r8) throws java.io.IOException, java.lang.InterruptedException {
            r7 = this;
            long r0 = r7.getCurrentTimestampUs()
            int r2 = r7.tagType
            r3 = 8
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r6 = 1
            if (r2 != r3) goto L23
            com.google.android.exoplayer2.extractor.flv.AudioTagPayloadReader r3 = r7.audioReader
            if (r3 == 0) goto L23
            r7.ensureReadyForMediaOutput()
            com.google.android.exoplayer2.extractor.flv.AudioTagPayloadReader r2 = r7.audioReader
            com.google.android.exoplayer2.util.ParsableByteArray r8 = r7.prepareTagData(r8)
            boolean r8 = r2.consume(r8, r0)
        L21:
            r0 = r6
            goto L69
        L23:
            r3 = 9
            if (r2 != r3) goto L39
            com.google.android.exoplayer2.extractor.flv.VideoTagPayloadReader r3 = r7.videoReader
            if (r3 == 0) goto L39
            r7.ensureReadyForMediaOutput()
            com.google.android.exoplayer2.extractor.flv.VideoTagPayloadReader r2 = r7.videoReader
            com.google.android.exoplayer2.util.ParsableByteArray r8 = r7.prepareTagData(r8)
            boolean r8 = r2.consume(r8, r0)
            goto L21
        L39:
            r3 = 18
            if (r2 != r3) goto L62
            boolean r2 = r7.outputSeekMap
            if (r2 != 0) goto L62
            com.google.android.exoplayer2.extractor.flv.ScriptTagPayloadReader r2 = r7.metadataReader
            com.google.android.exoplayer2.util.ParsableByteArray r8 = r7.prepareTagData(r8)
            boolean r8 = r2.consume(r8, r0)
            com.google.android.exoplayer2.extractor.flv.ScriptTagPayloadReader r0 = r7.metadataReader
            long r0 = r0.getDurationUs()
            int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r2 == 0) goto L21
            com.google.android.exoplayer2.extractor.ExtractorOutput r2 = r7.extractorOutput
            com.google.android.exoplayer2.extractor.SeekMap$Unseekable r3 = new com.google.android.exoplayer2.extractor.SeekMap$Unseekable
            r3.<init>(r0)
            r2.seekMap(r3)
            r7.outputSeekMap = r6
            goto L21
        L62:
            int r0 = r7.tagDataSize
            r8.skipFully(r0)
            r8 = 0
            r0 = r8
        L69:
            boolean r1 = r7.outputFirstSample
            if (r1 != 0) goto L83
            if (r8 == 0) goto L83
            r7.outputFirstSample = r6
            com.google.android.exoplayer2.extractor.flv.ScriptTagPayloadReader r8 = r7.metadataReader
            long r1 = r8.getDurationUs()
            int r8 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r8 != 0) goto L7f
            long r1 = r7.tagTimestampUs
            long r1 = -r1
            goto L81
        L7f:
            r1 = 0
        L81:
            r7.mediaTagTimestampOffsetUs = r1
        L83:
            r8 = 4
            r7.bytesToNextTagHeader = r8
            r8 = 2
            r7.state = r8
            return r0
    }

    private boolean readTagHeader(com.google.android.exoplayer2.extractor.ExtractorInput r7) throws java.io.IOException, java.lang.InterruptedException {
            r6 = this;
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r6.tagHeaderBuffer
            byte[] r0 = r0.data
            r1 = 0
            r2 = 11
            r3 = 1
            boolean r7 = r7.readFully(r0, r1, r2, r3)
            if (r7 != 0) goto Lf
            return r1
        Lf:
            com.google.android.exoplayer2.util.ParsableByteArray r7 = r6.tagHeaderBuffer
            r7.setPosition(r1)
            com.google.android.exoplayer2.util.ParsableByteArray r7 = r6.tagHeaderBuffer
            int r7 = r7.readUnsignedByte()
            r6.tagType = r7
            com.google.android.exoplayer2.util.ParsableByteArray r7 = r6.tagHeaderBuffer
            int r7 = r7.readUnsignedInt24()
            r6.tagDataSize = r7
            com.google.android.exoplayer2.util.ParsableByteArray r7 = r6.tagHeaderBuffer
            int r7 = r7.readUnsignedInt24()
            long r0 = (long) r7
            r6.tagTimestampUs = r0
            com.google.android.exoplayer2.util.ParsableByteArray r7 = r6.tagHeaderBuffer
            int r7 = r7.readUnsignedByte()
            int r7 = r7 << 24
            long r0 = (long) r7
            long r4 = r6.tagTimestampUs
            long r0 = r0 | r4
            r4 = 1000(0x3e8, double:4.94E-321)
            long r0 = r0 * r4
            r6.tagTimestampUs = r0
            com.google.android.exoplayer2.util.ParsableByteArray r7 = r6.tagHeaderBuffer
            r0 = 3
            r7.skipBytes(r0)
            r7 = 4
            r6.state = r7
            return r3
    }

    private void skipToTagHeader(com.google.android.exoplayer2.extractor.ExtractorInput r2) throws java.io.IOException, java.lang.InterruptedException {
            r1 = this;
            int r0 = r1.bytesToNextTagHeader
            r2.skipFully(r0)
            r2 = 0
            r1.bytesToNextTagHeader = r2
            r2 = 3
            r1.state = r2
            return
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void init(com.google.android.exoplayer2.extractor.ExtractorOutput r1) {
            r0 = this;
            r0.extractorOutput = r1
            return
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public int read(com.google.android.exoplayer2.extractor.ExtractorInput r3, com.google.android.exoplayer2.extractor.PositionHolder r4) throws java.io.IOException, java.lang.InterruptedException {
            r2 = this;
        L0:
            int r4 = r2.state
            r0 = 1
            r1 = -1
            if (r4 == r0) goto L28
            r0 = 2
            if (r4 == r0) goto L24
            r0 = 3
            if (r4 == r0) goto L1d
            r0 = 4
            if (r4 != r0) goto L17
            boolean r4 = r2.readTagData(r3)
            if (r4 == 0) goto L0
            r2 = 0
            return r2
        L17:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            r2.<init>()
            throw r2
        L1d:
            boolean r4 = r2.readTagHeader(r3)
            if (r4 != 0) goto L0
            return r1
        L24:
            r2.skipToTagHeader(r3)
            goto L0
        L28:
            boolean r4 = r2.readFlvHeader(r3)
            if (r4 != 0) goto L0
            return r1
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void seek(long r1, long r3) {
            r0 = this;
            r1 = 1
            r0.state = r1
            r1 = 0
            r0.outputFirstSample = r1
            r0.bytesToNextTagHeader = r1
            return
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public boolean sniff(com.google.android.exoplayer2.extractor.ExtractorInput r4) throws java.io.IOException, java.lang.InterruptedException {
            r3 = this;
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r3.scratch
            byte[] r0 = r0.data
            r1 = 3
            r2 = 0
            r4.peekFully(r0, r2, r1)
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r3.scratch
            r0.setPosition(r2)
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r3.scratch
            int r0 = r0.readUnsignedInt24()
            r1 = 4607062(0x464c56, float:6.455869E-39)
            if (r0 == r1) goto L1a
            return r2
        L1a:
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r3.scratch
            byte[] r0 = r0.data
            r1 = 2
            r4.peekFully(r0, r2, r1)
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r3.scratch
            r0.setPosition(r2)
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r3.scratch
            int r0 = r0.readUnsignedShort()
            r0 = r0 & 250(0xfa, float:3.5E-43)
            if (r0 == 0) goto L32
            return r2
        L32:
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r3.scratch
            byte[] r0 = r0.data
            r1 = 4
            r4.peekFully(r0, r2, r1)
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r3.scratch
            r0.setPosition(r2)
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r3.scratch
            int r0 = r0.readInt()
            r4.resetPeekPosition()
            r4.advancePeekPosition(r0)
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r3.scratch
            byte[] r0 = r0.data
            r4.peekFully(r0, r2, r1)
            com.google.android.exoplayer2.util.ParsableByteArray r4 = r3.scratch
            r4.setPosition(r2)
            com.google.android.exoplayer2.util.ParsableByteArray r3 = r3.scratch
            int r3 = r3.readInt()
            if (r3 != 0) goto L61
            r3 = 1
            return r3
        L61:
            return r2
    }
}
