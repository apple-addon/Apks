package com.google.android.exoplayer2.source;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class LoopingMediaSource extends com.google.android.exoplayer2.source.CompositeMediaSource<java.lang.Void> {
    private final java.util.Map<com.google.android.exoplayer2.source.MediaSource.MediaPeriodId, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId> childMediaPeriodIdToMediaPeriodId;
    private final com.google.android.exoplayer2.source.MediaSource childSource;
    private final int loopCount;
    private final java.util.Map<com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId> mediaPeriodToChildMediaPeriodId;

    /* JADX INFO: compiled from: MusicApp */
    public static final class InfinitelyLoopingTimeline extends com.google.android.exoplayer2.source.ForwardingTimeline {
        public InfinitelyLoopingTimeline(com.google.android.exoplayer2.Timeline r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        @Override // com.google.android.exoplayer2.source.ForwardingTimeline, com.google.android.exoplayer2.Timeline
        public int getNextWindowIndex(int r2, int r3, boolean r4) {
                r1 = this;
                com.google.android.exoplayer2.Timeline r0 = r1.timeline
                int r2 = r0.getNextWindowIndex(r2, r3, r4)
                r3 = -1
                if (r2 != r3) goto Le
                int r1 = r1.getFirstWindowIndex(r4)
                return r1
            Le:
                return r2
        }

        @Override // com.google.android.exoplayer2.source.ForwardingTimeline, com.google.android.exoplayer2.Timeline
        public int getPreviousWindowIndex(int r2, int r3, boolean r4) {
                r1 = this;
                com.google.android.exoplayer2.Timeline r0 = r1.timeline
                int r2 = r0.getPreviousWindowIndex(r2, r3, r4)
                r3 = -1
                if (r2 != r3) goto Le
                int r1 = r1.getLastWindowIndex(r4)
                return r1
            Le:
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class LoopingTimeline extends com.google.android.exoplayer2.source.AbstractConcatenatedTimeline {
        private final int childPeriodCount;
        private final com.google.android.exoplayer2.Timeline childTimeline;
        private final int childWindowCount;
        private final int loopCount;

        public LoopingTimeline(com.google.android.exoplayer2.Timeline r3, int r4) {
                r2 = this;
                com.google.android.exoplayer2.source.ShuffleOrder$UnshuffledShuffleOrder r0 = new com.google.android.exoplayer2.source.ShuffleOrder$UnshuffledShuffleOrder
                r0.<init>(r4)
                r1 = 0
                r2.<init>(r1, r0)
                r2.childTimeline = r3
                int r0 = r3.getPeriodCount()
                r2.childPeriodCount = r0
                int r3 = r3.getWindowCount()
                r2.childWindowCount = r3
                r2.loopCount = r4
                if (r0 <= 0) goto L27
                r2 = 2147483647(0x7fffffff, float:NaN)
                int r2 = r2 / r0
                if (r4 > r2) goto L22
                r1 = 1
            L22:
                java.lang.String r2 = "LoopingMediaSource contains too many periods"
                com.google.android.exoplayer2.util.Assertions.checkState(r1, r2)
            L27:
                return
        }

        @Override // com.google.android.exoplayer2.source.AbstractConcatenatedTimeline
        public int getChildIndexByChildUid(java.lang.Object r1) {
                r0 = this;
                boolean r0 = r1 instanceof java.lang.Integer
                if (r0 != 0) goto L6
                r0 = -1
                return r0
            L6:
                java.lang.Integer r1 = (java.lang.Integer) r1
                int r0 = r1.intValue()
                return r0
        }

        @Override // com.google.android.exoplayer2.source.AbstractConcatenatedTimeline
        public int getChildIndexByPeriodIndex(int r1) {
                r0 = this;
                int r0 = r0.childPeriodCount
                int r1 = r1 / r0
                return r1
        }

        @Override // com.google.android.exoplayer2.source.AbstractConcatenatedTimeline
        public int getChildIndexByWindowIndex(int r1) {
                r0 = this;
                int r0 = r0.childWindowCount
                int r1 = r1 / r0
                return r1
        }

        @Override // com.google.android.exoplayer2.source.AbstractConcatenatedTimeline
        public java.lang.Object getChildUidByChildIndex(int r1) {
                r0 = this;
                java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
                return r0
        }

        @Override // com.google.android.exoplayer2.source.AbstractConcatenatedTimeline
        public int getFirstPeriodIndexByChildIndex(int r1) {
                r0 = this;
                int r0 = r0.childPeriodCount
                int r1 = r1 * r0
                return r1
        }

        @Override // com.google.android.exoplayer2.source.AbstractConcatenatedTimeline
        public int getFirstWindowIndexByChildIndex(int r1) {
                r0 = this;
                int r0 = r0.childWindowCount
                int r1 = r1 * r0
                return r1
        }

        @Override // com.google.android.exoplayer2.Timeline
        public int getPeriodCount() {
                r1 = this;
                int r0 = r1.childPeriodCount
                int r1 = r1.loopCount
                int r0 = r0 * r1
                return r0
        }

        @Override // com.google.android.exoplayer2.source.AbstractConcatenatedTimeline
        public com.google.android.exoplayer2.Timeline getTimelineByChildIndex(int r1) {
                r0 = this;
                com.google.android.exoplayer2.Timeline r0 = r0.childTimeline
                return r0
        }

        @Override // com.google.android.exoplayer2.Timeline
        public int getWindowCount() {
                r1 = this;
                int r0 = r1.childWindowCount
                int r1 = r1.loopCount
                int r0 = r0 * r1
                return r0
        }
    }

    public LoopingMediaSource(com.google.android.exoplayer2.source.MediaSource r2) {
            r1 = this;
            r0 = 2147483647(0x7fffffff, float:NaN)
            r1.<init>(r2, r0)
            return
    }

    public LoopingMediaSource(com.google.android.exoplayer2.source.MediaSource r2, int r3) {
            r1 = this;
            r1.<init>()
            if (r3 <= 0) goto L7
            r0 = 1
            goto L8
        L7:
            r0 = 0
        L8:
            com.google.android.exoplayer2.util.Assertions.checkArgument(r0)
            r1.childSource = r2
            r1.loopCount = r3
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            r1.childMediaPeriodIdToMediaPeriodId = r2
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            r1.mediaPeriodToChildMediaPeriodId = r2
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public com.google.android.exoplayer2.source.MediaPeriod createPeriod(com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r3, com.google.android.exoplayer2.upstream.Allocator r4, long r5) {
            r2 = this;
            int r0 = r2.loopCount
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r0 != r1) goto Le
            com.google.android.exoplayer2.source.MediaSource r2 = r2.childSource
            com.google.android.exoplayer2.source.MediaPeriod r2 = r2.createPeriod(r3, r4, r5)
            return r2
        Le:
            java.lang.Object r0 = r3.periodUid
            java.lang.Object r0 = com.google.android.exoplayer2.source.AbstractConcatenatedTimeline.getChildPeriodUidFromConcatenatedUid(r0)
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r0 = r3.copyWithPeriodUid(r0)
            java.util.Map<com.google.android.exoplayer2.source.MediaSource$MediaPeriodId, com.google.android.exoplayer2.source.MediaSource$MediaPeriodId> r1 = r2.childMediaPeriodIdToMediaPeriodId
            r1.put(r0, r3)
            com.google.android.exoplayer2.source.MediaSource r3 = r2.childSource
            com.google.android.exoplayer2.source.MediaPeriod r3 = r3.createPeriod(r0, r4, r5)
            java.util.Map<com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.MediaSource$MediaPeriodId> r2 = r2.mediaPeriodToChildMediaPeriodId
            r2.put(r3, r0)
            return r3
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource
    public /* bridge */ /* synthetic */ com.google.android.exoplayer2.source.MediaSource.MediaPeriodId getMediaPeriodIdForChildMediaPeriodId(java.lang.Void r1, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r2) {
            r0 = this;
            java.lang.Void r1 = (java.lang.Void) r1
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r0 = r0.getMediaPeriodIdForChildMediaPeriodId2(r1, r2)
            return r0
    }

    /* JADX INFO: renamed from: getMediaPeriodIdForChildMediaPeriodId, reason: avoid collision after fix types in other method */
    public com.google.android.exoplayer2.source.MediaSource.MediaPeriodId getMediaPeriodIdForChildMediaPeriodId2(java.lang.Void r2, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r3) {
            r1 = this;
            int r2 = r1.loopCount
            r0 = 2147483647(0x7fffffff, float:NaN)
            if (r2 == r0) goto L10
            java.util.Map<com.google.android.exoplayer2.source.MediaSource$MediaPeriodId, com.google.android.exoplayer2.source.MediaSource$MediaPeriodId> r1 = r1.childMediaPeriodIdToMediaPeriodId
            java.lang.Object r1 = r1.get(r3)
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r1 = (com.google.android.exoplayer2.source.MediaSource.MediaPeriodId) r1
            return r1
        L10:
            return r3
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public java.lang.Object getTag() {
            r0 = this;
            com.google.android.exoplayer2.source.MediaSource r0 = r0.childSource
            java.lang.Object r0 = r0.getTag()
            return r0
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
            int r1 = r0.loopCount
            r2 = 2147483647(0x7fffffff, float:NaN)
            if (r1 == r2) goto Lf
            com.google.android.exoplayer2.source.LoopingMediaSource$LoopingTimeline r1 = new com.google.android.exoplayer2.source.LoopingMediaSource$LoopingTimeline
            int r2 = r0.loopCount
            r1.<init>(r3, r2)
            goto L14
        Lf:
            com.google.android.exoplayer2.source.LoopingMediaSource$InfinitelyLoopingTimeline r1 = new com.google.android.exoplayer2.source.LoopingMediaSource$InfinitelyLoopingTimeline
            r1.<init>(r3)
        L14:
            r0.refreshSourceInfo(r1)
            return
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    public void prepareSourceInternal(com.google.android.exoplayer2.upstream.TransferListener r2) {
            r1 = this;
            super.prepareSourceInternal(r2)
            r2 = 0
            com.google.android.exoplayer2.source.MediaSource r0 = r1.childSource
            r1.prepareChildSource(r2, r0)
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public void releasePeriod(com.google.android.exoplayer2.source.MediaPeriod r2) {
            r1 = this;
            com.google.android.exoplayer2.source.MediaSource r0 = r1.childSource
            r0.releasePeriod(r2)
            java.util.Map<com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.MediaSource$MediaPeriodId> r0 = r1.mediaPeriodToChildMediaPeriodId
            java.lang.Object r2 = r0.remove(r2)
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r2 = (com.google.android.exoplayer2.source.MediaSource.MediaPeriodId) r2
            if (r2 == 0) goto L14
            java.util.Map<com.google.android.exoplayer2.source.MediaSource$MediaPeriodId, com.google.android.exoplayer2.source.MediaSource$MediaPeriodId> r1 = r1.childMediaPeriodIdToMediaPeriodId
            r1.remove(r2)
        L14:
            return
    }
}
