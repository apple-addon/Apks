package com.google.android.exoplayer2.extractor.ts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class PsBinarySearchSeeker extends com.google.android.exoplayer2.extractor.BinarySearchSeeker {
    private static final int MINIMUM_SEARCH_RANGE_BYTES = 1000;
    private static final long SEEK_TOLERANCE_US = 100000;
    private static final int TIMESTAMP_SEARCH_BYTES = 20000;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.extractor.ts.PsBinarySearchSeeker$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class AnonymousClass1 {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class PsScrSeeker implements com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSeeker {
        private final com.google.android.exoplayer2.util.ParsableByteArray packetBuffer;
        private final com.google.android.exoplayer2.util.TimestampAdjuster scrTimestampAdjuster;

        private PsScrSeeker(com.google.android.exoplayer2.util.TimestampAdjuster r1) {
                r0 = this;
                r0.<init>()
                r0.scrTimestampAdjuster = r1
                com.google.android.exoplayer2.util.ParsableByteArray r1 = new com.google.android.exoplayer2.util.ParsableByteArray
                r1.<init>()
                r0.packetBuffer = r1
                return
        }

        public /* synthetic */ PsScrSeeker(com.google.android.exoplayer2.util.TimestampAdjuster r1, com.google.android.exoplayer2.extractor.ts.PsBinarySearchSeeker.AnonymousClass1 r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSearchResult searchForScrValueInBuffer(com.google.android.exoplayer2.util.ParsableByteArray r10, long r11, long r13) {
                r9 = this;
                r0 = -1
                r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r3 = r0
                r4 = r1
            L8:
                int r6 = r10.bytesLeft()
                r7 = 4
                if (r6 < r7) goto L68
                byte[] r6 = r10.data
                int r8 = r10.getPosition()
                int r6 = com.google.android.exoplayer2.extractor.ts.PsBinarySearchSeeker.access$100(r6, r8)
                r8 = 442(0x1ba, float:6.2E-43)
                if (r6 == r8) goto L22
                r6 = 1
                r10.skipBytes(r6)
                goto L8
            L22:
                r10.skipBytes(r7)
                long r6 = com.google.android.exoplayer2.extractor.ts.PsDurationReader.readScrValueFromPack(r10)
                int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
                if (r0 == 0) goto L60
                com.google.android.exoplayer2.util.TimestampAdjuster r0 = r9.scrTimestampAdjuster
                long r6 = r0.adjustTsTimestamp(r6)
                int r0 = (r6 > r11 ? 1 : (r6 == r11 ? 0 : -1))
                if (r0 <= 0) goto L47
                int r9 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
                if (r9 != 0) goto L40
                com.google.android.exoplayer2.extractor.BinarySearchSeeker$TimestampSearchResult r9 = com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSearchResult.overestimatedResult(r6, r13)
                return r9
            L40:
                long r9 = (long) r3
                long r13 = r13 + r9
                com.google.android.exoplayer2.extractor.BinarySearchSeeker$TimestampSearchResult r9 = com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSearchResult.targetFoundResult(r13)
                return r9
            L47:
                r3 = 100000(0x186a0, double:4.94066E-319)
                long r3 = r3 + r6
                int r0 = (r3 > r11 ? 1 : (r3 == r11 ? 0 : -1))
                if (r0 <= 0) goto L5a
                int r9 = r10.getPosition()
                long r9 = (long) r9
                long r13 = r13 + r9
                com.google.android.exoplayer2.extractor.BinarySearchSeeker$TimestampSearchResult r9 = com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSearchResult.targetFoundResult(r13)
                return r9
            L5a:
                int r0 = r10.getPosition()
                r3 = r0
                r4 = r6
            L60:
                skipToEndOfCurrentPack(r10)
                int r0 = r10.getPosition()
                goto L8
            L68:
                int r9 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
                if (r9 == 0) goto L73
                long r9 = (long) r0
                long r13 = r13 + r9
                com.google.android.exoplayer2.extractor.BinarySearchSeeker$TimestampSearchResult r9 = com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSearchResult.underestimatedResult(r4, r13)
                return r9
            L73:
                com.google.android.exoplayer2.extractor.BinarySearchSeeker$TimestampSearchResult r9 = com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSearchResult.NO_TIMESTAMP_IN_RANGE_RESULT
                return r9
        }

        private static void skipToEndOfCurrentPack(com.google.android.exoplayer2.util.ParsableByteArray r5) {
                int r0 = r5.limit()
                int r1 = r5.bytesLeft()
                r2 = 10
                if (r1 >= r2) goto L10
                r5.setPosition(r0)
                return
            L10:
                r1 = 9
                r5.skipBytes(r1)
                int r1 = r5.readUnsignedByte()
                r1 = r1 & 7
                int r2 = r5.bytesLeft()
                if (r2 >= r1) goto L25
                r5.setPosition(r0)
                return
            L25:
                r5.skipBytes(r1)
                int r1 = r5.bytesLeft()
                r2 = 4
                if (r1 >= r2) goto L33
                r5.setPosition(r0)
                return
            L33:
                byte[] r1 = r5.data
                int r3 = r5.getPosition()
                int r1 = com.google.android.exoplayer2.extractor.ts.PsBinarySearchSeeker.access$100(r1, r3)
                r3 = 443(0x1bb, float:6.21E-43)
                if (r1 != r3) goto L55
                r5.skipBytes(r2)
                int r1 = r5.readUnsignedShort()
                int r3 = r5.bytesLeft()
                if (r3 >= r1) goto L52
                r5.setPosition(r0)
                return
            L52:
                r5.skipBytes(r1)
            L55:
                int r1 = r5.bytesLeft()
                if (r1 < r2) goto L97
                byte[] r1 = r5.data
                int r3 = r5.getPosition()
                int r1 = com.google.android.exoplayer2.extractor.ts.PsBinarySearchSeeker.access$100(r1, r3)
                r3 = 442(0x1ba, float:6.2E-43)
                if (r1 == r3) goto L97
                r3 = 441(0x1b9, float:6.18E-43)
                if (r1 != r3) goto L6e
                goto L97
            L6e:
                int r1 = r1 >>> 8
                r3 = 1
                if (r1 == r3) goto L74
                goto L97
            L74:
                r5.skipBytes(r2)
                int r1 = r5.bytesLeft()
                r3 = 2
                if (r1 >= r3) goto L82
                r5.setPosition(r0)
                return
            L82:
                int r1 = r5.readUnsignedShort()
                int r3 = r5.limit()
                int r4 = r5.getPosition()
                int r4 = r4 + r1
                int r1 = java.lang.Math.min(r3, r4)
                r5.setPosition(r1)
                goto L55
            L97:
                return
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
                r2 = 20000(0x4e20, double:9.8813E-320)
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
                com.google.android.exoplayer2.extractor.BinarySearchSeeker$TimestampSearchResult r6 = r0.searchForScrValueInBuffer(r1, r2, r4)
                return r6
        }
    }

    public PsBinarySearchSeeker(com.google.android.exoplayer2.util.TimestampAdjuster r17, long r18, long r20) {
            r16 = this;
            com.google.android.exoplayer2.extractor.BinarySearchSeeker$DefaultSeekTimestampConverter r1 = new com.google.android.exoplayer2.extractor.BinarySearchSeeker$DefaultSeekTimestampConverter
            r1.<init>()
            com.google.android.exoplayer2.extractor.ts.PsBinarySearchSeeker$PsScrSeeker r2 = new com.google.android.exoplayer2.extractor.ts.PsBinarySearchSeeker$PsScrSeeker
            r0 = 0
            r3 = r17
            r2.<init>(r3, r0)
            r3 = 1
            long r7 = r18 + r3
            r13 = 188(0xbc, double:9.3E-322)
            r15 = 1000(0x3e8, float:1.401E-42)
            r5 = 0
            r9 = 0
            r0 = r16
            r3 = r18
            r11 = r20
            r0.<init>(r1, r2, r3, r5, r7, r9, r11, r13, r15)
            return
    }

    public static /* synthetic */ int access$100(byte[] r0, int r1) {
            int r0 = peekIntAtPosition(r0, r1)
            return r0
    }

    private static int peekIntAtPosition(byte[] r2, int r3) {
            r0 = r2[r3]
            r0 = r0 & 255(0xff, float:3.57E-43)
            int r0 = r0 << 24
            int r1 = r3 + 1
            r1 = r2[r1]
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 << 16
            r0 = r0 | r1
            int r1 = r3 + 2
            r1 = r2[r1]
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 << 8
            r0 = r0 | r1
            int r3 = r3 + 3
            r2 = r2[r3]
            r2 = r2 & 255(0xff, float:3.57E-43)
            r2 = r2 | r0
            return r2
    }
}
