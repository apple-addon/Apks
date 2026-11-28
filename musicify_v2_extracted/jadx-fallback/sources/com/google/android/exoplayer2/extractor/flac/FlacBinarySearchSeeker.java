package com.google.android.exoplayer2.extractor.flac;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class FlacBinarySearchSeeker extends com.google.android.exoplayer2.extractor.BinarySearchSeeker {

    /* JADX INFO: renamed from: com.google.android.exoplayer2.extractor.flac.FlacBinarySearchSeeker$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class AnonymousClass1 {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class FlacTimestampSeeker implements com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSeeker {
        private final com.google.android.exoplayer2.util.FlacStreamMetadata flacStreamMetadata;
        private final int frameStartMarker;
        private final com.google.android.exoplayer2.extractor.FlacFrameReader.SampleNumberHolder sampleNumberHolder;

        private FlacTimestampSeeker(com.google.android.exoplayer2.util.FlacStreamMetadata r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.flacStreamMetadata = r1
                r0.frameStartMarker = r2
                com.google.android.exoplayer2.extractor.FlacFrameReader$SampleNumberHolder r1 = new com.google.android.exoplayer2.extractor.FlacFrameReader$SampleNumberHolder
                r1.<init>()
                r0.sampleNumberHolder = r1
                return
        }

        public /* synthetic */ FlacTimestampSeeker(com.google.android.exoplayer2.util.FlacStreamMetadata r1, int r2, com.google.android.exoplayer2.extractor.flac.FlacBinarySearchSeeker.AnonymousClass1 r3) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        private long findNextFrame(com.google.android.exoplayer2.extractor.ExtractorInput r7) throws java.io.IOException, java.lang.InterruptedException {
                r6 = this;
            L0:
                long r0 = r7.getPeekPosition()
                long r2 = r7.getLength()
                r4 = 6
                long r2 = r2 - r4
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 >= 0) goto L20
                com.google.android.exoplayer2.util.FlacStreamMetadata r0 = r6.flacStreamMetadata
                int r1 = r6.frameStartMarker
                com.google.android.exoplayer2.extractor.FlacFrameReader$SampleNumberHolder r2 = r6.sampleNumberHolder
                boolean r0 = com.google.android.exoplayer2.extractor.FlacFrameReader.checkFrameHeaderFromPeek(r7, r0, r1, r2)
                if (r0 != 0) goto L20
                r0 = 1
                r7.advancePeekPosition(r0)
                goto L0
            L20:
                long r0 = r7.getPeekPosition()
                long r2 = r7.getLength()
                long r2 = r2 - r4
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 < 0) goto L3f
                long r0 = r7.getLength()
                long r2 = r7.getPeekPosition()
                long r0 = r0 - r2
                int r0 = (int) r0
                r7.advancePeekPosition(r0)
                com.google.android.exoplayer2.util.FlacStreamMetadata r6 = r6.flacStreamMetadata
                long r6 = r6.totalSamples
                return r6
            L3f:
                com.google.android.exoplayer2.extractor.FlacFrameReader$SampleNumberHolder r6 = r6.sampleNumberHolder
                long r6 = r6.sampleNumber
                return r6
        }

        @Override // com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSeeker
        public com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSearchResult searchForTimestamp(com.google.android.exoplayer2.extractor.ExtractorInput r10, long r11) throws java.io.IOException, java.lang.InterruptedException {
                r9 = this;
                long r0 = r10.getPosition()
                long r2 = r9.findNextFrame(r10)
                long r4 = r10.getPeekPosition()
                com.google.android.exoplayer2.util.FlacStreamMetadata r6 = r9.flacStreamMetadata
                int r6 = r6.minFrameSize
                r7 = 6
                int r6 = java.lang.Math.max(r7, r6)
                r10.advancePeekPosition(r6)
                long r6 = r9.findNextFrame(r10)
                long r9 = r10.getPeekPosition()
                int r8 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
                if (r8 > 0) goto L2d
                int r8 = (r6 > r11 ? 1 : (r6 == r11 ? 0 : -1))
                if (r8 <= 0) goto L2d
                com.google.android.exoplayer2.extractor.BinarySearchSeeker$TimestampSearchResult r9 = com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSearchResult.targetFoundResult(r4)
                return r9
            L2d:
                int r11 = (r6 > r11 ? 1 : (r6 == r11 ? 0 : -1))
                if (r11 > 0) goto L36
                com.google.android.exoplayer2.extractor.BinarySearchSeeker$TimestampSearchResult r9 = com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSearchResult.underestimatedResult(r6, r9)
                return r9
            L36:
                com.google.android.exoplayer2.extractor.BinarySearchSeeker$TimestampSearchResult r9 = com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSearchResult.overestimatedResult(r2, r0)
                return r9
        }
    }

    public FlacBinarySearchSeeker(com.google.android.exoplayer2.util.FlacStreamMetadata r17, int r18, long r19, long r21) {
            r16 = this;
            r0 = r17
            java.util.Objects.requireNonNull(r0)
            A6.k r1 = new A6.k
            r1.<init>(r0)
            com.google.android.exoplayer2.extractor.flac.FlacBinarySearchSeeker$FlacTimestampSeeker r2 = new com.google.android.exoplayer2.extractor.flac.FlacBinarySearchSeeker$FlacTimestampSeeker
            r3 = 0
            r4 = r18
            r2.<init>(r0, r4, r3)
            long r3 = r0.getDurationUs()
            long r7 = r0.totalSamples
            long r13 = r0.getApproxBytesPerFrame()
            r5 = 6
            int r0 = r0.minFrameSize
            int r15 = java.lang.Math.max(r5, r0)
            r5 = 0
            r0 = r16
            r9 = r19
            r11 = r21
            r0.<init>(r1, r2, r3, r5, r7, r9, r11, r13, r15)
            return
    }
}
