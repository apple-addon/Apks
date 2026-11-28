package com.google.android.exoplayer2.extractor.ts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class TsBinarySearchSeeker extends com.google.android.exoplayer2.extractor.BinarySearchSeeker {
    private static final int MINIMUM_SEARCH_RANGE_BYTES = 940;
    private static final long SEEK_TOLERANCE_US = 100000;
    private static final int TIMESTAMP_SEARCH_BYTES = 112800;

    /* JADX INFO: compiled from: MusicApp */
    public static final class TsPcrSeeker implements com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSeeker {
        private final com.google.android.exoplayer2.util.ParsableByteArray packetBuffer;
        private final int pcrPid;
        private final com.google.android.exoplayer2.util.TimestampAdjuster pcrTimestampAdjuster;

        public TsPcrSeeker(int r1, com.google.android.exoplayer2.util.TimestampAdjuster r2) {
                r0 = this;
                r0.<init>()
                r0.pcrPid = r1
                r0.pcrTimestampAdjuster = r2
                com.google.android.exoplayer2.util.ParsableByteArray r1 = new com.google.android.exoplayer2.util.ParsableByteArray
                r1.<init>()
                r0.packetBuffer = r1
                return
        }

        private com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSearchResult searchForPcrValueInBuffer(com.google.android.exoplayer2.util.ParsableByteArray r17, long r18, long r20) {
                r16 = this;
                r0 = r16
                r1 = r17
                r2 = r20
                int r4 = r1.limit()
                r5 = -1
                r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r9 = r5
                r11 = r7
            L13:
                int r13 = r1.bytesLeft()
                r14 = 188(0xbc, float:2.63E-43)
                if (r13 < r14) goto L64
                byte[] r13 = r1.data
                int r14 = r1.getPosition()
                int r13 = com.google.android.exoplayer2.extractor.ts.TsUtil.findSyncBytePosition(r13, r14, r4)
                int r14 = r13 + 188
                if (r14 <= r4) goto L2a
                goto L64
            L2a:
                int r5 = r0.pcrPid
                long r5 = com.google.android.exoplayer2.extractor.ts.TsUtil.readPcrFromPacket(r1, r13, r5)
                int r15 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                if (r15 == 0) goto L5f
                com.google.android.exoplayer2.util.TimestampAdjuster r15 = r0.pcrTimestampAdjuster
                long r5 = r15.adjustTsTimestamp(r5)
                int r15 = (r5 > r18 ? 1 : (r5 == r18 ? 0 : -1))
                if (r15 <= 0) goto L4e
                int r0 = (r11 > r7 ? 1 : (r11 == r7 ? 0 : -1))
                if (r0 != 0) goto L47
                com.google.android.exoplayer2.extractor.BinarySearchSeeker$TimestampSearchResult r0 = com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSearchResult.overestimatedResult(r5, r2)
                return r0
            L47:
                long r0 = r2 + r9
                com.google.android.exoplayer2.extractor.BinarySearchSeeker$TimestampSearchResult r0 = com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSearchResult.targetFoundResult(r0)
                return r0
            L4e:
                r9 = 100000(0x186a0, double:4.94066E-319)
                long r9 = r9 + r5
                int r9 = (r9 > r18 ? 1 : (r9 == r18 ? 0 : -1))
                if (r9 <= 0) goto L5d
                long r0 = (long) r13
                long r0 = r0 + r2
                com.google.android.exoplayer2.extractor.BinarySearchSeeker$TimestampSearchResult r0 = com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSearchResult.targetFoundResult(r0)
                return r0
            L5d:
                long r9 = (long) r13
                r11 = r5
            L5f:
                r1.setPosition(r14)
                long r5 = (long) r14
                goto L13
            L64:
                int r0 = (r11 > r7 ? 1 : (r11 == r7 ? 0 : -1))
                if (r0 == 0) goto L6f
                long r0 = r2 + r5
                com.google.android.exoplayer2.extractor.BinarySearchSeeker$TimestampSearchResult r0 = com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSearchResult.underestimatedResult(r11, r0)
                return r0
            L6f:
                com.google.android.exoplayer2.extractor.BinarySearchSeeker$TimestampSearchResult r0 = com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSearchResult.NO_TIMESTAMP_IN_RANGE_RESULT
                return r0
        }

        @Override // com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSeeker
        public void onSeekFinished() {
                r1 = this;
                com.google.android.exoplayer2.util.ParsableByteArray r1 = r1.packetBuffer
                byte[] r0 = com.google.android.exoplayer2.util.Util.EMPTY_BYTE_ARRAY
                r1.reset(r0)
                return
        }

        @Override // com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSeeker
        public com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSearchResult searchForTimestamp(com.google.android.exoplayer2.extractor.ExtractorInput r7, long r8) throws java.io.IOException, java.lang.InterruptedException {
                r6 = this;
                long r4 = r7.getPosition()
                long r0 = r7.getLength()
                long r0 = r0 - r4
                r2 = 112800(0x1b8a0, double:5.57306E-319)
                long r0 = java.lang.Math.min(r2, r0)
                int r0 = (int) r0
                com.google.android.exoplayer2.util.ParsableByteArray r1 = r6.packetBuffer
                r1.reset(r0)
                com.google.android.exoplayer2.util.ParsableByteArray r1 = r6.packetBuffer
                byte[] r1 = r1.data
                r2 = 0
                r7.peekFully(r1, r2, r0)
                com.google.android.exoplayer2.util.ParsableByteArray r1 = r6.packetBuffer
                r0 = r6
                r2 = r8
                com.google.android.exoplayer2.extractor.BinarySearchSeeker$TimestampSearchResult r6 = r0.searchForPcrValueInBuffer(r1, r2, r4)
                return r6
        }
    }

    public TsBinarySearchSeeker(com.google.android.exoplayer2.util.TimestampAdjuster r17, long r18, long r20, int r22) {
            r16 = this;
            com.google.android.exoplayer2.extractor.BinarySearchSeeker$DefaultSeekTimestampConverter r1 = new com.google.android.exoplayer2.extractor.BinarySearchSeeker$DefaultSeekTimestampConverter
            r1.<init>()
            com.google.android.exoplayer2.extractor.ts.TsBinarySearchSeeker$TsPcrSeeker r2 = new com.google.android.exoplayer2.extractor.ts.TsBinarySearchSeeker$TsPcrSeeker
            r0 = r17
            r3 = r22
            r2.<init>(r3, r0)
            r3 = 1
            long r7 = r18 + r3
            r13 = 188(0xbc, double:9.3E-322)
            r15 = 940(0x3ac, float:1.317E-42)
            r5 = 0
            r9 = 0
            r0 = r16
            r3 = r18
            r11 = r20
            r0.<init>(r1, r2, r3, r5, r7, r9, r11, r13, r15)
            return
    }
}
