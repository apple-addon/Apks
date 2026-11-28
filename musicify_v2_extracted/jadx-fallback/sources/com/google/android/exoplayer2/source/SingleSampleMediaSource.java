package com.google.android.exoplayer2.source;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class SingleSampleMediaSource extends com.google.android.exoplayer2.source.BaseMediaSource {
    private final com.google.android.exoplayer2.upstream.DataSource.Factory dataSourceFactory;
    private final com.google.android.exoplayer2.upstream.DataSpec dataSpec;
    private final long durationUs;
    private final com.google.android.exoplayer2.Format format;
    private final com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy loadErrorHandlingPolicy;
    private final java.lang.Object tag;
    private final com.google.android.exoplayer2.Timeline timeline;
    private com.google.android.exoplayer2.upstream.TransferListener transferListener;
    private final boolean treatLoadErrorsAsEndOfStream;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.source.SingleSampleMediaSource$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class AnonymousClass1 {
    }

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.Deprecated
    public interface EventListener {
        void onLoadError(int r1, java.io.IOException r2);
    }

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.Deprecated
    public static final class EventListenerWrapper implements com.google.android.exoplayer2.source.MediaSourceEventListener {
        private final com.google.android.exoplayer2.source.SingleSampleMediaSource.EventListener eventListener;
        private final int eventSourceId;

        public EventListenerWrapper(com.google.android.exoplayer2.source.SingleSampleMediaSource.EventListener r1, int r2) {
                r0 = this;
                r0.<init>()
                java.lang.Object r1 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r1)
                com.google.android.exoplayer2.source.SingleSampleMediaSource$EventListener r1 = (com.google.android.exoplayer2.source.SingleSampleMediaSource.EventListener) r1
                r0.eventListener = r1
                r0.eventSourceId = r2
                return
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
        public void onLoadError(int r1, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r2, com.google.android.exoplayer2.source.MediaSourceEventListener.LoadEventInfo r3, com.google.android.exoplayer2.source.MediaSourceEventListener.MediaLoadData r4, java.io.IOException r5, boolean r6) {
                r0 = this;
                com.google.android.exoplayer2.source.SingleSampleMediaSource$EventListener r1 = r0.eventListener
                int r0 = r0.eventSourceId
                r1.onLoadError(r0, r5)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class Factory {
        private final com.google.android.exoplayer2.upstream.DataSource.Factory dataSourceFactory;
        private boolean isCreateCalled;
        private com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy loadErrorHandlingPolicy;
        private java.lang.Object tag;
        private boolean treatLoadErrorsAsEndOfStream;

        public Factory(com.google.android.exoplayer2.upstream.DataSource.Factory r1) {
                r0 = this;
                r0.<init>()
                java.lang.Object r1 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r1)
                com.google.android.exoplayer2.upstream.DataSource$Factory r1 = (com.google.android.exoplayer2.upstream.DataSource.Factory) r1
                r0.dataSourceFactory = r1
                com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy r1 = new com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy
                r1.<init>()
                r0.loadErrorHandlingPolicy = r1
                return
        }

        public com.google.android.exoplayer2.source.SingleSampleMediaSource createMediaSource(android.net.Uri r12, com.google.android.exoplayer2.Format r13, long r14) {
                r11 = this;
                r0 = 1
                r11.isCreateCalled = r0
                com.google.android.exoplayer2.source.SingleSampleMediaSource r1 = new com.google.android.exoplayer2.source.SingleSampleMediaSource
                com.google.android.exoplayer2.upstream.DataSource$Factory r3 = r11.dataSourceFactory
                com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy r7 = r11.loadErrorHandlingPolicy
                boolean r8 = r11.treatLoadErrorsAsEndOfStream
                java.lang.Object r9 = r11.tag
                r10 = 0
                r2 = r12
                r4 = r13
                r5 = r14
                r1.<init>(r2, r3, r4, r5, r7, r8, r9, r10)
                return r1
        }

        @java.lang.Deprecated
        public com.google.android.exoplayer2.source.SingleSampleMediaSource createMediaSource(android.net.Uri r1, com.google.android.exoplayer2.Format r2, long r3, android.os.Handler r5, com.google.android.exoplayer2.source.MediaSourceEventListener r6) {
                r0 = this;
                com.google.android.exoplayer2.source.SingleSampleMediaSource r0 = r0.createMediaSource(r1, r2, r3)
                if (r5 == 0) goto Lb
                if (r6 == 0) goto Lb
                r0.addEventListener(r5, r6)
            Lb:
                return r0
        }

        public com.google.android.exoplayer2.source.SingleSampleMediaSource.Factory setLoadErrorHandlingPolicy(com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy r2) {
                r1 = this;
                boolean r0 = r1.isCreateCalled
                r0 = r0 ^ 1
                com.google.android.exoplayer2.util.Assertions.checkState(r0)
                r1.loadErrorHandlingPolicy = r2
                return r1
        }

        @java.lang.Deprecated
        public com.google.android.exoplayer2.source.SingleSampleMediaSource.Factory setMinLoadableRetryCount(int r2) {
                r1 = this;
                com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy r0 = new com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy
                r0.<init>(r2)
                com.google.android.exoplayer2.source.SingleSampleMediaSource$Factory r1 = r1.setLoadErrorHandlingPolicy(r0)
                return r1
        }

        public com.google.android.exoplayer2.source.SingleSampleMediaSource.Factory setTag(java.lang.Object r2) {
                r1 = this;
                boolean r0 = r1.isCreateCalled
                r0 = r0 ^ 1
                com.google.android.exoplayer2.util.Assertions.checkState(r0)
                r1.tag = r2
                return r1
        }

        public com.google.android.exoplayer2.source.SingleSampleMediaSource.Factory setTreatLoadErrorsAsEndOfStream(boolean r2) {
                r1 = this;
                boolean r0 = r1.isCreateCalled
                r0 = r0 ^ 1
                com.google.android.exoplayer2.util.Assertions.checkState(r0)
                r1.treatLoadErrorsAsEndOfStream = r2
                return r1
        }
    }

    @java.lang.Deprecated
    public SingleSampleMediaSource(android.net.Uri r8, com.google.android.exoplayer2.upstream.DataSource.Factory r9, com.google.android.exoplayer2.Format r10, long r11) {
            r7 = this;
            r6 = 3
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r0.<init>(r1, r2, r3, r4, r6)
            return
    }

    @java.lang.Deprecated
    public SingleSampleMediaSource(android.net.Uri r10, com.google.android.exoplayer2.upstream.DataSource.Factory r11, com.google.android.exoplayer2.Format r12, long r13, int r15) {
            r9 = this;
            com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy r6 = new com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy
            r6.<init>(r15)
            r7 = 0
            r8 = 0
            r0 = r9
            r1 = r10
            r2 = r11
            r3 = r12
            r4 = r13
            r0.<init>(r1, r2, r3, r4, r6, r7, r8)
            return
    }

    @java.lang.Deprecated
    public SingleSampleMediaSource(android.net.Uri r12, com.google.android.exoplayer2.upstream.DataSource.Factory r13, com.google.android.exoplayer2.Format r14, long r15, int r17, android.os.Handler r18, com.google.android.exoplayer2.source.SingleSampleMediaSource.EventListener r19, int r20, boolean r21) {
            r11 = this;
            r0 = r18
            r1 = r19
            com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy r8 = new com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy
            r2 = r17
            r8.<init>(r2)
            r10 = 0
            r2 = r11
            r3 = r12
            r4 = r13
            r5 = r14
            r6 = r15
            r9 = r21
            r2.<init>(r3, r4, r5, r6, r8, r9, r10)
            if (r0 == 0) goto L24
            if (r1 == 0) goto L24
            com.google.android.exoplayer2.source.SingleSampleMediaSource$EventListenerWrapper r12 = new com.google.android.exoplayer2.source.SingleSampleMediaSource$EventListenerWrapper
            r13 = r20
            r12.<init>(r1, r13)
            r11.addEventListener(r0, r12)
        L24:
            return
    }

    private SingleSampleMediaSource(android.net.Uri r9, com.google.android.exoplayer2.upstream.DataSource.Factory r10, com.google.android.exoplayer2.Format r11, long r12, com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy r14, boolean r15, java.lang.Object r16) {
            r8 = this;
            r8.<init>()
            r8.dataSourceFactory = r10
            r8.format = r11
            r8.durationUs = r12
            r8.loadErrorHandlingPolicy = r14
            r8.treatLoadErrorsAsEndOfStream = r15
            r7 = r16
            r8.tag = r7
            com.google.android.exoplayer2.upstream.DataSpec r10 = new com.google.android.exoplayer2.upstream.DataSpec
            r11 = 1
            r10.<init>(r9, r11)
            r8.dataSpec = r10
            com.google.android.exoplayer2.source.SinglePeriodTimeline r0 = new com.google.android.exoplayer2.source.SinglePeriodTimeline
            r5 = 0
            r6 = 0
            r3 = 1
            r4 = 0
            r1 = r12
            r0.<init>(r1, r3, r4, r5, r6, r7)
            r8.timeline = r0
            return
    }

    public /* synthetic */ SingleSampleMediaSource(android.net.Uri r1, com.google.android.exoplayer2.upstream.DataSource.Factory r2, com.google.android.exoplayer2.Format r3, long r4, com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy r6, boolean r7, java.lang.Object r8, com.google.android.exoplayer2.source.SingleSampleMediaSource.AnonymousClass1 r9) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r6, r7, r8)
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public com.google.android.exoplayer2.source.MediaPeriod createPeriod(com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r11, com.google.android.exoplayer2.upstream.Allocator r12, long r13) {
            r10 = this;
            com.google.android.exoplayer2.source.SingleSampleMediaPeriod r0 = new com.google.android.exoplayer2.source.SingleSampleMediaPeriod
            com.google.android.exoplayer2.upstream.DataSpec r1 = r10.dataSpec
            com.google.android.exoplayer2.upstream.DataSource$Factory r2 = r10.dataSourceFactory
            com.google.android.exoplayer2.upstream.TransferListener r3 = r10.transferListener
            com.google.android.exoplayer2.Format r4 = r10.format
            long r5 = r10.durationUs
            com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy r7 = r10.loadErrorHandlingPolicy
            com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r8 = r10.createEventDispatcher(r11)
            boolean r9 = r10.treatLoadErrorsAsEndOfStream
            r0.<init>(r1, r2, r3, r4, r5, r7, r8, r9)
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

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    public void prepareSourceInternal(com.google.android.exoplayer2.upstream.TransferListener r1) {
            r0 = this;
            r0.transferListener = r1
            com.google.android.exoplayer2.Timeline r1 = r0.timeline
            r0.refreshSourceInfo(r1)
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public void releasePeriod(com.google.android.exoplayer2.source.MediaPeriod r1) {
            r0 = this;
            com.google.android.exoplayer2.source.SingleSampleMediaPeriod r1 = (com.google.android.exoplayer2.source.SingleSampleMediaPeriod) r1
            r1.release()
            return
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    public void releaseSourceInternal() {
            r0 = this;
            return
    }
}
