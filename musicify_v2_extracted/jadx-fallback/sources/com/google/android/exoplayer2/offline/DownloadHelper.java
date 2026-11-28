package com.google.android.exoplayer2.offline;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class DownloadHelper {
    private static final java.lang.reflect.Constructor<? extends com.google.android.exoplayer2.source.MediaSourceFactory> DASH_FACTORY_CONSTRUCTOR = null;

    @java.lang.Deprecated
    public static final com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters DEFAULT_TRACK_SELECTOR_PARAMETERS = null;
    public static final com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters DEFAULT_TRACK_SELECTOR_PARAMETERS_WITHOUT_CONTEXT = null;

    @java.lang.Deprecated
    public static final com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters DEFAULT_TRACK_SELECTOR_PARAMETERS_WITHOUT_VIEWPORT = null;
    private static final java.lang.reflect.Constructor<? extends com.google.android.exoplayer2.source.MediaSourceFactory> HLS_FACTORY_CONSTRUCTOR = null;
    private static final java.lang.reflect.Constructor<? extends com.google.android.exoplayer2.source.MediaSourceFactory> SS_FACTORY_CONSTRUCTOR = null;
    private final java.lang.String cacheKey;
    private com.google.android.exoplayer2.offline.DownloadHelper.Callback callback;
    private final android.os.Handler callbackHandler;
    private final java.lang.String downloadType;
    private java.util.List<com.google.android.exoplayer2.trackselection.TrackSelection>[][] immutableTrackSelectionsByPeriodAndRenderer;
    private boolean isPreparedWithMedia;
    private com.google.android.exoplayer2.trackselection.MappingTrackSelector.MappedTrackInfo[] mappedTrackInfos;
    private com.google.android.exoplayer2.offline.DownloadHelper.MediaPreparer mediaPreparer;
    private final com.google.android.exoplayer2.source.MediaSource mediaSource;
    private final com.google.android.exoplayer2.RendererCapabilities[] rendererCapabilities;
    private final com.google.android.exoplayer2.Renderer[] renderers;
    private final android.util.SparseIntArray scratchSet;
    private com.google.android.exoplayer2.source.TrackGroupArray[] trackGroupArrays;
    private java.util.List<com.google.android.exoplayer2.trackselection.TrackSelection>[][] trackSelectionsByPeriodAndRenderer;
    private final com.google.android.exoplayer2.trackselection.DefaultTrackSelector trackSelector;
    private final android.net.Uri uri;
    private final com.google.android.exoplayer2.Timeline.Window window;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.offline.DownloadHelper$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class AnonymousClass1 {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface Callback {
        void onPrepareError(com.google.android.exoplayer2.offline.DownloadHelper r1, java.io.IOException r2);

        void onPrepared(com.google.android.exoplayer2.offline.DownloadHelper r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class DownloadTrackSelection extends com.google.android.exoplayer2.trackselection.BaseTrackSelection {

        /* JADX INFO: compiled from: MusicApp */
        public static final class Factory implements com.google.android.exoplayer2.trackselection.TrackSelection.Factory {
            private Factory() {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public /* synthetic */ Factory(com.google.android.exoplayer2.offline.DownloadHelper.AnonymousClass1 r1) {
                    r0 = this;
                    r0.<init>()
                    return
            }

            @Override // com.google.android.exoplayer2.trackselection.TrackSelection.Factory
            public com.google.android.exoplayer2.trackselection.TrackSelection[] createTrackSelections(com.google.android.exoplayer2.trackselection.TrackSelection.Definition[] r4, com.google.android.exoplayer2.upstream.BandwidthMeter r5) {
                    r3 = this;
                    int r3 = r4.length
                    com.google.android.exoplayer2.trackselection.TrackSelection[] r3 = new com.google.android.exoplayer2.trackselection.TrackSelection[r3]
                    r5 = 0
                L4:
                    int r0 = r4.length
                    if (r5 >= r0) goto L1c
                    r0 = r4[r5]
                    if (r0 != 0) goto Ld
                    r0 = 0
                    goto L17
                Ld:
                    com.google.android.exoplayer2.offline.DownloadHelper$DownloadTrackSelection r1 = new com.google.android.exoplayer2.offline.DownloadHelper$DownloadTrackSelection
                    com.google.android.exoplayer2.source.TrackGroup r2 = r0.group
                    int[] r0 = r0.tracks
                    r1.<init>(r2, r0)
                    r0 = r1
                L17:
                    r3[r5] = r0
                    int r5 = r5 + 1
                    goto L4
                L1c:
                    return r3
            }
        }

        public DownloadTrackSelection(com.google.android.exoplayer2.source.TrackGroup r1, int[] r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelection
        public int getSelectedIndex() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelection
        public java.lang.Object getSelectionData() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelection
        public int getSelectionReason() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelection
        public void updateSelectedTrack(long r1, long r3, long r5, java.util.List<? extends com.google.android.exoplayer2.source.chunk.MediaChunk> r7, com.google.android.exoplayer2.source.chunk.MediaChunkIterator[] r8, long r9) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class DummyBandwidthMeter implements com.google.android.exoplayer2.upstream.BandwidthMeter {
        private DummyBandwidthMeter() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ DummyBandwidthMeter(com.google.android.exoplayer2.offline.DownloadHelper.AnonymousClass1 r1) {
                r0 = this;
                r0.<init>()
                return
        }

        @Override // com.google.android.exoplayer2.upstream.BandwidthMeter
        public void addEventListener(android.os.Handler r1, com.google.android.exoplayer2.upstream.BandwidthMeter.EventListener r2) {
                r0 = this;
                return
        }

        @Override // com.google.android.exoplayer2.upstream.BandwidthMeter
        public long getBitrateEstimate() {
                r2 = this;
                r0 = 0
                return r0
        }

        @Override // com.google.android.exoplayer2.upstream.BandwidthMeter
        public com.google.android.exoplayer2.upstream.TransferListener getTransferListener() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // com.google.android.exoplayer2.upstream.BandwidthMeter
        public void removeEventListener(com.google.android.exoplayer2.upstream.BandwidthMeter.EventListener r1) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class LiveContentUnsupportedException extends java.io.IOException {
        public LiveContentUnsupportedException() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class MediaPreparer implements com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller, com.google.android.exoplayer2.source.MediaPeriod.Callback, android.os.Handler.Callback {
        private static final int DOWNLOAD_HELPER_CALLBACK_MESSAGE_FAILED = 1;
        private static final int DOWNLOAD_HELPER_CALLBACK_MESSAGE_PREPARED = 0;
        private static final int MESSAGE_CHECK_FOR_FAILURE = 1;
        private static final int MESSAGE_CONTINUE_LOADING = 2;
        private static final int MESSAGE_PREPARE_SOURCE = 0;
        private static final int MESSAGE_RELEASE = 3;
        private final com.google.android.exoplayer2.upstream.Allocator allocator;
        private final com.google.android.exoplayer2.offline.DownloadHelper downloadHelper;
        private final android.os.Handler downloadHelperHandler;
        public com.google.android.exoplayer2.source.MediaPeriod[] mediaPeriods;
        private final com.google.android.exoplayer2.source.MediaSource mediaSource;
        private final android.os.Handler mediaSourceHandler;
        private final android.os.HandlerThread mediaSourceThread;
        private final java.util.ArrayList<com.google.android.exoplayer2.source.MediaPeriod> pendingMediaPeriods;
        private boolean released;
        public com.google.android.exoplayer2.Timeline timeline;

        public MediaPreparer(com.google.android.exoplayer2.source.MediaSource r2, com.google.android.exoplayer2.offline.DownloadHelper r3) {
                r1 = this;
                r1.<init>()
                r1.mediaSource = r2
                r1.downloadHelper = r3
                com.google.android.exoplayer2.upstream.DefaultAllocator r2 = new com.google.android.exoplayer2.upstream.DefaultAllocator
                r3 = 1
                r0 = 65536(0x10000, float:9.1835E-41)
                r2.<init>(r3, r0)
                r1.allocator = r2
                java.util.ArrayList r2 = new java.util.ArrayList
                r2.<init>()
                r1.pendingMediaPeriods = r2
                com.google.android.exoplayer2.offline.b r2 = new com.google.android.exoplayer2.offline.b
                r2.<init>(r1)
                android.os.Handler r2 = com.google.android.exoplayer2.util.Util.createHandler(r2)
                r1.downloadHelperHandler = r2
                android.os.HandlerThread r2 = new android.os.HandlerThread
                java.lang.String r3 = "DownloadHelper"
                r2.<init>(r3)
                r1.mediaSourceThread = r2
                r2.start()
                android.os.Looper r2 = r2.getLooper()
                android.os.Handler r2 = com.google.android.exoplayer2.util.Util.createHandler(r2, r1)
                r1.mediaSourceHandler = r2
                r1 = 0
                r2.sendEmptyMessage(r1)
                return
        }

        public static /* synthetic */ boolean a(com.google.android.exoplayer2.offline.DownloadHelper.MediaPreparer r0, android.os.Message r1) {
                boolean r0 = r0.handleDownloadHelperCallbackMessage(r1)
                return r0
        }

        private boolean handleDownloadHelperCallbackMessage(android.os.Message r4) {
                r3 = this;
                boolean r0 = r3.released
                r1 = 0
                if (r0 == 0) goto L6
                return r1
            L6:
                int r0 = r4.what
                r2 = 1
                if (r0 == 0) goto L1f
                if (r0 == r2) goto Le
                return r1
            Le:
                r3.release()
                com.google.android.exoplayer2.offline.DownloadHelper r3 = r3.downloadHelper
                java.lang.Object r4 = r4.obj
                java.lang.Object r4 = com.google.android.exoplayer2.util.Util.castNonNull(r4)
                java.io.IOException r4 = (java.io.IOException) r4
                com.google.android.exoplayer2.offline.DownloadHelper.access$300(r3, r4)
                return r2
            L1f:
                com.google.android.exoplayer2.offline.DownloadHelper r3 = r3.downloadHelper
                com.google.android.exoplayer2.offline.DownloadHelper.access$200(r3)
                return r2
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(android.os.Message r7) {
                r6 = this;
                int r0 = r7.what
                r1 = 0
                r2 = 1
                if (r0 == 0) goto L77
                r3 = 0
                if (r0 == r2) goto L43
                r4 = 2
                if (r0 == r4) goto L31
                r7 = 3
                if (r0 == r7) goto L10
                return r3
            L10:
                com.google.android.exoplayer2.source.MediaPeriod[] r7 = r6.mediaPeriods
                if (r7 == 0) goto L21
                int r0 = r7.length
            L15:
                if (r3 >= r0) goto L21
                r4 = r7[r3]
                com.google.android.exoplayer2.source.MediaSource r5 = r6.mediaSource
                r5.releasePeriod(r4)
                int r3 = r3 + 1
                goto L15
            L21:
                com.google.android.exoplayer2.source.MediaSource r7 = r6.mediaSource
                r7.releaseSource(r6)
                android.os.Handler r7 = r6.mediaSourceHandler
                r7.removeCallbacksAndMessages(r1)
                android.os.HandlerThread r6 = r6.mediaSourceThread
                r6.quit()
                return r2
            L31:
                java.lang.Object r7 = r7.obj
                com.google.android.exoplayer2.source.MediaPeriod r7 = (com.google.android.exoplayer2.source.MediaPeriod) r7
                java.util.ArrayList<com.google.android.exoplayer2.source.MediaPeriod> r6 = r6.pendingMediaPeriods
                boolean r6 = r6.contains(r7)
                if (r6 == 0) goto L42
                r0 = 0
                r7.continueLoading(r0)
            L42:
                return r2
            L43:
                com.google.android.exoplayer2.source.MediaPeriod[] r7 = r6.mediaPeriods     // Catch: java.io.IOException -> L4d
                if (r7 != 0) goto L4f
                com.google.android.exoplayer2.source.MediaSource r7 = r6.mediaSource     // Catch: java.io.IOException -> L4d
                r7.maybeThrowSourceInfoRefreshError()     // Catch: java.io.IOException -> L4d
                goto L65
            L4d:
                r7 = move-exception
                goto L6d
            L4f:
                java.util.ArrayList<com.google.android.exoplayer2.source.MediaPeriod> r7 = r6.pendingMediaPeriods     // Catch: java.io.IOException -> L4d
                int r7 = r7.size()     // Catch: java.io.IOException -> L4d
                if (r3 >= r7) goto L65
                java.util.ArrayList<com.google.android.exoplayer2.source.MediaPeriod> r7 = r6.pendingMediaPeriods     // Catch: java.io.IOException -> L4d
                java.lang.Object r7 = r7.get(r3)     // Catch: java.io.IOException -> L4d
                com.google.android.exoplayer2.source.MediaPeriod r7 = (com.google.android.exoplayer2.source.MediaPeriod) r7     // Catch: java.io.IOException -> L4d
                r7.maybeThrowPrepareError()     // Catch: java.io.IOException -> L4d
                int r3 = r3 + 1
                goto L4f
            L65:
                android.os.Handler r7 = r6.mediaSourceHandler     // Catch: java.io.IOException -> L4d
                r0 = 100
                r7.sendEmptyMessageDelayed(r2, r0)     // Catch: java.io.IOException -> L4d
                goto L76
            L6d:
                android.os.Handler r6 = r6.downloadHelperHandler
                android.os.Message r6 = r6.obtainMessage(r2, r7)
                r6.sendToTarget()
            L76:
                return r2
            L77:
                com.google.android.exoplayer2.source.MediaSource r7 = r6.mediaSource
                r7.prepareSource(r6, r1)
                android.os.Handler r6 = r6.mediaSourceHandler
                r6.sendEmptyMessage(r2)
                return r2
        }

        public void onContinueLoadingRequested(com.google.android.exoplayer2.source.MediaPeriod r2) {
                r1 = this;
                java.util.ArrayList<com.google.android.exoplayer2.source.MediaPeriod> r0 = r1.pendingMediaPeriods
                boolean r0 = r0.contains(r2)
                if (r0 == 0) goto L12
                android.os.Handler r1 = r1.mediaSourceHandler
                r0 = 2
                android.os.Message r1 = r1.obtainMessage(r0, r2)
                r1.sendToTarget()
            L12:
                return
        }

        @Override // com.google.android.exoplayer2.source.SequenceableLoader.Callback
        public /* bridge */ /* synthetic */ void onContinueLoadingRequested(com.google.android.exoplayer2.source.SequenceableLoader r1) {
                r0 = this;
                com.google.android.exoplayer2.source.MediaPeriod r1 = (com.google.android.exoplayer2.source.MediaPeriod) r1
                r0.onContinueLoadingRequested(r1)
                return
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod.Callback
        public void onPrepared(com.google.android.exoplayer2.source.MediaPeriod r2) {
                r1 = this;
                java.util.ArrayList<com.google.android.exoplayer2.source.MediaPeriod> r0 = r1.pendingMediaPeriods
                r0.remove(r2)
                java.util.ArrayList<com.google.android.exoplayer2.source.MediaPeriod> r2 = r1.pendingMediaPeriods
                boolean r2 = r2.isEmpty()
                if (r2 == 0) goto L19
                android.os.Handler r2 = r1.mediaSourceHandler
                r0 = 1
                r2.removeMessages(r0)
                android.os.Handler r1 = r1.downloadHelperHandler
                r2 = 0
                r1.sendEmptyMessage(r2)
            L19:
                return
        }

        @Override // com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller
        public void onSourceInfoRefreshed(com.google.android.exoplayer2.source.MediaSource r7, com.google.android.exoplayer2.Timeline r8) {
                r6 = this;
                com.google.android.exoplayer2.Timeline r7 = r6.timeline
                if (r7 == 0) goto L5
                goto L5d
            L5:
                com.google.android.exoplayer2.Timeline$Window r7 = new com.google.android.exoplayer2.Timeline$Window
                r7.<init>()
                r0 = 0
                com.google.android.exoplayer2.Timeline$Window r7 = r8.getWindow(r0, r7)
                boolean r7 = r7.isLive
                if (r7 == 0) goto L23
                android.os.Handler r6 = r6.downloadHelperHandler
                com.google.android.exoplayer2.offline.DownloadHelper$LiveContentUnsupportedException r7 = new com.google.android.exoplayer2.offline.DownloadHelper$LiveContentUnsupportedException
                r7.<init>()
                r8 = 1
                android.os.Message r6 = r6.obtainMessage(r8, r7)
                r6.sendToTarget()
                return
            L23:
                r6.timeline = r8
                int r7 = r8.getPeriodCount()
                com.google.android.exoplayer2.source.MediaPeriod[] r7 = new com.google.android.exoplayer2.source.MediaPeriod[r7]
                r6.mediaPeriods = r7
                r7 = r0
            L2e:
                com.google.android.exoplayer2.source.MediaPeriod[] r1 = r6.mediaPeriods
                int r2 = r1.length
                r3 = 0
                if (r7 >= r2) goto L52
                com.google.android.exoplayer2.source.MediaSource r1 = r6.mediaSource
                com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r2 = new com.google.android.exoplayer2.source.MediaSource$MediaPeriodId
                java.lang.Object r5 = r8.getUidOfPeriod(r7)
                r2.<init>(r5)
                com.google.android.exoplayer2.upstream.Allocator r5 = r6.allocator
                com.google.android.exoplayer2.source.MediaPeriod r1 = r1.createPeriod(r2, r5, r3)
                com.google.android.exoplayer2.source.MediaPeriod[] r2 = r6.mediaPeriods
                r2[r7] = r1
                java.util.ArrayList<com.google.android.exoplayer2.source.MediaPeriod> r2 = r6.pendingMediaPeriods
                r2.add(r1)
                int r7 = r7 + 1
                goto L2e
            L52:
                int r7 = r1.length
            L53:
                if (r0 >= r7) goto L5d
                r8 = r1[r0]
                r8.prepare(r6, r3)
                int r0 = r0 + 1
                goto L53
            L5d:
                return
        }

        public void release() {
                r1 = this;
                boolean r0 = r1.released
                if (r0 == 0) goto L5
                return
            L5:
                r0 = 1
                r1.released = r0
                android.os.Handler r1 = r1.mediaSourceHandler
                r0 = 3
                r1.sendEmptyMessage(r0)
                return
        }
    }

    static {
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$Parameters r0 = com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters.DEFAULT_WITHOUT_CONTEXT
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$ParametersBuilder r0 = r0.buildUpon()
            r1 = 1
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$ParametersBuilder r0 = r0.setForceHighestSupportedBitrate(r1)
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$Parameters r0 = r0.build()
            com.google.android.exoplayer2.offline.DownloadHelper.DEFAULT_TRACK_SELECTOR_PARAMETERS_WITHOUT_CONTEXT = r0
            com.google.android.exoplayer2.offline.DownloadHelper.DEFAULT_TRACK_SELECTOR_PARAMETERS_WITHOUT_VIEWPORT = r0
            com.google.android.exoplayer2.offline.DownloadHelper.DEFAULT_TRACK_SELECTOR_PARAMETERS = r0
            java.lang.String r0 = "com.google.android.exoplayer2.source.dash.DashMediaSource$Factory"
            java.lang.reflect.Constructor r0 = getConstructor(r0)
            com.google.android.exoplayer2.offline.DownloadHelper.DASH_FACTORY_CONSTRUCTOR = r0
            java.lang.String r0 = "com.google.android.exoplayer2.source.smoothstreaming.SsMediaSource$Factory"
            java.lang.reflect.Constructor r0 = getConstructor(r0)
            com.google.android.exoplayer2.offline.DownloadHelper.SS_FACTORY_CONSTRUCTOR = r0
            java.lang.String r0 = "com.google.android.exoplayer2.source.hls.HlsMediaSource$Factory"
            java.lang.reflect.Constructor r0 = getConstructor(r0)
            com.google.android.exoplayer2.offline.DownloadHelper.HLS_FACTORY_CONSTRUCTOR = r0
            return
    }

    public DownloadHelper(java.lang.String r1, android.net.Uri r2, java.lang.String r3, com.google.android.exoplayer2.source.MediaSource r4, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters r5, com.google.android.exoplayer2.RendererCapabilities[] r6, com.google.android.exoplayer2.Renderer[] r7) {
            r0 = this;
            r0.<init>()
            r0.downloadType = r1
            r0.uri = r2
            r0.cacheKey = r3
            r0.mediaSource = r4
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector r1 = new com.google.android.exoplayer2.trackselection.DefaultTrackSelector
            com.google.android.exoplayer2.offline.DownloadHelper$DownloadTrackSelection$Factory r2 = new com.google.android.exoplayer2.offline.DownloadHelper$DownloadTrackSelection$Factory
            r3 = 0
            r2.<init>(r3)
            r1.<init>(r5, r2)
            r0.trackSelector = r1
            r0.rendererCapabilities = r6
            r0.renderers = r7
            android.util.SparseIntArray r2 = new android.util.SparseIntArray
            r2.<init>()
            r0.scratchSet = r2
            J3.e r2 = new J3.e
            r2.<init>()
            com.google.android.exoplayer2.offline.DownloadHelper$DummyBandwidthMeter r4 = new com.google.android.exoplayer2.offline.DownloadHelper$DummyBandwidthMeter
            r4.<init>(r3)
            r1.init(r2, r4)
            android.os.Handler r1 = new android.os.Handler
            android.os.Looper r2 = com.google.android.exoplayer2.util.Util.getLooper()
            r1.<init>(r2)
            r0.callbackHandler = r1
            com.google.android.exoplayer2.Timeline$Window r1 = new com.google.android.exoplayer2.Timeline$Window
            r1.<init>()
            r0.window = r1
            return
    }

    public static /* synthetic */ void a(com.google.android.exoplayer2.offline.DownloadHelper r0, java.io.IOException r1) {
            r0.lambda$onMediaPreparationFailed$3(r1)
            return
    }

    public static /* synthetic */ void access$200(com.google.android.exoplayer2.offline.DownloadHelper r0) {
            r0.onMediaPrepared()
            return
    }

    public static /* synthetic */ void access$300(com.google.android.exoplayer2.offline.DownloadHelper r0, java.io.IOException r1) {
            r0.onMediaPreparationFailed(r1)
            return
    }

    private void assertPreparedWithMedia() {
            r0 = this;
            boolean r0 = r0.isPreparedWithMedia
            com.google.android.exoplayer2.util.Assertions.checkState(r0)
            return
    }

    public static /* synthetic */ void b(com.google.android.exoplayer2.offline.DownloadHelper r0, com.google.android.exoplayer2.offline.DownloadHelper.Callback r1) {
            r0.lambda$prepare$1(r1)
            return
    }

    public static /* synthetic */ void c(com.google.android.exoplayer2.offline.DownloadHelper r0) {
            r0.lambda$onMediaPrepared$2()
            return
    }

    public static com.google.android.exoplayer2.source.MediaSource createMediaSource(com.google.android.exoplayer2.offline.DownloadRequest r1, com.google.android.exoplayer2.upstream.DataSource.Factory r2) {
            com.google.android.exoplayer2.drm.DrmSessionManager r0 = com.google.android.exoplayer2.drm.DrmSessionManager.getDummyDrmSessionManager()
            com.google.android.exoplayer2.source.MediaSource r1 = createMediaSource(r1, r2, r0)
            return r1
    }

    public static com.google.android.exoplayer2.source.MediaSource createMediaSource(com.google.android.exoplayer2.offline.DownloadRequest r3, com.google.android.exoplayer2.upstream.DataSource.Factory r4, com.google.android.exoplayer2.drm.DrmSessionManager<?> r5) {
            java.lang.String r0 = r3.type
            r0.getClass()
            r1 = -1
            int r2 = r0.hashCode()
            switch(r2) {
                case 3680: goto L2f;
                case 103407: goto L24;
                case 3075986: goto L19;
                case 1131547531: goto Le;
                default: goto Ld;
            }
        Ld:
            goto L39
        Le:
            java.lang.String r2 = "progressive"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L17
            goto L39
        L17:
            r1 = 3
            goto L39
        L19:
            java.lang.String r2 = "dash"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L22
            goto L39
        L22:
            r1 = 2
            goto L39
        L24:
            java.lang.String r2 = "hls"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L2d
            goto L39
        L2d:
            r1 = 1
            goto L39
        L2f:
            java.lang.String r2 = "ss"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L38
            goto L39
        L38:
            r1 = 0
        L39:
            switch(r1) {
                case 0: goto L6a;
                case 1: goto L67;
                case 2: goto L64;
                case 3: goto L52;
                default: goto L3c;
            }
        L3c:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r0 = "Unsupported type: "
            r5.<init>(r0)
            java.lang.String r3 = r3.type
            r5.append(r3)
            java.lang.String r3 = r5.toString()
            r4.<init>(r3)
            throw r4
        L52:
            com.google.android.exoplayer2.source.ProgressiveMediaSource$Factory r5 = new com.google.android.exoplayer2.source.ProgressiveMediaSource$Factory
            r5.<init>(r4)
            java.lang.String r4 = r3.customCacheKey
            com.google.android.exoplayer2.source.ProgressiveMediaSource$Factory r4 = r5.setCustomCacheKey(r4)
            android.net.Uri r3 = r3.uri
            com.google.android.exoplayer2.source.ProgressiveMediaSource r3 = r4.createMediaSource(r3)
            return r3
        L64:
            java.lang.reflect.Constructor<? extends com.google.android.exoplayer2.source.MediaSourceFactory> r0 = com.google.android.exoplayer2.offline.DownloadHelper.DASH_FACTORY_CONSTRUCTOR
            goto L6c
        L67:
            java.lang.reflect.Constructor<? extends com.google.android.exoplayer2.source.MediaSourceFactory> r0 = com.google.android.exoplayer2.offline.DownloadHelper.HLS_FACTORY_CONSTRUCTOR
            goto L6c
        L6a:
            java.lang.reflect.Constructor<? extends com.google.android.exoplayer2.source.MediaSourceFactory> r0 = com.google.android.exoplayer2.offline.DownloadHelper.SS_FACTORY_CONSTRUCTOR
        L6c:
            android.net.Uri r1 = r3.uri
            java.util.List<com.google.android.exoplayer2.offline.StreamKey> r3 = r3.streamKeys
            com.google.android.exoplayer2.source.MediaSource r3 = createMediaSourceInternal(r0, r1, r4, r5, r3)
            return r3
    }

    private static com.google.android.exoplayer2.source.MediaSource createMediaSourceInternal(java.lang.reflect.Constructor<? extends com.google.android.exoplayer2.source.MediaSourceFactory> r0, android.net.Uri r1, com.google.android.exoplayer2.upstream.DataSource.Factory r2, com.google.android.exoplayer2.drm.DrmSessionManager<?> r3, java.util.List<com.google.android.exoplayer2.offline.StreamKey> r4) {
            if (r0 == 0) goto L2a
            java.lang.Object[] r2 = new java.lang.Object[]{r2}     // Catch: java.lang.Exception -> L21
            java.lang.Object r0 = r0.newInstance(r2)     // Catch: java.lang.Exception -> L21
            com.google.android.exoplayer2.source.MediaSourceFactory r0 = (com.google.android.exoplayer2.source.MediaSourceFactory) r0     // Catch: java.lang.Exception -> L21
            if (r3 == 0) goto L11
            r0.setDrmSessionManager(r3)     // Catch: java.lang.Exception -> L21
        L11:
            if (r4 == 0) goto L16
            r0.setStreamKeys(r4)     // Catch: java.lang.Exception -> L21
        L16:
            com.google.android.exoplayer2.source.MediaSource r0 = r0.createMediaSource(r1)     // Catch: java.lang.Exception -> L21
            java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)     // Catch: java.lang.Exception -> L21
            com.google.android.exoplayer2.source.MediaSource r0 = (com.google.android.exoplayer2.source.MediaSource) r0     // Catch: java.lang.Exception -> L21
            return r0
        L21:
            r0 = move-exception
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "Failed to instantiate media source."
            r1.<init>(r2, r0)
            throw r1
        L2a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Module missing to create media source."
            r0.<init>(r1)
            throw r0
    }

    public static /* synthetic */ void d() {
            lambda$new$0()
            return
    }

    public static com.google.android.exoplayer2.offline.DownloadHelper forDash(android.content.Context r1, android.net.Uri r2, com.google.android.exoplayer2.upstream.DataSource.Factory r3, com.google.android.exoplayer2.RenderersFactory r4) {
            r0 = 0
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$Parameters r1 = getDefaultTrackSelectorParameters(r1)
            com.google.android.exoplayer2.offline.DownloadHelper r1 = forDash(r2, r3, r4, r0, r1)
            return r1
    }

    @java.lang.Deprecated
    public static com.google.android.exoplayer2.offline.DownloadHelper forDash(android.net.Uri r2, com.google.android.exoplayer2.upstream.DataSource.Factory r3, com.google.android.exoplayer2.RenderersFactory r4) {
            r0 = 0
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$Parameters r1 = com.google.android.exoplayer2.offline.DownloadHelper.DEFAULT_TRACK_SELECTOR_PARAMETERS_WITHOUT_VIEWPORT
            com.google.android.exoplayer2.offline.DownloadHelper r2 = forDash(r2, r3, r4, r0, r1)
            return r2
    }

    public static com.google.android.exoplayer2.offline.DownloadHelper forDash(android.net.Uri r8, com.google.android.exoplayer2.upstream.DataSource.Factory r9, com.google.android.exoplayer2.RenderersFactory r10, com.google.android.exoplayer2.drm.DrmSessionManager<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r11, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters r12) {
            com.google.android.exoplayer2.offline.DownloadHelper r0 = new com.google.android.exoplayer2.offline.DownloadHelper
            java.lang.reflect.Constructor<? extends com.google.android.exoplayer2.source.MediaSourceFactory> r1 = com.google.android.exoplayer2.offline.DownloadHelper.DASH_FACTORY_CONSTRUCTOR
            r2 = 0
            com.google.android.exoplayer2.source.MediaSource r4 = createMediaSourceInternal(r1, r8, r9, r11, r2)
            com.google.android.exoplayer2.RendererCapabilities[] r6 = com.google.android.exoplayer2.util.Util.getRendererCapabilities(r10)
            r9 = 0
            com.google.android.exoplayer2.Renderer[] r7 = new com.google.android.exoplayer2.Renderer[r9]
            java.lang.String r1 = "dash"
            r3 = 0
            r2 = r8
            r5 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r0
    }

    public static com.google.android.exoplayer2.offline.DownloadHelper forHls(android.content.Context r1, android.net.Uri r2, com.google.android.exoplayer2.upstream.DataSource.Factory r3, com.google.android.exoplayer2.RenderersFactory r4) {
            r0 = 0
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$Parameters r1 = getDefaultTrackSelectorParameters(r1)
            com.google.android.exoplayer2.offline.DownloadHelper r1 = forHls(r2, r3, r4, r0, r1)
            return r1
    }

    @java.lang.Deprecated
    public static com.google.android.exoplayer2.offline.DownloadHelper forHls(android.net.Uri r2, com.google.android.exoplayer2.upstream.DataSource.Factory r3, com.google.android.exoplayer2.RenderersFactory r4) {
            r0 = 0
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$Parameters r1 = com.google.android.exoplayer2.offline.DownloadHelper.DEFAULT_TRACK_SELECTOR_PARAMETERS_WITHOUT_VIEWPORT
            com.google.android.exoplayer2.offline.DownloadHelper r2 = forHls(r2, r3, r4, r0, r1)
            return r2
    }

    public static com.google.android.exoplayer2.offline.DownloadHelper forHls(android.net.Uri r8, com.google.android.exoplayer2.upstream.DataSource.Factory r9, com.google.android.exoplayer2.RenderersFactory r10, com.google.android.exoplayer2.drm.DrmSessionManager<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r11, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters r12) {
            com.google.android.exoplayer2.offline.DownloadHelper r0 = new com.google.android.exoplayer2.offline.DownloadHelper
            java.lang.reflect.Constructor<? extends com.google.android.exoplayer2.source.MediaSourceFactory> r1 = com.google.android.exoplayer2.offline.DownloadHelper.HLS_FACTORY_CONSTRUCTOR
            r2 = 0
            com.google.android.exoplayer2.source.MediaSource r4 = createMediaSourceInternal(r1, r8, r9, r11, r2)
            com.google.android.exoplayer2.RendererCapabilities[] r6 = com.google.android.exoplayer2.util.Util.getRendererCapabilities(r10)
            r9 = 0
            com.google.android.exoplayer2.Renderer[] r7 = new com.google.android.exoplayer2.Renderer[r9]
            java.lang.String r1 = "hls"
            r3 = 0
            r2 = r8
            r5 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r0
    }

    public static com.google.android.exoplayer2.offline.DownloadHelper forProgressive(android.content.Context r1, android.net.Uri r2) {
            r0 = 0
            com.google.android.exoplayer2.offline.DownloadHelper r1 = forProgressive(r1, r2, r0)
            return r1
    }

    public static com.google.android.exoplayer2.offline.DownloadHelper forProgressive(android.content.Context r8, android.net.Uri r9, java.lang.String r10) {
            com.google.android.exoplayer2.offline.DownloadHelper r0 = new com.google.android.exoplayer2.offline.DownloadHelper
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$Parameters r5 = getDefaultTrackSelectorParameters(r8)
            r8 = 0
            com.google.android.exoplayer2.RendererCapabilities[] r6 = new com.google.android.exoplayer2.RendererCapabilities[r8]
            com.google.android.exoplayer2.Renderer[] r7 = new com.google.android.exoplayer2.Renderer[r8]
            java.lang.String r1 = "progressive"
            r4 = 0
            r2 = r9
            r3 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r0
    }

    @java.lang.Deprecated
    public static com.google.android.exoplayer2.offline.DownloadHelper forProgressive(android.net.Uri r1) {
            r0 = 0
            com.google.android.exoplayer2.offline.DownloadHelper r1 = forProgressive(r1, r0)
            return r1
    }

    @java.lang.Deprecated
    public static com.google.android.exoplayer2.offline.DownloadHelper forProgressive(android.net.Uri r8, java.lang.String r9) {
            com.google.android.exoplayer2.offline.DownloadHelper r0 = new com.google.android.exoplayer2.offline.DownloadHelper
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$Parameters r5 = com.google.android.exoplayer2.offline.DownloadHelper.DEFAULT_TRACK_SELECTOR_PARAMETERS_WITHOUT_VIEWPORT
            r1 = 0
            com.google.android.exoplayer2.RendererCapabilities[] r6 = new com.google.android.exoplayer2.RendererCapabilities[r1]
            com.google.android.exoplayer2.Renderer[] r7 = new com.google.android.exoplayer2.Renderer[r1]
            java.lang.String r1 = "progressive"
            r4 = 0
            r2 = r8
            r3 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r0
    }

    public static com.google.android.exoplayer2.offline.DownloadHelper forSmoothStreaming(android.content.Context r1, android.net.Uri r2, com.google.android.exoplayer2.upstream.DataSource.Factory r3, com.google.android.exoplayer2.RenderersFactory r4) {
            r0 = 0
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$Parameters r1 = getDefaultTrackSelectorParameters(r1)
            com.google.android.exoplayer2.offline.DownloadHelper r1 = forSmoothStreaming(r2, r3, r4, r0, r1)
            return r1
    }

    @java.lang.Deprecated
    public static com.google.android.exoplayer2.offline.DownloadHelper forSmoothStreaming(android.net.Uri r2, com.google.android.exoplayer2.upstream.DataSource.Factory r3, com.google.android.exoplayer2.RenderersFactory r4) {
            r0 = 0
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$Parameters r1 = com.google.android.exoplayer2.offline.DownloadHelper.DEFAULT_TRACK_SELECTOR_PARAMETERS_WITHOUT_VIEWPORT
            com.google.android.exoplayer2.offline.DownloadHelper r2 = forSmoothStreaming(r2, r3, r4, r0, r1)
            return r2
    }

    public static com.google.android.exoplayer2.offline.DownloadHelper forSmoothStreaming(android.net.Uri r8, com.google.android.exoplayer2.upstream.DataSource.Factory r9, com.google.android.exoplayer2.RenderersFactory r10, com.google.android.exoplayer2.drm.DrmSessionManager<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r11, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters r12) {
            com.google.android.exoplayer2.offline.DownloadHelper r0 = new com.google.android.exoplayer2.offline.DownloadHelper
            java.lang.reflect.Constructor<? extends com.google.android.exoplayer2.source.MediaSourceFactory> r1 = com.google.android.exoplayer2.offline.DownloadHelper.SS_FACTORY_CONSTRUCTOR
            r2 = 0
            com.google.android.exoplayer2.source.MediaSource r4 = createMediaSourceInternal(r1, r8, r9, r11, r2)
            com.google.android.exoplayer2.RendererCapabilities[] r6 = com.google.android.exoplayer2.util.Util.getRendererCapabilities(r10)
            r9 = 0
            com.google.android.exoplayer2.Renderer[] r7 = new com.google.android.exoplayer2.Renderer[r9]
            java.lang.String r1 = "ss"
            r3 = 0
            r2 = r8
            r5 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r0
    }

    private static java.lang.reflect.Constructor<? extends com.google.android.exoplayer2.source.MediaSourceFactory> getConstructor(java.lang.String r1) {
            java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch: java.lang.NoSuchMethodException -> L15 java.lang.ClassNotFoundException -> L1c
            java.lang.Class<com.google.android.exoplayer2.source.MediaSourceFactory> r0 = com.google.android.exoplayer2.source.MediaSourceFactory.class
            java.lang.Class r1 = r1.asSubclass(r0)     // Catch: java.lang.NoSuchMethodException -> L15 java.lang.ClassNotFoundException -> L1c
            java.lang.Class<com.google.android.exoplayer2.upstream.DataSource$Factory> r0 = com.google.android.exoplayer2.upstream.DataSource.Factory.class
            java.lang.Class[] r0 = new java.lang.Class[]{r0}     // Catch: java.lang.NoSuchMethodException -> L15 java.lang.ClassNotFoundException -> L1c
            java.lang.reflect.Constructor r1 = r1.getConstructor(r0)     // Catch: java.lang.NoSuchMethodException -> L15 java.lang.ClassNotFoundException -> L1c
            return r1
        L15:
            r1 = move-exception
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r1)
            throw r0
        L1c:
            r1 = 0
            return r1
    }

    public static com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters getDefaultTrackSelectorParameters(android.content.Context r1) {
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$Parameters r1 = com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters.getDefaults(r1)
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$ParametersBuilder r1 = r1.buildUpon()
            r0 = 1
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$ParametersBuilder r1 = r1.setForceHighestSupportedBitrate(r0)
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$Parameters r1 = r1.build()
            return r1
    }

    private static /* synthetic */ void lambda$new$0() {
            return
    }

    private /* synthetic */ void lambda$onMediaPreparationFailed$3(java.io.IOException r2) {
            r1 = this;
            com.google.android.exoplayer2.offline.DownloadHelper$Callback r0 = r1.callback
            java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
            com.google.android.exoplayer2.offline.DownloadHelper$Callback r0 = (com.google.android.exoplayer2.offline.DownloadHelper.Callback) r0
            r0.onPrepareError(r1, r2)
            return
    }

    private /* synthetic */ void lambda$onMediaPrepared$2() {
            r1 = this;
            com.google.android.exoplayer2.offline.DownloadHelper$Callback r0 = r1.callback
            java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
            com.google.android.exoplayer2.offline.DownloadHelper$Callback r0 = (com.google.android.exoplayer2.offline.DownloadHelper.Callback) r0
            r0.onPrepared(r1)
            return
    }

    private /* synthetic */ void lambda$prepare$1(com.google.android.exoplayer2.offline.DownloadHelper.Callback r1) {
            r0 = this;
            r1.onPrepared(r0)
            return
    }

    private void onMediaPreparationFailed(java.io.IOException r4) {
            r3 = this;
            android.os.Handler r0 = r3.callbackHandler
            java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
            android.os.Handler r0 = (android.os.Handler) r0
            I3.Z r1 = new I3.Z
            r2 = 3
            r1.<init>(r3, r2, r4)
            r0.post(r1)
            return
    }

    private void onMediaPrepared() {
            r7 = this;
            com.google.android.exoplayer2.offline.DownloadHelper$MediaPreparer r0 = r7.mediaPreparer
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
            com.google.android.exoplayer2.offline.DownloadHelper$MediaPreparer r0 = r7.mediaPreparer
            com.google.android.exoplayer2.source.MediaPeriod[] r0 = r0.mediaPeriods
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
            com.google.android.exoplayer2.offline.DownloadHelper$MediaPreparer r0 = r7.mediaPreparer
            com.google.android.exoplayer2.Timeline r0 = r0.timeline
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
            com.google.android.exoplayer2.offline.DownloadHelper$MediaPreparer r0 = r7.mediaPreparer
            com.google.android.exoplayer2.source.MediaPeriod[] r0 = r0.mediaPeriods
            int r0 = r0.length
            com.google.android.exoplayer2.RendererCapabilities[] r1 = r7.rendererCapabilities
            int r1 = r1.length
            r2 = 2
            int[] r3 = new int[r2]
            r4 = 1
            r3[r4] = r1
            r5 = 0
            r3[r5] = r0
            java.lang.Class<java.util.List> r6 = java.util.List.class
            java.lang.Object r3 = java.lang.reflect.Array.newInstance(r6, r3)
            java.util.List[][] r3 = (java.util.List[][]) r3
            r7.trackSelectionsByPeriodAndRenderer = r3
            int[] r2 = new int[r2]
            r2[r4] = r1
            r2[r5] = r0
            java.lang.Object r2 = java.lang.reflect.Array.newInstance(r6, r2)
            java.util.List[][] r2 = (java.util.List[][]) r2
            r7.immutableTrackSelectionsByPeriodAndRenderer = r2
            r2 = r5
        L3d:
            if (r2 >= r0) goto L63
            r3 = r5
        L40:
            if (r3 >= r1) goto L60
            java.util.List<com.google.android.exoplayer2.trackselection.TrackSelection>[][] r4 = r7.trackSelectionsByPeriodAndRenderer
            r4 = r4[r2]
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r4[r3] = r6
            java.util.List<com.google.android.exoplayer2.trackselection.TrackSelection>[][] r4 = r7.immutableTrackSelectionsByPeriodAndRenderer
            r4 = r4[r2]
            java.util.List<com.google.android.exoplayer2.trackselection.TrackSelection>[][] r6 = r7.trackSelectionsByPeriodAndRenderer
            r6 = r6[r2]
            r6 = r6[r3]
            java.util.List r6 = java.util.Collections.unmodifiableList(r6)
            r4[r3] = r6
            int r3 = r3 + 1
            goto L40
        L60:
            int r2 = r2 + 1
            goto L3d
        L63:
            com.google.android.exoplayer2.source.TrackGroupArray[] r1 = new com.google.android.exoplayer2.source.TrackGroupArray[r0]
            r7.trackGroupArrays = r1
            com.google.android.exoplayer2.trackselection.MappingTrackSelector$MappedTrackInfo[] r1 = new com.google.android.exoplayer2.trackselection.MappingTrackSelector.MappedTrackInfo[r0]
            r7.mappedTrackInfos = r1
        L6b:
            if (r5 >= r0) goto L99
            com.google.android.exoplayer2.source.TrackGroupArray[] r1 = r7.trackGroupArrays
            com.google.android.exoplayer2.offline.DownloadHelper$MediaPreparer r2 = r7.mediaPreparer
            com.google.android.exoplayer2.source.MediaPeriod[] r2 = r2.mediaPeriods
            r2 = r2[r5]
            com.google.android.exoplayer2.source.TrackGroupArray r2 = r2.getTrackGroups()
            r1[r5] = r2
            com.google.android.exoplayer2.trackselection.TrackSelectorResult r1 = r7.runTrackSelection(r5)
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector r2 = r7.trackSelector
            java.lang.Object r1 = r1.info
            r2.onSelectionActivated(r1)
            com.google.android.exoplayer2.trackselection.MappingTrackSelector$MappedTrackInfo[] r1 = r7.mappedTrackInfos
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector r2 = r7.trackSelector
            com.google.android.exoplayer2.trackselection.MappingTrackSelector$MappedTrackInfo r2 = r2.getCurrentMappedTrackInfo()
            java.lang.Object r2 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r2)
            com.google.android.exoplayer2.trackselection.MappingTrackSelector$MappedTrackInfo r2 = (com.google.android.exoplayer2.trackselection.MappingTrackSelector.MappedTrackInfo) r2
            r1[r5] = r2
            int r5 = r5 + 1
            goto L6b
        L99:
            r7.setPreparedWithMedia()
            android.os.Handler r0 = r7.callbackHandler
            java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
            android.os.Handler r0 = (android.os.Handler) r0
            com.google.android.exoplayer2.offline.a r1 = new com.google.android.exoplayer2.offline.a
            r2 = 0
            r1.<init>(r7, r2)
            r0.post(r1)
            return
    }

    private com.google.android.exoplayer2.trackselection.TrackSelectorResult runTrackSelection(int r11) {
            r10 = this;
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector r0 = r10.trackSelector     // Catch: com.google.android.exoplayer2.ExoPlaybackException -> La9
            com.google.android.exoplayer2.RendererCapabilities[] r1 = r10.rendererCapabilities     // Catch: com.google.android.exoplayer2.ExoPlaybackException -> La9
            com.google.android.exoplayer2.source.TrackGroupArray[] r2 = r10.trackGroupArrays     // Catch: com.google.android.exoplayer2.ExoPlaybackException -> La9
            r2 = r2[r11]     // Catch: com.google.android.exoplayer2.ExoPlaybackException -> La9
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r3 = new com.google.android.exoplayer2.source.MediaSource$MediaPeriodId     // Catch: com.google.android.exoplayer2.ExoPlaybackException -> La9
            com.google.android.exoplayer2.offline.DownloadHelper$MediaPreparer r4 = r10.mediaPreparer     // Catch: com.google.android.exoplayer2.ExoPlaybackException -> La9
            com.google.android.exoplayer2.Timeline r4 = r4.timeline     // Catch: com.google.android.exoplayer2.ExoPlaybackException -> La9
            java.lang.Object r4 = r4.getUidOfPeriod(r11)     // Catch: com.google.android.exoplayer2.ExoPlaybackException -> La9
            r3.<init>(r4)     // Catch: com.google.android.exoplayer2.ExoPlaybackException -> La9
            com.google.android.exoplayer2.offline.DownloadHelper$MediaPreparer r4 = r10.mediaPreparer     // Catch: com.google.android.exoplayer2.ExoPlaybackException -> La9
            com.google.android.exoplayer2.Timeline r4 = r4.timeline     // Catch: com.google.android.exoplayer2.ExoPlaybackException -> La9
            com.google.android.exoplayer2.trackselection.TrackSelectorResult r0 = r0.selectTracks(r1, r2, r3, r4)     // Catch: com.google.android.exoplayer2.ExoPlaybackException -> La9
            r1 = 0
            r2 = r1
        L1f:
            int r3 = r0.length     // Catch: com.google.android.exoplayer2.ExoPlaybackException -> La9
            if (r2 >= r3) goto La8
            com.google.android.exoplayer2.trackselection.TrackSelectionArray r3 = r0.selections     // Catch: com.google.android.exoplayer2.ExoPlaybackException -> La9
            com.google.android.exoplayer2.trackselection.TrackSelection r3 = r3.get(r2)     // Catch: com.google.android.exoplayer2.ExoPlaybackException -> La9
            if (r3 != 0) goto L2d
            goto La4
        L2d:
            java.util.List<com.google.android.exoplayer2.trackselection.TrackSelection>[][] r4 = r10.trackSelectionsByPeriodAndRenderer     // Catch: com.google.android.exoplayer2.ExoPlaybackException -> La9
            r4 = r4[r11]     // Catch: com.google.android.exoplayer2.ExoPlaybackException -> La9
            r4 = r4[r2]     // Catch: com.google.android.exoplayer2.ExoPlaybackException -> La9
            r5 = r1
        L34:
            int r6 = r4.size()     // Catch: com.google.android.exoplayer2.ExoPlaybackException -> La9
            if (r5 >= r6) goto La1
            java.lang.Object r6 = r4.get(r5)     // Catch: com.google.android.exoplayer2.ExoPlaybackException -> La9
            com.google.android.exoplayer2.trackselection.TrackSelection r6 = (com.google.android.exoplayer2.trackselection.TrackSelection) r6     // Catch: com.google.android.exoplayer2.ExoPlaybackException -> La9
            com.google.android.exoplayer2.source.TrackGroup r7 = r6.getTrackGroup()     // Catch: com.google.android.exoplayer2.ExoPlaybackException -> La9
            com.google.android.exoplayer2.source.TrackGroup r8 = r3.getTrackGroup()     // Catch: com.google.android.exoplayer2.ExoPlaybackException -> La9
            if (r7 != r8) goto L9e
            android.util.SparseIntArray r7 = r10.scratchSet     // Catch: com.google.android.exoplayer2.ExoPlaybackException -> La9
            r7.clear()     // Catch: com.google.android.exoplayer2.ExoPlaybackException -> La9
            r7 = r1
        L50:
            int r8 = r6.length()     // Catch: com.google.android.exoplayer2.ExoPlaybackException -> La9
            if (r7 >= r8) goto L62
            android.util.SparseIntArray r8 = r10.scratchSet     // Catch: com.google.android.exoplayer2.ExoPlaybackException -> La9
            int r9 = r6.getIndexInTrackGroup(r7)     // Catch: com.google.android.exoplayer2.ExoPlaybackException -> La9
            r8.put(r9, r1)     // Catch: com.google.android.exoplayer2.ExoPlaybackException -> La9
            int r7 = r7 + 1
            goto L50
        L62:
            r7 = r1
        L63:
            int r8 = r3.length()     // Catch: com.google.android.exoplayer2.ExoPlaybackException -> La9
            if (r7 >= r8) goto L75
            android.util.SparseIntArray r8 = r10.scratchSet     // Catch: com.google.android.exoplayer2.ExoPlaybackException -> La9
            int r9 = r3.getIndexInTrackGroup(r7)     // Catch: com.google.android.exoplayer2.ExoPlaybackException -> La9
            r8.put(r9, r1)     // Catch: com.google.android.exoplayer2.ExoPlaybackException -> La9
            int r7 = r7 + 1
            goto L63
        L75:
            android.util.SparseIntArray r3 = r10.scratchSet     // Catch: com.google.android.exoplayer2.ExoPlaybackException -> La9
            int r3 = r3.size()     // Catch: com.google.android.exoplayer2.ExoPlaybackException -> La9
            int[] r3 = new int[r3]     // Catch: com.google.android.exoplayer2.ExoPlaybackException -> La9
            r7 = r1
        L7e:
            android.util.SparseIntArray r8 = r10.scratchSet     // Catch: com.google.android.exoplayer2.ExoPlaybackException -> La9
            int r8 = r8.size()     // Catch: com.google.android.exoplayer2.ExoPlaybackException -> La9
            if (r7 >= r8) goto L91
            android.util.SparseIntArray r8 = r10.scratchSet     // Catch: com.google.android.exoplayer2.ExoPlaybackException -> La9
            int r8 = r8.keyAt(r7)     // Catch: com.google.android.exoplayer2.ExoPlaybackException -> La9
            r3[r7] = r8     // Catch: com.google.android.exoplayer2.ExoPlaybackException -> La9
            int r7 = r7 + 1
            goto L7e
        L91:
            com.google.android.exoplayer2.offline.DownloadHelper$DownloadTrackSelection r7 = new com.google.android.exoplayer2.offline.DownloadHelper$DownloadTrackSelection     // Catch: com.google.android.exoplayer2.ExoPlaybackException -> La9
            com.google.android.exoplayer2.source.TrackGroup r6 = r6.getTrackGroup()     // Catch: com.google.android.exoplayer2.ExoPlaybackException -> La9
            r7.<init>(r6, r3)     // Catch: com.google.android.exoplayer2.ExoPlaybackException -> La9
            r4.set(r5, r7)     // Catch: com.google.android.exoplayer2.ExoPlaybackException -> La9
            goto La4
        L9e:
            int r5 = r5 + 1
            goto L34
        La1:
            r4.add(r3)     // Catch: com.google.android.exoplayer2.ExoPlaybackException -> La9
        La4:
            int r2 = r2 + 1
            goto L1f
        La8:
            return r0
        La9:
            r10 = move-exception
            java.lang.UnsupportedOperationException r11 = new java.lang.UnsupportedOperationException
            r11.<init>(r10)
            throw r11
    }

    private void setPreparedWithMedia() {
            r1 = this;
            r0 = 1
            r1.isPreparedWithMedia = r0
            return
    }

    public void addAudioLanguagesToSelection(java.lang.String... r9) {
            r8 = this;
            r8.assertPreparedWithMedia()
            r0 = 0
            r1 = r0
        L5:
            com.google.android.exoplayer2.trackselection.MappingTrackSelector$MappedTrackInfo[] r2 = r8.mappedTrackInfos
            int r2 = r2.length
            if (r1 >= r2) goto L3e
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$Parameters r2 = com.google.android.exoplayer2.offline.DownloadHelper.DEFAULT_TRACK_SELECTOR_PARAMETERS_WITHOUT_CONTEXT
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$ParametersBuilder r2 = r2.buildUpon()
            com.google.android.exoplayer2.trackselection.MappingTrackSelector$MappedTrackInfo[] r3 = r8.mappedTrackInfos
            r3 = r3[r1]
            int r4 = r3.getRendererCount()
            r5 = r0
        L19:
            if (r5 >= r4) goto L28
            int r6 = r3.getRendererType(r5)
            r7 = 1
            if (r6 == r7) goto L25
            r2.setRendererDisabled(r5, r7)
        L25:
            int r5 = r5 + 1
            goto L19
        L28:
            int r3 = r9.length
            r4 = r0
        L2a:
            if (r4 >= r3) goto L3b
            r5 = r9[r4]
            r2.setPreferredAudioLanguage(r5)
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$Parameters r5 = r2.build()
            r8.addTrackSelection(r1, r5)
            int r4 = r4 + 1
            goto L2a
        L3b:
            int r1 = r1 + 1
            goto L5
        L3e:
            return
    }

    public void addTextLanguagesToSelection(boolean r9, java.lang.String... r10) {
            r8 = this;
            r8.assertPreparedWithMedia()
            r0 = 0
            r1 = r0
        L5:
            com.google.android.exoplayer2.trackselection.MappingTrackSelector$MappedTrackInfo[] r2 = r8.mappedTrackInfos
            int r2 = r2.length
            if (r1 >= r2) goto L42
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$Parameters r2 = com.google.android.exoplayer2.offline.DownloadHelper.DEFAULT_TRACK_SELECTOR_PARAMETERS_WITHOUT_CONTEXT
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$ParametersBuilder r2 = r2.buildUpon()
            com.google.android.exoplayer2.trackselection.MappingTrackSelector$MappedTrackInfo[] r3 = r8.mappedTrackInfos
            r3 = r3[r1]
            int r4 = r3.getRendererCount()
            r5 = r0
        L19:
            if (r5 >= r4) goto L29
            int r6 = r3.getRendererType(r5)
            r7 = 3
            if (r6 == r7) goto L26
            r6 = 1
            r2.setRendererDisabled(r5, r6)
        L26:
            int r5 = r5 + 1
            goto L19
        L29:
            r2.setSelectUndeterminedTextLanguage(r9)
            int r3 = r10.length
            r4 = r0
        L2e:
            if (r4 >= r3) goto L3f
            r5 = r10[r4]
            r2.setPreferredTextLanguage(r5)
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$Parameters r5 = r2.build()
            r8.addTrackSelection(r1, r5)
            int r4 = r4 + 1
            goto L2e
        L3f:
            int r1 = r1 + 1
            goto L5
        L42:
            return
    }

    public void addTrackSelection(int r2, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters r3) {
            r1 = this;
            r1.assertPreparedWithMedia()
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector r0 = r1.trackSelector
            r0.setParameters(r3)
            r1.runTrackSelection(r2)
            return
    }

    public void addTrackSelectionForSingleRenderer(int r4, int r5, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters r6, java.util.List<com.google.android.exoplayer2.trackselection.DefaultTrackSelector.SelectionOverride> r7) {
            r3 = this;
            r3.assertPreparedWithMedia()
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$ParametersBuilder r6 = r6.buildUpon()
            r0 = 0
            r1 = r0
        L9:
            com.google.android.exoplayer2.trackselection.MappingTrackSelector$MappedTrackInfo[] r2 = r3.mappedTrackInfos
            r2 = r2[r4]
            int r2 = r2.getRendererCount()
            if (r1 >= r2) goto L1e
            if (r1 == r5) goto L17
            r2 = 1
            goto L18
        L17:
            r2 = r0
        L18:
            r6.setRendererDisabled(r1, r2)
            int r1 = r1 + 1
            goto L9
        L1e:
            boolean r1 = r7.isEmpty()
            if (r1 == 0) goto L2c
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$Parameters r5 = r6.build()
            r3.addTrackSelection(r4, r5)
            return
        L2c:
            com.google.android.exoplayer2.trackselection.MappingTrackSelector$MappedTrackInfo[] r1 = r3.mappedTrackInfos
            r1 = r1[r4]
            com.google.android.exoplayer2.source.TrackGroupArray r1 = r1.getTrackGroups(r5)
        L34:
            int r2 = r7.size()
            if (r0 >= r2) goto L4d
            java.lang.Object r2 = r7.get(r0)
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$SelectionOverride r2 = (com.google.android.exoplayer2.trackselection.DefaultTrackSelector.SelectionOverride) r2
            r6.setSelectionOverride(r5, r1, r2)
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$Parameters r2 = r6.build()
            r3.addTrackSelection(r4, r2)
            int r0 = r0 + 1
            goto L34
        L4d:
            return
    }

    public void clearTrackSelections(int r3) {
            r2 = this;
            r2.assertPreparedWithMedia()
            r0 = 0
        L4:
            com.google.android.exoplayer2.RendererCapabilities[] r1 = r2.rendererCapabilities
            int r1 = r1.length
            if (r0 >= r1) goto L15
            java.util.List<com.google.android.exoplayer2.trackselection.TrackSelection>[][] r1 = r2.trackSelectionsByPeriodAndRenderer
            r1 = r1[r3]
            r1 = r1[r0]
            r1.clear()
            int r0 = r0 + 1
            goto L4
        L15:
            return
    }

    public com.google.android.exoplayer2.offline.DownloadRequest getDownloadRequest(java.lang.String r10, byte[] r11) {
            r9 = this;
            com.google.android.exoplayer2.source.MediaSource r0 = r9.mediaSource
            if (r0 != 0) goto L14
            com.google.android.exoplayer2.offline.DownloadRequest r1 = new com.google.android.exoplayer2.offline.DownloadRequest
            java.lang.String r3 = r9.downloadType
            android.net.Uri r4 = r9.uri
            java.util.List r5 = java.util.Collections.EMPTY_LIST
            java.lang.String r6 = r9.cacheKey
            r2 = r10
            r7 = r11
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return r1
        L14:
            r2 = r10
            r7 = r11
            r9.assertPreparedWithMedia()
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.util.List<com.google.android.exoplayer2.trackselection.TrackSelection>[][] r11 = r9.trackSelectionsByPeriodAndRenderer
            int r11 = r11.length
            r0 = 0
            r1 = r0
        L28:
            if (r1 >= r11) goto L51
            r10.clear()
            java.util.List<com.google.android.exoplayer2.trackselection.TrackSelection>[][] r3 = r9.trackSelectionsByPeriodAndRenderer
            r3 = r3[r1]
            int r3 = r3.length
            r4 = r0
        L33:
            if (r4 >= r3) goto L41
            java.util.List<com.google.android.exoplayer2.trackselection.TrackSelection>[][] r5 = r9.trackSelectionsByPeriodAndRenderer
            r5 = r5[r1]
            r5 = r5[r4]
            r10.addAll(r5)
            int r4 = r4 + 1
            goto L33
        L41:
            com.google.android.exoplayer2.offline.DownloadHelper$MediaPreparer r3 = r9.mediaPreparer
            com.google.android.exoplayer2.source.MediaPeriod[] r3 = r3.mediaPeriods
            r3 = r3[r1]
            java.util.List r3 = r3.getStreamKeys(r10)
            r6.addAll(r3)
            int r1 = r1 + 1
            goto L28
        L51:
            com.google.android.exoplayer2.offline.DownloadRequest r10 = new com.google.android.exoplayer2.offline.DownloadRequest
            java.lang.String r4 = r9.downloadType
            android.net.Uri r5 = r9.uri
            java.lang.String r9 = r9.cacheKey
            r3 = r2
            r8 = r7
            r7 = r9
            r2 = r10
            r2.<init>(r3, r4, r5, r6, r7, r8)
            return r2
    }

    public com.google.android.exoplayer2.offline.DownloadRequest getDownloadRequest(byte[] r2) {
            r1 = this;
            android.net.Uri r0 = r1.uri
            java.lang.String r0 = r0.toString()
            com.google.android.exoplayer2.offline.DownloadRequest r1 = r1.getDownloadRequest(r0, r2)
            return r1
    }

    public java.lang.Object getManifest() {
            r2 = this;
            com.google.android.exoplayer2.source.MediaSource r0 = r2.mediaSource
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            r2.assertPreparedWithMedia()
            com.google.android.exoplayer2.offline.DownloadHelper$MediaPreparer r0 = r2.mediaPreparer
            com.google.android.exoplayer2.Timeline r0 = r0.timeline
            int r0 = r0.getWindowCount()
            if (r0 <= 0) goto L21
            com.google.android.exoplayer2.offline.DownloadHelper$MediaPreparer r0 = r2.mediaPreparer
            com.google.android.exoplayer2.Timeline r0 = r0.timeline
            r1 = 0
            com.google.android.exoplayer2.Timeline$Window r2 = r2.window
            com.google.android.exoplayer2.Timeline$Window r2 = r0.getWindow(r1, r2)
            java.lang.Object r2 = r2.manifest
            return r2
        L21:
            return r1
    }

    public com.google.android.exoplayer2.trackselection.MappingTrackSelector.MappedTrackInfo getMappedTrackInfo(int r1) {
            r0 = this;
            r0.assertPreparedWithMedia()
            com.google.android.exoplayer2.trackselection.MappingTrackSelector$MappedTrackInfo[] r0 = r0.mappedTrackInfos
            r0 = r0[r1]
            return r0
    }

    public int getPeriodCount() {
            r1 = this;
            com.google.android.exoplayer2.source.MediaSource r0 = r1.mediaSource
            if (r0 != 0) goto L6
            r1 = 0
            return r1
        L6:
            r1.assertPreparedWithMedia()
            com.google.android.exoplayer2.source.TrackGroupArray[] r1 = r1.trackGroupArrays
            int r1 = r1.length
            return r1
    }

    public com.google.android.exoplayer2.source.TrackGroupArray getTrackGroups(int r1) {
            r0 = this;
            r0.assertPreparedWithMedia()
            com.google.android.exoplayer2.source.TrackGroupArray[] r0 = r0.trackGroupArrays
            r0 = r0[r1]
            return r0
    }

    public java.util.List<com.google.android.exoplayer2.trackselection.TrackSelection> getTrackSelections(int r1, int r2) {
            r0 = this;
            r0.assertPreparedWithMedia()
            java.util.List<com.google.android.exoplayer2.trackselection.TrackSelection>[][] r0 = r0.immutableTrackSelectionsByPeriodAndRenderer
            r0 = r0[r1]
            r0 = r0[r2]
            return r0
    }

    public void prepare(com.google.android.exoplayer2.offline.DownloadHelper.Callback r4) {
            r3 = this;
            com.google.android.exoplayer2.offline.DownloadHelper$Callback r0 = r3.callback
            if (r0 != 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            com.google.android.exoplayer2.util.Assertions.checkState(r0)
            r3.callback = r4
            com.google.android.exoplayer2.source.MediaSource r0 = r3.mediaSource
            if (r0 == 0) goto L18
            com.google.android.exoplayer2.offline.DownloadHelper$MediaPreparer r4 = new com.google.android.exoplayer2.offline.DownloadHelper$MediaPreparer
            r4.<init>(r0, r3)
            r3.mediaPreparer = r4
            return
        L18:
            android.os.Handler r0 = r3.callbackHandler
            com.apple.android.music.playback.player.i r1 = new com.apple.android.music.playback.player.i
            r2 = 1
            r1.<init>(r3, r2, r4)
            r0.post(r1)
            return
    }

    public void release() {
            r0 = this;
            com.google.android.exoplayer2.offline.DownloadHelper$MediaPreparer r0 = r0.mediaPreparer
            if (r0 == 0) goto L7
            r0.release()
        L7:
            return
    }

    public void replaceTrackSelections(int r1, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters r2) {
            r0 = this;
            r0.clearTrackSelections(r1)
            r0.addTrackSelection(r1, r2)
            return
    }
}
