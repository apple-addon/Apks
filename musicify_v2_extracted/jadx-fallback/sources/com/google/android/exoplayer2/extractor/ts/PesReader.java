package com.google.android.exoplayer2.extractor.ts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class PesReader implements com.google.android.exoplayer2.extractor.ts.TsPayloadReader {
    private static final int HEADER_SIZE = 9;
    private static final int MAX_HEADER_EXTENSION_SIZE = 10;
    private static final int PES_SCRATCH_SIZE = 10;
    private static final int STATE_FINDING_HEADER = 0;
    private static final int STATE_READING_BODY = 3;
    private static final int STATE_READING_HEADER = 1;
    private static final int STATE_READING_HEADER_EXTENSION = 2;
    private static final java.lang.String TAG = "PesReader";
    private int bytesRead;
    private boolean dataAlignmentIndicator;
    private boolean dtsFlag;
    private int extendedHeaderLength;
    private int payloadSize;
    private final com.google.android.exoplayer2.util.ParsableBitArray pesScratch;
    private boolean ptsFlag;
    private final com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader reader;
    private boolean seenFirstDts;
    private int state;
    private long timeUs;
    private com.google.android.exoplayer2.util.TimestampAdjuster timestampAdjuster;

    public PesReader(com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader r2) {
            r1 = this;
            r1.<init>()
            r1.reader = r2
            com.google.android.exoplayer2.util.ParsableBitArray r2 = new com.google.android.exoplayer2.util.ParsableBitArray
            r0 = 10
            byte[] r0 = new byte[r0]
            r2.<init>(r0)
            r1.pesScratch = r2
            r2 = 0
            r1.state = r2
            return
    }

    private boolean continueRead(com.google.android.exoplayer2.util.ParsableByteArray r4, byte[] r5, int r6) {
            r3 = this;
            int r0 = r4.bytesLeft()
            int r1 = r3.bytesRead
            int r1 = r6 - r1
            int r0 = java.lang.Math.min(r0, r1)
            r1 = 1
            if (r0 > 0) goto L10
            return r1
        L10:
            if (r5 != 0) goto L16
            r4.skipBytes(r0)
            goto L1b
        L16:
            int r2 = r3.bytesRead
            r4.readBytes(r5, r2, r0)
        L1b:
            int r4 = r3.bytesRead
            int r4 = r4 + r0
            r3.bytesRead = r4
            if (r4 != r6) goto L23
            return r1
        L23:
            r3 = 0
            return r3
    }

    private boolean parseHeader() {
            r6 = this;
            com.google.android.exoplayer2.util.ParsableBitArray r0 = r6.pesScratch
            r1 = 0
            r0.setPosition(r1)
            com.google.android.exoplayer2.util.ParsableBitArray r0 = r6.pesScratch
            r2 = 24
            int r0 = r0.readBits(r2)
            r2 = -1
            r3 = 1
            if (r0 == r3) goto L1c
            java.lang.String r3 = "Unexpected start code prefix: "
            java.lang.String r4 = "PesReader"
            J3.C1344j.g(r0, r3, r4)
            r6.payloadSize = r2
            return r1
        L1c:
            com.google.android.exoplayer2.util.ParsableBitArray r0 = r6.pesScratch
            r1 = 8
            r0.skipBits(r1)
            com.google.android.exoplayer2.util.ParsableBitArray r0 = r6.pesScratch
            r4 = 16
            int r0 = r0.readBits(r4)
            com.google.android.exoplayer2.util.ParsableBitArray r4 = r6.pesScratch
            r5 = 5
            r4.skipBits(r5)
            com.google.android.exoplayer2.util.ParsableBitArray r4 = r6.pesScratch
            boolean r4 = r4.readBit()
            r6.dataAlignmentIndicator = r4
            com.google.android.exoplayer2.util.ParsableBitArray r4 = r6.pesScratch
            r5 = 2
            r4.skipBits(r5)
            com.google.android.exoplayer2.util.ParsableBitArray r4 = r6.pesScratch
            boolean r4 = r4.readBit()
            r6.ptsFlag = r4
            com.google.android.exoplayer2.util.ParsableBitArray r4 = r6.pesScratch
            boolean r4 = r4.readBit()
            r6.dtsFlag = r4
            com.google.android.exoplayer2.util.ParsableBitArray r4 = r6.pesScratch
            r5 = 6
            r4.skipBits(r5)
            com.google.android.exoplayer2.util.ParsableBitArray r4 = r6.pesScratch
            int r1 = r4.readBits(r1)
            r6.extendedHeaderLength = r1
            if (r0 != 0) goto L62
            r6.payloadSize = r2
            goto L67
        L62:
            int r0 = r0 + (-3)
            int r0 = r0 - r1
            r6.payloadSize = r0
        L67:
            return r3
    }

    private void parseHeaderExtension() {
            r10 = this;
            com.google.android.exoplayer2.util.ParsableBitArray r0 = r10.pesScratch
            r1 = 0
            r0.setPosition(r1)
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r10.timeUs = r0
            boolean r0 = r10.ptsFlag
            if (r0 == 0) goto L8a
            com.google.android.exoplayer2.util.ParsableBitArray r0 = r10.pesScratch
            r1 = 4
            r0.skipBits(r1)
            com.google.android.exoplayer2.util.ParsableBitArray r0 = r10.pesScratch
            r2 = 3
            int r0 = r0.readBits(r2)
            long r3 = (long) r0
            r0 = 30
            long r3 = r3 << r0
            com.google.android.exoplayer2.util.ParsableBitArray r5 = r10.pesScratch
            r6 = 1
            r5.skipBits(r6)
            com.google.android.exoplayer2.util.ParsableBitArray r5 = r10.pesScratch
            r7 = 15
            int r5 = r5.readBits(r7)
            int r5 = r5 << r7
            long r8 = (long) r5
            long r3 = r3 | r8
            com.google.android.exoplayer2.util.ParsableBitArray r5 = r10.pesScratch
            r5.skipBits(r6)
            com.google.android.exoplayer2.util.ParsableBitArray r5 = r10.pesScratch
            int r5 = r5.readBits(r7)
            long r8 = (long) r5
            long r3 = r3 | r8
            com.google.android.exoplayer2.util.ParsableBitArray r5 = r10.pesScratch
            r5.skipBits(r6)
            boolean r5 = r10.seenFirstDts
            if (r5 != 0) goto L82
            boolean r5 = r10.dtsFlag
            if (r5 == 0) goto L82
            com.google.android.exoplayer2.util.ParsableBitArray r5 = r10.pesScratch
            r5.skipBits(r1)
            com.google.android.exoplayer2.util.ParsableBitArray r1 = r10.pesScratch
            int r1 = r1.readBits(r2)
            long r1 = (long) r1
            long r0 = r1 << r0
            com.google.android.exoplayer2.util.ParsableBitArray r2 = r10.pesScratch
            r2.skipBits(r6)
            com.google.android.exoplayer2.util.ParsableBitArray r2 = r10.pesScratch
            int r2 = r2.readBits(r7)
            int r2 = r2 << r7
            long r8 = (long) r2
            long r0 = r0 | r8
            com.google.android.exoplayer2.util.ParsableBitArray r2 = r10.pesScratch
            r2.skipBits(r6)
            com.google.android.exoplayer2.util.ParsableBitArray r2 = r10.pesScratch
            int r2 = r2.readBits(r7)
            long r7 = (long) r2
            long r0 = r0 | r7
            com.google.android.exoplayer2.util.ParsableBitArray r2 = r10.pesScratch
            r2.skipBits(r6)
            com.google.android.exoplayer2.util.TimestampAdjuster r2 = r10.timestampAdjuster
            r2.adjustTsTimestamp(r0)
            r10.seenFirstDts = r6
        L82:
            com.google.android.exoplayer2.util.TimestampAdjuster r0 = r10.timestampAdjuster
            long r0 = r0.adjustTsTimestamp(r3)
            r10.timeUs = r0
        L8a:
            return
    }

    private void setState(int r1) {
            r0 = this;
            r0.state = r1
            r1 = 0
            r0.bytesRead = r1
            return
    }

    @Override // com.google.android.exoplayer2.extractor.ts.TsPayloadReader
    public final void consume(com.google.android.exoplayer2.util.ParsableByteArray r8, int r9) throws com.google.android.exoplayer2.ParserException {
            r7 = this;
            r0 = r9 & 1
            r1 = -1
            r2 = 3
            r3 = 2
            r4 = 1
            if (r0 == 0) goto L44
            int r0 = r7.state
            if (r0 == 0) goto L41
            if (r0 == r4) goto L41
            java.lang.String r5 = "PesReader"
            if (r0 == r3) goto L3c
            if (r0 != r2) goto L36
            int r0 = r7.payloadSize
            if (r0 == r1) goto L30
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r6 = "Unexpected start indicator: expected "
            r0.<init>(r6)
            int r6 = r7.payloadSize
            r0.append(r6)
            java.lang.String r6 = " more bytes"
            r0.append(r6)
            java.lang.String r0 = r0.toString()
            com.google.android.exoplayer2.util.Log.w(r5, r0)
        L30:
            com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader r0 = r7.reader
            r0.packetFinished()
            goto L41
        L36:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            r7.<init>()
            throw r7
        L3c:
            java.lang.String r0 = "Unexpected start indicator reading extended header"
            com.google.android.exoplayer2.util.Log.w(r5, r0)
        L41:
            r7.setState(r4)
        L44:
            int r0 = r8.bytesLeft()
            if (r0 <= 0) goto Ld8
            int r0 = r7.state
            if (r0 == 0) goto Lcf
            r5 = 0
            if (r0 == r4) goto Lb7
            if (r0 == r3) goto L88
            if (r0 != r2) goto L82
            int r0 = r8.bytesLeft()
            int r6 = r7.payloadSize
            if (r6 != r1) goto L5e
            goto L60
        L5e:
            int r5 = r0 - r6
        L60:
            if (r5 <= 0) goto L6b
            int r0 = r0 - r5
            int r5 = r8.getPosition()
            int r5 = r5 + r0
            r8.setLimit(r5)
        L6b:
            com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader r5 = r7.reader
            r5.consume(r8)
            int r5 = r7.payloadSize
            if (r5 == r1) goto L44
            int r5 = r5 - r0
            r7.payloadSize = r5
            if (r5 != 0) goto L44
            com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader r0 = r7.reader
            r0.packetFinished()
            r7.setState(r4)
            goto L44
        L82:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            r7.<init>()
            throw r7
        L88:
            r0 = 10
            int r6 = r7.extendedHeaderLength
            int r0 = java.lang.Math.min(r0, r6)
            com.google.android.exoplayer2.util.ParsableBitArray r6 = r7.pesScratch
            byte[] r6 = r6.data
            boolean r0 = r7.continueRead(r8, r6, r0)
            if (r0 == 0) goto L44
            r0 = 0
            int r6 = r7.extendedHeaderLength
            boolean r0 = r7.continueRead(r8, r0, r6)
            if (r0 == 0) goto L44
            r7.parseHeaderExtension()
            boolean r0 = r7.dataAlignmentIndicator
            if (r0 == 0) goto Lab
            r5 = 4
        Lab:
            r9 = r9 | r5
            com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader r0 = r7.reader
            long r5 = r7.timeUs
            r0.packetStarted(r5, r9)
            r7.setState(r2)
            goto L44
        Lb7:
            com.google.android.exoplayer2.util.ParsableBitArray r0 = r7.pesScratch
            byte[] r0 = r0.data
            r6 = 9
            boolean r0 = r7.continueRead(r8, r0, r6)
            if (r0 == 0) goto L44
            boolean r0 = r7.parseHeader()
            if (r0 == 0) goto Lca
            r5 = r3
        Lca:
            r7.setState(r5)
            goto L44
        Lcf:
            int r0 = r8.bytesLeft()
            r8.skipBytes(r0)
            goto L44
        Ld8:
            return
    }

    @Override // com.google.android.exoplayer2.extractor.ts.TsPayloadReader
    public void init(com.google.android.exoplayer2.util.TimestampAdjuster r1, com.google.android.exoplayer2.extractor.ExtractorOutput r2, com.google.android.exoplayer2.extractor.ts.TsPayloadReader.TrackIdGenerator r3) {
            r0 = this;
            r0.timestampAdjuster = r1
            com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader r0 = r0.reader
            r0.createTracks(r2, r3)
            return
    }

    @Override // com.google.android.exoplayer2.extractor.ts.TsPayloadReader
    public final void seek() {
            r1 = this;
            r0 = 0
            r1.state = r0
            r1.bytesRead = r0
            r1.seenFirstDts = r0
            com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader r1 = r1.reader
            r1.seek()
            return
    }
}
