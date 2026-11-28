package com.google.android.exoplayer2.source;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class SingleSampleMediaPeriod implements com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.upstream.Loader.Callback<com.google.android.exoplayer2.source.SingleSampleMediaPeriod.SourceLoadable> {
    private static final int INITIAL_SAMPLE_SIZE = 1024;
    private final com.google.android.exoplayer2.upstream.DataSource.Factory dataSourceFactory;
    private final com.google.android.exoplayer2.upstream.DataSpec dataSpec;
    private final long durationUs;
    private int errorCount;
    private final com.google.android.exoplayer2.source.MediaSourceEventListener.EventDispatcher eventDispatcher;
    final com.google.android.exoplayer2.Format format;
    private final com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy loadErrorHandlingPolicy;
    final com.google.android.exoplayer2.upstream.Loader loader;
    boolean loadingFinished;
    boolean notifiedReadingStarted;
    byte[] sampleData;
    int sampleSize;
    private final java.util.ArrayList<com.google.android.exoplayer2.source.SingleSampleMediaPeriod.SampleStreamImpl> sampleStreams;
    private final com.google.android.exoplayer2.source.TrackGroupArray tracks;
    private final com.google.android.exoplayer2.upstream.TransferListener transferListener;
    final boolean treatLoadErrorsAsEndOfStream;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.source.SingleSampleMediaPeriod$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class AnonymousClass1 {
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class SampleStreamImpl implements com.google.android.exoplayer2.source.SampleStream {
        private static final int STREAM_STATE_END_OF_STREAM = 2;
        private static final int STREAM_STATE_SEND_FORMAT = 0;
        private static final int STREAM_STATE_SEND_SAMPLE = 1;
        private boolean notifiedDownstreamFormat;
        private int streamState;
        final /* synthetic */ com.google.android.exoplayer2.source.SingleSampleMediaPeriod this$0;

        private SampleStreamImpl(com.google.android.exoplayer2.source.SingleSampleMediaPeriod r1) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                return
        }

        public /* synthetic */ SampleStreamImpl(com.google.android.exoplayer2.source.SingleSampleMediaPeriod r1, com.google.android.exoplayer2.source.SingleSampleMediaPeriod.AnonymousClass1 r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private void maybeNotifyDownstreamFormat() {
                r8 = this;
                boolean r0 = r8.notifiedDownstreamFormat
                if (r0 != 0) goto L22
                com.google.android.exoplayer2.source.SingleSampleMediaPeriod r0 = r8.this$0
                com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r1 = com.google.android.exoplayer2.source.SingleSampleMediaPeriod.access$300(r0)
                com.google.android.exoplayer2.source.SingleSampleMediaPeriod r0 = r8.this$0
                com.google.android.exoplayer2.Format r0 = r0.format
                java.lang.String r0 = r0.sampleMimeType
                int r2 = com.google.android.exoplayer2.util.MimeTypes.getTrackType(r0)
                com.google.android.exoplayer2.source.SingleSampleMediaPeriod r0 = r8.this$0
                com.google.android.exoplayer2.Format r3 = r0.format
                r5 = 0
                r6 = 0
                r4 = 0
                r1.downstreamFormatChanged(r2, r3, r4, r5, r6)
                r0 = 1
                r8.notifiedDownstreamFormat = r0
            L22:
                return
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        public int getTrack() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        public boolean isReady() {
                r0 = this;
                com.google.android.exoplayer2.source.SingleSampleMediaPeriod r0 = r0.this$0
                boolean r0 = r0.loadingFinished
                return r0
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        public void maybeThrowError() throws java.io.IOException {
                r1 = this;
                com.google.android.exoplayer2.source.SingleSampleMediaPeriod r1 = r1.this$0
                boolean r0 = r1.treatLoadErrorsAsEndOfStream
                if (r0 != 0) goto Lb
                com.google.android.exoplayer2.upstream.Loader r1 = r1.loader
                r1.maybeThrowError()
            Lb:
                return
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        public int readData(com.google.android.exoplayer2.FormatHolder r6, com.google.android.exoplayer2.decoder.DecoderInputBuffer r7, boolean r8) {
                r5 = this;
                r5.maybeNotifyDownstreamFormat()
                int r0 = r5.streamState
                r1 = 4
                r2 = -4
                r3 = 2
                if (r0 != r3) goto Le
                r7.addFlag(r1)
                return r2
            Le:
                r4 = 1
                if (r8 != 0) goto L48
                if (r0 != 0) goto L14
                goto L48
            L14:
                com.google.android.exoplayer2.source.SingleSampleMediaPeriod r6 = r5.this$0
                boolean r8 = r6.loadingFinished
                if (r8 == 0) goto L46
                byte[] r6 = r6.sampleData
                if (r6 == 0) goto L40
                r7.addFlag(r4)
                r0 = 0
                r7.timeUs = r0
                boolean r6 = r7.isFlagsOnly()
                if (r6 == 0) goto L2c
                return r2
            L2c:
                com.google.android.exoplayer2.source.SingleSampleMediaPeriod r6 = r5.this$0
                int r6 = r6.sampleSize
                r7.ensureSpaceForWrite(r6)
                java.nio.ByteBuffer r6 = r7.data
                com.google.android.exoplayer2.source.SingleSampleMediaPeriod r7 = r5.this$0
                byte[] r8 = r7.sampleData
                r0 = 0
                int r7 = r7.sampleSize
                r6.put(r8, r0, r7)
                goto L43
            L40:
                r7.addFlag(r1)
            L43:
                r5.streamState = r3
                return r2
            L46:
                r5 = -3
                return r5
            L48:
                com.google.android.exoplayer2.source.SingleSampleMediaPeriod r7 = r5.this$0
                com.google.android.exoplayer2.Format r7 = r7.format
                r6.format = r7
                r5.streamState = r4
                r5 = -5
                return r5
        }

        public void reset() {
                r2 = this;
                int r0 = r2.streamState
                r1 = 2
                if (r0 != r1) goto L8
                r0 = 1
                r2.streamState = r0
            L8:
                return
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        public int skipData(long r3) {
                r2 = this;
                r2.maybeNotifyDownstreamFormat()
                r0 = 0
                int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
                if (r3 <= 0) goto L12
                int r3 = r2.streamState
                r4 = 2
                if (r3 == r4) goto L12
                r2.streamState = r4
                r2 = 1
                return r2
            L12:
                r2 = 0
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class SourceLoadable implements com.google.android.exoplayer2.upstream.Loader.Loadable {
        private final com.google.android.exoplayer2.upstream.StatsDataSource dataSource;
        public final com.google.android.exoplayer2.upstream.DataSpec dataSpec;
        private byte[] sampleData;

        public SourceLoadable(com.google.android.exoplayer2.upstream.DataSpec r1, com.google.android.exoplayer2.upstream.DataSource r2) {
                r0 = this;
                r0.<init>()
                r0.dataSpec = r1
                com.google.android.exoplayer2.upstream.StatsDataSource r1 = new com.google.android.exoplayer2.upstream.StatsDataSource
                r1.<init>(r2)
                r0.dataSource = r1
                return
        }

        public static /* synthetic */ com.google.android.exoplayer2.upstream.StatsDataSource access$100(com.google.android.exoplayer2.source.SingleSampleMediaPeriod.SourceLoadable r0) {
                com.google.android.exoplayer2.upstream.StatsDataSource r0 = r0.dataSource
                return r0
        }

        public static /* synthetic */ byte[] access$200(com.google.android.exoplayer2.source.SingleSampleMediaPeriod.SourceLoadable r0) {
                byte[] r0 = r0.sampleData
                return r0
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
        public void cancelLoad() {
                r0 = this;
                return
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
        public void load() throws java.io.IOException, java.lang.InterruptedException {
                r4 = this;
                com.google.android.exoplayer2.upstream.StatsDataSource r0 = r4.dataSource
                r0.resetBytesRead()
                com.google.android.exoplayer2.upstream.StatsDataSource r0 = r4.dataSource     // Catch: java.lang.Throwable -> L22
                com.google.android.exoplayer2.upstream.DataSpec r1 = r4.dataSpec     // Catch: java.lang.Throwable -> L22
                r0.open(r1)     // Catch: java.lang.Throwable -> L22
                r0 = 0
            Ld:
                r1 = -1
                if (r0 == r1) goto L3b
                com.google.android.exoplayer2.upstream.StatsDataSource r0 = r4.dataSource     // Catch: java.lang.Throwable -> L22
                long r0 = r0.getBytesRead()     // Catch: java.lang.Throwable -> L22
                int r0 = (int) r0     // Catch: java.lang.Throwable -> L22
                byte[] r1 = r4.sampleData     // Catch: java.lang.Throwable -> L22
                if (r1 != 0) goto L24
                r1 = 1024(0x400, float:1.435E-42)
                byte[] r1 = new byte[r1]     // Catch: java.lang.Throwable -> L22
                r4.sampleData = r1     // Catch: java.lang.Throwable -> L22
                goto L30
            L22:
                r0 = move-exception
                goto L41
            L24:
                int r2 = r1.length     // Catch: java.lang.Throwable -> L22
                if (r0 != r2) goto L30
                int r2 = r1.length     // Catch: java.lang.Throwable -> L22
                int r2 = r2 * 2
                byte[] r1 = java.util.Arrays.copyOf(r1, r2)     // Catch: java.lang.Throwable -> L22
                r4.sampleData = r1     // Catch: java.lang.Throwable -> L22
            L30:
                com.google.android.exoplayer2.upstream.StatsDataSource r1 = r4.dataSource     // Catch: java.lang.Throwable -> L22
                byte[] r2 = r4.sampleData     // Catch: java.lang.Throwable -> L22
                int r3 = r2.length     // Catch: java.lang.Throwable -> L22
                int r3 = r3 - r0
                int r0 = r1.read(r2, r0, r3)     // Catch: java.lang.Throwable -> L22
                goto Ld
            L3b:
                com.google.android.exoplayer2.upstream.StatsDataSource r4 = r4.dataSource
                com.google.android.exoplayer2.util.Util.closeQuietly(r4)
                return
            L41:
                com.google.android.exoplayer2.upstream.StatsDataSource r4 = r4.dataSource
                com.google.android.exoplayer2.util.Util.closeQuietly(r4)
                throw r0
        }
    }

    public SingleSampleMediaPeriod(com.google.android.exoplayer2.upstream.DataSpec r1, com.google.android.exoplayer2.upstream.DataSource.Factory r2, com.google.android.exoplayer2.upstream.TransferListener r3, com.google.android.exoplayer2.Format r4, long r5, com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy r7, com.google.android.exoplayer2.source.MediaSourceEventListener.EventDispatcher r8, boolean r9) {
            r0 = this;
            r0.<init>()
            r0.dataSpec = r1
            r0.dataSourceFactory = r2
            r0.transferListener = r3
            r0.format = r4
            r0.durationUs = r5
            r0.loadErrorHandlingPolicy = r7
            r0.eventDispatcher = r8
            r0.treatLoadErrorsAsEndOfStream = r9
            com.google.android.exoplayer2.source.TrackGroupArray r1 = new com.google.android.exoplayer2.source.TrackGroupArray
            com.google.android.exoplayer2.source.TrackGroup r2 = new com.google.android.exoplayer2.source.TrackGroup
            com.google.android.exoplayer2.Format[] r3 = new com.google.android.exoplayer2.Format[]{r4}
            r2.<init>(r3)
            com.google.android.exoplayer2.source.TrackGroup[] r2 = new com.google.android.exoplayer2.source.TrackGroup[]{r2}
            r1.<init>(r2)
            r0.tracks = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.sampleStreams = r1
            com.google.android.exoplayer2.upstream.Loader r1 = new com.google.android.exoplayer2.upstream.Loader
            java.lang.String r2 = "Loader:SingleSampleMediaPeriod"
            r1.<init>(r2)
            r0.loader = r1
            r8.mediaPeriodCreated()
            return
    }

    public static /* synthetic */ com.google.android.exoplayer2.source.MediaSourceEventListener.EventDispatcher access$300(com.google.android.exoplayer2.source.SingleSampleMediaPeriod r0) {
            com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r0 = r0.eventDispatcher
            return r0
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public boolean continueLoading(long r19) {
            r18 = this;
            r0 = r18
            boolean r1 = r0.loadingFinished
            if (r1 != 0) goto L4a
            com.google.android.exoplayer2.upstream.Loader r1 = r0.loader
            boolean r1 = r1.isLoading()
            if (r1 != 0) goto L4a
            com.google.android.exoplayer2.upstream.Loader r1 = r0.loader
            boolean r1 = r1.hasFatalError()
            if (r1 == 0) goto L17
            goto L4a
        L17:
            com.google.android.exoplayer2.upstream.DataSource$Factory r1 = r0.dataSourceFactory
            com.google.android.exoplayer2.upstream.DataSource r1 = r1.createDataSource()
            com.google.android.exoplayer2.upstream.TransferListener r2 = r0.transferListener
            if (r2 == 0) goto L24
            r1.addTransferListener(r2)
        L24:
            com.google.android.exoplayer2.upstream.Loader r2 = r0.loader
            com.google.android.exoplayer2.source.SingleSampleMediaPeriod$SourceLoadable r3 = new com.google.android.exoplayer2.source.SingleSampleMediaPeriod$SourceLoadable
            com.google.android.exoplayer2.upstream.DataSpec r4 = r0.dataSpec
            r3.<init>(r4, r1)
            com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy r1 = r0.loadErrorHandlingPolicy
            r4 = 1
            int r1 = r1.getMinimumLoadableRetryCount(r4)
            long r16 = r2.startLoading(r3, r0, r1)
            com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r5 = r0.eventDispatcher
            com.google.android.exoplayer2.upstream.DataSpec r6 = r0.dataSpec
            com.google.android.exoplayer2.Format r9 = r0.format
            long r14 = r0.durationUs
            r10 = 0
            r11 = 0
            r7 = 1
            r8 = -1
            r12 = 0
            r5.loadStarted(r6, r7, r8, r9, r10, r11, r12, r14, r16)
            return r4
        L4a:
            r0 = 0
            return r0
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public void discardBuffer(long r1, boolean r3) {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long getAdjustedSeekPositionUs(long r1, com.google.android.exoplayer2.SeekParameters r3) {
            r0 = this;
            return r1
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public long getBufferedPositionUs() {
            r2 = this;
            boolean r2 = r2.loadingFinished
            if (r2 == 0) goto L7
            r0 = -9223372036854775808
            return r0
        L7:
            r0 = 0
            return r0
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public long getNextLoadPositionUs() {
            r2 = this;
            boolean r0 = r2.loadingFinished
            if (r0 != 0) goto L10
            com.google.android.exoplayer2.upstream.Loader r2 = r2.loader
            boolean r2 = r2.isLoading()
            if (r2 == 0) goto Ld
            goto L10
        Ld:
            r0 = 0
            return r0
        L10:
            r0 = -9223372036854775808
            return r0
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public com.google.android.exoplayer2.source.TrackGroupArray getTrackGroups() {
            r0 = this;
            com.google.android.exoplayer2.source.TrackGroupArray r0 = r0.tracks
            return r0
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public boolean isLoading() {
            r0 = this;
            com.google.android.exoplayer2.upstream.Loader r0 = r0.loader
            boolean r0 = r0.isLoading()
            return r0
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public boolean isReadingFromNetwork() {
            r0 = this;
            boolean r0 = r0.loadingFinished
            r0 = r0 ^ 1
            return r0
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public void maybeThrowPrepareError() throws java.io.IOException {
            r0 = this;
            return
    }

    public void onLoadCanceled(com.google.android.exoplayer2.source.SingleSampleMediaPeriod.SourceLoadable r20, long r21, long r23, boolean r25) {
            r19 = this;
            r0 = r19
            com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r1 = r0.eventDispatcher
            r2 = r20
            r3 = r1
            com.google.android.exoplayer2.upstream.DataSpec r1 = r2.dataSpec
            com.google.android.exoplayer2.upstream.StatsDataSource r4 = com.google.android.exoplayer2.source.SingleSampleMediaPeriod.SourceLoadable.access$100(r2)
            android.net.Uri r4 = r4.getLastOpenedUri()
            com.google.android.exoplayer2.upstream.StatsDataSource r5 = com.google.android.exoplayer2.source.SingleSampleMediaPeriod.SourceLoadable.access$100(r2)
            java.util.Map r5 = r5.getLastResponseHeaders()
            long r11 = r0.durationUs
            com.google.android.exoplayer2.upstream.StatsDataSource r0 = com.google.android.exoplayer2.source.SingleSampleMediaPeriod.SourceLoadable.access$100(r2)
            long r17 = r0.getBytesRead()
            r2 = r4
            r4 = 1
            r0 = r3
            r3 = r5
            r5 = -1
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r13 = r21
            r15 = r23
            r0.loadCanceled(r1, r2, r3, r4, r5, r6, r7, r8, r9, r11, r13, r15, r17)
            return
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Callback
    public /* bridge */ /* synthetic */ void onLoadCanceled(com.google.android.exoplayer2.upstream.Loader.Loadable r1, long r2, long r4, boolean r6) {
            r0 = this;
            com.google.android.exoplayer2.source.SingleSampleMediaPeriod$SourceLoadable r1 = (com.google.android.exoplayer2.source.SingleSampleMediaPeriod.SourceLoadable) r1
            r0.onLoadCanceled(r1, r2, r4, r6)
            return
    }

    public void onLoadCompleted(com.google.android.exoplayer2.source.SingleSampleMediaPeriod.SourceLoadable r22, long r23, long r25) {
            r21 = this;
            r0 = r21
            com.google.android.exoplayer2.upstream.StatsDataSource r1 = com.google.android.exoplayer2.source.SingleSampleMediaPeriod.SourceLoadable.access$100(r22)
            long r1 = r1.getBytesRead()
            int r1 = (int) r1
            r0.sampleSize = r1
            byte[] r1 = com.google.android.exoplayer2.source.SingleSampleMediaPeriod.SourceLoadable.access$200(r22)
            java.lang.Object r1 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r1)
            byte[] r1 = (byte[]) r1
            r0.sampleData = r1
            r1 = 1
            r0.loadingFinished = r1
            com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r2 = r0.eventDispatcher
            r1 = r22
            com.google.android.exoplayer2.upstream.DataSpec r3 = r1.dataSpec
            com.google.android.exoplayer2.upstream.StatsDataSource r4 = com.google.android.exoplayer2.source.SingleSampleMediaPeriod.SourceLoadable.access$100(r1)
            android.net.Uri r4 = r4.getLastOpenedUri()
            com.google.android.exoplayer2.upstream.StatsDataSource r1 = com.google.android.exoplayer2.source.SingleSampleMediaPeriod.SourceLoadable.access$100(r1)
            java.util.Map r5 = r1.getLastResponseHeaders()
            com.google.android.exoplayer2.Format r8 = r0.format
            long r13 = r0.durationUs
            int r0 = r0.sampleSize
            long r0 = (long) r0
            r6 = 1
            r7 = -1
            r9 = 0
            r10 = 0
            r11 = 0
            r15 = r23
            r17 = r25
            r19 = r0
            r2.loadCompleted(r3, r4, r5, r6, r7, r8, r9, r10, r11, r13, r15, r17, r19)
            return
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Callback
    public /* bridge */ /* synthetic */ void onLoadCompleted(com.google.android.exoplayer2.upstream.Loader.Loadable r1, long r2, long r4) {
            r0 = this;
            com.google.android.exoplayer2.source.SingleSampleMediaPeriod$SourceLoadable r1 = (com.google.android.exoplayer2.source.SingleSampleMediaPeriod.SourceLoadable) r1
            r0.onLoadCompleted(r1, r2, r4)
            return
    }

    public com.google.android.exoplayer2.upstream.Loader.LoadErrorAction onLoadError(com.google.android.exoplayer2.source.SingleSampleMediaPeriod.SourceLoadable r25, long r26, long r28, java.io.IOException r30, int r31) {
            r24 = this;
            r0 = r24
            com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy r1 = r0.loadErrorHandlingPolicy
            r2 = 1
            r3 = r28
            r5 = r30
            r6 = r31
            long r1 = r1.getRetryDelayMsFor(r2, r3, r5, r6)
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            r4 = 0
            r5 = 1
            if (r3 == 0) goto L27
            com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy r6 = r0.loadErrorHandlingPolicy
            int r6 = r6.getMinimumLoadableRetryCount(r5)
            r7 = r31
            if (r7 < r6) goto L25
            goto L27
        L25:
            r6 = r4
            goto L28
        L27:
            r6 = r5
        L28:
            boolean r7 = r0.treatLoadErrorsAsEndOfStream
            if (r7 == 0) goto L33
            if (r6 == 0) goto L33
            r0.loadingFinished = r5
            com.google.android.exoplayer2.upstream.Loader$LoadErrorAction r1 = com.google.android.exoplayer2.upstream.Loader.DONT_RETRY
            goto L3c
        L33:
            if (r3 == 0) goto L3a
            com.google.android.exoplayer2.upstream.Loader$LoadErrorAction r1 = com.google.android.exoplayer2.upstream.Loader.createRetryAction(r4, r1)
            goto L3c
        L3a:
            com.google.android.exoplayer2.upstream.Loader$LoadErrorAction r1 = com.google.android.exoplayer2.upstream.Loader.DONT_RETRY_FATAL
        L3c:
            com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r3 = r0.eventDispatcher
            r2 = r25
            com.google.android.exoplayer2.upstream.DataSpec r4 = r2.dataSpec
            com.google.android.exoplayer2.upstream.StatsDataSource r6 = com.google.android.exoplayer2.source.SingleSampleMediaPeriod.SourceLoadable.access$100(r2)
            android.net.Uri r6 = r6.getLastOpenedUri()
            com.google.android.exoplayer2.upstream.StatsDataSource r7 = com.google.android.exoplayer2.source.SingleSampleMediaPeriod.SourceLoadable.access$100(r2)
            java.util.Map r7 = r7.getLastResponseHeaders()
            com.google.android.exoplayer2.Format r9 = r0.format
            long r14 = r0.durationUs
            com.google.android.exoplayer2.upstream.StatsDataSource r0 = com.google.android.exoplayer2.source.SingleSampleMediaPeriod.SourceLoadable.access$100(r2)
            long r20 = r0.getBytesRead()
            boolean r0 = r1.isRetry()
            r23 = r0 ^ 1
            r5 = r6
            r6 = r7
            r7 = 1
            r8 = -1
            r10 = 0
            r11 = 0
            r12 = 0
            r16 = r26
            r18 = r28
            r22 = r30
            r3.loadError(r4, r5, r6, r7, r8, r9, r10, r11, r12, r14, r16, r18, r20, r22, r23)
            return r1
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Callback
    public /* bridge */ /* synthetic */ com.google.android.exoplayer2.upstream.Loader.LoadErrorAction onLoadError(com.google.android.exoplayer2.upstream.Loader.Loadable r1, long r2, long r4, java.io.IOException r6, int r7) {
            r0 = this;
            com.google.android.exoplayer2.source.SingleSampleMediaPeriod$SourceLoadable r1 = (com.google.android.exoplayer2.source.SingleSampleMediaPeriod.SourceLoadable) r1
            com.google.android.exoplayer2.upstream.Loader$LoadErrorAction r0 = r0.onLoadError(r1, r2, r4, r6, r7)
            return r0
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public void prepare(com.google.android.exoplayer2.source.MediaPeriod.Callback r1, long r2) {
            r0 = this;
            r1.onPrepared(r0)
            return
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
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            return r0
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public void reevaluateBuffer(long r1) {
            r0 = this;
            return
    }

    public void release() {
            r1 = this;
            com.google.android.exoplayer2.upstream.Loader r0 = r1.loader
            r0.release()
            com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r1 = r1.eventDispatcher
            r1.mediaPeriodReleased()
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long seekToUs(long r3) {
            r2 = this;
            r0 = 0
        L1:
            java.util.ArrayList<com.google.android.exoplayer2.source.SingleSampleMediaPeriod$SampleStreamImpl> r1 = r2.sampleStreams
            int r1 = r1.size()
            if (r0 >= r1) goto L17
            java.util.ArrayList<com.google.android.exoplayer2.source.SingleSampleMediaPeriod$SampleStreamImpl> r1 = r2.sampleStreams
            java.lang.Object r1 = r1.get(r0)
            com.google.android.exoplayer2.source.SingleSampleMediaPeriod$SampleStreamImpl r1 = (com.google.android.exoplayer2.source.SingleSampleMediaPeriod.SampleStreamImpl) r1
            r1.reset()
            int r0 = r0 + 1
            goto L1
        L17:
            return r3
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long selectTracks(com.google.android.exoplayer2.trackselection.TrackSelection[] r5, boolean[] r6, com.google.android.exoplayer2.source.SampleStream[] r7, boolean[] r8, long r9) {
            r4 = this;
            r0 = 0
        L1:
            int r1 = r5.length
            if (r0 >= r1) goto L32
            r1 = r7[r0]
            r2 = 0
            if (r1 == 0) goto L18
            r3 = r5[r0]
            if (r3 == 0) goto L11
            boolean r3 = r6[r0]
            if (r3 != 0) goto L18
        L11:
            java.util.ArrayList<com.google.android.exoplayer2.source.SingleSampleMediaPeriod$SampleStreamImpl> r3 = r4.sampleStreams
            r3.remove(r1)
            r7[r0] = r2
        L18:
            r1 = r7[r0]
            if (r1 != 0) goto L2f
            r1 = r5[r0]
            if (r1 == 0) goto L2f
            com.google.android.exoplayer2.source.SingleSampleMediaPeriod$SampleStreamImpl r1 = new com.google.android.exoplayer2.source.SingleSampleMediaPeriod$SampleStreamImpl
            r1.<init>(r4, r2)
            java.util.ArrayList<com.google.android.exoplayer2.source.SingleSampleMediaPeriod$SampleStreamImpl> r2 = r4.sampleStreams
            r2.add(r1)
            r7[r0] = r1
            r1 = 1
            r8[r0] = r1
        L2f:
            int r0 = r0 + 1
            goto L1
        L32:
            return r9
    }
}
