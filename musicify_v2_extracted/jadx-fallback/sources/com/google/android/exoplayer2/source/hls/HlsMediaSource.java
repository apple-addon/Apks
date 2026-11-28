package com.google.android.exoplayer2.source.hls;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class HlsMediaSource extends com.google.android.exoplayer2.source.BaseMediaSource implements com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.PrimaryPlaylistListener {
    public static final int METADATA_TYPE_EMSG = 3;
    public static final int METADATA_TYPE_ID3 = 1;
    private final boolean allowChunklessPreparation;
    private final com.google.android.exoplayer2.source.CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory;
    private final com.google.android.exoplayer2.source.hls.HlsDataSourceFactory dataSourceFactory;
    private final com.google.android.exoplayer2.drm.DrmSessionManager<?> drmSessionManager;
    private final com.google.android.exoplayer2.source.hls.HlsExtractorFactory extractorFactory;
    private final com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy loadErrorHandlingPolicy;
    private final android.net.Uri manifestUri;
    private com.google.android.exoplayer2.upstream.TransferListener mediaTransferListener;
    private final int metadataType;
    private final com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker playlistTracker;
    private final java.lang.Object tag;
    private final boolean useSessionKeys;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.source.hls.HlsMediaSource$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class AnonymousClass1 {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class Factory implements com.google.android.exoplayer2.source.MediaSourceFactory {
        private boolean allowChunklessPreparation;
        private com.google.android.exoplayer2.source.CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory;
        private com.google.android.exoplayer2.drm.DrmSessionManager<?> drmSessionManager;
        private com.google.android.exoplayer2.source.hls.HlsExtractorFactory extractorFactory;
        private final com.google.android.exoplayer2.source.hls.HlsDataSourceFactory hlsDataSourceFactory;
        private boolean isCreateCalled;
        private com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy loadErrorHandlingPolicy;
        private int metadataType;
        private com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParserFactory playlistParserFactory;
        private com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.Factory playlistTrackerFactory;
        private java.util.List<com.google.android.exoplayer2.offline.StreamKey> streamKeys;
        private java.lang.Object tag;
        private boolean useSessionKeys;

        public Factory(com.google.android.exoplayer2.source.hls.HlsDataSourceFactory r1) {
                r0 = this;
                r0.<init>()
                java.lang.Object r1 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r1)
                com.google.android.exoplayer2.source.hls.HlsDataSourceFactory r1 = (com.google.android.exoplayer2.source.hls.HlsDataSourceFactory) r1
                r0.hlsDataSourceFactory = r1
                com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistParserFactory r1 = new com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistParserFactory
                r1.<init>()
                r0.playlistParserFactory = r1
                com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker$Factory r1 = com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker.FACTORY
                r0.playlistTrackerFactory = r1
                com.google.android.exoplayer2.source.hls.HlsExtractorFactory r1 = com.google.android.exoplayer2.source.hls.HlsExtractorFactory.DEFAULT
                r0.extractorFactory = r1
                com.google.android.exoplayer2.drm.DrmSessionManager r1 = com.google.android.exoplayer2.drm.DrmSessionManagerFactory.getDummyDrmSessionManager()
                r0.drmSessionManager = r1
                com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy r1 = new com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy
                r1.<init>()
                r0.loadErrorHandlingPolicy = r1
                com.google.android.exoplayer2.source.DefaultCompositeSequenceableLoaderFactory r1 = new com.google.android.exoplayer2.source.DefaultCompositeSequenceableLoaderFactory
                r1.<init>()
                r0.compositeSequenceableLoaderFactory = r1
                r1 = 1
                r0.metadataType = r1
                return
        }

        public Factory(com.google.android.exoplayer2.upstream.DataSource.Factory r2) {
                r1 = this;
                com.google.android.exoplayer2.source.hls.DefaultHlsDataSourceFactory r0 = new com.google.android.exoplayer2.source.hls.DefaultHlsDataSourceFactory
                r0.<init>(r2)
                r1.<init>(r0)
                return
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceFactory
        public /* bridge */ /* synthetic */ com.google.android.exoplayer2.source.MediaSource createMediaSource(android.net.Uri r1) {
                r0 = this;
                com.google.android.exoplayer2.source.hls.HlsMediaSource r0 = r0.createMediaSource(r1)
                return r0
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceFactory
        public com.google.android.exoplayer2.source.hls.HlsMediaSource createMediaSource(android.net.Uri r18) {
                r17 = this;
                r0 = r17
                r1 = 1
                r0.isCreateCalled = r1
                java.util.List<com.google.android.exoplayer2.offline.StreamKey> r1 = r0.streamKeys
                if (r1 == 0) goto L12
                com.google.android.exoplayer2.source.hls.playlist.FilteringHlsPlaylistParserFactory r2 = new com.google.android.exoplayer2.source.hls.playlist.FilteringHlsPlaylistParserFactory
                com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParserFactory r3 = r0.playlistParserFactory
                r2.<init>(r3, r1)
                r0.playlistParserFactory = r2
            L12:
                com.google.android.exoplayer2.source.hls.HlsMediaSource r4 = new com.google.android.exoplayer2.source.hls.HlsMediaSource
                com.google.android.exoplayer2.source.hls.HlsDataSourceFactory r6 = r0.hlsDataSourceFactory
                com.google.android.exoplayer2.source.hls.HlsExtractorFactory r7 = r0.extractorFactory
                com.google.android.exoplayer2.source.CompositeSequenceableLoaderFactory r8 = r0.compositeSequenceableLoaderFactory
                com.google.android.exoplayer2.drm.DrmSessionManager<?> r9 = r0.drmSessionManager
                com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy r10 = r0.loadErrorHandlingPolicy
                com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker$Factory r1 = r0.playlistTrackerFactory
                com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParserFactory r2 = r0.playlistParserFactory
                com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker r11 = r1.createTracker(r6, r10, r2)
                boolean r12 = r0.allowChunklessPreparation
                int r13 = r0.metadataType
                boolean r14 = r0.useSessionKeys
                java.lang.Object r15 = r0.tag
                r16 = 0
                r5 = r18
                r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
                return r4
        }

        @java.lang.Deprecated
        public com.google.android.exoplayer2.source.hls.HlsMediaSource createMediaSource(android.net.Uri r1, android.os.Handler r2, com.google.android.exoplayer2.source.MediaSourceEventListener r3) {
                r0 = this;
                com.google.android.exoplayer2.source.hls.HlsMediaSource r0 = r0.createMediaSource(r1)
                if (r2 == 0) goto Lb
                if (r3 == 0) goto Lb
                r0.addEventListener(r2, r3)
            Lb:
                return r0
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceFactory
        public int[] getSupportedTypes() {
                r0 = this;
                r0 = 2
                int[] r0 = new int[]{r0}
                return r0
        }

        public com.google.android.exoplayer2.source.hls.HlsMediaSource.Factory setAllowChunklessPreparation(boolean r2) {
                r1 = this;
                boolean r0 = r1.isCreateCalled
                r0 = r0 ^ 1
                com.google.android.exoplayer2.util.Assertions.checkState(r0)
                r1.allowChunklessPreparation = r2
                return r1
        }

        public com.google.android.exoplayer2.source.hls.HlsMediaSource.Factory setCompositeSequenceableLoaderFactory(com.google.android.exoplayer2.source.CompositeSequenceableLoaderFactory r2) {
                r1 = this;
                boolean r0 = r1.isCreateCalled
                r0 = r0 ^ 1
                com.google.android.exoplayer2.util.Assertions.checkState(r0)
                java.lang.Object r2 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r2)
                com.google.android.exoplayer2.source.CompositeSequenceableLoaderFactory r2 = (com.google.android.exoplayer2.source.CompositeSequenceableLoaderFactory) r2
                r1.compositeSequenceableLoaderFactory = r2
                return r1
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceFactory
        public /* bridge */ /* synthetic */ com.google.android.exoplayer2.source.MediaSourceFactory setDrmSessionManager(com.google.android.exoplayer2.drm.DrmSessionManager r1) {
                r0 = this;
                com.google.android.exoplayer2.source.hls.HlsMediaSource$Factory r0 = r0.setDrmSessionManager(r1)
                return r0
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceFactory
        public com.google.android.exoplayer2.source.hls.HlsMediaSource.Factory setDrmSessionManager(com.google.android.exoplayer2.drm.DrmSessionManager<?> r2) {
                r1 = this;
                boolean r0 = r1.isCreateCalled
                r0 = r0 ^ 1
                com.google.android.exoplayer2.util.Assertions.checkState(r0)
                r1.drmSessionManager = r2
                return r1
        }

        public com.google.android.exoplayer2.source.hls.HlsMediaSource.Factory setExtractorFactory(com.google.android.exoplayer2.source.hls.HlsExtractorFactory r2) {
                r1 = this;
                boolean r0 = r1.isCreateCalled
                r0 = r0 ^ 1
                com.google.android.exoplayer2.util.Assertions.checkState(r0)
                java.lang.Object r2 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r2)
                com.google.android.exoplayer2.source.hls.HlsExtractorFactory r2 = (com.google.android.exoplayer2.source.hls.HlsExtractorFactory) r2
                r1.extractorFactory = r2
                return r1
        }

        public com.google.android.exoplayer2.source.hls.HlsMediaSource.Factory setLoadErrorHandlingPolicy(com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy r2) {
                r1 = this;
                boolean r0 = r1.isCreateCalled
                r0 = r0 ^ 1
                com.google.android.exoplayer2.util.Assertions.checkState(r0)
                r1.loadErrorHandlingPolicy = r2
                return r1
        }

        public com.google.android.exoplayer2.source.hls.HlsMediaSource.Factory setMetadataType(int r2) {
                r1 = this;
                boolean r0 = r1.isCreateCalled
                r0 = r0 ^ 1
                com.google.android.exoplayer2.util.Assertions.checkState(r0)
                r1.metadataType = r2
                return r1
        }

        @java.lang.Deprecated
        public com.google.android.exoplayer2.source.hls.HlsMediaSource.Factory setMinLoadableRetryCount(int r2) {
                r1 = this;
                boolean r0 = r1.isCreateCalled
                r0 = r0 ^ 1
                com.google.android.exoplayer2.util.Assertions.checkState(r0)
                com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy r0 = new com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy
                r0.<init>(r2)
                r1.loadErrorHandlingPolicy = r0
                return r1
        }

        public com.google.android.exoplayer2.source.hls.HlsMediaSource.Factory setPlaylistParserFactory(com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParserFactory r2) {
                r1 = this;
                boolean r0 = r1.isCreateCalled
                r0 = r0 ^ 1
                com.google.android.exoplayer2.util.Assertions.checkState(r0)
                java.lang.Object r2 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r2)
                com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParserFactory r2 = (com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParserFactory) r2
                r1.playlistParserFactory = r2
                return r1
        }

        public com.google.android.exoplayer2.source.hls.HlsMediaSource.Factory setPlaylistTrackerFactory(com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.Factory r2) {
                r1 = this;
                boolean r0 = r1.isCreateCalled
                r0 = r0 ^ 1
                com.google.android.exoplayer2.util.Assertions.checkState(r0)
                java.lang.Object r2 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r2)
                com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker$Factory r2 = (com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.Factory) r2
                r1.playlistTrackerFactory = r2
                return r1
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceFactory
        public /* bridge */ /* synthetic */ com.google.android.exoplayer2.source.MediaSourceFactory setStreamKeys(java.util.List r1) {
                r0 = this;
                com.google.android.exoplayer2.source.hls.HlsMediaSource$Factory r0 = r0.setStreamKeys(r1)
                return r0
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceFactory
        public com.google.android.exoplayer2.source.hls.HlsMediaSource.Factory setStreamKeys(java.util.List<com.google.android.exoplayer2.offline.StreamKey> r2) {
                r1 = this;
                boolean r0 = r1.isCreateCalled
                r0 = r0 ^ 1
                com.google.android.exoplayer2.util.Assertions.checkState(r0)
                r1.streamKeys = r2
                return r1
        }

        public com.google.android.exoplayer2.source.hls.HlsMediaSource.Factory setTag(java.lang.Object r2) {
                r1 = this;
                boolean r0 = r1.isCreateCalled
                r0 = r0 ^ 1
                com.google.android.exoplayer2.util.Assertions.checkState(r0)
                r1.tag = r2
                return r1
        }

        public com.google.android.exoplayer2.source.hls.HlsMediaSource.Factory setUseSessionKeys(boolean r1) {
                r0 = this;
                r0.useSessionKeys = r1
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.annotation.Documented
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface MetadataType {
    }

    static {
            java.lang.String r0 = "goog.exo.hls"
            com.google.android.exoplayer2.ExoPlayerLibraryInfo.registerModule(r0)
            return
    }

    private HlsMediaSource(android.net.Uri r1, com.google.android.exoplayer2.source.hls.HlsDataSourceFactory r2, com.google.android.exoplayer2.source.hls.HlsExtractorFactory r3, com.google.android.exoplayer2.source.CompositeSequenceableLoaderFactory r4, com.google.android.exoplayer2.drm.DrmSessionManager<?> r5, com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy r6, com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker r7, boolean r8, int r9, boolean r10, java.lang.Object r11) {
            r0 = this;
            r0.<init>()
            r0.manifestUri = r1
            r0.dataSourceFactory = r2
            r0.extractorFactory = r3
            r0.compositeSequenceableLoaderFactory = r4
            r0.drmSessionManager = r5
            r0.loadErrorHandlingPolicy = r6
            r0.playlistTracker = r7
            r0.allowChunklessPreparation = r8
            r0.metadataType = r9
            r0.useSessionKeys = r10
            r0.tag = r11
            return
    }

    public /* synthetic */ HlsMediaSource(android.net.Uri r1, com.google.android.exoplayer2.source.hls.HlsDataSourceFactory r2, com.google.android.exoplayer2.source.hls.HlsExtractorFactory r3, com.google.android.exoplayer2.source.CompositeSequenceableLoaderFactory r4, com.google.android.exoplayer2.drm.DrmSessionManager r5, com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy r6, com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker r7, boolean r8, int r9, boolean r10, java.lang.Object r11, com.google.android.exoplayer2.source.hls.HlsMediaSource.AnonymousClass1 r12) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public com.google.android.exoplayer2.source.MediaPeriod createPeriod(com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r14, com.google.android.exoplayer2.upstream.Allocator r15, long r16) {
            r13 = this;
            com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r7 = r13.createEventDispatcher(r14)
            com.google.android.exoplayer2.source.hls.HlsMediaPeriod r0 = new com.google.android.exoplayer2.source.hls.HlsMediaPeriod
            com.google.android.exoplayer2.source.hls.HlsExtractorFactory r1 = r13.extractorFactory
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker r2 = r13.playlistTracker
            com.google.android.exoplayer2.source.hls.HlsDataSourceFactory r3 = r13.dataSourceFactory
            com.google.android.exoplayer2.upstream.TransferListener r4 = r13.mediaTransferListener
            com.google.android.exoplayer2.drm.DrmSessionManager<?> r5 = r13.drmSessionManager
            com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy r6 = r13.loadErrorHandlingPolicy
            com.google.android.exoplayer2.source.CompositeSequenceableLoaderFactory r9 = r13.compositeSequenceableLoaderFactory
            boolean r10 = r13.allowChunklessPreparation
            int r11 = r13.metadataType
            boolean r12 = r13.useSessionKeys
            r8 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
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
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker r0 = r0.playlistTracker
            r0.maybeThrowPrimaryPlaylistRefreshError()
            return
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.PrimaryPlaylistListener
    public void onPrimaryPlaylistRefreshed(com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist r26) {
            r25 = this;
            r0 = r25
            r1 = r26
            boolean r2 = r1.hasProgramDateTime
            if (r2 == 0) goto L10
            long r5 = r1.startTimeUs
            long r5 = com.google.android.exoplayer2.C.usToMs(r5)
            r10 = r5
            goto L15
        L10:
            r10 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L15:
            int r2 = r1.playlistType
            r5 = 2
            r6 = 1
            if (r2 == r5) goto L24
            if (r2 != r6) goto L1e
            goto L24
        L1e:
            r8 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            goto L25
        L24:
            r8 = r10
        L25:
            long r12 = r1.startOffsetUs
            com.google.android.exoplayer2.source.hls.HlsManifest r2 = new com.google.android.exoplayer2.source.hls.HlsManifest
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker r5 = r0.playlistTracker
            com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist r5 = r5.getMasterPlaylist()
            java.lang.Object r5 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r5)
            com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist r5 = (com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist) r5
            r2.<init>(r5, r1)
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker r5 = r0.playlistTracker
            boolean r5 = r5.isLive()
            r14 = 0
            if (r5 == 0) goto Lc8
            r16 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            long r3 = r1.startTimeUs
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker r5 = r0.playlistTracker
            long r18 = r5.getInitialStartTimeUs()
            long r3 = r3 - r18
            boolean r5 = r1.hasEndTag
            if (r5 == 0) goto L5c
            r5 = r6
            long r6 = r1.durationUs
            long r6 = r6 + r3
            r18 = r5
            goto L60
        L5c:
            r18 = r6
            r6 = r16
        L60:
            java.util.List<com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist$Segment> r5 = r1.segments
            int r16 = (r12 > r16 ? 1 : (r12 == r16 ? 0 : -1))
            if (r16 != 0) goto La7
            boolean r12 = r5.isEmpty()
            if (r12 != 0) goto L9f
            int r12 = r5.size()
            int r12 = r12 + (-3)
            r13 = 0
            int r12 = java.lang.Math.max(r13, r12)
            long r13 = r1.durationUs
            r23 = r2
            r19 = r3
            long r2 = r1.targetDurationUs
            r15 = 2
            long r2 = r2 * r15
            long r13 = r13 - r2
        L83:
            if (r12 <= 0) goto L94
            java.lang.Object r2 = r5.get(r12)
            com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist$Segment r2 = (com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist.Segment) r2
            long r2 = r2.relativeStartTimeUs
            int r2 = (r2 > r13 ? 1 : (r2 == r13 ? 0 : -1))
            if (r2 <= 0) goto L94
            int r12 = r12 + (-1)
            goto L83
        L94:
            java.lang.Object r2 = r5.get(r12)
            com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist$Segment r2 = (com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist.Segment) r2
            long r12 = r2.relativeStartTimeUs
        L9c:
            r16 = r6
            goto Lac
        L9f:
            r23 = r2
            r19 = r3
            r16 = r6
            r12 = r14
            goto Lac
        La7:
            r23 = r2
            r19 = r3
            goto L9c
        Lac:
            com.google.android.exoplayer2.source.SinglePeriodTimeline r7 = new com.google.android.exoplayer2.source.SinglePeriodTimeline
            long r14 = r1.durationUs
            boolean r1 = r1.hasEndTag
            r21 = r1 ^ 1
            r22 = 1
            java.lang.Object r1 = r0.tag
            r3 = r19
            r20 = 1
            r24 = r1
            r18 = r12
            r12 = r16
            r16 = r3
            r7.<init>(r8, r10, r12, r14, r16, r18, r20, r21, r22, r23, r24)
            goto Lec
        Lc8:
            r23 = r2
            r16 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r2 = (r12 > r16 ? 1 : (r12 == r16 ? 0 : -1))
            if (r2 != 0) goto Ld6
            r18 = r14
            goto Ld8
        Ld6:
            r18 = r12
        Ld8:
            com.google.android.exoplayer2.source.SinglePeriodTimeline r7 = new com.google.android.exoplayer2.source.SinglePeriodTimeline
            long r12 = r1.durationUs
            r22 = 0
            java.lang.Object r1 = r0.tag
            r16 = 0
            r20 = 1
            r21 = 0
            r14 = r12
            r24 = r1
            r7.<init>(r8, r10, r12, r14, r16, r18, r20, r21, r22, r23, r24)
        Lec:
            r0.refreshSourceInfo(r7)
            return
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    public void prepareSourceInternal(com.google.android.exoplayer2.upstream.TransferListener r3) {
            r2 = this;
            r2.mediaTransferListener = r3
            com.google.android.exoplayer2.drm.DrmSessionManager<?> r3 = r2.drmSessionManager
            r3.prepare()
            r3 = 0
            com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r3 = r2.createEventDispatcher(r3)
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker r0 = r2.playlistTracker
            android.net.Uri r1 = r2.manifestUri
            r0.start(r1, r3, r2)
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public void releasePeriod(com.google.android.exoplayer2.source.MediaPeriod r1) {
            r0 = this;
            com.google.android.exoplayer2.source.hls.HlsMediaPeriod r1 = (com.google.android.exoplayer2.source.hls.HlsMediaPeriod) r1
            r1.release()
            return
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    public void releaseSourceInternal() {
            r1 = this;
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker r0 = r1.playlistTracker
            r0.stop()
            com.google.android.exoplayer2.drm.DrmSessionManager<?> r1 = r1.drmSessionManager
            r1.release()
            return
    }
}
