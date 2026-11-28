package com.google.android.exoplayer2.source;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ProgressiveMediaSource extends com.google.android.exoplayer2.source.BaseMediaSource implements com.google.android.exoplayer2.source.ProgressiveMediaPeriod.Listener {
    public static final int DEFAULT_LOADING_CHECK_INTERVAL_BYTES = 1048576;
    private final int continueLoadingCheckIntervalBytes;
    private final java.lang.String customCacheKey;
    private final com.google.android.exoplayer2.upstream.DataSource.Factory dataSourceFactory;
    private final com.google.android.exoplayer2.drm.DrmSessionManager<?> drmSessionManager;
    private final com.google.android.exoplayer2.extractor.ExtractorsFactory extractorsFactory;
    private final com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy loadableLoadErrorHandlingPolicy;
    private final java.lang.Object tag;
    private long timelineDurationUs;
    private boolean timelineIsLive;
    private boolean timelineIsSeekable;
    private com.google.android.exoplayer2.upstream.TransferListener transferListener;
    private final android.net.Uri uri;

    /* JADX INFO: compiled from: MusicApp */
    public static final class Factory implements com.google.android.exoplayer2.source.MediaSourceFactory {
        private int continueLoadingCheckIntervalBytes;
        private java.lang.String customCacheKey;
        private final com.google.android.exoplayer2.upstream.DataSource.Factory dataSourceFactory;
        private com.google.android.exoplayer2.drm.DrmSessionManager<?> drmSessionManager;
        private com.google.android.exoplayer2.extractor.ExtractorsFactory extractorsFactory;
        private boolean isCreateCalled;
        private com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy loadErrorHandlingPolicy;
        private java.lang.Object tag;

        public Factory(com.google.android.exoplayer2.upstream.DataSource.Factory r2) {
                r1 = this;
                com.google.android.exoplayer2.extractor.DefaultExtractorsFactory r0 = new com.google.android.exoplayer2.extractor.DefaultExtractorsFactory
                r0.<init>()
                r1.<init>(r2, r0)
                return
        }

        public Factory(com.google.android.exoplayer2.upstream.DataSource.Factory r1, com.google.android.exoplayer2.extractor.ExtractorsFactory r2) {
                r0 = this;
                r0.<init>()
                r0.dataSourceFactory = r1
                r0.extractorsFactory = r2
                com.google.android.exoplayer2.drm.DrmSessionManager r1 = com.google.android.exoplayer2.drm.DrmSessionManager.getDummyDrmSessionManager()
                r0.drmSessionManager = r1
                com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy r1 = new com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy
                r1.<init>()
                r0.loadErrorHandlingPolicy = r1
                r1 = 1048576(0x100000, float:1.469368E-39)
                r0.continueLoadingCheckIntervalBytes = r1
                return
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceFactory
        public /* bridge */ /* synthetic */ com.google.android.exoplayer2.source.MediaSource createMediaSource(android.net.Uri r1) {
                r0 = this;
                com.google.android.exoplayer2.source.ProgressiveMediaSource r0 = r0.createMediaSource(r1)
                return r0
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceFactory
        public com.google.android.exoplayer2.source.ProgressiveMediaSource createMediaSource(android.net.Uri r11) {
                r10 = this;
                r0 = 1
                r10.isCreateCalled = r0
                com.google.android.exoplayer2.source.ProgressiveMediaSource r1 = new com.google.android.exoplayer2.source.ProgressiveMediaSource
                com.google.android.exoplayer2.upstream.DataSource$Factory r3 = r10.dataSourceFactory
                com.google.android.exoplayer2.extractor.ExtractorsFactory r4 = r10.extractorsFactory
                com.google.android.exoplayer2.drm.DrmSessionManager<?> r5 = r10.drmSessionManager
                com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy r6 = r10.loadErrorHandlingPolicy
                java.lang.String r7 = r10.customCacheKey
                int r8 = r10.continueLoadingCheckIntervalBytes
                java.lang.Object r9 = r10.tag
                r2 = r11
                r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
                return r1
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceFactory
        public int[] getSupportedTypes() {
                r0 = this;
                r0 = 3
                int[] r0 = new int[]{r0}
                return r0
        }

        public com.google.android.exoplayer2.source.ProgressiveMediaSource.Factory setContinueLoadingCheckIntervalBytes(int r2) {
                r1 = this;
                boolean r0 = r1.isCreateCalled
                r0 = r0 ^ 1
                com.google.android.exoplayer2.util.Assertions.checkState(r0)
                r1.continueLoadingCheckIntervalBytes = r2
                return r1
        }

        public com.google.android.exoplayer2.source.ProgressiveMediaSource.Factory setCustomCacheKey(java.lang.String r2) {
                r1 = this;
                boolean r0 = r1.isCreateCalled
                r0 = r0 ^ 1
                com.google.android.exoplayer2.util.Assertions.checkState(r0)
                r1.customCacheKey = r2
                return r1
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceFactory
        public /* bridge */ /* synthetic */ com.google.android.exoplayer2.source.MediaSourceFactory setDrmSessionManager(com.google.android.exoplayer2.drm.DrmSessionManager r1) {
                r0 = this;
                com.google.android.exoplayer2.source.ProgressiveMediaSource$Factory r0 = r0.setDrmSessionManager(r1)
                return r0
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceFactory
        public com.google.android.exoplayer2.source.ProgressiveMediaSource.Factory setDrmSessionManager(com.google.android.exoplayer2.drm.DrmSessionManager<?> r2) {
                r1 = this;
                boolean r0 = r1.isCreateCalled
                r0 = r0 ^ 1
                com.google.android.exoplayer2.util.Assertions.checkState(r0)
                r1.drmSessionManager = r2
                return r1
        }

        @java.lang.Deprecated
        public com.google.android.exoplayer2.source.ProgressiveMediaSource.Factory setExtractorsFactory(com.google.android.exoplayer2.extractor.ExtractorsFactory r2) {
                r1 = this;
                boolean r0 = r1.isCreateCalled
                r0 = r0 ^ 1
                com.google.android.exoplayer2.util.Assertions.checkState(r0)
                r1.extractorsFactory = r2
                return r1
        }

        public com.google.android.exoplayer2.source.ProgressiveMediaSource.Factory setLoadErrorHandlingPolicy(com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy r2) {
                r1 = this;
                boolean r0 = r1.isCreateCalled
                r0 = r0 ^ 1
                com.google.android.exoplayer2.util.Assertions.checkState(r0)
                r1.loadErrorHandlingPolicy = r2
                return r1
        }

        public com.google.android.exoplayer2.source.ProgressiveMediaSource.Factory setTag(java.lang.Object r2) {
                r1 = this;
                boolean r0 = r1.isCreateCalled
                r0 = r0 ^ 1
                com.google.android.exoplayer2.util.Assertions.checkState(r0)
                r1.tag = r2
                return r1
        }
    }

    public ProgressiveMediaSource(android.net.Uri r1, com.google.android.exoplayer2.upstream.DataSource.Factory r2, com.google.android.exoplayer2.extractor.ExtractorsFactory r3, com.google.android.exoplayer2.drm.DrmSessionManager<?> r4, com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy r5, java.lang.String r6, int r7, java.lang.Object r8) {
            r0 = this;
            r0.<init>()
            r0.uri = r1
            r0.dataSourceFactory = r2
            r0.extractorsFactory = r3
            r0.drmSessionManager = r4
            r0.loadableLoadErrorHandlingPolicy = r5
            r0.customCacheKey = r6
            r0.continueLoadingCheckIntervalBytes = r7
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r0.timelineDurationUs = r1
            r0.tag = r8
            return
    }

    private void notifySourceInfoRefreshed(long r9, boolean r11, boolean r12) {
            r8 = this;
            r8.timelineDurationUs = r9
            r8.timelineIsSeekable = r11
            r8.timelineIsLive = r12
            com.google.android.exoplayer2.source.SinglePeriodTimeline r0 = new com.google.android.exoplayer2.source.SinglePeriodTimeline
            long r1 = r8.timelineDurationUs
            boolean r3 = r8.timelineIsSeekable
            boolean r5 = r8.timelineIsLive
            r6 = 0
            java.lang.Object r7 = r8.tag
            r4 = 0
            r0.<init>(r1, r3, r4, r5, r6, r7)
            r8.refreshSourceInfo(r0)
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public com.google.android.exoplayer2.source.MediaPeriod createPeriod(com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r12, com.google.android.exoplayer2.upstream.Allocator r13, long r14) {
            r11 = this;
            com.google.android.exoplayer2.upstream.DataSource$Factory r14 = r11.dataSourceFactory
            com.google.android.exoplayer2.upstream.DataSource r2 = r14.createDataSource()
            com.google.android.exoplayer2.upstream.TransferListener r14 = r11.transferListener
            if (r14 == 0) goto Ld
            r2.addTransferListener(r14)
        Ld:
            com.google.android.exoplayer2.source.ProgressiveMediaPeriod r0 = new com.google.android.exoplayer2.source.ProgressiveMediaPeriod
            android.net.Uri r1 = r11.uri
            com.google.android.exoplayer2.extractor.ExtractorsFactory r14 = r11.extractorsFactory
            com.google.android.exoplayer2.extractor.Extractor[] r3 = r14.mo2createExtractors()
            com.google.android.exoplayer2.drm.DrmSessionManager<?> r4 = r11.drmSessionManager
            com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy r5 = r11.loadableLoadErrorHandlingPolicy
            com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r6 = r11.createEventDispatcher(r12)
            java.lang.String r9 = r11.customCacheKey
            int r10 = r11.continueLoadingCheckIntervalBytes
            r7 = r11
            r8 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return r0
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public java.lang.Object getTag() {
            r0 = this;
            java.lang.Object r0 = r0.tag
            return r0
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public void maybeThrowSourceInfoRefreshError() throws java.io.IOException {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.source.ProgressiveMediaPeriod.Listener
    public void onSourceInfoRefreshed(long r3, boolean r5, boolean r6) {
            r2 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 != 0) goto Lb
            long r3 = r2.timelineDurationUs
        Lb:
            long r0 = r2.timelineDurationUs
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 != 0) goto L1a
            boolean r0 = r2.timelineIsSeekable
            if (r0 != r5) goto L1a
            boolean r0 = r2.timelineIsLive
            if (r0 != r6) goto L1a
            return
        L1a:
            r2.notifySourceInfoRefreshed(r3, r5, r6)
            return
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    public void prepareSourceInternal(com.google.android.exoplayer2.upstream.TransferListener r4) {
            r3 = this;
            r3.transferListener = r4
            com.google.android.exoplayer2.drm.DrmSessionManager<?> r4 = r3.drmSessionManager
            r4.prepare()
            long r0 = r3.timelineDurationUs
            boolean r4 = r3.timelineIsSeekable
            boolean r2 = r3.timelineIsLive
            r3.notifySourceInfoRefreshed(r0, r4, r2)
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public void releasePeriod(com.google.android.exoplayer2.source.MediaPeriod r1) {
            r0 = this;
            com.google.android.exoplayer2.source.ProgressiveMediaPeriod r1 = (com.google.android.exoplayer2.source.ProgressiveMediaPeriod) r1
            r1.release()
            return
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    public void releaseSourceInternal() {
            r0 = this;
            com.google.android.exoplayer2.drm.DrmSessionManager<?> r0 = r0.drmSessionManager
            r0.release()
            return
    }
}
