package com.google.android.exoplayer2.extractor.ts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Ac4Extractor implements com.google.android.exoplayer2.extractor.Extractor {
    public static final com.google.android.exoplayer2.extractor.ExtractorsFactory FACTORY = null;
    private static final int FRAME_HEADER_SIZE = 7;
    private static final int MAX_SNIFF_BYTES = 8192;
    private static final int READ_BUFFER_SIZE = 16384;
    private final com.google.android.exoplayer2.extractor.ts.Ac4Reader reader;
    private final com.google.android.exoplayer2.util.ParsableByteArray sampleData;
    private boolean startedPacket;

    static {
            F9.b r0 = new F9.b
            r1 = 7
            r0.<init>(r1)
            com.google.android.exoplayer2.extractor.ts.Ac4Extractor.FACTORY = r0
            return
    }

    public Ac4Extractor() {
            r2 = this;
            r2.<init>()
            com.google.android.exoplayer2.extractor.ts.Ac4Reader r0 = new com.google.android.exoplayer2.extractor.ts.Ac4Reader
            r0.<init>()
            r2.reader = r0
            com.google.android.exoplayer2.util.ParsableByteArray r0 = new com.google.android.exoplayer2.util.ParsableByteArray
            r1 = 16384(0x4000, float:2.2959E-41)
            r0.<init>(r1)
            r2.sampleData = r0
            return
    }

    public static /* synthetic */ com.google.android.exoplayer2.extractor.Extractor[] a() {
            com.google.android.exoplayer2.extractor.Extractor[] r0 = lambda$static$0()
            return r0
    }

    private static /* synthetic */ com.google.android.exoplayer2.extractor.Extractor[] lambda$static$0() {
            com.google.android.exoplayer2.extractor.ts.Ac4Extractor r0 = new com.google.android.exoplayer2.extractor.ts.Ac4Extractor
            r0.<init>()
            r1 = 1
            com.google.android.exoplayer2.extractor.Extractor[] r1 = new com.google.android.exoplayer2.extractor.Extractor[r1]
            r2 = 0
            r1[r2] = r0
            return r1
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void init(com.google.android.exoplayer2.extractor.ExtractorOutput r4) {
            r3 = this;
            com.google.android.exoplayer2.extractor.ts.Ac4Reader r3 = r3.reader
            com.google.android.exoplayer2.extractor.ts.TsPayloadReader$TrackIdGenerator r0 = new com.google.android.exoplayer2.extractor.ts.TsPayloadReader$TrackIdGenerator
            r1 = 0
            r2 = 1
            r0.<init>(r1, r2)
            r3.createTracks(r4, r0)
            r4.endTracks()
            com.google.android.exoplayer2.extractor.SeekMap$Unseekable r3 = new com.google.android.exoplayer2.extractor.SeekMap$Unseekable
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r3.<init>(r0)
            r4.seekMap(r3)
            return
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public int read(com.google.android.exoplayer2.extractor.ExtractorInput r5, com.google.android.exoplayer2.extractor.PositionHolder r6) throws java.io.IOException, java.lang.InterruptedException {
            r4 = this;
            com.google.android.exoplayer2.util.ParsableByteArray r6 = r4.sampleData
            byte[] r6 = r6.data
            r0 = 16384(0x4000, float:2.2959E-41)
            r1 = 0
            int r5 = r5.read(r6, r1, r0)
            r6 = -1
            if (r5 != r6) goto Lf
            return r6
        Lf:
            com.google.android.exoplayer2.util.ParsableByteArray r6 = r4.sampleData
            r6.setPosition(r1)
            com.google.android.exoplayer2.util.ParsableByteArray r6 = r4.sampleData
            r6.setLimit(r5)
            boolean r5 = r4.startedPacket
            if (r5 != 0) goto L28
            com.google.android.exoplayer2.extractor.ts.Ac4Reader r5 = r4.reader
            r2 = 0
            r6 = 4
            r5.packetStarted(r2, r6)
            r5 = 1
            r4.startedPacket = r5
        L28:
            com.google.android.exoplayer2.extractor.ts.Ac4Reader r5 = r4.reader
            com.google.android.exoplayer2.util.ParsableByteArray r4 = r4.sampleData
            r5.consume(r4)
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
            r1 = 0
            r0.startedPacket = r1
            com.google.android.exoplayer2.extractor.ts.Ac4Reader r0 = r0.reader
            r0.seek()
            return
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public boolean sniff(com.google.android.exoplayer2.extractor.ExtractorInput r8) throws java.io.IOException, java.lang.InterruptedException {
            r7 = this;
            com.google.android.exoplayer2.util.ParsableByteArray r7 = new com.google.android.exoplayer2.util.ParsableByteArray
            r0 = 10
            r7.<init>(r0)
            r1 = 0
            r2 = r1
        L9:
            byte[] r3 = r7.data
            r8.peekFully(r3, r1, r0)
            r7.setPosition(r1)
            int r3 = r7.readUnsignedInt24()
            r4 = 4801587(0x494433, float:6.728456E-39)
            if (r3 == r4) goto L60
            r8.resetPeekPosition()
            r8.advancePeekPosition(r2)
            r0 = r1
            r3 = r2
        L22:
            byte[] r4 = r7.data
            r5 = 7
            r8.peekFully(r4, r1, r5)
            r7.setPosition(r1)
            int r4 = r7.readUnsignedShort()
            r5 = 44096(0xac40, float:6.1792E-41)
            if (r4 == r5) goto L4a
            r5 = 44097(0xac41, float:6.1793E-41)
            if (r4 == r5) goto L4a
            r8.resetPeekPosition()
            int r3 = r3 + 1
            int r0 = r3 - r2
            r4 = 8192(0x2000, float:1.148E-41)
            if (r0 < r4) goto L45
            return r1
        L45:
            r8.advancePeekPosition(r3)
            r0 = r1
            goto L22
        L4a:
            r5 = 1
            int r0 = r0 + r5
            r6 = 4
            if (r0 < r6) goto L50
            return r5
        L50:
            byte[] r5 = r7.data
            int r4 = com.google.android.exoplayer2.audio.Ac4Util.parseAc4SyncframeSize(r5, r4)
            r5 = -1
            if (r4 != r5) goto L5a
            return r1
        L5a:
            int r4 = r4 + (-7)
            r8.advancePeekPosition(r4)
            goto L22
        L60:
            r3 = 3
            r7.skipBytes(r3)
            int r3 = r7.readSynchSafeInt()
            int r4 = r3 + 10
            int r2 = r2 + r4
            r8.advancePeekPosition(r3)
            goto L9
    }
}
