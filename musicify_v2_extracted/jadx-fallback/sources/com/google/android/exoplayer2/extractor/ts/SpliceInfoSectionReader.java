package com.google.android.exoplayer2.extractor.ts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class SpliceInfoSectionReader implements com.google.android.exoplayer2.extractor.ts.SectionPayloadReader {
    private boolean formatDeclared;
    private com.google.android.exoplayer2.extractor.TrackOutput output;
    private com.google.android.exoplayer2.util.TimestampAdjuster timestampAdjuster;

    public SpliceInfoSectionReader() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.google.android.exoplayer2.extractor.ts.SectionPayloadReader
    public void consume(com.google.android.exoplayer2.util.ParsableByteArray r9) {
            r8 = this;
            boolean r0 = r8.formatDeclared
            if (r0 != 0) goto L29
            com.google.android.exoplayer2.util.TimestampAdjuster r0 = r8.timestampAdjuster
            long r0 = r0.getTimestampOffsetUs()
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L14
            return
        L14:
            com.google.android.exoplayer2.extractor.TrackOutput r0 = r8.output
            com.google.android.exoplayer2.util.TimestampAdjuster r1 = r8.timestampAdjuster
            long r1 = r1.getTimestampOffsetUs()
            r3 = 0
            java.lang.String r4 = "application/x-scte35"
            com.google.android.exoplayer2.Format r1 = com.google.android.exoplayer2.Format.createSampleFormat(r3, r4, r1)
            r0.format(r1)
            r0 = 1
            r8.formatDeclared = r0
        L29:
            int r5 = r9.bytesLeft()
            com.google.android.exoplayer2.extractor.TrackOutput r0 = r8.output
            r0.sampleData(r9, r5)
            com.google.android.exoplayer2.extractor.TrackOutput r1 = r8.output
            com.google.android.exoplayer2.util.TimestampAdjuster r8 = r8.timestampAdjuster
            long r2 = r8.getLastAdjustedTimestampUs()
            r6 = 0
            r7 = 0
            r4 = 1
            r1.sampleMetadata(r2, r4, r5, r6, r7)
            return
    }

    @Override // com.google.android.exoplayer2.extractor.ts.SectionPayloadReader
    public void init(com.google.android.exoplayer2.util.TimestampAdjuster r2, com.google.android.exoplayer2.extractor.ExtractorOutput r3, com.google.android.exoplayer2.extractor.ts.TsPayloadReader.TrackIdGenerator r4) {
            r1 = this;
            r1.timestampAdjuster = r2
            r4.generateNewId()
            int r2 = r4.getTrackId()
            r0 = 4
            com.google.android.exoplayer2.extractor.TrackOutput r2 = r3.track(r2, r0)
            r1.output = r2
            java.lang.String r1 = r4.getFormatId()
            r3 = 0
            r4 = -1
            java.lang.String r0 = "application/x-scte35"
            com.google.android.exoplayer2.Format r1 = com.google.android.exoplayer2.Format.createSampleFormat(r1, r0, r3, r4, r3)
            r2.format(r1)
            return
    }
}
