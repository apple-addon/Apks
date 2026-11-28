package com.google.android.exoplayer2.source;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class ProgressiveMediaPeriod implements com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.extractor.ExtractorOutput, com.google.android.exoplayer2.upstream.Loader.Callback<com.google.android.exoplayer2.source.ProgressiveMediaPeriod.ExtractingLoadable>, com.google.android.exoplayer2.upstream.Loader.ReleaseCallback, com.google.android.exoplayer2.source.SampleQueue.UpstreamFormatChangedListener {
    private static final long DEFAULT_LAST_SAMPLE_DURATION_US = 10000;
    private static final com.google.android.exoplayer2.Format ICY_FORMAT = null;
    private static final java.util.Map<java.lang.String, java.lang.String> ICY_METADATA_HEADERS = null;
    private static final java.lang.String TAG = "ProgressiveMediaPeriod";
    private final com.google.android.exoplayer2.upstream.Allocator allocator;
    private com.google.android.exoplayer2.source.MediaPeriod.Callback callback;
    private final long continueLoadingCheckIntervalBytes;
    private final java.lang.String customCacheKey;
    private final com.google.android.exoplayer2.upstream.DataSource dataSource;
    private int dataType;
    private final com.google.android.exoplayer2.drm.DrmSessionManager<?> drmSessionManager;
    private long durationUs;
    private int enabledTrackCount;
    private final com.google.android.exoplayer2.source.MediaSourceEventListener.EventDispatcher eventDispatcher;
    private int extractedSamplesCountAtStartOfLoad;
    private final com.google.android.exoplayer2.source.ProgressiveMediaPeriod.ExtractorHolder extractorHolder;
    private final android.os.Handler handler;
    private boolean haveAudioVideoTracks;
    private com.google.android.exoplayer2.metadata.icy.IcyHeaders icyHeaders;
    private boolean isLive;
    private long lastSeekPositionUs;
    private long length;
    private final com.google.android.exoplayer2.source.ProgressiveMediaPeriod.Listener listener;
    private final com.google.android.exoplayer2.util.ConditionVariable loadCondition;
    private final com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy loadErrorHandlingPolicy;
    private final com.google.android.exoplayer2.upstream.Loader loader;
    private boolean loadingFinished;
    private final java.lang.Runnable maybeFinishPrepareRunnable;
    private boolean notifiedReadingStarted;
    private boolean notifyDiscontinuity;
    private final java.lang.Runnable onContinueLoadingRequestedRunnable;
    private boolean pendingDeferredRetry;
    private long pendingResetPositionUs;
    private boolean prepared;
    private com.google.android.exoplayer2.source.ProgressiveMediaPeriod.PreparedState preparedState;
    private boolean released;
    private com.google.android.exoplayer2.source.ProgressiveMediaPeriod.TrackId[] sampleQueueTrackIds;
    private com.google.android.exoplayer2.source.SampleQueue[] sampleQueues;
    private boolean sampleQueuesBuilt;
    private com.google.android.exoplayer2.extractor.SeekMap seekMap;
    private boolean seenFirstTrackSelection;
    private final android.net.Uri uri;

    /* JADX INFO: compiled from: MusicApp */
    public final class ExtractingLoadable implements com.google.android.exoplayer2.upstream.Loader.Loadable, com.google.android.exoplayer2.source.IcyDataSource.Listener {
        private final com.google.android.exoplayer2.upstream.StatsDataSource dataSource;
        private com.google.android.exoplayer2.upstream.DataSpec dataSpec;
        private final com.google.android.exoplayer2.source.ProgressiveMediaPeriod.ExtractorHolder extractorHolder;
        private final com.google.android.exoplayer2.extractor.ExtractorOutput extractorOutput;
        private com.google.android.exoplayer2.extractor.TrackOutput icyTrackOutput;
        private long length;
        private volatile boolean loadCanceled;
        private final com.google.android.exoplayer2.util.ConditionVariable loadCondition;
        private boolean pendingExtractorSeek;
        private final com.google.android.exoplayer2.extractor.PositionHolder positionHolder;
        private long seekTimeUs;
        private boolean seenIcyMetadata;
        final /* synthetic */ com.google.android.exoplayer2.source.ProgressiveMediaPeriod this$0;
        private final android.net.Uri uri;

        public ExtractingLoadable(com.google.android.exoplayer2.source.ProgressiveMediaPeriod r1, android.net.Uri r2, com.google.android.exoplayer2.upstream.DataSource r3, com.google.android.exoplayer2.source.ProgressiveMediaPeriod.ExtractorHolder r4, com.google.android.exoplayer2.extractor.ExtractorOutput r5, com.google.android.exoplayer2.util.ConditionVariable r6) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                r0.uri = r2
                com.google.android.exoplayer2.upstream.StatsDataSource r1 = new com.google.android.exoplayer2.upstream.StatsDataSource
                r1.<init>(r3)
                r0.dataSource = r1
                r0.extractorHolder = r4
                r0.extractorOutput = r5
                r0.loadCondition = r6
                com.google.android.exoplayer2.extractor.PositionHolder r1 = new com.google.android.exoplayer2.extractor.PositionHolder
                r1.<init>()
                r0.positionHolder = r1
                r1 = 1
                r0.pendingExtractorSeek = r1
                r1 = -1
                r0.length = r1
                r1 = 0
                com.google.android.exoplayer2.upstream.DataSpec r1 = r0.buildDataSpec(r1)
                r0.dataSpec = r1
                return
        }

        public static /* synthetic */ com.google.android.exoplayer2.upstream.DataSpec access$000(com.google.android.exoplayer2.source.ProgressiveMediaPeriod.ExtractingLoadable r0) {
                com.google.android.exoplayer2.upstream.DataSpec r0 = r0.dataSpec
                return r0
        }

        public static /* synthetic */ com.google.android.exoplayer2.upstream.StatsDataSource access$100(com.google.android.exoplayer2.source.ProgressiveMediaPeriod.ExtractingLoadable r0) {
                com.google.android.exoplayer2.upstream.StatsDataSource r0 = r0.dataSource
                return r0
        }

        public static /* synthetic */ long access$200(com.google.android.exoplayer2.source.ProgressiveMediaPeriod.ExtractingLoadable r2) {
                long r0 = r2.seekTimeUs
                return r0
        }

        public static /* synthetic */ long access$300(com.google.android.exoplayer2.source.ProgressiveMediaPeriod.ExtractingLoadable r2) {
                long r0 = r2.length
                return r0
        }

        public static /* synthetic */ void access$400(com.google.android.exoplayer2.source.ProgressiveMediaPeriod.ExtractingLoadable r0, long r1, long r3) {
                r0.setLoadPosition(r1, r3)
                return
        }

        private com.google.android.exoplayer2.upstream.DataSpec buildDataSpec(long r10) {
                r9 = this;
                com.google.android.exoplayer2.upstream.DataSpec r0 = new com.google.android.exoplayer2.upstream.DataSpec
                android.net.Uri r1 = r9.uri
                com.google.android.exoplayer2.source.ProgressiveMediaPeriod r9 = r9.this$0
                java.lang.String r6 = com.google.android.exoplayer2.source.ProgressiveMediaPeriod.access$1100(r9)
                r7 = 6
                java.util.Map r8 = com.google.android.exoplayer2.source.ProgressiveMediaPeriod.access$1200()
                r4 = -1
                r2 = r10
                r0.<init>(r1, r2, r4, r6, r7, r8)
                return r0
        }

        private void setLoadPosition(long r2, long r4) {
                r1 = this;
                com.google.android.exoplayer2.extractor.PositionHolder r0 = r1.positionHolder
                r0.position = r2
                r1.seekTimeUs = r4
                r2 = 1
                r1.pendingExtractorSeek = r2
                r2 = 0
                r1.seenIcyMetadata = r2
                return
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
        public void cancelLoad() {
                r1 = this;
                r0 = 1
                r1.loadCanceled = r0
                return
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
        public void load() throws java.io.IOException, java.lang.InterruptedException {
                r13 = this;
                r0 = 0
                r1 = r0
            L2:
                if (r1 != 0) goto L106
                boolean r2 = r13.loadCanceled
                if (r2 != 0) goto L106
                r2 = 1
                r3 = 0
                com.google.android.exoplayer2.extractor.PositionHolder r4 = r13.positionHolder     // Catch: java.lang.Throwable -> L26
                long r7 = r4.position     // Catch: java.lang.Throwable -> L26
                com.google.android.exoplayer2.upstream.DataSpec r4 = r13.buildDataSpec(r7)     // Catch: java.lang.Throwable -> L26
                r13.dataSpec = r4     // Catch: java.lang.Throwable -> L26
                com.google.android.exoplayer2.upstream.StatsDataSource r5 = r13.dataSource     // Catch: java.lang.Throwable -> L26
                long r4 = r5.open(r4)     // Catch: java.lang.Throwable -> L26
                r13.length = r4     // Catch: java.lang.Throwable -> L26
                r9 = -1
                int r6 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
                if (r6 == 0) goto L29
                long r4 = r4 + r7
                r13.length = r4     // Catch: java.lang.Throwable -> L26
                goto L29
            L26:
                r0 = move-exception
                goto Lf4
            L29:
                com.google.android.exoplayer2.upstream.StatsDataSource r4 = r13.dataSource     // Catch: java.lang.Throwable -> L26
                android.net.Uri r4 = r4.getUri()     // Catch: java.lang.Throwable -> L26
                java.lang.Object r4 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r4)     // Catch: java.lang.Throwable -> L26
                android.net.Uri r4 = (android.net.Uri) r4     // Catch: java.lang.Throwable -> L26
                com.google.android.exoplayer2.source.ProgressiveMediaPeriod r5 = r13.this$0     // Catch: java.lang.Throwable -> L26
                com.google.android.exoplayer2.upstream.StatsDataSource r6 = r13.dataSource     // Catch: java.lang.Throwable -> L26
                java.util.Map r6 = r6.getResponseHeaders()     // Catch: java.lang.Throwable -> L26
                com.google.android.exoplayer2.metadata.icy.IcyHeaders r6 = com.google.android.exoplayer2.metadata.icy.IcyHeaders.parse(r6)     // Catch: java.lang.Throwable -> L26
                com.google.android.exoplayer2.source.ProgressiveMediaPeriod.access$502(r5, r6)     // Catch: java.lang.Throwable -> L26
                com.google.android.exoplayer2.upstream.StatsDataSource r5 = r13.dataSource     // Catch: java.lang.Throwable -> L26
                com.google.android.exoplayer2.source.ProgressiveMediaPeriod r6 = r13.this$0     // Catch: java.lang.Throwable -> L26
                com.google.android.exoplayer2.metadata.icy.IcyHeaders r6 = com.google.android.exoplayer2.source.ProgressiveMediaPeriod.access$500(r6)     // Catch: java.lang.Throwable -> L26
                if (r6 == 0) goto L77
                com.google.android.exoplayer2.source.ProgressiveMediaPeriod r6 = r13.this$0     // Catch: java.lang.Throwable -> L26
                com.google.android.exoplayer2.metadata.icy.IcyHeaders r6 = com.google.android.exoplayer2.source.ProgressiveMediaPeriod.access$500(r6)     // Catch: java.lang.Throwable -> L26
                int r6 = r6.metadataInterval     // Catch: java.lang.Throwable -> L26
                r9 = -1
                if (r6 == r9) goto L77
                com.google.android.exoplayer2.source.IcyDataSource r5 = new com.google.android.exoplayer2.source.IcyDataSource     // Catch: java.lang.Throwable -> L26
                com.google.android.exoplayer2.upstream.StatsDataSource r6 = r13.dataSource     // Catch: java.lang.Throwable -> L26
                com.google.android.exoplayer2.source.ProgressiveMediaPeriod r9 = r13.this$0     // Catch: java.lang.Throwable -> L26
                com.google.android.exoplayer2.metadata.icy.IcyHeaders r9 = com.google.android.exoplayer2.source.ProgressiveMediaPeriod.access$500(r9)     // Catch: java.lang.Throwable -> L26
                int r9 = r9.metadataInterval     // Catch: java.lang.Throwable -> L26
                r5.<init>(r6, r9, r13)     // Catch: java.lang.Throwable -> L26
                com.google.android.exoplayer2.source.ProgressiveMediaPeriod r6 = r13.this$0     // Catch: java.lang.Throwable -> L26
                com.google.android.exoplayer2.extractor.TrackOutput r6 = r6.icyTrack()     // Catch: java.lang.Throwable -> L26
                r13.icyTrackOutput = r6     // Catch: java.lang.Throwable -> L26
                com.google.android.exoplayer2.Format r9 = com.google.android.exoplayer2.source.ProgressiveMediaPeriod.access$600()     // Catch: java.lang.Throwable -> L26
                r6.format(r9)     // Catch: java.lang.Throwable -> L26
            L77:
                r6 = r5
                com.google.android.exoplayer2.extractor.DefaultExtractorInput r5 = new com.google.android.exoplayer2.extractor.DefaultExtractorInput     // Catch: java.lang.Throwable -> L26
                long r9 = r13.length     // Catch: java.lang.Throwable -> L26
                r5.<init>(r6, r7, r9)     // Catch: java.lang.Throwable -> L26
                com.google.android.exoplayer2.source.ProgressiveMediaPeriod$ExtractorHolder r3 = r13.extractorHolder     // Catch: java.lang.Throwable -> L9a
                com.google.android.exoplayer2.extractor.ExtractorOutput r6 = r13.extractorOutput     // Catch: java.lang.Throwable -> L9a
                com.google.android.exoplayer2.extractor.Extractor r3 = r3.selectExtractor(r5, r6, r4)     // Catch: java.lang.Throwable -> L9a
                com.google.android.exoplayer2.source.ProgressiveMediaPeriod r4 = r13.this$0     // Catch: java.lang.Throwable -> L9a
                com.google.android.exoplayer2.metadata.icy.IcyHeaders r4 = com.google.android.exoplayer2.source.ProgressiveMediaPeriod.access$500(r4)     // Catch: java.lang.Throwable -> L9a
                if (r4 == 0) goto L9d
                boolean r4 = r3 instanceof com.google.android.exoplayer2.extractor.mp3.Mp3Extractor     // Catch: java.lang.Throwable -> L9a
                if (r4 == 0) goto L9d
                r4 = r3
                com.google.android.exoplayer2.extractor.mp3.Mp3Extractor r4 = (com.google.android.exoplayer2.extractor.mp3.Mp3Extractor) r4     // Catch: java.lang.Throwable -> L9a
                r4.disableSeeking()     // Catch: java.lang.Throwable -> L9a
                goto L9d
            L9a:
                r0 = move-exception
                r3 = r5
                goto Lf4
            L9d:
                boolean r4 = r13.pendingExtractorSeek     // Catch: java.lang.Throwable -> L9a
                if (r4 == 0) goto La8
                long r9 = r13.seekTimeUs     // Catch: java.lang.Throwable -> L9a
                r3.seek(r7, r9)     // Catch: java.lang.Throwable -> L9a
                r13.pendingExtractorSeek = r0     // Catch: java.lang.Throwable -> L9a
            La8:
                if (r1 != 0) goto Le1
                boolean r4 = r13.loadCanceled     // Catch: java.lang.Throwable -> L9a
                if (r4 != 0) goto Le1
                com.google.android.exoplayer2.util.ConditionVariable r4 = r13.loadCondition     // Catch: java.lang.Throwable -> L9a
                r4.block()     // Catch: java.lang.Throwable -> L9a
                com.google.android.exoplayer2.extractor.PositionHolder r4 = r13.positionHolder     // Catch: java.lang.Throwable -> L9a
                int r1 = r3.read(r5, r4)     // Catch: java.lang.Throwable -> L9a
                long r9 = r5.getPosition()     // Catch: java.lang.Throwable -> L9a
                com.google.android.exoplayer2.source.ProgressiveMediaPeriod r4 = r13.this$0     // Catch: java.lang.Throwable -> L9a
                long r11 = com.google.android.exoplayer2.source.ProgressiveMediaPeriod.access$700(r4)     // Catch: java.lang.Throwable -> L9a
                long r11 = r11 + r7
                int r4 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
                if (r4 <= 0) goto La8
                long r7 = r5.getPosition()     // Catch: java.lang.Throwable -> L9a
                com.google.android.exoplayer2.util.ConditionVariable r4 = r13.loadCondition     // Catch: java.lang.Throwable -> L9a
                r4.close()     // Catch: java.lang.Throwable -> L9a
                com.google.android.exoplayer2.source.ProgressiveMediaPeriod r4 = r13.this$0     // Catch: java.lang.Throwable -> L9a
                android.os.Handler r4 = com.google.android.exoplayer2.source.ProgressiveMediaPeriod.access$900(r4)     // Catch: java.lang.Throwable -> L9a
                com.google.android.exoplayer2.source.ProgressiveMediaPeriod r6 = r13.this$0     // Catch: java.lang.Throwable -> L9a
                java.lang.Runnable r6 = com.google.android.exoplayer2.source.ProgressiveMediaPeriod.access$800(r6)     // Catch: java.lang.Throwable -> L9a
                r4.post(r6)     // Catch: java.lang.Throwable -> L9a
                goto La8
            Le1:
                if (r1 != r2) goto Le5
                r1 = r0
                goto Led
            Le5:
                com.google.android.exoplayer2.extractor.PositionHolder r2 = r13.positionHolder
                long r3 = r5.getPosition()
                r2.position = r3
            Led:
                com.google.android.exoplayer2.upstream.StatsDataSource r2 = r13.dataSource
                com.google.android.exoplayer2.util.Util.closeQuietly(r2)
                goto L2
            Lf4:
                if (r1 == r2) goto L100
                if (r3 == 0) goto L100
                com.google.android.exoplayer2.extractor.PositionHolder r1 = r13.positionHolder
                long r2 = r3.getPosition()
                r1.position = r2
            L100:
                com.google.android.exoplayer2.upstream.StatsDataSource r13 = r13.dataSource
                com.google.android.exoplayer2.util.Util.closeQuietly(r13)
                throw r0
            L106:
                return
        }

        @Override // com.google.android.exoplayer2.source.IcyDataSource.Listener
        public void onIcyMetadata(com.google.android.exoplayer2.util.ParsableByteArray r10) {
                r9 = this;
                boolean r0 = r9.seenIcyMetadata
                if (r0 != 0) goto L8
                long r0 = r9.seekTimeUs
            L6:
                r3 = r0
                goto L15
            L8:
                com.google.android.exoplayer2.source.ProgressiveMediaPeriod r0 = r9.this$0
                long r0 = com.google.android.exoplayer2.source.ProgressiveMediaPeriod.access$1000(r0)
                long r2 = r9.seekTimeUs
                long r0 = java.lang.Math.max(r0, r2)
                goto L6
            L15:
                int r6 = r10.bytesLeft()
                com.google.android.exoplayer2.extractor.TrackOutput r0 = r9.icyTrackOutput
                java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
                r2 = r0
                com.google.android.exoplayer2.extractor.TrackOutput r2 = (com.google.android.exoplayer2.extractor.TrackOutput) r2
                r2.sampleData(r10, r6)
                r7 = 0
                r8 = 0
                r5 = 1
                r2.sampleMetadata(r3, r5, r6, r7, r8)
                r10 = 1
                r9.seenIcyMetadata = r10
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class ExtractorHolder {
        private com.google.android.exoplayer2.extractor.Extractor extractor;
        private final com.google.android.exoplayer2.extractor.Extractor[] extractors;

        public ExtractorHolder(com.google.android.exoplayer2.extractor.Extractor[] r1) {
                r0 = this;
                r0.<init>()
                r0.extractors = r1
                return
        }

        public void release() {
                r1 = this;
                com.google.android.exoplayer2.extractor.Extractor r0 = r1.extractor
                if (r0 == 0) goto La
                r0.release()
                r0 = 0
                r1.extractor = r0
            La:
                return
        }

        public com.google.android.exoplayer2.extractor.Extractor selectExtractor(com.google.android.exoplayer2.extractor.ExtractorInput r6, com.google.android.exoplayer2.extractor.ExtractorOutput r7, android.net.Uri r8) throws java.io.IOException, java.lang.InterruptedException {
                r5 = this;
                com.google.android.exoplayer2.extractor.Extractor r0 = r5.extractor
                if (r0 == 0) goto L5
                return r0
            L5:
                com.google.android.exoplayer2.extractor.Extractor[] r0 = r5.extractors
                int r1 = r0.length
                r2 = 0
                r3 = 1
                if (r1 != r3) goto L11
                r6 = r0[r2]
                r5.extractor = r6
                goto L33
            L11:
                int r1 = r0.length
            L12:
                if (r2 >= r1) goto L2f
                r3 = r0[r2]
                boolean r4 = r3.sniff(r6)     // Catch: java.lang.Throwable -> L22 java.io.EOFException -> L24
                if (r4 == 0) goto L24
                r5.extractor = r3     // Catch: java.lang.Throwable -> L22 java.io.EOFException -> L24
                r6.resetPeekPosition()
                goto L2f
            L22:
                r5 = move-exception
                goto L28
            L24:
                r6.resetPeekPosition()
                goto L2c
            L28:
                r6.resetPeekPosition()
                throw r5
            L2c:
                int r2 = r2 + 1
                goto L12
            L2f:
                com.google.android.exoplayer2.extractor.Extractor r6 = r5.extractor
                if (r6 == 0) goto L3b
            L33:
                com.google.android.exoplayer2.extractor.Extractor r6 = r5.extractor
                r6.init(r7)
                com.google.android.exoplayer2.extractor.Extractor r5 = r5.extractor
                return r5
            L3b:
                com.google.android.exoplayer2.source.UnrecognizedInputFormatException r6 = new com.google.android.exoplayer2.source.UnrecognizedInputFormatException
                java.lang.StringBuilder r7 = new java.lang.StringBuilder
                java.lang.String r0 = "None of the available extractors ("
                r7.<init>(r0)
                com.google.android.exoplayer2.extractor.Extractor[] r5 = r5.extractors
                java.lang.String r5 = com.google.android.exoplayer2.util.Util.getCommaDelimitedSimpleClassNames(r5)
                java.lang.String r0 = ") could read the stream."
                java.lang.String r5 = J3.B.a(r7, r5, r0)
                r6.<init>(r5, r8)
                throw r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface Listener {
        void onSourceInfoRefreshed(long r1, boolean r3, boolean r4);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class PreparedState {
        public final com.google.android.exoplayer2.extractor.SeekMap seekMap;
        public final boolean[] trackEnabledStates;
        public final boolean[] trackIsAudioVideoFlags;
        public final boolean[] trackNotifiedDownstreamFormats;
        public final com.google.android.exoplayer2.source.TrackGroupArray tracks;

        public PreparedState(com.google.android.exoplayer2.extractor.SeekMap r1, com.google.android.exoplayer2.source.TrackGroupArray r2, boolean[] r3) {
                r0 = this;
                r0.<init>()
                r0.seekMap = r1
                r0.tracks = r2
                r0.trackIsAudioVideoFlags = r3
                int r1 = r2.length
                boolean[] r2 = new boolean[r1]
                r0.trackEnabledStates = r2
                boolean[] r1 = new boolean[r1]
                r0.trackNotifiedDownstreamFormats = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class SampleStreamImpl implements com.google.android.exoplayer2.source.SampleStream {
        final /* synthetic */ com.google.android.exoplayer2.source.ProgressiveMediaPeriod this$0;
        private final int track;

        public SampleStreamImpl(com.google.android.exoplayer2.source.ProgressiveMediaPeriod r1, int r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                r0.track = r2
                return
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        public int getTrack() {
                r0 = this;
                int r0 = r0.track
                return r0
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        public boolean isReady() {
                r1 = this;
                com.google.android.exoplayer2.source.ProgressiveMediaPeriod r0 = r1.this$0
                int r1 = r1.track
                boolean r1 = r0.isReady(r1)
                return r1
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        public void maybeThrowError() throws java.io.IOException {
                r1 = this;
                com.google.android.exoplayer2.source.ProgressiveMediaPeriod r0 = r1.this$0
                int r1 = r1.track
                r0.maybeThrowError(r1)
                return
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        public int readData(com.google.android.exoplayer2.FormatHolder r2, com.google.android.exoplayer2.decoder.DecoderInputBuffer r3, boolean r4) {
                r1 = this;
                com.google.android.exoplayer2.source.ProgressiveMediaPeriod r0 = r1.this$0
                int r1 = r1.track
                int r1 = r0.readData(r1, r2, r3, r4)
                return r1
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        public int skipData(long r2) {
                r1 = this;
                com.google.android.exoplayer2.source.ProgressiveMediaPeriod r0 = r1.this$0
                int r1 = r1.track
                int r1 = r0.skipData(r1, r2)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class TrackId {

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        public final int f52544id;
        public final boolean isIcyTrack;

        public TrackId(int r1, boolean r2) {
                r0 = this;
                r0.<init>()
                r0.f52544id = r1
                r0.isIcyTrack = r2
                return
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                r1 = 0
                if (r5 == 0) goto L1f
                java.lang.Class r2 = r5.getClass()
                java.lang.Class<com.google.android.exoplayer2.source.ProgressiveMediaPeriod$TrackId> r3 = com.google.android.exoplayer2.source.ProgressiveMediaPeriod.TrackId.class
                if (r3 == r2) goto L10
                goto L1f
            L10:
                com.google.android.exoplayer2.source.ProgressiveMediaPeriod$TrackId r5 = (com.google.android.exoplayer2.source.ProgressiveMediaPeriod.TrackId) r5
                int r2 = r4.f52544id
                int r3 = r5.f52544id
                if (r2 != r3) goto L1f
                boolean r4 = r4.isIcyTrack
                boolean r5 = r5.isIcyTrack
                if (r4 != r5) goto L1f
                return r0
            L1f:
                return r1
        }

        public int hashCode() {
                r1 = this;
                int r0 = r1.f52544id
                int r0 = r0 * 31
                boolean r1 = r1.isIcyTrack
                int r0 = r0 + r1
                return r0
        }
    }

    static {
            java.util.Map r0 = createIcyMetadataHeaders()
            com.google.android.exoplayer2.source.ProgressiveMediaPeriod.ICY_METADATA_HEADERS = r0
            java.lang.String r0 = "application/x-icy"
            r1 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            java.lang.String r3 = "icy"
            com.google.android.exoplayer2.Format r0 = com.google.android.exoplayer2.Format.createSampleFormat(r3, r0, r1)
            com.google.android.exoplayer2.source.ProgressiveMediaPeriod.ICY_FORMAT = r0
            return
    }

    public ProgressiveMediaPeriod(android.net.Uri r1, com.google.android.exoplayer2.upstream.DataSource r2, com.google.android.exoplayer2.extractor.Extractor[] r3, com.google.android.exoplayer2.drm.DrmSessionManager<?> r4, com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy r5, com.google.android.exoplayer2.source.MediaSourceEventListener.EventDispatcher r6, com.google.android.exoplayer2.source.ProgressiveMediaPeriod.Listener r7, com.google.android.exoplayer2.upstream.Allocator r8, java.lang.String r9, int r10) {
            r0 = this;
            r0.<init>()
            r0.uri = r1
            r0.dataSource = r2
            r0.drmSessionManager = r4
            r0.loadErrorHandlingPolicy = r5
            r0.eventDispatcher = r6
            r0.listener = r7
            r0.allocator = r8
            r0.customCacheKey = r9
            long r1 = (long) r10
            r0.continueLoadingCheckIntervalBytes = r1
            com.google.android.exoplayer2.upstream.Loader r1 = new com.google.android.exoplayer2.upstream.Loader
            java.lang.String r2 = "Loader:ProgressiveMediaPeriod"
            r1.<init>(r2)
            r0.loader = r1
            com.google.android.exoplayer2.source.ProgressiveMediaPeriod$ExtractorHolder r1 = new com.google.android.exoplayer2.source.ProgressiveMediaPeriod$ExtractorHolder
            r1.<init>(r3)
            r0.extractorHolder = r1
            com.google.android.exoplayer2.util.ConditionVariable r1 = new com.google.android.exoplayer2.util.ConditionVariable
            r1.<init>()
            r0.loadCondition = r1
            com.google.android.exoplayer2.source.h r1 = new com.google.android.exoplayer2.source.h
            r1.<init>(r0)
            r0.maybeFinishPrepareRunnable = r1
            com.google.android.exoplayer2.source.i r1 = new com.google.android.exoplayer2.source.i
            r1.<init>(r0)
            r0.onContinueLoadingRequestedRunnable = r1
            android.os.Handler r1 = new android.os.Handler
            r1.<init>()
            r0.handler = r1
            r1 = 0
            com.google.android.exoplayer2.source.ProgressiveMediaPeriod$TrackId[] r2 = new com.google.android.exoplayer2.source.ProgressiveMediaPeriod.TrackId[r1]
            r0.sampleQueueTrackIds = r2
            com.google.android.exoplayer2.source.SampleQueue[] r1 = new com.google.android.exoplayer2.source.SampleQueue[r1]
            r0.sampleQueues = r1
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r0.pendingResetPositionUs = r1
            r3 = -1
            r0.length = r3
            r0.durationUs = r1
            r1 = 1
            r0.dataType = r1
            r6.mediaPeriodCreated()
            return
    }

    public static /* synthetic */ void a(com.google.android.exoplayer2.source.ProgressiveMediaPeriod r0) {
            r0.lambda$new$0()
            return
    }

    public static /* synthetic */ long access$1000(com.google.android.exoplayer2.source.ProgressiveMediaPeriod r2) {
            long r0 = r2.getLargestQueuedTimestampUs()
            return r0
    }

    public static /* synthetic */ java.lang.String access$1100(com.google.android.exoplayer2.source.ProgressiveMediaPeriod r0) {
            java.lang.String r0 = r0.customCacheKey
            return r0
    }

    public static /* synthetic */ java.util.Map access$1200() {
            java.util.Map<java.lang.String, java.lang.String> r0 = com.google.android.exoplayer2.source.ProgressiveMediaPeriod.ICY_METADATA_HEADERS
            return r0
    }

    public static /* synthetic */ com.google.android.exoplayer2.metadata.icy.IcyHeaders access$500(com.google.android.exoplayer2.source.ProgressiveMediaPeriod r0) {
            com.google.android.exoplayer2.metadata.icy.IcyHeaders r0 = r0.icyHeaders
            return r0
    }

    public static /* synthetic */ com.google.android.exoplayer2.metadata.icy.IcyHeaders access$502(com.google.android.exoplayer2.source.ProgressiveMediaPeriod r0, com.google.android.exoplayer2.metadata.icy.IcyHeaders r1) {
            r0.icyHeaders = r1
            return r1
    }

    public static /* synthetic */ com.google.android.exoplayer2.Format access$600() {
            com.google.android.exoplayer2.Format r0 = com.google.android.exoplayer2.source.ProgressiveMediaPeriod.ICY_FORMAT
            return r0
    }

    public static /* synthetic */ long access$700(com.google.android.exoplayer2.source.ProgressiveMediaPeriod r2) {
            long r0 = r2.continueLoadingCheckIntervalBytes
            return r0
    }

    public static /* synthetic */ java.lang.Runnable access$800(com.google.android.exoplayer2.source.ProgressiveMediaPeriod r0) {
            java.lang.Runnable r0 = r0.onContinueLoadingRequestedRunnable
            return r0
    }

    public static /* synthetic */ android.os.Handler access$900(com.google.android.exoplayer2.source.ProgressiveMediaPeriod r0) {
            android.os.Handler r0 = r0.handler
            return r0
    }

    public static /* synthetic */ void b(com.google.android.exoplayer2.source.ProgressiveMediaPeriod r0) {
            r0.maybeFinishPrepare()
            return
    }

    private boolean configureRetry(com.google.android.exoplayer2.source.ProgressiveMediaPeriod.ExtractingLoadable r7, int r8) {
            r6 = this;
            long r0 = r6.length
            r2 = -1
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 1
            if (r0 != 0) goto L44
            com.google.android.exoplayer2.extractor.SeekMap r0 = r6.seekMap
            if (r0 == 0) goto L1b
            long r2 = r0.getDurationUs()
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L1b
            goto L44
        L1b:
            boolean r8 = r6.prepared
            r0 = 0
            if (r8 == 0) goto L29
            boolean r8 = r6.suppressRead()
            if (r8 != 0) goto L29
            r6.pendingDeferredRetry = r1
            return r0
        L29:
            boolean r8 = r6.prepared
            r6.notifyDiscontinuity = r8
            r2 = 0
            r6.lastSeekPositionUs = r2
            r6.extractedSamplesCountAtStartOfLoad = r0
            com.google.android.exoplayer2.source.SampleQueue[] r6 = r6.sampleQueues
            int r8 = r6.length
        L36:
            if (r0 >= r8) goto L40
            r4 = r6[r0]
            r4.reset()
            int r0 = r0 + 1
            goto L36
        L40:
            com.google.android.exoplayer2.source.ProgressiveMediaPeriod.ExtractingLoadable.access$400(r7, r2, r2)
            return r1
        L44:
            r6.extractedSamplesCountAtStartOfLoad = r8
            return r1
    }

    private void copyLengthFromLoader(com.google.android.exoplayer2.source.ProgressiveMediaPeriod.ExtractingLoadable r5) {
            r4 = this;
            long r0 = r4.length
            r2 = -1
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto Le
            long r0 = com.google.android.exoplayer2.source.ProgressiveMediaPeriod.ExtractingLoadable.access$300(r5)
            r4.length = r0
        Le:
            return
    }

    private static java.util.Map<java.lang.String, java.lang.String> createIcyMetadataHeaders() {
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.lang.String r1 = "Icy-MetaData"
            java.lang.String r2 = "1"
            r0.put(r1, r2)
            java.util.Map r0 = java.util.Collections.unmodifiableMap(r0)
            return r0
    }

    private int getExtractedSamplesCount() {
            r4 = this;
            com.google.android.exoplayer2.source.SampleQueue[] r4 = r4.sampleQueues
            int r0 = r4.length
            r1 = 0
            r2 = r1
        L5:
            if (r1 >= r0) goto L11
            r3 = r4[r1]
            int r3 = r3.getWriteIndex()
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto L5
        L11:
            return r2
    }

    private long getLargestQueuedTimestampUs() {
            r6 = this;
            com.google.android.exoplayer2.source.SampleQueue[] r6 = r6.sampleQueues
            int r0 = r6.length
            r1 = -9223372036854775808
            r3 = 0
        L6:
            if (r3 >= r0) goto L15
            r4 = r6[r3]
            long r4 = r4.getLargestQueuedTimestampUs()
            long r1 = java.lang.Math.max(r1, r4)
            int r3 = r3 + 1
            goto L6
        L15:
            return r1
    }

    private com.google.android.exoplayer2.source.ProgressiveMediaPeriod.PreparedState getPreparedState() {
            r0 = this;
            com.google.android.exoplayer2.source.ProgressiveMediaPeriod$PreparedState r0 = r0.preparedState
            java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
            com.google.android.exoplayer2.source.ProgressiveMediaPeriod$PreparedState r0 = (com.google.android.exoplayer2.source.ProgressiveMediaPeriod.PreparedState) r0
            return r0
    }

    private boolean isPendingReset() {
            r4 = this;
            long r0 = r4.pendingResetPositionUs
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto Ld
            r4 = 1
            return r4
        Ld:
            r4 = 0
            return r4
    }

    private /* synthetic */ void lambda$new$0() {
            r1 = this;
            boolean r0 = r1.released
            if (r0 != 0) goto Lf
            com.google.android.exoplayer2.source.MediaPeriod$Callback r0 = r1.callback
            java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
            com.google.android.exoplayer2.source.MediaPeriod$Callback r0 = (com.google.android.exoplayer2.source.MediaPeriod.Callback) r0
            r0.onContinueLoadingRequested(r1)
        Lf:
            return
    }

    private void maybeFinishPrepare() {
            r12 = this;
            r0 = 0
            r1 = 1
            com.google.android.exoplayer2.extractor.SeekMap r2 = r12.seekMap
            boolean r3 = r12.released
            if (r3 != 0) goto Le5
            boolean r3 = r12.prepared
            if (r3 != 0) goto Le5
            boolean r3 = r12.sampleQueuesBuilt
            if (r3 == 0) goto Le5
            if (r2 != 0) goto L14
            goto Le5
        L14:
            com.google.android.exoplayer2.source.SampleQueue[] r3 = r12.sampleQueues
            int r4 = r3.length
            r5 = r0
        L18:
            if (r5 >= r4) goto L26
            r6 = r3[r5]
            com.google.android.exoplayer2.Format r6 = r6.getUpstreamFormat()
            if (r6 != 0) goto L24
            goto Le5
        L24:
            int r5 = r5 + r1
            goto L18
        L26:
            com.google.android.exoplayer2.util.ConditionVariable r3 = r12.loadCondition
            r3.close()
            com.google.android.exoplayer2.source.SampleQueue[] r3 = r12.sampleQueues
            int r3 = r3.length
            com.google.android.exoplayer2.source.TrackGroup[] r4 = new com.google.android.exoplayer2.source.TrackGroup[r3]
            boolean[] r5 = new boolean[r3]
            long r6 = r2.getDurationUs()
            r12.durationUs = r6
            r6 = r0
        L39:
            if (r6 >= r3) goto La0
            com.google.android.exoplayer2.source.SampleQueue[] r7 = r12.sampleQueues
            r7 = r7[r6]
            com.google.android.exoplayer2.Format r7 = r7.getUpstreamFormat()
            java.lang.String r8 = r7.sampleMimeType
            boolean r9 = com.google.android.exoplayer2.util.MimeTypes.isAudio(r8)
            if (r9 != 0) goto L54
            boolean r8 = com.google.android.exoplayer2.util.MimeTypes.isVideo(r8)
            if (r8 == 0) goto L52
            goto L54
        L52:
            r8 = r0
            goto L55
        L54:
            r8 = r1
        L55:
            r5[r6] = r8
            boolean r10 = r12.haveAudioVideoTracks
            r8 = r8 | r10
            r12.haveAudioVideoTracks = r8
            com.google.android.exoplayer2.metadata.icy.IcyHeaders r8 = r12.icyHeaders
            if (r8 == 0) goto L93
            if (r9 != 0) goto L6a
            com.google.android.exoplayer2.source.ProgressiveMediaPeriod$TrackId[] r10 = r12.sampleQueueTrackIds
            r10 = r10[r6]
            boolean r10 = r10.isIcyTrack
            if (r10 == 0) goto L84
        L6a:
            com.google.android.exoplayer2.metadata.Metadata r10 = r7.metadata
            if (r10 != 0) goto L78
            com.google.android.exoplayer2.metadata.Metadata r10 = new com.google.android.exoplayer2.metadata.Metadata
            com.google.android.exoplayer2.metadata.Metadata$Entry[] r11 = new com.google.android.exoplayer2.metadata.Metadata.Entry[r1]
            r11[r0] = r8
            r10.<init>(r11)
            goto L80
        L78:
            com.google.android.exoplayer2.metadata.Metadata$Entry[] r11 = new com.google.android.exoplayer2.metadata.Metadata.Entry[r1]
            r11[r0] = r8
            com.google.android.exoplayer2.metadata.Metadata r10 = r10.copyWithAppendedEntries(r11)
        L80:
            com.google.android.exoplayer2.Format r7 = r7.copyWithMetadata(r10)
        L84:
            if (r9 == 0) goto L93
            int r9 = r7.bitrate
            r10 = -1
            if (r9 != r10) goto L93
            int r8 = r8.bitrate
            if (r8 == r10) goto L93
            com.google.android.exoplayer2.Format r7 = r7.copyWithBitrate(r8)
        L93:
            com.google.android.exoplayer2.source.TrackGroup r8 = new com.google.android.exoplayer2.source.TrackGroup
            com.google.android.exoplayer2.Format[] r7 = new com.google.android.exoplayer2.Format[]{r7}
            r8.<init>(r7)
            r4[r6] = r8
            int r6 = r6 + r1
            goto L39
        La0:
            long r6 = r12.length
            r8 = -1
            int r3 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r3 != 0) goto Lb6
            long r6 = r2.getDurationUs()
            r8 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r3 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r3 != 0) goto Lb6
            r0 = r1
        Lb6:
            r12.isLive = r0
            if (r0 == 0) goto Lbc
            r0 = 7
            goto Lbd
        Lbc:
            r0 = r1
        Lbd:
            r12.dataType = r0
            com.google.android.exoplayer2.source.ProgressiveMediaPeriod$PreparedState r0 = new com.google.android.exoplayer2.source.ProgressiveMediaPeriod$PreparedState
            com.google.android.exoplayer2.source.TrackGroupArray r3 = new com.google.android.exoplayer2.source.TrackGroupArray
            r3.<init>(r4)
            r0.<init>(r2, r3, r5)
            r12.preparedState = r0
            r12.prepared = r1
            com.google.android.exoplayer2.source.ProgressiveMediaPeriod$Listener r0 = r12.listener
            long r3 = r12.durationUs
            boolean r1 = r2.isSeekable()
            boolean r2 = r12.isLive
            r0.onSourceInfoRefreshed(r3, r1, r2)
            com.google.android.exoplayer2.source.MediaPeriod$Callback r0 = r12.callback
            java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
            com.google.android.exoplayer2.source.MediaPeriod$Callback r0 = (com.google.android.exoplayer2.source.MediaPeriod.Callback) r0
            r0.onPrepared(r12)
        Le5:
            return
    }

    private void maybeNotifyDownstreamFormat(int r11) {
            r10 = this;
            com.google.android.exoplayer2.source.ProgressiveMediaPeriod$PreparedState r0 = r10.getPreparedState()
            boolean[] r1 = r0.trackNotifiedDownstreamFormats
            boolean r2 = r1[r11]
            if (r2 != 0) goto L27
            com.google.android.exoplayer2.source.TrackGroupArray r0 = r0.tracks
            com.google.android.exoplayer2.source.TrackGroup r0 = r0.get(r11)
            r2 = 0
            com.google.android.exoplayer2.Format r5 = r0.getFormat(r2)
            com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r3 = r10.eventDispatcher
            java.lang.String r0 = r5.sampleMimeType
            int r4 = com.google.android.exoplayer2.util.MimeTypes.getTrackType(r0)
            r7 = 0
            long r8 = r10.lastSeekPositionUs
            r6 = 0
            r3.downstreamFormatChanged(r4, r5, r6, r7, r8)
            r10 = 1
            r1[r11] = r10
        L27:
            return
    }

    private void maybeStartDeferredRetry(int r4) {
            r3 = this;
            com.google.android.exoplayer2.source.ProgressiveMediaPeriod$PreparedState r0 = r3.getPreparedState()
            boolean[] r0 = r0.trackIsAudioVideoFlags
            boolean r1 = r3.pendingDeferredRetry
            if (r1 == 0) goto L3f
            boolean r0 = r0[r4]
            if (r0 == 0) goto L3f
            com.google.android.exoplayer2.source.SampleQueue[] r0 = r3.sampleQueues
            r4 = r0[r4]
            r0 = 0
            boolean r4 = r4.isReady(r0)
            if (r4 == 0) goto L1a
            goto L3f
        L1a:
            r1 = 0
            r3.pendingResetPositionUs = r1
            r3.pendingDeferredRetry = r0
            r4 = 1
            r3.notifyDiscontinuity = r4
            r3.lastSeekPositionUs = r1
            r3.extractedSamplesCountAtStartOfLoad = r0
            com.google.android.exoplayer2.source.SampleQueue[] r4 = r3.sampleQueues
            int r1 = r4.length
        L2a:
            if (r0 >= r1) goto L34
            r2 = r4[r0]
            r2.reset()
            int r0 = r0 + 1
            goto L2a
        L34:
            com.google.android.exoplayer2.source.MediaPeriod$Callback r4 = r3.callback
            java.lang.Object r4 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r4)
            com.google.android.exoplayer2.source.MediaPeriod$Callback r4 = (com.google.android.exoplayer2.source.MediaPeriod.Callback) r4
            r4.onContinueLoadingRequested(r3)
        L3f:
            return
    }

    private com.google.android.exoplayer2.extractor.TrackOutput prepareTrackOutput(com.google.android.exoplayer2.source.ProgressiveMediaPeriod.TrackId r5) {
            r4 = this;
            com.google.android.exoplayer2.source.SampleQueue[] r0 = r4.sampleQueues
            int r0 = r0.length
            r1 = 0
        L4:
            if (r1 >= r0) goto L18
            com.google.android.exoplayer2.source.ProgressiveMediaPeriod$TrackId[] r2 = r4.sampleQueueTrackIds
            r2 = r2[r1]
            boolean r2 = r5.equals(r2)
            if (r2 == 0) goto L15
            com.google.android.exoplayer2.source.SampleQueue[] r4 = r4.sampleQueues
            r4 = r4[r1]
            return r4
        L15:
            int r1 = r1 + 1
            goto L4
        L18:
            com.google.android.exoplayer2.source.SampleQueue r1 = new com.google.android.exoplayer2.source.SampleQueue
            com.google.android.exoplayer2.upstream.Allocator r2 = r4.allocator
            com.google.android.exoplayer2.drm.DrmSessionManager<?> r3 = r4.drmSessionManager
            r1.<init>(r2, r3)
            r1.setUpstreamFormatChangeListener(r4)
            com.google.android.exoplayer2.source.ProgressiveMediaPeriod$TrackId[] r2 = r4.sampleQueueTrackIds
            int r3 = r0 + 1
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r2, r3)
            com.google.android.exoplayer2.source.ProgressiveMediaPeriod$TrackId[] r2 = (com.google.android.exoplayer2.source.ProgressiveMediaPeriod.TrackId[]) r2
            r2[r0] = r5
            java.lang.Object[] r5 = com.google.android.exoplayer2.util.Util.castNonNullTypeArray(r2)
            com.google.android.exoplayer2.source.ProgressiveMediaPeriod$TrackId[] r5 = (com.google.android.exoplayer2.source.ProgressiveMediaPeriod.TrackId[]) r5
            r4.sampleQueueTrackIds = r5
            com.google.android.exoplayer2.source.SampleQueue[] r5 = r4.sampleQueues
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r5, r3)
            com.google.android.exoplayer2.source.SampleQueue[] r5 = (com.google.android.exoplayer2.source.SampleQueue[]) r5
            r5[r0] = r1
            java.lang.Object[] r5 = com.google.android.exoplayer2.util.Util.castNonNullTypeArray(r5)
            com.google.android.exoplayer2.source.SampleQueue[] r5 = (com.google.android.exoplayer2.source.SampleQueue[]) r5
            r4.sampleQueues = r5
            return r1
    }

    private boolean seekInsideBufferUs(boolean[] r5, long r6) {
            r4 = this;
            com.google.android.exoplayer2.source.SampleQueue[] r0 = r4.sampleQueues
            int r0 = r0.length
            r1 = 0
            r2 = r1
        L5:
            if (r2 >= r0) goto L1d
            com.google.android.exoplayer2.source.SampleQueue[] r3 = r4.sampleQueues
            r3 = r3[r2]
            boolean r3 = r3.seekTo(r6, r1)
            if (r3 != 0) goto L1a
            boolean r3 = r5[r2]
            if (r3 != 0) goto L19
            boolean r3 = r4.haveAudioVideoTracks
            if (r3 != 0) goto L1a
        L19:
            return r1
        L1a:
            int r2 = r2 + 1
            goto L5
        L1d:
            r4 = 1
            return r4
    }

    private void startLoading() {
            r17 = this;
            r1 = r17
            com.google.android.exoplayer2.source.ProgressiveMediaPeriod$ExtractingLoadable r0 = new com.google.android.exoplayer2.source.ProgressiveMediaPeriod$ExtractingLoadable
            android.net.Uri r2 = r1.uri
            com.google.android.exoplayer2.upstream.DataSource r3 = r1.dataSource
            com.google.android.exoplayer2.source.ProgressiveMediaPeriod$ExtractorHolder r4 = r1.extractorHolder
            com.google.android.exoplayer2.util.ConditionVariable r6 = r1.loadCondition
            r5 = r17
            r0.<init>(r1, r2, r3, r4, r5, r6)
            boolean r2 = r1.prepared
            if (r2 == 0) goto L4a
            com.google.android.exoplayer2.source.ProgressiveMediaPeriod$PreparedState r2 = r1.getPreparedState()
            com.google.android.exoplayer2.extractor.SeekMap r2 = r2.seekMap
            boolean r3 = r1.isPendingReset()
            com.google.android.exoplayer2.util.Assertions.checkState(r3)
            long r3 = r1.durationUs
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 == 0) goto L39
            long r7 = r1.pendingResetPositionUs
            int r3 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r3 <= 0) goto L39
            r0 = 1
            r1.loadingFinished = r0
            r1.pendingResetPositionUs = r5
            return
        L39:
            long r3 = r1.pendingResetPositionUs
            com.google.android.exoplayer2.extractor.SeekMap$SeekPoints r2 = r2.getSeekPoints(r3)
            com.google.android.exoplayer2.extractor.SeekPoint r2 = r2.first
            long r2 = r2.position
            long r7 = r1.pendingResetPositionUs
            com.google.android.exoplayer2.source.ProgressiveMediaPeriod.ExtractingLoadable.access$400(r0, r2, r7)
            r1.pendingResetPositionUs = r5
        L4a:
            int r2 = r1.getExtractedSamplesCount()
            r1.extractedSamplesCountAtStartOfLoad = r2
            com.google.android.exoplayer2.upstream.Loader r2 = r1.loader
            com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy r3 = r1.loadErrorHandlingPolicy
            int r4 = r1.dataType
            int r3 = r3.getMinimumLoadableRetryCount(r4)
            long r15 = r2.startLoading(r0, r1, r3)
            com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r4 = r1.eventDispatcher
            com.google.android.exoplayer2.upstream.DataSpec r5 = com.google.android.exoplayer2.source.ProgressiveMediaPeriod.ExtractingLoadable.access$000(r0)
            long r11 = com.google.android.exoplayer2.source.ProgressiveMediaPeriod.ExtractingLoadable.access$200(r0)
            long r13 = r1.durationUs
            r6 = 1
            r7 = -1
            r8 = 0
            r9 = 0
            r10 = 0
            r4.loadStarted(r5, r6, r7, r8, r9, r10, r11, r13, r15)
            return
    }

    private boolean suppressRead() {
            r1 = this;
            boolean r0 = r1.notifyDiscontinuity
            if (r0 != 0) goto Ld
            boolean r1 = r1.isPendingReset()
            if (r1 == 0) goto Lb
            goto Ld
        Lb:
            r1 = 0
            return r1
        Ld:
            r1 = 1
            return r1
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public boolean continueLoading(long r1) {
            r0 = this;
            boolean r1 = r0.loadingFinished
            if (r1 != 0) goto L2d
            com.google.android.exoplayer2.upstream.Loader r1 = r0.loader
            boolean r1 = r1.hasFatalError()
            if (r1 != 0) goto L2d
            boolean r1 = r0.pendingDeferredRetry
            if (r1 != 0) goto L2d
            boolean r1 = r0.prepared
            if (r1 == 0) goto L19
            int r1 = r0.enabledTrackCount
            if (r1 != 0) goto L19
            goto L2d
        L19:
            com.google.android.exoplayer2.util.ConditionVariable r1 = r0.loadCondition
            boolean r1 = r1.open()
            com.google.android.exoplayer2.upstream.Loader r2 = r0.loader
            boolean r2 = r2.isLoading()
            if (r2 != 0) goto L2c
            r0.startLoading()
            r0 = 1
            return r0
        L2c:
            return r1
        L2d:
            r0 = 0
            return r0
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public void discardBuffer(long r6, boolean r8) {
            r5 = this;
            boolean r0 = r5.isPendingReset()
            if (r0 == 0) goto L7
            goto L1f
        L7:
            com.google.android.exoplayer2.source.ProgressiveMediaPeriod$PreparedState r0 = r5.getPreparedState()
            boolean[] r0 = r0.trackEnabledStates
            com.google.android.exoplayer2.source.SampleQueue[] r1 = r5.sampleQueues
            int r1 = r1.length
            r2 = 0
        L11:
            if (r2 >= r1) goto L1f
            com.google.android.exoplayer2.source.SampleQueue[] r3 = r5.sampleQueues
            r3 = r3[r2]
            boolean r4 = r0[r2]
            r3.discardTo(r6, r8, r4)
            int r2 = r2 + 1
            goto L11
        L1f:
            return
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
    public void endTracks() {
            r1 = this;
            r0 = 1
            r1.sampleQueuesBuilt = r0
            android.os.Handler r0 = r1.handler
            java.lang.Runnable r1 = r1.maybeFinishPrepareRunnable
            r0.post(r1)
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long getAdjustedSeekPositionUs(long r9, com.google.android.exoplayer2.SeekParameters r11) {
            r8 = this;
            com.google.android.exoplayer2.source.ProgressiveMediaPeriod$PreparedState r8 = r8.getPreparedState()
            com.google.android.exoplayer2.extractor.SeekMap r8 = r8.seekMap
            boolean r0 = r8.isSeekable()
            if (r0 != 0) goto Lf
            r8 = 0
            return r8
        Lf:
            com.google.android.exoplayer2.extractor.SeekMap$SeekPoints r8 = r8.getSeekPoints(r9)
            com.google.android.exoplayer2.extractor.SeekPoint r0 = r8.first
            long r4 = r0.timeUs
            com.google.android.exoplayer2.extractor.SeekPoint r8 = r8.second
            long r6 = r8.timeUs
            r1 = r9
            r3 = r11
            long r8 = com.google.android.exoplayer2.util.Util.resolveSeekPositionUs(r1, r3, r4, r6)
            return r8
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public long getBufferedPositionUs() {
            r11 = this;
            com.google.android.exoplayer2.source.ProgressiveMediaPeriod$PreparedState r0 = r11.getPreparedState()
            boolean[] r0 = r0.trackIsAudioVideoFlags
            boolean r1 = r11.loadingFinished
            r2 = -9223372036854775808
            if (r1 == 0) goto Ld
            return r2
        Ld:
            boolean r1 = r11.isPendingReset()
            if (r1 == 0) goto L16
            long r0 = r11.pendingResetPositionUs
            return r0
        L16:
            boolean r1 = r11.haveAudioVideoTracks
            r4 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            if (r1 == 0) goto L43
            com.google.android.exoplayer2.source.SampleQueue[] r1 = r11.sampleQueues
            int r1 = r1.length
            r6 = 0
            r7 = r4
        L24:
            if (r6 >= r1) goto L44
            boolean r9 = r0[r6]
            if (r9 == 0) goto L40
            com.google.android.exoplayer2.source.SampleQueue[] r9 = r11.sampleQueues
            r9 = r9[r6]
            boolean r9 = r9.isLastSampleQueued()
            if (r9 != 0) goto L40
            com.google.android.exoplayer2.source.SampleQueue[] r9 = r11.sampleQueues
            r9 = r9[r6]
            long r9 = r9.getLargestQueuedTimestampUs()
            long r7 = java.lang.Math.min(r7, r9)
        L40:
            int r6 = r6 + 1
            goto L24
        L43:
            r7 = r4
        L44:
            int r0 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r0 != 0) goto L4c
            long r7 = r11.getLargestQueuedTimestampUs()
        L4c:
            int r0 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r0 != 0) goto L53
            long r0 = r11.lastSeekPositionUs
            return r0
        L53:
            return r7
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public long getNextLoadPositionUs() {
            r2 = this;
            int r0 = r2.enabledTrackCount
            if (r0 != 0) goto L7
            r0 = -9223372036854775808
            return r0
        L7:
            long r0 = r2.getBufferedPositionUs()
            return r0
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public com.google.android.exoplayer2.source.TrackGroupArray getTrackGroups() {
            r0 = this;
            com.google.android.exoplayer2.source.ProgressiveMediaPeriod$PreparedState r0 = r0.getPreparedState()
            com.google.android.exoplayer2.source.TrackGroupArray r0 = r0.tracks
            return r0
    }

    public com.google.android.exoplayer2.extractor.TrackOutput icyTrack() {
            r3 = this;
            com.google.android.exoplayer2.source.ProgressiveMediaPeriod$TrackId r0 = new com.google.android.exoplayer2.source.ProgressiveMediaPeriod$TrackId
            r1 = 0
            r2 = 1
            r0.<init>(r1, r2)
            com.google.android.exoplayer2.extractor.TrackOutput r3 = r3.prepareTrackOutput(r0)
            return r3
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public boolean isLoading() {
            r1 = this;
            com.google.android.exoplayer2.upstream.Loader r0 = r1.loader
            boolean r0 = r0.isLoading()
            if (r0 == 0) goto L12
            com.google.android.exoplayer2.util.ConditionVariable r1 = r1.loadCondition
            boolean r1 = r1.isOpen()
            if (r1 == 0) goto L12
            r1 = 1
            return r1
        L12:
            r1 = 0
            return r1
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public boolean isReadingFromNetwork() {
            r0 = this;
            com.google.android.exoplayer2.upstream.DataSource r0 = r0.dataSource
            boolean r0 = r0.isReadingFromNetwork()
            return r0
    }

    public boolean isReady(int r2) {
            r1 = this;
            boolean r0 = r1.suppressRead()
            if (r0 != 0) goto L14
            com.google.android.exoplayer2.source.SampleQueue[] r0 = r1.sampleQueues
            r2 = r0[r2]
            boolean r1 = r1.loadingFinished
            boolean r1 = r2.isReady(r1)
            if (r1 == 0) goto L14
            r1 = 1
            return r1
        L14:
            r1 = 0
            return r1
    }

    public void maybeThrowError() throws java.io.IOException {
            r2 = this;
            com.google.android.exoplayer2.upstream.Loader r0 = r2.loader
            com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy r1 = r2.loadErrorHandlingPolicy
            int r2 = r2.dataType
            int r2 = r1.getMinimumLoadableRetryCount(r2)
            r0.maybeThrowError(r2)
            return
    }

    public void maybeThrowError(int r2) throws java.io.IOException {
            r1 = this;
            com.google.android.exoplayer2.source.SampleQueue[] r0 = r1.sampleQueues
            r2 = r0[r2]
            r2.maybeThrowError()
            r1.maybeThrowError()
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public void maybeThrowPrepareError() throws java.io.IOException {
            r1 = this;
            r1.maybeThrowError()
            boolean r0 = r1.loadingFinished
            if (r0 == 0) goto L14
            boolean r1 = r1.prepared
            if (r1 == 0) goto Lc
            goto L14
        Lc:
            com.google.android.exoplayer2.ParserException r1 = new com.google.android.exoplayer2.ParserException
            java.lang.String r0 = "Loading finished before preparation is complete."
            r1.<init>(r0)
            throw r1
        L14:
            return
    }

    public void onLoadCanceled(com.google.android.exoplayer2.source.ProgressiveMediaPeriod.ExtractingLoadable r21, long r22, long r24, boolean r26) {
            r20 = this;
            r0 = r20
            com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r1 = r0.eventDispatcher
            com.google.android.exoplayer2.upstream.DataSpec r2 = com.google.android.exoplayer2.source.ProgressiveMediaPeriod.ExtractingLoadable.access$000(r21)
            com.google.android.exoplayer2.upstream.StatsDataSource r3 = com.google.android.exoplayer2.source.ProgressiveMediaPeriod.ExtractingLoadable.access$100(r21)
            android.net.Uri r3 = r3.getLastOpenedUri()
            com.google.android.exoplayer2.upstream.StatsDataSource r4 = com.google.android.exoplayer2.source.ProgressiveMediaPeriod.ExtractingLoadable.access$100(r21)
            java.util.Map r4 = r4.getLastResponseHeaders()
            long r10 = com.google.android.exoplayer2.source.ProgressiveMediaPeriod.ExtractingLoadable.access$200(r21)
            long r12 = r0.durationUs
            com.google.android.exoplayer2.upstream.StatsDataSource r5 = com.google.android.exoplayer2.source.ProgressiveMediaPeriod.ExtractingLoadable.access$100(r21)
            long r18 = r5.getBytesRead()
            r5 = 1
            r6 = -1
            r7 = 0
            r8 = 0
            r9 = 0
            r14 = r22
            r16 = r24
            r1.loadCanceled(r2, r3, r4, r5, r6, r7, r8, r9, r10, r12, r14, r16, r18)
            if (r26 != 0) goto L54
            r20.copyLengthFromLoader(r21)
            com.google.android.exoplayer2.source.SampleQueue[] r1 = r0.sampleQueues
            int r2 = r1.length
            r3 = 0
        L3b:
            if (r3 >= r2) goto L45
            r4 = r1[r3]
            r4.reset()
            int r3 = r3 + 1
            goto L3b
        L45:
            int r1 = r0.enabledTrackCount
            if (r1 <= 0) goto L54
            com.google.android.exoplayer2.source.MediaPeriod$Callback r1 = r0.callback
            java.lang.Object r1 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r1)
            com.google.android.exoplayer2.source.MediaPeriod$Callback r1 = (com.google.android.exoplayer2.source.MediaPeriod.Callback) r1
            r1.onContinueLoadingRequested(r0)
        L54:
            return
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Callback
    public /* bridge */ /* synthetic */ void onLoadCanceled(com.google.android.exoplayer2.upstream.Loader.Loadable r1, long r2, long r4, boolean r6) {
            r0 = this;
            com.google.android.exoplayer2.source.ProgressiveMediaPeriod$ExtractingLoadable r1 = (com.google.android.exoplayer2.source.ProgressiveMediaPeriod.ExtractingLoadable) r1
            r0.onLoadCanceled(r1, r2, r4, r6)
            return
    }

    public void onLoadCompleted(com.google.android.exoplayer2.source.ProgressiveMediaPeriod.ExtractingLoadable r26, long r27, long r29) {
            r25 = this;
            r0 = r25
            long r1 = r0.durationUs
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L2e
            com.google.android.exoplayer2.extractor.SeekMap r1 = r0.seekMap
            if (r1 == 0) goto L2e
            boolean r1 = r1.isSeekable()
            long r2 = r0.getLargestQueuedTimestampUs()
            r4 = -9223372036854775808
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 != 0) goto L22
            r2 = 0
            goto L25
        L22:
            r4 = 10000(0x2710, double:4.9407E-320)
            long r2 = r2 + r4
        L25:
            r0.durationUs = r2
            com.google.android.exoplayer2.source.ProgressiveMediaPeriod$Listener r4 = r0.listener
            boolean r5 = r0.isLive
            r4.onSourceInfoRefreshed(r2, r1, r5)
        L2e:
            com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r6 = r0.eventDispatcher
            com.google.android.exoplayer2.upstream.DataSpec r7 = com.google.android.exoplayer2.source.ProgressiveMediaPeriod.ExtractingLoadable.access$000(r26)
            com.google.android.exoplayer2.upstream.StatsDataSource r1 = com.google.android.exoplayer2.source.ProgressiveMediaPeriod.ExtractingLoadable.access$100(r26)
            android.net.Uri r8 = r1.getLastOpenedUri()
            com.google.android.exoplayer2.upstream.StatsDataSource r1 = com.google.android.exoplayer2.source.ProgressiveMediaPeriod.ExtractingLoadable.access$100(r26)
            java.util.Map r9 = r1.getLastResponseHeaders()
            long r15 = com.google.android.exoplayer2.source.ProgressiveMediaPeriod.ExtractingLoadable.access$200(r26)
            long r1 = r0.durationUs
            com.google.android.exoplayer2.upstream.StatsDataSource r3 = com.google.android.exoplayer2.source.ProgressiveMediaPeriod.ExtractingLoadable.access$100(r26)
            long r23 = r3.getBytesRead()
            r10 = 1
            r11 = -1
            r12 = 0
            r13 = 0
            r14 = 0
            r19 = r27
            r21 = r29
            r17 = r1
            r6.loadCompleted(r7, r8, r9, r10, r11, r12, r13, r14, r15, r17, r19, r21, r23)
            r25.copyLengthFromLoader(r26)
            r1 = 1
            r0.loadingFinished = r1
            com.google.android.exoplayer2.source.MediaPeriod$Callback r1 = r0.callback
            java.lang.Object r1 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r1)
            com.google.android.exoplayer2.source.MediaPeriod$Callback r1 = (com.google.android.exoplayer2.source.MediaPeriod.Callback) r1
            r1.onContinueLoadingRequested(r0)
            return
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Callback
    public /* bridge */ /* synthetic */ void onLoadCompleted(com.google.android.exoplayer2.upstream.Loader.Loadable r1, long r2, long r4) {
            r0 = this;
            com.google.android.exoplayer2.source.ProgressiveMediaPeriod$ExtractingLoadable r1 = (com.google.android.exoplayer2.source.ProgressiveMediaPeriod.ExtractingLoadable) r1
            r0.onLoadCompleted(r1, r2, r4)
            return
    }

    public com.google.android.exoplayer2.upstream.Loader.LoadErrorAction onLoadError(com.google.android.exoplayer2.source.ProgressiveMediaPeriod.ExtractingLoadable r25, long r26, long r28, java.io.IOException r30, int r31) {
            r24 = this;
            r0 = r24
            r24.copyLengthFromLoader(r25)
            com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy r1 = r0.loadErrorHandlingPolicy
            int r2 = r0.dataType
            r3 = r28
            r5 = r30
            r6 = r31
            long r1 = r1.getRetryDelayMsFor(r2, r3, r5, r6)
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            r4 = 1
            if (r3 != 0) goto L22
            com.google.android.exoplayer2.upstream.Loader$LoadErrorAction r1 = com.google.android.exoplayer2.upstream.Loader.DONT_RETRY_FATAL
            r6 = r25
            goto L3d
        L22:
            int r3 = r0.getExtractedSamplesCount()
            int r5 = r0.extractedSamplesCountAtStartOfLoad
            if (r3 <= r5) goto L2e
            r5 = r4
        L2b:
            r6 = r25
            goto L30
        L2e:
            r5 = 0
            goto L2b
        L30:
            boolean r3 = r0.configureRetry(r6, r3)
            if (r3 == 0) goto L3b
            com.google.android.exoplayer2.upstream.Loader$LoadErrorAction r1 = com.google.android.exoplayer2.upstream.Loader.createRetryAction(r5, r1)
            goto L3d
        L3b:
            com.google.android.exoplayer2.upstream.Loader$LoadErrorAction r1 = com.google.android.exoplayer2.upstream.Loader.DONT_RETRY
        L3d:
            com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r3 = r0.eventDispatcher
            r2 = r4
            com.google.android.exoplayer2.upstream.DataSpec r4 = com.google.android.exoplayer2.source.ProgressiveMediaPeriod.ExtractingLoadable.access$000(r6)
            com.google.android.exoplayer2.upstream.StatsDataSource r5 = com.google.android.exoplayer2.source.ProgressiveMediaPeriod.ExtractingLoadable.access$100(r6)
            android.net.Uri r5 = r5.getLastOpenedUri()
            com.google.android.exoplayer2.upstream.StatsDataSource r7 = com.google.android.exoplayer2.source.ProgressiveMediaPeriod.ExtractingLoadable.access$100(r6)
            java.util.Map r7 = r7.getLastResponseHeaders()
            long r12 = com.google.android.exoplayer2.source.ProgressiveMediaPeriod.ExtractingLoadable.access$200(r6)
            long r14 = r0.durationUs
            com.google.android.exoplayer2.upstream.StatsDataSource r0 = com.google.android.exoplayer2.source.ProgressiveMediaPeriod.ExtractingLoadable.access$100(r6)
            long r20 = r0.getBytesRead()
            boolean r0 = r1.isRetry()
            r23 = r0 ^ 1
            r6 = r7
            r7 = 1
            r8 = -1
            r9 = 0
            r10 = 0
            r11 = 0
            r16 = r26
            r18 = r28
            r22 = r30
            r3.loadError(r4, r5, r6, r7, r8, r9, r10, r11, r12, r14, r16, r18, r20, r22, r23)
            return r1
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Callback
    public /* bridge */ /* synthetic */ com.google.android.exoplayer2.upstream.Loader.LoadErrorAction onLoadError(com.google.android.exoplayer2.upstream.Loader.Loadable r1, long r2, long r4, java.io.IOException r6, int r7) {
            r0 = this;
            com.google.android.exoplayer2.source.ProgressiveMediaPeriod$ExtractingLoadable r1 = (com.google.android.exoplayer2.source.ProgressiveMediaPeriod.ExtractingLoadable) r1
            com.google.android.exoplayer2.upstream.Loader$LoadErrorAction r0 = r0.onLoadError(r1, r2, r4, r6, r7)
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.ReleaseCallback
    public void onLoaderReleased() {
            r4 = this;
            com.google.android.exoplayer2.source.SampleQueue[] r0 = r4.sampleQueues
            int r1 = r0.length
            r2 = 0
        L4:
            if (r2 >= r1) goto Le
            r3 = r0[r2]
            r3.release()
            int r2 = r2 + 1
            goto L4
        Le:
            com.google.android.exoplayer2.source.ProgressiveMediaPeriod$ExtractorHolder r4 = r4.extractorHolder
            r4.release()
            return
    }

    @Override // com.google.android.exoplayer2.source.SampleQueue.UpstreamFormatChangedListener
    public void onUpstreamFormatChanged(com.google.android.exoplayer2.Format r1) {
            r0 = this;
            android.os.Handler r1 = r0.handler
            java.lang.Runnable r0 = r0.maybeFinishPrepareRunnable
            r1.post(r0)
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public void prepare(com.google.android.exoplayer2.source.MediaPeriod.Callback r1, long r2) {
            r0 = this;
            r0.callback = r1
            com.google.android.exoplayer2.util.ConditionVariable r1 = r0.loadCondition
            r1.open()
            r0.startLoading()
            return
    }

    public int readData(int r10, com.google.android.exoplayer2.FormatHolder r11, com.google.android.exoplayer2.decoder.DecoderInputBuffer r12, boolean r13) {
            r9 = this;
            boolean r0 = r9.suppressRead()
            r1 = -3
            if (r0 == 0) goto L8
            return r1
        L8:
            r9.maybeNotifyDownstreamFormat(r10)
            com.google.android.exoplayer2.source.SampleQueue[] r0 = r9.sampleQueues
            r2 = r0[r10]
            boolean r6 = r9.loadingFinished
            long r7 = r9.lastSeekPositionUs
            r3 = r11
            r4 = r12
            r5 = r13
            int r11 = r2.read(r3, r4, r5, r6, r7)
            if (r11 != r1) goto L1f
            r9.maybeStartDeferredRetry(r10)
        L1f:
            return r11
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long readDiscontinuity() {
            r2 = this;
            boolean r0 = r2.notifiedReadingStarted
            if (r0 != 0) goto Lc
            com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r0 = r2.eventDispatcher
            r0.readingStarted()
            r0 = 1
            r2.notifiedReadingStarted = r0
        Lc:
            boolean r0 = r2.notifyDiscontinuity
            if (r0 == 0) goto L22
            boolean r0 = r2.loadingFinished
            if (r0 != 0) goto L1c
            int r0 = r2.getExtractedSamplesCount()
            int r1 = r2.extractedSamplesCountAtStartOfLoad
            if (r0 <= r1) goto L22
        L1c:
            r0 = 0
            r2.notifyDiscontinuity = r0
            long r0 = r2.lastSeekPositionUs
            return r0
        L22:
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            return r0
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public void reevaluateBuffer(long r1) {
            r0 = this;
            return
    }

    public void release() {
            r4 = this;
            boolean r0 = r4.prepared
            if (r0 == 0) goto L12
            com.google.android.exoplayer2.source.SampleQueue[] r0 = r4.sampleQueues
            int r1 = r0.length
            r2 = 0
        L8:
            if (r2 >= r1) goto L12
            r3 = r0[r2]
            r3.preRelease()
            int r2 = r2 + 1
            goto L8
        L12:
            com.google.android.exoplayer2.upstream.Loader r0 = r4.loader
            r0.release(r4)
            android.os.Handler r0 = r4.handler
            r1 = 0
            r0.removeCallbacksAndMessages(r1)
            r4.callback = r1
            r0 = 1
            r4.released = r0
            com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r4 = r4.eventDispatcher
            r4.mediaPeriodReleased()
            return
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
    public void seekMap(com.google.android.exoplayer2.extractor.SeekMap r3) {
            r2 = this;
            com.google.android.exoplayer2.metadata.icy.IcyHeaders r0 = r2.icyHeaders
            if (r0 != 0) goto L5
            goto Lf
        L5:
            com.google.android.exoplayer2.extractor.SeekMap$Unseekable r3 = new com.google.android.exoplayer2.extractor.SeekMap$Unseekable
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r3.<init>(r0)
        Lf:
            r2.seekMap = r3
            android.os.Handler r3 = r2.handler
            java.lang.Runnable r2 = r2.maybeFinishPrepareRunnable
            r3.post(r2)
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long seekToUs(long r5) {
            r4 = this;
            com.google.android.exoplayer2.source.ProgressiveMediaPeriod$PreparedState r0 = r4.getPreparedState()
            com.google.android.exoplayer2.extractor.SeekMap r1 = r0.seekMap
            boolean[] r0 = r0.trackIsAudioVideoFlags
            r1.isSeekable()
            boolean r1 = r1.isSeekable()
            if (r1 == 0) goto L12
            goto L14
        L12:
            r5 = 0
        L14:
            r1 = 0
            r4.notifyDiscontinuity = r1
            r4.lastSeekPositionUs = r5
            boolean r2 = r4.isPendingReset()
            if (r2 == 0) goto L22
            r4.pendingResetPositionUs = r5
            return r5
        L22:
            int r2 = r4.dataType
            r3 = 7
            if (r2 == r3) goto L2e
            boolean r0 = r4.seekInsideBufferUs(r0, r5)
            if (r0 == 0) goto L2e
            return r5
        L2e:
            r4.pendingDeferredRetry = r1
            r4.pendingResetPositionUs = r5
            r4.loadingFinished = r1
            com.google.android.exoplayer2.upstream.Loader r0 = r4.loader
            r0.isLoading()
            com.google.android.exoplayer2.upstream.Loader r0 = r4.loader
            boolean r0 = r0.isLoading()
            if (r0 == 0) goto L47
            com.google.android.exoplayer2.upstream.Loader r4 = r4.loader
            r4.cancelLoading()
            return r5
        L47:
            com.google.android.exoplayer2.upstream.Loader r0 = r4.loader
            r0.clearFatalError()
            com.google.android.exoplayer2.source.SampleQueue[] r4 = r4.sampleQueues
            int r0 = r4.length
        L4f:
            if (r1 >= r0) goto L59
            r2 = r4[r1]
            r2.reset()
            int r1 = r1 + 1
            goto L4f
        L59:
            return r5
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long selectTracks(com.google.android.exoplayer2.trackselection.TrackSelection[] r9, boolean[] r10, com.google.android.exoplayer2.source.SampleStream[] r11, boolean[] r12, long r13) {
            r8 = this;
            com.google.android.exoplayer2.source.ProgressiveMediaPeriod$PreparedState r0 = r8.getPreparedState()
            com.google.android.exoplayer2.source.TrackGroupArray r1 = r0.tracks
            boolean[] r0 = r0.trackEnabledStates
            int r2 = r8.enabledTrackCount
            r3 = 0
            r4 = r3
        Lc:
            int r5 = r9.length
            r6 = 1
            if (r4 >= r5) goto L32
            r5 = r11[r4]
            if (r5 == 0) goto L2f
            r7 = r9[r4]
            if (r7 == 0) goto L1c
            boolean r7 = r10[r4]
            if (r7 != 0) goto L2f
        L1c:
            int r5 = r5.getTrack()
            boolean r7 = r0[r5]
            com.google.android.exoplayer2.util.Assertions.checkState(r7)
            int r7 = r8.enabledTrackCount
            int r7 = r7 - r6
            r8.enabledTrackCount = r7
            r0[r5] = r3
            r5 = 0
            r11[r4] = r5
        L2f:
            int r4 = r4 + 1
            goto Lc
        L32:
            boolean r10 = r8.seenFirstTrackSelection
            if (r10 == 0) goto L3c
            if (r2 != 0) goto L3a
        L38:
            r10 = r6
            goto L43
        L3a:
            r10 = r3
            goto L43
        L3c:
            r4 = 0
            int r10 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            if (r10 == 0) goto L3a
            goto L38
        L43:
            r2 = r3
        L44:
            int r4 = r9.length
            if (r2 >= r4) goto L9d
            r4 = r11[r2]
            if (r4 != 0) goto L9a
            r4 = r9[r2]
            if (r4 == 0) goto L9a
            int r5 = r4.length()
            if (r5 != r6) goto L57
            r5 = r6
            goto L58
        L57:
            r5 = r3
        L58:
            com.google.android.exoplayer2.util.Assertions.checkState(r5)
            int r5 = r4.getIndexInTrackGroup(r3)
            if (r5 != 0) goto L63
            r5 = r6
            goto L64
        L63:
            r5 = r3
        L64:
            com.google.android.exoplayer2.util.Assertions.checkState(r5)
            com.google.android.exoplayer2.source.TrackGroup r4 = r4.getTrackGroup()
            int r4 = r1.indexOf(r4)
            boolean r5 = r0[r4]
            r5 = r5 ^ r6
            com.google.android.exoplayer2.util.Assertions.checkState(r5)
            int r5 = r8.enabledTrackCount
            int r5 = r5 + r6
            r8.enabledTrackCount = r5
            r0[r4] = r6
            com.google.android.exoplayer2.source.ProgressiveMediaPeriod$SampleStreamImpl r5 = new com.google.android.exoplayer2.source.ProgressiveMediaPeriod$SampleStreamImpl
            r5.<init>(r8, r4)
            r11[r2] = r5
            r12[r2] = r6
            if (r10 != 0) goto L9a
            com.google.android.exoplayer2.source.SampleQueue[] r10 = r8.sampleQueues
            r10 = r10[r4]
            boolean r4 = r10.seekTo(r13, r6)
            if (r4 != 0) goto L99
            int r10 = r10.getReadIndex()
            if (r10 == 0) goto L99
            r10 = r6
            goto L9a
        L99:
            r10 = r3
        L9a:
            int r2 = r2 + 1
            goto L44
        L9d:
            int r9 = r8.enabledTrackCount
            if (r9 != 0) goto Lcd
            r8.pendingDeferredRetry = r3
            r8.notifyDiscontinuity = r3
            com.google.android.exoplayer2.upstream.Loader r9 = r8.loader
            boolean r9 = r9.isLoading()
            if (r9 == 0) goto Lc0
            com.google.android.exoplayer2.source.SampleQueue[] r9 = r8.sampleQueues
            int r10 = r9.length
        Lb0:
            if (r3 >= r10) goto Lba
            r11 = r9[r3]
            r11.discardToEnd()
            int r3 = r3 + 1
            goto Lb0
        Lba:
            com.google.android.exoplayer2.upstream.Loader r9 = r8.loader
            r9.cancelLoading()
            goto Ldf
        Lc0:
            com.google.android.exoplayer2.source.SampleQueue[] r9 = r8.sampleQueues
            int r10 = r9.length
        Lc3:
            if (r3 >= r10) goto Ldf
            r11 = r9[r3]
            r11.reset()
            int r3 = r3 + 1
            goto Lc3
        Lcd:
            if (r10 == 0) goto Ldf
            long r13 = r8.seekToUs(r13)
        Ld3:
            int r9 = r11.length
            if (r3 >= r9) goto Ldf
            r9 = r11[r3]
            if (r9 == 0) goto Ldc
            r12[r3] = r6
        Ldc:
            int r3 = r3 + 1
            goto Ld3
        Ldf:
            r8.seenFirstTrackSelection = r6
            return r13
    }

    public int skipData(int r4, long r5) {
            r3 = this;
            boolean r0 = r3.suppressRead()
            if (r0 == 0) goto L8
            r3 = 0
            return r3
        L8:
            r3.maybeNotifyDownstreamFormat(r4)
            com.google.android.exoplayer2.source.SampleQueue[] r0 = r3.sampleQueues
            r0 = r0[r4]
            boolean r1 = r3.loadingFinished
            if (r1 == 0) goto L20
            long r1 = r0.getLargestQueuedTimestampUs()
            int r1 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r1 <= 0) goto L20
            int r5 = r0.advanceToEnd()
            goto L24
        L20:
            int r5 = r0.advanceTo(r5)
        L24:
            if (r5 != 0) goto L29
            r3.maybeStartDeferredRetry(r4)
        L29:
            return r5
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
    public com.google.android.exoplayer2.extractor.TrackOutput track(int r2, int r3) {
            r1 = this;
            com.google.android.exoplayer2.source.ProgressiveMediaPeriod$TrackId r3 = new com.google.android.exoplayer2.source.ProgressiveMediaPeriod$TrackId
            r0 = 0
            r3.<init>(r2, r0)
            com.google.android.exoplayer2.extractor.TrackOutput r1 = r1.prepareTrackOutput(r3)
            return r1
    }
}
