package com.google.android.exoplayer2.source;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@java.lang.Deprecated
public final class ExtractorMediaSource extends com.google.android.exoplayer2.source.CompositeMediaSource<java.lang.Void> {

    @java.lang.Deprecated
    public static final int DEFAULT_LOADING_CHECK_INTERVAL_BYTES = 1048576;
    private final com.google.android.exoplayer2.source.ProgressiveMediaSource progressiveMediaSource;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.source.ExtractorMediaSource$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class AnonymousClass1 {
    }

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.Deprecated
    public interface EventListener {
        void onLoadError(java.io.IOException r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.Deprecated
    public static final class EventListenerWrapper implements com.google.android.exoplayer2.source.MediaSourceEventListener {
        private final com.google.android.exoplayer2.source.ExtractorMediaSource.EventListener eventListener;

        public EventListenerWrapper(com.google.android.exoplayer2.source.ExtractorMediaSource.EventListener r1) {
                r0 = this;
                r0.<init>()
                java.lang.Object r1 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r1)
                com.google.android.exoplayer2.source.ExtractorMediaSource$EventListener r1 = (com.google.android.exoplayer2.source.ExtractorMediaSource.EventListener) r1
                r0.eventListener = r1
                return
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
        public void onLoadError(int r1, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r2, com.google.android.exoplayer2.source.MediaSourceEventListener.LoadEventInfo r3, com.google.android.exoplayer2.source.MediaSourceEventListener.MediaLoadData r4, java.io.IOException r5, boolean r6) {
                r0 = this;
                com.google.android.exoplayer2.source.ExtractorMediaSource$EventListener r0 = r0.eventListener
                r0.onLoadError(r5)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.Deprecated
    public static final class Factory implements com.google.android.exoplayer2.source.MediaSourceFactory {
        private int continueLoadingCheckIntervalBytes;
        private java.lang.String customCacheKey;
        private final com.google.android.exoplayer2.upstream.DataSource.Factory dataSourceFactory;
        private com.google.android.exoplayer2.extractor.ExtractorsFactory extractorsFactory;
        private boolean isCreateCalled;
        private com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy loadErrorHandlingPolicy;
        private java.lang.Object tag;

        public Factory(com.google.android.exoplayer2.upstream.DataSource.Factory r1) {
                r0 = this;
                r0.<init>()
                r0.dataSourceFactory = r1
                com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy r1 = new com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy
                r1.<init>()
                r0.loadErrorHandlingPolicy = r1
                r1 = 1048576(0x100000, float:1.469368E-39)
                r0.continueLoadingCheckIntervalBytes = r1
                return
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceFactory
        public com.google.android.exoplayer2.source.ExtractorMediaSource createMediaSource(android.net.Uri r11) {
                r10 = this;
                r0 = 1
                r10.isCreateCalled = r0
                com.google.android.exoplayer2.extractor.ExtractorsFactory r0 = r10.extractorsFactory
                if (r0 != 0) goto Le
                com.google.android.exoplayer2.extractor.DefaultExtractorsFactory r0 = new com.google.android.exoplayer2.extractor.DefaultExtractorsFactory
                r0.<init>()
                r10.extractorsFactory = r0
            Le:
                com.google.android.exoplayer2.source.ExtractorMediaSource r1 = new com.google.android.exoplayer2.source.ExtractorMediaSource
                com.google.android.exoplayer2.upstream.DataSource$Factory r3 = r10.dataSourceFactory
                com.google.android.exoplayer2.extractor.ExtractorsFactory r4 = r10.extractorsFactory
                com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy r5 = r10.loadErrorHandlingPolicy
                java.lang.String r6 = r10.customCacheKey
                int r7 = r10.continueLoadingCheckIntervalBytes
                java.lang.Object r8 = r10.tag
                r9 = 0
                r2 = r11
                r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
                return r1
        }

        @java.lang.Deprecated
        public com.google.android.exoplayer2.source.ExtractorMediaSource createMediaSource(android.net.Uri r1, android.os.Handler r2, com.google.android.exoplayer2.source.MediaSourceEventListener r3) {
                r0 = this;
                com.google.android.exoplayer2.source.ExtractorMediaSource r0 = r0.createMediaSource(r1)
                if (r2 == 0) goto Lb
                if (r3 == 0) goto Lb
                r0.addEventListener(r2, r3)
            Lb:
                return r0
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceFactory
        public /* bridge */ /* synthetic */ com.google.android.exoplayer2.source.MediaSource createMediaSource(android.net.Uri r1) {
                r0 = this;
                com.google.android.exoplayer2.source.ExtractorMediaSource r0 = r0.createMediaSource(r1)
                return r0
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceFactory
        public int[] getSupportedTypes() {
                r0 = this;
                r0 = 3
                int[] r0 = new int[]{r0}
                return r0
        }

        public com.google.android.exoplayer2.source.ExtractorMediaSource.Factory setContinueLoadingCheckIntervalBytes(int r2) {
                r1 = this;
                boolean r0 = r1.isCreateCalled
                r0 = r0 ^ 1
                com.google.android.exoplayer2.util.Assertions.checkState(r0)
                r1.continueLoadingCheckIntervalBytes = r2
                return r1
        }

        public com.google.android.exoplayer2.source.ExtractorMediaSource.Factory setCustomCacheKey(java.lang.String r2) {
                r1 = this;
                boolean r0 = r1.isCreateCalled
                r0 = r0 ^ 1
                com.google.android.exoplayer2.util.Assertions.checkState(r0)
                r1.customCacheKey = r2
                return r1
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceFactory
        @java.lang.Deprecated
        public com.google.android.exoplayer2.source.ExtractorMediaSource.Factory setDrmSessionManager(com.google.android.exoplayer2.drm.DrmSessionManager<?> r1) {
                r0 = this;
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                r0.<init>()
                throw r0
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceFactory
        @java.lang.Deprecated
        public /* bridge */ /* synthetic */ com.google.android.exoplayer2.source.MediaSourceFactory setDrmSessionManager(com.google.android.exoplayer2.drm.DrmSessionManager r1) {
                r0 = this;
                com.google.android.exoplayer2.source.ExtractorMediaSource$Factory r0 = r0.setDrmSessionManager(r1)
                return r0
        }

        public com.google.android.exoplayer2.source.ExtractorMediaSource.Factory setExtractorsFactory(com.google.android.exoplayer2.extractor.ExtractorsFactory r2) {
                r1 = this;
                boolean r0 = r1.isCreateCalled
                r0 = r0 ^ 1
                com.google.android.exoplayer2.util.Assertions.checkState(r0)
                r1.extractorsFactory = r2
                return r1
        }

        public com.google.android.exoplayer2.source.ExtractorMediaSource.Factory setLoadErrorHandlingPolicy(com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy r2) {
                r1 = this;
                boolean r0 = r1.isCreateCalled
                r0 = r0 ^ 1
                com.google.android.exoplayer2.util.Assertions.checkState(r0)
                r1.loadErrorHandlingPolicy = r2
                return r1
        }

        @java.lang.Deprecated
        public com.google.android.exoplayer2.source.ExtractorMediaSource.Factory setMinLoadableRetryCount(int r2) {
                r1 = this;
                com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy r0 = new com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy
                r0.<init>(r2)
                com.google.android.exoplayer2.source.ExtractorMediaSource$Factory r1 = r1.setLoadErrorHandlingPolicy(r0)
                return r1
        }

        public com.google.android.exoplayer2.source.ExtractorMediaSource.Factory setTag(java.lang.Object r2) {
                r1 = this;
                boolean r0 = r1.isCreateCalled
                r0 = r0 ^ 1
                com.google.android.exoplayer2.util.Assertions.checkState(r0)
                r1.tag = r2
                return r1
        }
    }

    @java.lang.Deprecated
    public ExtractorMediaSource(android.net.Uri r8, com.google.android.exoplayer2.upstream.DataSource.Factory r9, com.google.android.exoplayer2.extractor.ExtractorsFactory r10, android.os.Handler r11, com.google.android.exoplayer2.source.ExtractorMediaSource.EventListener r12) {
            r7 = this;
            r6 = 0
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    @java.lang.Deprecated
    public ExtractorMediaSource(android.net.Uri r9, com.google.android.exoplayer2.upstream.DataSource.Factory r10, com.google.android.exoplayer2.extractor.ExtractorsFactory r11, android.os.Handler r12, com.google.android.exoplayer2.source.ExtractorMediaSource.EventListener r13, java.lang.String r14) {
            r8 = this;
            r7 = 1048576(0x100000, float:1.469368E-39)
            r0 = r8
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return
    }

    @java.lang.Deprecated
    public ExtractorMediaSource(android.net.Uri r9, com.google.android.exoplayer2.upstream.DataSource.Factory r10, com.google.android.exoplayer2.extractor.ExtractorsFactory r11, android.os.Handler r12, com.google.android.exoplayer2.source.ExtractorMediaSource.EventListener r13, java.lang.String r14, int r15) {
            r8 = this;
            com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy r4 = new com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy
            r4.<init>()
            r7 = 0
            r0 = r8
            r1 = r9
            r2 = r10
            r3 = r11
            r5 = r14
            r6 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            if (r13 == 0) goto L1b
            if (r12 == 0) goto L1b
            com.google.android.exoplayer2.source.ExtractorMediaSource$EventListenerWrapper r8 = new com.google.android.exoplayer2.source.ExtractorMediaSource$EventListenerWrapper
            r8.<init>(r13)
            r0.addEventListener(r12, r8)
        L1b:
            return
    }

    private ExtractorMediaSource(android.net.Uri r10, com.google.android.exoplayer2.upstream.DataSource.Factory r11, com.google.android.exoplayer2.extractor.ExtractorsFactory r12, com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy r13, java.lang.String r14, int r15, java.lang.Object r16) {
            r9 = this;
            r9.<init>()
            com.google.android.exoplayer2.source.ProgressiveMediaSource r0 = new com.google.android.exoplayer2.source.ProgressiveMediaSource
            com.google.android.exoplayer2.drm.DrmSessionManager r4 = com.google.android.exoplayer2.drm.DrmSessionManager.getDummyDrmSessionManager()
            r1 = r10
            r2 = r11
            r3 = r12
            r5 = r13
            r6 = r14
            r7 = r15
            r8 = r16
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.progressiveMediaSource = r0
            return
    }

    public /* synthetic */ ExtractorMediaSource(android.net.Uri r1, com.google.android.exoplayer2.upstream.DataSource.Factory r2, com.google.android.exoplayer2.extractor.ExtractorsFactory r3, com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy r4, java.lang.String r5, int r6, java.lang.Object r7, com.google.android.exoplayer2.source.ExtractorMediaSource.AnonymousClass1 r8) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public com.google.android.exoplayer2.source.MediaPeriod createPeriod(com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r1, com.google.android.exoplayer2.upstream.Allocator r2, long r3) {
            r0 = this;
            com.google.android.exoplayer2.source.ProgressiveMediaSource r0 = r0.progressiveMediaSource
            com.google.android.exoplayer2.source.MediaPeriod r0 = r0.createPeriod(r1, r2, r3)
            return r0
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public java.lang.Object getTag() {
            r0 = this;
            com.google.android.exoplayer2.source.ProgressiveMediaSource r0 = r0.progressiveMediaSource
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
            r0.refreshSourceInfo(r3)
            return
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    public void prepareSourceInternal(com.google.android.exoplayer2.upstream.TransferListener r2) {
            r1 = this;
            super.prepareSourceInternal(r2)
            r2 = 0
            com.google.android.exoplayer2.source.ProgressiveMediaSource r0 = r1.progressiveMediaSource
            r1.prepareChildSource(r2, r0)
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public void releasePeriod(com.google.android.exoplayer2.source.MediaPeriod r1) {
            r0 = this;
            com.google.android.exoplayer2.source.ProgressiveMediaSource r0 = r0.progressiveMediaSource
            r0.releasePeriod(r1)
            return
    }
}
