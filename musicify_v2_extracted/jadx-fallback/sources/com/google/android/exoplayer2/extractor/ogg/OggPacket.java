package com.google.android.exoplayer2.extractor.ogg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class OggPacket {
    private int currentSegmentIndex;
    private final com.google.android.exoplayer2.util.ParsableByteArray packetArray;
    private final com.google.android.exoplayer2.extractor.ogg.OggPageHeader pageHeader;
    private boolean populated;
    private int segmentCount;

    public OggPacket() {
            r3 = this;
            r3.<init>()
            com.google.android.exoplayer2.extractor.ogg.OggPageHeader r0 = new com.google.android.exoplayer2.extractor.ogg.OggPageHeader
            r0.<init>()
            r3.pageHeader = r0
            com.google.android.exoplayer2.util.ParsableByteArray r0 = new com.google.android.exoplayer2.util.ParsableByteArray
            r1 = 65025(0xfe01, float:9.112E-41)
            byte[] r1 = new byte[r1]
            r2 = 0
            r0.<init>(r1, r2)
            r3.packetArray = r0
            r0 = -1
            r3.currentSegmentIndex = r0
            return
    }

    private int calculatePacketSize(int r6) {
            r5 = this;
            r0 = 0
            r5.segmentCount = r0
        L3:
            int r1 = r5.segmentCount
            int r2 = r6 + r1
            com.google.android.exoplayer2.extractor.ogg.OggPageHeader r3 = r5.pageHeader
            int r4 = r3.pageSegmentCount
            if (r2 >= r4) goto L1b
            int[] r2 = r3.laces
            int r3 = r1 + 1
            r5.segmentCount = r3
            int r1 = r1 + r6
            r1 = r2[r1]
            int r0 = r0 + r1
            r2 = 255(0xff, float:3.57E-43)
            if (r1 == r2) goto L3
        L1b:
            return r0
    }

    public com.google.android.exoplayer2.extractor.ogg.OggPageHeader getPageHeader() {
            r0 = this;
            com.google.android.exoplayer2.extractor.ogg.OggPageHeader r0 = r0.pageHeader
            return r0
    }

    public com.google.android.exoplayer2.util.ParsableByteArray getPayload() {
            r0 = this;
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r0.packetArray
            return r0
    }

    public boolean populate(com.google.android.exoplayer2.extractor.ExtractorInput r8) throws java.io.IOException, java.lang.InterruptedException {
            r7 = this;
            r0 = 0
            r1 = 1
            if (r8 == 0) goto L6
            r2 = r1
            goto L7
        L6:
            r2 = r0
        L7:
            com.google.android.exoplayer2.util.Assertions.checkState(r2)
            boolean r2 = r7.populated
            if (r2 == 0) goto L15
            r7.populated = r0
            com.google.android.exoplayer2.util.ParsableByteArray r2 = r7.packetArray
            r2.reset()
        L15:
            boolean r2 = r7.populated
            if (r2 != 0) goto La1
            int r2 = r7.currentSegmentIndex
            if (r2 >= 0) goto L45
            com.google.android.exoplayer2.extractor.ogg.OggPageHeader r2 = r7.pageHeader
            boolean r2 = r2.populate(r8, r1)
            if (r2 != 0) goto L26
            return r0
        L26:
            com.google.android.exoplayer2.extractor.ogg.OggPageHeader r2 = r7.pageHeader
            int r3 = r2.headerSize
            int r2 = r2.type
            r2 = r2 & r1
            if (r2 != r1) goto L3f
            com.google.android.exoplayer2.util.ParsableByteArray r2 = r7.packetArray
            int r2 = r2.limit()
            if (r2 != 0) goto L3f
            int r2 = r7.calculatePacketSize(r0)
            int r3 = r3 + r2
            int r2 = r7.segmentCount
            goto L40
        L3f:
            r2 = r0
        L40:
            r8.skipFully(r3)
            r7.currentSegmentIndex = r2
        L45:
            int r2 = r7.currentSegmentIndex
            int r2 = r7.calculatePacketSize(r2)
            int r3 = r7.currentSegmentIndex
            int r4 = r7.segmentCount
            int r3 = r3 + r4
            if (r2 <= 0) goto L96
            com.google.android.exoplayer2.util.ParsableByteArray r4 = r7.packetArray
            int r4 = r4.capacity()
            com.google.android.exoplayer2.util.ParsableByteArray r5 = r7.packetArray
            int r5 = r5.limit()
            int r5 = r5 + r2
            if (r4 >= r5) goto L70
            com.google.android.exoplayer2.util.ParsableByteArray r4 = r7.packetArray
            byte[] r5 = r4.data
            int r6 = r4.limit()
            int r6 = r6 + r2
            byte[] r5 = java.util.Arrays.copyOf(r5, r6)
            r4.data = r5
        L70:
            com.google.android.exoplayer2.util.ParsableByteArray r4 = r7.packetArray
            byte[] r5 = r4.data
            int r4 = r4.limit()
            r8.readFully(r5, r4, r2)
            com.google.android.exoplayer2.util.ParsableByteArray r4 = r7.packetArray
            int r5 = r4.limit()
            int r5 = r5 + r2
            r4.setLimit(r5)
            com.google.android.exoplayer2.extractor.ogg.OggPageHeader r2 = r7.pageHeader
            int[] r2 = r2.laces
            int r4 = r3 + (-1)
            r2 = r2[r4]
            r4 = 255(0xff, float:3.57E-43)
            if (r2 == r4) goto L93
            r2 = r1
            goto L94
        L93:
            r2 = r0
        L94:
            r7.populated = r2
        L96:
            com.google.android.exoplayer2.extractor.ogg.OggPageHeader r2 = r7.pageHeader
            int r2 = r2.pageSegmentCount
            if (r3 != r2) goto L9d
            r3 = -1
        L9d:
            r7.currentSegmentIndex = r3
            goto L15
        La1:
            return r1
    }

    public void reset() {
            r1 = this;
            com.google.android.exoplayer2.extractor.ogg.OggPageHeader r0 = r1.pageHeader
            r0.reset()
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r1.packetArray
            r0.reset()
            r0 = -1
            r1.currentSegmentIndex = r0
            r0 = 0
            r1.populated = r0
            return
    }

    public void trimPayload() {
            r3 = this;
            com.google.android.exoplayer2.util.ParsableByteArray r3 = r3.packetArray
            byte[] r0 = r3.data
            int r1 = r0.length
            r2 = 65025(0xfe01, float:9.112E-41)
            if (r1 != r2) goto Lb
            return
        Lb:
            int r1 = r3.limit()
            int r1 = java.lang.Math.max(r2, r1)
            byte[] r0 = java.util.Arrays.copyOf(r0, r1)
            r3.data = r0
            return
    }
}
