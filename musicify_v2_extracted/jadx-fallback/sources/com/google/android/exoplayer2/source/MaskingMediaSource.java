package com.google.android.exoplayer2.source;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class MaskingMediaSource extends com.google.android.exoplayer2.source.CompositeMediaSource<java.lang.Void> {
    private boolean hasStartedPreparing;
    private boolean isPrepared;
    private final com.google.android.exoplayer2.source.MediaSource mediaSource;
    private final com.google.android.exoplayer2.Timeline.Period period;
    private com.google.android.exoplayer2.source.MaskingMediaSource.MaskingTimeline timeline;
    private com.google.android.exoplayer2.source.MaskingMediaPeriod unpreparedMaskingMediaPeriod;
    private com.google.android.exoplayer2.source.MediaSourceEventListener.EventDispatcher unpreparedMaskingMediaPeriodEventDispatcher;
    private final boolean useLazyPreparation;
    private final com.google.android.exoplayer2.Timeline.Window window;

    /* JADX INFO: compiled from: MusicApp */
    public static final class DummyTimeline extends com.google.android.exoplayer2.Timeline {
        private final java.lang.Object tag;

        public DummyTimeline(java.lang.Object r1) {
                r0 = this;
                r0.<init>()
                r0.tag = r1
                return
        }

        @Override // com.google.android.exoplayer2.Timeline
        public int getIndexOfPeriod(java.lang.Object r1) {
                r0 = this;
                java.lang.Object r0 = com.google.android.exoplayer2.source.MaskingMediaSource.MaskingTimeline.DUMMY_EXTERNAL_PERIOD_UID
                if (r1 != r0) goto L6
                r0 = 0
                return r0
            L6:
                r0 = -1
                return r0
        }

        @Override // com.google.android.exoplayer2.Timeline
        public com.google.android.exoplayer2.Timeline.Period getPeriod(int r9, com.google.android.exoplayer2.Timeline.Period r10, boolean r11) {
                r8 = this;
                r8 = 0
                java.lang.Integer r1 = java.lang.Integer.valueOf(r8)
                java.lang.Object r2 = com.google.android.exoplayer2.source.MaskingMediaSource.MaskingTimeline.DUMMY_EXTERNAL_PERIOD_UID
                r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r6 = 0
                r3 = 0
                r0 = r10
                com.google.android.exoplayer2.Timeline$Period r8 = r0.set(r1, r2, r3, r4, r6)
                return r8
        }

        @Override // com.google.android.exoplayer2.Timeline
        public int getPeriodCount() {
                r0 = this;
                r0 = 1
                return r0
        }

        @Override // com.google.android.exoplayer2.Timeline
        public java.lang.Object getUidOfPeriod(int r1) {
                r0 = this;
                java.lang.Object r0 = com.google.android.exoplayer2.source.MaskingMediaSource.MaskingTimeline.DUMMY_EXTERNAL_PERIOD_UID
                return r0
        }

        @Override // com.google.android.exoplayer2.Timeline
        public com.google.android.exoplayer2.Timeline.Window getWindow(int r21, com.google.android.exoplayer2.Timeline.Window r22, long r23) {
                r20 = this;
                java.lang.Object r2 = com.google.android.exoplayer2.Timeline.Window.SINGLE_WINDOW_UID
                r0 = r20
                java.lang.Object r3 = r0.tag
                r17 = 0
                r18 = 0
                r4 = 0
                r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r9 = 0
                r10 = 1
                r11 = 0
                r12 = 0
                r14 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r16 = 0
                r1 = r22
                com.google.android.exoplayer2.Timeline$Window r0 = r1.set(r2, r3, r4, r5, r7, r9, r10, r11, r12, r14, r16, r17, r18)
                return r0
        }

        @Override // com.google.android.exoplayer2.Timeline
        public int getWindowCount() {
                r0 = this;
                r0 = 1
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class MaskingTimeline extends com.google.android.exoplayer2.source.ForwardingTimeline {
        public static final java.lang.Object DUMMY_EXTERNAL_PERIOD_UID = null;
        private final java.lang.Object replacedInternalPeriodUid;
        private final java.lang.Object replacedInternalWindowUid;

        static {
                java.lang.Object r0 = new java.lang.Object
                r0.<init>()
                com.google.android.exoplayer2.source.MaskingMediaSource.MaskingTimeline.DUMMY_EXTERNAL_PERIOD_UID = r0
                return
        }

        private MaskingTimeline(com.google.android.exoplayer2.Timeline r1, java.lang.Object r2, java.lang.Object r3) {
                r0 = this;
                r0.<init>(r1)
                r0.replacedInternalWindowUid = r2
                r0.replacedInternalPeriodUid = r3
                return
        }

        public static /* synthetic */ java.lang.Object access$000(com.google.android.exoplayer2.source.MaskingMediaSource.MaskingTimeline r0) {
                java.lang.Object r0 = r0.replacedInternalPeriodUid
                return r0
        }

        public static com.google.android.exoplayer2.source.MaskingMediaSource.MaskingTimeline createWithDummyTimeline(java.lang.Object r3) {
                com.google.android.exoplayer2.source.MaskingMediaSource$MaskingTimeline r0 = new com.google.android.exoplayer2.source.MaskingMediaSource$MaskingTimeline
                com.google.android.exoplayer2.source.MaskingMediaSource$DummyTimeline r1 = new com.google.android.exoplayer2.source.MaskingMediaSource$DummyTimeline
                r1.<init>(r3)
                java.lang.Object r3 = com.google.android.exoplayer2.Timeline.Window.SINGLE_WINDOW_UID
                java.lang.Object r2 = com.google.android.exoplayer2.source.MaskingMediaSource.MaskingTimeline.DUMMY_EXTERNAL_PERIOD_UID
                r0.<init>(r1, r3, r2)
                return r0
        }

        public static com.google.android.exoplayer2.source.MaskingMediaSource.MaskingTimeline createWithRealTimeline(com.google.android.exoplayer2.Timeline r1, java.lang.Object r2, java.lang.Object r3) {
                com.google.android.exoplayer2.source.MaskingMediaSource$MaskingTimeline r0 = new com.google.android.exoplayer2.source.MaskingMediaSource$MaskingTimeline
                r0.<init>(r1, r2, r3)
                return r0
        }

        public com.google.android.exoplayer2.source.MaskingMediaSource.MaskingTimeline cloneWithUpdatedTimeline(com.google.android.exoplayer2.Timeline r3) {
                r2 = this;
                com.google.android.exoplayer2.source.MaskingMediaSource$MaskingTimeline r0 = new com.google.android.exoplayer2.source.MaskingMediaSource$MaskingTimeline
                java.lang.Object r1 = r2.replacedInternalWindowUid
                java.lang.Object r2 = r2.replacedInternalPeriodUid
                r0.<init>(r3, r1, r2)
                return r0
        }

        @Override // com.google.android.exoplayer2.source.ForwardingTimeline, com.google.android.exoplayer2.Timeline
        public int getIndexOfPeriod(java.lang.Object r3) {
                r2 = this;
                com.google.android.exoplayer2.Timeline r0 = r2.timeline
                java.lang.Object r1 = com.google.android.exoplayer2.source.MaskingMediaSource.MaskingTimeline.DUMMY_EXTERNAL_PERIOD_UID
                boolean r1 = r1.equals(r3)
                if (r1 == 0) goto Lc
                java.lang.Object r3 = r2.replacedInternalPeriodUid
            Lc:
                int r2 = r0.getIndexOfPeriod(r3)
                return r2
        }

        @Override // com.google.android.exoplayer2.source.ForwardingTimeline, com.google.android.exoplayer2.Timeline
        public com.google.android.exoplayer2.Timeline.Period getPeriod(int r2, com.google.android.exoplayer2.Timeline.Period r3, boolean r4) {
                r1 = this;
                com.google.android.exoplayer2.Timeline r0 = r1.timeline
                r0.getPeriod(r2, r3, r4)
                java.lang.Object r2 = r3.uid
                java.lang.Object r1 = r1.replacedInternalPeriodUid
                boolean r1 = com.google.android.exoplayer2.util.Util.areEqual(r2, r1)
                if (r1 == 0) goto L13
                java.lang.Object r1 = com.google.android.exoplayer2.source.MaskingMediaSource.MaskingTimeline.DUMMY_EXTERNAL_PERIOD_UID
                r3.uid = r1
            L13:
                return r3
        }

        public com.google.android.exoplayer2.Timeline getTimeline() {
                r0 = this;
                com.google.android.exoplayer2.Timeline r0 = r0.timeline
                return r0
        }

        @Override // com.google.android.exoplayer2.source.ForwardingTimeline, com.google.android.exoplayer2.Timeline
        public java.lang.Object getUidOfPeriod(int r2) {
                r1 = this;
                com.google.android.exoplayer2.Timeline r0 = r1.timeline
                java.lang.Object r2 = r0.getUidOfPeriod(r2)
                java.lang.Object r1 = r1.replacedInternalPeriodUid
                boolean r1 = com.google.android.exoplayer2.util.Util.areEqual(r2, r1)
                if (r1 == 0) goto L11
                java.lang.Object r1 = com.google.android.exoplayer2.source.MaskingMediaSource.MaskingTimeline.DUMMY_EXTERNAL_PERIOD_UID
                return r1
            L11:
                return r2
        }

        @Override // com.google.android.exoplayer2.source.ForwardingTimeline, com.google.android.exoplayer2.Timeline
        public com.google.android.exoplayer2.Timeline.Window getWindow(int r2, com.google.android.exoplayer2.Timeline.Window r3, long r4) {
                r1 = this;
                com.google.android.exoplayer2.Timeline r0 = r1.timeline
                r0.getWindow(r2, r3, r4)
                java.lang.Object r2 = r3.uid
                java.lang.Object r1 = r1.replacedInternalWindowUid
                boolean r1 = com.google.android.exoplayer2.util.Util.areEqual(r2, r1)
                if (r1 == 0) goto L13
                java.lang.Object r1 = com.google.android.exoplayer2.Timeline.Window.SINGLE_WINDOW_UID
                r3.uid = r1
            L13:
                return r3
        }
    }

    public MaskingMediaSource(com.google.android.exoplayer2.source.MediaSource r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.mediaSource = r1
            r0.useLazyPreparation = r2
            com.google.android.exoplayer2.Timeline$Window r2 = new com.google.android.exoplayer2.Timeline$Window
            r2.<init>()
            r0.window = r2
            com.google.android.exoplayer2.Timeline$Period r2 = new com.google.android.exoplayer2.Timeline$Period
            r2.<init>()
            r0.period = r2
            java.lang.Object r1 = r1.getTag()
            com.google.android.exoplayer2.source.MaskingMediaSource$MaskingTimeline r1 = com.google.android.exoplayer2.source.MaskingMediaSource.MaskingTimeline.createWithDummyTimeline(r1)
            r0.timeline = r1
            return
    }

    private java.lang.Object getExternalPeriodUid(java.lang.Object r1) {
            r0 = this;
            com.google.android.exoplayer2.source.MaskingMediaSource$MaskingTimeline r0 = r0.timeline
            java.lang.Object r0 = com.google.android.exoplayer2.source.MaskingMediaSource.MaskingTimeline.access$000(r0)
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Lf
            java.lang.Object r0 = com.google.android.exoplayer2.source.MaskingMediaSource.MaskingTimeline.DUMMY_EXTERNAL_PERIOD_UID
            return r0
        Lf:
            return r1
    }

    private java.lang.Object getInternalPeriodUid(java.lang.Object r2) {
            r1 = this;
            java.lang.Object r0 = com.google.android.exoplayer2.source.MaskingMediaSource.MaskingTimeline.DUMMY_EXTERNAL_PERIOD_UID
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Lf
            com.google.android.exoplayer2.source.MaskingMediaSource$MaskingTimeline r1 = r1.timeline
            java.lang.Object r1 = com.google.android.exoplayer2.source.MaskingMediaSource.MaskingTimeline.access$000(r1)
            return r1
        Lf:
            return r2
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public com.google.android.exoplayer2.source.MaskingMediaPeriod createPeriod(com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r7, com.google.android.exoplayer2.upstream.Allocator r8, long r9) {
            r6 = this;
            com.google.android.exoplayer2.source.MaskingMediaPeriod r0 = new com.google.android.exoplayer2.source.MaskingMediaPeriod
            com.google.android.exoplayer2.source.MediaSource r1 = r6.mediaSource
            r2 = r7
            r3 = r8
            r4 = r9
            r0.<init>(r1, r2, r3, r4)
            boolean r7 = r6.isPrepared
            if (r7 == 0) goto L1c
            java.lang.Object r7 = r2.periodUid
            java.lang.Object r6 = r6.getInternalPeriodUid(r7)
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r6 = r2.copyWithPeriodUid(r6)
            r0.createPeriod(r6)
            return r0
        L1c:
            r6.unpreparedMaskingMediaPeriod = r0
            r7 = 0
            r8 = 0
            com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r7 = r6.createEventDispatcher(r7, r2, r8)
            r6.unpreparedMaskingMediaPeriodEventDispatcher = r7
            r7.mediaPeriodCreated()
            boolean r7 = r6.hasStartedPreparing
            if (r7 != 0) goto L37
            r7 = 1
            r6.hasStartedPreparing = r7
            r7 = 0
            com.google.android.exoplayer2.source.MediaSource r8 = r6.mediaSource
            r6.prepareChildSource(r7, r8)
        L37:
            return r0
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public /* bridge */ /* synthetic */ com.google.android.exoplayer2.source.MediaPeriod createPeriod(com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r1, com.google.android.exoplayer2.upstream.Allocator r2, long r3) {
            r0 = this;
            com.google.android.exoplayer2.source.MaskingMediaPeriod r0 = r0.createPeriod(r1, r2, r3)
            return r0
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource
    public /* bridge */ /* synthetic */ com.google.android.exoplayer2.source.MediaSource.MediaPeriodId getMediaPeriodIdForChildMediaPeriodId(java.lang.Void r1, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r2) {
            r0 = this;
            java.lang.Void r1 = (java.lang.Void) r1
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r0 = r0.getMediaPeriodIdForChildMediaPeriodId2(r1, r2)
            return r0
    }

    /* JADX INFO: renamed from: getMediaPeriodIdForChildMediaPeriodId, reason: avoid collision after fix types in other method */
    public com.google.android.exoplayer2.source.MediaSource.MediaPeriodId getMediaPeriodIdForChildMediaPeriodId2(java.lang.Void r1, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r2) {
            r0 = this;
            java.lang.Object r1 = r2.periodUid
            java.lang.Object r0 = r0.getExternalPeriodUid(r1)
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r0 = r2.copyWithPeriodUid(r0)
            return r0
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public java.lang.Object getTag() {
            r0 = this;
            com.google.android.exoplayer2.source.MediaSource r0 = r0.mediaSource
            java.lang.Object r0 = r0.getTag()
            return r0
    }

    public com.google.android.exoplayer2.Timeline getTimeline() {
            r0 = this;
            com.google.android.exoplayer2.source.MaskingMediaSource$MaskingTimeline r0 = r0.timeline
            return r0
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.MediaSource
    public void maybeThrowSourceInfoRefreshError() throws java.io.IOException {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource
    public /* bridge */ /* synthetic */ void onChildSourceInfoRefreshed(java.lang.Void r1, com.google.android.exoplayer2.source.MediaSource r2, com.google.android.exoplayer2.Timeline r3) {
            r0 = this;
            java.lang.Void r1 = (java.lang.Void) r1
            r0.onChildSourceInfoRefreshed2(r1, r2, r3)
            return
    }

    /* JADX INFO: renamed from: onChildSourceInfoRefreshed, reason: avoid collision after fix types in other method */
    public void onChildSourceInfoRefreshed2(java.lang.Void r10, com.google.android.exoplayer2.source.MediaSource r11, com.google.android.exoplayer2.Timeline r12) {
            r9 = this;
            boolean r10 = r9.isPrepared
            if (r10 == 0) goto Ld
            com.google.android.exoplayer2.source.MaskingMediaSource$MaskingTimeline r10 = r9.timeline
            com.google.android.exoplayer2.source.MaskingMediaSource$MaskingTimeline r10 = r10.cloneWithUpdatedTimeline(r12)
            r9.timeline = r10
            goto L6d
        Ld:
            boolean r10 = r12.isEmpty()
            if (r10 == 0) goto L1e
            java.lang.Object r10 = com.google.android.exoplayer2.Timeline.Window.SINGLE_WINDOW_UID
            java.lang.Object r11 = com.google.android.exoplayer2.source.MaskingMediaSource.MaskingTimeline.DUMMY_EXTERNAL_PERIOD_UID
            com.google.android.exoplayer2.source.MaskingMediaSource$MaskingTimeline r10 = com.google.android.exoplayer2.source.MaskingMediaSource.MaskingTimeline.createWithRealTimeline(r12, r10, r11)
            r9.timeline = r10
            goto L6d
        L1e:
            r10 = 0
            com.google.android.exoplayer2.Timeline$Window r11 = r9.window
            r12.getWindow(r10, r11)
            com.google.android.exoplayer2.Timeline$Window r10 = r9.window
            long r10 = r10.getDefaultPositionUs()
            com.google.android.exoplayer2.source.MaskingMediaPeriod r0 = r9.unpreparedMaskingMediaPeriod
            if (r0 == 0) goto L3a
            long r0 = r0.getPreparePositionUs()
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L3a
            r7 = r0
            goto L3b
        L3a:
            r7 = r10
        L3b:
            com.google.android.exoplayer2.Timeline$Window r4 = r9.window
            java.lang.Object r10 = r4.uid
            com.google.android.exoplayer2.Timeline$Period r5 = r9.period
            r6 = 0
            r3 = r12
            android.util.Pair r11 = r3.getPeriodPosition(r4, r5, r6, r7)
            java.lang.Object r12 = r11.first
            java.lang.Object r11 = r11.second
            java.lang.Long r11 = (java.lang.Long) r11
            long r0 = r11.longValue()
            com.google.android.exoplayer2.source.MaskingMediaSource$MaskingTimeline r10 = com.google.android.exoplayer2.source.MaskingMediaSource.MaskingTimeline.createWithRealTimeline(r3, r10, r12)
            r9.timeline = r10
            com.google.android.exoplayer2.source.MaskingMediaPeriod r10 = r9.unpreparedMaskingMediaPeriod
            if (r10 == 0) goto L6d
            r10.overridePreparePositionUs(r0)
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r11 = r10.f52543id
            java.lang.Object r12 = r11.periodUid
            java.lang.Object r12 = r9.getInternalPeriodUid(r12)
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r11 = r11.copyWithPeriodUid(r12)
            r10.createPeriod(r11)
        L6d:
            r10 = 1
            r9.isPrepared = r10
            com.google.android.exoplayer2.source.MaskingMediaSource$MaskingTimeline r10 = r9.timeline
            r9.refreshSourceInfo(r10)
            return
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    public void prepareSourceInternal(com.google.android.exoplayer2.upstream.TransferListener r2) {
            r1 = this;
            super.prepareSourceInternal(r2)
            boolean r2 = r1.useLazyPreparation
            if (r2 != 0) goto L10
            r2 = 1
            r1.hasStartedPreparing = r2
            r2 = 0
            com.google.android.exoplayer2.source.MediaSource r0 = r1.mediaSource
            r1.prepareChildSource(r2, r0)
        L10:
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public void releasePeriod(com.google.android.exoplayer2.source.MediaPeriod r2) {
            r1 = this;
            r0 = r2
            com.google.android.exoplayer2.source.MaskingMediaPeriod r0 = (com.google.android.exoplayer2.source.MaskingMediaPeriod) r0
            r0.releasePeriod()
            com.google.android.exoplayer2.source.MaskingMediaPeriod r0 = r1.unpreparedMaskingMediaPeriod
            if (r2 != r0) goto L1a
            com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r2 = r1.unpreparedMaskingMediaPeriodEventDispatcher
            java.lang.Object r2 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r2)
            com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r2 = (com.google.android.exoplayer2.source.MediaSourceEventListener.EventDispatcher) r2
            r2.mediaPeriodReleased()
            r2 = 0
            r1.unpreparedMaskingMediaPeriodEventDispatcher = r2
            r1.unpreparedMaskingMediaPeriod = r2
        L1a:
            return
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    public void releaseSourceInternal() {
            r1 = this;
            r0 = 0
            r1.isPrepared = r0
            r1.hasStartedPreparing = r0
            super.releaseSourceInternal()
            return
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource
    public boolean shouldDispatchCreateOrReleaseEvent(com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r1) {
            r0 = this;
            com.google.android.exoplayer2.source.MaskingMediaPeriod r0 = r0.unpreparedMaskingMediaPeriod
            if (r0 == 0) goto Lf
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r0 = r0.f52543id
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto Ld
            goto Lf
        Ld:
            r0 = 0
            return r0
        Lf:
            r0 = 1
            return r0
    }
}
