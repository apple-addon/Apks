package com.google.android.exoplayer2.extractor.ts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class MpegAudioReader implements com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader {
    private static final int HEADER_SIZE = 4;
    private static final int STATE_FINDING_HEADER = 0;
    private static final int STATE_READING_FRAME = 2;
    private static final int STATE_READING_HEADER = 1;
    private java.lang.String formatId;
    private int frameBytesRead;
    private long frameDurationUs;
    private int frameSize;
    private boolean hasOutputFormat;
    private final com.google.android.exoplayer2.extractor.MpegAudioHeader header;
    private final com.google.android.exoplayer2.util.ParsableByteArray headerScratch;
    private final java.lang.String language;
    private boolean lastByteWasFF;
    private com.google.android.exoplayer2.extractor.TrackOutput output;
    private int state;
    private long timeUs;

    public MpegAudioReader() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            return
    }

    public MpegAudioReader(java.lang.String r4) {
            r3 = this;
            r3.<init>()
            r0 = 0
            r3.state = r0
            com.google.android.exoplayer2.util.ParsableByteArray r1 = new com.google.android.exoplayer2.util.ParsableByteArray
            r2 = 4
            r1.<init>(r2)
            r3.headerScratch = r1
            byte[] r1 = r1.data
            r2 = -1
            r1[r0] = r2
            com.google.android.exoplayer2.extractor.MpegAudioHeader r0 = new com.google.android.exoplayer2.extractor.MpegAudioHeader
            r0.<init>()
            r3.header = r0
            r3.language = r4
            return
    }

    private void findHeader(com.google.android.exoplayer2.util.ParsableByteArray r9) {
            r8 = this;
            byte[] r0 = r9.data
            int r1 = r9.getPosition()
            int r2 = r9.limit()
        La:
            if (r1 >= r2) goto L42
            r3 = r0[r1]
            r4 = r3 & 255(0xff, float:3.57E-43)
            r5 = 255(0xff, float:3.57E-43)
            r6 = 0
            r7 = 1
            if (r4 != r5) goto L18
            r4 = r7
            goto L19
        L18:
            r4 = r6
        L19:
            boolean r5 = r8.lastByteWasFF
            if (r5 == 0) goto L25
            r3 = r3 & 224(0xe0, float:3.14E-43)
            r5 = 224(0xe0, float:3.14E-43)
            if (r3 != r5) goto L25
            r3 = r7
            goto L26
        L25:
            r3 = r6
        L26:
            r8.lastByteWasFF = r4
            if (r3 == 0) goto L3f
            int r2 = r1 + 1
            r9.setPosition(r2)
            r8.lastByteWasFF = r6
            com.google.android.exoplayer2.util.ParsableByteArray r9 = r8.headerScratch
            byte[] r9 = r9.data
            r0 = r0[r1]
            r9[r7] = r0
            r9 = 2
            r8.frameBytesRead = r9
            r8.state = r7
            return
        L3f:
            int r1 = r1 + 1
            goto La
        L42:
            r9.setPosition(r2)
            return
    }

    private void readFrameRemainder(com.google.android.exoplayer2.util.ParsableByteArray r8) {
            r7 = this;
            int r0 = r8.bytesLeft()
            int r1 = r7.frameSize
            int r2 = r7.frameBytesRead
            int r1 = r1 - r2
            int r0 = java.lang.Math.min(r0, r1)
            com.google.android.exoplayer2.extractor.TrackOutput r1 = r7.output
            r1.sampleData(r8, r0)
            int r8 = r7.frameBytesRead
            int r8 = r8 + r0
            r7.frameBytesRead = r8
            int r4 = r7.frameSize
            if (r8 >= r4) goto L1c
            return
        L1c:
            com.google.android.exoplayer2.extractor.TrackOutput r0 = r7.output
            long r1 = r7.timeUs
            r5 = 0
            r6 = 0
            r3 = 1
            r0.sampleMetadata(r1, r3, r4, r5, r6)
            long r0 = r7.timeUs
            long r2 = r7.frameDurationUs
            long r0 = r0 + r2
            r7.timeUs = r0
            r8 = 0
            r7.frameBytesRead = r8
            r7.state = r8
            return
    }

    private void readHeaderRemainder(com.google.android.exoplayer2.util.ParsableByteArray r19) {
            r18 = this;
            r0 = r18
            int r1 = r19.bytesLeft()
            int r2 = r0.frameBytesRead
            r3 = 4
            int r2 = 4 - r2
            int r1 = java.lang.Math.min(r1, r2)
            com.google.android.exoplayer2.util.ParsableByteArray r2 = r0.headerScratch
            byte[] r2 = r2.data
            int r4 = r0.frameBytesRead
            r5 = r19
            r5.readBytes(r2, r4, r1)
            int r2 = r0.frameBytesRead
            int r2 = r2 + r1
            r0.frameBytesRead = r2
            if (r2 >= r3) goto L22
            return
        L22:
            com.google.android.exoplayer2.util.ParsableByteArray r1 = r0.headerScratch
            r2 = 0
            r1.setPosition(r2)
            com.google.android.exoplayer2.util.ParsableByteArray r1 = r0.headerScratch
            int r1 = r1.readInt()
            com.google.android.exoplayer2.extractor.MpegAudioHeader r4 = r0.header
            boolean r1 = com.google.android.exoplayer2.extractor.MpegAudioHeader.populateHeader(r1, r4)
            r4 = 1
            if (r1 != 0) goto L3c
            r0.frameBytesRead = r2
            r0.state = r4
            return
        L3c:
            com.google.android.exoplayer2.extractor.MpegAudioHeader r1 = r0.header
            int r5 = r1.frameSize
            r0.frameSize = r5
            boolean r5 = r0.hasOutputFormat
            if (r5 != 0) goto L70
            int r5 = r1.samplesPerFrame
            long r5 = (long) r5
            r7 = 1000000(0xf4240, double:4.940656E-318)
            long r5 = r5 * r7
            int r13 = r1.sampleRate
            long r7 = (long) r13
            long r5 = r5 / r7
            r0.frameDurationUs = r5
            java.lang.String r7 = r0.formatId
            java.lang.String r8 = r1.mimeType
            int r12 = r1.channels
            r16 = 0
            java.lang.String r1 = r0.language
            r9 = 0
            r10 = -1
            r11 = 4096(0x1000, float:5.74E-42)
            r14 = 0
            r15 = 0
            r17 = r1
            com.google.android.exoplayer2.Format r1 = com.google.android.exoplayer2.Format.createAudioSampleFormat(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            com.google.android.exoplayer2.extractor.TrackOutput r5 = r0.output
            r5.format(r1)
            r0.hasOutputFormat = r4
        L70:
            com.google.android.exoplayer2.util.ParsableByteArray r1 = r0.headerScratch
            r1.setPosition(r2)
            com.google.android.exoplayer2.extractor.TrackOutput r1 = r0.output
            com.google.android.exoplayer2.util.ParsableByteArray r2 = r0.headerScratch
            r1.sampleData(r2, r3)
            r1 = 2
            r0.state = r1
            return
    }

    @Override // com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader
    public void consume(com.google.android.exoplayer2.util.ParsableByteArray r3) {
            r2 = this;
        L0:
            int r0 = r3.bytesLeft()
            if (r0 <= 0) goto L22
            int r0 = r2.state
            if (r0 == 0) goto L1e
            r1 = 1
            if (r0 == r1) goto L1a
            r1 = 2
            if (r0 != r1) goto L14
            r2.readFrameRemainder(r3)
            goto L0
        L14:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            r2.<init>()
            throw r2
        L1a:
            r2.readHeaderRemainder(r3)
            goto L0
        L1e:
            r2.findHeader(r3)
            goto L0
        L22:
            return
    }

    @Override // com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader
    public void createTracks(com.google.android.exoplayer2.extractor.ExtractorOutput r2, com.google.android.exoplayer2.extractor.ts.TsPayloadReader.TrackIdGenerator r3) {
            r1 = this;
            r3.generateNewId()
            java.lang.String r0 = r3.getFormatId()
            r1.formatId = r0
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
            r1.frameBytesRead = r0
            r1.lastByteWasFF = r0
            return
    }
}
