package com.google.android.exoplayer2.extractor.ts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Ac4Reader implements com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader {
    private static final int STATE_FINDING_SYNC = 0;
    private static final int STATE_READING_HEADER = 1;
    private static final int STATE_READING_SAMPLE = 2;
    private int bytesRead;
    private com.google.android.exoplayer2.Format format;
    private boolean hasCRC;
    private final com.google.android.exoplayer2.util.ParsableBitArray headerScratchBits;
    private final com.google.android.exoplayer2.util.ParsableByteArray headerScratchBytes;
    private final java.lang.String language;
    private boolean lastByteWasAC;
    private com.google.android.exoplayer2.extractor.TrackOutput output;
    private long sampleDurationUs;
    private int sampleSize;
    private int state;
    private long timeUs;
    private java.lang.String trackFormatId;

    public Ac4Reader() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            return
    }

    public Ac4Reader(java.lang.String r3) {
            r2 = this;
            r2.<init>()
            com.google.android.exoplayer2.util.ParsableBitArray r0 = new com.google.android.exoplayer2.util.ParsableBitArray
            r1 = 16
            byte[] r1 = new byte[r1]
            r0.<init>(r1)
            r2.headerScratchBits = r0
            com.google.android.exoplayer2.util.ParsableByteArray r1 = new com.google.android.exoplayer2.util.ParsableByteArray
            byte[] r0 = r0.data
            r1.<init>(r0)
            r2.headerScratchBytes = r1
            r0 = 0
            r2.state = r0
            r2.bytesRead = r0
            r2.lastByteWasAC = r0
            r2.hasCRC = r0
            r2.language = r3
            return
    }

    private boolean continueRead(com.google.android.exoplayer2.util.ParsableByteArray r3, byte[] r4, int r5) {
            r2 = this;
            int r0 = r3.bytesLeft()
            int r1 = r2.bytesRead
            int r1 = r5 - r1
            int r0 = java.lang.Math.min(r0, r1)
            int r1 = r2.bytesRead
            r3.readBytes(r4, r1, r0)
            int r3 = r2.bytesRead
            int r3 = r3 + r0
            r2.bytesRead = r3
            if (r3 != r5) goto L1a
            r2 = 1
            return r2
        L1a:
            r2 = 0
            return r2
    }

    private void parseHeader() {
            r13 = this;
            com.google.android.exoplayer2.util.ParsableBitArray r0 = r13.headerScratchBits
            r1 = 0
            r0.setPosition(r1)
            com.google.android.exoplayer2.util.ParsableBitArray r0 = r13.headerScratchBits
            com.google.android.exoplayer2.audio.Ac4Util$SyncFrameInfo r0 = com.google.android.exoplayer2.audio.Ac4Util.parseAc4SyncframeInfo(r0)
            com.google.android.exoplayer2.Format r1 = r13.format
            if (r1 == 0) goto L26
            int r2 = r0.channelCount
            int r3 = r1.channelCount
            if (r2 != r3) goto L26
            int r2 = r0.sampleRate
            int r3 = r1.sampleRate
            if (r2 != r3) goto L26
            java.lang.String r2 = "audio/ac4"
            java.lang.String r1 = r1.sampleMimeType
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L41
        L26:
            java.lang.String r2 = r13.trackFormatId
            int r7 = r0.channelCount
            int r8 = r0.sampleRate
            r11 = 0
            java.lang.String r12 = r13.language
            java.lang.String r3 = "audio/ac4"
            r4 = 0
            r5 = -1
            r6 = -1
            r9 = 0
            r10 = 0
            com.google.android.exoplayer2.Format r1 = com.google.android.exoplayer2.Format.createAudioSampleFormat(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r13.format = r1
            com.google.android.exoplayer2.extractor.TrackOutput r2 = r13.output
            r2.format(r1)
        L41:
            int r1 = r0.frameSize
            r13.sampleSize = r1
            int r0 = r0.sampleCount
            long r0 = (long) r0
            r2 = 1000000(0xf4240, double:4.940656E-318)
            long r0 = r0 * r2
            com.google.android.exoplayer2.Format r2 = r13.format
            int r2 = r2.sampleRate
            long r2 = (long) r2
            long r0 = r0 / r2
            r13.sampleDurationUs = r0
            return
    }

    private boolean skipToNextSync(com.google.android.exoplayer2.util.ParsableByteArray r6) {
            r5 = this;
        L0:
            int r0 = r6.bytesLeft()
            r1 = 0
            if (r0 <= 0) goto L31
            boolean r0 = r5.lastByteWasAC
            r2 = 172(0xac, float:2.41E-43)
            r3 = 1
            if (r0 != 0) goto L18
            int r0 = r6.readUnsignedByte()
            if (r0 != r2) goto L15
            r1 = r3
        L15:
            r5.lastByteWasAC = r1
            goto L0
        L18:
            int r0 = r6.readUnsignedByte()
            if (r0 != r2) goto L20
            r2 = r3
            goto L21
        L20:
            r2 = r1
        L21:
            r5.lastByteWasAC = r2
            r2 = 64
            r4 = 65
            if (r0 == r2) goto L2b
            if (r0 != r4) goto L0
        L2b:
            if (r0 != r4) goto L2e
            r1 = r3
        L2e:
            r5.hasCRC = r1
            return r3
        L31:
            return r1
    }

    @Override // com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader
    public void consume(com.google.android.exoplayer2.util.ParsableByteArray r11) {
            r10 = this;
        L0:
            int r0 = r11.bytesLeft()
            if (r0 <= 0) goto L7e
            int r0 = r10.state
            r1 = 0
            r2 = 2
            r3 = 1
            if (r0 == 0) goto L5f
            if (r0 == r3) goto L41
            if (r0 == r2) goto L12
            goto L0
        L12:
            int r0 = r11.bytesLeft()
            int r2 = r10.sampleSize
            int r3 = r10.bytesRead
            int r2 = r2 - r3
            int r0 = java.lang.Math.min(r0, r2)
            com.google.android.exoplayer2.extractor.TrackOutput r2 = r10.output
            r2.sampleData(r11, r0)
            int r2 = r10.bytesRead
            int r2 = r2 + r0
            r10.bytesRead = r2
            int r7 = r10.sampleSize
            if (r2 != r7) goto L0
            com.google.android.exoplayer2.extractor.TrackOutput r3 = r10.output
            long r4 = r10.timeUs
            r8 = 0
            r9 = 0
            r6 = 1
            r3.sampleMetadata(r4, r6, r7, r8, r9)
            long r2 = r10.timeUs
            long r4 = r10.sampleDurationUs
            long r2 = r2 + r4
            r10.timeUs = r2
            r10.state = r1
            goto L0
        L41:
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r10.headerScratchBytes
            byte[] r0 = r0.data
            r3 = 16
            boolean r0 = r10.continueRead(r11, r0, r3)
            if (r0 == 0) goto L0
            r10.parseHeader()
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r10.headerScratchBytes
            r0.setPosition(r1)
            com.google.android.exoplayer2.extractor.TrackOutput r0 = r10.output
            com.google.android.exoplayer2.util.ParsableByteArray r1 = r10.headerScratchBytes
            r0.sampleData(r1, r3)
            r10.state = r2
            goto L0
        L5f:
            boolean r0 = r10.skipToNextSync(r11)
            if (r0 == 0) goto L0
            r10.state = r3
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r10.headerScratchBytes
            byte[] r0 = r0.data
            r4 = -84
            r0[r1] = r4
            boolean r1 = r10.hasCRC
            if (r1 == 0) goto L76
            r1 = 65
            goto L78
        L76:
            r1 = 64
        L78:
            byte r1 = (byte) r1
            r0[r3] = r1
            r10.bytesRead = r2
            goto L0
        L7e:
            return
    }

    @Override // com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader
    public void createTracks(com.google.android.exoplayer2.extractor.ExtractorOutput r2, com.google.android.exoplayer2.extractor.ts.TsPayloadReader.TrackIdGenerator r3) {
            r1 = this;
            r3.generateNewId()
            java.lang.String r0 = r3.getFormatId()
            r1.trackFormatId = r0
            int r3 = r3.getTrackId()
            r0 = 1
            com.google.android.exoplayer2.extractor.TrackOutput r2 = r2.track(r3, r0)
            r1.output = r2
            return
    }

    @Override // com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader
    public void packetFinished() {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader
    public void packetStarted(long r1, int r3) {
            r0 = this;
            r0.timeUs = r1
            return
    }

    @Override // com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader
    public void seek() {
            r1 = this;
            r0 = 0
            r1.state = r0
            r1.bytesRead = r0
            r1.lastByteWasAC = r0
            r1.hasCRC = r0
            return
    }
}
