package com.google.android.exoplayer2.extractor;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class BinarySearchSeeker {
    private static final long MAX_SKIP_BYTES = 262144;
    private final int minimumSearchRange;
    protected final com.google.android.exoplayer2.extractor.BinarySearchSeeker.BinarySearchSeekMap seekMap;
    protected com.google.android.exoplayer2.extractor.BinarySearchSeeker.SeekOperationParams seekOperationParams;
    protected final com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSeeker timestampSeeker;

    /* JADX INFO: compiled from: MusicApp */
    public static class BinarySearchSeekMap implements com.google.android.exoplayer2.extractor.SeekMap {
        private final long approxBytesPerFrame;
        private final long ceilingBytePosition;
        private final long ceilingTimePosition;
        private final long durationUs;
        private final long floorBytePosition;
        private final long floorTimePosition;
        private final com.google.android.exoplayer2.extractor.BinarySearchSeeker.SeekTimestampConverter seekTimestampConverter;

        public BinarySearchSeekMap(com.google.android.exoplayer2.extractor.BinarySearchSeeker.SeekTimestampConverter r1, long r2, long r4, long r6, long r8, long r10, long r12) {
                r0 = this;
                r0.<init>()
                r0.seekTimestampConverter = r1
                r0.durationUs = r2
                r0.floorTimePosition = r4
                r0.ceilingTimePosition = r6
                r0.floorBytePosition = r8
                r0.ceilingBytePosition = r10
                r0.approxBytesPerFrame = r12
                return
        }

        public static /* synthetic */ long access$1000(com.google.android.exoplayer2.extractor.BinarySearchSeeker.BinarySearchSeekMap r2) {
                long r0 = r2.floorTimePosition
                return r0
        }

        public static /* synthetic */ long access$1100(com.google.android.exoplayer2.extractor.BinarySearchSeeker.BinarySearchSeekMap r2) {
                long r0 = r2.ceilingTimePosition
                return r0
        }

        public static /* synthetic */ long access$1200(com.google.android.exoplayer2.extractor.BinarySearchSeeker.BinarySearchSeekMap r2) {
                long r0 = r2.floorBytePosition
                return r0
        }

        public static /* synthetic */ long access$1300(com.google.android.exoplayer2.extractor.BinarySearchSeeker.BinarySearchSeekMap r2) {
                long r0 = r2.ceilingBytePosition
                return r0
        }

        public static /* synthetic */ long access$1400(com.google.android.exoplayer2.extractor.BinarySearchSeeker.BinarySearchSeekMap r2) {
                long r0 = r2.approxBytesPerFrame
                return r0
        }

        @Override // com.google.android.exoplayer2.extractor.SeekMap
        public long getDurationUs() {
                r2 = this;
                long r0 = r2.durationUs
                return r0
        }

        @Override // com.google.android.exoplayer2.extractor.SeekMap
        public com.google.android.exoplayer2.extractor.SeekMap.SeekPoints getSeekPoints(long r14) {
                r13 = this;
                com.google.android.exoplayer2.extractor.BinarySearchSeeker$SeekTimestampConverter r0 = r13.seekTimestampConverter
                long r1 = r0.timeUsToTargetTime(r14)
                long r3 = r13.floorTimePosition
                long r5 = r13.ceilingTimePosition
                long r7 = r13.floorBytePosition
                long r9 = r13.ceilingBytePosition
                long r11 = r13.approxBytesPerFrame
                long r0 = com.google.android.exoplayer2.extractor.BinarySearchSeeker.SeekOperationParams.calculateNextSearchBytePosition(r1, r3, r5, r7, r9, r11)
                com.google.android.exoplayer2.extractor.SeekMap$SeekPoints r13 = new com.google.android.exoplayer2.extractor.SeekMap$SeekPoints
                com.google.android.exoplayer2.extractor.SeekPoint r2 = new com.google.android.exoplayer2.extractor.SeekPoint
                r2.<init>(r14, r0)
                r13.<init>(r2)
                return r13
        }

        @Override // com.google.android.exoplayer2.extractor.SeekMap
        public boolean isSeekable() {
                r0 = this;
                r0 = 1
                return r0
        }

        public long timeUsToTargetTime(long r1) {
                r0 = this;
                com.google.android.exoplayer2.extractor.BinarySearchSeeker$SeekTimestampConverter r0 = r0.seekTimestampConverter
                long r0 = r0.timeUsToTargetTime(r1)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class DefaultSeekTimestampConverter implements com.google.android.exoplayer2.extractor.BinarySearchSeeker.SeekTimestampConverter {
        public DefaultSeekTimestampConverter() {
                r0 = this;
                r0.<init>()
                return
        }

        @Override // com.google.android.exoplayer2.extractor.BinarySearchSeeker.SeekTimestampConverter
        public long timeUsToTargetTime(long r1) {
                r0 = this;
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class SeekOperationParams {
        private final long approxBytesPerFrame;
        private long ceilingBytePosition;
        private long ceilingTimePosition;
        private long floorBytePosition;
        private long floorTimePosition;
        private long nextSearchBytePosition;
        private final long seekTimeUs;
        private final long targetTimePosition;

        public SeekOperationParams(long r1, long r3, long r5, long r7, long r9, long r11, long r13) {
                r0 = this;
                r0.<init>()
                r0.seekTimeUs = r1
                r0.targetTimePosition = r3
                r0.floorTimePosition = r5
                r0.ceilingTimePosition = r7
                r0.floorBytePosition = r9
                r0.ceilingBytePosition = r11
                r0.approxBytesPerFrame = r13
                long r1 = calculateNextSearchBytePosition(r3, r5, r7, r9, r11, r13)
                r0.nextSearchBytePosition = r1
                return
        }

        public static /* synthetic */ long access$000(com.google.android.exoplayer2.extractor.BinarySearchSeeker.SeekOperationParams r2) {
                long r0 = r2.getSeekTimeUs()
                return r0
        }

        public static /* synthetic */ long access$100(com.google.android.exoplayer2.extractor.BinarySearchSeeker.SeekOperationParams r2) {
                long r0 = r2.getFloorBytePosition()
                return r0
        }

        public static /* synthetic */ long access$200(com.google.android.exoplayer2.extractor.BinarySearchSeeker.SeekOperationParams r2) {
                long r0 = r2.getCeilingBytePosition()
                return r0
        }

        public static /* synthetic */ long access$300(com.google.android.exoplayer2.extractor.BinarySearchSeeker.SeekOperationParams r2) {
                long r0 = r2.getNextSearchBytePosition()
                return r0
        }

        public static /* synthetic */ long access$400(com.google.android.exoplayer2.extractor.BinarySearchSeeker.SeekOperationParams r2) {
                long r0 = r2.getTargetTimePosition()
                return r0
        }

        public static /* synthetic */ void access$800(com.google.android.exoplayer2.extractor.BinarySearchSeeker.SeekOperationParams r0, long r1, long r3) {
                r0.updateSeekCeiling(r1, r3)
                return
        }

        public static /* synthetic */ void access$900(com.google.android.exoplayer2.extractor.BinarySearchSeeker.SeekOperationParams r0, long r1, long r3) {
                r0.updateSeekFloor(r1, r3)
                return
        }

        public static long calculateNextSearchBytePosition(long r4, long r6, long r8, long r10, long r12, long r14) {
                r0 = 1
                long r2 = r10 + r0
                int r2 = (r2 > r12 ? 1 : (r2 == r12 ? 0 : -1))
                if (r2 >= 0) goto L27
                long r2 = r6 + r0
                int r2 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
                if (r2 < 0) goto Lf
                goto L27
            Lf:
                long r4 = r4 - r6
                long r2 = r12 - r10
                float r2 = (float) r2
                long r8 = r8 - r6
                float r6 = (float) r8
                float r2 = r2 / r6
                float r4 = (float) r4
                float r4 = r4 * r2
                long r4 = (long) r4
                r6 = 20
                long r6 = r4 / r6
                long r4 = r4 + r10
                long r4 = r4 - r14
                long r8 = r4 - r6
                long r12 = r12 - r0
                long r4 = com.google.android.exoplayer2.util.Util.constrainValue(r8, r10, r12)
                return r4
            L27:
                return r10
        }

        private long getCeilingBytePosition() {
                r2 = this;
                long r0 = r2.ceilingBytePosition
                return r0
        }

        private long getFloorBytePosition() {
                r2 = this;
                long r0 = r2.floorBytePosition
                return r0
        }

        private long getNextSearchBytePosition() {
                r2 = this;
                long r0 = r2.nextSearchBytePosition
                return r0
        }

        private long getSeekTimeUs() {
                r2 = this;
                long r0 = r2.seekTimeUs
                return r0
        }

        private long getTargetTimePosition() {
                r2 = this;
                long r0 = r2.targetTimePosition
                return r0
        }

        private void updateNextSearchBytePosition() {
                r12 = this;
                long r0 = r12.targetTimePosition
                long r2 = r12.floorTimePosition
                long r4 = r12.ceilingTimePosition
                long r6 = r12.floorBytePosition
                long r8 = r12.ceilingBytePosition
                long r10 = r12.approxBytesPerFrame
                long r0 = calculateNextSearchBytePosition(r0, r2, r4, r6, r8, r10)
                r12.nextSearchBytePosition = r0
                return
        }

        private void updateSeekCeiling(long r1, long r3) {
                r0 = this;
                r0.ceilingTimePosition = r1
                r0.ceilingBytePosition = r3
                r0.updateNextSearchBytePosition()
                return
        }

        private void updateSeekFloor(long r1, long r3) {
                r0 = this;
                r0.floorTimePosition = r1
                r0.floorBytePosition = r3
                r0.updateNextSearchBytePosition()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface SeekTimestampConverter {
        long timeUsToTargetTime(long r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class TimestampSearchResult {
        public static final com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSearchResult NO_TIMESTAMP_IN_RANGE_RESULT = null;
        public static final int TYPE_NO_TIMESTAMP = -3;
        public static final int TYPE_POSITION_OVERESTIMATED = -1;
        public static final int TYPE_POSITION_UNDERESTIMATED = -2;
        public static final int TYPE_TARGET_TIMESTAMP_FOUND = 0;
        private final long bytePositionToUpdate;
        private final long timestampToUpdate;
        private final int type;

        static {
                com.google.android.exoplayer2.extractor.BinarySearchSeeker$TimestampSearchResult r0 = new com.google.android.exoplayer2.extractor.BinarySearchSeeker$TimestampSearchResult
                r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r4 = -1
                r1 = -3
                r0.<init>(r1, r2, r4)
                com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSearchResult.NO_TIMESTAMP_IN_RANGE_RESULT = r0
                return
        }

        private TimestampSearchResult(int r1, long r2, long r4) {
                r0 = this;
                r0.<init>()
                r0.type = r1
                r0.timestampToUpdate = r2
                r0.bytePositionToUpdate = r4
                return
        }

        public static /* synthetic */ int access$500(com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSearchResult r0) {
                int r0 = r0.type
                return r0
        }

        public static /* synthetic */ long access$600(com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSearchResult r2) {
                long r0 = r2.timestampToUpdate
                return r0
        }

        public static /* synthetic */ long access$700(com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSearchResult r2) {
                long r0 = r2.bytePositionToUpdate
                return r0
        }

        public static com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSearchResult overestimatedResult(long r6, long r8) {
                com.google.android.exoplayer2.extractor.BinarySearchSeeker$TimestampSearchResult r0 = new com.google.android.exoplayer2.extractor.BinarySearchSeeker$TimestampSearchResult
                r1 = -1
                r2 = r6
                r4 = r8
                r0.<init>(r1, r2, r4)
                return r0
        }

        public static com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSearchResult targetFoundResult(long r6) {
                com.google.android.exoplayer2.extractor.BinarySearchSeeker$TimestampSearchResult r0 = new com.google.android.exoplayer2.extractor.BinarySearchSeeker$TimestampSearchResult
                r1 = 0
                r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r4 = r6
                r0.<init>(r1, r2, r4)
                return r0
        }

        public static com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSearchResult underestimatedResult(long r6, long r8) {
                com.google.android.exoplayer2.extractor.BinarySearchSeeker$TimestampSearchResult r0 = new com.google.android.exoplayer2.extractor.BinarySearchSeeker$TimestampSearchResult
                r1 = -2
                r2 = r6
                r4 = r8
                r0.<init>(r1, r2, r4)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface TimestampSeeker {
        default void onSeekFinished() {
                r0 = this;
                return
        }

        com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSearchResult searchForTimestamp(com.google.android.exoplayer2.extractor.ExtractorInput r1, long r2) throws java.io.IOException, java.lang.InterruptedException;
    }

    public BinarySearchSeeker(com.google.android.exoplayer2.extractor.BinarySearchSeeker.SeekTimestampConverter r15, com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSeeker r16, long r17, long r19, long r21, long r23, long r25, long r27, int r29) {
            r14 = this;
            r14.<init>()
            r0 = r16
            r14.timestampSeeker = r0
            r0 = r29
            r14.minimumSearchRange = r0
            com.google.android.exoplayer2.extractor.BinarySearchSeeker$BinarySearchSeekMap r0 = new com.google.android.exoplayer2.extractor.BinarySearchSeeker$BinarySearchSeekMap
            r1 = r15
            r2 = r17
            r4 = r19
            r6 = r21
            r8 = r23
            r10 = r25
            r12 = r27
            r0.<init>(r1, r2, r4, r6, r8, r10, r12)
            r14.seekMap = r0
            return
    }

    public com.google.android.exoplayer2.extractor.BinarySearchSeeker.SeekOperationParams createSeekParamsForTargetTimeUs(long r18) {
            r17 = this;
            r0 = r17
            com.google.android.exoplayer2.extractor.BinarySearchSeeker$SeekOperationParams r1 = new com.google.android.exoplayer2.extractor.BinarySearchSeeker$SeekOperationParams
            com.google.android.exoplayer2.extractor.BinarySearchSeeker$BinarySearchSeekMap r2 = r0.seekMap
            r3 = r18
            long r5 = r2.timeUsToTargetTime(r3)
            com.google.android.exoplayer2.extractor.BinarySearchSeeker$BinarySearchSeekMap r2 = r0.seekMap
            long r7 = com.google.android.exoplayer2.extractor.BinarySearchSeeker.BinarySearchSeekMap.access$1000(r2)
            com.google.android.exoplayer2.extractor.BinarySearchSeeker$BinarySearchSeekMap r2 = r0.seekMap
            long r9 = com.google.android.exoplayer2.extractor.BinarySearchSeeker.BinarySearchSeekMap.access$1100(r2)
            com.google.android.exoplayer2.extractor.BinarySearchSeeker$BinarySearchSeekMap r2 = r0.seekMap
            long r11 = com.google.android.exoplayer2.extractor.BinarySearchSeeker.BinarySearchSeekMap.access$1200(r2)
            com.google.android.exoplayer2.extractor.BinarySearchSeeker$BinarySearchSeekMap r2 = r0.seekMap
            long r13 = com.google.android.exoplayer2.extractor.BinarySearchSeeker.BinarySearchSeekMap.access$1300(r2)
            com.google.android.exoplayer2.extractor.BinarySearchSeeker$BinarySearchSeekMap r0 = r0.seekMap
            long r15 = com.google.android.exoplayer2.extractor.BinarySearchSeeker.BinarySearchSeekMap.access$1400(r0)
            r0 = r1
            r1 = r3
            r3 = r5
            r5 = r7
            r7 = r9
            r9 = r11
            r11 = r13
            r13 = r15
            r0.<init>(r1, r3, r5, r7, r9, r11, r13)
            return r0
    }

    public final com.google.android.exoplayer2.extractor.SeekMap getSeekMap() {
            r0 = this;
            com.google.android.exoplayer2.extractor.BinarySearchSeeker$BinarySearchSeekMap r0 = r0.seekMap
            return r0
    }

    public int handlePendingSeek(com.google.android.exoplayer2.extractor.ExtractorInput r11, com.google.android.exoplayer2.extractor.PositionHolder r12) throws java.lang.InterruptedException, java.io.IOException {
            r10 = this;
            com.google.android.exoplayer2.extractor.BinarySearchSeeker$TimestampSeeker r0 = r10.timestampSeeker
            java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
            com.google.android.exoplayer2.extractor.BinarySearchSeeker$TimestampSeeker r0 = (com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSeeker) r0
        L8:
            com.google.android.exoplayer2.extractor.BinarySearchSeeker$SeekOperationParams r1 = r10.seekOperationParams
            java.lang.Object r1 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r1)
            com.google.android.exoplayer2.extractor.BinarySearchSeeker$SeekOperationParams r1 = (com.google.android.exoplayer2.extractor.BinarySearchSeeker.SeekOperationParams) r1
            long r2 = com.google.android.exoplayer2.extractor.BinarySearchSeeker.SeekOperationParams.access$100(r1)
            long r4 = com.google.android.exoplayer2.extractor.BinarySearchSeeker.SeekOperationParams.access$200(r1)
            long r6 = com.google.android.exoplayer2.extractor.BinarySearchSeeker.SeekOperationParams.access$300(r1)
            long r4 = r4 - r2
            int r8 = r10.minimumSearchRange
            long r8 = (long) r8
            int r4 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            r5 = 0
            if (r4 > 0) goto L2d
            r10.markSeekOperationFinished(r5, r2)
            int r10 = r10.seekToPosition(r11, r2, r12)
            return r10
        L2d:
            boolean r2 = r10.skipInputUntilPosition(r11, r6)
            if (r2 != 0) goto L38
            int r10 = r10.seekToPosition(r11, r6, r12)
            return r10
        L38:
            r11.resetPeekPosition()
            long r2 = com.google.android.exoplayer2.extractor.BinarySearchSeeker.SeekOperationParams.access$400(r1)
            com.google.android.exoplayer2.extractor.BinarySearchSeeker$TimestampSearchResult r2 = r0.searchForTimestamp(r11, r2)
            int r3 = com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSearchResult.access$500(r2)
            r4 = -3
            if (r3 == r4) goto L8b
            r4 = -2
            if (r3 == r4) goto L7e
            r4 = -1
            if (r3 == r4) goto L72
            if (r3 != 0) goto L6a
            r0 = 1
            long r3 = com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSearchResult.access$700(r2)
            r10.markSeekOperationFinished(r0, r3)
            long r0 = com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSearchResult.access$700(r2)
            r10.skipInputUntilPosition(r11, r0)
            long r0 = com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSearchResult.access$700(r2)
            int r10 = r10.seekToPosition(r11, r0, r12)
            return r10
        L6a:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "Invalid case"
            r10.<init>(r11)
            throw r10
        L72:
            long r3 = com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSearchResult.access$600(r2)
            long r5 = com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSearchResult.access$700(r2)
            com.google.android.exoplayer2.extractor.BinarySearchSeeker.SeekOperationParams.access$800(r1, r3, r5)
            goto L8
        L7e:
            long r3 = com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSearchResult.access$600(r2)
            long r5 = com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSearchResult.access$700(r2)
            com.google.android.exoplayer2.extractor.BinarySearchSeeker.SeekOperationParams.access$900(r1, r3, r5)
            goto L8
        L8b:
            r10.markSeekOperationFinished(r5, r6)
            int r10 = r10.seekToPosition(r11, r6, r12)
            return r10
    }

    public final boolean isSeeking() {
            r0 = this;
            com.google.android.exoplayer2.extractor.BinarySearchSeeker$SeekOperationParams r0 = r0.seekOperationParams
            if (r0 == 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    public final void markSeekOperationFinished(boolean r2, long r3) {
            r1 = this;
            r0 = 0
            r1.seekOperationParams = r0
            com.google.android.exoplayer2.extractor.BinarySearchSeeker$TimestampSeeker r0 = r1.timestampSeeker
            r0.onSeekFinished()
            r1.onSeekOperationFinished(r2, r3)
            return
    }

    public void onSeekOperationFinished(boolean r1, long r2) {
            r0 = this;
            return
    }

    public final int seekToPosition(com.google.android.exoplayer2.extractor.ExtractorInput r1, long r2, com.google.android.exoplayer2.extractor.PositionHolder r4) {
            r0 = this;
            long r0 = r1.getPosition()
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 != 0) goto La
            r0 = 0
            return r0
        La:
            r4.position = r2
            r0 = 1
            return r0
    }

    public final void setSeekTargetUs(long r3) {
            r2 = this;
            com.google.android.exoplayer2.extractor.BinarySearchSeeker$SeekOperationParams r0 = r2.seekOperationParams
            if (r0 == 0) goto Ld
            long r0 = com.google.android.exoplayer2.extractor.BinarySearchSeeker.SeekOperationParams.access$000(r0)
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 != 0) goto Ld
            return
        Ld:
            com.google.android.exoplayer2.extractor.BinarySearchSeeker$SeekOperationParams r3 = r2.createSeekParamsForTargetTimeUs(r3)
            r2.seekOperationParams = r3
            return
    }

    public final boolean skipInputUntilPosition(com.google.android.exoplayer2.extractor.ExtractorInput r3, long r4) throws java.io.IOException, java.lang.InterruptedException {
            r2 = this;
            long r0 = r3.getPosition()
            long r4 = r4 - r0
            r0 = 0
            int r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r2 < 0) goto L18
            r0 = 262144(0x40000, double:1.295163E-318)
            int r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r2 > 0) goto L18
            int r2 = (int) r4
            r3.skipFully(r2)
            r2 = 1
            return r2
        L18:
            r2 = 0
            return r2
    }
}
