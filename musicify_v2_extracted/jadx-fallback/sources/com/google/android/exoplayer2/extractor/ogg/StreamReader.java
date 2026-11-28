package com.google.android.exoplayer2.extractor.ogg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
abstract class StreamReader {
    private static final int STATE_END_OF_INPUT = 3;
    private static final int STATE_READ_HEADERS = 0;
    private static final int STATE_READ_PAYLOAD = 2;
    private static final int STATE_SKIP_HEADERS = 1;
    private long currentGranule;
    private com.google.android.exoplayer2.extractor.ExtractorOutput extractorOutput;
    private boolean formatSet;
    private long lengthOfReadPacket;
    private final com.google.android.exoplayer2.extractor.ogg.OggPacket oggPacket;
    private com.google.android.exoplayer2.extractor.ogg.OggSeeker oggSeeker;
    private long payloadStartPosition;
    private int sampleRate;
    private boolean seekMapSet;
    private com.google.android.exoplayer2.extractor.ogg.StreamReader.SetupData setupData;
    private int state;
    private long targetGranule;
    private com.google.android.exoplayer2.extractor.TrackOutput trackOutput;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.extractor.ogg.StreamReader$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class AnonymousClass1 {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class SetupData {
        com.google.android.exoplayer2.Format format;
        com.google.android.exoplayer2.extractor.ogg.OggSeeker oggSeeker;

        public SetupData() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class UnseekableOggSeeker implements com.google.android.exoplayer2.extractor.ogg.OggSeeker {
        private UnseekableOggSeeker() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ UnseekableOggSeeker(com.google.android.exoplayer2.extractor.ogg.StreamReader.AnonymousClass1 r1) {
                r0 = this;
                r0.<init>()
                return
        }

        @Override // com.google.android.exoplayer2.extractor.ogg.OggSeeker
        public com.google.android.exoplayer2.extractor.SeekMap createSeekMap() {
                r2 = this;
                com.google.android.exoplayer2.extractor.SeekMap$Unseekable r2 = new com.google.android.exoplayer2.extractor.SeekMap$Unseekable
                r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r2.<init>(r0)
                return r2
        }

        @Override // com.google.android.exoplayer2.extractor.ogg.OggSeeker
        public long read(com.google.android.exoplayer2.extractor.ExtractorInput r1) {
                r0 = this;
                r0 = -1
                return r0
        }

        @Override // com.google.android.exoplayer2.extractor.ogg.OggSeeker
        public void startSeek(long r1) {
                r0 = this;
                return
        }
    }

    public StreamReader() {
            r1 = this;
            r1.<init>()
            com.google.android.exoplayer2.extractor.ogg.OggPacket r0 = new com.google.android.exoplayer2.extractor.ogg.OggPacket
            r0.<init>()
            r1.oggPacket = r0
            return
    }

    private int readHeaders(com.google.android.exoplayer2.extractor.ExtractorInput r16) throws java.io.IOException, java.lang.InterruptedException {
            r15 = this;
            r0 = 1
            r2 = r0
        L2:
            if (r2 == 0) goto L33
            com.google.android.exoplayer2.extractor.ogg.OggPacket r2 = r15.oggPacket
            r3 = r16
            boolean r2 = r2.populate(r3)
            if (r2 != 0) goto L13
            r0 = 3
            r15.state = r0
            r0 = -1
            return r0
        L13:
            long r4 = r3.getPosition()
            long r6 = r15.payloadStartPosition
            long r4 = r4 - r6
            r15.lengthOfReadPacket = r4
            com.google.android.exoplayer2.extractor.ogg.OggPacket r2 = r15.oggPacket
            com.google.android.exoplayer2.util.ParsableByteArray r2 = r2.getPayload()
            long r4 = r15.payloadStartPosition
            com.google.android.exoplayer2.extractor.ogg.StreamReader$SetupData r6 = r15.setupData
            boolean r2 = r15.readHeaders(r2, r4, r6)
            if (r2 == 0) goto L2
            long r4 = r3.getPosition()
            r15.payloadStartPosition = r4
            goto L2
        L33:
            r3 = r16
            com.google.android.exoplayer2.extractor.ogg.StreamReader$SetupData r2 = r15.setupData
            com.google.android.exoplayer2.Format r2 = r2.format
            int r4 = r2.sampleRate
            r15.sampleRate = r4
            boolean r4 = r15.formatSet
            if (r4 != 0) goto L48
            com.google.android.exoplayer2.extractor.TrackOutput r4 = r15.trackOutput
            r4.format(r2)
            r15.formatSet = r0
        L48:
            com.google.android.exoplayer2.extractor.ogg.StreamReader$SetupData r2 = r15.setupData
            com.google.android.exoplayer2.extractor.ogg.OggSeeker r2 = r2.oggSeeker
            r11 = 0
            r12 = 0
            if (r2 == 0) goto L53
            r15.oggSeeker = r2
            goto L8f
        L53:
            long r4 = r3.getLength()
            r6 = -1
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 != 0) goto L65
            com.google.android.exoplayer2.extractor.ogg.StreamReader$UnseekableOggSeeker r0 = new com.google.android.exoplayer2.extractor.ogg.StreamReader$UnseekableOggSeeker
            r0.<init>(r12)
            r15.oggSeeker = r0
            goto L8f
        L65:
            com.google.android.exoplayer2.extractor.ogg.OggPacket r2 = r15.oggPacket
            com.google.android.exoplayer2.extractor.ogg.OggPageHeader r2 = r2.getPageHeader()
            int r4 = r2.type
            r4 = r4 & 4
            if (r4 == 0) goto L73
            r10 = r0
            goto L74
        L73:
            r10 = r11
        L74:
            com.google.android.exoplayer2.extractor.ogg.DefaultOggSeeker r0 = new com.google.android.exoplayer2.extractor.ogg.DefaultOggSeeker
            long r4 = r15.payloadStartPosition
            long r6 = r3.getLength()
            int r3 = r2.headerSize
            int r8 = r2.bodySize
            int r3 = r3 + r8
            long r8 = (long) r3
            long r2 = r2.granulePosition
            r13 = r8
            r8 = r2
            r2 = r4
            r4 = r6
            r6 = r13
            r1 = r15
            r0.<init>(r1, r2, r4, r6, r8, r10)
            r15.oggSeeker = r0
        L8f:
            r15.setupData = r12
            r0 = 2
            r15.state = r0
            com.google.android.exoplayer2.extractor.ogg.OggPacket r0 = r15.oggPacket
            r0.trimPayload()
            return r11
    }

    private int readPayload(com.google.android.exoplayer2.extractor.ExtractorInput r18, com.google.android.exoplayer2.extractor.PositionHolder r19) throws java.io.IOException, java.lang.InterruptedException {
            r17 = this;
            r0 = r17
            r1 = r18
            com.google.android.exoplayer2.extractor.ogg.OggSeeker r2 = r0.oggSeeker
            long r2 = r2.read(r1)
            r4 = 0
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r7 = 1
            if (r6 < 0) goto L16
            r6 = r19
            r6.position = r2
            return r7
        L16:
            r8 = -1
            int r6 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r6 >= 0) goto L23
            r10 = 2
            long r2 = r2 + r10
            long r2 = -r2
            r0.onSeekEnd(r2)
        L23:
            boolean r2 = r0.seekMapSet
            if (r2 != 0) goto L34
            com.google.android.exoplayer2.extractor.ogg.OggSeeker r2 = r0.oggSeeker
            com.google.android.exoplayer2.extractor.SeekMap r2 = r2.createSeekMap()
            com.google.android.exoplayer2.extractor.ExtractorOutput r3 = r0.extractorOutput
            r3.seekMap(r2)
            r0.seekMapSet = r7
        L34:
            long r2 = r0.lengthOfReadPacket
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 > 0) goto L48
            com.google.android.exoplayer2.extractor.ogg.OggPacket r2 = r0.oggPacket
            boolean r1 = r2.populate(r1)
            if (r1 == 0) goto L43
            goto L48
        L43:
            r1 = 3
            r0.state = r1
            r0 = -1
            return r0
        L48:
            r0.lengthOfReadPacket = r4
            com.google.android.exoplayer2.extractor.ogg.OggPacket r1 = r0.oggPacket
            com.google.android.exoplayer2.util.ParsableByteArray r1 = r1.getPayload()
            long r2 = r0.preparePayload(r1)
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 < 0) goto L7e
            long r4 = r0.currentGranule
            long r6 = r4 + r2
            long r10 = r0.targetGranule
            int r6 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r6 < 0) goto L7e
            long r11 = r0.convertGranuleToTime(r4)
            com.google.android.exoplayer2.extractor.TrackOutput r4 = r0.trackOutput
            int r5 = r1.limit()
            r4.sampleData(r1, r5)
            com.google.android.exoplayer2.extractor.TrackOutput r10 = r0.trackOutput
            int r14 = r1.limit()
            r15 = 0
            r16 = 0
            r13 = 1
            r10.sampleMetadata(r11, r13, r14, r15, r16)
            r0.targetGranule = r8
        L7e:
            long r4 = r0.currentGranule
            long r4 = r4 + r2
            r0.currentGranule = r4
            r0 = 0
            return r0
    }

    public long convertGranuleToTime(long r3) {
            r2 = this;
            r0 = 1000000(0xf4240, double:4.940656E-318)
            long r3 = r3 * r0
            int r2 = r2.sampleRate
            long r0 = (long) r2
            long r3 = r3 / r0
            return r3
    }

    public long convertTimeToGranule(long r3) {
            r2 = this;
            int r2 = r2.sampleRate
            long r0 = (long) r2
            long r0 = r0 * r3
            r2 = 1000000(0xf4240, double:4.940656E-318)
            long r0 = r0 / r2
            return r0
    }

    public void init(com.google.android.exoplayer2.extractor.ExtractorOutput r1, com.google.android.exoplayer2.extractor.TrackOutput r2) {
            r0 = this;
            r0.extractorOutput = r1
            r0.trackOutput = r2
            r1 = 1
            r0.reset(r1)
            return
    }

    public void onSeekEnd(long r1) {
            r0 = this;
            r0.currentGranule = r1
            return
    }

    public abstract long preparePayload(com.google.android.exoplayer2.util.ParsableByteArray r1);

    public final int read(com.google.android.exoplayer2.extractor.ExtractorInput r4, com.google.android.exoplayer2.extractor.PositionHolder r5) throws java.io.IOException, java.lang.InterruptedException {
            r3 = this;
            int r0 = r3.state
            if (r0 == 0) goto L1f
            r1 = 1
            r2 = 2
            if (r0 == r1) goto L15
            if (r0 != r2) goto Lf
            int r3 = r3.readPayload(r4, r5)
            return r3
        Lf:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            r3.<init>()
            throw r3
        L15:
            long r0 = r3.payloadStartPosition
            int r5 = (int) r0
            r4.skipFully(r5)
            r3.state = r2
            r3 = 0
            return r3
        L1f:
            int r3 = r3.readHeaders(r4)
            return r3
    }

    public abstract boolean readHeaders(com.google.android.exoplayer2.util.ParsableByteArray r1, long r2, com.google.android.exoplayer2.extractor.ogg.StreamReader.SetupData r4) throws java.io.IOException, java.lang.InterruptedException;

    public void reset(boolean r5) {
            r4 = this;
            r0 = 0
            if (r5 == 0) goto L11
            com.google.android.exoplayer2.extractor.ogg.StreamReader$SetupData r5 = new com.google.android.exoplayer2.extractor.ogg.StreamReader$SetupData
            r5.<init>()
            r4.setupData = r5
            r4.payloadStartPosition = r0
            r5 = 0
            r4.state = r5
            goto L14
        L11:
            r5 = 1
            r4.state = r5
        L14:
            r2 = -1
            r4.targetGranule = r2
            r4.currentGranule = r0
            return
    }

    public final void seek(long r3, long r5) {
            r2 = this;
            com.google.android.exoplayer2.extractor.ogg.OggPacket r0 = r2.oggPacket
            r0.reset()
            r0 = 0
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 != 0) goto L13
            boolean r3 = r2.seekMapSet
            r3 = r3 ^ 1
            r2.reset(r3)
            return
        L13:
            int r3 = r2.state
            if (r3 == 0) goto L25
            long r3 = r2.convertTimeToGranule(r5)
            r2.targetGranule = r3
            com.google.android.exoplayer2.extractor.ogg.OggSeeker r5 = r2.oggSeeker
            r5.startSeek(r3)
            r3 = 2
            r2.state = r3
        L25:
            return
    }
}
