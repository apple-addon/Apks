package com.google.android.exoplayer2.extractor.ogg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class DefaultOggSeeker implements com.google.android.exoplayer2.extractor.ogg.OggSeeker {
    private static final int DEFAULT_OFFSET = 30000;
    private static final int MATCH_BYTE_RANGE = 100000;
    private static final int MATCH_RANGE = 72000;
    private static final int STATE_IDLE = 4;
    private static final int STATE_READ_LAST_PAGE = 1;
    private static final int STATE_SEEK = 2;
    private static final int STATE_SEEK_TO_END = 0;
    private static final int STATE_SKIP = 3;
    private long end;
    private long endGranule;
    private final com.google.android.exoplayer2.extractor.ogg.OggPageHeader pageHeader;
    private final long payloadEndPosition;
    private final long payloadStartPosition;
    private long positionBeforeSeekToEnd;
    private long start;
    private long startGranule;
    private int state;
    private final com.google.android.exoplayer2.extractor.ogg.StreamReader streamReader;
    private long targetGranule;
    private long totalGranules;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.extractor.ogg.DefaultOggSeeker$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class AnonymousClass1 {
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class OggSeekMap implements com.google.android.exoplayer2.extractor.SeekMap {
        final /* synthetic */ com.google.android.exoplayer2.extractor.ogg.DefaultOggSeeker this$0;

        private OggSeekMap(com.google.android.exoplayer2.extractor.ogg.DefaultOggSeeker r1) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                return
        }

        public /* synthetic */ OggSeekMap(com.google.android.exoplayer2.extractor.ogg.DefaultOggSeeker r1, com.google.android.exoplayer2.extractor.ogg.DefaultOggSeeker.AnonymousClass1 r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        @Override // com.google.android.exoplayer2.extractor.SeekMap
        public long getDurationUs() {
                r3 = this;
                com.google.android.exoplayer2.extractor.ogg.DefaultOggSeeker r0 = r3.this$0
                com.google.android.exoplayer2.extractor.ogg.StreamReader r0 = com.google.android.exoplayer2.extractor.ogg.DefaultOggSeeker.access$100(r0)
                com.google.android.exoplayer2.extractor.ogg.DefaultOggSeeker r3 = r3.this$0
                long r1 = com.google.android.exoplayer2.extractor.ogg.DefaultOggSeeker.access$400(r3)
                long r0 = r0.convertGranuleToTime(r1)
                return r0
        }

        @Override // com.google.android.exoplayer2.extractor.SeekMap
        public com.google.android.exoplayer2.extractor.SeekMap.SeekPoints getSeekPoints(long r13) {
                r12 = this;
                com.google.android.exoplayer2.extractor.ogg.DefaultOggSeeker r0 = r12.this$0
                com.google.android.exoplayer2.extractor.ogg.StreamReader r0 = com.google.android.exoplayer2.extractor.ogg.DefaultOggSeeker.access$100(r0)
                long r0 = r0.convertTimeToGranule(r13)
                com.google.android.exoplayer2.extractor.ogg.DefaultOggSeeker r2 = r12.this$0
                long r2 = com.google.android.exoplayer2.extractor.ogg.DefaultOggSeeker.access$200(r2)
                com.google.android.exoplayer2.extractor.ogg.DefaultOggSeeker r4 = r12.this$0
                long r4 = com.google.android.exoplayer2.extractor.ogg.DefaultOggSeeker.access$300(r4)
                com.google.android.exoplayer2.extractor.ogg.DefaultOggSeeker r6 = r12.this$0
                long r6 = com.google.android.exoplayer2.extractor.ogg.DefaultOggSeeker.access$200(r6)
                long r4 = r4 - r6
                long r4 = r4 * r0
                com.google.android.exoplayer2.extractor.ogg.DefaultOggSeeker r0 = r12.this$0
                long r0 = com.google.android.exoplayer2.extractor.ogg.DefaultOggSeeker.access$400(r0)
                long r4 = r4 / r0
                long r4 = r4 + r2
                r0 = 30000(0x7530, double:1.4822E-319)
                long r6 = r4 - r0
                com.google.android.exoplayer2.extractor.ogg.DefaultOggSeeker r0 = r12.this$0
                long r8 = com.google.android.exoplayer2.extractor.ogg.DefaultOggSeeker.access$200(r0)
                com.google.android.exoplayer2.extractor.ogg.DefaultOggSeeker r12 = r12.this$0
                long r0 = com.google.android.exoplayer2.extractor.ogg.DefaultOggSeeker.access$300(r12)
                r2 = 1
                long r10 = r0 - r2
                long r0 = com.google.android.exoplayer2.util.Util.constrainValue(r6, r8, r10)
                com.google.android.exoplayer2.extractor.SeekMap$SeekPoints r12 = new com.google.android.exoplayer2.extractor.SeekMap$SeekPoints
                com.google.android.exoplayer2.extractor.SeekPoint r2 = new com.google.android.exoplayer2.extractor.SeekPoint
                r2.<init>(r13, r0)
                r12.<init>(r2)
                return r12
        }

        @Override // com.google.android.exoplayer2.extractor.SeekMap
        public boolean isSeekable() {
                r0 = this;
                r0 = 1
                return r0
        }
    }

    public DefaultOggSeeker(com.google.android.exoplayer2.extractor.ogg.StreamReader r3, long r4, long r6, long r8, long r10, boolean r12) {
            r2 = this;
            r2.<init>()
            com.google.android.exoplayer2.extractor.ogg.OggPageHeader r0 = new com.google.android.exoplayer2.extractor.ogg.OggPageHeader
            r0.<init>()
            r2.pageHeader = r0
            r0 = 0
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            r1 = 0
            if (r0 < 0) goto L17
            int r0 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r0 <= 0) goto L17
            r0 = 1
            goto L18
        L17:
            r0 = r1
        L18:
            com.google.android.exoplayer2.util.Assertions.checkArgument(r0)
            r2.streamReader = r3
            r2.payloadStartPosition = r4
            r2.payloadEndPosition = r6
            long r6 = r6 - r4
            int r3 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r3 == 0) goto L2c
            if (r12 == 0) goto L29
            goto L2c
        L29:
            r2.state = r1
            return
        L2c:
            r2.totalGranules = r10
            r3 = 4
            r2.state = r3
            return
    }

    public static /* synthetic */ com.google.android.exoplayer2.extractor.ogg.StreamReader access$100(com.google.android.exoplayer2.extractor.ogg.DefaultOggSeeker r0) {
            com.google.android.exoplayer2.extractor.ogg.StreamReader r0 = r0.streamReader
            return r0
    }

    public static /* synthetic */ long access$200(com.google.android.exoplayer2.extractor.ogg.DefaultOggSeeker r2) {
            long r0 = r2.payloadStartPosition
            return r0
    }

    public static /* synthetic */ long access$300(com.google.android.exoplayer2.extractor.ogg.DefaultOggSeeker r2) {
            long r0 = r2.payloadEndPosition
            return r0
    }

    public static /* synthetic */ long access$400(com.google.android.exoplayer2.extractor.ogg.DefaultOggSeeker r2) {
            long r0 = r2.totalGranules
            return r0
    }

    private long getNextSeekPosition(com.google.android.exoplayer2.extractor.ExtractorInput r17) throws java.io.IOException, java.lang.InterruptedException {
            r16 = this;
            r0 = r16
            r1 = r17
            long r2 = r0.start
            long r4 = r0.end
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r3 = -1
            if (r2 != 0) goto Lf
            return r3
        Lf:
            long r5 = r1.getPosition()
            long r7 = r0.end
            boolean r2 = r0.skipToNextPage(r1, r7)
            if (r2 != 0) goto L2a
            long r0 = r0.start
            int r2 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r2 == 0) goto L22
            return r0
        L22:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "No ogg page can be found."
            r0.<init>(r1)
            throw r0
        L2a:
            com.google.android.exoplayer2.extractor.ogg.OggPageHeader r2 = r0.pageHeader
            r7 = 0
            r2.populate(r1, r7)
            r1.resetPeekPosition()
            long r7 = r0.targetGranule
            com.google.android.exoplayer2.extractor.ogg.OggPageHeader r2 = r0.pageHeader
            long r9 = r2.granulePosition
            long r7 = r7 - r9
            int r11 = r2.headerSize
            int r2 = r2.bodySize
            int r11 = r11 + r2
            r12 = 0
            int r2 = (r12 > r7 ? 1 : (r12 == r7 ? 0 : -1))
            if (r2 > 0) goto L4d
            r14 = 72000(0x11940, double:3.55727E-319)
            int r2 = (r7 > r14 ? 1 : (r7 == r14 ? 0 : -1))
            if (r2 >= 0) goto L4d
            return r3
        L4d:
            int r2 = (r7 > r12 ? 1 : (r7 == r12 ? 0 : -1))
            if (r2 >= 0) goto L56
            r0.end = r5
            r0.endGranule = r9
            goto L64
        L56:
            long r3 = r1.getPosition()
            long r5 = (long) r11
            long r3 = r3 + r5
            r0.start = r3
            com.google.android.exoplayer2.extractor.ogg.OggPageHeader r3 = r0.pageHeader
            long r3 = r3.granulePosition
            r0.startGranule = r3
        L64:
            long r3 = r0.end
            long r5 = r0.start
            long r3 = r3 - r5
            r9 = 100000(0x186a0, double:4.94066E-319)
            int r3 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
            if (r3 >= 0) goto L73
            r0.end = r5
            return r5
        L73:
            long r3 = (long) r11
            r5 = 1
            if (r2 > 0) goto L7b
            r9 = 2
            goto L7c
        L7b:
            r9 = r5
        L7c:
            long r3 = r3 * r9
            long r1 = r1.getPosition()
            long r1 = r1 - r3
            long r3 = r0.end
            long r11 = r0.start
            long r9 = r3 - r11
            long r9 = r9 * r7
            long r7 = r0.endGranule
            long r13 = r0.startGranule
            long r7 = r7 - r13
            long r9 = r9 / r7
            long r9 = r9 + r1
            long r13 = r3 - r5
            long r0 = com.google.android.exoplayer2.util.Util.constrainValue(r9, r11, r13)
            return r0
    }

    private boolean skipToNextPage(com.google.android.exoplayer2.extractor.ExtractorInput r6, long r7) throws java.io.IOException, java.lang.InterruptedException {
            r5 = this;
            r0 = 3
            long r7 = r7 + r0
            long r0 = r5.payloadEndPosition
            long r7 = java.lang.Math.min(r7, r0)
            r5 = 2048(0x800, float:2.87E-42)
            byte[] r0 = new byte[r5]
        Ld:
            long r1 = r6.getPosition()
            long r3 = (long) r5
            long r1 = r1 + r3
            int r1 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            r2 = 0
            if (r1 <= 0) goto L23
            long r3 = r6.getPosition()
            long r3 = r7 - r3
            int r5 = (int) r3
            r1 = 4
            if (r5 >= r1) goto L23
            return r2
        L23:
            r6.peekFully(r0, r2, r5, r2)
        L26:
            int r1 = r5 + (-3)
            if (r2 >= r1) goto L4e
            r1 = r0[r2]
            r3 = 79
            if (r1 != r3) goto L4b
            int r1 = r2 + 1
            r1 = r0[r1]
            r3 = 103(0x67, float:1.44E-43)
            if (r1 != r3) goto L4b
            int r1 = r2 + 2
            r1 = r0[r1]
            if (r1 != r3) goto L4b
            int r1 = r2 + 3
            r1 = r0[r1]
            r3 = 83
            if (r1 != r3) goto L4b
            r6.skipFully(r2)
            r5 = 1
            return r5
        L4b:
            int r2 = r2 + 1
            goto L26
        L4e:
            r6.skipFully(r1)
            goto Ld
    }

    private void skipToPageOfTargetGranule(com.google.android.exoplayer2.extractor.ExtractorInput r7) throws java.io.IOException, java.lang.InterruptedException {
            r6 = this;
            com.google.android.exoplayer2.extractor.ogg.OggPageHeader r0 = r6.pageHeader
            r1 = 0
            r0.populate(r7, r1)
        L6:
            com.google.android.exoplayer2.extractor.ogg.OggPageHeader r0 = r6.pageHeader
            long r2 = r0.granulePosition
            long r4 = r6.targetGranule
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 > 0) goto L28
            int r2 = r0.headerSize
            int r0 = r0.bodySize
            int r2 = r2 + r0
            r7.skipFully(r2)
            long r2 = r7.getPosition()
            r6.start = r2
            com.google.android.exoplayer2.extractor.ogg.OggPageHeader r0 = r6.pageHeader
            long r2 = r0.granulePosition
            r6.startGranule = r2
            r0.populate(r7, r1)
            goto L6
        L28:
            r7.resetPeekPosition()
            return
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.OggSeeker
    public /* bridge */ /* synthetic */ com.google.android.exoplayer2.extractor.SeekMap createSeekMap() {
            r0 = this;
            com.google.android.exoplayer2.extractor.ogg.DefaultOggSeeker$OggSeekMap r0 = r0.createSeekMap()
            return r0
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.OggSeeker
    public com.google.android.exoplayer2.extractor.ogg.DefaultOggSeeker.OggSeekMap createSeekMap() {
            r4 = this;
            long r0 = r4.totalGranules
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 0
            if (r0 == 0) goto Lf
            com.google.android.exoplayer2.extractor.ogg.DefaultOggSeeker$OggSeekMap r0 = new com.google.android.exoplayer2.extractor.ogg.DefaultOggSeeker$OggSeekMap
            r0.<init>(r4, r1)
            return r0
        Lf:
            return r1
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.OggSeeker
    public long read(com.google.android.exoplayer2.extractor.ExtractorInput r8) throws java.io.IOException, java.lang.InterruptedException {
            r7 = this;
            int r0 = r7.state
            r1 = 1
            r2 = 4
            if (r0 == 0) goto L30
            if (r0 == r1) goto L43
            r1 = 2
            r3 = -1
            r5 = 3
            if (r0 == r1) goto L19
            if (r0 == r5) goto L24
            if (r0 != r2) goto L13
            return r3
        L13:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            r7.<init>()
            throw r7
        L19:
            long r0 = r7.getNextSeekPosition(r8)
            int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r3 == 0) goto L22
            return r0
        L22:
            r7.state = r5
        L24:
            r7.skipToPageOfTargetGranule(r8)
            r7.state = r2
            long r7 = r7.startGranule
            r0 = 2
            long r7 = r7 + r0
            long r7 = -r7
            return r7
        L30:
            long r3 = r8.getPosition()
            r7.positionBeforeSeekToEnd = r3
            r7.state = r1
            long r0 = r7.payloadEndPosition
            r5 = 65307(0xff1b, double:3.2266E-319)
            long r0 = r0 - r5
            int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r3 <= 0) goto L43
            return r0
        L43:
            long r0 = r7.readGranuleOfLastPage(r8)
            r7.totalGranules = r0
            r7.state = r2
            long r7 = r7.positionBeforeSeekToEnd
            return r7
    }

    public long readGranuleOfLastPage(com.google.android.exoplayer2.extractor.ExtractorInput r5) throws java.io.IOException, java.lang.InterruptedException {
            r4 = this;
            r4.skipToNextPage(r5)
            com.google.android.exoplayer2.extractor.ogg.OggPageHeader r0 = r4.pageHeader
            r0.reset()
        L8:
            com.google.android.exoplayer2.extractor.ogg.OggPageHeader r0 = r4.pageHeader
            int r0 = r0.type
            r1 = 4
            r0 = r0 & r1
            if (r0 == r1) goto L2b
            long r0 = r5.getPosition()
            long r2 = r4.payloadEndPosition
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto L2b
            com.google.android.exoplayer2.extractor.ogg.OggPageHeader r0 = r4.pageHeader
            r1 = 0
            r0.populate(r5, r1)
            com.google.android.exoplayer2.extractor.ogg.OggPageHeader r0 = r4.pageHeader
            int r1 = r0.headerSize
            int r0 = r0.bodySize
            int r1 = r1 + r0
            r5.skipFully(r1)
            goto L8
        L2b:
            com.google.android.exoplayer2.extractor.ogg.OggPageHeader r4 = r4.pageHeader
            long r4 = r4.granulePosition
            return r4
    }

    public void skipToNextPage(com.google.android.exoplayer2.extractor.ExtractorInput r3) throws java.io.IOException, java.lang.InterruptedException {
            r2 = this;
            long r0 = r2.payloadEndPosition
            boolean r2 = r2.skipToNextPage(r3, r0)
            if (r2 == 0) goto L9
            return
        L9:
            java.io.EOFException r2 = new java.io.EOFException
            r2.<init>()
            throw r2
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.OggSeeker
    public void startSeek(long r11) {
            r10 = this;
            long r0 = r10.totalGranules
            r2 = 1
            long r8 = r0 - r2
            r6 = 0
            r4 = r11
            long r11 = com.google.android.exoplayer2.util.Util.constrainValue(r4, r6, r8)
            r10.targetGranule = r11
            r11 = 2
            r10.state = r11
            long r11 = r10.payloadStartPosition
            r10.start = r11
            long r11 = r10.payloadEndPosition
            r10.end = r11
            r11 = 0
            r10.startGranule = r11
            long r11 = r10.totalGranules
            r10.endGranule = r11
            return
    }
}
