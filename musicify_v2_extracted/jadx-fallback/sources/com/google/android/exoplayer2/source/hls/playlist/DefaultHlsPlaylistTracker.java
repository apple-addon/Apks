package com.google.android.exoplayer2.source.hls.playlist;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class DefaultHlsPlaylistTracker implements com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker, com.google.android.exoplayer2.upstream.Loader.Callback<com.google.android.exoplayer2.upstream.ParsingLoadable<com.google.android.exoplayer2.source.hls.playlist.HlsPlaylist>> {
    public static final double DEFAULT_PLAYLIST_STUCK_TARGET_DURATION_COEFFICIENT = 3.5d;
    public static final com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.Factory FACTORY = null;
    private final com.google.android.exoplayer2.source.hls.HlsDataSourceFactory dataSourceFactory;
    private com.google.android.exoplayer2.source.MediaSourceEventListener.EventDispatcher eventDispatcher;
    private com.google.android.exoplayer2.upstream.Loader initialPlaylistLoader;
    private long initialStartTimeUs;
    private boolean isLive;
    private final java.util.List<com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.PlaylistEventListener> listeners;
    private final com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy loadErrorHandlingPolicy;
    private com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist masterPlaylist;
    private com.google.android.exoplayer2.upstream.ParsingLoadable.Parser<com.google.android.exoplayer2.source.hls.playlist.HlsPlaylist> mediaPlaylistParser;
    private final java.util.HashMap<android.net.Uri, com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker.MediaPlaylistBundle> playlistBundles;
    private final com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParserFactory playlistParserFactory;
    private android.os.Handler playlistRefreshHandler;
    private final double playlistStuckTargetDurationCoefficient;
    private com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist primaryMediaPlaylistSnapshot;
    private android.net.Uri primaryMediaPlaylistUrl;
    private com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.PrimaryPlaylistListener primaryPlaylistListener;

    /* JADX INFO: compiled from: MusicApp */
    public final class MediaPlaylistBundle implements com.google.android.exoplayer2.upstream.Loader.Callback<com.google.android.exoplayer2.upstream.ParsingLoadable<com.google.android.exoplayer2.source.hls.playlist.HlsPlaylist>>, java.lang.Runnable {
        private long blacklistUntilMs;
        private long earliestNextLoadTimeMs;
        private long lastSnapshotChangeMs;
        private long lastSnapshotLoadMs;
        private boolean loadPending;
        private final com.google.android.exoplayer2.upstream.ParsingLoadable<com.google.android.exoplayer2.source.hls.playlist.HlsPlaylist> mediaPlaylistLoadable;
        private final com.google.android.exoplayer2.upstream.Loader mediaPlaylistLoader;
        private java.io.IOException playlistError;
        private com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist playlistSnapshot;
        private final android.net.Uri playlistUrl;
        final /* synthetic */ com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker this$0;

        public MediaPlaylistBundle(com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker r4, android.net.Uri r5) {
                r3 = this;
                r3.this$0 = r4
                r3.<init>()
                r3.playlistUrl = r5
                com.google.android.exoplayer2.upstream.Loader r0 = new com.google.android.exoplayer2.upstream.Loader
                java.lang.String r1 = "DefaultHlsPlaylistTracker:MediaPlaylist"
                r0.<init>(r1)
                r3.mediaPlaylistLoader = r0
                com.google.android.exoplayer2.upstream.ParsingLoadable r0 = new com.google.android.exoplayer2.upstream.ParsingLoadable
                com.google.android.exoplayer2.source.hls.HlsDataSourceFactory r1 = com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker.access$300(r4)
                r2 = 4
                com.google.android.exoplayer2.upstream.DataSource r1 = r1.createDataSource(r2)
                com.google.android.exoplayer2.upstream.ParsingLoadable$Parser r4 = com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker.access$400(r4)
                r0.<init>(r1, r5, r2, r4)
                r3.mediaPlaylistLoadable = r0
                return
        }

        public static /* synthetic */ void access$000(com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker.MediaPlaylistBundle r0, com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist r1, long r2) {
                r0.processLoadedPlaylist(r1, r2)
                return
        }

        public static /* synthetic */ long access$100(com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker.MediaPlaylistBundle r2) {
                long r0 = r2.blacklistUntilMs
                return r0
        }

        public static /* synthetic */ android.net.Uri access$200(com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker.MediaPlaylistBundle r0) {
                android.net.Uri r0 = r0.playlistUrl
                return r0
        }

        private boolean blacklistPlaylist(long r3) {
                r2 = this;
                long r0 = android.os.SystemClock.elapsedRealtime()
                long r0 = r0 + r3
                r2.blacklistUntilMs = r0
                android.net.Uri r3 = r2.playlistUrl
                com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker r4 = r2.this$0
                android.net.Uri r4 = com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker.access$1200(r4)
                boolean r3 = r3.equals(r4)
                if (r3 == 0) goto L1f
                com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker r2 = r2.this$0
                boolean r2 = com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker.access$1300(r2)
                if (r2 != 0) goto L1f
                r2 = 1
                return r2
            L1f:
                r2 = 0
                return r2
        }

        private void loadPlaylistImmediately() {
                r4 = this;
                com.google.android.exoplayer2.upstream.Loader r0 = r4.mediaPlaylistLoader
                com.google.android.exoplayer2.upstream.ParsingLoadable<com.google.android.exoplayer2.source.hls.playlist.HlsPlaylist> r1 = r4.mediaPlaylistLoadable
                com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker r2 = r4.this$0
                com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy r2 = com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker.access$700(r2)
                com.google.android.exoplayer2.upstream.ParsingLoadable<com.google.android.exoplayer2.source.hls.playlist.HlsPlaylist> r3 = r4.mediaPlaylistLoadable
                int r3 = r3.type
                int r2 = r2.getMinimumLoadableRetryCount(r3)
                long r0 = r0.startLoading(r1, r4, r2)
                com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker r2 = r4.this$0
                com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r2 = com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker.access$600(r2)
                com.google.android.exoplayer2.upstream.ParsingLoadable<com.google.android.exoplayer2.source.hls.playlist.HlsPlaylist> r4 = r4.mediaPlaylistLoadable
                com.google.android.exoplayer2.upstream.DataSpec r3 = r4.dataSpec
                int r4 = r4.type
                r2.loadStarted(r3, r4, r0)
                return
        }

        private void processLoadedPlaylist(com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist r13, long r14) {
                r12 = this;
                com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist r0 = r12.playlistSnapshot
                long r1 = android.os.SystemClock.elapsedRealtime()
                r12.lastSnapshotLoadMs = r1
                com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker r3 = r12.this$0
                com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist r3 = com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker.access$900(r3, r0, r13)
                r12.playlistSnapshot = r3
                if (r3 == r0) goto L1f
                r13 = 0
                r12.playlistError = r13
                r12.lastSnapshotChangeMs = r1
                com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker r13 = r12.this$0
                android.net.Uri r14 = r12.playlistUrl
                com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker.access$1000(r13, r14, r3)
                goto L88
            L1f:
                boolean r3 = r3.hasEndTag
                if (r3 != 0) goto L88
                long r3 = r13.mediaSequence
                java.util.List<com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist$Segment> r13 = r13.segments
                int r13 = r13.size()
                long r5 = (long) r13
                long r3 = r3 + r5
                com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist r13 = r12.playlistSnapshot
                long r5 = r13.mediaSequence
                int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                if (r3 >= 0) goto L4b
                com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker$PlaylistResetException r13 = new com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker$PlaylistResetException
                android.net.Uri r14 = r12.playlistUrl
                r13.<init>(r14)
                r12.playlistError = r13
                com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker r13 = r12.this$0
                android.net.Uri r14 = r12.playlistUrl
                com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker.access$800(r13, r14, r4)
                goto L88
            L4b:
                long r6 = r12.lastSnapshotChangeMs
                long r6 = r1 - r6
                double r6 = (double) r6
                long r8 = r13.targetDurationUs
                long r8 = com.google.android.exoplayer2.C.usToMs(r8)
                double r8 = (double) r8
                com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker r13 = r12.this$0
                double r10 = com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker.access$1100(r13)
                double r10 = r10 * r8
                int r13 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
                if (r13 <= 0) goto L88
                com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker$PlaylistStuckException r13 = new com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker$PlaylistStuckException
                android.net.Uri r3 = r12.playlistUrl
                r13.<init>(r3)
                r12.playlistError = r13
                com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker r13 = r12.this$0
                com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy r6 = com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker.access$700(r13)
                java.io.IOException r10 = r12.playlistError
                r11 = 1
                r7 = 4
                r8 = r14
                long r13 = r6.getBlacklistDurationMsFor(r7, r8, r10, r11)
                com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker r15 = r12.this$0
                android.net.Uri r3 = r12.playlistUrl
                com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker.access$800(r15, r3, r13)
                int r15 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
                if (r15 == 0) goto L88
                r12.blacklistPlaylist(r13)
            L88:
                com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist r13 = r12.playlistSnapshot
                if (r13 == r0) goto L8f
                long r13 = r13.targetDurationUs
                goto L94
            L8f:
                long r13 = r13.targetDurationUs
                r3 = 2
                long r13 = r13 / r3
            L94:
                long r13 = com.google.android.exoplayer2.C.usToMs(r13)
                long r13 = r13 + r1
                r12.earliestNextLoadTimeMs = r13
                android.net.Uri r13 = r12.playlistUrl
                com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker r14 = r12.this$0
                android.net.Uri r14 = com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker.access$1200(r14)
                boolean r13 = r13.equals(r14)
                if (r13 == 0) goto Lb2
                com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist r13 = r12.playlistSnapshot
                boolean r13 = r13.hasEndTag
                if (r13 != 0) goto Lb2
                r12.loadPlaylist()
            Lb2:
                return
        }

        public com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist getPlaylistSnapshot() {
                r0 = this;
                com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist r0 = r0.playlistSnapshot
                return r0
        }

        public boolean isSnapshotValid() {
                r10 = this;
                com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist r0 = r10.playlistSnapshot
                r1 = 0
                if (r0 != 0) goto L6
                return r1
            L6:
                long r2 = android.os.SystemClock.elapsedRealtime()
                com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist r0 = r10.playlistSnapshot
                long r4 = r0.durationUs
                long r4 = com.google.android.exoplayer2.C.usToMs(r4)
                r6 = 30000(0x7530, double:1.4822E-319)
                long r4 = java.lang.Math.max(r6, r4)
                com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist r0 = r10.playlistSnapshot
                boolean r6 = r0.hasEndTag
                r7 = 1
                if (r6 != 0) goto L2f
                int r0 = r0.playlistType
                r6 = 2
                if (r0 == r6) goto L2f
                if (r0 == r7) goto L2f
                long r8 = r10.lastSnapshotLoadMs
                long r8 = r8 + r4
                int r10 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
                if (r10 <= 0) goto L2e
                goto L2f
            L2e:
                return r1
            L2f:
                return r7
        }

        public void loadPlaylist() {
                r5 = this;
                r0 = 0
                r5.blacklistUntilMs = r0
                boolean r0 = r5.loadPending
                if (r0 != 0) goto L36
                com.google.android.exoplayer2.upstream.Loader r0 = r5.mediaPlaylistLoader
                boolean r0 = r0.isLoading()
                if (r0 != 0) goto L36
                com.google.android.exoplayer2.upstream.Loader r0 = r5.mediaPlaylistLoader
                boolean r0 = r0.hasFatalError()
                if (r0 == 0) goto L19
                goto L36
            L19:
                long r0 = android.os.SystemClock.elapsedRealtime()
                long r2 = r5.earliestNextLoadTimeMs
                int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r2 >= 0) goto L33
                r2 = 1
                r5.loadPending = r2
                com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker r2 = r5.this$0
                android.os.Handler r2 = com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker.access$500(r2)
                long r3 = r5.earliestNextLoadTimeMs
                long r3 = r3 - r0
                r2.postDelayed(r5, r3)
                return
            L33:
                r5.loadPlaylistImmediately()
            L36:
                return
        }

        public void maybeThrowPlaylistRefreshError() throws java.io.IOException {
                r1 = this;
                com.google.android.exoplayer2.upstream.Loader r0 = r1.mediaPlaylistLoader
                r0.maybeThrowError()
                java.io.IOException r1 = r1.playlistError
                if (r1 != 0) goto La
                return
            La:
                throw r1
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.Callback
        public /* bridge */ /* synthetic */ void onLoadCanceled(com.google.android.exoplayer2.upstream.Loader.Loadable r1, long r2, long r4, boolean r6) {
                r0 = this;
                com.google.android.exoplayer2.upstream.ParsingLoadable r1 = (com.google.android.exoplayer2.upstream.ParsingLoadable) r1
                r0.onLoadCanceled(r1, r2, r4, r6)
                return
        }

        public void onLoadCanceled(com.google.android.exoplayer2.upstream.ParsingLoadable<com.google.android.exoplayer2.source.hls.playlist.HlsPlaylist> r12, long r13, long r15, boolean r17) {
                r11 = this;
                com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker r11 = r11.this$0
                com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r0 = com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker.access$600(r11)
                com.google.android.exoplayer2.upstream.DataSpec r1 = r12.dataSpec
                android.net.Uri r2 = r12.getUri()
                java.util.Map r3 = r12.getResponseHeaders()
                r4 = 4
                long r9 = r12.bytesLoaded()
                r5 = r13
                r7 = r15
                r0.loadCanceled(r1, r2, r3, r4, r5, r7, r9)
                return
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.Callback
        public /* bridge */ /* synthetic */ void onLoadCompleted(com.google.android.exoplayer2.upstream.Loader.Loadable r1, long r2, long r4) {
                r0 = this;
                com.google.android.exoplayer2.upstream.ParsingLoadable r1 = (com.google.android.exoplayer2.upstream.ParsingLoadable) r1
                r0.onLoadCompleted(r1, r2, r4)
                return
        }

        public void onLoadCompleted(com.google.android.exoplayer2.upstream.ParsingLoadable<com.google.android.exoplayer2.source.hls.playlist.HlsPlaylist> r13, long r14, long r16) {
                r12 = this;
                java.lang.Object r0 = r13.getResult()
                com.google.android.exoplayer2.source.hls.playlist.HlsPlaylist r0 = (com.google.android.exoplayer2.source.hls.playlist.HlsPlaylist) r0
                boolean r1 = r0 instanceof com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist
                if (r1 == 0) goto L2b
                com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist r0 = (com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist) r0
                r8 = r16
                r12.processLoadedPlaylist(r0, r8)
                com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker r12 = r12.this$0
                com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r1 = com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker.access$600(r12)
                com.google.android.exoplayer2.upstream.DataSpec r2 = r13.dataSpec
                android.net.Uri r3 = r13.getUri()
                java.util.Map r4 = r13.getResponseHeaders()
                r5 = 4
                long r10 = r13.bytesLoaded()
                r6 = r14
                r1.loadCompleted(r2, r3, r4, r5, r6, r8, r10)
                return
            L2b:
                com.google.android.exoplayer2.ParserException r13 = new com.google.android.exoplayer2.ParserException
                java.lang.String r0 = "Loaded playlist has unexpected type."
                r13.<init>(r0)
                r12.playlistError = r13
                return
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.Callback
        public /* bridge */ /* synthetic */ com.google.android.exoplayer2.upstream.Loader.LoadErrorAction onLoadError(com.google.android.exoplayer2.upstream.Loader.Loadable r1, long r2, long r4, java.io.IOException r6, int r7) {
                r0 = this;
                com.google.android.exoplayer2.upstream.ParsingLoadable r1 = (com.google.android.exoplayer2.upstream.ParsingLoadable) r1
                com.google.android.exoplayer2.upstream.Loader$LoadErrorAction r0 = r0.onLoadError(r1, r2, r4, r6, r7)
                return r0
        }

        public com.google.android.exoplayer2.upstream.Loader.LoadErrorAction onLoadError(com.google.android.exoplayer2.upstream.ParsingLoadable<com.google.android.exoplayer2.source.hls.playlist.HlsPlaylist> r18, long r19, long r21, java.io.IOException r23, int r24) {
                r17 = this;
                r0 = r17
                r1 = r18
                com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker r2 = r0.this$0
                com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy r3 = com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker.access$700(r2)
                int r4 = r1.type
                r5 = r21
                r7 = r23
                r8 = r24
                long r2 = r3.getBlacklistDurationMsFor(r4, r5, r7, r8)
                r10 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                int r4 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
                r12 = 0
                r13 = 1
                if (r4 == 0) goto L23
                r4 = r13
                goto L24
            L23:
                r4 = r12
            L24:
                com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker r5 = r0.this$0
                android.net.Uri r6 = r0.playlistUrl
                boolean r5 = com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker.access$800(r5, r6, r2)
                if (r5 != 0) goto L33
                if (r4 != 0) goto L31
                goto L33
            L31:
                r5 = r12
                goto L34
            L33:
                r5 = r13
            L34:
                if (r4 == 0) goto L3b
                boolean r2 = r0.blacklistPlaylist(r2)
                r5 = r5 | r2
            L3b:
                if (r5 == 0) goto L5b
                com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker r2 = r0.this$0
                com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy r4 = com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker.access$700(r2)
                int r5 = r1.type
                r6 = r21
                r8 = r23
                r9 = r24
                long r2 = r4.getRetryDelayMsFor(r5, r6, r8, r9)
                int r4 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
                if (r4 == 0) goto L58
                com.google.android.exoplayer2.upstream.Loader$LoadErrorAction r2 = com.google.android.exoplayer2.upstream.Loader.createRetryAction(r12, r2)
                goto L5d
            L58:
                com.google.android.exoplayer2.upstream.Loader$LoadErrorAction r2 = com.google.android.exoplayer2.upstream.Loader.DONT_RETRY_FATAL
                goto L5d
            L5b:
                com.google.android.exoplayer2.upstream.Loader$LoadErrorAction r2 = com.google.android.exoplayer2.upstream.Loader.DONT_RETRY
            L5d:
                com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker r0 = r0.this$0
                com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r4 = com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker.access$600(r0)
                com.google.android.exoplayer2.upstream.DataSpec r5 = r1.dataSpec
                android.net.Uri r6 = r1.getUri()
                java.util.Map r7 = r1.getResponseHeaders()
                long r0 = r1.bytesLoaded()
                boolean r3 = r2.isRetry()
                r16 = r3 ^ 1
                r8 = 4
                r9 = r19
                r11 = r21
                r15 = r23
                r13 = r0
                r4.loadError(r5, r6, r7, r8, r9, r11, r13, r15, r16)
                return r2
        }

        public void release() {
                r0 = this;
                com.google.android.exoplayer2.upstream.Loader r0 = r0.mediaPlaylistLoader
                r0.release()
                return
        }

        @Override // java.lang.Runnable
        public void run() {
                r1 = this;
                r0 = 0
                r1.loadPending = r0
                r1.loadPlaylistImmediately()
                return
        }
    }

    static {
            com.google.android.exoplayer2.source.hls.playlist.a r0 = new com.google.android.exoplayer2.source.hls.playlist.a
            r0.<init>()
            com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker.FACTORY = r0
            return
    }

    public DefaultHlsPlaylistTracker(com.google.android.exoplayer2.source.hls.HlsDataSourceFactory r7, com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy r8, com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParserFactory r9) {
            r6 = this;
            r4 = 4615063718147915776(0x400c000000000000, double:3.5)
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r0.<init>(r1, r2, r3, r4)
            return
    }

    public DefaultHlsPlaylistTracker(com.google.android.exoplayer2.source.hls.HlsDataSourceFactory r1, com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy r2, com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParserFactory r3, double r4) {
            r0 = this;
            r0.<init>()
            r0.dataSourceFactory = r1
            r0.playlistParserFactory = r3
            r0.loadErrorHandlingPolicy = r2
            r0.playlistStuckTargetDurationCoefficient = r4
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.listeners = r1
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r0.playlistBundles = r1
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r0.initialStartTimeUs = r1
            return
    }

    public static /* synthetic */ void access$1000(com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker r0, android.net.Uri r1, com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist r2) {
            r0.onPlaylistUpdated(r1, r2)
            return
    }

    public static /* synthetic */ double access$1100(com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker r2) {
            double r0 = r2.playlistStuckTargetDurationCoefficient
            return r0
    }

    public static /* synthetic */ android.net.Uri access$1200(com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker r0) {
            android.net.Uri r0 = r0.primaryMediaPlaylistUrl
            return r0
    }

    public static /* synthetic */ boolean access$1300(com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker r0) {
            boolean r0 = r0.maybeSelectNewPrimaryUrl()
            return r0
    }

    public static /* synthetic */ com.google.android.exoplayer2.source.hls.HlsDataSourceFactory access$300(com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker r0) {
            com.google.android.exoplayer2.source.hls.HlsDataSourceFactory r0 = r0.dataSourceFactory
            return r0
    }

    public static /* synthetic */ com.google.android.exoplayer2.upstream.ParsingLoadable.Parser access$400(com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker r0) {
            com.google.android.exoplayer2.upstream.ParsingLoadable$Parser<com.google.android.exoplayer2.source.hls.playlist.HlsPlaylist> r0 = r0.mediaPlaylistParser
            return r0
    }

    public static /* synthetic */ android.os.Handler access$500(com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker r0) {
            android.os.Handler r0 = r0.playlistRefreshHandler
            return r0
    }

    public static /* synthetic */ com.google.android.exoplayer2.source.MediaSourceEventListener.EventDispatcher access$600(com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker r0) {
            com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r0 = r0.eventDispatcher
            return r0
    }

    public static /* synthetic */ com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy access$700(com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker r0) {
            com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy r0 = r0.loadErrorHandlingPolicy
            return r0
    }

    public static /* synthetic */ boolean access$800(com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker r0, android.net.Uri r1, long r2) {
            boolean r0 = r0.notifyPlaylistError(r1, r2)
            return r0
    }

    public static /* synthetic */ com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist access$900(com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker r0, com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist r1, com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist r2) {
            com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist r0 = r0.getLatestPlaylistSnapshot(r1, r2)
            return r0
    }

    private void createBundles(java.util.List<android.net.Uri> r6) {
            r5 = this;
            int r0 = r6.size()
            r1 = 0
        L5:
            if (r1 >= r0) goto L1a
            java.lang.Object r2 = r6.get(r1)
            android.net.Uri r2 = (android.net.Uri) r2
            com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker$MediaPlaylistBundle r3 = new com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker$MediaPlaylistBundle
            r3.<init>(r5, r2)
            java.util.HashMap<android.net.Uri, com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker$MediaPlaylistBundle> r4 = r5.playlistBundles
            r4.put(r2, r3)
            int r1 = r1 + 1
            goto L5
        L1a:
            return
    }

    private static com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist.Segment getFirstOldOverlappingSegment(com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist r4, com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist r5) {
            long r0 = r5.mediaSequence
            long r2 = r4.mediaSequence
            long r0 = r0 - r2
            int r5 = (int) r0
            java.util.List<com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist$Segment> r4 = r4.segments
            int r0 = r4.size()
            if (r5 >= r0) goto L15
            java.lang.Object r4 = r4.get(r5)
            com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist$Segment r4 = (com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist.Segment) r4
            return r4
        L15:
            r4 = 0
            return r4
    }

    private com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist getLatestPlaylistSnapshot(com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist r3, com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist r4) {
            r2 = this;
            boolean r0 = r4.isNewerThan(r3)
            if (r0 != 0) goto L10
            boolean r2 = r4.hasEndTag
            if (r2 == 0) goto Lf
            com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist r2 = r3.copyWithEndTag()
            return r2
        Lf:
            return r3
        L10:
            long r0 = r2.getLoadedPlaylistStartTimeUs(r3, r4)
            int r2 = r2.getLoadedPlaylistDiscontinuitySequence(r3, r4)
            com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist r2 = r4.copyWith(r0, r2)
            return r2
    }

    private int getLoadedPlaylistDiscontinuitySequence(com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist r3, com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist r4) {
            r2 = this;
            boolean r0 = r4.hasDiscontinuitySequence
            if (r0 == 0) goto L7
            int r2 = r4.discontinuitySequence
            return r2
        L7:
            com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist r2 = r2.primaryMediaPlaylistSnapshot
            r0 = 0
            if (r2 == 0) goto Lf
            int r2 = r2.discontinuitySequence
            goto L10
        Lf:
            r2 = r0
        L10:
            if (r3 != 0) goto L13
            goto L29
        L13:
            com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist$Segment r1 = getFirstOldOverlappingSegment(r3, r4)
            if (r1 == 0) goto L29
            int r2 = r3.discontinuitySequence
            int r3 = r1.relativeDiscontinuitySequence
            int r2 = r2 + r3
            java.util.List<com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist$Segment> r3 = r4.segments
            java.lang.Object r3 = r3.get(r0)
            com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist$Segment r3 = (com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist.Segment) r3
            int r3 = r3.relativeDiscontinuitySequence
            int r2 = r2 - r3
        L29:
            return r2
    }

    private long getLoadedPlaylistStartTimeUs(com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist r9, com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist r10) {
            r8 = this;
            boolean r0 = r10.hasProgramDateTime
            if (r0 == 0) goto L7
            long r8 = r10.startTimeUs
            return r8
        L7:
            com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist r8 = r8.primaryMediaPlaylistSnapshot
            if (r8 == 0) goto Le
            long r0 = r8.startTimeUs
            goto L10
        Le:
            r0 = 0
        L10:
            if (r9 != 0) goto L13
            goto L34
        L13:
            java.util.List<com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist$Segment> r8 = r9.segments
            int r8 = r8.size()
            com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist$Segment r2 = getFirstOldOverlappingSegment(r9, r10)
            if (r2 == 0) goto L25
            long r8 = r9.startTimeUs
            long r0 = r2.relativeStartTimeUs
            long r8 = r8 + r0
            return r8
        L25:
            long r2 = (long) r8
            long r4 = r10.mediaSequence
            long r6 = r9.mediaSequence
            long r4 = r4 - r6
            int r8 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r8 != 0) goto L34
            long r8 = r9.getEndTimeUs()
            return r8
        L34:
            return r0
    }

    private boolean isVariantUrl(android.net.Uri r4) {
            r3 = this;
            com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist r3 = r3.masterPlaylist
            java.util.List<com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist$Variant> r3 = r3.variants
            r0 = 0
            r1 = r0
        L6:
            int r2 = r3.size()
            if (r1 >= r2) goto L1f
            java.lang.Object r2 = r3.get(r1)
            com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist$Variant r2 = (com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist.Variant) r2
            android.net.Uri r2 = r2.url
            boolean r2 = r4.equals(r2)
            if (r2 == 0) goto L1c
            r3 = 1
            return r3
        L1c:
            int r1 = r1 + 1
            goto L6
        L1f:
            return r0
    }

    private boolean maybeSelectNewPrimaryUrl() {
            r9 = this;
            com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist r0 = r9.masterPlaylist
            java.util.List<com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist$Variant> r0 = r0.variants
            int r1 = r0.size()
            long r2 = android.os.SystemClock.elapsedRealtime()
            r4 = 0
            r5 = r4
        Le:
            if (r5 >= r1) goto L36
            java.util.HashMap<android.net.Uri, com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker$MediaPlaylistBundle> r6 = r9.playlistBundles
            java.lang.Object r7 = r0.get(r5)
            com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist$Variant r7 = (com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist.Variant) r7
            android.net.Uri r7 = r7.url
            java.lang.Object r6 = r6.get(r7)
            com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker$MediaPlaylistBundle r6 = (com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker.MediaPlaylistBundle) r6
            long r7 = com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker.MediaPlaylistBundle.access$100(r6)
            int r7 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r7 <= 0) goto L33
            android.net.Uri r0 = com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker.MediaPlaylistBundle.access$200(r6)
            r9.primaryMediaPlaylistUrl = r0
            r6.loadPlaylist()
            r9 = 1
            return r9
        L33:
            int r5 = r5 + 1
            goto Le
        L36:
            return r4
    }

    private void maybeSetPrimaryUrl(android.net.Uri r2) {
            r1 = this;
            android.net.Uri r0 = r1.primaryMediaPlaylistUrl
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L24
            boolean r0 = r1.isVariantUrl(r2)
            if (r0 == 0) goto L24
            com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist r0 = r1.primaryMediaPlaylistSnapshot
            if (r0 == 0) goto L17
            boolean r0 = r0.hasEndTag
            if (r0 == 0) goto L17
            goto L24
        L17:
            r1.primaryMediaPlaylistUrl = r2
            java.util.HashMap<android.net.Uri, com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker$MediaPlaylistBundle> r1 = r1.playlistBundles
            java.lang.Object r1 = r1.get(r2)
            com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker$MediaPlaylistBundle r1 = (com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker.MediaPlaylistBundle) r1
            r1.loadPlaylist()
        L24:
            return
    }

    private boolean notifyPlaylistError(android.net.Uri r5, long r6) {
            r4 = this;
            java.util.List<com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker$PlaylistEventListener> r0 = r4.listeners
            int r0 = r0.size()
            r1 = 0
            r2 = r1
        L8:
            if (r1 >= r0) goto L1c
            java.util.List<com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker$PlaylistEventListener> r3 = r4.listeners
            java.lang.Object r3 = r3.get(r1)
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker$PlaylistEventListener r3 = (com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.PlaylistEventListener) r3
            boolean r3 = r3.onPlaylistError(r5, r6)
            r3 = r3 ^ 1
            r2 = r2 | r3
            int r1 = r1 + 1
            goto L8
        L1c:
            return r2
    }

    private void onPlaylistUpdated(android.net.Uri r3, com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist r4) {
            r2 = this;
            android.net.Uri r0 = r2.primaryMediaPlaylistUrl
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L1d
            com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist r3 = r2.primaryMediaPlaylistSnapshot
            if (r3 != 0) goto L16
            boolean r3 = r4.hasEndTag
            r3 = r3 ^ 1
            r2.isLive = r3
            long r0 = r4.startTimeUs
            r2.initialStartTimeUs = r0
        L16:
            r2.primaryMediaPlaylistSnapshot = r4
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker$PrimaryPlaylistListener r3 = r2.primaryPlaylistListener
            r3.onPrimaryPlaylistRefreshed(r4)
        L1d:
            java.util.List<com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker$PlaylistEventListener> r3 = r2.listeners
            int r3 = r3.size()
            r4 = 0
        L24:
            if (r4 >= r3) goto L34
            java.util.List<com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker$PlaylistEventListener> r0 = r2.listeners
            java.lang.Object r0 = r0.get(r4)
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker$PlaylistEventListener r0 = (com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.PlaylistEventListener) r0
            r0.onPlaylistChanged()
            int r4 = r4 + 1
            goto L24
        L34:
            return
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public void addListener(com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.PlaylistEventListener r1) {
            r0 = this;
            java.util.List<com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker$PlaylistEventListener> r0 = r0.listeners
            r0.add(r1)
            return
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public long getInitialStartTimeUs() {
            r2 = this;
            long r0 = r2.initialStartTimeUs
            return r0
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist getMasterPlaylist() {
            r0 = this;
            com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist r0 = r0.masterPlaylist
            return r0
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist getPlaylistSnapshot(android.net.Uri r2, boolean r3) {
            r1 = this;
            java.util.HashMap<android.net.Uri, com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker$MediaPlaylistBundle> r0 = r1.playlistBundles
            java.lang.Object r0 = r0.get(r2)
            com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker$MediaPlaylistBundle r0 = (com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker.MediaPlaylistBundle) r0
            com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist r0 = r0.getPlaylistSnapshot()
            if (r0 == 0) goto L13
            if (r3 == 0) goto L13
            r1.maybeSetPrimaryUrl(r2)
        L13:
            return r0
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public boolean isLive() {
            r0 = this;
            boolean r0 = r0.isLive
            return r0
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public boolean isSnapshotValid(android.net.Uri r6) {
            r5 = this;
            java.util.HashMap<android.net.Uri, com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker$MediaPlaylistBundle> r0 = r5.playlistBundles     // Catch: java.lang.Exception -> Ld
            java.lang.Object r0 = r0.get(r6)     // Catch: java.lang.Exception -> Ld
            com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker$MediaPlaylistBundle r0 = (com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker.MediaPlaylistBundle) r0     // Catch: java.lang.Exception -> Ld
            boolean r5 = r0.isSnapshotValid()     // Catch: java.lang.Exception -> Ld
            return r5
        Ld:
            r0 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Requested url: "
            r1.<init>(r2)
            java.lang.String r2 = "null"
            if (r6 != 0) goto L1a
            r6 = r2
        L1a:
            r1.append(r6)
            java.lang.String r6 = " Dump of playlistBundles: "
            r1.append(r6)
            java.lang.String r6 = r1.toString()
            java.util.HashMap<android.net.Uri, com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker$MediaPlaylistBundle> r1 = r5.playlistBundles
            if (r1 == 0) goto L65
            java.util.Set r1 = r1.keySet()
            java.util.Iterator r1 = r1.iterator()
        L32:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L65
            java.lang.Object r3 = r1.next()
            android.net.Uri r3 = (android.net.Uri) r3
            java.util.HashMap<android.net.Uri, com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker$MediaPlaylistBundle> r4 = r5.playlistBundles
            java.lang.Object r4 = r4.get(r3)
            com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker$MediaPlaylistBundle r4 = (com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker.MediaPlaylistBundle) r4
            java.lang.StringBuilder r6 = G3.f.c(r6)
            java.lang.String r3 = r3.toString()
            r6.append(r3)
            java.lang.String r3 = " -> "
            r6.append(r3)
            if (r4 != 0) goto L5a
            r3 = r2
            goto L5e
        L5a:
            java.lang.String r3 = r4.toString()
        L5e:
            java.lang.String r4 = ", "
            java.lang.String r6 = J3.B.a(r6, r3, r4)
            goto L32
        L65:
            java.lang.RuntimeException r5 = new java.lang.RuntimeException
            r5.<init>(r6, r0)
            throw r5
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public void maybeThrowPlaylistRefreshError(android.net.Uri r1) throws java.io.IOException {
            r0 = this;
            java.util.HashMap<android.net.Uri, com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker$MediaPlaylistBundle> r0 = r0.playlistBundles
            java.lang.Object r0 = r0.get(r1)
            com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker$MediaPlaylistBundle r0 = (com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker.MediaPlaylistBundle) r0
            r0.maybeThrowPlaylistRefreshError()
            return
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public void maybeThrowPrimaryPlaylistRefreshError() throws java.io.IOException {
            r1 = this;
            com.google.android.exoplayer2.upstream.Loader r0 = r1.initialPlaylistLoader
            if (r0 == 0) goto L7
            r0.maybeThrowError()
        L7:
            android.net.Uri r0 = r1.primaryMediaPlaylistUrl
            if (r0 == 0) goto Le
            r1.maybeThrowPlaylistRefreshError(r0)
        Le:
            return
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Callback
    public /* bridge */ /* synthetic */ void onLoadCanceled(com.google.android.exoplayer2.upstream.Loader.Loadable r1, long r2, long r4, boolean r6) {
            r0 = this;
            com.google.android.exoplayer2.upstream.ParsingLoadable r1 = (com.google.android.exoplayer2.upstream.ParsingLoadable) r1
            r0.onLoadCanceled(r1, r2, r4, r6)
            return
    }

    public void onLoadCanceled(com.google.android.exoplayer2.upstream.ParsingLoadable<com.google.android.exoplayer2.source.hls.playlist.HlsPlaylist> r12, long r13, long r15, boolean r17) {
            r11 = this;
            com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r0 = r11.eventDispatcher
            com.google.android.exoplayer2.upstream.DataSpec r1 = r12.dataSpec
            android.net.Uri r2 = r12.getUri()
            java.util.Map r3 = r12.getResponseHeaders()
            r4 = 4
            long r9 = r12.bytesLoaded()
            r5 = r13
            r7 = r15
            r0.loadCanceled(r1, r2, r3, r4, r5, r7, r9)
            return
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Callback
    public /* bridge */ /* synthetic */ void onLoadCompleted(com.google.android.exoplayer2.upstream.Loader.Loadable r1, long r2, long r4) {
            r0 = this;
            com.google.android.exoplayer2.upstream.ParsingLoadable r1 = (com.google.android.exoplayer2.upstream.ParsingLoadable) r1
            r0.onLoadCompleted(r1, r2, r4)
            return
    }

    public void onLoadCompleted(com.google.android.exoplayer2.upstream.ParsingLoadable<com.google.android.exoplayer2.source.hls.playlist.HlsPlaylist> r15, long r16, long r18) {
            r14 = this;
            java.lang.Object r0 = r15.getResult()
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylist r0 = (com.google.android.exoplayer2.source.hls.playlist.HlsPlaylist) r0
            boolean r1 = r0 instanceof com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist
            if (r1 == 0) goto L11
            java.lang.String r2 = r0.baseUri
            com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist r2 = com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist.createSingleVariantMasterPlaylist(r2)
            goto L14
        L11:
            r2 = r0
            com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist r2 = (com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist) r2
        L14:
            r14.masterPlaylist = r2
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParserFactory r3 = r14.playlistParserFactory
            com.google.android.exoplayer2.upstream.ParsingLoadable$Parser r3 = r3.createPlaylistParser(r2)
            r14.mediaPlaylistParser = r3
            java.util.List<com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist$Variant> r3 = r2.variants
            r4 = 0
            java.lang.Object r3 = r3.get(r4)
            com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist$Variant r3 = (com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist.Variant) r3
            android.net.Uri r3 = r3.url
            r14.primaryMediaPlaylistUrl = r3
            java.util.List<android.net.Uri> r2 = r2.mediaPlaylistUrls
            r14.createBundles(r2)
            java.util.HashMap<android.net.Uri, com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker$MediaPlaylistBundle> r2 = r14.playlistBundles
            android.net.Uri r3 = r14.primaryMediaPlaylistUrl
            java.lang.Object r2 = r2.get(r3)
            com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker$MediaPlaylistBundle r2 = (com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker.MediaPlaylistBundle) r2
            if (r1 == 0) goto L44
            com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist r0 = (com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist) r0
            r10 = r18
            com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker.MediaPlaylistBundle.access$000(r2, r0, r10)
            goto L49
        L44:
            r10 = r18
            r2.loadPlaylist()
        L49:
            com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r3 = r14.eventDispatcher
            com.google.android.exoplayer2.upstream.DataSpec r4 = r15.dataSpec
            android.net.Uri r5 = r15.getUri()
            java.util.Map r6 = r15.getResponseHeaders()
            r7 = 4
            long r12 = r15.bytesLoaded()
            r8 = r16
            r3.loadCompleted(r4, r5, r6, r7, r8, r10, r12)
            return
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Callback
    public /* bridge */ /* synthetic */ com.google.android.exoplayer2.upstream.Loader.LoadErrorAction onLoadError(com.google.android.exoplayer2.upstream.Loader.Loadable r1, long r2, long r4, java.io.IOException r6, int r7) {
            r0 = this;
            com.google.android.exoplayer2.upstream.ParsingLoadable r1 = (com.google.android.exoplayer2.upstream.ParsingLoadable) r1
            com.google.android.exoplayer2.upstream.Loader$LoadErrorAction r0 = r0.onLoadError(r1, r2, r4, r6, r7)
            return r0
    }

    public com.google.android.exoplayer2.upstream.Loader.LoadErrorAction onLoadError(com.google.android.exoplayer2.upstream.ParsingLoadable<com.google.android.exoplayer2.source.hls.playlist.HlsPlaylist> r18, long r19, long r21, java.io.IOException r23, int r24) {
            r17 = this;
            r0 = r17
            r1 = r18
            com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy r2 = r0.loadErrorHandlingPolicy
            int r3 = r1.type
            r4 = r21
            r6 = r23
            r7 = r24
            long r2 = r2.getRetryDelayMsFor(r3, r4, r6, r7)
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r5 = 0
            if (r4 != 0) goto L20
            r4 = 1
            r16 = r4
            goto L22
        L20:
            r16 = r5
        L22:
            com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r4 = r0.eventDispatcher
            r0 = r5
            com.google.android.exoplayer2.upstream.DataSpec r5 = r1.dataSpec
            android.net.Uri r6 = r1.getUri()
            java.util.Map r7 = r1.getResponseHeaders()
            r8 = 4
            long r13 = r1.bytesLoaded()
            r9 = r19
            r11 = r21
            r15 = r23
            r4.loadError(r5, r6, r7, r8, r9, r11, r13, r15, r16)
            if (r16 == 0) goto L42
            com.google.android.exoplayer2.upstream.Loader$LoadErrorAction r0 = com.google.android.exoplayer2.upstream.Loader.DONT_RETRY_FATAL
            return r0
        L42:
            com.google.android.exoplayer2.upstream.Loader$LoadErrorAction r0 = com.google.android.exoplayer2.upstream.Loader.createRetryAction(r0, r2)
            return r0
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public void refreshPlaylist(android.net.Uri r1) {
            r0 = this;
            java.util.HashMap<android.net.Uri, com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker$MediaPlaylistBundle> r0 = r0.playlistBundles
            java.lang.Object r0 = r0.get(r1)
            com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker$MediaPlaylistBundle r0 = (com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker.MediaPlaylistBundle) r0
            r0.loadPlaylist()
            return
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public void removeListener(com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.PlaylistEventListener r1) {
            r0 = this;
            java.util.List<com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker$PlaylistEventListener> r0 = r0.listeners
            r0.remove(r1)
            return
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public void start(android.net.Uri r4, com.google.android.exoplayer2.source.MediaSourceEventListener.EventDispatcher r5, com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.PrimaryPlaylistListener r6) {
            r3 = this;
            android.os.Handler r0 = new android.os.Handler
            r0.<init>()
            r3.playlistRefreshHandler = r0
            r3.eventDispatcher = r5
            r3.primaryPlaylistListener = r6
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParserFactory r6 = r3.playlistParserFactory
            com.google.android.exoplayer2.upstream.ParsingLoadable$Parser r6 = r6.createPlaylistParser()
            boolean r0 = r6 instanceof com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser
            if (r0 == 0) goto L20
            com.google.android.exoplayer2.source.hls.HlsDataSourceFactory r0 = r3.dataSourceFactory
            java.lang.String r0 = r0.getDedicateDownloadedPlaylist()
            if (r0 == 0) goto L20
            r6.setDedicateDownloadedPlaylist(r0)
        L20:
            com.google.android.exoplayer2.upstream.ParsingLoadable r0 = new com.google.android.exoplayer2.upstream.ParsingLoadable
            com.google.android.exoplayer2.source.hls.HlsDataSourceFactory r1 = r3.dataSourceFactory
            r2 = 4
            com.google.android.exoplayer2.upstream.DataSource r1 = r1.createDataSource(r2)
            r0.<init>(r1, r4, r2, r6)
            com.google.android.exoplayer2.upstream.Loader r4 = r3.initialPlaylistLoader
            if (r4 != 0) goto L32
            r4 = 1
            goto L33
        L32:
            r4 = 0
        L33:
            com.google.android.exoplayer2.util.Assertions.checkState(r4)
            com.google.android.exoplayer2.upstream.Loader r4 = new com.google.android.exoplayer2.upstream.Loader
            java.lang.String r6 = "DefaultHlsPlaylistTracker:MasterPlaylist"
            r4.<init>(r6)
            r3.initialPlaylistLoader = r4
            com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy r6 = r3.loadErrorHandlingPolicy
            int r1 = r0.type
            int r6 = r6.getMinimumLoadableRetryCount(r1)
            long r3 = r4.startLoading(r0, r3, r6)
            com.google.android.exoplayer2.upstream.DataSpec r6 = r0.dataSpec
            int r0 = r0.type
            r5.loadStarted(r6, r0, r3)
            return
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public void stop() {
            r3 = this;
            r0 = 0
            r3.primaryMediaPlaylistUrl = r0
            r3.primaryMediaPlaylistSnapshot = r0
            r3.masterPlaylist = r0
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r3.initialStartTimeUs = r1
            com.google.android.exoplayer2.upstream.Loader r1 = r3.initialPlaylistLoader
            r1.release()
            r3.initialPlaylistLoader = r0
            java.util.HashMap<android.net.Uri, com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker$MediaPlaylistBundle> r1 = r3.playlistBundles
            java.util.Collection r1 = r1.values()
            java.util.Iterator r1 = r1.iterator()
        L1f:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L2f
            java.lang.Object r2 = r1.next()
            com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker$MediaPlaylistBundle r2 = (com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker.MediaPlaylistBundle) r2
            r2.release()
            goto L1f
        L2f:
            android.os.Handler r1 = r3.playlistRefreshHandler
            r1.removeCallbacksAndMessages(r0)
            r3.playlistRefreshHandler = r0
            java.util.HashMap<android.net.Uri, com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker$MediaPlaylistBundle> r3 = r3.playlistBundles
            r3.clear()
            return
    }
}
