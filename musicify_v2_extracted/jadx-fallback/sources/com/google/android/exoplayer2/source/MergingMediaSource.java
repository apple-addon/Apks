package com.google.android.exoplayer2.source;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class MergingMediaSource extends com.google.android.exoplayer2.source.CompositeMediaSource<java.lang.Integer> {
    private static final int PERIOD_COUNT_UNSET = -1;
    private final com.google.android.exoplayer2.source.CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory;
    private final com.google.android.exoplayer2.source.MediaSource[] mediaSources;
    private com.google.android.exoplayer2.source.MergingMediaSource.IllegalMergeException mergeError;
    private final java.util.ArrayList<com.google.android.exoplayer2.source.MediaSource> pendingTimelineSources;
    private int periodCount;
    private final com.google.android.exoplayer2.Timeline[] timelines;

    /* JADX INFO: compiled from: MusicApp */
    public static final class IllegalMergeException extends java.io.IOException {
        public static final int REASON_PERIOD_COUNT_MISMATCH = 0;
        public final int reason;

        /* JADX INFO: compiled from: MusicApp */
        @java.lang.annotation.Documented
        @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
        public @interface Reason {
        }

        public IllegalMergeException(int r1) {
                r0 = this;
                r0.<init>()
                r0.reason = r1
                return
        }
    }

    public MergingMediaSource(com.google.android.exoplayer2.source.CompositeSequenceableLoaderFactory r2, com.google.android.exoplayer2.source.MediaSource... r3) {
            r1 = this;
            r1.<init>()
            r1.mediaSources = r3
            r1.compositeSequenceableLoaderFactory = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            java.util.List r0 = java.util.Arrays.asList(r3)
            r2.<init>(r0)
            r1.pendingTimelineSources = r2
            r2 = -1
            r1.periodCount = r2
            int r2 = r3.length
            com.google.android.exoplayer2.Timeline[] r2 = new com.google.android.exoplayer2.Timeline[r2]
            r1.timelines = r2
            return
    }

    public MergingMediaSource(com.google.android.exoplayer2.source.MediaSource... r2) {
            r1 = this;
            com.google.android.exoplayer2.source.DefaultCompositeSequenceableLoaderFactory r0 = new com.google.android.exoplayer2.source.DefaultCompositeSequenceableLoaderFactory
            r0.<init>()
            r1.<init>(r0, r2)
            return
    }

    private com.google.android.exoplayer2.source.MergingMediaSource.IllegalMergeException checkTimelineMerges(com.google.android.exoplayer2.Timeline r3) {
            r2 = this;
            int r0 = r2.periodCount
            r1 = -1
            if (r0 != r1) goto Lc
            int r3 = r3.getPeriodCount()
            r2.periodCount = r3
            goto L1b
        Lc:
            int r3 = r3.getPeriodCount()
            int r2 = r2.periodCount
            if (r3 == r2) goto L1b
            com.google.android.exoplayer2.source.MergingMediaSource$IllegalMergeException r2 = new com.google.android.exoplayer2.source.MergingMediaSource$IllegalMergeException
            r3 = 0
            r2.<init>(r3)
            return r2
        L1b:
            r2 = 0
            return r2
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public com.google.android.exoplayer2.source.MediaPeriod createPeriod(com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r7, com.google.android.exoplayer2.upstream.Allocator r8, long r9) {
            r6 = this;
            com.google.android.exoplayer2.source.MediaSource[] r0 = r6.mediaSources
            int r0 = r0.length
            com.google.android.exoplayer2.source.MediaPeriod[] r1 = new com.google.android.exoplayer2.source.MediaPeriod[r0]
            com.google.android.exoplayer2.Timeline[] r2 = r6.timelines
            r3 = 0
            r2 = r2[r3]
            java.lang.Object r4 = r7.periodUid
            int r2 = r2.getIndexOfPeriod(r4)
        L10:
            if (r3 >= r0) goto L2b
            com.google.android.exoplayer2.Timeline[] r4 = r6.timelines
            r4 = r4[r3]
            java.lang.Object r4 = r4.getUidOfPeriod(r2)
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r4 = r7.copyWithPeriodUid(r4)
            com.google.android.exoplayer2.source.MediaSource[] r5 = r6.mediaSources
            r5 = r5[r3]
            com.google.android.exoplayer2.source.MediaPeriod r4 = r5.createPeriod(r4, r8, r9)
            r1[r3] = r4
            int r3 = r3 + 1
            goto L10
        L2b:
            com.google.android.exoplayer2.source.MergingMediaPeriod r7 = new com.google.android.exoplayer2.source.MergingMediaPeriod
            com.google.android.exoplayer2.source.CompositeSequenceableLoaderFactory r6 = r6.compositeSequenceableLoaderFactory
            r7.<init>(r6, r1)
            return r7
    }

    /* JADX INFO: renamed from: getMediaPeriodIdForChildMediaPeriodId, reason: avoid collision after fix types in other method */
    public com.google.android.exoplayer2.source.MediaSource.MediaPeriodId getMediaPeriodIdForChildMediaPeriodId2(java.lang.Integer r1, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r2) {
            r0 = this;
            int r0 = r1.intValue()
            if (r0 != 0) goto L7
            return r2
        L7:
            r0 = 0
            return r0
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource
    public /* bridge */ /* synthetic */ com.google.android.exoplayer2.source.MediaSource.MediaPeriodId getMediaPeriodIdForChildMediaPeriodId(java.lang.Integer r1, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r2) {
            r0 = this;
            java.lang.Integer r1 = (java.lang.Integer) r1
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r0 = r0.getMediaPeriodIdForChildMediaPeriodId2(r1, r2)
            return r0
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public java.lang.Object getTag() {
            r1 = this;
            com.google.android.exoplayer2.source.MediaSource[] r1 = r1.mediaSources
            int r0 = r1.length
            if (r0 <= 0) goto Ld
            r0 = 0
            r1 = r1[r0]
            java.lang.Object r1 = r1.getTag()
            return r1
        Ld:
            r1 = 0
            return r1
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.MediaSource
    public void maybeThrowSourceInfoRefreshError() throws java.io.IOException {
            r1 = this;
            com.google.android.exoplayer2.source.MergingMediaSource$IllegalMergeException r0 = r1.mergeError
            if (r0 != 0) goto L8
            super.maybeThrowSourceInfoRefreshError()
            return
        L8:
            throw r0
    }

    /* JADX INFO: renamed from: onChildSourceInfoRefreshed, reason: avoid collision after fix types in other method */
    public void onChildSourceInfoRefreshed2(java.lang.Integer r2, com.google.android.exoplayer2.source.MediaSource r3, com.google.android.exoplayer2.Timeline r4) {
            r1 = this;
            com.google.android.exoplayer2.source.MergingMediaSource$IllegalMergeException r0 = r1.mergeError
            if (r0 != 0) goto La
            com.google.android.exoplayer2.source.MergingMediaSource$IllegalMergeException r0 = r1.checkTimelineMerges(r4)
            r1.mergeError = r0
        La:
            com.google.android.exoplayer2.source.MergingMediaSource$IllegalMergeException r0 = r1.mergeError
            if (r0 == 0) goto Lf
            goto L2c
        Lf:
            java.util.ArrayList<com.google.android.exoplayer2.source.MediaSource> r0 = r1.pendingTimelineSources
            r0.remove(r3)
            com.google.android.exoplayer2.Timeline[] r3 = r1.timelines
            int r2 = r2.intValue()
            r3[r2] = r4
            java.util.ArrayList<com.google.android.exoplayer2.source.MediaSource> r2 = r1.pendingTimelineSources
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L2c
            com.google.android.exoplayer2.Timeline[] r2 = r1.timelines
            r3 = 0
            r2 = r2[r3]
            r1.refreshSourceInfo(r2)
        L2c:
            return
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource
    public /* bridge */ /* synthetic */ void onChildSourceInfoRefreshed(java.lang.Integer r1, com.google.android.exoplayer2.source.MediaSource r2, com.google.android.exoplayer2.Timeline r3) {
            r0 = this;
            java.lang.Integer r1 = (java.lang.Integer) r1
            r0.onChildSourceInfoRefreshed2(r1, r2, r3)
            return
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    public void prepareSourceInternal(com.google.android.exoplayer2.upstream.TransferListener r3) {
            r2 = this;
            super.prepareSourceInternal(r3)
            r3 = 0
        L4:
            com.google.android.exoplayer2.source.MediaSource[] r0 = r2.mediaSources
            int r0 = r0.length
            if (r3 >= r0) goto L17
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            com.google.android.exoplayer2.source.MediaSource[] r1 = r2.mediaSources
            r1 = r1[r3]
            r2.prepareChildSource(r0, r1)
            int r3 = r3 + 1
            goto L4
        L17:
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public void releasePeriod(com.google.android.exoplayer2.source.MediaPeriod r4) {
            r3 = this;
            com.google.android.exoplayer2.source.MergingMediaPeriod r4 = (com.google.android.exoplayer2.source.MergingMediaPeriod) r4
            r0 = 0
        L3:
            com.google.android.exoplayer2.source.MediaSource[] r1 = r3.mediaSources
            int r2 = r1.length
            if (r0 >= r2) goto L14
            r1 = r1[r0]
            com.google.android.exoplayer2.source.MediaPeriod[] r2 = r4.periods
            r2 = r2[r0]
            r1.releasePeriod(r2)
            int r0 = r0 + 1
            goto L3
        L14:
            return
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    public void releaseSourceInternal() {
            r2 = this;
            super.releaseSourceInternal()
            com.google.android.exoplayer2.Timeline[] r0 = r2.timelines
            r1 = 0
            java.util.Arrays.fill(r0, r1)
            r0 = -1
            r2.periodCount = r0
            r2.mergeError = r1
            java.util.ArrayList<com.google.android.exoplayer2.source.MediaSource> r0 = r2.pendingTimelineSources
            r0.clear()
            java.util.ArrayList<com.google.android.exoplayer2.source.MediaSource> r0 = r2.pendingTimelineSources
            com.google.android.exoplayer2.source.MediaSource[] r2 = r2.mediaSources
            java.util.Collections.addAll(r0, r2)
            return
    }
}
