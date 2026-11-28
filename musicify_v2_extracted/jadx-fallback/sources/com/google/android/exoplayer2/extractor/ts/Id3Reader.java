package com.google.android.exoplayer2.extractor.ts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Id3Reader implements com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader {
    private static final java.lang.String TAG = "Id3Reader";
    private final com.google.android.exoplayer2.util.ParsableByteArray id3Header;
    private com.google.android.exoplayer2.extractor.TrackOutput output;
    private int sampleBytesRead;
    private int sampleSize;
    private long sampleTimeUs;
    private boolean writingSample;

    public Id3Reader() {
            r2 = this;
            r2.<init>()
            com.google.android.exoplayer2.util.ParsableByteArray r0 = new com.google.android.exoplayer2.util.ParsableByteArray
            r1 = 10
            r0.<init>(r1)
            r2.id3Header = r0
            return
    }

    @Override // com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader
    public void consume(com.google.android.exoplayer2.util.ParsableByteArray r8) {
            r7 = this;
            boolean r0 = r7.writingSample
            if (r0 != 0) goto L5
            return
        L5:
            int r0 = r8.bytesLeft()
            int r1 = r7.sampleBytesRead
            r2 = 10
            if (r1 >= r2) goto L68
            int r1 = 10 - r1
            int r1 = java.lang.Math.min(r0, r1)
            byte[] r3 = r8.data
            int r4 = r8.getPosition()
            com.google.android.exoplayer2.util.ParsableByteArray r5 = r7.id3Header
            byte[] r5 = r5.data
            int r6 = r7.sampleBytesRead
            java.lang.System.arraycopy(r3, r4, r5, r6, r1)
            int r3 = r7.sampleBytesRead
            int r3 = r3 + r1
            if (r3 != r2) goto L68
            com.google.android.exoplayer2.util.ParsableByteArray r1 = r7.id3Header
            r3 = 0
            r1.setPosition(r3)
            com.google.android.exoplayer2.util.ParsableByteArray r1 = r7.id3Header
            int r1 = r1.readUnsignedByte()
            r4 = 73
            if (r4 != r1) goto L5e
            com.google.android.exoplayer2.util.ParsableByteArray r1 = r7.id3Header
            int r1 = r1.readUnsignedByte()
            r4 = 68
            if (r4 != r1) goto L5e
            com.google.android.exoplayer2.util.ParsableByteArray r1 = r7.id3Header
            int r1 = r1.readUnsignedByte()
            r4 = 51
            if (r4 == r1) goto L4e
            goto L5e
        L4e:
            com.google.android.exoplayer2.util.ParsableByteArray r1 = r7.id3Header
            r3 = 3
            r1.skipBytes(r3)
            com.google.android.exoplayer2.util.ParsableByteArray r1 = r7.id3Header
            int r1 = r1.readSynchSafeInt()
            int r1 = r1 + r2
            r7.sampleSize = r1
            goto L68
        L5e:
            java.lang.String r8 = "Id3Reader"
            java.lang.String r0 = "Discarding invalid ID3 tag"
            com.google.android.exoplayer2.util.Log.w(r8, r0)
            r7.writingSample = r3
            return
        L68:
            int r1 = r7.sampleSize
            int r2 = r7.sampleBytesRead
            int r1 = r1 - r2
            int r0 = java.lang.Math.min(r0, r1)
            com.google.android.exoplayer2.extractor.TrackOutput r1 = r7.output
            r1.sampleData(r8, r0)
            int r8 = r7.sampleBytesRead
            int r8 = r8 + r0
            r7.sampleBytesRead = r8
            return
    }

    @Override // com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader
    public void createTracks(com.google.android.exoplayer2.extractor.ExtractorOutput r3, com.google.android.exoplayer2.extractor.ts.TsPayloadReader.TrackIdGenerator r4) {
            r2 = this;
            r4.generateNewId()
            int r0 = r4.getTrackId()
            r1 = 4
            com.google.android.exoplayer2.extractor.TrackOutput r3 = r3.track(r0, r1)
            r2.output = r3
            java.lang.String r2 = r4.getFormatId()
            r4 = 0
            r0 = -1
            java.lang.String r1 = "application/id3"
            com.google.android.exoplayer2.Format r2 = com.google.android.exoplayer2.Format.createSampleFormat(r2, r1, r4, r0, r4)
            r3.format(r2)
            return
    }

    @Override // com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader
    public void packetFinished() {
            r8 = this;
            boolean r0 = r8.writingSample
            if (r0 == 0) goto L1a
            int r5 = r8.sampleSize
            if (r5 == 0) goto L1a
            int r0 = r8.sampleBytesRead
            if (r0 == r5) goto Ld
            goto L1a
        Ld:
            com.google.android.exoplayer2.extractor.TrackOutput r1 = r8.output
            long r2 = r8.sampleTimeUs
            r6 = 0
            r7 = 0
            r4 = 1
            r1.sampleMetadata(r2, r4, r5, r6, r7)
            r0 = 0
            r8.writingSample = r0
        L1a:
            return
    }

    @Override // com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader
    public void packetStarted(long r1, int r3) {
            r0 = this;
            r3 = r3 & 4
            if (r3 != 0) goto L5
            return
        L5:
            r3 = 1
            r0.writingSample = r3
            r0.sampleTimeUs = r1
            r1 = 0
            r0.sampleSize = r1
            r0.sampleBytesRead = r1
            return
    }

    @Override // com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader
    public void seek() {
            r1 = this;
            r0 = 0
            r1.writingSample = r0
            return
    }
}
