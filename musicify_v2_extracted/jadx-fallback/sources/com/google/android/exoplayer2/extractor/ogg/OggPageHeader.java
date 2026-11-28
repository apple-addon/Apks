package com.google.android.exoplayer2.extractor.ogg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class OggPageHeader {
    public static final int EMPTY_PAGE_HEADER_SIZE = 27;
    public static final int MAX_PAGE_PAYLOAD = 65025;
    public static final int MAX_PAGE_SIZE = 65307;
    public static final int MAX_SEGMENT_COUNT = 255;
    private static final int TYPE_OGGS = 1332176723;
    public int bodySize;
    public long granulePosition;
    public int headerSize;
    public final int[] laces;
    public long pageChecksum;
    public int pageSegmentCount;
    public long pageSequenceNumber;
    public int revision;
    private final com.google.android.exoplayer2.util.ParsableByteArray scratch;
    public long streamSerialNumber;
    public int type;

    public OggPageHeader() {
            r2 = this;
            r2.<init>()
            r0 = 255(0xff, float:3.57E-43)
            int[] r1 = new int[r0]
            r2.laces = r1
            com.google.android.exoplayer2.util.ParsableByteArray r1 = new com.google.android.exoplayer2.util.ParsableByteArray
            r1.<init>(r0)
            r2.scratch = r1
            return
    }

    public boolean populate(com.google.android.exoplayer2.extractor.ExtractorInput r9, boolean r10) throws java.io.IOException, java.lang.InterruptedException {
            r8 = this;
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r8.scratch
            r0.reset()
            r8.reset()
            long r0 = r9.getLength()
            r2 = -1
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 0
            if (r0 == 0) goto L22
            long r2 = r9.getLength()
            long r4 = r9.getPeekPosition()
            long r2 = r2 - r4
            r4 = 27
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 < 0) goto L2f
        L22:
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r8.scratch
            byte[] r0 = r0.data
            r2 = 27
            r3 = 1
            boolean r0 = r9.peekFully(r0, r1, r2, r3)
            if (r0 != 0) goto L38
        L2f:
            if (r10 == 0) goto L32
            return r1
        L32:
            java.io.EOFException r8 = new java.io.EOFException
            r8.<init>()
            throw r8
        L38:
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r8.scratch
            long r4 = r0.readUnsignedInt()
            r6 = 1332176723(0x4f676753, double:6.58182753E-315)
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 == 0) goto L50
            if (r10 == 0) goto L48
            return r1
        L48:
            com.google.android.exoplayer2.ParserException r8 = new com.google.android.exoplayer2.ParserException
            java.lang.String r9 = "expected OggS capture pattern at begin of page"
            r8.<init>(r9)
            throw r8
        L50:
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r8.scratch
            int r0 = r0.readUnsignedByte()
            r8.revision = r0
            if (r0 == 0) goto L65
            if (r10 == 0) goto L5d
            return r1
        L5d:
            com.google.android.exoplayer2.ParserException r8 = new com.google.android.exoplayer2.ParserException
            java.lang.String r9 = "unsupported bit stream revision"
            r8.<init>(r9)
            throw r8
        L65:
            com.google.android.exoplayer2.util.ParsableByteArray r10 = r8.scratch
            int r10 = r10.readUnsignedByte()
            r8.type = r10
            com.google.android.exoplayer2.util.ParsableByteArray r10 = r8.scratch
            long r4 = r10.readLittleEndianLong()
            r8.granulePosition = r4
            com.google.android.exoplayer2.util.ParsableByteArray r10 = r8.scratch
            long r4 = r10.readLittleEndianUnsignedInt()
            r8.streamSerialNumber = r4
            com.google.android.exoplayer2.util.ParsableByteArray r10 = r8.scratch
            long r4 = r10.readLittleEndianUnsignedInt()
            r8.pageSequenceNumber = r4
            com.google.android.exoplayer2.util.ParsableByteArray r10 = r8.scratch
            long r4 = r10.readLittleEndianUnsignedInt()
            r8.pageChecksum = r4
            com.google.android.exoplayer2.util.ParsableByteArray r10 = r8.scratch
            int r10 = r10.readUnsignedByte()
            r8.pageSegmentCount = r10
            int r10 = r10 + r2
            r8.headerSize = r10
            com.google.android.exoplayer2.util.ParsableByteArray r10 = r8.scratch
            r10.reset()
            com.google.android.exoplayer2.util.ParsableByteArray r10 = r8.scratch
            byte[] r10 = r10.data
            int r0 = r8.pageSegmentCount
            r9.peekFully(r10, r1, r0)
        La6:
            int r9 = r8.pageSegmentCount
            if (r1 >= r9) goto Lc0
            int[] r9 = r8.laces
            com.google.android.exoplayer2.util.ParsableByteArray r10 = r8.scratch
            int r10 = r10.readUnsignedByte()
            r9[r1] = r10
            int r9 = r8.bodySize
            int[] r10 = r8.laces
            r10 = r10[r1]
            int r9 = r9 + r10
            r8.bodySize = r9
            int r1 = r1 + 1
            goto La6
        Lc0:
            return r3
    }

    public void reset() {
            r3 = this;
            r0 = 0
            r3.revision = r0
            r3.type = r0
            r1 = 0
            r3.granulePosition = r1
            r3.streamSerialNumber = r1
            r3.pageSequenceNumber = r1
            r3.pageChecksum = r1
            r3.pageSegmentCount = r0
            r3.headerSize = r0
            r3.bodySize = r0
            return
    }
}
