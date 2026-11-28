package com.google.android.exoplayer2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class ExoPlayerImpl extends com.google.android.exoplayer2.BasePlayer implements com.google.android.exoplayer2.ExoPlayer {
    private static final java.lang.String TAG = "ExoPlayerImpl";
    final com.google.android.exoplayer2.trackselection.TrackSelectorResult emptyTrackSelectorResult;
    private final android.os.Handler eventHandler;
    private boolean foregroundMode;
    private boolean hasPendingPrepare;
    private boolean hasPendingSeek;
    private final com.google.android.exoplayer2.ExoPlayerImplInternal internalPlayer;
    private final android.os.Handler internalPlayerHandler;
    private final java.util.concurrent.CopyOnWriteArrayList<com.google.android.exoplayer2.BasePlayer.ListenerHolder> listeners;
    private int maskingPeriodIndex;
    private int maskingWindowIndex;
    private long maskingWindowPositionMs;
    private com.google.android.exoplayer2.source.MediaSource mediaSource;
    private final java.util.ArrayDeque<java.lang.Runnable> pendingListenerNotifications;
    private int pendingOperationAcks;
    private int pendingSetPlaybackParametersAcks;
    private final com.google.android.exoplayer2.Timeline.Period period;
    private boolean playWhenReady;
    private com.google.android.exoplayer2.PlaybackInfo playbackInfo;
    private com.google.android.exoplayer2.PlaybackParameters playbackParameters;
    private int playbackSuppressionReason;
    private final com.google.android.exoplayer2.Renderer[] renderers;
    private int repeatMode;
    private com.google.android.exoplayer2.SeekParameters seekParameters;
    private boolean shuffleModeEnabled;
    private final com.google.android.exoplayer2.trackselection.TrackSelector trackSelector;


    /* JADX INFO: compiled from: MusicApp */
    public static final class PlaybackInfoUpdate implements java.lang.Runnable {
        private final boolean isLoadingChanged;
        private final boolean isPlayingChanged;
        private final java.util.concurrent.CopyOnWriteArrayList<com.google.android.exoplayer2.BasePlayer.ListenerHolder> listenerSnapshot;
        private final boolean playWhenReady;
        private final boolean playbackErrorChanged;
        private final com.google.android.exoplayer2.PlaybackInfo playbackInfo;
        private final boolean playbackStateChanged;
        private final boolean positionDiscontinuity;
        private final int positionDiscontinuityReason;
        private final boolean seekProcessed;
        private final int timelineChangeReason;
        private final boolean timelineChanged;
        private final com.google.android.exoplayer2.trackselection.TrackSelector trackSelector;
        private final boolean trackSelectorResultChanged;

        public PlaybackInfoUpdate(com.google.android.exoplayer2.PlaybackInfo r2, com.google.android.exoplayer2.PlaybackInfo r3, java.util.concurrent.CopyOnWriteArrayList<com.google.android.exoplayer2.BasePlayer.ListenerHolder> r4, com.google.android.exoplayer2.trackselection.TrackSelector r5, boolean r6, int r7, int r8, boolean r9, boolean r10, boolean r11) {
                r1 = this;
                r1.<init>()
                r1.playbackInfo = r2
                java.util.concurrent.CopyOnWriteArrayList r0 = new java.util.concurrent.CopyOnWriteArrayList
                r0.<init>(r4)
                r1.listenerSnapshot = r0
                r1.trackSelector = r5
                r1.positionDiscontinuity = r6
                r1.positionDiscontinuityReason = r7
                r1.timelineChangeReason = r8
                r1.seekProcessed = r9
                r1.playWhenReady = r10
                r1.isPlayingChanged = r11
                int r4 = r3.playbackState
                int r5 = r2.playbackState
                r6 = 0
                r7 = 1
                if (r4 == r5) goto L24
                r4 = r7
                goto L25
            L24:
                r4 = r6
            L25:
                r1.playbackStateChanged = r4
                com.google.android.exoplayer2.ExoPlaybackException r4 = r3.playbackError
                com.google.android.exoplayer2.ExoPlaybackException r5 = r2.playbackError
                if (r4 == r5) goto L31
                if (r5 == 0) goto L31
                r4 = r7
                goto L32
            L31:
                r4 = r6
            L32:
                r1.playbackErrorChanged = r4
                com.google.android.exoplayer2.Timeline r4 = r3.timeline
                com.google.android.exoplayer2.Timeline r5 = r2.timeline
                if (r4 == r5) goto L3c
                r4 = r7
                goto L3d
            L3c:
                r4 = r6
            L3d:
                r1.timelineChanged = r4
                boolean r4 = r3.isLoading
                boolean r5 = r2.isLoading
                if (r4 == r5) goto L47
                r4 = r7
                goto L48
            L47:
                r4 = r6
            L48:
                r1.isLoadingChanged = r4
                com.google.android.exoplayer2.trackselection.TrackSelectorResult r3 = r3.trackSelectorResult
                com.google.android.exoplayer2.trackselection.TrackSelectorResult r2 = r2.trackSelectorResult
                if (r3 == r2) goto L51
                r6 = r7
            L51:
                r1.trackSelectorResultChanged = r6
                return
        }

        public static /* synthetic */ void a(com.google.android.exoplayer2.ExoPlayerImpl.PlaybackInfoUpdate r0, com.google.android.exoplayer2.Player.EventListener r1) {
                r0.lambda$run$5(r1)
                return
        }

        public static /* synthetic */ void b(com.google.android.exoplayer2.ExoPlayerImpl.PlaybackInfoUpdate r0, com.google.android.exoplayer2.Player.EventListener r1) {
                r0.lambda$run$1(r1)
                return
        }

        public static /* synthetic */ void c(com.google.android.exoplayer2.ExoPlayerImpl.PlaybackInfoUpdate r0, com.google.android.exoplayer2.Player.EventListener r1) {
                r0.lambda$run$4(r1)
                return
        }

        public static /* synthetic */ void d(com.google.android.exoplayer2.ExoPlayerImpl.PlaybackInfoUpdate r0, com.google.android.exoplayer2.Player.EventListener r1) {
                r0.lambda$run$0(r1)
                return
        }

        public static /* synthetic */ void e(com.google.android.exoplayer2.ExoPlayerImpl.PlaybackInfoUpdate r0, com.google.android.exoplayer2.Player.EventListener r1) {
                r0.lambda$run$2(r1)
                return
        }

        public static /* synthetic */ void f(com.google.android.exoplayer2.ExoPlayerImpl.PlaybackInfoUpdate r0, com.google.android.exoplayer2.Player.EventListener r1) {
                r0.lambda$run$6(r1)
                return
        }

        public static /* synthetic */ void g(com.google.android.exoplayer2.ExoPlayerImpl.PlaybackInfoUpdate r0, com.google.android.exoplayer2.Player.EventListener r1) {
                r0.lambda$run$3(r1)
                return
        }

        private /* synthetic */ void lambda$run$0(com.google.android.exoplayer2.Player.EventListener r2) {
                r1 = this;
                com.google.android.exoplayer2.PlaybackInfo r0 = r1.playbackInfo
                com.google.android.exoplayer2.Timeline r0 = r0.timeline
                int r1 = r1.timelineChangeReason
                r2.onTimelineChanged(r0, r1)
                return
        }

        private /* synthetic */ void lambda$run$1(com.google.android.exoplayer2.Player.EventListener r1) {
                r0 = this;
                int r0 = r0.positionDiscontinuityReason
                r1.onPositionDiscontinuity(r0)
                return
        }

        private /* synthetic */ void lambda$run$2(com.google.android.exoplayer2.Player.EventListener r1) {
                r0 = this;
                com.google.android.exoplayer2.PlaybackInfo r0 = r0.playbackInfo
                com.google.android.exoplayer2.ExoPlaybackException r0 = r0.playbackError
                r1.onPlayerError(r0)
                return
        }

        private /* synthetic */ void lambda$run$3(com.google.android.exoplayer2.Player.EventListener r2) {
                r1 = this;
                com.google.android.exoplayer2.PlaybackInfo r1 = r1.playbackInfo
                com.google.android.exoplayer2.source.TrackGroupArray r0 = r1.trackGroups
                com.google.android.exoplayer2.trackselection.TrackSelectorResult r1 = r1.trackSelectorResult
                com.google.android.exoplayer2.trackselection.TrackSelectionArray r1 = r1.selections
                r2.onTracksChanged(r0, r1)
                return
        }

        private /* synthetic */ void lambda$run$4(com.google.android.exoplayer2.Player.EventListener r1) {
                r0 = this;
                com.google.android.exoplayer2.PlaybackInfo r0 = r0.playbackInfo
                boolean r0 = r0.isLoading
                r1.onLoadingChanged(r0)
                return
        }

        private /* synthetic */ void lambda$run$5(com.google.android.exoplayer2.Player.EventListener r2) {
                r1 = this;
                boolean r0 = r1.playWhenReady
                com.google.android.exoplayer2.PlaybackInfo r1 = r1.playbackInfo
                int r1 = r1.playbackState
                r2.onPlayerStateChanged(r0, r1)
                return
        }

        private /* synthetic */ void lambda$run$6(com.google.android.exoplayer2.Player.EventListener r2) {
                r1 = this;
                com.google.android.exoplayer2.PlaybackInfo r1 = r1.playbackInfo
                int r1 = r1.playbackState
                r0 = 3
                if (r1 != r0) goto L9
                r1 = 1
                goto La
            L9:
                r1 = 0
            La:
                r2.onIsPlayingChanged(r1)
                return
        }

        @Override // java.lang.Runnable
        public void run() {
                r2 = this;
                boolean r0 = r2.timelineChanged
                if (r0 != 0) goto L8
                int r0 = r2.timelineChangeReason
                if (r0 != 0) goto L12
            L8:
                java.util.concurrent.CopyOnWriteArrayList<com.google.android.exoplayer2.BasePlayer$ListenerHolder> r0 = r2.listenerSnapshot
                com.google.android.exoplayer2.i r1 = new com.google.android.exoplayer2.i
                r1.<init>(r2)
                com.google.android.exoplayer2.ExoPlayerImpl.access$000(r0, r1)
            L12:
                boolean r0 = r2.positionDiscontinuity
                if (r0 == 0) goto L20
                java.util.concurrent.CopyOnWriteArrayList<com.google.android.exoplayer2.BasePlayer$ListenerHolder> r0 = r2.listenerSnapshot
                com.google.android.exoplayer2.j r1 = new com.google.android.exoplayer2.j
                r1.<init>(r2)
                com.google.android.exoplayer2.ExoPlayerImpl.access$000(r0, r1)
            L20:
                boolean r0 = r2.playbackErrorChanged
                if (r0 == 0) goto L2e
                java.util.concurrent.CopyOnWriteArrayList<com.google.android.exoplayer2.BasePlayer$ListenerHolder> r0 = r2.listenerSnapshot
                com.google.android.exoplayer2.k r1 = new com.google.android.exoplayer2.k
                r1.<init>(r2)
                com.google.android.exoplayer2.ExoPlayerImpl.access$000(r0, r1)
            L2e:
                boolean r0 = r2.trackSelectorResultChanged
                if (r0 == 0) goto L47
                com.google.android.exoplayer2.trackselection.TrackSelector r0 = r2.trackSelector
                com.google.android.exoplayer2.PlaybackInfo r1 = r2.playbackInfo
                com.google.android.exoplayer2.trackselection.TrackSelectorResult r1 = r1.trackSelectorResult
                java.lang.Object r1 = r1.info
                r0.onSelectionActivated(r1)
                java.util.concurrent.CopyOnWriteArrayList<com.google.android.exoplayer2.BasePlayer$ListenerHolder> r0 = r2.listenerSnapshot
                com.google.android.exoplayer2.l r1 = new com.google.android.exoplayer2.l
                r1.<init>(r2)
                com.google.android.exoplayer2.ExoPlayerImpl.access$000(r0, r1)
            L47:
                boolean r0 = r2.isLoadingChanged
                if (r0 == 0) goto L55
                java.util.concurrent.CopyOnWriteArrayList<com.google.android.exoplayer2.BasePlayer$ListenerHolder> r0 = r2.listenerSnapshot
                com.google.android.exoplayer2.m r1 = new com.google.android.exoplayer2.m
                r1.<init>(r2)
                com.google.android.exoplayer2.ExoPlayerImpl.access$000(r0, r1)
            L55:
                boolean r0 = r2.playbackStateChanged
                if (r0 == 0) goto L63
                java.util.concurrent.CopyOnWriteArrayList<com.google.android.exoplayer2.BasePlayer$ListenerHolder> r0 = r2.listenerSnapshot
                com.google.android.exoplayer2.n r1 = new com.google.android.exoplayer2.n
                r1.<init>(r2)
                com.google.android.exoplayer2.ExoPlayerImpl.access$000(r0, r1)
            L63:
                boolean r0 = r2.isPlayingChanged
                if (r0 == 0) goto L71
                java.util.concurrent.CopyOnWriteArrayList<com.google.android.exoplayer2.BasePlayer$ListenerHolder> r0 = r2.listenerSnapshot
                com.google.android.exoplayer2.o r1 = new com.google.android.exoplayer2.o
                r1.<init>(r2)
                com.google.android.exoplayer2.ExoPlayerImpl.access$000(r0, r1)
            L71:
                boolean r0 = r2.seekProcessed
                if (r0 == 0) goto L7f
                java.util.concurrent.CopyOnWriteArrayList<com.google.android.exoplayer2.BasePlayer$ListenerHolder> r2 = r2.listenerSnapshot
                C3.c0 r0 = new C3.c0
                r0.<init>()
                com.google.android.exoplayer2.ExoPlayerImpl.access$000(r2, r0)
            L7f:
                return
        }
    }

    @android.annotation.SuppressLint({"HandlerLeak"})
    public ExoPlayerImpl(com.google.android.exoplayer2.Renderer[] r13, com.google.android.exoplayer2.trackselection.TrackSelector r14, com.google.android.exoplayer2.LoadControl r15, com.google.android.exoplayer2.AudioFadeControl r16, com.google.android.exoplayer2.upstream.BandwidthMeter r17, com.google.android.exoplayer2.util.Clock r18, android.os.Looper r19) {
            r12 = this;
            r12.<init>()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Init "
            r0.<init>(r2)
            int r2 = java.lang.System.identityHashCode(r12)
            java.lang.String r2 = java.lang.Integer.toHexString(r2)
            r0.append(r2)
            java.lang.String r2 = " [ExoPlayerLib/2.11.2] ["
            r0.append(r2)
            java.lang.String r2 = com.google.android.exoplayer2.util.Util.DEVICE_DEBUG_INFO
            r0.append(r2)
            java.lang.String r2 = "]"
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = "ExoPlayerImpl"
            com.google.android.exoplayer2.util.Log.i(r2, r0)
            int r0 = r13.length
            r2 = 0
            if (r0 <= 0) goto L33
            r0 = 1
            goto L34
        L33:
            r0 = r2
        L34:
            com.google.android.exoplayer2.util.Assertions.checkState(r0)
            java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r13)
            com.google.android.exoplayer2.Renderer[] r0 = (com.google.android.exoplayer2.Renderer[]) r0
            r12.renderers = r0
            java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r14)
            com.google.android.exoplayer2.trackselection.TrackSelector r0 = (com.google.android.exoplayer2.trackselection.TrackSelector) r0
            r12.trackSelector = r0
            r12.playWhenReady = r2
            r12.repeatMode = r2
            r12.shuffleModeEnabled = r2
            java.util.concurrent.CopyOnWriteArrayList r0 = new java.util.concurrent.CopyOnWriteArrayList
            r0.<init>()
            r12.listeners = r0
            com.google.android.exoplayer2.trackselection.TrackSelectorResult r3 = new com.google.android.exoplayer2.trackselection.TrackSelectorResult
            int r0 = r13.length
            com.google.android.exoplayer2.RendererConfiguration[] r0 = new com.google.android.exoplayer2.RendererConfiguration[r0]
            int r4 = r13.length
            com.google.android.exoplayer2.trackselection.TrackSelection[] r4 = new com.google.android.exoplayer2.trackselection.TrackSelection[r4]
            r5 = 0
            r3.<init>(r0, r4, r5)
            r12.emptyTrackSelectorResult = r3
            com.google.android.exoplayer2.Timeline$Period r0 = new com.google.android.exoplayer2.Timeline$Period
            r0.<init>()
            r12.period = r0
            com.google.android.exoplayer2.PlaybackParameters r0 = com.google.android.exoplayer2.PlaybackParameters.DEFAULT
            r12.playbackParameters = r0
            com.google.android.exoplayer2.SeekParameters r0 = com.google.android.exoplayer2.SeekParameters.DEFAULT
            r12.seekParameters = r0
            r12.playbackSuppressionReason = r2
            com.google.android.exoplayer2.ExoPlayerImpl$1 r10 = new com.google.android.exoplayer2.ExoPlayerImpl$1
            r0 = r19
            r10.<init>(r12, r0)
            r12.eventHandler = r10
            r4 = 0
            com.google.android.exoplayer2.PlaybackInfo r0 = com.google.android.exoplayer2.PlaybackInfo.createDummy(r4, r3)
            r12.playbackInfo = r0
            java.util.ArrayDeque r0 = new java.util.ArrayDeque
            r0.<init>()
            r12.pendingListenerNotifications = r0
            com.google.android.exoplayer2.ExoPlayerImplInternal r0 = new com.google.android.exoplayer2.ExoPlayerImplInternal
            boolean r7 = r12.playWhenReady
            int r8 = r12.repeatMode
            boolean r9 = r12.shuffleModeEnabled
            r1 = r13
            r2 = r14
            r4 = r15
            r5 = r16
            r6 = r17
            r11 = r18
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r12.internalPlayer = r0
            android.os.Handler r1 = new android.os.Handler
            android.os.Looper r0 = r0.getPlaybackLooper()
            r1.<init>(r0)
            r12.internalPlayerHandler = r1
            return
    }

    public static /* synthetic */ void a(boolean r0, com.google.android.exoplayer2.Player.EventListener r1) {
            lambda$setShuffleModeEnabled$2(r0, r1)
            return
    }

    public static /* synthetic */ void access$000(java.util.concurrent.CopyOnWriteArrayList r0, com.google.android.exoplayer2.BasePlayer.ListenerInvocation r1) {
            invokeAll(r0, r1)
            return
    }

    public static /* synthetic */ void b(com.google.android.exoplayer2.PlaybackParameters r0, com.google.android.exoplayer2.Player.EventListener r1) {
            lambda$handlePlaybackParameters$5(r0, r1)
            return
    }

    public static /* synthetic */ void c(com.google.android.exoplayer2.Player.EventListener r0) {
            lambda$seekTo$3(r0)
            return
    }

    public static /* synthetic */ void d(com.google.android.exoplayer2.PlaybackParameters r0, com.google.android.exoplayer2.Player.EventListener r1) {
            lambda$setPlaybackParameters$4(r0, r1)
            return
    }

    public static /* synthetic */ void e(boolean r0, boolean r1, int r2, boolean r3, int r4, boolean r5, boolean r6, com.google.android.exoplayer2.Player.EventListener r7) {
            lambda$setPlayWhenReady$0(r0, r1, r2, r3, r4, r5, r6, r7)
            return
    }

    public static /* synthetic */ void f(int r0, com.google.android.exoplayer2.Player.EventListener r1) {
            lambda$setRepeatMode$1(r0, r1)
            return
    }

    public static /* synthetic */ void g(java.util.concurrent.CopyOnWriteArrayList r0, com.google.android.exoplayer2.BasePlayer.ListenerInvocation r1) {
            lambda$notifyListeners$6(r0, r1)
            return
    }

    private com.google.android.exoplayer2.PlaybackInfo getResetPlaybackInfo(boolean r25, boolean r26, boolean r27, int r28) {
            r24 = this;
            r0 = r24
            r1 = 0
            r3 = 0
            if (r25 == 0) goto Le
            r0.maskingWindowIndex = r3
            r0.maskingPeriodIndex = r3
            r0.maskingWindowPositionMs = r1
            goto L20
        Le:
            int r4 = r0.getCurrentWindowIndex()
            r0.maskingWindowIndex = r4
            int r4 = r0.getCurrentPeriodIndex()
            r0.maskingPeriodIndex = r4
            long r4 = r0.getCurrentPosition()
            r0.maskingWindowPositionMs = r4
        L20:
            if (r25 != 0) goto L24
            if (r26 == 0) goto L25
        L24:
            r3 = 1
        L25:
            if (r3 == 0) goto L35
            com.google.android.exoplayer2.PlaybackInfo r4 = r0.playbackInfo
            boolean r5 = r0.shuffleModeEnabled
            com.google.android.exoplayer2.Timeline$Window r6 = r0.window
            com.google.android.exoplayer2.Timeline$Period r7 = r0.period
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r4 = r4.getDummyFirstMediaPeriodId(r5, r6, r7)
        L33:
            r7 = r4
            goto L3a
        L35:
            com.google.android.exoplayer2.PlaybackInfo r4 = r0.playbackInfo
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r4 = r4.periodId
            goto L33
        L3a:
            if (r3 == 0) goto L3e
        L3c:
            r8 = r1
            goto L43
        L3e:
            com.google.android.exoplayer2.PlaybackInfo r1 = r0.playbackInfo
            long r1 = r1.positionUs
            goto L3c
        L43:
            if (r3 == 0) goto L4c
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L4a:
            r10 = r1
            goto L51
        L4c:
            com.google.android.exoplayer2.PlaybackInfo r1 = r0.playbackInfo
            long r1 = r1.contentPositionUs
            goto L4a
        L51:
            com.google.android.exoplayer2.PlaybackInfo r5 = new com.google.android.exoplayer2.PlaybackInfo
            if (r26 == 0) goto L59
            com.google.android.exoplayer2.Timeline r1 = com.google.android.exoplayer2.Timeline.EMPTY
        L57:
            r6 = r1
            goto L5e
        L59:
            com.google.android.exoplayer2.PlaybackInfo r1 = r0.playbackInfo
            com.google.android.exoplayer2.Timeline r1 = r1.timeline
            goto L57
        L5e:
            if (r27 == 0) goto L63
            r1 = 0
        L61:
            r13 = r1
            goto L68
        L63:
            com.google.android.exoplayer2.PlaybackInfo r1 = r0.playbackInfo
            com.google.android.exoplayer2.ExoPlaybackException r1 = r1.playbackError
            goto L61
        L68:
            if (r26 == 0) goto L6e
            com.google.android.exoplayer2.source.TrackGroupArray r1 = com.google.android.exoplayer2.source.TrackGroupArray.EMPTY
        L6c:
            r15 = r1
            goto L73
        L6e:
            com.google.android.exoplayer2.PlaybackInfo r1 = r0.playbackInfo
            com.google.android.exoplayer2.source.TrackGroupArray r1 = r1.trackGroups
            goto L6c
        L73:
            if (r26 == 0) goto L7a
            com.google.android.exoplayer2.trackselection.TrackSelectorResult r0 = r0.emptyTrackSelectorResult
        L77:
            r16 = r0
            goto L7f
        L7a:
            com.google.android.exoplayer2.PlaybackInfo r0 = r0.playbackInfo
            com.google.android.exoplayer2.trackselection.TrackSelectorResult r0 = r0.trackSelectorResult
            goto L77
        L7f:
            r20 = 0
            r14 = 0
            r17 = r7
            r18 = r8
            r22 = r8
            r12 = r28
            r5.<init>(r6, r7, r8, r10, r12, r13, r14, r15, r16, r17, r18, r20, r22)
            return r5
    }

    private void handlePlaybackInfo(com.google.android.exoplayer2.PlaybackInfo r9, int r10, boolean r11, int r12) {
            r8 = this;
            int r0 = r8.pendingOperationAcks
            int r0 = r0 - r10
            r8.pendingOperationAcks = r0
            if (r0 != 0) goto L52
            long r0 = r9.startPositionUs
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r10 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r10 != 0) goto L21
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r1 = r9.periodId
            long r4 = r9.contentPositionUs
            long r6 = r9.totalBufferedDurationUs
            r2 = 0
            r0 = r9
            com.google.android.exoplayer2.PlaybackInfo r9 = r0.copyWithNewPosition(r1, r2, r4, r6)
            r1 = r9
            goto L23
        L21:
            r0 = r9
            r1 = r0
        L23:
            com.google.android.exoplayer2.PlaybackInfo r9 = r8.playbackInfo
            com.google.android.exoplayer2.Timeline r9 = r9.timeline
            boolean r9 = r9.isEmpty()
            r10 = 0
            if (r9 != 0) goto L3e
            com.google.android.exoplayer2.Timeline r9 = r1.timeline
            boolean r9 = r9.isEmpty()
            if (r9 == 0) goto L3e
            r8.maskingPeriodIndex = r10
            r8.maskingWindowIndex = r10
            r2 = 0
            r8.maskingWindowPositionMs = r2
        L3e:
            boolean r9 = r8.hasPendingPrepare
            if (r9 == 0) goto L44
            r4 = r10
            goto L46
        L44:
            r9 = 2
            r4 = r9
        L46:
            boolean r5 = r8.hasPendingSeek
            r8.hasPendingPrepare = r10
            r8.hasPendingSeek = r10
            r0 = r8
            r2 = r11
            r3 = r12
            r0.updatePlaybackInfo(r1, r2, r3, r4, r5)
        L52:
            return
    }

    private void handlePlaybackParameters(com.google.android.exoplayer2.PlaybackParameters r1, boolean r2) {
            r0 = this;
            if (r2 == 0) goto L8
            int r2 = r0.pendingSetPlaybackParametersAcks
            int r2 = r2 + (-1)
            r0.pendingSetPlaybackParametersAcks = r2
        L8:
            int r2 = r0.pendingSetPlaybackParametersAcks
            if (r2 != 0) goto L1e
            com.google.android.exoplayer2.PlaybackParameters r2 = r0.playbackParameters
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L1e
            r0.playbackParameters = r1
            com.google.android.exoplayer2.b r2 = new com.google.android.exoplayer2.b
            r2.<init>(r1)
            r0.notifyListeners(r2)
        L1e:
            return
    }

    private static void invokeAll(java.util.concurrent.CopyOnWriteArrayList<com.google.android.exoplayer2.BasePlayer.ListenerHolder> r1, com.google.android.exoplayer2.BasePlayer.ListenerInvocation r2) {
            java.util.Iterator r1 = r1.iterator()
        L4:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L14
            java.lang.Object r0 = r1.next()
            com.google.android.exoplayer2.BasePlayer$ListenerHolder r0 = (com.google.android.exoplayer2.BasePlayer.ListenerHolder) r0
            r0.invoke(r2)
            goto L4
        L14:
            return
    }

    private static /* synthetic */ void lambda$handlePlaybackParameters$5(com.google.android.exoplayer2.PlaybackParameters r0, com.google.android.exoplayer2.Player.EventListener r1) {
            r1.onPlaybackParametersChanged(r0)
            return
    }

    private static /* synthetic */ void lambda$notifyListeners$6(java.util.concurrent.CopyOnWriteArrayList r0, com.google.android.exoplayer2.BasePlayer.ListenerInvocation r1) {
            invokeAll(r0, r1)
            return
    }

    private static /* synthetic */ void lambda$seekTo$3(com.google.android.exoplayer2.Player.EventListener r1) {
            r0 = 1
            r1.onPositionDiscontinuity(r0)
            return
    }

    private static /* synthetic */ void lambda$setPlayWhenReady$0(boolean r0, boolean r1, int r2, boolean r3, int r4, boolean r5, boolean r6, com.google.android.exoplayer2.Player.EventListener r7) {
            if (r0 == 0) goto L5
            r7.onPlayerStateChanged(r1, r2)
        L5:
            if (r3 == 0) goto La
            r7.onPlaybackSuppressionReasonChanged(r4)
        La:
            if (r5 == 0) goto Lf
            r7.onIsPlayingChanged(r6)
        Lf:
            return
    }

    private static /* synthetic */ void lambda$setPlaybackParameters$4(com.google.android.exoplayer2.PlaybackParameters r0, com.google.android.exoplayer2.Player.EventListener r1) {
            r1.onPlaybackParametersChanged(r0)
            return
    }

    private static /* synthetic */ void lambda$setRepeatMode$1(int r0, com.google.android.exoplayer2.Player.EventListener r1) {
            r1.onRepeatModeChanged(r0)
            return
    }

    private static /* synthetic */ void lambda$setShuffleModeEnabled$2(boolean r0, com.google.android.exoplayer2.Player.EventListener r1) {
            r1.onShuffleModeEnabledChanged(r0)
            return
    }

    private void notifyListeners(com.google.android.exoplayer2.BasePlayer.ListenerInvocation r3) {
            r2 = this;
            java.util.concurrent.CopyOnWriteArrayList r0 = new java.util.concurrent.CopyOnWriteArrayList
            java.util.concurrent.CopyOnWriteArrayList<com.google.android.exoplayer2.BasePlayer$ListenerHolder> r1 = r2.listeners
            r0.<init>(r1)
            com.google.android.exoplayer2.d r1 = new com.google.android.exoplayer2.d
            r1.<init>(r0, r3)
            r2.notifyListeners(r1)
            return
    }

    private void notifyListeners(java.lang.Runnable r3) {
            r2 = this;
            java.util.ArrayDeque<java.lang.Runnable> r0 = r2.pendingListenerNotifications
            boolean r0 = r0.isEmpty()
            java.util.ArrayDeque<java.lang.Runnable> r1 = r2.pendingListenerNotifications
            r1.addLast(r3)
            if (r0 != 0) goto Le
            goto L27
        Le:
            java.util.ArrayDeque<java.lang.Runnable> r3 = r2.pendingListenerNotifications
            boolean r3 = r3.isEmpty()
            if (r3 != 0) goto L27
            java.util.ArrayDeque<java.lang.Runnable> r3 = r2.pendingListenerNotifications
            java.lang.Object r3 = r3.peekFirst()
            java.lang.Runnable r3 = (java.lang.Runnable) r3
            r3.run()
            java.util.ArrayDeque<java.lang.Runnable> r3 = r2.pendingListenerNotifications
            r3.removeFirst()
            goto Le
        L27:
            return
    }

    private long periodPositionUsToWindowPositionMs(com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r3, long r4) {
            r2 = this;
            long r4 = com.google.android.exoplayer2.C.usToMs(r4)
            com.google.android.exoplayer2.PlaybackInfo r0 = r2.playbackInfo
            com.google.android.exoplayer2.Timeline r0 = r0.timeline
            java.lang.Object r3 = r3.periodUid
            com.google.android.exoplayer2.Timeline$Period r1 = r2.period
            r0.getPeriodByUid(r3, r1)
            com.google.android.exoplayer2.Timeline$Period r2 = r2.period
            long r2 = r2.getPositionInWindowMs()
            long r2 = r2 + r4
            return r2
    }

    private boolean shouldMaskPosition() {
            r1 = this;
            com.google.android.exoplayer2.PlaybackInfo r0 = r1.playbackInfo
            com.google.android.exoplayer2.Timeline r0 = r0.timeline
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L11
            int r1 = r1.pendingOperationAcks
            if (r1 <= 0) goto Lf
            goto L11
        Lf:
            r1 = 0
            return r1
        L11:
            r1 = 1
            return r1
    }

    private void updatePlaybackInfo(com.google.android.exoplayer2.PlaybackInfo r13, boolean r14, int r15, int r16, boolean r17) {
            r12 = this;
            boolean r0 = r12.isPlaying()
            com.google.android.exoplayer2.PlaybackInfo r3 = r12.playbackInfo
            r12.playbackInfo = r13
            boolean r1 = r12.isPlaying()
            com.google.android.exoplayer2.ExoPlayerImpl$PlaybackInfoUpdate r2 = new com.google.android.exoplayer2.ExoPlayerImpl$PlaybackInfoUpdate
            java.util.concurrent.CopyOnWriteArrayList<com.google.android.exoplayer2.BasePlayer$ListenerHolder> r4 = r12.listeners
            com.google.android.exoplayer2.trackselection.TrackSelector r5 = r12.trackSelector
            boolean r10 = r12.playWhenReady
            if (r0 == r1) goto L21
            r0 = 1
        L17:
            r6 = r14
            r7 = r15
            r8 = r16
            r9 = r17
            r11 = r0
            r1 = r2
            r2 = r13
            goto L23
        L21:
            r0 = 0
            goto L17
        L23:
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r12.notifyListeners(r1)
            return
    }

    @Override // com.google.android.exoplayer2.Player
    public void addListener(com.google.android.exoplayer2.Player.EventListener r2) {
            r1 = this;
            java.util.concurrent.CopyOnWriteArrayList<com.google.android.exoplayer2.BasePlayer$ListenerHolder> r1 = r1.listeners
            com.google.android.exoplayer2.BasePlayer$ListenerHolder r0 = new com.google.android.exoplayer2.BasePlayer$ListenerHolder
            r0.<init>(r2)
            r1.addIfAbsent(r0)
            return
    }

    @Override // com.google.android.exoplayer2.ExoPlayer
    public com.google.android.exoplayer2.PlayerMessage createMessage(com.google.android.exoplayer2.PlayerMessage.Target r7) {
            r6 = this;
            com.google.android.exoplayer2.PlayerMessage r0 = new com.google.android.exoplayer2.PlayerMessage
            com.google.android.exoplayer2.ExoPlayerImplInternal r1 = r6.internalPlayer
            com.google.android.exoplayer2.PlaybackInfo r2 = r6.playbackInfo
            com.google.android.exoplayer2.Timeline r3 = r2.timeline
            int r4 = r6.getCurrentWindowIndex()
            android.os.Handler r5 = r6.internalPlayerHandler
            r2 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    @Override // com.google.android.exoplayer2.Player
    public android.os.Looper getApplicationLooper() {
            r0 = this;
            android.os.Handler r0 = r0.eventHandler
            android.os.Looper r0 = r0.getLooper()
            return r0
    }

    @Override // com.google.android.exoplayer2.Player
    public com.google.android.exoplayer2.Player.AudioComponent getAudioComponent() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.google.android.exoplayer2.Player
    public long getBufferedPosition() {
            r2 = this;
            boolean r0 = r2.isPlayingAd()
            if (r0 == 0) goto L20
            com.google.android.exoplayer2.PlaybackInfo r0 = r2.playbackInfo
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r1 = r0.loadingMediaPeriodId
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r0 = r0.periodId
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L1b
            com.google.android.exoplayer2.PlaybackInfo r2 = r2.playbackInfo
            long r0 = r2.bufferedPositionUs
            long r0 = com.google.android.exoplayer2.C.usToMs(r0)
            return r0
        L1b:
            long r0 = r2.getDuration()
            return r0
        L20:
            long r0 = r2.getContentBufferedPosition()
            return r0
    }

    @Override // com.google.android.exoplayer2.Player
    public long getContentBufferedPosition() {
            r5 = this;
            boolean r0 = r5.shouldMaskPosition()
            if (r0 == 0) goto L9
            long r0 = r5.maskingWindowPositionMs
            return r0
        L9:
            com.google.android.exoplayer2.PlaybackInfo r0 = r5.playbackInfo
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r1 = r0.loadingMediaPeriodId
            long r1 = r1.windowSequenceNumber
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r3 = r0.periodId
            long r3 = r3.windowSequenceNumber
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 == 0) goto L28
            com.google.android.exoplayer2.Timeline r0 = r0.timeline
            int r1 = r5.getCurrentWindowIndex()
            com.google.android.exoplayer2.Timeline$Window r5 = r5.window
            com.google.android.exoplayer2.Timeline$Window r5 = r0.getWindow(r1, r5)
            long r0 = r5.getDurationMs()
            return r0
        L28:
            long r0 = r0.bufferedPositionUs
            com.google.android.exoplayer2.PlaybackInfo r2 = r5.playbackInfo
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r2 = r2.loadingMediaPeriodId
            boolean r2 = r2.isAd()
            if (r2 == 0) goto L56
            com.google.android.exoplayer2.PlaybackInfo r0 = r5.playbackInfo
            com.google.android.exoplayer2.Timeline r1 = r0.timeline
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r0 = r0.loadingMediaPeriodId
            java.lang.Object r0 = r0.periodUid
            com.google.android.exoplayer2.Timeline$Period r2 = r5.period
            com.google.android.exoplayer2.Timeline$Period r0 = r1.getPeriodByUid(r0, r2)
            com.google.android.exoplayer2.PlaybackInfo r1 = r5.playbackInfo
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r1 = r1.loadingMediaPeriodId
            int r1 = r1.adGroupIndex
            long r1 = r0.getAdGroupTimeUs(r1)
            r3 = -9223372036854775808
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 != 0) goto L55
            long r0 = r0.durationUs
            goto L56
        L55:
            r0 = r1
        L56:
            com.google.android.exoplayer2.PlaybackInfo r2 = r5.playbackInfo
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r2 = r2.loadingMediaPeriodId
            long r0 = r5.periodPositionUsToWindowPositionMs(r2, r0)
            return r0
    }

    @Override // com.google.android.exoplayer2.Player
    public long getContentPosition() {
            r5 = this;
            boolean r0 = r5.isPlayingAd()
            if (r0 == 0) goto L41
            com.google.android.exoplayer2.PlaybackInfo r0 = r5.playbackInfo
            com.google.android.exoplayer2.Timeline r1 = r0.timeline
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r0 = r0.periodId
            java.lang.Object r0 = r0.periodUid
            com.google.android.exoplayer2.Timeline$Period r2 = r5.period
            r1.getPeriodByUid(r0, r2)
            com.google.android.exoplayer2.PlaybackInfo r0 = r5.playbackInfo
            long r1 = r0.contentPositionUs
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L31
            com.google.android.exoplayer2.Timeline r0 = r0.timeline
            int r1 = r5.getCurrentWindowIndex()
            com.google.android.exoplayer2.Timeline$Window r5 = r5.window
            com.google.android.exoplayer2.Timeline$Window r5 = r0.getWindow(r1, r5)
            long r0 = r5.getDefaultPositionMs()
            return r0
        L31:
            com.google.android.exoplayer2.Timeline$Period r0 = r5.period
            long r0 = r0.getPositionInWindowMs()
            com.google.android.exoplayer2.PlaybackInfo r5 = r5.playbackInfo
            long r2 = r5.contentPositionUs
            long r2 = com.google.android.exoplayer2.C.usToMs(r2)
            long r2 = r2 + r0
            return r2
        L41:
            long r0 = r5.getCurrentPosition()
            return r0
    }

    @Override // com.google.android.exoplayer2.Player
    public int getCurrentAdGroupIndex() {
            r1 = this;
            boolean r0 = r1.isPlayingAd()
            if (r0 == 0) goto Ld
            com.google.android.exoplayer2.PlaybackInfo r1 = r1.playbackInfo
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r1 = r1.periodId
            int r1 = r1.adGroupIndex
            return r1
        Ld:
            r1 = -1
            return r1
    }

    @Override // com.google.android.exoplayer2.Player
    public int getCurrentAdIndexInAdGroup() {
            r1 = this;
            boolean r0 = r1.isPlayingAd()
            if (r0 == 0) goto Ld
            com.google.android.exoplayer2.PlaybackInfo r1 = r1.playbackInfo
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r1 = r1.periodId
            int r1 = r1.adIndexInAdGroup
            return r1
        Ld:
            r1 = -1
            return r1
    }

    @Override // com.google.android.exoplayer2.Player
    public int getCurrentPeriodIndex() {
            r1 = this;
            boolean r0 = r1.shouldMaskPosition()
            if (r0 == 0) goto L9
            int r1 = r1.maskingPeriodIndex
            return r1
        L9:
            com.google.android.exoplayer2.PlaybackInfo r1 = r1.playbackInfo
            com.google.android.exoplayer2.Timeline r0 = r1.timeline
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r1 = r1.periodId
            java.lang.Object r1 = r1.periodUid
            int r1 = r0.getIndexOfPeriod(r1)
            return r1
    }

    @Override // com.google.android.exoplayer2.Player
    public long getCurrentPosition() {
            r4 = this;
            boolean r0 = r4.shouldMaskPosition()
            if (r0 == 0) goto L9
            long r0 = r4.maskingWindowPositionMs
            return r0
        L9:
            com.google.android.exoplayer2.PlaybackInfo r0 = r4.playbackInfo
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r0 = r0.periodId
            boolean r0 = r0.isAd()
            if (r0 == 0) goto L1c
            com.google.android.exoplayer2.PlaybackInfo r4 = r4.playbackInfo
            long r0 = r4.positionUs
            long r0 = com.google.android.exoplayer2.C.usToMs(r0)
            return r0
        L1c:
            com.google.android.exoplayer2.PlaybackInfo r0 = r4.playbackInfo
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r1 = r0.periodId
            long r2 = r0.positionUs
            long r0 = r4.periodPositionUsToWindowPositionMs(r1, r2)
            return r0
    }

    @Override // com.google.android.exoplayer2.ExoPlayer
    public long getCurrentPositionExact() {
            r2 = this;
            com.google.android.exoplayer2.ExoPlayerImplInternal r2 = r2.internalPlayer
            long r0 = r2.getCurrentPositionExact()
            return r0
    }

    @Override // com.google.android.exoplayer2.Player
    public com.google.android.exoplayer2.Timeline getCurrentTimeline() {
            r0 = this;
            com.google.android.exoplayer2.PlaybackInfo r0 = r0.playbackInfo
            com.google.android.exoplayer2.Timeline r0 = r0.timeline
            return r0
    }

    @Override // com.google.android.exoplayer2.Player
    public com.google.android.exoplayer2.source.TrackGroupArray getCurrentTrackGroups() {
            r0 = this;
            com.google.android.exoplayer2.PlaybackInfo r0 = r0.playbackInfo
            com.google.android.exoplayer2.source.TrackGroupArray r0 = r0.trackGroups
            return r0
    }

    @Override // com.google.android.exoplayer2.Player
    public com.google.android.exoplayer2.trackselection.TrackSelectionArray getCurrentTrackSelections() {
            r0 = this;
            com.google.android.exoplayer2.PlaybackInfo r0 = r0.playbackInfo
            com.google.android.exoplayer2.trackselection.TrackSelectorResult r0 = r0.trackSelectorResult
            com.google.android.exoplayer2.trackselection.TrackSelectionArray r0 = r0.selections
            return r0
    }

    @Override // com.google.android.exoplayer2.Player
    public int getCurrentWindowIndex() {
            r2 = this;
            boolean r0 = r2.shouldMaskPosition()
            if (r0 == 0) goto L9
            int r2 = r2.maskingWindowIndex
            return r2
        L9:
            com.google.android.exoplayer2.PlaybackInfo r0 = r2.playbackInfo
            com.google.android.exoplayer2.Timeline r1 = r0.timeline
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r0 = r0.periodId
            java.lang.Object r0 = r0.periodUid
            com.google.android.exoplayer2.Timeline$Period r2 = r2.period
            com.google.android.exoplayer2.Timeline$Period r2 = r1.getPeriodByUid(r0, r2)
            int r2 = r2.windowIndex
            return r2
    }

    @Override // com.google.android.exoplayer2.Player
    public long getDuration() {
            r4 = this;
            boolean r0 = r4.isPlayingAd()
            if (r0 == 0) goto L22
            com.google.android.exoplayer2.PlaybackInfo r0 = r4.playbackInfo
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r1 = r0.periodId
            com.google.android.exoplayer2.Timeline r0 = r0.timeline
            java.lang.Object r2 = r1.periodUid
            com.google.android.exoplayer2.Timeline$Period r3 = r4.period
            r0.getPeriodByUid(r2, r3)
            com.google.android.exoplayer2.Timeline$Period r4 = r4.period
            int r0 = r1.adGroupIndex
            int r1 = r1.adIndexInAdGroup
            long r0 = r4.getAdDurationUs(r0, r1)
            long r0 = com.google.android.exoplayer2.C.usToMs(r0)
            return r0
        L22:
            long r0 = r4.getContentDuration()
            return r0
    }

    @Override // com.google.android.exoplayer2.Player
    public com.google.android.exoplayer2.Player.MetadataComponent getMetadataComponent() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.google.android.exoplayer2.Player
    public boolean getPlayWhenReady() {
            r0 = this;
            boolean r0 = r0.playWhenReady
            return r0
    }

    @Override // com.google.android.exoplayer2.Player
    public com.google.android.exoplayer2.ExoPlaybackException getPlaybackError() {
            r0 = this;
            com.google.android.exoplayer2.PlaybackInfo r0 = r0.playbackInfo
            com.google.android.exoplayer2.ExoPlaybackException r0 = r0.playbackError
            return r0
    }

    @Override // com.google.android.exoplayer2.ExoPlayer
    public android.os.Looper getPlaybackLooper() {
            r0 = this;
            com.google.android.exoplayer2.ExoPlayerImplInternal r0 = r0.internalPlayer
            android.os.Looper r0 = r0.getPlaybackLooper()
            return r0
    }

    @Override // com.google.android.exoplayer2.Player
    public com.google.android.exoplayer2.PlaybackParameters getPlaybackParameters() {
            r0 = this;
            com.google.android.exoplayer2.PlaybackParameters r0 = r0.playbackParameters
            return r0
    }

    @Override // com.google.android.exoplayer2.Player
    public int getPlaybackState() {
            r0 = this;
            com.google.android.exoplayer2.PlaybackInfo r0 = r0.playbackInfo
            int r0 = r0.playbackState
            return r0
    }

    @Override // com.google.android.exoplayer2.Player
    public int getPlaybackSuppressionReason() {
            r0 = this;
            int r0 = r0.playbackSuppressionReason
            return r0
    }

    @Override // com.google.android.exoplayer2.Player
    public int getRendererCount() {
            r0 = this;
            com.google.android.exoplayer2.Renderer[] r0 = r0.renderers
            int r0 = r0.length
            return r0
    }

    @Override // com.google.android.exoplayer2.Player
    public int getRendererType(int r1) {
            r0 = this;
            com.google.android.exoplayer2.Renderer[] r0 = r0.renderers
            r0 = r0[r1]
            int r0 = r0.getTrackType()
            return r0
    }

    @Override // com.google.android.exoplayer2.Player
    public int getRepeatMode() {
            r0 = this;
            int r0 = r0.repeatMode
            return r0
    }

    @Override // com.google.android.exoplayer2.ExoPlayer
    public com.google.android.exoplayer2.SeekParameters getSeekParameters() {
            r0 = this;
            com.google.android.exoplayer2.SeekParameters r0 = r0.seekParameters
            return r0
    }

    @Override // com.google.android.exoplayer2.Player
    public boolean getShuffleModeEnabled() {
            r0 = this;
            boolean r0 = r0.shuffleModeEnabled
            return r0
    }

    @Override // com.google.android.exoplayer2.Player
    public com.google.android.exoplayer2.Player.TextComponent getTextComponent() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.google.android.exoplayer2.Player
    public long getTotalBufferedDuration() {
            r2 = this;
            com.google.android.exoplayer2.PlaybackInfo r2 = r2.playbackInfo
            long r0 = r2.totalBufferedDurationUs
            long r0 = com.google.android.exoplayer2.C.usToMs(r0)
            return r0
    }

    @Override // com.google.android.exoplayer2.Player
    public com.google.android.exoplayer2.Player.VideoComponent getVideoComponent() {
            r0 = this;
            r0 = 0
            return r0
    }

    public void handleEvent(android.os.Message r6) {
            r5 = this;
            int r0 = r6.what
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L1b
            if (r0 != r2) goto L15
            java.lang.Object r0 = r6.obj
            com.google.android.exoplayer2.PlaybackParameters r0 = (com.google.android.exoplayer2.PlaybackParameters) r0
            int r6 = r6.arg1
            if (r6 == 0) goto L11
            r1 = r2
        L11:
            r5.handlePlaybackParameters(r0, r1)
            return
        L15:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            r5.<init>()
            throw r5
        L1b:
            java.lang.Object r0 = r6.obj
            com.google.android.exoplayer2.PlaybackInfo r0 = (com.google.android.exoplayer2.PlaybackInfo) r0
            int r3 = r6.arg1
            int r6 = r6.arg2
            r4 = -1
            if (r6 == r4) goto L27
            r1 = r2
        L27:
            r5.handlePlaybackInfo(r0, r3, r1, r6)
            return
    }

    @Override // com.google.android.exoplayer2.Player
    public void invalidateMediaPeriodQueue() {
            r0 = this;
            com.google.android.exoplayer2.ExoPlayerImplInternal r0 = r0.internalPlayer
            r0.invalidateMediaPeriodQueue()
            return
    }

    @Override // com.google.android.exoplayer2.Player
    public void invalidateNonPlayingMediaPeriodQueue() {
            r0 = this;
            com.google.android.exoplayer2.ExoPlayerImplInternal r0 = r0.internalPlayer
            r0.invalidateNonPlayingMediaPeriodQueue()
            return
    }

    @Override // com.google.android.exoplayer2.Player
    public boolean isLoading() {
            r0 = this;
            com.google.android.exoplayer2.PlaybackInfo r0 = r0.playbackInfo
            boolean r0 = r0.isLoading
            return r0
    }

    @Override // com.google.android.exoplayer2.Player
    public boolean isPlayingAd() {
            r1 = this;
            boolean r0 = r1.shouldMaskPosition()
            if (r0 != 0) goto L12
            com.google.android.exoplayer2.PlaybackInfo r1 = r1.playbackInfo
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r1 = r1.periodId
            boolean r1 = r1.isAd()
            if (r1 == 0) goto L12
            r1 = 1
            return r1
        L12:
            r1 = 0
            return r1
    }

    @Override // com.google.android.exoplayer2.ExoPlayer
    public void prepare(com.google.android.exoplayer2.source.MediaSource r2) {
            r1 = this;
            r0 = 1
            r1.prepare(r2, r0, r0)
            return
    }

    @Override // com.google.android.exoplayer2.ExoPlayer
    public void prepare(com.google.android.exoplayer2.source.MediaSource r9, boolean r10, boolean r11) {
            r8 = this;
            r8.mediaSource = r9
            r0 = 2
            r1 = 1
            com.google.android.exoplayer2.PlaybackInfo r3 = r8.getResetPlaybackInfo(r10, r11, r1, r0)
            r8.hasPendingPrepare = r1
            int r0 = r8.pendingOperationAcks
            int r0 = r0 + r1
            r8.pendingOperationAcks = r0
            com.google.android.exoplayer2.ExoPlayerImplInternal r0 = r8.internalPlayer
            r0.prepare(r9, r10, r11)
            r6 = 1
            r7 = 0
            r4 = 0
            r5 = 4
            r2 = r8
            r2.updatePlaybackInfo(r3, r4, r5, r6, r7)
            return
    }

    @Override // com.google.android.exoplayer2.Player
    public void release() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Release "
            r0.<init>(r1)
            int r1 = java.lang.System.identityHashCode(r2)
            java.lang.String r1 = java.lang.Integer.toHexString(r1)
            r0.append(r1)
            java.lang.String r1 = " [ExoPlayerLib/2.11.2] ["
            r0.append(r1)
            java.lang.String r1 = com.google.android.exoplayer2.util.Util.DEVICE_DEBUG_INFO
            r0.append(r1)
            java.lang.String r1 = "] ["
            r0.append(r1)
            java.lang.String r1 = com.google.android.exoplayer2.ExoPlayerLibraryInfo.registeredModules()
            r0.append(r1)
            java.lang.String r1 = "]"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "ExoPlayerImpl"
            com.google.android.exoplayer2.util.Log.i(r1, r0)
            r0 = 0
            r2.mediaSource = r0
            com.google.android.exoplayer2.ExoPlayerImplInternal r1 = r2.internalPlayer
            r1.release()
            android.os.Handler r1 = r2.eventHandler
            r1.removeCallbacksAndMessages(r0)
            r0 = 0
            r1 = 1
            com.google.android.exoplayer2.PlaybackInfo r0 = r2.getResetPlaybackInfo(r0, r0, r0, r1)
            r2.playbackInfo = r0
            return
    }

    @Override // com.google.android.exoplayer2.Player
    public void removeListener(com.google.android.exoplayer2.Player.EventListener r4) {
            r3 = this;
            java.util.concurrent.CopyOnWriteArrayList<com.google.android.exoplayer2.BasePlayer$ListenerHolder> r0 = r3.listeners
            java.util.Iterator r0 = r0.iterator()
        L6:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L23
            java.lang.Object r1 = r0.next()
            com.google.android.exoplayer2.BasePlayer$ListenerHolder r1 = (com.google.android.exoplayer2.BasePlayer.ListenerHolder) r1
            com.google.android.exoplayer2.Player$EventListener r2 = r1.listener
            boolean r2 = r2.equals(r4)
            if (r2 == 0) goto L6
            r1.release()
            java.util.concurrent.CopyOnWriteArrayList<com.google.android.exoplayer2.BasePlayer$ListenerHolder> r2 = r3.listeners
            r2.remove(r1)
            goto L6
        L23:
            return
    }

    @Override // com.google.android.exoplayer2.ExoPlayer
    public void retry() {
            r3 = this;
            com.google.android.exoplayer2.source.MediaSource r0 = r3.mediaSource
            if (r0 == 0) goto Lf
            com.google.android.exoplayer2.PlaybackInfo r1 = r3.playbackInfo
            int r1 = r1.playbackState
            r2 = 1
            if (r1 != r2) goto Lf
            r1 = 0
            r3.prepare(r0, r1, r1)
        Lf:
            return
    }

    @Override // com.google.android.exoplayer2.Player
    public void seekTo(int r8, long r9) {
            r7 = this;
            com.google.android.exoplayer2.PlaybackInfo r0 = r7.playbackInfo
            com.google.android.exoplayer2.Timeline r1 = r0.timeline
            if (r8 < 0) goto L13
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L16
            int r0 = r1.getWindowCount()
            if (r8 >= r0) goto L13
            goto L16
        L13:
            r4 = r8
            goto L92
        L16:
            r0 = 1
            r7.hasPendingSeek = r0
            int r2 = r7.pendingOperationAcks
            int r2 = r2 + r0
            r7.pendingOperationAcks = r2
            boolean r2 = r7.isPlayingAd()
            r3 = 0
            if (r2 == 0) goto L39
            java.lang.String r8 = "ExoPlayerImpl"
            java.lang.String r9 = "seekTo ignored because an ad is playing"
            com.google.android.exoplayer2.util.Log.w(r8, r9)
            android.os.Handler r8 = r7.eventHandler
            r9 = -1
            com.google.android.exoplayer2.PlaybackInfo r7 = r7.playbackInfo
            android.os.Message r7 = r8.obtainMessage(r3, r0, r9, r7)
            r7.sendToTarget()
            return
        L39:
            r7.maskingWindowIndex = r8
            boolean r0 = r1.isEmpty()
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r0 == 0) goto L54
            int r0 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r0 != 0) goto L4d
            r4 = 0
            goto L4e
        L4d:
            r4 = r9
        L4e:
            r7.maskingWindowPositionMs = r4
            r7.maskingPeriodIndex = r3
            r4 = r8
            goto L80
        L54:
            int r0 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r0 != 0) goto L64
            com.google.android.exoplayer2.Timeline$Window r0 = r7.window
            com.google.android.exoplayer2.Timeline$Window r0 = r1.getWindow(r8, r0)
            long r2 = r0.getDefaultPositionUs()
        L62:
            r5 = r2
            goto L69
        L64:
            long r2 = com.google.android.exoplayer2.C.msToUs(r9)
            goto L62
        L69:
            com.google.android.exoplayer2.Timeline$Window r2 = r7.window
            com.google.android.exoplayer2.Timeline$Period r3 = r7.period
            r4 = r8
            android.util.Pair r8 = r1.getPeriodPosition(r2, r3, r4, r5)
            long r2 = com.google.android.exoplayer2.C.usToMs(r5)
            r7.maskingWindowPositionMs = r2
            java.lang.Object r8 = r8.first
            int r8 = r1.getIndexOfPeriod(r8)
            r7.maskingPeriodIndex = r8
        L80:
            com.google.android.exoplayer2.ExoPlayerImplInternal r8 = r7.internalPlayer
            long r9 = com.google.android.exoplayer2.C.msToUs(r9)
            r8.seekTo(r1, r4, r9)
            com.google.android.exoplayer2.g r8 = new com.google.android.exoplayer2.g
            r8.<init>()
            r7.notifyListeners(r8)
            return
        L92:
            com.google.android.exoplayer2.IllegalSeekPositionException r7 = new com.google.android.exoplayer2.IllegalSeekPositionException
            r7.<init>(r1, r4, r9)
            throw r7
    }

    @Override // com.google.android.exoplayer2.ExoPlayer
    public void setForegroundMode(boolean r2) {
            r1 = this;
            boolean r0 = r1.foregroundMode
            if (r0 == r2) goto Lb
            r1.foregroundMode = r2
            com.google.android.exoplayer2.ExoPlayerImplInternal r1 = r1.internalPlayer
            r1.setForegroundMode(r2)
        Lb:
            return
    }

    @Override // com.google.android.exoplayer2.Player
    public void setPlayWhenReady(boolean r2) {
            r1 = this;
            r0 = 0
            r1.setPlayWhenReady(r2, r0)
            return
    }

    public void setPlayWhenReady(boolean r13, int r14) {
            r12 = this;
            boolean r0 = r12.isPlaying()
            boolean r1 = r12.playWhenReady
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L10
            int r1 = r12.playbackSuppressionReason
            if (r1 != 0) goto L10
            r1 = r3
            goto L11
        L10:
            r1 = r2
        L11:
            if (r13 == 0) goto L17
            if (r14 != 0) goto L17
            r4 = r3
            goto L18
        L17:
            r4 = r2
        L18:
            if (r1 == r4) goto L1f
            com.google.android.exoplayer2.ExoPlayerImplInternal r1 = r12.internalPlayer
            r1.setPlayWhenReady(r4)
        L1f:
            boolean r1 = r12.playWhenReady
            if (r1 == r13) goto L25
            r5 = r3
            goto L26
        L25:
            r5 = r2
        L26:
            int r1 = r12.playbackSuppressionReason
            if (r1 == r14) goto L2c
            r8 = r3
            goto L2d
        L2c:
            r8 = r2
        L2d:
            r12.playWhenReady = r13
            r12.playbackSuppressionReason = r14
            boolean r11 = r12.isPlaying()
            if (r0 == r11) goto L39
            r10 = r3
            goto L3a
        L39:
            r10 = r2
        L3a:
            if (r5 != 0) goto L42
            if (r8 != 0) goto L42
            if (r10 == 0) goto L41
            goto L42
        L41:
            return
        L42:
            com.google.android.exoplayer2.PlaybackInfo r0 = r12.playbackInfo
            int r7 = r0.playbackState
            com.google.android.exoplayer2.e r4 = new com.google.android.exoplayer2.e
            r6 = r13
            r9 = r14
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)
            r12.notifyListeners(r4)
            return
    }

    @Override // com.google.android.exoplayer2.Player
    public void setPlaybackParameters(com.google.android.exoplayer2.PlaybackParameters r2) {
            r1 = this;
            if (r2 != 0) goto L4
            com.google.android.exoplayer2.PlaybackParameters r2 = com.google.android.exoplayer2.PlaybackParameters.DEFAULT
        L4:
            com.google.android.exoplayer2.PlaybackParameters r0 = r1.playbackParameters
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto Ld
            return
        Ld:
            int r0 = r1.pendingSetPlaybackParametersAcks
            int r0 = r0 + 1
            r1.pendingSetPlaybackParametersAcks = r0
            r1.playbackParameters = r2
            com.google.android.exoplayer2.ExoPlayerImplInternal r0 = r1.internalPlayer
            r0.setPlaybackParameters(r2)
            com.google.android.exoplayer2.h r0 = new com.google.android.exoplayer2.h
            r0.<init>(r2)
            r1.notifyListeners(r0)
            return
    }

    @Override // com.google.android.exoplayer2.Player
    public void setRepeatMode(int r2) {
            r1 = this;
            int r0 = r1.repeatMode
            if (r0 == r2) goto L13
            r1.repeatMode = r2
            com.google.android.exoplayer2.ExoPlayerImplInternal r0 = r1.internalPlayer
            r0.setRepeatMode(r2)
            com.google.android.exoplayer2.f r0 = new com.google.android.exoplayer2.f
            r0.<init>(r2)
            r1.notifyListeners(r0)
        L13:
            return
    }

    @Override // com.google.android.exoplayer2.ExoPlayer
    public void setSeekParameters(com.google.android.exoplayer2.SeekParameters r2) {
            r1 = this;
            if (r2 != 0) goto L4
            com.google.android.exoplayer2.SeekParameters r2 = com.google.android.exoplayer2.SeekParameters.DEFAULT
        L4:
            com.google.android.exoplayer2.SeekParameters r0 = r1.seekParameters
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L13
            r1.seekParameters = r2
            com.google.android.exoplayer2.ExoPlayerImplInternal r1 = r1.internalPlayer
            r1.setSeekParameters(r2)
        L13:
            return
    }

    @Override // com.google.android.exoplayer2.Player
    public void setShuffleModeEnabled(boolean r2) {
            r1 = this;
            boolean r0 = r1.shuffleModeEnabled
            if (r0 == r2) goto L13
            r1.shuffleModeEnabled = r2
            com.google.android.exoplayer2.ExoPlayerImplInternal r0 = r1.internalPlayer
            r0.setShuffleModeEnabled(r2)
            com.google.android.exoplayer2.c r0 = new com.google.android.exoplayer2.c
            r0.<init>(r2)
            r1.notifyListeners(r0)
        L13:
            return
    }

    @Override // com.google.android.exoplayer2.Player
    public void stop(boolean r2) {
            r1 = this;
            r0 = 0
            r1.stop(r2, r0)
            return
    }

    public void stop(boolean r9, com.google.android.exoplayer2.ExoPlaybackException r10) {
            r8 = this;
            if (r9 == 0) goto L5
            r0 = 0
            r8.mediaSource = r0
        L5:
            r0 = 1
            com.google.android.exoplayer2.PlaybackInfo r1 = r8.getResetPlaybackInfo(r9, r9, r9, r0)
            if (r10 == 0) goto L10
            com.google.android.exoplayer2.PlaybackInfo r1 = r1.copyWithPlaybackError(r10)
        L10:
            r3 = r1
            int r10 = r8.pendingOperationAcks
            int r10 = r10 + r0
            r8.pendingOperationAcks = r10
            com.google.android.exoplayer2.ExoPlayerImplInternal r10 = r8.internalPlayer
            r10.stop(r9)
            r6 = 1
            r7 = 0
            r4 = 0
            r5 = 4
            r2 = r8
            r2.updatePlaybackInfo(r3, r4, r5, r6, r7)
            return
    }
}
