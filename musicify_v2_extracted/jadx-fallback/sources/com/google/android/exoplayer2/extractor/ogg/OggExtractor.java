package com.google.android.exoplayer2.extractor.ogg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class OggExtractor implements com.google.android.exoplayer2.extractor.Extractor {
    public static final com.google.android.exoplayer2.extractor.ExtractorsFactory FACTORY = null;
    private static final int MAX_VERIFICATION_BYTES = 8;
    private com.google.android.exoplayer2.extractor.ExtractorOutput output;
    private com.google.android.exoplayer2.extractor.ogg.StreamReader streamReader;
    private boolean streamReaderInitialized;

    static {
            J3.J r0 = new J3.J
            r1 = 3
            r0.<init>(r1)
            com.google.android.exoplayer2.extractor.ogg.OggExtractor.FACTORY = r0
            return
    }

    public OggExtractor() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ com.google.android.exoplayer2.extractor.Extractor[] a() {
            com.google.android.exoplayer2.extractor.Extractor[] r0 = lambda$static$0()
            return r0
    }

    private static /* synthetic */ com.google.android.exoplayer2.extractor.Extractor[] lambda$static$0() {
            com.google.android.exoplayer2.extractor.ogg.OggExtractor r0 = new com.google.android.exoplayer2.extractor.ogg.OggExtractor
            r0.<init>()
            r1 = 1
            com.google.android.exoplayer2.extractor.Extractor[] r1 = new com.google.android.exoplayer2.extractor.Extractor[r1]
            r2 = 0
            r1[r2] = r0
            return r1
    }

    private static com.google.android.exoplayer2.util.ParsableByteArray resetPosition(com.google.android.exoplayer2.util.ParsableByteArray r1) {
            r0 = 0
            r1.setPosition(r0)
            return r1
    }

    private boolean sniffInternal(com.google.android.exoplayer2.extractor.ExtractorInput r6) throws java.io.IOException, java.lang.InterruptedException {
            r5 = this;
            com.google.android.exoplayer2.extractor.ogg.OggPageHeader r0 = new com.google.android.exoplayer2.extractor.ogg.OggPageHeader
            r0.<init>()
            r1 = 1
            boolean r2 = r0.populate(r6, r1)
            r3 = 0
            if (r2 == 0) goto L5c
            int r2 = r0.type
            r4 = 2
            r2 = r2 & r4
            if (r2 == r4) goto L14
            goto L5c
        L14:
            int r0 = r0.bodySize
            r2 = 8
            int r0 = java.lang.Math.min(r0, r2)
            com.google.android.exoplayer2.util.ParsableByteArray r2 = new com.google.android.exoplayer2.util.ParsableByteArray
            r2.<init>(r0)
            byte[] r4 = r2.data
            r6.peekFully(r4, r3, r0)
            com.google.android.exoplayer2.util.ParsableByteArray r6 = resetPosition(r2)
            boolean r6 = com.google.android.exoplayer2.extractor.ogg.FlacReader.verifyBitstreamType(r6)
            if (r6 == 0) goto L38
            com.google.android.exoplayer2.extractor.ogg.FlacReader r6 = new com.google.android.exoplayer2.extractor.ogg.FlacReader
            r6.<init>()
            r5.streamReader = r6
            goto L5b
        L38:
            com.google.android.exoplayer2.util.ParsableByteArray r6 = resetPosition(r2)
            boolean r6 = com.google.android.exoplayer2.extractor.ogg.VorbisReader.verifyBitstreamType(r6)
            if (r6 == 0) goto L4a
            com.google.android.exoplayer2.extractor.ogg.VorbisReader r6 = new com.google.android.exoplayer2.extractor.ogg.VorbisReader
            r6.<init>()
            r5.streamReader = r6
            goto L5b
        L4a:
            com.google.android.exoplayer2.util.ParsableByteArray r6 = resetPosition(r2)
            boolean r6 = com.google.android.exoplayer2.extractor.ogg.OpusReader.verifyBitstreamType(r6)
            if (r6 == 0) goto L5c
            com.google.android.exoplayer2.extractor.ogg.OpusReader r6 = new com.google.android.exoplayer2.extractor.ogg.OpusReader
            r6.<init>()
            r5.streamReader = r6
        L5b:
            return r1
        L5c:
            return r3
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void init(com.google.android.exoplayer2.extractor.ExtractorOutput r1) {
            r0 = this;
            r0.output = r1
            return
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public int read(com.google.android.exoplayer2.extractor.ExtractorInput r5, com.google.android.exoplayer2.extractor.PositionHolder r6) throws java.io.IOException, java.lang.InterruptedException {
            r4 = this;
            com.google.android.exoplayer2.extractor.ogg.StreamReader r0 = r4.streamReader
            if (r0 != 0) goto L16
            boolean r0 = r4.sniffInternal(r5)
            if (r0 == 0) goto Le
            r5.resetPeekPosition()
            goto L16
        Le:
            com.google.android.exoplayer2.ParserException r4 = new com.google.android.exoplayer2.ParserException
            java.lang.String r5 = "Failed to determine bitstream type"
            r4.<init>(r5)
            throw r4
        L16:
            boolean r0 = r4.streamReaderInitialized
            if (r0 != 0) goto L30
            com.google.android.exoplayer2.extractor.ExtractorOutput r0 = r4.output
            r1 = 0
            r2 = 1
            com.google.android.exoplayer2.extractor.TrackOutput r0 = r0.track(r1, r2)
            com.google.android.exoplayer2.extractor.ExtractorOutput r1 = r4.output
            r1.endTracks()
            com.google.android.exoplayer2.extractor.ogg.StreamReader r1 = r4.streamReader
            com.google.android.exoplayer2.extractor.ExtractorOutput r3 = r4.output
            r1.init(r3, r0)
            r4.streamReaderInitialized = r2
        L30:
            com.google.android.exoplayer2.extractor.ogg.StreamReader r4 = r4.streamReader
            int r4 = r4.read(r5, r6)
            return r4
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void seek(long r1, long r3) {
            r0 = this;
            com.google.android.exoplayer2.extractor.ogg.StreamReader r0 = r0.streamReader
            if (r0 == 0) goto L7
            r0.seek(r1, r3)
        L7:
            return
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public boolean sniff(com.google.android.exoplayer2.extractor.ExtractorInput r1) throws java.io.IOException, java.lang.InterruptedException {
            r0 = this;
            boolean r0 = r0.sniffInternal(r1)     // Catch: com.google.android.exoplayer2.ParserException -> L5
            return r0
        L5:
            r0 = 0
            return r0
    }
}
