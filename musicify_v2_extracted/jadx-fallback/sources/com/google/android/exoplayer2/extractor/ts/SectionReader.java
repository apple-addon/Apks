package com.google.android.exoplayer2.extractor.ts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class SectionReader implements com.google.android.exoplayer2.extractor.ts.TsPayloadReader {
    private static final int DEFAULT_SECTION_BUFFER_LENGTH = 32;
    private static final int MAX_SECTION_LENGTH = 4098;
    private static final int SECTION_HEADER_LENGTH = 3;
    private int bytesRead;
    private final com.google.android.exoplayer2.extractor.ts.SectionPayloadReader reader;
    private final com.google.android.exoplayer2.util.ParsableByteArray sectionData;
    private boolean sectionSyntaxIndicator;
    private int totalSectionLength;
    private boolean waitingForPayloadStart;

    public SectionReader(com.google.android.exoplayer2.extractor.ts.SectionPayloadReader r2) {
            r1 = this;
            r1.<init>()
            r1.reader = r2
            com.google.android.exoplayer2.util.ParsableByteArray r2 = new com.google.android.exoplayer2.util.ParsableByteArray
            r0 = 32
            r2.<init>(r0)
            r1.sectionData = r2
            return
    }

    @Override // com.google.android.exoplayer2.extractor.ts.TsPayloadReader
    public void consume(com.google.android.exoplayer2.util.ParsableByteArray r8, int r9) {
            r7 = this;
            r0 = 1
            r9 = r9 & r0
            r1 = 0
            if (r9 == 0) goto L7
            r9 = r0
            goto L8
        L7:
            r9 = r1
        L8:
            r2 = -1
            if (r9 == 0) goto L15
            int r3 = r8.readUnsignedByte()
            int r4 = r8.getPosition()
            int r4 = r4 + r3
            goto L16
        L15:
            r4 = r2
        L16:
            boolean r3 = r7.waitingForPayloadStart
            if (r3 == 0) goto L25
            if (r9 != 0) goto L1e
            goto Lf9
        L1e:
            r7.waitingForPayloadStart = r1
            r8.setPosition(r4)
            r7.bytesRead = r1
        L25:
            int r9 = r8.bytesLeft()
            if (r9 <= 0) goto Lf9
            int r9 = r7.bytesRead
            r3 = 3
            if (r9 >= r3) goto Laf
            if (r9 != 0) goto L45
            int r9 = r8.readUnsignedByte()
            int r4 = r8.getPosition()
            int r4 = r4 - r0
            r8.setPosition(r4)
            r4 = 255(0xff, float:3.57E-43)
            if (r9 != r4) goto L45
            r7.waitingForPayloadStart = r0
            return
        L45:
            int r9 = r8.bytesLeft()
            int r4 = r7.bytesRead
            int r4 = 3 - r4
            int r9 = java.lang.Math.min(r9, r4)
            com.google.android.exoplayer2.util.ParsableByteArray r4 = r7.sectionData
            byte[] r4 = r4.data
            int r5 = r7.bytesRead
            r8.readBytes(r4, r5, r9)
            int r4 = r7.bytesRead
            int r4 = r4 + r9
            r7.bytesRead = r4
            if (r4 != r3) goto L25
            com.google.android.exoplayer2.util.ParsableByteArray r9 = r7.sectionData
            r9.reset(r3)
            com.google.android.exoplayer2.util.ParsableByteArray r9 = r7.sectionData
            r9.skipBytes(r0)
            com.google.android.exoplayer2.util.ParsableByteArray r9 = r7.sectionData
            int r9 = r9.readUnsignedByte()
            com.google.android.exoplayer2.util.ParsableByteArray r4 = r7.sectionData
            int r4 = r4.readUnsignedByte()
            r5 = r9 & 128(0x80, float:1.8E-43)
            if (r5 == 0) goto L7d
            r5 = r0
            goto L7e
        L7d:
            r5 = r1
        L7e:
            r7.sectionSyntaxIndicator = r5
            r9 = r9 & 15
            int r9 = r9 << 8
            r9 = r9 | r4
            int r9 = r9 + r3
            r7.totalSectionLength = r9
            com.google.android.exoplayer2.util.ParsableByteArray r9 = r7.sectionData
            int r9 = r9.capacity()
            int r4 = r7.totalSectionLength
            if (r9 >= r4) goto L25
            com.google.android.exoplayer2.util.ParsableByteArray r9 = r7.sectionData
            byte[] r5 = r9.data
            int r6 = r5.length
            int r6 = r6 * 2
            int r4 = java.lang.Math.max(r4, r6)
            r6 = 4098(0x1002, float:5.743E-42)
            int r4 = java.lang.Math.min(r6, r4)
            r9.reset(r4)
            com.google.android.exoplayer2.util.ParsableByteArray r9 = r7.sectionData
            byte[] r9 = r9.data
            java.lang.System.arraycopy(r5, r1, r9, r1, r3)
            goto L25
        Laf:
            int r9 = r8.bytesLeft()
            int r3 = r7.totalSectionLength
            int r4 = r7.bytesRead
            int r3 = r3 - r4
            int r9 = java.lang.Math.min(r9, r3)
            com.google.android.exoplayer2.util.ParsableByteArray r3 = r7.sectionData
            byte[] r3 = r3.data
            int r4 = r7.bytesRead
            r8.readBytes(r3, r4, r9)
            int r3 = r7.bytesRead
            int r3 = r3 + r9
            r7.bytesRead = r3
            int r9 = r7.totalSectionLength
            if (r3 != r9) goto L25
            boolean r3 = r7.sectionSyntaxIndicator
            if (r3 == 0) goto Le9
            com.google.android.exoplayer2.util.ParsableByteArray r3 = r7.sectionData
            byte[] r3 = r3.data
            int r9 = com.google.android.exoplayer2.util.Util.crc32(r3, r1, r9, r2)
            if (r9 == 0) goto Ldf
            r7.waitingForPayloadStart = r0
            return
        Ldf:
            com.google.android.exoplayer2.util.ParsableByteArray r9 = r7.sectionData
            int r3 = r7.totalSectionLength
            int r3 = r3 + (-4)
            r9.reset(r3)
            goto Lee
        Le9:
            com.google.android.exoplayer2.util.ParsableByteArray r3 = r7.sectionData
            r3.reset(r9)
        Lee:
            com.google.android.exoplayer2.extractor.ts.SectionPayloadReader r9 = r7.reader
            com.google.android.exoplayer2.util.ParsableByteArray r3 = r7.sectionData
            r9.consume(r3)
            r7.bytesRead = r1
            goto L25
        Lf9:
            return
    }

    @Override // com.google.android.exoplayer2.extractor.ts.TsPayloadReader
    public void init(com.google.android.exoplayer2.util.TimestampAdjuster r2, com.google.android.exoplayer2.extractor.ExtractorOutput r3, com.google.android.exoplayer2.extractor.ts.TsPayloadReader.TrackIdGenerator r4) {
            r1 = this;
            com.google.android.exoplayer2.extractor.ts.SectionPayloadReader r0 = r1.reader
            r0.init(r2, r3, r4)
            r2 = 1
            r1.waitingForPayloadStart = r2
            return
    }

    @Override // com.google.android.exoplayer2.extractor.ts.TsPayloadReader
    public void seek() {
            r1 = this;
            r0 = 1
            r1.waitingForPayloadStart = r0
            return
    }
}
