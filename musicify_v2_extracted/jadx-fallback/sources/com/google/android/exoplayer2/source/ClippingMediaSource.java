package com.google.android.exoplayer2.source;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ClippingMediaSource extends com.google.android.exoplayer2.source.CompositeMediaSource<java.lang.Void> {
    private final boolean allowDynamicClippingUpdates;
    private com.google.android.exoplayer2.source.ClippingMediaSource.IllegalClippingException clippingError;
    private com.google.android.exoplayer2.source.ClippingMediaSource.ClippingTimeline clippingTimeline;
    private final boolean enableInitialDiscontinuity;
    private final long endUs;
    private final java.util.ArrayList<com.google.android.exoplayer2.source.ClippingMediaPeriod> mediaPeriods;
    private final com.google.android.exoplayer2.source.MediaSource mediaSource;
    private long periodEndUs;
    private long periodStartUs;
    private final boolean relativeToDefaultPosition;
    private final long startUs;
    private final com.google.android.exoplayer2.Timeline.Window window;

    /* JADX INFO: compiled from: MusicApp */
    public static final class ClippingTimeline extends com.google.android.exoplayer2.source.ForwardingTimeline {
        private final long durationUs;
        private final long endUs;
        private final boolean isDynamic;
        private final long startUs;

        public ClippingTimeline(com.google.android.exoplayer2.Timeline r10, long r11, long r13) throws com.google.android.exoplayer2.source.ClippingMediaSource.IllegalClippingException {
                r9 = this;
                r9.<init>(r10)
                int r0 = r10.getPeriodCount()
                r1 = 0
                r2 = 1
                if (r0 != r2) goto L72
                com.google.android.exoplayer2.Timeline$Window r0 = new com.google.android.exoplayer2.Timeline$Window
                r0.<init>()
                com.google.android.exoplayer2.Timeline$Window r10 = r10.getWindow(r1, r0)
                r3 = 0
                long r11 = java.lang.Math.max(r3, r11)
                r5 = -9223372036854775808
                int r0 = (r13 > r5 ? 1 : (r13 == r5 ? 0 : -1))
                if (r0 != 0) goto L23
                long r13 = r10.durationUs
                goto L27
            L23:
                long r13 = java.lang.Math.max(r3, r13)
            L27:
                long r5 = r10.durationUs
                r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                int r0 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                if (r0 == 0) goto L52
                int r0 = (r13 > r5 ? 1 : (r13 == r5 ? 0 : -1))
                if (r0 <= 0) goto L37
                r13 = r5
            L37:
                int r0 = (r11 > r3 ? 1 : (r11 == r3 ? 0 : -1))
                if (r0 == 0) goto L46
                boolean r0 = r10.isSeekable
                if (r0 == 0) goto L40
                goto L46
            L40:
                com.google.android.exoplayer2.source.ClippingMediaSource$IllegalClippingException r9 = new com.google.android.exoplayer2.source.ClippingMediaSource$IllegalClippingException
                r9.<init>(r2)
                throw r9
            L46:
                int r0 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
                if (r0 > 0) goto L4b
                goto L52
            L4b:
                com.google.android.exoplayer2.source.ClippingMediaSource$IllegalClippingException r9 = new com.google.android.exoplayer2.source.ClippingMediaSource$IllegalClippingException
                r10 = 2
                r9.<init>(r10)
                throw r9
            L52:
                r9.startUs = r11
                r9.endUs = r13
                int r0 = (r13 > r7 ? 1 : (r13 == r7 ? 0 : -1))
                if (r0 != 0) goto L5c
                r11 = r7
                goto L5e
            L5c:
                long r11 = r13 - r11
            L5e:
                r9.durationUs = r11
                boolean r10 = r10.isDynamic
                if (r10 == 0) goto L6f
                if (r0 == 0) goto L6e
                int r10 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                if (r10 == 0) goto L6f
                int r10 = (r13 > r5 ? 1 : (r13 == r5 ? 0 : -1))
                if (r10 != 0) goto L6f
            L6e:
                r1 = r2
            L6f:
                r9.isDynamic = r1
                return
            L72:
                com.google.android.exoplayer2.source.ClippingMediaSource$IllegalClippingException r9 = new com.google.android.exoplayer2.source.ClippingMediaSource$IllegalClippingException
                r9.<init>(r1)
                throw r9
        }

        @Override // com.google.android.exoplayer2.source.ForwardingTimeline, com.google.android.exoplayer2.Timeline
        public com.google.android.exoplayer2.Timeline.Period getPeriod(int r13, com.google.android.exoplayer2.Timeline.Period r14, boolean r15) {
                r12 = this;
                com.google.android.exoplayer2.Timeline r13 = r12.timeline
                r0 = 0
                r13.getPeriod(r0, r14, r15)
                long r0 = r14.getPositionInWindowUs()
                long r2 = r12.startUs
                long r10 = r0 - r2
                long r12 = r12.durationUs
                r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                int r15 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
                if (r15 != 0) goto L1b
            L19:
                r8 = r0
                goto L1e
            L1b:
                long r0 = r12 - r10
                goto L19
            L1e:
                java.lang.Object r5 = r14.f52482id
                java.lang.Object r6 = r14.uid
                r7 = 0
                r4 = r14
                com.google.android.exoplayer2.Timeline$Period r12 = r4.set(r5, r6, r7, r8, r10)
                return r12
        }

        @Override // com.google.android.exoplayer2.source.ForwardingTimeline, com.google.android.exoplayer2.Timeline
        public com.google.android.exoplayer2.Timeline.Window getWindow(int r5, com.google.android.exoplayer2.Timeline.Window r6, long r7) {
                r4 = this;
                com.google.android.exoplayer2.Timeline r5 = r4.timeline
                r7 = 0
                r0 = 0
                r5.getWindow(r7, r6, r0)
                long r7 = r6.positionInFirstPeriodUs
                long r0 = r4.startUs
                long r7 = r7 + r0
                r6.positionInFirstPeriodUs = r7
                long r7 = r4.durationUs
                r6.durationUs = r7
                boolean r5 = r4.isDynamic
                r6.isDynamic = r5
                long r7 = r6.defaultPositionUs
                r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                int r5 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
                if (r5 == 0) goto L38
                long r7 = java.lang.Math.max(r7, r0)
                r6.defaultPositionUs = r7
                long r0 = r4.endUs
                int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r5 != 0) goto L2f
                goto L33
            L2f:
                long r7 = java.lang.Math.min(r7, r0)
            L33:
                long r0 = r4.startUs
                long r7 = r7 - r0
                r6.defaultPositionUs = r7
            L38:
                long r4 = r4.startUs
                long r4 = com.google.android.exoplayer2.C.usToMs(r4)
                long r7 = r6.presentationStartTimeMs
                int r0 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
                if (r0 == 0) goto L47
                long r7 = r7 + r4
                r6.presentationStartTimeMs = r7
            L47:
                long r7 = r6.windowStartTimeMs
                int r0 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
                if (r0 == 0) goto L50
                long r7 = r7 + r4
                r6.windowStartTimeMs = r7
            L50:
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class IllegalClippingException extends java.io.IOException {
        public static final int REASON_INVALID_PERIOD_COUNT = 0;
        public static final int REASON_NOT_SEEKABLE_TO_START = 1;
        public static final int REASON_START_EXCEEDS_END = 2;
        public final int reason;

        /* JADX INFO: compiled from: MusicApp */
        @java.lang.annotation.Documented
        @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
        public @interface Reason {
        }

        public IllegalClippingException(int r3) {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Illegal clipping: "
                r0.<init>(r1)
                java.lang.String r1 = getReasonDescription(r3)
                r0.append(r1)
                java.lang.String r0 = r0.toString()
                r2.<init>(r0)
                r2.reason = r3
                return
        }

        private static java.lang.String getReasonDescription(int r1) {
                if (r1 == 0) goto L11
                r0 = 1
                if (r1 == r0) goto Le
                r0 = 2
                if (r1 == r0) goto Lb
                java.lang.String r1 = "unknown"
                return r1
            Lb:
                java.lang.String r1 = "start exceeds end"
                return r1
            Le:
                java.lang.String r1 = "not seekable to start"
                return r1
            L11:
                java.lang.String r1 = "invalid period count"
                return r1
        }
    }

    public ClippingMediaSource(com.google.android.exoplayer2.source.MediaSource r10, long r11) {
            r9 = this;
            r7 = 0
            r8 = 1
            r2 = 0
            r6 = 1
            r0 = r9
            r1 = r10
            r4 = r11
            r0.<init>(r1, r2, r4, r6, r7, r8)
            return
    }

    public ClippingMediaSource(com.google.android.exoplayer2.source.MediaSource r10, long r11, long r13) {
            r9 = this;
            r7 = 0
            r8 = 0
            r6 = 1
            r0 = r9
            r1 = r10
            r2 = r11
            r4 = r13
            r0.<init>(r1, r2, r4, r6, r7, r8)
            return
    }

    public ClippingMediaSource(com.google.android.exoplayer2.source.MediaSource r3, long r4, long r6, boolean r8, boolean r9, boolean r10) {
            r2 = this;
            r2.<init>()
            r0 = 0
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 < 0) goto Lb
            r0 = 1
            goto Lc
        Lb:
            r0 = 0
        Lc:
            com.google.android.exoplayer2.util.Assertions.checkArgument(r0)
            java.lang.Object r3 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r3)
            com.google.android.exoplayer2.source.MediaSource r3 = (com.google.android.exoplayer2.source.MediaSource) r3
            r2.mediaSource = r3
            r2.startUs = r4
            r2.endUs = r6
            r2.enableInitialDiscontinuity = r8
            r2.allowDynamicClippingUpdates = r9
            r2.relativeToDefaultPosition = r10
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r2.mediaPeriods = r3
            com.google.android.exoplayer2.Timeline$Window r3 = new com.google.android.exoplayer2.Timeline$Window
            r3.<init>()
            r2.window = r3
            return
    }

    private void refreshClippedTimeline(com.google.android.exoplayer2.Timeline r15) {
            r14 = this;
            com.google.android.exoplayer2.Timeline$Window r0 = r14.window
            r1 = 0
            r3 = r15
            r15.getWindow(r1, r0)
            com.google.android.exoplayer2.Timeline$Window r0 = r14.window
            long r4 = r0.getPositionInFirstPeriodUs()
            com.google.android.exoplayer2.source.ClippingMediaSource$ClippingTimeline r0 = r14.clippingTimeline
            r6 = -9223372036854775808
            if (r0 == 0) goto L2f
            java.util.ArrayList<com.google.android.exoplayer2.source.ClippingMediaPeriod> r0 = r14.mediaPeriods
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L2f
            boolean r0 = r14.allowDynamicClippingUpdates
            if (r0 == 0) goto L20
            goto L2f
        L20:
            long r1 = r14.periodStartUs
            long r1 = r1 - r4
            long r8 = r14.endUs
            int r0 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r0 != 0) goto L2a
            goto L2d
        L2a:
            long r6 = r14.periodEndUs
            long r6 = r6 - r4
        L2d:
            r4 = r1
            goto L6a
        L2f:
            long r8 = r14.startUs
            long r10 = r14.endUs
            boolean r0 = r14.relativeToDefaultPosition
            if (r0 == 0) goto L3f
            com.google.android.exoplayer2.Timeline$Window r0 = r14.window
            long r12 = r0.getDefaultPositionUs()
            long r8 = r8 + r12
            long r10 = r10 + r12
        L3f:
            long r12 = r4 + r8
            r14.periodStartUs = r12
            long r12 = r14.endUs
            int r0 = (r12 > r6 ? 1 : (r12 == r6 ? 0 : -1))
            if (r0 != 0) goto L4a
            goto L4c
        L4a:
            long r6 = r4 + r10
        L4c:
            r14.periodEndUs = r6
            java.util.ArrayList<com.google.android.exoplayer2.source.ClippingMediaPeriod> r0 = r14.mediaPeriods
            int r0 = r0.size()
        L54:
            if (r1 >= r0) goto L68
            java.util.ArrayList<com.google.android.exoplayer2.source.ClippingMediaPeriod> r2 = r14.mediaPeriods
            java.lang.Object r2 = r2.get(r1)
            com.google.android.exoplayer2.source.ClippingMediaPeriod r2 = (com.google.android.exoplayer2.source.ClippingMediaPeriod) r2
            long r4 = r14.periodStartUs
            long r6 = r14.periodEndUs
            r2.updateClipping(r4, r6)
            int r1 = r1 + 1
            goto L54
        L68:
            r4 = r8
            r6 = r10
        L6a:
            com.google.android.exoplayer2.source.ClippingMediaSource$ClippingTimeline r2 = new com.google.android.exoplayer2.source.ClippingMediaSource$ClippingTimeline     // Catch: com.google.android.exoplayer2.source.ClippingMediaSource.IllegalClippingException -> L75
            r2.<init>(r3, r4, r6)     // Catch: com.google.android.exoplayer2.source.ClippingMediaSource.IllegalClippingException -> L75
            r14.clippingTimeline = r2     // Catch: com.google.android.exoplayer2.source.ClippingMediaSource.IllegalClippingException -> L75
            r14.refreshSourceInfo(r2)
            return
        L75:
            r0 = move-exception
            r14.clippingError = r0
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public com.google.android.exoplayer2.source.MediaPeriod createPeriod(com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r8, com.google.android.exoplayer2.upstream.Allocator r9, long r10) {
            r7 = this;
            com.google.android.exoplayer2.source.ClippingMediaPeriod r0 = new com.google.android.exoplayer2.source.ClippingMediaPeriod
            com.google.android.exoplayer2.source.MediaSource r1 = r7.mediaSource
            com.google.android.exoplayer2.source.MediaPeriod r1 = r1.createPeriod(r8, r9, r10)
            boolean r2 = r7.enableInitialDiscontinuity
            long r3 = r7.periodStartUs
            long r5 = r7.periodEndUs
            r0.<init>(r1, r2, r3, r5)
            java.util.ArrayList<com.google.android.exoplayer2.source.ClippingMediaPeriod> r7 = r7.mediaPeriods
            r7.add(r0)
            return r0
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource
    public /* bridge */ /* synthetic */ long getMediaTimeForChildMediaTime(java.lang.Void r1, long r2) {
            r0 = this;
            java.lang.Void r1 = (java.lang.Void) r1
            long r0 = r0.getMediaTimeForChildMediaTime2(r1, r2)
            return r0
    }

    /* JADX INFO: renamed from: getMediaTimeForChildMediaTime, reason: avoid collision after fix types in other method */
    public long getMediaTimeForChildMediaTime2(java.lang.Void r7, long r8) {
            r6 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r7 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r7 != 0) goto La
            return r0
        La:
            long r0 = r6.startUs
            long r0 = com.google.android.exoplayer2.C.usToMs(r0)
            r2 = 0
            long r8 = r8 - r0
            long r7 = java.lang.Math.max(r2, r8)
            long r2 = r6.endUs
            r4 = -9223372036854775808
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 == 0) goto L29
            long r2 = com.google.android.exoplayer2.C.usToMs(r2)
            long r2 = r2 - r0
            long r6 = java.lang.Math.min(r2, r7)
            return r6
        L29:
            return r7
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public java.lang.Object getTag() {
            r0 = this;
            com.google.android.exoplayer2.source.MediaSource r0 = r0.mediaSource
            java.lang.Object r0 = r0.getTag()
            return r0
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.MediaSource
    public void maybeThrowSourceInfoRefreshError() throws java.io.IOException {
            r1 = this;
            com.google.android.exoplayer2.source.ClippingMediaSource$IllegalClippingException r0 = r1.clippingError
            if (r0 != 0) goto L8
            super.maybeThrowSourceInfoRefreshError()
            return
        L8:
            throw r0
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource
    public /* bridge */ /* synthetic */ void onChildSourceInfoRefreshed(java.lang.Void r1, com.google.android.exoplayer2.source.MediaSource r2, com.google.android.exoplayer2.Timeline r3) {
            r0 = this;
            java.lang.Void r1 = (java.lang.Void) r1
            r0.onChildSourceInfoRefreshed2(r1, r2, r3)
            return
    }

    /* JADX INFO: renamed from: onChildSourceInfoRefreshed, reason: avoid collision after fix types in other method */
    public void onChildSourceInfoRefreshed2(java.lang.Void r1, com.google.android.exoplayer2.source.MediaSource r2, com.google.android.exoplayer2.Timeline r3) {
            r0 = this;
            com.google.android.exoplayer2.source.ClippingMediaSource$IllegalClippingException r1 = r0.clippingError
            if (r1 == 0) goto L5
            return
        L5:
            r0.refreshClippedTimeline(r3)
            return
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    public void prepareSourceInternal(com.google.android.exoplayer2.upstream.TransferListener r2) {
            r1 = this;
            super.prepareSourceInternal(r2)
            r2 = 0
            com.google.android.exoplayer2.source.MediaSource r0 = r1.mediaSource
            r1.prepareChildSource(r2, r0)
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public void releasePeriod(com.google.android.exoplayer2.source.MediaPeriod r2) {
            r1 = this;
            java.util.ArrayList<com.google.android.exoplayer2.source.ClippingMediaPeriod> r0 = r1.mediaPeriods
            boolean r0 = r0.remove(r2)
            com.google.android.exoplayer2.util.Assertions.checkState(r0)
            com.google.android.exoplayer2.source.MediaSource r0 = r1.mediaSource
            com.google.android.exoplayer2.source.ClippingMediaPeriod r2 = (com.google.android.exoplayer2.source.ClippingMediaPeriod) r2
            com.google.android.exoplayer2.source.MediaPeriod r2 = r2.mediaPeriod
            r0.releasePeriod(r2)
            java.util.ArrayList<com.google.android.exoplayer2.source.ClippingMediaPeriod> r2 = r1.mediaPeriods
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L2b
            boolean r2 = r1.allowDynamicClippingUpdates
            if (r2 != 0) goto L2b
            com.google.android.exoplayer2.source.ClippingMediaSource$ClippingTimeline r2 = r1.clippingTimeline
            java.lang.Object r2 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r2)
            com.google.android.exoplayer2.source.ClippingMediaSource$ClippingTimeline r2 = (com.google.android.exoplayer2.source.ClippingMediaSource.ClippingTimeline) r2
            com.google.android.exoplayer2.Timeline r2 = r2.timeline
            r1.refreshClippedTimeline(r2)
        L2b:
            return
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    public void releaseSourceInternal() {
            r1 = this;
            super.releaseSourceInternal()
            r0 = 0
            r1.clippingError = r0
            r1.clippingTimeline = r0
            return
    }
}
