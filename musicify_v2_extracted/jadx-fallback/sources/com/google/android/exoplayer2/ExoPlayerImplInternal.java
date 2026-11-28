package com.google.android.exoplayer2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class ExoPlayerImplInternal implements android.os.Handler.Callback, com.google.android.exoplayer2.source.MediaPeriod.Callback, com.google.android.exoplayer2.trackselection.TrackSelector.InvalidationListener, com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller, com.google.android.exoplayer2.DefaultMediaClock.PlaybackParameterListener, com.google.android.exoplayer2.PlayerMessage.Sender {
    private static final int ACTIVE_INTERVAL_MS = 10;
    private static final int IDLE_INTERVAL_MS = 1000;
    private static final int MSG_DO_SOME_WORK = 2;
    private static final int MSG_INVALIDATE_NON_PLAYING_PERIOD_QUEUE = 51;
    private static final int MSG_INVALIDATE_PERIOD_QUEUE = 50;
    private static final int MSG_PERIOD_PREPARED = 9;
    public static final int MSG_PLAYBACK_INFO_CHANGED = 0;
    public static final int MSG_PLAYBACK_PARAMETERS_CHANGED = 1;
    private static final int MSG_PLAYBACK_PARAMETERS_CHANGED_INTERNAL = 17;
    private static final int MSG_PREPARE = 0;
    private static final int MSG_REFRESH_SOURCE_INFO = 8;
    private static final int MSG_RELEASE = 7;
    private static final int MSG_SEEK_TO = 3;
    private static final int MSG_SEND_MESSAGE = 15;
    private static final int MSG_SEND_MESSAGE_TO_TARGET_THREAD = 16;
    private static final int MSG_SET_FOREGROUND_MODE = 14;
    private static final int MSG_SET_PLAYBACK_PARAMETERS = 4;
    private static final int MSG_SET_PLAY_WHEN_READY = 1;
    private static final int MSG_SET_REPEAT_MODE = 12;
    private static final int MSG_SET_SEEK_PARAMETERS = 5;
    private static final int MSG_SET_SHUFFLE_ENABLED = 13;
    private static final int MSG_SOURCE_CONTINUE_LOADING_REQUESTED = 10;
    private static final int MSG_STOP = 6;
    private static final int MSG_TRACK_SELECTION_INVALIDATED = 11;
    private static final java.lang.String TAG = "ExoPlayerImplInternal";
    private final long CROSSFADE_DURATION;
    private final int CROSSFADE_LOGBASE;
    private final int CROSSFADE_MODE;
    private final int CROSSFADE_POWBASE;
    long DEFAULT_RELEASE_TIMEOUT_MS;
    private final com.google.android.exoplayer2.AudioFadeControl audioFadeControl;
    private final long backBufferDurationUs;
    private final com.google.android.exoplayer2.upstream.BandwidthMeter bandwidthMeter;
    private final com.google.android.exoplayer2.util.Clock clock;
    private boolean deliverPendingMessageAtStartPositionRequired;
    private final com.google.android.exoplayer2.trackselection.TrackSelectorResult emptyTrackSelectorResult;
    private com.google.android.exoplayer2.Renderer[] enabledRenderers;
    private final android.os.Handler eventHandler;
    private boolean foregroundMode;
    private final com.google.android.exoplayer2.util.HandlerWrapper handler;
    private final android.os.HandlerThread internalPlaybackThread;
    private final com.google.android.exoplayer2.LoadControl loadControl;
    private final com.google.android.exoplayer2.DefaultMediaClock mediaClock;
    private com.google.android.exoplayer2.source.MediaSource mediaSource;
    private int nextPendingMessageIndex;
    private com.google.android.exoplayer2.ExoPlayerImplInternal.SeekPosition pendingInitialSeekPosition;
    private final java.util.ArrayList<com.google.android.exoplayer2.ExoPlayerImplInternal.PendingMessageInfo> pendingMessages;
    private int pendingPrepareCount;
    private final com.google.android.exoplayer2.Timeline.Period period;
    private boolean playWhenReady;
    private com.google.android.exoplayer2.PlaybackInfo playbackInfo;
    private final com.google.android.exoplayer2.ExoPlayerImplInternal.PlaybackInfoUpdate playbackInfoUpdate;
    private final com.google.android.exoplayer2.MediaPeriodQueue queue;
    private boolean rebuffering;
    private boolean released;
    private final com.google.android.exoplayer2.RendererCapabilities[] rendererCapabilities;
    private long rendererPositionUs;
    private final com.google.android.exoplayer2.Renderer[] renderers;
    private int repeatMode;
    private final boolean retainBackBufferFromKeyframe;
    private com.google.android.exoplayer2.SeekParameters seekParameters;
    private boolean shouldContinueLoading;
    private boolean shouldDisplayFadeInMetadata;
    private boolean shouldStartCrossFade;
    private boolean shuffleModeEnabled;
    private final com.google.android.exoplayer2.trackselection.TrackSelector trackSelector;
    private final com.google.android.exoplayer2.Timeline.Window window;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.ExoPlayerImplInternal$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class AnonymousClass1 {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class MediaSourceRefreshInfo {
        public final com.google.android.exoplayer2.source.MediaSource source;
        public final com.google.android.exoplayer2.Timeline timeline;

        public MediaSourceRefreshInfo(com.google.android.exoplayer2.source.MediaSource r1, com.google.android.exoplayer2.Timeline r2) {
                r0 = this;
                r0.<init>()
                r0.source = r1
                r0.timeline = r2
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class PendingMessageInfo implements java.lang.Comparable<com.google.android.exoplayer2.ExoPlayerImplInternal.PendingMessageInfo> {
        public final com.google.android.exoplayer2.PlayerMessage message;
        public int resolvedPeriodIndex;
        public long resolvedPeriodTimeUs;
        public java.lang.Object resolvedPeriodUid;

        public PendingMessageInfo(com.google.android.exoplayer2.PlayerMessage r1) {
                r0 = this;
                r0.<init>()
                r0.message = r1
                return
        }

        /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
        public int compareTo2(com.google.android.exoplayer2.ExoPlayerImplInternal.PendingMessageInfo r6) {
                r5 = this;
                java.lang.Object r0 = r5.resolvedPeriodUid
                r1 = 0
                r2 = 1
                if (r0 != 0) goto L8
                r3 = r2
                goto L9
            L8:
                r3 = r1
            L9:
                java.lang.Object r4 = r6.resolvedPeriodUid
                if (r4 != 0) goto Lf
                r4 = r2
                goto L10
            Lf:
                r4 = r1
            L10:
                if (r3 == r4) goto L17
                if (r0 == 0) goto L16
                r5 = -1
                return r5
            L16:
                return r2
            L17:
                if (r0 != 0) goto L1a
                return r1
            L1a:
                int r0 = r5.resolvedPeriodIndex
                int r1 = r6.resolvedPeriodIndex
                int r0 = r0 - r1
                if (r0 == 0) goto L22
                return r0
            L22:
                long r0 = r5.resolvedPeriodTimeUs
                long r5 = r6.resolvedPeriodTimeUs
                int r5 = com.google.android.exoplayer2.util.Util.compareLong(r0, r5)
                return r5
        }

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(com.google.android.exoplayer2.ExoPlayerImplInternal.PendingMessageInfo r1) {
                r0 = this;
                com.google.android.exoplayer2.ExoPlayerImplInternal$PendingMessageInfo r1 = (com.google.android.exoplayer2.ExoPlayerImplInternal.PendingMessageInfo) r1
                int r0 = r0.compareTo2(r1)
                return r0
        }

        public void setResolvedPosition(int r1, long r2, java.lang.Object r4) {
                r0 = this;
                r0.resolvedPeriodIndex = r1
                r0.resolvedPeriodTimeUs = r2
                r0.resolvedPeriodUid = r4
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class PlaybackInfoUpdate {
        private int discontinuityReason;
        private com.google.android.exoplayer2.PlaybackInfo lastPlaybackInfo;
        private int operationAcks;
        private boolean positionDiscontinuity;

        private PlaybackInfoUpdate() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ PlaybackInfoUpdate(com.google.android.exoplayer2.ExoPlayerImplInternal.AnonymousClass1 r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public static /* synthetic */ int access$100(com.google.android.exoplayer2.ExoPlayerImplInternal.PlaybackInfoUpdate r0) {
                int r0 = r0.operationAcks
                return r0
        }

        public static /* synthetic */ boolean access$200(com.google.android.exoplayer2.ExoPlayerImplInternal.PlaybackInfoUpdate r0) {
                boolean r0 = r0.positionDiscontinuity
                return r0
        }

        public static /* synthetic */ int access$300(com.google.android.exoplayer2.ExoPlayerImplInternal.PlaybackInfoUpdate r0) {
                int r0 = r0.discontinuityReason
                return r0
        }

        public boolean hasPendingUpdate(com.google.android.exoplayer2.PlaybackInfo r4) {
                r3 = this;
                com.google.android.exoplayer2.PlaybackInfo r0 = r3.lastPlaybackInfo
                java.lang.String r1 = "ExoPlayerImplInternal"
                if (r4 == r0) goto L2e
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r2 = "hasPendingUpdate() oldState: "
                r0.<init>(r2)
                com.google.android.exoplayer2.PlaybackInfo r2 = r3.lastPlaybackInfo
                if (r2 == 0) goto L18
                int r2 = r2.playbackState
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                goto L1a
            L18:
                java.lang.String r2 = "null"
            L1a:
                r0.append(r2)
                java.lang.String r2 = " newState: "
                r0.append(r2)
                int r2 = r4.playbackState
                r0.append(r2)
                java.lang.String r0 = r0.toString()
                com.google.android.exoplayer2.util.Log.d(r1, r0)
            L2e:
                int r0 = r3.operationAcks
                if (r0 <= 0) goto L45
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r2 = "hasPendingUpdate() operationAcks: "
                r0.<init>(r2)
                int r2 = r3.operationAcks
                r0.append(r2)
                java.lang.String r0 = r0.toString()
                com.google.android.exoplayer2.util.Log.d(r1, r0)
            L45:
                boolean r0 = r3.positionDiscontinuity
                if (r0 == 0) goto L5c
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r2 = "hasPendingUpdate() positionDiscontinuity: "
                r0.<init>(r2)
                boolean r2 = r3.positionDiscontinuity
                r0.append(r2)
                java.lang.String r0 = r0.toString()
                com.google.android.exoplayer2.util.Log.d(r1, r0)
            L5c:
                com.google.android.exoplayer2.PlaybackInfo r0 = r3.lastPlaybackInfo
                if (r4 != r0) goto L6b
                int r4 = r3.operationAcks
                if (r4 > 0) goto L6b
                boolean r3 = r3.positionDiscontinuity
                if (r3 == 0) goto L69
                goto L6b
            L69:
                r3 = 0
                return r3
            L6b:
                r3 = 1
                return r3
        }

        public void incrementPendingOperationAcks(int r2) {
                r1 = this;
                int r0 = r1.operationAcks
                int r0 = r0 + r2
                r1.operationAcks = r0
                return
        }

        public void reset(com.google.android.exoplayer2.PlaybackInfo r1) {
                r0 = this;
                r0.lastPlaybackInfo = r1
                r1 = 0
                r0.operationAcks = r1
                r0.positionDiscontinuity = r1
                return
        }

        public void setPositionDiscontinuity(int r4) {
                r3 = this;
                boolean r0 = r3.positionDiscontinuity
                r1 = 1
                if (r0 == 0) goto L12
                int r0 = r3.discontinuityReason
                r2 = 4
                if (r0 == r2) goto L12
                if (r4 != r2) goto Ld
                goto Le
            Ld:
                r1 = 0
            Le:
                com.google.android.exoplayer2.util.Assertions.checkArgument(r1)
                return
            L12:
                r3.positionDiscontinuity = r1
                r3.discontinuityReason = r4
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class SeekPosition {
        public final com.google.android.exoplayer2.Timeline timeline;
        public final int windowIndex;
        public final long windowPositionUs;

        public SeekPosition(com.google.android.exoplayer2.Timeline r1, int r2, long r3) {
                r0 = this;
                r0.<init>()
                r0.timeline = r1
                r0.windowIndex = r2
                r0.windowPositionUs = r3
                return
        }
    }

    public ExoPlayerImplInternal(com.google.android.exoplayer2.Renderer[] r3, com.google.android.exoplayer2.trackselection.TrackSelector r4, com.google.android.exoplayer2.trackselection.TrackSelectorResult r5, com.google.android.exoplayer2.LoadControl r6, com.google.android.exoplayer2.AudioFadeControl r7, com.google.android.exoplayer2.upstream.BandwidthMeter r8, boolean r9, int r10, boolean r11, android.os.Handler r12, com.google.android.exoplayer2.util.Clock r13) {
            r2 = this;
            r2.<init>()
            r0 = 500(0x1f4, double:2.47E-321)
            r2.DEFAULT_RELEASE_TIMEOUT_MS = r0
            r0 = 10000000(0x989680, double:4.9406565E-317)
            r2.CROSSFADE_DURATION = r0
            r0 = 3
            r2.CROSSFADE_MODE = r0
            r0 = 2
            r2.CROSSFADE_LOGBASE = r0
            r0 = 10
            r2.CROSSFADE_POWBASE = r0
            r2.renderers = r3
            r2.trackSelector = r4
            r2.emptyTrackSelectorResult = r5
            r2.loadControl = r6
            r2.audioFadeControl = r7
            r2.bandwidthMeter = r8
            r2.playWhenReady = r9
            r2.repeatMode = r10
            r2.shuffleModeEnabled = r11
            r2.eventHandler = r12
            r2.clock = r13
            com.google.android.exoplayer2.MediaPeriodQueue r7 = new com.google.android.exoplayer2.MediaPeriodQueue
            r7.<init>()
            r2.queue = r7
            long r9 = r6.getBackBufferDurationUs()
            r2.backBufferDurationUs = r9
            boolean r6 = r6.retainBackBufferFromKeyframe()
            r2.retainBackBufferFromKeyframe = r6
            com.google.android.exoplayer2.SeekParameters r6 = com.google.android.exoplayer2.SeekParameters.DEFAULT
            r2.seekParameters = r6
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            com.google.android.exoplayer2.PlaybackInfo r5 = com.google.android.exoplayer2.PlaybackInfo.createDummy(r6, r5)
            r2.playbackInfo = r5
            com.google.android.exoplayer2.ExoPlayerImplInternal$PlaybackInfoUpdate r5 = new com.google.android.exoplayer2.ExoPlayerImplInternal$PlaybackInfoUpdate
            r6 = 0
            r5.<init>(r6)
            r2.playbackInfoUpdate = r5
            int r5 = r3.length
            com.google.android.exoplayer2.RendererCapabilities[] r5 = new com.google.android.exoplayer2.RendererCapabilities[r5]
            r2.rendererCapabilities = r5
            r5 = 0
            r6 = r5
        L5d:
            int r7 = r3.length
            if (r6 >= r7) goto L72
            r7 = r3[r6]
            r7.setIndex(r6)
            com.google.android.exoplayer2.RendererCapabilities[] r7 = r2.rendererCapabilities
            r9 = r3[r6]
            com.google.android.exoplayer2.RendererCapabilities r9 = r9.getCapabilities()
            r7[r6] = r9
            int r6 = r6 + 1
            goto L5d
        L72:
            com.google.android.exoplayer2.DefaultMediaClock r3 = new com.google.android.exoplayer2.DefaultMediaClock
            r3.<init>(r2, r13)
            r2.mediaClock = r3
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r2.pendingMessages = r3
            com.google.android.exoplayer2.Renderer[] r3 = new com.google.android.exoplayer2.Renderer[r5]
            r2.enabledRenderers = r3
            com.google.android.exoplayer2.Timeline$Window r3 = new com.google.android.exoplayer2.Timeline$Window
            r3.<init>()
            r2.window = r3
            com.google.android.exoplayer2.Timeline$Period r3 = new com.google.android.exoplayer2.Timeline$Period
            r3.<init>()
            r2.period = r3
            r4.init(r2, r8)
            android.os.HandlerThread r3 = new android.os.HandlerThread
            java.lang.String r4 = "ExoPlayerImplInternal:Handler"
            r6 = -16
            r3.<init>(r4, r6)
            r2.internalPlaybackThread = r3
            r3.start()
            android.os.Looper r3 = r3.getLooper()
            com.google.android.exoplayer2.util.HandlerWrapper r3 = r13.createHandler(r3, r2)
            r2.handler = r3
            r3 = 1
            r2.deliverPendingMessageAtStartPositionRequired = r3
            r2.shouldStartCrossFade = r5
            r2.shouldDisplayFadeInMetadata = r5
            return
    }

    public static /* synthetic */ void a(com.google.android.exoplayer2.ExoPlayerImplInternal r0, com.google.android.exoplayer2.PlayerMessage r1) {
            r0.lambda$sendMessageToTargetThread$0(r1)
            return
    }

    private com.google.android.exoplayer2.PlaybackInfo copyWithNewPosition(com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r10, long r11, long r13) {
            r9 = this;
            r0 = 1
            r9.deliverPendingMessageAtStartPositionRequired = r0
            com.google.android.exoplayer2.PlaybackInfo r1 = r9.playbackInfo
            long r7 = r9.getTotalBufferedDurationUs()
            r2 = r10
            r3 = r11
            r5 = r13
            com.google.android.exoplayer2.PlaybackInfo r9 = r1.copyWithNewPosition(r2, r3, r5, r7)
            return r9
    }

    private void deliverMessage(com.google.android.exoplayer2.PlayerMessage r4) throws com.google.android.exoplayer2.ExoPlaybackException {
            r3 = this;
            boolean r3 = r4.isCanceled()
            if (r3 == 0) goto L7
            return
        L7:
            r3 = 1
            com.google.android.exoplayer2.PlayerMessage$Target r0 = r4.getTarget()     // Catch: java.lang.Throwable -> L1b
            int r1 = r4.getType()     // Catch: java.lang.Throwable -> L1b
            java.lang.Object r2 = r4.getPayload()     // Catch: java.lang.Throwable -> L1b
            r0.handleMessage(r1, r2)     // Catch: java.lang.Throwable -> L1b
            r4.markAsProcessed(r3)
            return
        L1b:
            r0 = move-exception
            r4.markAsProcessed(r3)
            throw r0
    }

    private void disableRenderer(com.google.android.exoplayer2.Renderer r3) throws com.google.android.exoplayer2.ExoPlaybackException {
            r2 = this;
            java.lang.Class r0 = r3.getClass()
            java.lang.String r0 = r0.getSimpleName()
            java.lang.String r1 = "disableRenderer() renderer: "
            java.lang.String r0 = r1.concat(r0)
            java.lang.String r1 = "ExoPlayerImplInternal"
            com.google.android.exoplayer2.util.Log.d(r1, r0)
            com.google.android.exoplayer2.DefaultMediaClock r0 = r2.mediaClock
            r0.onRendererDisabled(r3)
            r2.ensureStopped(r3)
            r3.disable()
            return
    }

    private void doSomeWork() throws com.google.android.exoplayer2.ExoPlaybackException, java.io.IOException {
            r16 = this;
            r0 = r16
            com.google.android.exoplayer2.util.Clock r1 = r0.clock
            long r1 = r1.uptimeMillis()
            r0.updatePeriods()
            com.google.android.exoplayer2.PlaybackInfo r3 = r0.playbackInfo
            int r3 = r3.playbackState
            r5 = 1
            if (r3 == r5) goto L15
            r6 = 4
            if (r3 != r6) goto L18
        L15:
            r11 = 2
            goto L15a
        L18:
            com.google.android.exoplayer2.MediaPeriodQueue r3 = r0.queue
            com.google.android.exoplayer2.MediaPeriodHolder r3 = r3.getPlayingPeriod()
            r7 = 10
            if (r3 != 0) goto L26
            r0.scheduleNextWork(r1, r7)
            return
        L26:
            java.lang.String r9 = "doSomeWork"
            com.google.android.exoplayer2.util.TraceUtil.beginSection(r9)
            r0.updatePlaybackPositions()
            boolean r9 = r3.prepared
            r10 = 1000(0x3e8, double:4.94E-321)
            r12 = 0
            if (r9 == 0) goto Lae
            long r13 = android.os.SystemClock.elapsedRealtime()
            long r13 = r13 * r10
            com.google.android.exoplayer2.source.MediaPeriod r9 = r3.mediaPeriod
            com.google.android.exoplayer2.PlaybackInfo r15 = r0.playbackInfo
            long r10 = r15.positionUs
            long r7 = r0.backBufferDurationUs
            long r10 = r10 - r7
            boolean r7 = r0.retainBackBufferFromKeyframe
            r9.discardBuffer(r10, r7)
            r8 = r5
            r9 = r8
            r7 = r12
        L4b:
            com.google.android.exoplayer2.Renderer[] r10 = r0.renderers
            int r11 = r10.length
            if (r7 >= r11) goto Lab
            r10 = r10[r7]
            int r11 = r10.getState()
            if (r11 != 0) goto L59
            goto La7
        L59:
            long r4 = r0.rendererPositionUs
            r10.render(r4, r13)
            if (r8 == 0) goto L68
            boolean r4 = r10.isEnded()
            if (r4 == 0) goto L68
            r8 = 1
            goto L69
        L68:
            r8 = r12
        L69:
            com.google.android.exoplayer2.source.SampleStream[] r4 = r3.sampleStreams
            r4 = r4[r7]
            com.google.android.exoplayer2.source.SampleStream r5 = r10.getStream()
            if (r4 == r5) goto L75
            r4 = 1
            goto L76
        L75:
            r4 = r12
        L76:
            if (r4 != 0) goto L86
            com.google.android.exoplayer2.MediaPeriodHolder r5 = r3.getNext()
            if (r5 == 0) goto L86
            boolean r5 = r10.hasReadStreamToEnd()
            if (r5 == 0) goto L86
            r5 = 1
            goto L87
        L86:
            r5 = r12
        L87:
            if (r4 != 0) goto L9a
            if (r5 != 0) goto L9a
            boolean r4 = r10.isReady()
            if (r4 != 0) goto L9a
            boolean r4 = r10.isEnded()
            if (r4 == 0) goto L98
            goto L9a
        L98:
            r4 = r12
            goto L9b
        L9a:
            r4 = 1
        L9b:
            if (r9 == 0) goto La1
            if (r4 == 0) goto La1
            r9 = 1
            goto La2
        La1:
            r9 = r12
        La2:
            if (r4 != 0) goto La7
            r10.maybeThrowStreamError()
        La7:
            int r7 = r7 + 1
            r5 = 1
            goto L4b
        Lab:
            r5 = r8
            r15 = r9
            goto Lb5
        Lae:
            com.google.android.exoplayer2.source.MediaPeriod r4 = r3.mediaPeriod
            r4.maybeThrowPrepareError()
            r5 = 1
            r15 = 1
        Lb5:
            com.google.android.exoplayer2.MediaPeriodInfo r4 = r3.info
            long r7 = r4.durationUs
            r4 = 3
            if (r5 == 0) goto Ldf
            boolean r5 = r3.prepared
            if (r5 == 0) goto Ldf
            r9 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r5 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r5 == 0) goto Ld1
            com.google.android.exoplayer2.PlaybackInfo r5 = r0.playbackInfo
            long r9 = r5.positionUs
            int r5 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r5 > 0) goto Ldf
        Ld1:
            com.google.android.exoplayer2.MediaPeriodInfo r3 = r3.info
            boolean r3 = r3.isFinal
            if (r3 == 0) goto Ldf
            r0.setState(r6)
            r0.stopRenderers()
        Ldd:
            r11 = 2
            goto L116
        Ldf:
            com.google.android.exoplayer2.PlaybackInfo r3 = r0.playbackInfo
            int r3 = r3.playbackState
            r11 = 2
            if (r3 != r11) goto Lf7
            boolean r3 = r0.shouldTransitionToReadyState(r15)
            if (r3 == 0) goto Lf7
            r0.setState(r4)
            boolean r3 = r0.playWhenReady
            if (r3 == 0) goto Ldd
            r0.startRenderers()
            goto Ldd
        Lf7:
            com.google.android.exoplayer2.PlaybackInfo r3 = r0.playbackInfo
            int r3 = r3.playbackState
            if (r3 != r4) goto Ldd
            com.google.android.exoplayer2.Renderer[] r3 = r0.enabledRenderers
            int r3 = r3.length
            if (r3 != 0) goto L109
            boolean r3 = r0.isTimelineReady()
            if (r3 == 0) goto L10b
            goto Ldd
        L109:
            if (r15 != 0) goto Ldd
        L10b:
            boolean r3 = r0.playWhenReady
            r0.rebuffering = r3
            r11 = 2
            r0.setState(r11)
            r0.stopRenderers()
        L116:
            com.google.android.exoplayer2.PlaybackInfo r3 = r0.playbackInfo
            int r3 = r3.playbackState
            if (r3 != r11) goto L129
            com.google.android.exoplayer2.Renderer[] r3 = r0.enabledRenderers
            int r5 = r3.length
        L11f:
            if (r12 >= r5) goto L129
            r7 = r3[r12]
            r7.maybeThrowStreamError()
            int r12 = r12 + 1
            goto L11f
        L129:
            boolean r3 = r0.playWhenReady
            if (r3 == 0) goto L137
            com.google.android.exoplayer2.PlaybackInfo r3 = r0.playbackInfo
            int r3 = r3.playbackState
            if (r3 == r4) goto L134
            goto L137
        L134:
            r3 = 10
            goto L13f
        L137:
            com.google.android.exoplayer2.PlaybackInfo r3 = r0.playbackInfo
            int r3 = r3.playbackState
            r11 = 2
            if (r3 != r11) goto L143
            goto L134
        L13f:
            r0.scheduleNextWork(r1, r3)
            goto L156
        L143:
            com.google.android.exoplayer2.Renderer[] r4 = r0.enabledRenderers
            int r4 = r4.length
            if (r4 == 0) goto L150
            if (r3 == r6) goto L150
            r3 = 1000(0x3e8, double:4.94E-321)
            r0.scheduleNextWork(r1, r3)
            goto L156
        L150:
            com.google.android.exoplayer2.util.HandlerWrapper r0 = r0.handler
            r11 = 2
            r0.removeMessages(r11)
        L156:
            com.google.android.exoplayer2.util.TraceUtil.endSection()
            return
        L15a:
            com.google.android.exoplayer2.util.HandlerWrapper r0 = r0.handler
            r0.removeMessages(r11)
            return
    }

    private void enableRenderer(com.google.android.exoplayer2.MediaPeriodHolder r18, int r19, boolean r20, int r21) throws com.google.android.exoplayer2.ExoPlaybackException {
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            r3 = r20
            r4 = r21
            com.google.android.exoplayer2.Renderer[] r5 = r0.renderers
            r6 = r5[r2]
            com.google.android.exoplayer2.Renderer[] r5 = r0.enabledRenderers
            r5[r4] = r6
            int r5 = r6.getState()
            java.lang.String r7 = " enabledRendererIdx: "
            java.lang.String r8 = " wasEnabled: "
            java.lang.String r9 = "enableRenderer() idx: "
            java.lang.String r10 = "ExoPlayerImplInternal"
            if (r5 != 0) goto L8d
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r9)
            r5.append(r2)
            r5.append(r8)
            r5.append(r3)
            r5.append(r7)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            com.google.android.exoplayer2.util.Log.d(r10, r4)
            com.google.android.exoplayer2.trackselection.TrackSelectorResult r4 = r1.getTrackSelectorResult()
            com.google.android.exoplayer2.RendererConfiguration[] r5 = r4.rendererConfigurations
            r7 = r5[r2]
            com.google.android.exoplayer2.trackselection.TrackSelectionArray r4 = r4.selections
            com.google.android.exoplayer2.trackselection.TrackSelection r4 = r4.get(r2)
            com.google.android.exoplayer2.Format[] r8 = getFormats(r4)
            boolean r4 = r0.playWhenReady
            r5 = 0
            r9 = 1
            if (r4 == 0) goto L5c
            com.google.android.exoplayer2.PlaybackInfo r4 = r0.playbackInfo
            int r4 = r4.playbackState
            r10 = 3
            if (r4 != r10) goto L5c
            r4 = r9
            goto L5d
        L5c:
            r4 = r5
        L5d:
            if (r3 != 0) goto L63
            if (r4 == 0) goto L63
            r14 = r9
            goto L64
        L63:
            r14 = r5
        L64:
            com.google.android.exoplayer2.source.SampleStream[] r3 = r1.sampleStreams
            r9 = r3[r2]
            java.lang.Object r2 = r1.uid
            boolean r3 = r2 instanceof java.lang.Long
            if (r3 == 0) goto L76
            java.lang.Long r2 = (java.lang.Long) r2
            long r2 = r2.longValue()
        L74:
            r10 = r2
            goto L79
        L76:
            r2 = 0
            goto L74
        L79:
            long r12 = r0.rendererPositionUs
            long r15 = r1.getRendererOffset()
            r6.enable(r7, r8, r9, r10, r12, r14, r15)
            com.google.android.exoplayer2.DefaultMediaClock r0 = r0.mediaClock
            r0.onRendererEnabled(r6)
            if (r4 == 0) goto L8c
            r6.start()
        L8c:
            return
        L8d:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r9)
            r1.append(r2)
            r1.append(r8)
            r1.append(r3)
            r1.append(r7)
            r1.append(r4)
            java.lang.String r2 = " currentState: "
            r1.append(r2)
            int r2 = r6.getState()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            com.google.android.exoplayer2.util.Log.d(r10, r1)
            com.google.android.exoplayer2.DefaultMediaClock r0 = r0.mediaClock
            r0.onRendererEnabled(r6)
            return
    }

    private void enableRenderers(com.google.android.exoplayer2.MediaPeriodHolder r6, boolean[] r7, int r8) throws com.google.android.exoplayer2.ExoPlaybackException {
            r5 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "enableRenderers() IN totalEnabledRendererCount: "
            r0.<init>(r1)
            r0.append(r8)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "ExoPlayerImplInternal"
            com.google.android.exoplayer2.util.Log.d(r1, r0)
            com.google.android.exoplayer2.Renderer[] r8 = new com.google.android.exoplayer2.Renderer[r8]
            r5.enabledRenderers = r8
            com.google.android.exoplayer2.trackselection.TrackSelectorResult r8 = r6.getTrackSelectorResult()
            r0 = 0
            r2 = r0
        L1d:
            com.google.android.exoplayer2.Renderer[] r3 = r5.renderers
            int r3 = r3.length
            if (r2 >= r3) goto L54
            boolean r3 = r8.isRendererEnabled(r2)
            if (r3 != 0) goto L51
            com.google.android.exoplayer2.Renderer[] r3 = r5.renderers
            r3 = r3[r2]
            int r3 = r3.getState()
            if (r3 != 0) goto L51
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "enableRenderers() calling reset on DISABLED rendererIdx: "
            r3.<init>(r4)
            r3.append(r2)
            java.lang.String r3 = r3.toString()
            com.google.android.exoplayer2.util.Log.d(r1, r3)
            com.google.android.exoplayer2.Renderer[] r3 = r5.renderers
            r3 = r3[r2]
            r3.getMediaClock()
            com.google.android.exoplayer2.Renderer[] r3 = r5.renderers
            r3 = r3[r2]
            r3.reset()
        L51:
            int r2 = r2 + 1
            goto L1d
        L54:
            r2 = r0
        L55:
            com.google.android.exoplayer2.Renderer[] r3 = r5.renderers
            int r3 = r3.length
            if (r0 >= r3) goto L8d
            boolean r3 = r8.isRendererEnabled(r0)
            if (r3 == 0) goto L8a
            java.lang.String r3 = "enableRenderers() ENABLING rendererIdx: "
            java.lang.String r4 = " wasEnabled: "
            java.lang.StringBuilder r3 = J3.C1334e.c(r0, r3, r4)
            boolean r4 = r7[r0]
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            com.google.android.exoplayer2.util.Log.d(r1, r3)
            boolean r3 = r7[r0]
            int r4 = r2 + 1
            r5.enableRenderer(r6, r0, r3, r2)
            com.google.android.exoplayer2.Renderer[] r2 = r5.renderers
            r2 = r2[r0]
            int r2 = r2.getTrackType()
            r3 = 1
            if (r2 != r3) goto L89
            r6.setRendererIdx(r0)
        L89:
            r2 = r4
        L8a:
            int r0 = r0 + 1
            goto L55
        L8d:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "enableRenderers() OUT enabledRendererCount: "
            r5.<init>(r6)
            r5.append(r2)
            java.lang.String r5 = r5.toString()
            com.google.android.exoplayer2.util.Log.d(r1, r5)
            return
    }

    private void ensureStopped(com.google.android.exoplayer2.Renderer r2) throws com.google.android.exoplayer2.ExoPlaybackException {
            r1 = this;
            int r1 = r2.getState()
            r0 = 2
            if (r1 != r0) goto La
            r2.stop()
        La:
            return
    }

    private java.lang.String getExoPlaybackExceptionMessage(com.google.android.exoplayer2.ExoPlaybackException r3) {
            r2 = this;
            int r0 = r3.type
            r1 = 1
            if (r0 == r1) goto L8
            java.lang.String r2 = "Playback error."
            return r2
        L8:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Renderer error: index="
            r0.<init>(r1)
            int r1 = r3.rendererIndex
            r0.append(r1)
            java.lang.String r1 = ", type="
            r0.append(r1)
            com.google.android.exoplayer2.Renderer[] r2 = r2.renderers
            int r1 = r3.rendererIndex
            r2 = r2[r1]
            int r2 = r2.getTrackType()
            java.lang.String r2 = com.google.android.exoplayer2.util.Util.getTrackTypeString(r2)
            r0.append(r2)
            java.lang.String r2 = ", format="
            r0.append(r2)
            com.google.android.exoplayer2.Format r2 = r3.rendererFormat
            r0.append(r2)
            java.lang.String r2 = ", rendererSupport="
            r0.append(r2)
            int r2 = r3.rendererFormatSupport
            java.lang.String r2 = com.google.android.exoplayer2.RendererCapabilities.getFormatSupportString(r2)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    private static com.google.android.exoplayer2.Format[] getFormats(com.google.android.exoplayer2.trackselection.TrackSelection r4) {
            r0 = 0
            if (r4 == 0) goto L8
            int r1 = r4.length()
            goto L9
        L8:
            r1 = r0
        L9:
            com.google.android.exoplayer2.Format[] r2 = new com.google.android.exoplayer2.Format[r1]
        Lb:
            if (r0 >= r1) goto L16
            com.google.android.exoplayer2.Format r3 = r4.getFormat(r0)
            r2[r0] = r3
            int r0 = r0 + 1
            goto Lb
        L16:
            return r2
    }

    private long getMaxRendererReadPositionUs() {
            r9 = this;
            com.google.android.exoplayer2.MediaPeriodQueue r0 = r9.queue
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r0.getReadingPeriod()
            if (r0 != 0) goto Lb
            r0 = 0
            return r0
        Lb:
            long r1 = r0.getRendererOffset()
            boolean r3 = r0.prepared
            if (r3 != 0) goto L14
            return r1
        L14:
            r3 = 0
        L15:
            com.google.android.exoplayer2.Renderer[] r4 = r9.renderers
            int r5 = r4.length
            if (r3 >= r5) goto L47
            r4 = r4[r3]
            int r4 = r4.getState()
            if (r4 == 0) goto L44
            com.google.android.exoplayer2.Renderer[] r4 = r9.renderers
            r4 = r4[r3]
            com.google.android.exoplayer2.source.SampleStream r4 = r4.getStream()
            com.google.android.exoplayer2.source.SampleStream[] r5 = r0.sampleStreams
            r5 = r5[r3]
            if (r4 == r5) goto L31
            goto L44
        L31:
            com.google.android.exoplayer2.Renderer[] r4 = r9.renderers
            r4 = r4[r3]
            long r4 = r4.getReadingPositionUs()
            r6 = -9223372036854775808
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 != 0) goto L40
            return r6
        L40:
            long r1 = java.lang.Math.max(r4, r1)
        L44:
            int r3 = r3 + 1
            goto L15
        L47:
            return r1
    }

    private android.util.Pair<java.lang.Object, java.lang.Long> getPeriodPosition(com.google.android.exoplayer2.Timeline r7, int r8, long r9) {
            r6 = this;
            com.google.android.exoplayer2.Timeline$Window r1 = r6.window
            com.google.android.exoplayer2.Timeline$Period r2 = r6.period
            r0 = r7
            r3 = r8
            r4 = r9
            android.util.Pair r6 = r0.getPeriodPosition(r1, r2, r3, r4)
            return r6
    }

    private long getTotalBufferedDurationUs() {
            r2 = this;
            com.google.android.exoplayer2.PlaybackInfo r0 = r2.playbackInfo
            long r0 = r0.bufferedPositionUs
            long r0 = r2.getTotalBufferedDurationUs(r0)
            return r0
    }

    private long getTotalBufferedDurationUs(long r6) {
            r5 = this;
            com.google.android.exoplayer2.MediaPeriodQueue r0 = r5.queue
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r0.getLoadingPeriod()
            r1 = 0
            if (r0 != 0) goto Lb
            return r1
        Lb:
            long r3 = r5.rendererPositionUs
            long r3 = r0.toPeriodTime(r3)
            long r6 = r6 - r3
            long r5 = java.lang.Math.max(r1, r6)
            return r5
    }

    private void handleContinueLoadingRequested(com.google.android.exoplayer2.source.MediaPeriod r3) {
            r2 = this;
            com.google.android.exoplayer2.MediaPeriodQueue r0 = r2.queue
            boolean r3 = r0.isLoading(r3)
            if (r3 != 0) goto L9
            return
        L9:
            com.google.android.exoplayer2.MediaPeriodQueue r3 = r2.queue
            long r0 = r2.rendererPositionUs
            r3.reevaluateBuffer(r0)
            r2.maybeContinueLoading()
            return
    }

    private void handleLoadingMediaPeriodChanged(boolean r6) {
            r5 = this;
            com.google.android.exoplayer2.MediaPeriodQueue r0 = r5.queue
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r0.getLoadingPeriod()
            if (r0 != 0) goto Ld
            com.google.android.exoplayer2.PlaybackInfo r1 = r5.playbackInfo
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r1 = r1.periodId
            goto L11
        Ld:
            com.google.android.exoplayer2.MediaPeriodInfo r1 = r0.info
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r1 = r1.f52481id
        L11:
            com.google.android.exoplayer2.PlaybackInfo r2 = r5.playbackInfo
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r2 = r2.loadingMediaPeriodId
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L23
            com.google.android.exoplayer2.PlaybackInfo r3 = r5.playbackInfo
            com.google.android.exoplayer2.PlaybackInfo r1 = r3.copyWithLoadingMediaPeriodId(r1)
            r5.playbackInfo = r1
        L23:
            com.google.android.exoplayer2.PlaybackInfo r1 = r5.playbackInfo
            if (r0 != 0) goto L2a
            long r3 = r1.positionUs
            goto L2e
        L2a:
            long r3 = r0.getBufferedPositionUs()
        L2e:
            r1.bufferedPositionUs = r3
            com.google.android.exoplayer2.PlaybackInfo r1 = r5.playbackInfo
            long r3 = r5.getTotalBufferedDurationUs()
            r1.totalBufferedDurationUs = r3
            if (r2 == 0) goto L3c
            if (r6 == 0) goto L4d
        L3c:
            if (r0 == 0) goto L4d
            boolean r6 = r0.prepared
            if (r6 == 0) goto L4d
            com.google.android.exoplayer2.source.TrackGroupArray r6 = r0.getTrackGroups()
            com.google.android.exoplayer2.trackselection.TrackSelectorResult r0 = r0.getTrackSelectorResult()
            r5.updateLoadControlTrackSelection(r6, r0)
        L4d:
            return
    }

    private void handlePeriodPrepared(com.google.android.exoplayer2.source.MediaPeriod r5) throws com.google.android.exoplayer2.ExoPlaybackException {
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "handlePeriodPrepared() called with: mediaPeriod = ["
            r0.<init>(r1)
            r0.append(r5)
            java.lang.String r1 = "]"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "ExoPlayerImplInternal"
            com.google.android.exoplayer2.util.Log.d(r1, r0)
            com.google.android.exoplayer2.MediaPeriodQueue r0 = r4.queue
            boolean r5 = r0.isLoading(r5)
            if (r5 != 0) goto L21
            return
        L21:
            com.google.android.exoplayer2.MediaPeriodQueue r5 = r4.queue
            com.google.android.exoplayer2.MediaPeriodHolder r5 = r5.getLoadingPeriod()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "handlePeriodPrepared() IN periodUid: "
            r0.<init>(r2)
            java.lang.Object r2 = r5.uid
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            com.google.android.exoplayer2.util.Log.d(r1, r0)
            com.google.android.exoplayer2.DefaultMediaClock r0 = r4.mediaClock
            com.google.android.exoplayer2.PlaybackParameters r0 = r0.getPlaybackParameters()
            float r0 = r0.speed
            com.google.android.exoplayer2.PlaybackInfo r2 = r4.playbackInfo
            com.google.android.exoplayer2.Timeline r2 = r2.timeline
            r5.handlePrepared(r0, r2)
            com.google.android.exoplayer2.source.TrackGroupArray r0 = r5.getTrackGroups()
            com.google.android.exoplayer2.trackselection.TrackSelectorResult r2 = r5.getTrackSelectorResult()
            r4.updateLoadControlTrackSelection(r0, r2)
            com.google.android.exoplayer2.MediaPeriodQueue r0 = r4.queue
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r0.getPlayingPeriod()
            if (r5 != r0) goto L68
            com.google.android.exoplayer2.MediaPeriodInfo r0 = r5.info
            long r2 = r0.startPositionUs
            r4.resetRendererPosition(r2)
            r0 = 0
            r2 = 1
            r4.updatePlayingPeriodRenderers(r0, r2)
        L68:
            r4.maybeContinueLoading()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "handlePeriodPrepare() OUT periodUid: "
            r4.<init>(r0)
            java.lang.Object r5 = r5.uid
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            com.google.android.exoplayer2.util.Log.d(r1, r4)
            return
    }

    private void handlePlaybackParameters(com.google.android.exoplayer2.PlaybackParameters r4, boolean r5) throws com.google.android.exoplayer2.ExoPlaybackException {
            r3 = this;
            android.os.Handler r0 = r3.eventHandler
            r1 = 1
            r2 = 0
            android.os.Message r5 = r0.obtainMessage(r1, r5, r2, r4)
            r5.sendToTarget()
            float r5 = r4.speed
            r3.updateTrackSelectionPlaybackSpeed(r5)
            com.google.android.exoplayer2.Renderer[] r3 = r3.renderers
            int r5 = r3.length
        L13:
            if (r2 >= r5) goto L21
            r0 = r3[r2]
            if (r0 == 0) goto L1e
            float r1 = r4.speed
            r0.setOperatingRate(r1)
        L1e:
            int r2 = r2 + 1
            goto L13
        L21:
            return
    }

    private void handleSourceInfoRefreshEndedPlayback() {
            r7 = this;
            com.google.android.exoplayer2.PlaybackInfo r0 = r7.playbackInfo
            int r0 = r0.playbackState
            r1 = 1
            if (r0 == r1) goto Lb
            r0 = 4
            r7.setState(r0)
        Lb:
            r5 = 0
            r6 = 1
            r2 = 0
            r3 = 0
            r4 = 1
            r1 = r7
            r1.resetInternal(r2, r3, r4, r5, r6)
            return
    }

    private void handleSourceInfoRefreshed(com.google.android.exoplayer2.ExoPlayerImplInternal.MediaSourceRefreshInfo r12) throws com.google.android.exoplayer2.ExoPlaybackException {
            r11 = this;
            com.google.android.exoplayer2.source.MediaSource r0 = r12.source
            com.google.android.exoplayer2.source.MediaSource r1 = r11.mediaSource
            if (r0 == r1) goto L7
            return
        L7:
            com.google.android.exoplayer2.ExoPlayerImplInternal$PlaybackInfoUpdate r0 = r11.playbackInfoUpdate
            int r1 = r11.pendingPrepareCount
            r0.incrementPendingOperationAcks(r1)
            r0 = 0
            r11.pendingPrepareCount = r0
            com.google.android.exoplayer2.PlaybackInfo r1 = r11.playbackInfo
            com.google.android.exoplayer2.Timeline r1 = r1.timeline
            com.google.android.exoplayer2.Timeline r12 = r12.timeline
            com.google.android.exoplayer2.MediaPeriodQueue r2 = r11.queue
            r2.setTimeline(r12)
            com.google.android.exoplayer2.PlaybackInfo r2 = r11.playbackInfo
            com.google.android.exoplayer2.PlaybackInfo r2 = r2.copyWithTimeline(r12)
            r11.playbackInfo = r2
            r11.resolvePendingMessagePositions()
            com.google.android.exoplayer2.PlaybackInfo r2 = r11.playbackInfo
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r2 = r2.periodId
            boolean r3 = r2.isAd()
            if (r3 == 0) goto L36
            com.google.android.exoplayer2.PlaybackInfo r3 = r11.playbackInfo
            long r3 = r3.contentPositionUs
            goto L3a
        L36:
            com.google.android.exoplayer2.PlaybackInfo r3 = r11.playbackInfo
            long r3 = r3.positionUs
        L3a:
            com.google.android.exoplayer2.ExoPlayerImplInternal$SeekPosition r5 = r11.pendingInitialSeekPosition
            if (r5 == 0) goto L60
            r12 = 1
            android.util.Pair r12 = r11.resolveSeekPosition(r5, r12)
            r1 = 0
            r11.pendingInitialSeekPosition = r1
            if (r12 != 0) goto L4c
            r11.handleSourceInfoRefreshEndedPlayback()
            return
        L4c:
            java.lang.Object r1 = r12.second
            java.lang.Long r1 = (java.lang.Long) r1
            long r1 = r1.longValue()
            com.google.android.exoplayer2.MediaPeriodQueue r5 = r11.queue
            java.lang.Object r12 = r12.first
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r12 = r5.resolveMediaPeriodIdForAds(r12, r1)
        L5c:
            r6 = r12
            r9 = r1
            goto Lf0
        L60:
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 != 0) goto L9c
            boolean r7 = r12.isEmpty()
            if (r7 != 0) goto L9c
            boolean r1 = r11.shuffleModeEnabled
            int r1 = r12.getFirstWindowIndex(r1)
            android.util.Pair r12 = r11.getPeriodPosition(r12, r1, r5)
            com.google.android.exoplayer2.MediaPeriodQueue r1 = r11.queue
            java.lang.Object r2 = r12.first
            java.lang.Object r5 = r12.second
            java.lang.Long r5 = (java.lang.Long) r5
            long r5 = r5.longValue()
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r1 = r1.resolveMediaPeriodIdForAds(r2, r5)
            boolean r2 = r1.isAd()
            if (r2 != 0) goto L98
            java.lang.Object r12 = r12.second
            java.lang.Long r12 = (java.lang.Long) r12
            long r5 = r12.longValue()
            goto L99
        L98:
            r5 = r3
        L99:
            r9 = r5
            r6 = r1
            goto Lf0
        L9c:
            java.lang.Object r7 = r2.periodUid
            int r7 = r12.getIndexOfPeriod(r7)
            r8 = -1
            if (r7 != r8) goto Lce
            java.lang.Object r2 = r2.periodUid
            java.lang.Object r1 = r11.resolveSubsequentPeriod(r2, r1, r12)
            if (r1 != 0) goto Lb1
            r11.handleSourceInfoRefreshEndedPlayback()
            return
        Lb1:
            com.google.android.exoplayer2.Timeline$Period r2 = r11.period
            com.google.android.exoplayer2.Timeline$Period r1 = r12.getPeriodByUid(r1, r2)
            int r1 = r1.windowIndex
            android.util.Pair r12 = r11.getPeriodPosition(r12, r1, r5)
            java.lang.Object r1 = r12.second
            java.lang.Long r1 = (java.lang.Long) r1
            long r1 = r1.longValue()
            com.google.android.exoplayer2.MediaPeriodQueue r5 = r11.queue
            java.lang.Object r12 = r12.first
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r12 = r5.resolveMediaPeriodIdForAds(r12, r1)
            goto L5c
        Lce:
            com.google.android.exoplayer2.MediaPeriodQueue r12 = r11.queue
            com.google.android.exoplayer2.PlaybackInfo r1 = r11.playbackInfo
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r1 = r1.periodId
            java.lang.Object r1 = r1.periodUid
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r12 = r12.resolveMediaPeriodIdForAds(r1, r3)
            com.google.android.exoplayer2.PlaybackInfo r1 = r11.playbackInfo
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r1 = r1.periodId
            boolean r1 = r1.isAd()
            if (r1 != 0) goto Lee
            boolean r1 = r12.isAd()
            if (r1 != 0) goto Lee
            com.google.android.exoplayer2.PlaybackInfo r12 = r11.playbackInfo
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r12 = r12.periodId
        Lee:
            r6 = r12
            r9 = r3
        Lf0:
            com.google.android.exoplayer2.PlaybackInfo r12 = r11.playbackInfo
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r12 = r12.periodId
            boolean r12 = r12.equals(r6)
            if (r12 == 0) goto L111
            int r12 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
            if (r12 != 0) goto L111
            com.google.android.exoplayer2.MediaPeriodQueue r12 = r11.queue
            long r1 = r11.rendererPositionUs
            long r3 = r11.getMaxRendererReadPositionUs()
            boolean r12 = r12.updateQueuedPeriods(r1, r3)
            if (r12 != 0) goto L10f
            r11.seekToCurrentPosition(r0)
        L10f:
            r5 = r11
            goto L14d
        L111:
            com.google.android.exoplayer2.MediaPeriodQueue r12 = r11.queue
            com.google.android.exoplayer2.MediaPeriodHolder r12 = r12.getPlayingPeriod()
            if (r12 == 0) goto L138
        L119:
            com.google.android.exoplayer2.MediaPeriodHolder r1 = r12.getNext()
            if (r1 == 0) goto L138
            com.google.android.exoplayer2.MediaPeriodHolder r12 = r12.getNext()
            com.google.android.exoplayer2.MediaPeriodInfo r1 = r12.info
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r1 = r1.f52481id
            boolean r1 = r1.equals(r6)
            if (r1 == 0) goto L119
            com.google.android.exoplayer2.MediaPeriodQueue r1 = r11.queue
            com.google.android.exoplayer2.MediaPeriodInfo r2 = r12.info
            com.google.android.exoplayer2.MediaPeriodInfo r1 = r1.getUpdatedMediaPeriodInfo(r2)
            r12.info = r1
            goto L119
        L138:
            boolean r12 = r6.isAd()
            if (r12 == 0) goto L141
            r1 = 0
            goto L142
        L141:
            r1 = r9
        L142:
            long r7 = r11.seekToPeriodPosition(r6, r1)
            r5 = r11
            com.google.android.exoplayer2.PlaybackInfo r11 = r5.copyWithNewPosition(r6, r7, r9)
            r5.playbackInfo = r11
        L14d:
            r5.handleLoadingMediaPeriodChanged(r0)
            return
    }

    private boolean hasReadingPeriodFinishedReading() {
            r6 = this;
            com.google.android.exoplayer2.MediaPeriodQueue r0 = r6.queue
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r0.getReadingPeriod()
            boolean r1 = r0.prepared
            r2 = 0
            if (r1 != 0) goto Lc
            return r2
        Lc:
            r1 = r2
        Ld:
            com.google.android.exoplayer2.Renderer[] r3 = r6.renderers
            int r4 = r3.length
            if (r1 >= r4) goto L2b
            r3 = r3[r1]
            com.google.android.exoplayer2.source.SampleStream[] r4 = r0.sampleStreams
            r4 = r4[r1]
            com.google.android.exoplayer2.source.SampleStream r5 = r3.getStream()
            if (r5 != r4) goto L2a
            if (r4 == 0) goto L27
            boolean r3 = r3.hasReadStreamToEnd()
            if (r3 != 0) goto L27
            goto L2a
        L27:
            int r1 = r1 + 1
            goto Ld
        L2a:
            return r2
        L2b:
            r6 = 1
            return r6
    }

    private void invalidateMediaPeriodQueueInternal() throws com.google.android.exoplayer2.ExoPlaybackException {
            r4 = this;
            com.google.android.exoplayer2.MediaPeriodQueue r0 = r4.queue
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r0.getPlayingPeriod()
            r1 = 0
            if (r0 != 0) goto Lb
            r0 = r1
            goto L15
        Lb:
            com.google.android.exoplayer2.MediaPeriodQueue r0 = r4.queue
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r0.getPlayingPeriod()
            com.google.android.exoplayer2.MediaPeriodInfo r0 = r0.info
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r0 = r0.f52481id
        L15:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "invalidateMediaPeriodQueueInternal() periodUid: "
            r2.<init>(r3)
            if (r0 != 0) goto L1f
            goto L21
        L1f:
            java.lang.Object r1 = r0.periodUid
        L21:
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            java.lang.String r2 = "ExoPlayerImplInternal"
            com.google.android.exoplayer2.util.Log.d(r2, r1)
            if (r0 != 0) goto L30
            return
        L30:
            boolean r1 = r4.playWhenReady
            if (r1 == 0) goto L37
            r4.stopRenderers()
        L37:
            com.google.android.exoplayer2.MediaPeriodQueue r1 = r4.queue
            r1.resetCaching()
            com.google.android.exoplayer2.MediaPeriodQueue r1 = r4.queue
            com.google.android.exoplayer2.MediaPeriodHolder r1 = r1.getPlayingPeriod()
        L42:
            if (r1 == 0) goto L5f
            com.google.android.exoplayer2.MediaPeriodInfo r2 = r1.info
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r2 = r2.f52481id
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L58
            boolean r2 = r1.prepared
            if (r2 == 0) goto L58
            com.google.android.exoplayer2.MediaPeriodQueue r0 = r4.queue
            r0.removeAfter(r1)
            goto L5f
        L58:
            com.google.android.exoplayer2.MediaPeriodQueue r1 = r4.queue
            com.google.android.exoplayer2.MediaPeriodHolder r1 = r1.advancePlayingPeriod()
            goto L42
        L5f:
            boolean r0 = r4.playWhenReady
            if (r0 == 0) goto L66
            r4.startRenderers()
        L66:
            com.google.android.exoplayer2.util.HandlerWrapper r4 = r4.handler
            r0 = 2
            r4.sendEmptyMessage(r0)
            return
    }

    private void invalidateNonPlayingMediaPeriodQueueInternal() {
            r3 = this;
            com.google.android.exoplayer2.MediaPeriodQueue r0 = r3.queue
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r0.getPlayingPeriod()
            if (r0 != 0) goto La
            r0 = 0
            goto Le
        La:
            com.google.android.exoplayer2.MediaPeriodInfo r0 = r0.info
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r0 = r0.f52481id
        Le:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "invalidateNonPlayingMediaPeriodQueueInternal() periodUid: "
            r1.<init>(r2)
            if (r0 != 0) goto L1a
            java.lang.String r2 = "null"
            goto L1c
        L1a:
            java.lang.Object r2 = r0.periodUid
        L1c:
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "ExoPlayerImplInternal"
            com.google.android.exoplayer2.util.Log.d(r2, r1)
            if (r0 != 0) goto L2b
            return
        L2b:
            com.google.android.exoplayer2.MediaPeriodQueue r1 = r3.queue
            com.google.android.exoplayer2.MediaPeriodHolder r1 = r1.getPlayingPeriod()
        L31:
            if (r1 == 0) goto L4e
            com.google.android.exoplayer2.MediaPeriodInfo r2 = r1.info
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r2 = r2.f52481id
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L47
            boolean r2 = r1.prepared
            if (r2 == 0) goto L47
            com.google.android.exoplayer2.MediaPeriodQueue r0 = r3.queue
            r0.removeAfter(r1)
            goto L4e
        L47:
            com.google.android.exoplayer2.MediaPeriodQueue r1 = r3.queue
            com.google.android.exoplayer2.MediaPeriodHolder r1 = r1.advancePlayingPeriod()
            goto L31
        L4e:
            com.google.android.exoplayer2.util.HandlerWrapper r3 = r3.handler
            r0 = 2
            r3.sendEmptyMessage(r0)
            return
    }

    private boolean isLoadingPossible() {
            r5 = this;
            com.google.android.exoplayer2.MediaPeriodQueue r5 = r5.queue
            com.google.android.exoplayer2.MediaPeriodHolder r5 = r5.getLoadingPeriod()
            r0 = 0
            if (r5 != 0) goto La
            return r0
        La:
            long r1 = r5.getNextLoadPositionUs()
            r3 = -9223372036854775808
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 != 0) goto L15
            return r0
        L15:
            r5 = 1
            return r5
    }

    private boolean isTimelineReady() {
            r5 = this;
            com.google.android.exoplayer2.MediaPeriodQueue r0 = r5.queue
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r0.getPlayingPeriod()
            com.google.android.exoplayer2.MediaPeriodInfo r1 = r0.info
            long r1 = r1.durationUs
            boolean r0 = r0.prepared
            if (r0 == 0) goto L21
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 == 0) goto L1f
            com.google.android.exoplayer2.PlaybackInfo r5 = r5.playbackInfo
            long r3 = r5.positionUs
            int r5 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r5 >= 0) goto L21
        L1f:
            r5 = 1
            return r5
        L21:
            r5 = 0
            return r5
    }

    private /* synthetic */ void lambda$sendMessageToTargetThread$0(com.google.android.exoplayer2.PlayerMessage r2) {
            r1 = this;
            r1.deliverMessage(r2)     // Catch: com.google.android.exoplayer2.ExoPlaybackException -> L4
            return
        L4:
            r1 = move-exception
            java.lang.String r2 = "ExoPlayerImplInternal"
            java.lang.String r0 = "Unexpected error delivering message on external thread."
            com.google.android.exoplayer2.util.Log.e(r2, r0, r1)
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            r2.<init>(r1)
            throw r2
    }

    private void maybeContinueLoading() {
            r3 = this;
            boolean r0 = r3.shouldContinueLoading()
            r3.shouldContinueLoading = r0
            if (r0 == 0) goto L13
            com.google.android.exoplayer2.MediaPeriodQueue r0 = r3.queue
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r0.getLoadingPeriod()
            long r1 = r3.rendererPositionUs
            r0.continueLoading(r1)
        L13:
            r3.updateIsLoading()
            return
    }

    private void maybeNotifyPlaybackInfoChanged() {
            r5 = this;
            com.google.android.exoplayer2.ExoPlayerImplInternal$PlaybackInfoUpdate r0 = r5.playbackInfoUpdate
            com.google.android.exoplayer2.PlaybackInfo r1 = r5.playbackInfo
            boolean r0 = r0.hasPendingUpdate(r1)
            if (r0 == 0) goto L33
            android.os.Handler r0 = r5.eventHandler
            com.google.android.exoplayer2.ExoPlayerImplInternal$PlaybackInfoUpdate r1 = r5.playbackInfoUpdate
            int r1 = com.google.android.exoplayer2.ExoPlayerImplInternal.PlaybackInfoUpdate.access$100(r1)
            com.google.android.exoplayer2.ExoPlayerImplInternal$PlaybackInfoUpdate r2 = r5.playbackInfoUpdate
            boolean r2 = com.google.android.exoplayer2.ExoPlayerImplInternal.PlaybackInfoUpdate.access$200(r2)
            if (r2 == 0) goto L21
            com.google.android.exoplayer2.ExoPlayerImplInternal$PlaybackInfoUpdate r2 = r5.playbackInfoUpdate
            int r2 = com.google.android.exoplayer2.ExoPlayerImplInternal.PlaybackInfoUpdate.access$300(r2)
            goto L22
        L21:
            r2 = -1
        L22:
            com.google.android.exoplayer2.PlaybackInfo r3 = r5.playbackInfo
            r4 = 0
            android.os.Message r0 = r0.obtainMessage(r4, r1, r2, r3)
            r0.sendToTarget()
            com.google.android.exoplayer2.ExoPlayerImplInternal$PlaybackInfoUpdate r0 = r5.playbackInfoUpdate
            com.google.android.exoplayer2.PlaybackInfo r5 = r5.playbackInfo
            r0.reset(r5)
        L33:
            return
    }

    private void maybeReleaseFadeOutPeriod(boolean r10) throws com.google.android.exoplayer2.ExoPlaybackException {
            r9 = this;
            boolean r10 = r9.shouldReleaseFadeOutPeriod(r10)
            if (r10 == 0) goto La7
            r10 = 0
            r9.shouldDisplayFadeInMetadata = r10
            r9.shouldStartCrossFade = r10
            com.google.android.exoplayer2.MediaPeriodQueue r0 = r9.queue
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r0.getPlayingPeriod()
            com.google.android.exoplayer2.MediaPeriodHolder r1 = r0.getPrevious()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "maybeReleaseFadeOutPeriod()  prevPlayingPeriodUid: "
            r2.<init>(r3)
            java.lang.Object r3 = r1.uid
            r2.append(r3)
            java.lang.String r3 = " playingPeriodUid: "
            r2.append(r3)
            java.lang.Object r3 = r0.uid
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "ExoPlayerImplInternal"
            com.google.android.exoplayer2.util.Log.d(r3, r2)
            r1.release()
            com.google.android.exoplayer2.Renderer[] r2 = r9.renderers
            int r2 = r2.length
            boolean[] r2 = new boolean[r2]
            r4 = r10
        L3d:
            com.google.android.exoplayer2.Renderer[] r5 = r9.renderers
            int r6 = r5.length
            if (r4 >= r6) goto La2
            r5 = r5[r4]
            int r6 = r5.getState()
            if (r6 == 0) goto L4c
            r6 = 1
            goto L4d
        L4c:
            r6 = r10
        L4d:
            r2[r4] = r6
            com.google.android.exoplayer2.trackselection.TrackSelectorResult r6 = r1.getTrackSelectorResult()
            boolean r6 = r6.isRendererEnabled(r4)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "maybeReleaseFadeOutPeriod() renderer: "
            r7.<init>(r8)
            java.lang.Class r8 = r5.getClass()
            java.lang.String r8 = r8.getSimpleName()
            r7.append(r8)
            java.lang.String r8 = " state: "
            r7.append(r8)
            int r8 = r5.getState()
            r7.append(r8)
            java.lang.String r8 = " wasEnabled: "
            r7.append(r8)
            boolean r8 = r2[r4]
            r7.append(r8)
            java.lang.String r8 = " isEnabledInTrackSelection: "
            r7.append(r8)
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            com.google.android.exoplayer2.util.Log.d(r3, r6)
            boolean r6 = r2[r4]
            if (r6 == 0) goto L9f
            com.google.android.exoplayer2.trackselection.TrackSelectorResult r6 = r0.getTrackSelectorResult()
            boolean r6 = r6.isRendererEnabled(r4)
            if (r6 != 0) goto L9f
            r9.disableRenderer(r5)
        L9f:
            int r4 = r4 + 1
            goto L3d
        La2:
            com.google.android.exoplayer2.AudioFadeControl r9 = r9.audioFadeControl
            r9.reset()
        La7:
            return
    }

    private void maybeThrowSourceInfoRefreshError() throws java.io.IOException {
            r4 = this;
            com.google.android.exoplayer2.MediaPeriodQueue r0 = r4.queue
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r0.getLoadingPeriod()
            if (r0 == 0) goto L1a
            com.google.android.exoplayer2.Renderer[] r0 = r4.enabledRenderers
            int r1 = r0.length
            r2 = 0
        Lc:
            if (r2 >= r1) goto L1a
            r3 = r0[r2]
            boolean r3 = r3.hasReadStreamToEnd()
            if (r3 != 0) goto L17
            return
        L17:
            int r2 = r2 + 1
            goto Lc
        L1a:
            com.google.android.exoplayer2.source.MediaSource r4 = r4.mediaSource
            r4.maybeThrowSourceInfoRefreshError()
            return
    }

    private void maybeTriggerPendingMessages(long r7, long r9) throws com.google.android.exoplayer2.ExoPlaybackException {
            r6 = this;
            java.util.ArrayList<com.google.android.exoplayer2.ExoPlayerImplInternal$PendingMessageInfo> r0 = r6.pendingMessages
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L113
            com.google.android.exoplayer2.PlaybackInfo r0 = r6.playbackInfo
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r0 = r0.periodId
            boolean r0 = r0.isAd()
            if (r0 == 0) goto L14
            goto L113
        L14:
            com.google.android.exoplayer2.PlaybackInfo r0 = r6.playbackInfo
            long r1 = r0.startPositionUs
            int r1 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r1 != 0) goto L23
            boolean r1 = r6.deliverPendingMessageAtStartPositionRequired
            if (r1 == 0) goto L23
            r1 = 1
            long r7 = r7 - r1
        L23:
            r1 = 0
            r6.deliverPendingMessageAtStartPositionRequired = r1
            com.google.android.exoplayer2.Timeline r1 = r0.timeline
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r0 = r0.periodId
            java.lang.Object r0 = r0.periodUid
            int r0 = r1.getIndexOfPeriod(r0)
            int r1 = r6.nextPendingMessageIndex
            r2 = 0
            if (r1 <= 0) goto L40
            java.util.ArrayList<com.google.android.exoplayer2.ExoPlayerImplInternal$PendingMessageInfo> r3 = r6.pendingMessages
            int r1 = r1 + (-1)
            java.lang.Object r1 = r3.get(r1)
            com.google.android.exoplayer2.ExoPlayerImplInternal$PendingMessageInfo r1 = (com.google.android.exoplayer2.ExoPlayerImplInternal.PendingMessageInfo) r1
            goto L41
        L40:
            r1 = r2
        L41:
            if (r1 == 0) goto L62
            int r3 = r1.resolvedPeriodIndex
            if (r3 > r0) goto L4f
            if (r3 != r0) goto L62
            long r3 = r1.resolvedPeriodTimeUs
            int r1 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r1 <= 0) goto L62
        L4f:
            int r1 = r6.nextPendingMessageIndex
            int r3 = r1 + (-1)
            r6.nextPendingMessageIndex = r3
            if (r3 <= 0) goto L40
            java.util.ArrayList<com.google.android.exoplayer2.ExoPlayerImplInternal$PendingMessageInfo> r3 = r6.pendingMessages
            int r1 = r1 + (-2)
            java.lang.Object r1 = r3.get(r1)
            com.google.android.exoplayer2.ExoPlayerImplInternal$PendingMessageInfo r1 = (com.google.android.exoplayer2.ExoPlayerImplInternal.PendingMessageInfo) r1
            goto L41
        L62:
            int r1 = r6.nextPendingMessageIndex
            java.util.ArrayList<com.google.android.exoplayer2.ExoPlayerImplInternal$PendingMessageInfo> r3 = r6.pendingMessages
            int r3 = r3.size()
            if (r1 >= r3) goto L77
            java.util.ArrayList<com.google.android.exoplayer2.ExoPlayerImplInternal$PendingMessageInfo> r1 = r6.pendingMessages
            int r3 = r6.nextPendingMessageIndex
            java.lang.Object r1 = r1.get(r3)
            com.google.android.exoplayer2.ExoPlayerImplInternal$PendingMessageInfo r1 = (com.google.android.exoplayer2.ExoPlayerImplInternal.PendingMessageInfo) r1
            goto L78
        L77:
            r1 = r2
        L78:
            if (r1 == 0) goto La3
            java.lang.Object r3 = r1.resolvedPeriodUid
            if (r3 == 0) goto La3
            int r3 = r1.resolvedPeriodIndex
            if (r3 < r0) goto L8a
            if (r3 != r0) goto La3
            long r3 = r1.resolvedPeriodTimeUs
            int r3 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r3 > 0) goto La3
        L8a:
            int r1 = r6.nextPendingMessageIndex
            int r1 = r1 + 1
            r6.nextPendingMessageIndex = r1
            java.util.ArrayList<com.google.android.exoplayer2.ExoPlayerImplInternal$PendingMessageInfo> r3 = r6.pendingMessages
            int r3 = r3.size()
            if (r1 >= r3) goto L77
            java.util.ArrayList<com.google.android.exoplayer2.ExoPlayerImplInternal$PendingMessageInfo> r1 = r6.pendingMessages
            int r3 = r6.nextPendingMessageIndex
            java.lang.Object r1 = r1.get(r3)
            com.google.android.exoplayer2.ExoPlayerImplInternal$PendingMessageInfo r1 = (com.google.android.exoplayer2.ExoPlayerImplInternal.PendingMessageInfo) r1
            goto L78
        La3:
            if (r1 == 0) goto L113
            java.lang.Object r3 = r1.resolvedPeriodUid
            if (r3 == 0) goto L113
            int r3 = r1.resolvedPeriodIndex
            if (r3 != r0) goto L113
            long r3 = r1.resolvedPeriodTimeUs
            int r5 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r5 <= 0) goto L113
            int r3 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
            if (r3 > 0) goto L113
            com.google.android.exoplayer2.PlayerMessage r3 = r1.message     // Catch: java.lang.Throwable -> Lf2
            r6.sendMessageToTarget(r3)     // Catch: java.lang.Throwable -> Lf2
            com.google.android.exoplayer2.PlayerMessage r3 = r1.message
            boolean r3 = r3.getDeleteAfterDelivery()
            if (r3 != 0) goto Ld4
            com.google.android.exoplayer2.PlayerMessage r1 = r1.message
            boolean r1 = r1.isCanceled()
            if (r1 == 0) goto Lcd
            goto Ld4
        Lcd:
            int r1 = r6.nextPendingMessageIndex
            int r1 = r1 + 1
            r6.nextPendingMessageIndex = r1
            goto Ldb
        Ld4:
            java.util.ArrayList<com.google.android.exoplayer2.ExoPlayerImplInternal$PendingMessageInfo> r1 = r6.pendingMessages
            int r3 = r6.nextPendingMessageIndex
            r1.remove(r3)
        Ldb:
            int r1 = r6.nextPendingMessageIndex
            java.util.ArrayList<com.google.android.exoplayer2.ExoPlayerImplInternal$PendingMessageInfo> r3 = r6.pendingMessages
            int r3 = r3.size()
            if (r1 >= r3) goto Lf0
            java.util.ArrayList<com.google.android.exoplayer2.ExoPlayerImplInternal$PendingMessageInfo> r1 = r6.pendingMessages
            int r3 = r6.nextPendingMessageIndex
            java.lang.Object r1 = r1.get(r3)
            com.google.android.exoplayer2.ExoPlayerImplInternal$PendingMessageInfo r1 = (com.google.android.exoplayer2.ExoPlayerImplInternal.PendingMessageInfo) r1
            goto La3
        Lf0:
            r1 = r2
            goto La3
        Lf2:
            r7 = move-exception
            com.google.android.exoplayer2.PlayerMessage r8 = r1.message
            boolean r8 = r8.getDeleteAfterDelivery()
            if (r8 != 0) goto L10b
            com.google.android.exoplayer2.PlayerMessage r8 = r1.message
            boolean r8 = r8.isCanceled()
            if (r8 == 0) goto L104
            goto L10b
        L104:
            int r8 = r6.nextPendingMessageIndex
            int r8 = r8 + 1
            r6.nextPendingMessageIndex = r8
            goto L112
        L10b:
            java.util.ArrayList<com.google.android.exoplayer2.ExoPlayerImplInternal$PendingMessageInfo> r8 = r6.pendingMessages
            int r6 = r6.nextPendingMessageIndex
            r8.remove(r6)
        L112:
            throw r7
        L113:
            return
    }

    private void maybeUpdateCachingPeriod() {
            r11 = this;
            boolean r0 = r11.playWhenReady
            if (r0 != 0) goto L6
            goto La3
        L6:
            com.google.android.exoplayer2.MediaPeriodQueue r0 = r11.queue
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r0.getPlayingPeriod()
            com.google.android.exoplayer2.MediaPeriodQueue r1 = r11.queue
            com.google.android.exoplayer2.MediaPeriodHolder r1 = r1.getLoadingPeriod()
            com.google.android.exoplayer2.MediaPeriodQueue r2 = r11.queue
            com.google.android.exoplayer2.MediaPeriodHolder r2 = r2.getCachingPeriod()
            if (r1 == 0) goto La3
            if (r0 != 0) goto L1e
            goto La3
        L1e:
            if (r1 == r0) goto L22
            goto La3
        L22:
            boolean r3 = r1.prepared
            if (r3 != 0) goto L2c
            com.google.android.exoplayer2.MediaPeriodInfo r3 = r1.info
            boolean r3 = r3.isFinal
            if (r3 != 0) goto La3
        L2c:
            com.google.android.exoplayer2.MediaPeriodInfo r1 = r1.info
            long r3 = r1.durationUs
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 != 0) goto L3a
            goto La3
        L3a:
            com.google.android.exoplayer2.MediaPeriodQueue r1 = r11.queue
            com.google.android.exoplayer2.MediaPeriodInfo r9 = r1.getNextCachingMediaPeriodInfo()
            if (r9 != 0) goto L43
            goto La3
        L43:
            com.google.android.exoplayer2.PlaybackInfo r1 = r11.playbackInfo
            com.google.android.exoplayer2.Timeline r1 = r1.timeline
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r3 = r9.f52481id
            java.lang.Object r3 = r3.periodUid
            com.google.android.exoplayer2.Timeline$Period r4 = r11.period
            com.google.android.exoplayer2.Timeline$Period r1 = r1.getPeriodByUid(r3, r4)
            java.lang.Object r1 = r1.uid
            if (r2 == 0) goto L5e
            java.lang.Object r2 = r2.uid
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L5e
            goto La3
        L5e:
            com.google.android.exoplayer2.LoadControl r1 = r11.loadControl
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r2 = r9.f52481id
            com.google.android.exoplayer2.source.MediaPeriod r0 = r0.mediaPeriod
            boolean r0 = r1.shouldPrepareNextPeriodForCaching(r2, r0)
            if (r0 != 0) goto L6b
            goto La3
        L6b:
            com.google.android.exoplayer2.MediaPeriodQueue r3 = r11.queue
            com.google.android.exoplayer2.Renderer[] r4 = r11.renderers
            com.google.android.exoplayer2.RendererCapabilities[] r5 = r11.rendererCapabilities
            com.google.android.exoplayer2.trackselection.TrackSelector r6 = r11.trackSelector
            com.google.android.exoplayer2.LoadControl r0 = r11.loadControl
            com.google.android.exoplayer2.upstream.Allocator r7 = r0.getAllocator()
            com.google.android.exoplayer2.source.MediaSource r8 = r11.mediaSource
            com.google.android.exoplayer2.trackselection.TrackSelectorResult r10 = r11.emptyTrackSelectorResult
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r3.enqueueNextCachingMediaPeriodHolder(r4, r5, r6, r7, r8, r9, r10)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "maybeUpdateCachingPeriod() periodUid: "
            r1.<init>(r2)
            java.lang.Object r2 = r0.uid
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "ExoPlayerImplInternal"
            com.google.android.exoplayer2.util.Log.d(r2, r1)
            com.google.android.exoplayer2.source.MediaPeriod r1 = r0.mediaPeriod
            r2 = 1
            r1.setCachePeriod(r2)
            com.google.android.exoplayer2.source.MediaPeriod r0 = r0.mediaPeriod
            long r1 = r9.startPositionUs
            r0.prepare(r11, r1)
        La3:
            return
    }

    private void maybeUpdateFadeInPeriod() throws com.google.android.exoplayer2.ExoPlaybackException {
            r5 = this;
            com.google.android.exoplayer2.MediaPeriodQueue r0 = r5.queue
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r0.getPlayingPeriod()
            if (r0 == 0) goto L74
            com.google.android.exoplayer2.AudioFadeControl r1 = r5.audioFadeControl
            boolean r1 = r1.isCrossFadeEnabled()
            if (r1 == 0) goto L74
            com.google.android.exoplayer2.AudioFadeControl r1 = r5.audioFadeControl
            long r2 = r5.rendererPositionUs
            r1.maybeDoFadeOut(r0, r2)
            com.google.android.exoplayer2.AudioFadeControl r1 = r5.audioFadeControl
            boolean r1 = r1.isCrossFadeInProgress()
            if (r1 == 0) goto L4b
            com.google.android.exoplayer2.AudioFadeControl r1 = r5.audioFadeControl
            com.google.android.exoplayer2.AudioFadeControl$FadePhase r1 = r1.getCrossFadePhase()
            com.google.android.exoplayer2.AudioFadeControl$FadePhase r2 = com.google.android.exoplayer2.AudioFadeControl.FadePhase.FADE_OUT
            if (r1 != r2) goto L35
            com.google.android.exoplayer2.MediaPeriodHolder r1 = r0.getNext()
            com.google.android.exoplayer2.AudioFadeControl r2 = r5.audioFadeControl
            long r3 = r5.rendererPositionUs
            r2.doCrossFade(r0, r1, r3)
            return
        L35:
            com.google.android.exoplayer2.AudioFadeControl r1 = r5.audioFadeControl
            com.google.android.exoplayer2.AudioFadeControl$FadePhase r1 = r1.getCrossFadePhase()
            com.google.android.exoplayer2.AudioFadeControl$FadePhase r2 = com.google.android.exoplayer2.AudioFadeControl.FadePhase.FADE_IN
            if (r1 != r2) goto L74
            com.google.android.exoplayer2.MediaPeriodHolder r1 = r0.getPrevious()
            com.google.android.exoplayer2.AudioFadeControl r2 = r5.audioFadeControl
            long r3 = r5.rendererPositionUs
            r2.doCrossFade(r1, r0, r3)
            return
        L4b:
            com.google.android.exoplayer2.AudioFadeControl r1 = r5.audioFadeControl
            com.google.android.exoplayer2.MediaPeriodHolder r2 = r0.getNext()
            boolean r1 = r1.canFadeBetweenPeriods(r0, r2)
            if (r1 == 0) goto L74
            com.google.android.exoplayer2.AudioFadeControl r1 = r5.audioFadeControl
            com.google.android.exoplayer2.MediaPeriodHolder r2 = r0.getNext()
            long r3 = r5.rendererPositionUs
            boolean r1 = r1.maybeStartCrossFading(r0, r2, r3)
            if (r1 == 0) goto L74
            r1 = 1
            r5.shouldStartCrossFade = r1
            com.google.android.exoplayer2.MediaPeriodHolder r1 = r0.getNext()
            r5.updateFadeInPeriodRenderers(r1)
            com.google.android.exoplayer2.AudioFadeControl r5 = r5.audioFadeControl
            r5.prepareForCrossFade(r0, r1)
        L74:
            return
    }

    private void maybeUpdateFadeOutPeriod() throws com.google.android.exoplayer2.ExoPlaybackException {
            r20 = this;
            r0 = r20
            boolean r1 = r0.shouldAdvanceFadeInPeriod()
            if (r1 == 0) goto L127
            com.google.android.exoplayer2.MediaPeriodQueue r1 = r0.queue
            com.google.android.exoplayer2.MediaPeriodHolder r6 = r1.getPlayingPeriod()
            com.google.android.exoplayer2.MediaPeriodQueue r1 = r0.queue
            com.google.android.exoplayer2.MediaPeriodHolder r7 = r1.advancePlayingPeriodWithoutReleasing()
            r8 = 0
            r0.updatePlayingPeriodRenderers(r6, r8)
            com.google.android.exoplayer2.MediaPeriodQueue r1 = r0.queue
            com.google.android.exoplayer2.MediaPeriodHolder r9 = r1.getPlayingPeriod()
            com.google.android.exoplayer2.DefaultMediaClock r1 = r0.mediaClock
            long r1 = r1.syncAndGetPositionUs(r8)
            long r3 = r9.toPeriodTime(r1)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r10 = "maybeUpdateFadeOutPeriod() BEFORE  oldPlayingPeriodUid: "
            r5.<init>(r10)
            java.lang.Object r10 = r6.uid
            r5.append(r10)
            java.lang.String r10 = " newPlayingPeriodUid: "
            r5.append(r10)
            java.lang.Object r11 = r9.uid
            r5.append(r11)
            java.lang.String r11 = " startPosition: "
            r5.append(r11)
            com.google.android.exoplayer2.MediaPeriodInfo r12 = r7.info
            long r12 = r12.startPositionUs
            r5.append(r12)
            java.lang.String r12 = " endPositionUs: "
            r5.append(r12)
            com.google.android.exoplayer2.MediaPeriodInfo r13 = r7.info
            long r13 = r13.endPositionUs
            r5.append(r13)
            java.lang.String r13 = " contentPosition: "
            r5.append(r13)
            com.google.android.exoplayer2.MediaPeriodInfo r14 = r7.info
            long r14 = r14.contentPositionUs
            r5.append(r14)
            java.lang.String r14 = " startPositionRT: "
            r5.append(r14)
            r16 = r9
            long r8 = r16.getStartPositionRendererTime()
            r5.append(r8)
            java.lang.String r8 = " rendererOffset: "
            r5.append(r8)
            r17 = r8
            long r8 = r16.getRendererOffset()
            r5.append(r8)
            java.lang.String r8 = " rendererPositionUs: "
            r5.append(r8)
            r5.append(r1)
            java.lang.String r1 = " rendererPosition: "
            r5.append(r1)
            r5.append(r3)
            java.lang.String r1 = r5.toString()
            java.lang.String r9 = "ExoPlayerImplInternal"
            com.google.android.exoplayer2.util.Log.d(r9, r1)
            com.google.android.exoplayer2.MediaPeriodInfo r1 = r7.info
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r2 = r1.f52481id
            r4 = r2
            long r2 = r1.startPositionUs
            long r0 = r1.contentPositionUs
            r18 = r0
            r1 = r4
            r4 = r18
            r0 = r20
            com.google.android.exoplayer2.PlaybackInfo r1 = r0.copyWithNewPosition(r1, r2, r4)
            r0.playbackInfo = r1
            com.google.android.exoplayer2.MediaPeriodInfo r1 = r6.info
            boolean r1 = r1.isLastInTimelinePeriod
            if (r1 == 0) goto Lb5
            r15 = 0
            goto Lb7
        Lb5:
            r1 = 3
            r15 = r1
        Lb7:
            com.google.android.exoplayer2.ExoPlayerImplInternal$PlaybackInfoUpdate r1 = r0.playbackInfoUpdate
            r1.setPositionDiscontinuity(r15)
            r0.updatePlaybackPositions()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "maybeUpdateFadeOutPeriod() AFTER  oldPlayingPeriodUid: "
            r1.<init>(r2)
            java.lang.Object r2 = r6.uid
            r1.append(r2)
            r1.append(r10)
            r2 = r16
            java.lang.Object r3 = r2.uid
            r1.append(r3)
            r1.append(r11)
            com.google.android.exoplayer2.MediaPeriodInfo r3 = r7.info
            long r3 = r3.startPositionUs
            r1.append(r3)
            r1.append(r12)
            com.google.android.exoplayer2.MediaPeriodInfo r3 = r7.info
            long r3 = r3.endPositionUs
            r1.append(r3)
            r1.append(r13)
            com.google.android.exoplayer2.MediaPeriodInfo r3 = r7.info
            long r3 = r3.contentPositionUs
            r1.append(r3)
            r1.append(r14)
            long r3 = r2.getStartPositionRendererTime()
            r1.append(r3)
            r3 = r17
            r1.append(r3)
            long r2 = r2.getRendererOffset()
            r1.append(r2)
            r1.append(r8)
            long r2 = r0.rendererPositionUs
            r1.append(r2)
            java.lang.String r2 = " position: "
            r1.append(r2)
            com.google.android.exoplayer2.PlaybackInfo r2 = r0.playbackInfo
            long r2 = r2.positionUs
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            com.google.android.exoplayer2.util.Log.d(r9, r1)
            r0.maybeNotifyPlaybackInfoChanged()
        L127:
            return
    }

    private void maybeUpdateLoadingPeriod() throws com.google.android.exoplayer2.ExoPlaybackException, java.io.IOException {
            r11 = this;
            com.google.android.exoplayer2.MediaPeriodQueue r0 = r11.queue
            long r1 = r11.rendererPositionUs
            r0.reevaluateBuffer(r1)
            com.google.android.exoplayer2.MediaPeriodQueue r0 = r11.queue
            boolean r0 = r0.shouldLoadNextMediaPeriod()
            if (r0 == 0) goto L7f
            boolean r0 = r11.shouldLoadNextMediaPeriodWithCrossFade()
            if (r0 == 0) goto L7f
            com.google.android.exoplayer2.MediaPeriodQueue r0 = r11.queue
            long r1 = r11.rendererPositionUs
            com.google.android.exoplayer2.PlaybackInfo r3 = r11.playbackInfo
            com.google.android.exoplayer2.MediaPeriodInfo r9 = r0.getNextMediaPeriodInfo(r1, r3)
            if (r9 != 0) goto L25
            r11.maybeThrowSourceInfoRefreshError()
            goto L7f
        L25:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "maybeUpdateLoadingPeriod() IN nextPeriodUid: "
            r0.<init>(r1)
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r1 = r9.f52481id
            java.lang.Object r1 = r1.periodUid
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "ExoPlayerImplInternal"
            com.google.android.exoplayer2.util.Log.d(r1, r0)
            com.google.android.exoplayer2.MediaPeriodQueue r4 = r11.queue
            com.google.android.exoplayer2.RendererCapabilities[] r5 = r11.rendererCapabilities
            com.google.android.exoplayer2.trackselection.TrackSelector r6 = r11.trackSelector
            com.google.android.exoplayer2.LoadControl r0 = r11.loadControl
            com.google.android.exoplayer2.upstream.Allocator r7 = r0.getAllocator()
            com.google.android.exoplayer2.source.MediaSource r8 = r11.mediaSource
            com.google.android.exoplayer2.trackselection.TrackSelectorResult r10 = r11.emptyTrackSelectorResult
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r4.enqueueNextMediaPeriodHolder(r5, r6, r7, r8, r9, r10)
            com.google.android.exoplayer2.source.MediaPeriod r2 = r0.mediaPeriod
            long r3 = r9.startPositionUs
            r2.prepare(r11, r3)
            com.google.android.exoplayer2.MediaPeriodQueue r2 = r11.queue
            com.google.android.exoplayer2.MediaPeriodHolder r2 = r2.getPlayingPeriod()
            if (r2 != r0) goto L66
            long r2 = r0.getStartPositionRendererTime()
            r11.resetRendererPosition(r2)
        L66:
            r0 = 0
            r11.handleLoadingMediaPeriodChanged(r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "maybeUpdateLoadingPeriod() OUT nextPeriodUid: "
            r0.<init>(r2)
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r2 = r9.f52481id
            java.lang.Object r2 = r2.periodUid
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            com.google.android.exoplayer2.util.Log.d(r1, r0)
        L7f:
            boolean r0 = r11.shouldContinueLoading
            if (r0 == 0) goto L8d
            boolean r0 = r11.isLoadingPossible()
            r11.shouldContinueLoading = r0
            r11.updateIsLoading()
            return
        L8d:
            r11.maybeContinueLoading()
            return
    }

    private void maybeUpdatePlayingPeriod() throws com.google.android.exoplayer2.ExoPlaybackException {
            r10 = this;
            r0 = 0
            r1 = r0
        L2:
            boolean r2 = r10.shouldAdvancePlayingPeriod()
            if (r2 == 0) goto Lbe
            if (r1 == 0) goto Ld
            r10.maybeNotifyPlaybackInfoChanged()
        Ld:
            com.google.android.exoplayer2.MediaPeriodQueue r1 = r10.queue
            com.google.android.exoplayer2.MediaPeriodHolder r1 = r1.getPlayingPeriod()
            com.google.android.exoplayer2.MediaPeriodQueue r2 = r10.queue
            com.google.android.exoplayer2.MediaPeriodHolder r2 = r2.getReadingPeriod()
            if (r1 != r2) goto L1e
            r10.setAllRendererStreamsFinal()
        L1e:
            com.google.android.exoplayer2.MediaPeriodQueue r2 = r10.queue
            com.google.android.exoplayer2.MediaPeriodHolder r2 = r2.advancePlayingPeriod()
            r10.shouldStartCrossFade = r0
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "maybeUpdatePlayingPeriod() oldPlayingPeriodUid: "
            r3.<init>(r4)
            java.lang.Object r4 = r1.uid
            r3.append(r4)
            java.lang.String r4 = " newPlayingPeriodUid: "
            r3.append(r4)
            java.lang.Object r4 = r2.uid
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            java.lang.String r4 = "ExoPlayerImplInternal"
            com.google.android.exoplayer2.util.Log.d(r4, r3)
            r3 = 1
            r10.updatePlayingPeriodRenderers(r1, r3)
            com.google.android.exoplayer2.MediaPeriodQueue r5 = r10.queue
            com.google.android.exoplayer2.MediaPeriodHolder r5 = r5.getPlayingPeriod()
            com.google.android.exoplayer2.DefaultMediaClock r6 = r10.mediaClock
            long r6 = r6.syncAndGetPositionUs(r0)
            long r5 = r5.toPeriodTime(r6)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "maybeUpdatePlayingPeriod() newPlayingPeriodUid: "
            r7.<init>(r8)
            java.lang.Object r8 = r2.uid
            r7.append(r8)
            java.lang.String r8 = " crossfadeState: "
            r7.append(r8)
            com.google.android.exoplayer2.AudioFadeControl r8 = r10.audioFadeControl
            com.google.android.exoplayer2.AudioFadeControl$FadePhase r8 = r8.getCrossFadePhase()
            r7.append(r8)
            java.lang.String r8 = " startPosition: "
            r7.append(r8)
            com.google.android.exoplayer2.MediaPeriodInfo r8 = r2.info
            long r8 = r8.startPositionUs
            r7.append(r8)
            java.lang.String r8 = " contentPosition: "
            r7.append(r8)
            com.google.android.exoplayer2.MediaPeriodInfo r8 = r2.info
            long r8 = r8.contentPositionUs
            r7.append(r8)
            java.lang.String r8 = " rendererPosition: "
            r7.append(r8)
            r7.append(r5)
            java.lang.String r5 = r7.toString()
            com.google.android.exoplayer2.util.Log.d(r4, r5)
            com.google.android.exoplayer2.MediaPeriodInfo r2 = r2.info
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r5 = r2.f52481id
            long r6 = r2.startPositionUs
            long r8 = r2.contentPositionUs
            r4 = r10
            com.google.android.exoplayer2.PlaybackInfo r10 = r4.copyWithNewPosition(r5, r6, r8)
            r4.playbackInfo = r10
            com.google.android.exoplayer2.MediaPeriodInfo r10 = r1.info
            boolean r10 = r10.isLastInTimelinePeriod
            if (r10 == 0) goto Lb1
            r10 = r0
            goto Lb2
        Lb1:
            r10 = 3
        Lb2:
            com.google.android.exoplayer2.ExoPlayerImplInternal$PlaybackInfoUpdate r1 = r4.playbackInfoUpdate
            r1.setPositionDiscontinuity(r10)
            r4.updatePlaybackPositions()
            r1 = r3
            r10 = r4
            goto L2
        Lbe:
            return
    }

    private void maybeUpdateReadingPeriod() throws com.google.android.exoplayer2.ExoPlaybackException {
            r13 = this;
            com.google.android.exoplayer2.MediaPeriodQueue r0 = r13.queue
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r0.getReadingPeriod()
            if (r0 != 0) goto La
            goto L13a
        La:
            com.google.android.exoplayer2.MediaPeriodHolder r1 = r0.getNext()
            r2 = 0
            if (r1 != 0) goto L36
            com.google.android.exoplayer2.MediaPeriodInfo r1 = r0.info
            boolean r1 = r1.isFinal
            if (r1 == 0) goto L13a
        L17:
            com.google.android.exoplayer2.Renderer[] r1 = r13.renderers
            int r3 = r1.length
            if (r2 >= r3) goto L13a
            r1 = r1[r2]
            com.google.android.exoplayer2.source.SampleStream[] r3 = r0.sampleStreams
            r3 = r3[r2]
            if (r3 == 0) goto L33
            com.google.android.exoplayer2.source.SampleStream r4 = r1.getStream()
            if (r4 != r3) goto L33
            boolean r3 = r1.hasReadStreamToEnd()
            if (r3 == 0) goto L33
            r1.setCurrentStreamFinal()
        L33:
            int r2 = r2 + 1
            goto L17
        L36:
            boolean r1 = r13.hasReadingPeriodFinishedReading()
            if (r1 != 0) goto L42
            boolean r1 = r13.shouldStartCrossFade
            if (r1 != 0) goto L42
            goto L13a
        L42:
            com.google.android.exoplayer2.MediaPeriodHolder r1 = r0.getNext()
            boolean r1 = r1.prepared
            if (r1 != 0) goto L4c
            goto L13a
        L4c:
            com.google.android.exoplayer2.trackselection.TrackSelectorResult r1 = r0.getTrackSelectorResult()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "maybeUpdateReadingPeriod() oldPeriodUid: "
            r3.<init>(r4)
            java.lang.Object r0 = r0.uid
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            java.lang.String r3 = "ExoPlayerImplInternal"
            com.google.android.exoplayer2.util.Log.d(r3, r0)
            com.google.android.exoplayer2.MediaPeriodQueue r0 = r13.queue
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r0.advanceReadingPeriod()
            com.google.android.exoplayer2.trackselection.TrackSelectorResult r4 = r0.getTrackSelectorResult()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "maybeUpdateReadingPeriod() newPeriodUid: "
            r5.<init>(r6)
            java.lang.Object r6 = r0.uid
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            com.google.android.exoplayer2.util.Log.d(r3, r5)
            com.google.android.exoplayer2.source.MediaPeriod r5 = r0.mediaPeriod
            long r5 = r5.readDiscontinuity()
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 == 0) goto L95
            r13.setAllRendererStreamsFinal()
            return
        L95:
            r5 = r2
        L96:
            com.google.android.exoplayer2.Renderer[] r6 = r13.renderers
            int r7 = r6.length
            if (r5 >= r7) goto L13a
            r6 = r6[r5]
            boolean r7 = r1.isRendererEnabled(r5)
            java.lang.String r8 = "maybeUpdateReadingPeriod() oldTrackSelectorResult rendererIdx: "
            java.lang.String r9 = " name: "
            java.lang.StringBuilder r8 = J3.C1334e.c(r5, r8, r9)
            java.lang.Class r10 = r6.getClass()
            java.lang.String r10 = r10.getSimpleName()
            r8.append(r10)
            java.lang.String r10 = " wasEnabled: "
            r8.append(r10)
            r8.append(r7)
            java.lang.String r10 = " isFinal: "
            r8.append(r10)
            boolean r10 = r6.isCurrentStreamFinal()
            r8.append(r10)
            java.lang.String r8 = r8.toString()
            com.google.android.exoplayer2.util.Log.d(r3, r8)
            if (r7 == 0) goto L136
            boolean r7 = r6.isCurrentStreamFinal()
            if (r7 != 0) goto L136
            com.google.android.exoplayer2.trackselection.TrackSelectionArray r7 = r4.selections
            com.google.android.exoplayer2.trackselection.TrackSelection r7 = r7.get(r5)
            boolean r8 = r4.isRendererEnabled(r5)
            com.google.android.exoplayer2.RendererCapabilities[] r10 = r13.rendererCapabilities
            r10 = r10[r5]
            int r10 = r10.getTrackType()
            r11 = 6
            if (r10 != r11) goto Lee
            r10 = 1
            goto Lef
        Lee:
            r10 = r2
        Lef:
            com.google.android.exoplayer2.RendererConfiguration[] r11 = r1.rendererConfigurations
            r11 = r11[r5]
            com.google.android.exoplayer2.RendererConfiguration[] r12 = r4.rendererConfigurations
            r12 = r12[r5]
            if (r8 == 0) goto L133
            boolean r8 = r12.equals(r11)
            if (r8 == 0) goto L133
            if (r10 != 0) goto L133
            java.lang.String r8 = "maybeUpdateReadingPeriod() re-using rendererIdx: "
            java.lang.StringBuilder r8 = J3.C1334e.c(r5, r8, r9)
            java.lang.Class r9 = r6.getClass()
            java.lang.String r9 = r9.getSimpleName()
            r8.append(r9)
            java.lang.String r9 = " for periodUid: "
            r8.append(r9)
            java.lang.Object r9 = r0.uid
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            com.google.android.exoplayer2.util.Log.d(r3, r8)
            com.google.android.exoplayer2.Format[] r7 = getFormats(r7)
            com.google.android.exoplayer2.source.SampleStream[] r8 = r0.sampleStreams
            r8 = r8[r5]
            long r9 = r0.getRendererOffset()
            r6.replaceStream(r7, r8, r9)
            goto L136
        L133:
            r6.setCurrentStreamFinal()
        L136:
            int r5 = r5 + 1
            goto L96
        L13a:
            return
    }

    private void notifyTrackSelectionDiscontinuity() {
            r4 = this;
            com.google.android.exoplayer2.MediaPeriodQueue r4 = r4.queue
            com.google.android.exoplayer2.MediaPeriodHolder r4 = r4.getPlayingPeriod()
        L6:
            if (r4 == 0) goto L25
            com.google.android.exoplayer2.trackselection.TrackSelectorResult r0 = r4.getTrackSelectorResult()
            com.google.android.exoplayer2.trackselection.TrackSelectionArray r0 = r0.selections
            com.google.android.exoplayer2.trackselection.TrackSelection[] r0 = r0.getAll()
            int r1 = r0.length
            r2 = 0
        L14:
            if (r2 >= r1) goto L20
            r3 = r0[r2]
            if (r3 == 0) goto L1d
            r3.onDiscontinuity()
        L1d:
            int r2 = r2 + 1
            goto L14
        L20:
            com.google.android.exoplayer2.MediaPeriodHolder r4 = r4.getNext()
            goto L6
        L25:
            return
    }

    private void prepareInternal(com.google.android.exoplayer2.source.MediaSource r8, boolean r9, boolean r10) {
            r7 = this;
            int r0 = r7.pendingPrepareCount
            int r0 = r0 + 1
            r7.pendingPrepareCount = r0
            r3 = 1
            r6 = 1
            r2 = 0
            r1 = r7
            r4 = r9
            r5 = r10
            r1.resetInternal(r2, r3, r4, r5, r6)
            com.google.android.exoplayer2.LoadControl r7 = r1.loadControl
            r7.onPrepared()
            r1.mediaSource = r8
            r7 = 2
            r1.setState(r7)
            com.google.android.exoplayer2.upstream.BandwidthMeter r9 = r1.bandwidthMeter
            com.google.android.exoplayer2.upstream.TransferListener r9 = r9.getTransferListener()
            r8.prepareSource(r1, r9)
            com.google.android.exoplayer2.util.HandlerWrapper r8 = r1.handler
            r8.sendEmptyMessage(r7)
            return
    }

    private void releaseInternal() {
            r7 = this;
            r5 = 1
            r6 = 0
            r2 = 1
            r3 = 1
            r4 = 1
            r1 = r7
            r1.resetInternal(r2, r3, r4, r5, r6)
            com.google.android.exoplayer2.LoadControl r7 = r1.loadControl
            r7.onReleased()
            r7 = 1
            r1.setState(r7)
            android.os.HandlerThread r0 = r1.internalPlaybackThread
            r0.quit()
            monitor-enter(r1)
            r1.released = r7     // Catch: java.lang.Throwable -> L1f
            r1.notifyAll()     // Catch: java.lang.Throwable -> L1f
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L1f
            return
        L1f:
            r0 = move-exception
            r7 = r0
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L1f
            throw r7
    }

    private void reselectTracksInternal() throws com.google.android.exoplayer2.ExoPlaybackException {
            r16 = this;
            r0 = r16
            java.lang.String r1 = "reselectTracksInternal() IN"
            java.lang.String r6 = "ExoPlayerImplInternal"
            com.google.android.exoplayer2.util.Log.d(r6, r1)
            com.google.android.exoplayer2.DefaultMediaClock r1 = r0.mediaClock
            com.google.android.exoplayer2.PlaybackParameters r1 = r1.getPlaybackParameters()
            float r1 = r1.speed
            com.google.android.exoplayer2.MediaPeriodQueue r2 = r0.queue
            com.google.android.exoplayer2.MediaPeriodHolder r2 = r2.getPlayingPeriod()
            com.google.android.exoplayer2.MediaPeriodQueue r3 = r0.queue
            com.google.android.exoplayer2.MediaPeriodHolder r3 = r3.getReadingPeriod()
            r7 = 1
            r4 = r7
        L1f:
            if (r2 == 0) goto L109
            boolean r5 = r2.prepared
            if (r5 != 0) goto L27
            goto L109
        L27:
            com.google.android.exoplayer2.PlaybackInfo r5 = r0.playbackInfo
            com.google.android.exoplayer2.Timeline r5 = r5.timeline
            com.google.android.exoplayer2.trackselection.TrackSelectorResult r9 = r2.selectTracks(r1, r5)
            com.google.android.exoplayer2.trackselection.TrackSelectorResult r5 = r2.getTrackSelectorResult()
            boolean r5 = r9.isEquivalent(r5)
            r14 = 0
            if (r5 != 0) goto L100
            r15 = 4
            if (r4 == 0) goto Lcb
            com.google.android.exoplayer2.MediaPeriodQueue r1 = r0.queue
            com.google.android.exoplayer2.MediaPeriodHolder r8 = r1.getPlayingPeriod()
            com.google.android.exoplayer2.MediaPeriodQueue r1 = r0.queue
            boolean r12 = r1.removeAfter(r8)
            com.google.android.exoplayer2.Renderer[] r1 = r0.renderers
            int r1 = r1.length
            boolean[] r13 = new boolean[r1]
            com.google.android.exoplayer2.PlaybackInfo r1 = r0.playbackInfo
            long r10 = r1.positionUs
            long r2 = r8.applyTrackSelection(r9, r10, r12, r13)
            com.google.android.exoplayer2.PlaybackInfo r1 = r0.playbackInfo
            int r4 = r1.playbackState
            if (r4 == r15) goto L78
            long r4 = r1.positionUs
            int r1 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r1 == 0) goto L78
            com.google.android.exoplayer2.PlaybackInfo r1 = r0.playbackInfo
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r4 = r1.periodId
            long r9 = r1.contentPositionUs
            r1 = r4
            r4 = r9
            com.google.android.exoplayer2.PlaybackInfo r1 = r0.copyWithNewPosition(r1, r2, r4)
            r0.playbackInfo = r1
            com.google.android.exoplayer2.ExoPlayerImplInternal$PlaybackInfoUpdate r1 = r0.playbackInfoUpdate
            r1.setPositionDiscontinuity(r15)
            r0.resetRendererPosition(r2)
        L78:
            com.google.android.exoplayer2.Renderer[] r1 = r0.renderers
            int r1 = r1.length
            boolean[] r1 = new boolean[r1]
            r2 = r14
            r3 = r2
        L7f:
            com.google.android.exoplayer2.Renderer[] r4 = r0.renderers
            int r5 = r4.length
            if (r2 >= r5) goto Lb1
            r4 = r4[r2]
            int r5 = r4.getState()
            if (r5 == 0) goto L8e
            r5 = r7
            goto L8f
        L8e:
            r5 = r14
        L8f:
            r1[r2] = r5
            com.google.android.exoplayer2.source.SampleStream[] r9 = r8.sampleStreams
            r9 = r9[r2]
            if (r9 == 0) goto L99
            int r3 = r3 + 1
        L99:
            if (r5 == 0) goto Lae
            com.google.android.exoplayer2.source.SampleStream r5 = r4.getStream()
            if (r9 == r5) goto La5
            r0.disableRenderer(r4)
            goto Lae
        La5:
            boolean r5 = r13[r2]
            if (r5 == 0) goto Lae
            long r9 = r0.rendererPositionUs
            r4.resetPosition(r9)
        Lae:
            int r2 = r2 + 1
            goto L7f
        Lb1:
            com.google.android.exoplayer2.PlaybackInfo r2 = r0.playbackInfo
            com.google.android.exoplayer2.source.TrackGroupArray r4 = r8.getTrackGroups()
            com.google.android.exoplayer2.trackselection.TrackSelectorResult r5 = r8.getTrackSelectorResult()
            com.google.android.exoplayer2.PlaybackInfo r2 = r2.copyWithTrackInfo(r4, r5)
            r0.playbackInfo = r2
            com.google.android.exoplayer2.MediaPeriodQueue r2 = r0.queue
            com.google.android.exoplayer2.MediaPeriodHolder r2 = r2.getPlayingPeriod()
            r0.enableRenderers(r2, r1, r3)
            goto Le5
        Lcb:
            com.google.android.exoplayer2.MediaPeriodQueue r1 = r0.queue
            r1.removeAfter(r2)
            boolean r1 = r2.prepared
            if (r1 == 0) goto Le5
            com.google.android.exoplayer2.MediaPeriodInfo r1 = r2.info
            long r3 = r1.startPositionUs
            long r10 = r0.rendererPositionUs
            long r10 = r2.toPeriodTime(r10)
            long r3 = java.lang.Math.max(r3, r10)
            r2.applyTrackSelection(r9, r3, r14)
        Le5:
            r0.handleLoadingMediaPeriodChanged(r7)
            com.google.android.exoplayer2.PlaybackInfo r1 = r0.playbackInfo
            int r1 = r1.playbackState
            if (r1 == r15) goto Lfa
            r0.maybeContinueLoading()
            r0.updatePlaybackPositions()
            com.google.android.exoplayer2.util.HandlerWrapper r0 = r0.handler
            r1 = 2
            r0.sendEmptyMessage(r1)
        Lfa:
            java.lang.String r0 = "reselectTracksInternal() OUT"
            com.google.android.exoplayer2.util.Log.d(r6, r0)
            return
        L100:
            if (r2 != r3) goto L103
            r4 = r14
        L103:
            com.google.android.exoplayer2.MediaPeriodHolder r2 = r2.getNext()
            goto L1f
        L109:
            return
    }

    private void resetInternal(boolean r27, boolean r28, boolean r29, boolean r30, boolean r31) {
            r26 = this;
            r1 = r26
            r2 = r27
            r3 = r28
            r4 = r29
            r5 = r30
            r6 = r31
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r7 = "resetInternal() resetRenderers: "
            r0.<init>(r7)
            r0.append(r2)
            java.lang.String r7 = " releaseMediaSource: "
            r0.append(r7)
            r0.append(r3)
            java.lang.String r7 = " resetPosition: "
            r0.append(r7)
            r0.append(r4)
            java.lang.String r7 = " resetState: "
            r0.append(r7)
            r0.append(r5)
            java.lang.String r7 = " resetError: "
            r0.append(r7)
            r0.append(r6)
            java.lang.String r0 = r0.toString()
            java.lang.String r7 = "ExoPlayerImplInternal"
            com.google.android.exoplayer2.util.Log.d(r7, r0)
            com.google.android.exoplayer2.util.HandlerWrapper r0 = r1.handler
            r8 = 2
            r0.removeMessages(r8)
            r8 = 0
            r1.rebuffering = r8
            com.google.android.exoplayer2.DefaultMediaClock r0 = r1.mediaClock
            r0.stop()
            r9 = 0
            r1.rendererPositionUs = r9
            com.google.android.exoplayer2.Renderer[] r9 = r1.enabledRenderers
            int r10 = r9.length
            r11 = r8
        L55:
            if (r11 >= r10) goto L66
            r0 = r9[r11]
            r1.disableRenderer(r0)     // Catch: java.lang.Throwable -> L5d
            goto L63
        L5d:
            r0 = move-exception
            java.lang.String r12 = "Disable failed."
            com.google.android.exoplayer2.util.Log.e(r7, r12, r0)
        L63:
            int r11 = r11 + 1
            goto L55
        L66:
            if (r2 == 0) goto L7d
            com.google.android.exoplayer2.Renderer[] r2 = r1.renderers
            int r9 = r2.length
            r10 = r8
        L6c:
            if (r10 >= r9) goto L7d
            r0 = r2[r10]
            r0.reset()     // Catch: java.lang.RuntimeException -> L74
            goto L7a
        L74:
            r0 = move-exception
            java.lang.String r11 = "Reset failed."
            com.google.android.exoplayer2.util.Log.e(r7, r11, r0)
        L7a:
            int r10 = r10 + 1
            goto L6c
        L7d:
            com.google.android.exoplayer2.Renderer[] r0 = new com.google.android.exoplayer2.Renderer[r8]
            r1.enabledRenderers = r0
            com.google.android.exoplayer2.MediaPeriodQueue r0 = r1.queue
            r0.resetCaching()
            r2 = 0
            if (r4 == 0) goto L8c
            r1.pendingInitialSeekPosition = r2
            goto Lc3
        L8c:
            if (r5 == 0) goto Lc3
            com.google.android.exoplayer2.ExoPlayerImplInternal$SeekPosition r0 = r1.pendingInitialSeekPosition
            if (r0 != 0) goto Lc1
            com.google.android.exoplayer2.PlaybackInfo r0 = r1.playbackInfo
            com.google.android.exoplayer2.Timeline r0 = r0.timeline
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Lc1
            com.google.android.exoplayer2.PlaybackInfo r0 = r1.playbackInfo
            com.google.android.exoplayer2.Timeline r4 = r0.timeline
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r0 = r0.periodId
            java.lang.Object r0 = r0.periodUid
            com.google.android.exoplayer2.Timeline$Period r7 = r1.period
            r4.getPeriodByUid(r0, r7)
            com.google.android.exoplayer2.PlaybackInfo r0 = r1.playbackInfo
            long r9 = r0.positionUs
            com.google.android.exoplayer2.Timeline$Period r0 = r1.period
            long r11 = r0.getPositionInWindowUs()
            long r11 = r11 + r9
            com.google.android.exoplayer2.ExoPlayerImplInternal$SeekPosition r0 = new com.google.android.exoplayer2.ExoPlayerImplInternal$SeekPosition
            com.google.android.exoplayer2.Timeline r4 = com.google.android.exoplayer2.Timeline.EMPTY
            com.google.android.exoplayer2.Timeline$Period r7 = r1.period
            int r7 = r7.windowIndex
            r0.<init>(r4, r7, r11)
            r1.pendingInitialSeekPosition = r0
        Lc1:
            r0 = 1
            r4 = r0
        Lc3:
            com.google.android.exoplayer2.AudioFadeControl r0 = r1.audioFadeControl     // Catch: com.google.android.exoplayer2.ExoPlaybackException -> Lc9
            r0.reset()     // Catch: com.google.android.exoplayer2.ExoPlaybackException -> Lc9
            goto Lcd
        Lc9:
            r0 = move-exception
            r0.printStackTrace()
        Lcd:
            com.google.android.exoplayer2.MediaPeriodQueue r0 = r1.queue
            r7 = r5 ^ 1
            r0.clear(r7)
            r1.shouldContinueLoading = r8
            if (r5 == 0) goto Lfe
            com.google.android.exoplayer2.MediaPeriodQueue r0 = r1.queue
            com.google.android.exoplayer2.Timeline r7 = com.google.android.exoplayer2.Timeline.EMPTY
            r0.setTimeline(r7)
            java.util.ArrayList<com.google.android.exoplayer2.ExoPlayerImplInternal$PendingMessageInfo> r0 = r1.pendingMessages
            java.util.Iterator r0 = r0.iterator()
        Le5:
            boolean r7 = r0.hasNext()
            if (r7 == 0) goto Lf7
            java.lang.Object r7 = r0.next()
            com.google.android.exoplayer2.ExoPlayerImplInternal$PendingMessageInfo r7 = (com.google.android.exoplayer2.ExoPlayerImplInternal.PendingMessageInfo) r7
            com.google.android.exoplayer2.PlayerMessage r7 = r7.message
            r7.markAsProcessed(r8)
            goto Le5
        Lf7:
            java.util.ArrayList<com.google.android.exoplayer2.ExoPlayerImplInternal$PendingMessageInfo> r0 = r1.pendingMessages
            r0.clear()
            r1.nextPendingMessageIndex = r8
        Lfe:
            if (r4 == 0) goto L10e
            com.google.android.exoplayer2.PlaybackInfo r0 = r1.playbackInfo
            boolean r7 = r1.shuffleModeEnabled
            com.google.android.exoplayer2.Timeline$Window r8 = r1.window
            com.google.android.exoplayer2.Timeline$Period r9 = r1.period
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r0 = r0.getDummyFirstMediaPeriodId(r7, r8, r9)
        L10c:
            r7 = r0
            goto L113
        L10e:
            com.google.android.exoplayer2.PlaybackInfo r0 = r1.playbackInfo
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r0 = r0.periodId
            goto L10c
        L113:
            r8 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r4 == 0) goto L11c
            r10 = r8
            goto L120
        L11c:
            com.google.android.exoplayer2.PlaybackInfo r0 = r1.playbackInfo
            long r10 = r0.positionUs
        L120:
            if (r4 == 0) goto L123
            goto L127
        L123:
            com.google.android.exoplayer2.PlaybackInfo r0 = r1.playbackInfo
            long r8 = r0.contentPositionUs
        L127:
            com.google.android.exoplayer2.PlaybackInfo r5 = new com.google.android.exoplayer2.PlaybackInfo
            if (r30 == 0) goto L12e
            com.google.android.exoplayer2.Timeline r0 = com.google.android.exoplayer2.Timeline.EMPTY
            goto L132
        L12e:
            com.google.android.exoplayer2.PlaybackInfo r0 = r1.playbackInfo
            com.google.android.exoplayer2.Timeline r0 = r0.timeline
        L132:
            com.google.android.exoplayer2.PlaybackInfo r4 = r1.playbackInfo
            int r12 = r4.playbackState
            if (r6 == 0) goto L13a
            r13 = r2
            goto L13d
        L13a:
            com.google.android.exoplayer2.ExoPlaybackException r6 = r4.playbackError
            r13 = r6
        L13d:
            if (r30 == 0) goto L143
            com.google.android.exoplayer2.source.TrackGroupArray r6 = com.google.android.exoplayer2.source.TrackGroupArray.EMPTY
        L141:
            r15 = r6
            goto L146
        L143:
            com.google.android.exoplayer2.source.TrackGroupArray r6 = r4.trackGroups
            goto L141
        L146:
            if (r30 == 0) goto L14d
            com.google.android.exoplayer2.trackselection.TrackSelectorResult r4 = r1.emptyTrackSelectorResult
        L14a:
            r16 = r4
            goto L150
        L14d:
            com.google.android.exoplayer2.trackselection.TrackSelectorResult r4 = r4.trackSelectorResult
            goto L14a
        L150:
            r20 = 0
            r14 = 0
            r17 = r7
            r18 = r10
            r22 = r10
            r24 = r10
            r10 = r8
            r8 = r24
            r6 = r0
            r5.<init>(r6, r7, r8, r10, r12, r13, r14, r15, r16, r17, r18, r20, r22)
            r1.playbackInfo = r5
            if (r3 == 0) goto L16f
            com.google.android.exoplayer2.source.MediaSource r0 = r1.mediaSource
            if (r0 == 0) goto L16f
            r0.releaseSource(r1)
            r1.mediaSource = r2
        L16f:
            return
    }

    private void resetRendererPosition(long r5) throws com.google.android.exoplayer2.ExoPlaybackException {
            r4 = this;
            com.google.android.exoplayer2.MediaPeriodQueue r0 = r4.queue
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r0.getPlayingPeriod()
            if (r0 != 0) goto L9
            goto Ld
        L9:
            long r5 = r0.toRendererTime(r5)
        Ld:
            r4.rendererPositionUs = r5
            com.google.android.exoplayer2.DefaultMediaClock r0 = r4.mediaClock
            r0.resetPosition(r5)
            com.google.android.exoplayer2.Renderer[] r5 = r4.enabledRenderers
            int r6 = r5.length
            r0 = 0
        L18:
            if (r0 >= r6) goto L24
            r1 = r5[r0]
            long r2 = r4.rendererPositionUs
            r1.resetPosition(r2)
            int r0 = r0 + 1
            goto L18
        L24:
            r4.notifyTrackSelectionDiscontinuity()
            return
    }

    private boolean resolvePendingMessagePosition(com.google.android.exoplayer2.ExoPlayerImplInternal.PendingMessageInfo r7) {
            r6 = this;
            java.lang.Object r0 = r7.resolvedPeriodUid
            r1 = 0
            if (r0 != 0) goto L3f
            com.google.android.exoplayer2.ExoPlayerImplInternal$SeekPosition r0 = new com.google.android.exoplayer2.ExoPlayerImplInternal$SeekPosition
            com.google.android.exoplayer2.PlayerMessage r2 = r7.message
            com.google.android.exoplayer2.Timeline r2 = r2.getTimeline()
            com.google.android.exoplayer2.PlayerMessage r3 = r7.message
            int r3 = r3.getWindowIndex()
            com.google.android.exoplayer2.PlayerMessage r4 = r7.message
            long r4 = r4.getPositionMs()
            long r4 = com.google.android.exoplayer2.C.msToUs(r4)
            r0.<init>(r2, r3, r4)
            android.util.Pair r0 = r6.resolveSeekPosition(r0, r1)
            if (r0 != 0) goto L27
            return r1
        L27:
            com.google.android.exoplayer2.PlaybackInfo r6 = r6.playbackInfo
            com.google.android.exoplayer2.Timeline r6 = r6.timeline
            java.lang.Object r1 = r0.first
            int r6 = r6.getIndexOfPeriod(r1)
            java.lang.Object r1 = r0.second
            java.lang.Long r1 = (java.lang.Long) r1
            long r1 = r1.longValue()
            java.lang.Object r0 = r0.first
            r7.setResolvedPosition(r6, r1, r0)
            goto L4d
        L3f:
            com.google.android.exoplayer2.PlaybackInfo r6 = r6.playbackInfo
            com.google.android.exoplayer2.Timeline r6 = r6.timeline
            int r6 = r6.getIndexOfPeriod(r0)
            r0 = -1
            if (r6 != r0) goto L4b
            return r1
        L4b:
            r7.resolvedPeriodIndex = r6
        L4d:
            r6 = 1
            return r6
    }

    private void resolvePendingMessagePositions() {
            r3 = this;
            java.util.ArrayList<com.google.android.exoplayer2.ExoPlayerImplInternal$PendingMessageInfo> r0 = r3.pendingMessages
            int r0 = r0.size()
            int r0 = r0 + (-1)
        L8:
            if (r0 < 0) goto L2e
            java.util.ArrayList<com.google.android.exoplayer2.ExoPlayerImplInternal$PendingMessageInfo> r1 = r3.pendingMessages
            java.lang.Object r1 = r1.get(r0)
            com.google.android.exoplayer2.ExoPlayerImplInternal$PendingMessageInfo r1 = (com.google.android.exoplayer2.ExoPlayerImplInternal.PendingMessageInfo) r1
            boolean r1 = r3.resolvePendingMessagePosition(r1)
            if (r1 != 0) goto L2b
            java.util.ArrayList<com.google.android.exoplayer2.ExoPlayerImplInternal$PendingMessageInfo> r1 = r3.pendingMessages
            java.lang.Object r1 = r1.get(r0)
            com.google.android.exoplayer2.ExoPlayerImplInternal$PendingMessageInfo r1 = (com.google.android.exoplayer2.ExoPlayerImplInternal.PendingMessageInfo) r1
            com.google.android.exoplayer2.PlayerMessage r1 = r1.message
            r2 = 0
            r1.markAsProcessed(r2)
            java.util.ArrayList<com.google.android.exoplayer2.ExoPlayerImplInternal$PendingMessageInfo> r1 = r3.pendingMessages
            r1.remove(r0)
        L2b:
            int r0 = r0 + (-1)
            goto L8
        L2e:
            java.util.ArrayList<com.google.android.exoplayer2.ExoPlayerImplInternal$PendingMessageInfo> r3 = r3.pendingMessages
            java.util.Collections.sort(r3)
            return
    }

    private android.util.Pair<java.lang.Object, java.lang.Long> resolveSeekPosition(com.google.android.exoplayer2.ExoPlayerImplInternal.SeekPosition r11, boolean r12) {
            r10 = this;
            com.google.android.exoplayer2.PlaybackInfo r0 = r10.playbackInfo
            com.google.android.exoplayer2.Timeline r0 = r0.timeline
            com.google.android.exoplayer2.Timeline r1 = r11.timeline
            boolean r2 = r0.isEmpty()
            r3 = 0
            if (r2 == 0) goto Le
            return r3
        Le:
            boolean r2 = r1.isEmpty()
            if (r2 == 0) goto L16
            r4 = r0
            goto L17
        L16:
            r4 = r1
        L17:
            com.google.android.exoplayer2.Timeline$Window r5 = r10.window     // Catch: java.lang.IndexOutOfBoundsException -> L4c
            com.google.android.exoplayer2.Timeline$Period r6 = r10.period     // Catch: java.lang.IndexOutOfBoundsException -> L4c
            int r7 = r11.windowIndex     // Catch: java.lang.IndexOutOfBoundsException -> L4c
            long r8 = r11.windowPositionUs     // Catch: java.lang.IndexOutOfBoundsException -> L4c
            android.util.Pair r11 = r4.getPeriodPosition(r5, r6, r7, r8)     // Catch: java.lang.IndexOutOfBoundsException -> L4c
            if (r0 != r4) goto L26
            return r11
        L26:
            java.lang.Object r1 = r11.first
            int r1 = r0.getIndexOfPeriod(r1)
            r2 = -1
            if (r1 == r2) goto L30
            return r11
        L30:
            if (r12 == 0) goto L4c
            java.lang.Object r11 = r11.first
            java.lang.Object r11 = r10.resolveSubsequentPeriod(r11, r4, r0)
            if (r11 == 0) goto L4c
            com.google.android.exoplayer2.Timeline$Period r12 = r10.period
            com.google.android.exoplayer2.Timeline$Period r11 = r0.getPeriodByUid(r11, r12)
            int r11 = r11.windowIndex
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            android.util.Pair r10 = r10.getPeriodPosition(r0, r11, r1)
            return r10
        L4c:
            return r3
    }

    private java.lang.Object resolveSubsequentPeriod(java.lang.Object r10, com.google.android.exoplayer2.Timeline r11, com.google.android.exoplayer2.Timeline r12) {
            r9 = this;
            int r10 = r11.getIndexOfPeriod(r10)
            int r0 = r11.getPeriodCount()
            r1 = -1
            r2 = 0
            r4 = r10
            r10 = r1
        Lc:
            if (r2 >= r0) goto L2c
            if (r10 != r1) goto L2c
            com.google.android.exoplayer2.Timeline$Period r5 = r9.period
            com.google.android.exoplayer2.Timeline$Window r6 = r9.window
            int r7 = r9.repeatMode
            boolean r8 = r9.shuffleModeEnabled
            r3 = r11
            int r4 = r3.getNextPeriodIndex(r4, r5, r6, r7, r8)
            if (r4 != r1) goto L20
            goto L2c
        L20:
            java.lang.Object r10 = r3.getUidOfPeriod(r4)
            int r10 = r12.getIndexOfPeriod(r10)
            int r2 = r2 + 1
            r11 = r3
            goto Lc
        L2c:
            if (r10 != r1) goto L30
            r9 = 0
            return r9
        L30:
            java.lang.Object r9 = r12.getUidOfPeriod(r10)
            return r9
    }

    private void scheduleNextWork(long r3, long r5) {
            r2 = this;
            com.google.android.exoplayer2.util.HandlerWrapper r0 = r2.handler
            r1 = 2
            r0.removeMessages(r1)
            com.google.android.exoplayer2.util.HandlerWrapper r2 = r2.handler
            long r3 = r3 + r5
            r2.sendEmptyMessageAtTime(r1, r3)
            return
    }

    private void seekToCurrentPosition(boolean r8) throws com.google.android.exoplayer2.ExoPlaybackException {
            r7 = this;
            com.google.android.exoplayer2.MediaPeriodQueue r0 = r7.queue
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r0.getPlayingPeriod()
            com.google.android.exoplayer2.MediaPeriodInfo r0 = r0.info
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r2 = r0.f52481id
            com.google.android.exoplayer2.PlaybackInfo r0 = r7.playbackInfo
            long r0 = r0.positionUs
            r3 = 1
            long r3 = r7.seekToPeriodPosition(r2, r0, r3)
            com.google.android.exoplayer2.PlaybackInfo r0 = r7.playbackInfo
            long r0 = r0.positionUs
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 == 0) goto L2e
            com.google.android.exoplayer2.PlaybackInfo r0 = r7.playbackInfo
            long r5 = r0.contentPositionUs
            r1 = r7
            com.google.android.exoplayer2.PlaybackInfo r7 = r1.copyWithNewPosition(r2, r3, r5)
            r1.playbackInfo = r7
            if (r8 == 0) goto L2e
            com.google.android.exoplayer2.ExoPlayerImplInternal$PlaybackInfoUpdate r7 = r1.playbackInfoUpdate
            r8 = 4
            r7.setPositionDiscontinuity(r8)
        L2e:
            return
    }

    private void seekToInternal(com.google.android.exoplayer2.ExoPlayerImplInternal.SeekPosition r21) throws com.google.android.exoplayer2.ExoPlaybackException {
            r20 = this;
            r1 = r20
            r0 = r21
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "seekToInternal() seekPosition: "
            r2.<init>(r3)
            long r4 = r0.windowPositionUs
            r2.append(r4)
            java.lang.String r2 = r2.toString()
            java.lang.String r4 = "ExoPlayerImplInternal"
            com.google.android.exoplayer2.util.Log.d(r4, r2)
            com.google.android.exoplayer2.ExoPlayerImplInternal$PlaybackInfoUpdate r2 = r1.playbackInfoUpdate
            r7 = 1
            r2.incrementPendingOperationAcks(r7)
            android.util.Pair r2 = r1.resolveSeekPosition(r0, r7)
            r8 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r10 = 0
            if (r2 != 0) goto L54
            com.google.android.exoplayer2.PlaybackInfo r2 = r1.playbackInfo
            boolean r11 = r1.shuffleModeEnabled
            com.google.android.exoplayer2.Timeline$Window r12 = r1.window
            com.google.android.exoplayer2.Timeline$Period r13 = r1.period
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r2 = r2.getDummyFirstMediaPeriodId(r11, r12, r13)
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>(r3)
            long r12 = r0.windowPositionUs
            r11.append(r12)
            java.lang.String r3 = " NOT RESOLVED"
            r11.append(r3)
            java.lang.String r3 = r11.toString()
            com.google.android.exoplayer2.util.Log.d(r4, r3)
            r11 = r2
            r12 = r7
            r3 = r8
            r13 = r3
            r15 = 0
            goto La5
        L54:
            java.lang.Object r3 = r2.first
            java.lang.Object r11 = r2.second
            java.lang.Long r11 = (java.lang.Long) r11
            long r11 = r11.longValue()
            com.google.android.exoplayer2.MediaPeriodQueue r13 = r1.queue
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r3 = r13.resolveMediaPeriodIdForAds(r3, r11)
            boolean r13 = r3.isAd()
            if (r13 == 0) goto L70
            r2 = r7
            r13 = 0
            r15 = 0
            goto L83
        L70:
            java.lang.Object r2 = r2.second
            java.lang.Long r2 = (java.lang.Long) r2
            long r13 = r2.longValue()
            r15 = 0
            long r5 = r0.windowPositionUs
            int r2 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r2 != 0) goto L82
            r2 = r7
            goto L83
        L82:
            r2 = r10
        L83:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "seekToInternal() RESOLVED periodUid: "
            r5.<init>(r6)
            java.lang.Object r6 = r3.periodUid
            r5.append(r6)
            java.lang.String r6 = " periodPosition: "
            r5.append(r6)
            r5.append(r13)
            java.lang.String r5 = r5.toString()
            com.google.android.exoplayer2.util.Log.d(r4, r5)
            r18 = r11
            r11 = r3
            r3 = r13
            r13 = r18
            r12 = r2
        La5:
            r2 = 2
            com.google.android.exoplayer2.source.MediaSource r5 = r1.mediaSource     // Catch: java.lang.Throwable -> Ld5
            if (r5 == 0) goto Lae
            int r5 = r1.pendingPrepareCount     // Catch: java.lang.Throwable -> Ld5
            if (r5 <= 0) goto Lb4
        Lae:
            r15 = r2
            r8 = r3
            r2 = r11
            r5 = r13
            goto L157
        Lb4:
            int r0 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r0 != 0) goto Ld9
            r0 = 4
            r1.setState(r0)     // Catch: java.lang.Throwable -> Ld5
            r5 = 0
            r6 = 1
            r8 = r2
            r2 = 0
            r15 = r3
            r3 = 0
            r4 = 1
            r18 = r15
            r15 = r8
            r8 = r18
            r1.resetInternal(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> Lcf
            r2 = r11
            r5 = r13
            goto L159
        Lcf:
            r0 = move-exception
        Ld0:
            r3 = r8
        Ld1:
            r2 = r11
            r5 = r13
            goto L163
        Ld5:
            r0 = move-exception
            r15 = r2
            r8 = r3
            goto Ld1
        Ld9:
            r8 = r3
            com.google.android.exoplayer2.PlaybackInfo r0 = r1.playbackInfo     // Catch: java.lang.Throwable -> L140
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r0 = r0.periodId     // Catch: java.lang.Throwable -> L140
            boolean r0 = r11.equals(r0)     // Catch: java.lang.Throwable -> L140
            if (r0 == 0) goto L145
            com.google.android.exoplayer2.MediaPeriodQueue r0 = r1.queue     // Catch: java.lang.Throwable -> L140
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r0.getPlayingPeriod()     // Catch: java.lang.Throwable -> L140
            if (r0 == 0) goto L100
            boolean r3 = r0.prepared     // Catch: java.lang.Throwable -> Lfd
            if (r3 == 0) goto L100
            int r3 = (r8 > r15 ? 1 : (r8 == r15 ? 0 : -1))
            if (r3 == 0) goto L100
            com.google.android.exoplayer2.source.MediaPeriod r0 = r0.mediaPeriod     // Catch: java.lang.Throwable -> Lfd
            com.google.android.exoplayer2.SeekParameters r3 = r1.seekParameters     // Catch: java.lang.Throwable -> Lfd
            long r3 = r0.getAdjustedSeekPositionUs(r8, r3)     // Catch: java.lang.Throwable -> Lfd
            goto L101
        Lfd:
            r0 = move-exception
            r15 = r2
            goto Ld0
        L100:
            r3 = r8
        L101:
            long r5 = com.google.android.exoplayer2.C.usToMs(r3)     // Catch: java.lang.Throwable -> L140
            com.google.android.exoplayer2.PlaybackInfo r0 = r1.playbackInfo     // Catch: java.lang.Throwable -> L140
            r16 = r3
            long r2 = r0.positionUs     // Catch: java.lang.Throwable -> L134
            long r2 = com.google.android.exoplayer2.C.usToMs(r2)     // Catch: java.lang.Throwable -> L134
            int r0 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r0 != 0) goto L13a
            com.google.android.exoplayer2.PlaybackInfo r0 = r1.playbackInfo     // Catch: java.lang.Throwable -> L134
            long r3 = r0.positionUs     // Catch: java.lang.Throwable -> L134
            r2 = r11
            r5 = r13
            r15 = 2
            com.google.android.exoplayer2.PlaybackInfo r0 = r1.copyWithNewPosition(r2, r3, r5)
            r1.playbackInfo = r0
            if (r12 == 0) goto L127
        L122:
            com.google.android.exoplayer2.ExoPlayerImplInternal$PlaybackInfoUpdate r0 = r1.playbackInfoUpdate
            r0.setPositionDiscontinuity(r15)
        L127:
            r1.maybeReleaseFadeOutPeriod(r7)
            com.google.android.exoplayer2.AudioFadeControl r0 = r1.audioFadeControl
            r0.reset()
            r1.shouldStartCrossFade = r10
            r1.shouldDisplayFadeInMetadata = r10
            return
        L134:
            r0 = move-exception
            r2 = r11
            r5 = r13
            r15 = 2
        L138:
            r3 = r8
            goto L163
        L13a:
            r15 = 2
            r3 = r16
        L13d:
            r2 = r11
            r5 = r13
            goto L148
        L140:
            r0 = move-exception
            r15 = r2
            r2 = r11
            r5 = r13
            goto L138
        L145:
            r15 = r2
            r3 = r8
            goto L13d
        L148:
            long r3 = r1.seekToPeriodPosition(r2, r3)     // Catch: java.lang.Throwable -> L155
            int r0 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r0 == 0) goto L152
            r0 = r7
            goto L153
        L152:
            r0 = r10
        L153:
            r12 = r12 | r0
            goto L15a
        L155:
            r0 = move-exception
            goto L138
        L157:
            r1.pendingInitialSeekPosition = r0     // Catch: java.lang.Throwable -> L155
        L159:
            r3 = r8
        L15a:
            com.google.android.exoplayer2.PlaybackInfo r0 = r1.copyWithNewPosition(r2, r3, r5)
            r1.playbackInfo = r0
            if (r12 == 0) goto L127
            goto L122
        L163:
            com.google.android.exoplayer2.PlaybackInfo r2 = r1.copyWithNewPosition(r2, r3, r5)
            r1.playbackInfo = r2
            if (r12 == 0) goto L170
            com.google.android.exoplayer2.ExoPlayerImplInternal$PlaybackInfoUpdate r2 = r1.playbackInfoUpdate
            r2.setPositionDiscontinuity(r15)
        L170:
            r1.maybeReleaseFadeOutPeriod(r7)
            com.google.android.exoplayer2.AudioFadeControl r2 = r1.audioFadeControl
            r2.reset()
            r1.shouldStartCrossFade = r10
            r1.shouldDisplayFadeInMetadata = r10
            throw r0
    }

    private long seekToPeriodPosition(com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r3, long r4) throws com.google.android.exoplayer2.ExoPlaybackException {
            r2 = this;
            com.google.android.exoplayer2.MediaPeriodQueue r0 = r2.queue
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r0.getPlayingPeriod()
            com.google.android.exoplayer2.MediaPeriodQueue r1 = r2.queue
            com.google.android.exoplayer2.MediaPeriodHolder r1 = r1.getReadingPeriod()
            if (r0 == r1) goto L10
            r0 = 1
            goto L11
        L10:
            r0 = 0
        L11:
            long r2 = r2.seekToPeriodPosition(r3, r4, r0)
            return r2
    }

    private long seekToPeriodPosition(com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r11, long r12, boolean r14) throws com.google.android.exoplayer2.ExoPlaybackException {
            r10 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "seekToPeriodPosition() periodUid: "
            r0.<init>(r1)
            java.lang.Object r1 = r11.periodUid
            r0.append(r1)
            java.lang.String r1 = " position: "
            r0.append(r1)
            r0.append(r12)
            java.lang.String r1 = " forceDisableRenderers: "
            r0.append(r1)
            r0.append(r14)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "ExoPlayerImplInternal"
            com.google.android.exoplayer2.util.Log.d(r1, r0)
            r10.stopRenderers()
            r0 = 0
            r10.rebuffering = r0
            com.google.android.exoplayer2.PlaybackInfo r2 = r10.playbackInfo
            int r3 = r2.playbackState
            r4 = 2
            r5 = 1
            if (r3 == r5) goto L3e
            com.google.android.exoplayer2.Timeline r2 = r2.timeline
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L3e
            r10.setState(r4)
        L3e:
            com.google.android.exoplayer2.MediaPeriodQueue r2 = r10.queue
            r2.resetCaching()
            com.google.android.exoplayer2.MediaPeriodQueue r2 = r10.queue
            com.google.android.exoplayer2.MediaPeriodHolder r2 = r2.getPlayingPeriod()
            r3 = r2
        L4a:
            if (r3 == 0) goto L67
            com.google.android.exoplayer2.MediaPeriodInfo r6 = r3.info
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r6 = r6.f52481id
            boolean r6 = r11.equals(r6)
            if (r6 == 0) goto L60
            boolean r6 = r3.prepared
            if (r6 == 0) goto L60
            com.google.android.exoplayer2.MediaPeriodQueue r11 = r10.queue
            r11.removeAfter(r3)
            goto L67
        L60:
            com.google.android.exoplayer2.MediaPeriodQueue r3 = r10.queue
            com.google.android.exoplayer2.MediaPeriodHolder r3 = r3.advancePlayingPeriod()
            goto L4a
        L67:
            r6 = 0
            if (r14 != 0) goto L77
            if (r2 != r3) goto L77
            if (r3 == 0) goto L94
            long r8 = r3.toRendererTime(r12)
            int r11 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r11 >= 0) goto L94
        L77:
            com.google.android.exoplayer2.Renderer[] r11 = r10.enabledRenderers
            int r14 = r11.length
            r2 = r0
        L7b:
            if (r2 >= r14) goto L85
            r8 = r11[r2]
            r10.disableRenderer(r8)
            int r2 = r2 + 1
            goto L7b
        L85:
            com.google.android.exoplayer2.Renderer[] r11 = new com.google.android.exoplayer2.Renderer[r0]
            r10.enabledRenderers = r11
            java.lang.String r11 = "seekToPeriodPosition() oldPlayingPeriodHolder IS NULL"
            com.google.android.exoplayer2.util.Log.d(r1, r11)
            if (r3 == 0) goto L93
            r3.setRendererOffset(r6)
        L93:
            r2 = 0
        L94:
            if (r3 == 0) goto Lb5
            r10.updatePlayingPeriodRenderers(r2, r5)
            boolean r11 = r3.hasEnabledTracks
            if (r11 == 0) goto Lae
            com.google.android.exoplayer2.source.MediaPeriod r11 = r3.mediaPeriod
            long r12 = r11.seekToUs(r12)
            com.google.android.exoplayer2.source.MediaPeriod r11 = r3.mediaPeriod
            long r1 = r10.backBufferDurationUs
            long r1 = r12 - r1
            boolean r14 = r10.retainBackBufferFromKeyframe
            r11.discardBuffer(r1, r14)
        Lae:
            r10.resetRendererPosition(r12)
            r10.maybeContinueLoading()
            goto Lc9
        Lb5:
            com.google.android.exoplayer2.MediaPeriodQueue r11 = r10.queue
            r11.clear(r5)
            com.google.android.exoplayer2.PlaybackInfo r11 = r10.playbackInfo
            com.google.android.exoplayer2.source.TrackGroupArray r14 = com.google.android.exoplayer2.source.TrackGroupArray.EMPTY
            com.google.android.exoplayer2.trackselection.TrackSelectorResult r1 = r10.emptyTrackSelectorResult
            com.google.android.exoplayer2.PlaybackInfo r11 = r11.copyWithTrackInfo(r14, r1)
            r10.playbackInfo = r11
            r10.resetRendererPosition(r12)
        Lc9:
            r10.handleLoadingMediaPeriodChanged(r0)
            com.google.android.exoplayer2.util.HandlerWrapper r10 = r10.handler
            r10.sendEmptyMessage(r4)
            return r12
    }

    private void sendMessageInternal(com.google.android.exoplayer2.PlayerMessage r5) throws com.google.android.exoplayer2.ExoPlaybackException {
            r4 = this;
            long r0 = r5.getPositionMs()
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L11
            r4.sendMessageToTarget(r5)
            return
        L11:
            com.google.android.exoplayer2.source.MediaSource r0 = r4.mediaSource
            if (r0 == 0) goto L35
            int r0 = r4.pendingPrepareCount
            if (r0 <= 0) goto L1a
            goto L35
        L1a:
            com.google.android.exoplayer2.ExoPlayerImplInternal$PendingMessageInfo r0 = new com.google.android.exoplayer2.ExoPlayerImplInternal$PendingMessageInfo
            r0.<init>(r5)
            boolean r1 = r4.resolvePendingMessagePosition(r0)
            if (r1 == 0) goto L30
            java.util.ArrayList<com.google.android.exoplayer2.ExoPlayerImplInternal$PendingMessageInfo> r5 = r4.pendingMessages
            r5.add(r0)
            java.util.ArrayList<com.google.android.exoplayer2.ExoPlayerImplInternal$PendingMessageInfo> r4 = r4.pendingMessages
            java.util.Collections.sort(r4)
            return
        L30:
            r4 = 0
            r5.markAsProcessed(r4)
            return
        L35:
            java.util.ArrayList<com.google.android.exoplayer2.ExoPlayerImplInternal$PendingMessageInfo> r4 = r4.pendingMessages
            com.google.android.exoplayer2.ExoPlayerImplInternal$PendingMessageInfo r0 = new com.google.android.exoplayer2.ExoPlayerImplInternal$PendingMessageInfo
            r0.<init>(r5)
            r4.add(r0)
            return
    }

    private void sendMessageToTarget(com.google.android.exoplayer2.PlayerMessage r3) throws com.google.android.exoplayer2.ExoPlaybackException {
            r2 = this;
            android.os.Handler r0 = r3.getHandler()
            android.os.Looper r0 = r0.getLooper()
            com.google.android.exoplayer2.util.HandlerWrapper r1 = r2.handler
            android.os.Looper r1 = r1.getLooper()
            if (r0 != r1) goto L25
            r2.deliverMessage(r3)
            com.google.android.exoplayer2.PlaybackInfo r3 = r2.playbackInfo
            int r3 = r3.playbackState
            r0 = 3
            r1 = 2
            if (r3 == r0) goto L1f
            if (r3 != r1) goto L1e
            goto L1f
        L1e:
            return
        L1f:
            com.google.android.exoplayer2.util.HandlerWrapper r2 = r2.handler
            r2.sendEmptyMessage(r1)
            return
        L25:
            com.google.android.exoplayer2.util.HandlerWrapper r2 = r2.handler
            r0 = 16
            android.os.Message r2 = r2.obtainMessage(r0, r3)
            r2.sendToTarget()
            return
    }

    private void sendMessageToTargetThread(com.google.android.exoplayer2.PlayerMessage r3) {
            r2 = this;
            android.os.Handler r0 = r3.getHandler()
            android.os.Looper r1 = r0.getLooper()
            java.lang.Thread r1 = r1.getThread()
            boolean r1 = r1.isAlive()
            if (r1 != 0) goto L1e
            java.lang.String r2 = "TAG"
            java.lang.String r0 = "Trying to send message on a dead thread."
            com.google.android.exoplayer2.util.Log.w(r2, r0)
            r2 = 0
            r3.markAsProcessed(r2)
            return
        L1e:
            com.google.android.exoplayer2.q r1 = new com.google.android.exoplayer2.q
            r1.<init>(r2, r3)
            r0.post(r1)
            return
    }

    private void sendPlaybackParametersChangedInternal(com.google.android.exoplayer2.PlaybackParameters r3, boolean r4) {
            r2 = this;
            com.google.android.exoplayer2.util.HandlerWrapper r2 = r2.handler
            r0 = 0
            r1 = 17
            android.os.Message r2 = r2.obtainMessage(r1, r4, r0, r3)
            r2.sendToTarget()
            return
    }

    private void setAllRendererStreamsFinal() {
            r4 = this;
            com.google.android.exoplayer2.Renderer[] r4 = r4.renderers
            int r0 = r4.length
            r1 = 0
        L4:
            if (r1 >= r0) goto L14
            r2 = r4[r1]
            com.google.android.exoplayer2.source.SampleStream r3 = r2.getStream()
            if (r3 == 0) goto L11
            r2.setCurrentStreamFinal()
        L11:
            int r1 = r1 + 1
            goto L4
        L14:
            return
    }

    private void setForegroundModeInternal(boolean r5, java.util.concurrent.atomic.AtomicBoolean r6) {
            r4 = this;
            boolean r0 = r4.foregroundMode
            if (r0 == r5) goto L1c
            r4.foregroundMode = r5
            if (r5 != 0) goto L1c
            com.google.android.exoplayer2.Renderer[] r5 = r4.renderers
            int r0 = r5.length
            r1 = 0
        Lc:
            if (r1 >= r0) goto L1c
            r2 = r5[r1]
            int r3 = r2.getState()
            if (r3 != 0) goto L19
            r2.reset()
        L19:
            int r1 = r1 + 1
            goto Lc
        L1c:
            if (r6 == 0) goto L2b
            monitor-enter(r4)
            r5 = 1
            r6.set(r5)     // Catch: java.lang.Throwable -> L28
            r4.notifyAll()     // Catch: java.lang.Throwable -> L28
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L28
            return
        L28:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L28
            throw r5
        L2b:
            return
    }

    private void setPlayWhenReadyInternal(boolean r3) throws com.google.android.exoplayer2.ExoPlaybackException {
            r2 = this;
            r0 = 0
            r2.rebuffering = r0
            r2.playWhenReady = r3
            if (r3 != 0) goto Le
            r2.stopRenderers()
            r2.updatePlaybackPositions()
            return
        Le:
            com.google.android.exoplayer2.PlaybackInfo r3 = r2.playbackInfo
            int r3 = r3.playbackState
            r0 = 3
            r1 = 2
            if (r3 != r0) goto L1f
            r2.startRenderers()
            com.google.android.exoplayer2.util.HandlerWrapper r2 = r2.handler
            r2.sendEmptyMessage(r1)
            return
        L1f:
            if (r3 != r1) goto L26
            com.google.android.exoplayer2.util.HandlerWrapper r2 = r2.handler
            r2.sendEmptyMessage(r1)
        L26:
            return
    }

    private void setPlaybackParametersInternal(com.google.android.exoplayer2.PlaybackParameters r2) {
            r1 = this;
            com.google.android.exoplayer2.DefaultMediaClock r0 = r1.mediaClock
            r0.setPlaybackParameters(r2)
            com.google.android.exoplayer2.DefaultMediaClock r2 = r1.mediaClock
            com.google.android.exoplayer2.PlaybackParameters r2 = r2.getPlaybackParameters()
            r0 = 1
            r1.sendPlaybackParametersChangedInternal(r2, r0)
            return
    }

    private void setRepeatModeInternal(int r2) throws com.google.android.exoplayer2.ExoPlaybackException {
            r1 = this;
            r1.repeatMode = r2
            com.google.android.exoplayer2.MediaPeriodQueue r0 = r1.queue
            boolean r2 = r0.updateRepeatMode(r2)
            if (r2 != 0) goto Le
            r2 = 1
            r1.seekToCurrentPosition(r2)
        Le:
            r2 = 0
            r1.handleLoadingMediaPeriodChanged(r2)
            return
    }

    private void setSeekParametersInternal(com.google.android.exoplayer2.SeekParameters r1) {
            r0 = this;
            r0.seekParameters = r1
            return
    }

    private void setShuffleModeEnabledInternal(boolean r2) throws com.google.android.exoplayer2.ExoPlaybackException {
            r1 = this;
            r1.shuffleModeEnabled = r2
            com.google.android.exoplayer2.MediaPeriodQueue r0 = r1.queue
            boolean r2 = r0.updateShuffleModeEnabled(r2)
            if (r2 != 0) goto Le
            r2 = 1
            r1.seekToCurrentPosition(r2)
        Le:
            r2 = 0
            r1.handleLoadingMediaPeriodChanged(r2)
            return
    }

    private void setState(int r3) {
            r2 = this;
            com.google.android.exoplayer2.PlaybackInfo r0 = r2.playbackInfo
            int r1 = r0.playbackState
            if (r1 == r3) goto Lc
            com.google.android.exoplayer2.PlaybackInfo r3 = r0.copyWithPlaybackState(r3)
            r2.playbackInfo = r3
        Lc:
            return
    }

    private boolean shouldAdvanceFadeInPeriod() {
            r5 = this;
            boolean r0 = r5.playWhenReady
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            com.google.android.exoplayer2.AudioFadeControl r0 = r5.audioFadeControl
            boolean r0 = r0.isCrossFadeEnabled()
            if (r0 != 0) goto Lf
            return r1
        Lf:
            com.google.android.exoplayer2.AudioFadeControl r0 = r5.audioFadeControl
            boolean r0 = r0.isCrossFadeInProgress()
            if (r0 != 0) goto L18
            return r1
        L18:
            com.google.android.exoplayer2.MediaPeriodQueue r0 = r5.queue
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r0.getPlayingPeriod()
            if (r0 != 0) goto L21
            return r1
        L21:
            com.google.android.exoplayer2.MediaPeriodHolder r2 = r0.getNext()
            if (r2 != 0) goto L28
            return r1
        L28:
            com.google.android.exoplayer2.AudioFadeControl r3 = r5.audioFadeControl
            com.google.android.exoplayer2.AudioFadeControl$FadePhase r3 = r3.getCrossFadePhase()
            boolean r4 = r5.shouldDisplayFadeInMetadata
            if (r4 != 0) goto L5c
            com.google.android.exoplayer2.AudioFadeControl$FadePhase r4 = com.google.android.exoplayer2.AudioFadeControl.FadePhase.FADE_IN
            if (r3 == r4) goto L3a
            com.google.android.exoplayer2.AudioFadeControl$FadePhase r4 = com.google.android.exoplayer2.AudioFadeControl.FadePhase.COMPLETED
            if (r3 != r4) goto L5c
        L3a:
            r1 = 1
            r5.shouldDisplayFadeInMetadata = r1
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r3 = "shouldAdvanceFadeInPeriod() playingPeriodHolderUid: "
            r5.<init>(r3)
            java.lang.Object r0 = r0.uid
            r5.append(r0)
            java.lang.String r0 = " newPlayingPeriodUid: "
            r5.append(r0)
            java.lang.Object r0 = r2.uid
            r5.append(r0)
            java.lang.String r5 = r5.toString()
            java.lang.String r0 = "ExoPlayerImplInternal"
            com.google.android.exoplayer2.util.Log.d(r0, r5)
        L5c:
            return r1
    }

    private boolean shouldAdvancePlayingPeriod() {
            r7 = this;
            boolean r0 = r7.playWhenReady
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            com.google.android.exoplayer2.MediaPeriodQueue r0 = r7.queue
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r0.getPlayingPeriod()
            if (r0 != 0) goto Lf
            return r1
        Lf:
            com.google.android.exoplayer2.MediaPeriodHolder r2 = r0.getNext()
            if (r2 != 0) goto L16
            return r1
        L16:
            com.google.android.exoplayer2.MediaPeriodQueue r3 = r7.queue
            com.google.android.exoplayer2.MediaPeriodHolder r3 = r3.getReadingPeriod()
            if (r0 != r3) goto L25
            boolean r0 = r7.hasReadingPeriodFinishedReading()
            if (r0 != 0) goto L25
            return r1
        L25:
            long r3 = r7.rendererPositionUs
            long r5 = r2.getStartPositionRendererTime()
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 >= 0) goto L30
            return r1
        L30:
            com.google.android.exoplayer2.AudioFadeControl r0 = r7.audioFadeControl
            boolean r0 = r0.isCrossFadeEnabled()
            if (r0 == 0) goto L41
            com.google.android.exoplayer2.AudioFadeControl r0 = r7.audioFadeControl
            boolean r0 = r0.isCrossFadeInProgress()
            if (r0 == 0) goto L41
            return r1
        L41:
            long r0 = r2.getStartPositionRendererTime()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "shouldAdvancePlayingPeriod() TRUE rendererPositionUs: "
            r2.<init>(r3)
            long r3 = r7.rendererPositionUs
            r2.append(r3)
            java.lang.String r3 = " nextPlayingPeriodStartTime: "
            java.lang.String r4 = " deltaTime: "
            J3.B.c(r2, r3, r0, r4)
            long r3 = r7.rendererPositionUs
            long r0 = r0 - r3
            long r0 = java.lang.Math.abs(r0)
            r2.append(r0)
            java.lang.String r7 = r2.toString()
            java.lang.String r0 = "ExoPlayerImplInternal"
            com.google.android.exoplayer2.util.Log.d(r0, r7)
            r7 = 1
            return r7
    }

    private boolean shouldContinueLoading() {
            r5 = this;
            boolean r0 = r5.isLoadingPossible()
            if (r0 != 0) goto L8
            r5 = 0
            return r5
        L8:
            com.google.android.exoplayer2.MediaPeriodQueue r0 = r5.queue
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r0.getLoadingPeriod()
            long r0 = r0.getNextLoadPositionUs()
            long r0 = r5.getTotalBufferedDurationUs(r0)
            com.google.android.exoplayer2.DefaultMediaClock r2 = r5.mediaClock
            com.google.android.exoplayer2.PlaybackParameters r2 = r2.getPlaybackParameters()
            float r2 = r2.speed
            com.google.android.exoplayer2.LoadControl r3 = r5.loadControl
            com.google.android.exoplayer2.MediaPeriodQueue r4 = r5.queue
            com.google.android.exoplayer2.MediaPeriodHolder r4 = r4.getLoadingPeriod()
            com.google.android.exoplayer2.source.MediaPeriod r4 = r4.mediaPeriod
            boolean r4 = r4.continueLoadNext()
            if (r4 == 0) goto L35
            com.google.android.exoplayer2.MediaPeriodQueue r4 = r5.queue
            int r4 = r4.getBufferAheadPeriods()
            goto L36
        L35:
            r4 = -1
        L36:
            r3.setBufferAheadPeriods(r4)
            com.google.android.exoplayer2.LoadControl r5 = r5.loadControl
            boolean r5 = r5.shouldContinueLoading(r0, r2)
            return r5
    }

    private boolean shouldLoadNextMediaPeriodWithCrossFade() {
            r5 = this;
            com.google.android.exoplayer2.AudioFadeControl r0 = r5.audioFadeControl
            boolean r0 = r0.isCrossFadeEnabled()
            r1 = 1
            java.lang.String r2 = "ExoPlayerImplInternal"
            if (r0 != 0) goto L11
            java.lang.String r5 = "shouldLoadNextMediaPeriodWithCrossFade() should Load Next MediaPeriod because crossfade disabled."
            com.google.android.exoplayer2.util.Log.d(r2, r5)
            return r1
        L11:
            com.google.android.exoplayer2.MediaPeriodQueue r0 = r5.queue
            int r0 = r0.getLength()
            com.google.android.exoplayer2.AudioFadeControl r3 = r5.audioFadeControl
            boolean r3 = r3.isCrossFadeInProgress()
            r4 = 0
            if (r3 == 0) goto L45
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "shouldLoadNextMediaPeriodWithCrossFade() InProgress phase: "
            r1.<init>(r3)
            com.google.android.exoplayer2.AudioFadeControl r5 = r5.audioFadeControl
            com.google.android.exoplayer2.AudioFadeControl$FadePhase r5 = r5.getCrossFadePhase()
            r1.append(r5)
            java.lang.String r5 = " queueSize: "
            r1.append(r5)
            r1.append(r0)
            java.lang.String r5 = " can't load a new period"
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            com.google.android.exoplayer2.util.Log.e(r2, r5)
            return r4
        L45:
            r5 = 2
            if (r0 >= r5) goto L5a
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r3 = "shouldLoadNextMediaPeriodWithCrossFade() should Load Next MediaPeriod because queue length = "
            r5.<init>(r3)
            r5.append(r0)
            java.lang.String r5 = r5.toString()
            com.google.android.exoplayer2.util.Log.d(r2, r5)
            return r1
        L5a:
            return r4
    }

    private boolean shouldReleaseFadeOutPeriod(boolean r3) {
            r2 = this;
            boolean r0 = r2.playWhenReady
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            com.google.android.exoplayer2.AudioFadeControl r0 = r2.audioFadeControl
            boolean r0 = r0.isCrossFadeEnabled()
            if (r0 != 0) goto Lf
            return r1
        Lf:
            com.google.android.exoplayer2.AudioFadeControl r0 = r2.audioFadeControl
            boolean r0 = r0.isCrossFadeInProgress()
            if (r0 != 0) goto L18
            return r1
        L18:
            com.google.android.exoplayer2.MediaPeriodQueue r0 = r2.queue
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r0.getPlayingPeriod()
            if (r0 != 0) goto L21
            return r1
        L21:
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r0.getPrevious()
            if (r0 != 0) goto L28
            return r1
        L28:
            boolean r0 = r2.shouldDisplayFadeInMetadata
            if (r0 != 0) goto L2d
            return r1
        L2d:
            if (r3 != 0) goto L3b
            com.google.android.exoplayer2.AudioFadeControl r2 = r2.audioFadeControl
            com.google.android.exoplayer2.AudioFadeControl$FadePhase r2 = r2.getCrossFadePhase()
            com.google.android.exoplayer2.AudioFadeControl$FadePhase r3 = com.google.android.exoplayer2.AudioFadeControl.FadePhase.COMPLETED
            if (r2 != r3) goto L3a
            goto L3b
        L3a:
            return r1
        L3b:
            r2 = 1
            return r2
    }

    private boolean shouldTransitionToReadyState(boolean r6) {
            r5 = this;
            com.google.android.exoplayer2.Renderer[] r0 = r5.enabledRenderers
            int r0 = r0.length
            if (r0 != 0) goto La
            boolean r5 = r5.isTimelineReady()
            return r5
        La:
            r0 = 0
            if (r6 != 0) goto Le
            return r0
        Le:
            com.google.android.exoplayer2.PlaybackInfo r6 = r5.playbackInfo
            boolean r6 = r6.isLoading
            r1 = 1
            if (r6 != 0) goto L16
            return r1
        L16:
            com.google.android.exoplayer2.MediaPeriodQueue r6 = r5.queue
            com.google.android.exoplayer2.MediaPeriodHolder r6 = r6.getLoadingPeriod()
            boolean r2 = r6.isFullyBuffered()
            if (r2 == 0) goto L29
            com.google.android.exoplayer2.MediaPeriodInfo r6 = r6.info
            boolean r6 = r6.isFinal
            if (r6 == 0) goto L29
            goto L3f
        L29:
            com.google.android.exoplayer2.LoadControl r6 = r5.loadControl
            long r2 = r5.getTotalBufferedDurationUs()
            com.google.android.exoplayer2.DefaultMediaClock r4 = r5.mediaClock
            com.google.android.exoplayer2.PlaybackParameters r4 = r4.getPlaybackParameters()
            float r4 = r4.speed
            boolean r5 = r5.rebuffering
            boolean r5 = r6.shouldStartPlayback(r2, r4, r5)
            if (r5 == 0) goto L40
        L3f:
            return r1
        L40:
            return r0
    }

    private void startRenderers() throws com.google.android.exoplayer2.ExoPlaybackException {
            r4 = this;
            r0 = 0
            r4.rebuffering = r0
            com.google.android.exoplayer2.DefaultMediaClock r1 = r4.mediaClock
            r1.start()
            com.google.android.exoplayer2.Renderer[] r1 = r4.enabledRenderers
            int r2 = r1.length
        Lb:
            if (r0 >= r2) goto L15
            r3 = r1[r0]
            r3.start()
            int r0 = r0 + 1
            goto Lb
        L15:
            com.google.android.exoplayer2.AudioFadeControl r0 = r4.audioFadeControl
            boolean r0 = r0.isCrossFadeInProgress()
            if (r0 == 0) goto L22
            com.google.android.exoplayer2.AudioFadeControl r4 = r4.audioFadeControl
            r4.resumeFadeOut()
        L22:
            return
    }

    private void stopInternal(boolean r9, boolean r10, boolean r11) {
            r8 = this;
            r0 = 1
            r1 = 0
            if (r9 != 0) goto Lb
            boolean r9 = r8.foregroundMode
            if (r9 != 0) goto L9
            goto Lb
        L9:
            r3 = r1
            goto Lc
        Lb:
            r3 = r0
        Lc:
            r4 = 1
            r6 = r10
            r7 = r10
            r2 = r8
            r5 = r10
            r2.resetInternal(r3, r4, r5, r6, r7)
            com.google.android.exoplayer2.ExoPlayerImplInternal$PlaybackInfoUpdate r8 = r2.playbackInfoUpdate
            int r9 = r2.pendingPrepareCount
            int r9 = r9 + r11
            r8.incrementPendingOperationAcks(r9)
            r2.pendingPrepareCount = r1
            com.google.android.exoplayer2.LoadControl r8 = r2.loadControl
            r8.onStopped()
            r2.setState(r0)
            return
    }

    private void stopRenderers() throws com.google.android.exoplayer2.ExoPlaybackException {
            r4 = this;
            java.lang.String r0 = "ExoPlayerImplInternal"
            java.lang.String r1 = "stopRenderers()"
            com.google.android.exoplayer2.util.Log.d(r0, r1)
            com.google.android.exoplayer2.DefaultMediaClock r0 = r4.mediaClock
            r0.stop()
            com.google.android.exoplayer2.Renderer[] r0 = r4.enabledRenderers
            int r1 = r0.length
            r2 = 0
        L10:
            if (r2 >= r1) goto L1a
            r3 = r0[r2]
            r4.ensureStopped(r3)
            int r2 = r2 + 1
            goto L10
        L1a:
            com.google.android.exoplayer2.AudioFadeControl r0 = r4.audioFadeControl
            boolean r0 = r0.isCrossFadeInProgress()
            if (r0 == 0) goto L27
            com.google.android.exoplayer2.AudioFadeControl r4 = r4.audioFadeControl
            r4.pauseFadeOut()
        L27:
            return
    }

    private void updateFadeInPeriodRenderers(com.google.android.exoplayer2.MediaPeriodHolder r11) throws com.google.android.exoplayer2.ExoPlaybackException {
            r10 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "updateFadeInPeriodRenderers() IN fadeInPeriodHolder: "
            r0.<init>(r1)
            if (r11 == 0) goto Lc
            java.lang.Object r1 = r11.uid
            goto Le
        Lc:
            java.lang.String r1 = "null"
        Le:
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "ExoPlayerImplInternal"
            com.google.android.exoplayer2.util.Log.d(r1, r0)
            com.google.android.exoplayer2.MediaPeriodQueue r0 = r10.queue
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r0.getPlayingPeriod()
            if (r0 == 0) goto La6
            if (r11 != r0) goto L26
            goto La6
        L26:
            com.google.android.exoplayer2.Renderer[] r0 = r10.renderers
            int r0 = r0.length
            boolean[] r0 = new boolean[r0]
            r2 = 0
            r3 = r2
            r4 = r3
        L2e:
            com.google.android.exoplayer2.Renderer[] r5 = r10.renderers
            int r6 = r5.length
            if (r3 >= r6) goto L91
            r5 = r5[r3]
            int r6 = r5.getState()
            r7 = 1
            if (r6 == 0) goto L3e
            r6 = r7
            goto L3f
        L3e:
            r6 = r2
        L3f:
            r0[r3] = r6
            com.google.android.exoplayer2.trackselection.TrackSelectorResult r6 = r11.getTrackSelectorResult()
            boolean r6 = r6.isRendererEnabled(r3)
            java.lang.String r8 = "updateFadeInPeriodRenderers() idx: "
            java.lang.String r9 = " renderer: "
            java.lang.StringBuilder r8 = J3.C1334e.c(r3, r8, r9)
            java.lang.Class r9 = r5.getClass()
            java.lang.String r9 = r9.getSimpleName()
            r8.append(r9)
            java.lang.String r9 = " state: "
            r8.append(r9)
            int r9 = r5.getState()
            r8.append(r9)
            java.lang.String r9 = " wasEnabled: "
            r8.append(r9)
            boolean r9 = r0[r3]
            r8.append(r9)
            java.lang.String r9 = " isEnabledInTrackSelection: "
            r8.append(r9)
            r8.append(r6)
            java.lang.String r8 = r8.toString()
            com.google.android.exoplayer2.util.Log.d(r1, r8)
            if (r6 == 0) goto L8e
            int r4 = r4 + 1
            int r5 = r5.getTrackType()
            if (r5 != r7) goto L8e
            r11.setRendererIdx(r3)
        L8e:
            int r3 = r3 + 1
            goto L2e
        L91:
            r10.enableRenderers(r11, r0, r4)
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "updateFadeInPeriodRenderers() OUT enabledRendererCount: "
            r10.<init>(r11)
            r10.append(r4)
            java.lang.String r10 = r10.toString()
            com.google.android.exoplayer2.util.Log.d(r1, r10)
            return
        La6:
            java.lang.String r10 = "updateFadeInPeriodRenderers() NULL or same fadeIn and playing"
            com.google.android.exoplayer2.util.Log.d(r1, r10)
            return
    }

    private void updateIsLoading() {
            r3 = this;
            com.google.android.exoplayer2.MediaPeriodQueue r0 = r3.queue
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r0.getLoadingPeriod()
            boolean r1 = r3.shouldContinueLoading
            if (r1 != 0) goto L17
            if (r0 == 0) goto L15
            com.google.android.exoplayer2.source.MediaPeriod r0 = r0.mediaPeriod
            boolean r0 = r0.isLoading()
            if (r0 == 0) goto L15
            goto L17
        L15:
            r0 = 0
            goto L18
        L17:
            r0 = 1
        L18:
            com.google.android.exoplayer2.PlaybackInfo r1 = r3.playbackInfo
            boolean r2 = r1.isLoading
            if (r0 == r2) goto L24
            com.google.android.exoplayer2.PlaybackInfo r0 = r1.copyWithIsLoading(r0)
            r3.playbackInfo = r0
        L24:
            return
    }

    private void updateLoadControlTrackSelection(com.google.android.exoplayer2.source.TrackGroupArray r2, com.google.android.exoplayer2.trackselection.TrackSelectorResult r3) {
            r1 = this;
            com.google.android.exoplayer2.LoadControl r0 = r1.loadControl
            com.google.android.exoplayer2.Renderer[] r1 = r1.renderers
            com.google.android.exoplayer2.trackselection.TrackSelectionArray r3 = r3.selections
            r0.onTracksSelected(r1, r2, r3)
            return
    }

    private void updatePeriods() throws com.google.android.exoplayer2.ExoPlaybackException, java.io.IOException {
            r2 = this;
            com.google.android.exoplayer2.source.MediaSource r0 = r2.mediaSource
            if (r0 != 0) goto L5
            return
        L5:
            int r1 = r2.pendingPrepareCount
            if (r1 <= 0) goto Ld
            r0.maybeThrowSourceInfoRefreshError()
            return
        Ld:
            r2.maybeUpdateLoadingPeriod()
            r2.maybeUpdateCachingPeriod()
            r2.maybeUpdateReadingPeriod()
            r2.maybeUpdateFadeInPeriod()
            r2.maybeUpdateFadeOutPeriod()
            r0 = 0
            r2.maybeReleaseFadeOutPeriod(r0)
            r2.maybeUpdatePlayingPeriod()
            return
    }

    private void updatePlaybackPositions() throws com.google.android.exoplayer2.ExoPlaybackException {
            r12 = this;
            com.google.android.exoplayer2.MediaPeriodQueue r0 = r12.queue
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r0.getPlayingPeriod()
            if (r0 != 0) goto L9
            return
        L9:
            boolean r1 = r0.prepared
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r1 == 0) goto L1a
            com.google.android.exoplayer2.source.MediaPeriod r1 = r0.mediaPeriod
            long r4 = r1.readDiscontinuity()
            r8 = r4
            goto L1b
        L1a:
            r8 = r2
        L1b:
            int r1 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r1 == 0) goto L40
            r12.resetRendererPosition(r8)
            com.google.android.exoplayer2.PlaybackInfo r0 = r12.playbackInfo
            long r0 = r0.positionUs
            int r0 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r0 == 0) goto L3e
            com.google.android.exoplayer2.PlaybackInfo r0 = r12.playbackInfo
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r7 = r0.periodId
            long r10 = r0.contentPositionUs
            r6 = r12
            com.google.android.exoplayer2.PlaybackInfo r12 = r6.copyWithNewPosition(r7, r8, r10)
            r6.playbackInfo = r12
            com.google.android.exoplayer2.ExoPlayerImplInternal$PlaybackInfoUpdate r12 = r6.playbackInfoUpdate
            r0 = 4
            r12.setPositionDiscontinuity(r0)
            goto L63
        L3e:
            r6 = r12
            goto L63
        L40:
            r6 = r12
            com.google.android.exoplayer2.DefaultMediaClock r12 = r6.mediaClock
            com.google.android.exoplayer2.MediaPeriodQueue r1 = r6.queue
            com.google.android.exoplayer2.MediaPeriodHolder r1 = r1.getReadingPeriod()
            if (r0 == r1) goto L4d
            r1 = 1
            goto L4e
        L4d:
            r1 = 0
        L4e:
            long r1 = r12.syncAndGetPositionUs(r1)
            r6.rendererPositionUs = r1
            long r0 = r0.toPeriodTime(r1)
            com.google.android.exoplayer2.PlaybackInfo r12 = r6.playbackInfo
            long r2 = r12.positionUs
            r6.maybeTriggerPendingMessages(r2, r0)
            com.google.android.exoplayer2.PlaybackInfo r12 = r6.playbackInfo
            r12.positionUs = r0
        L63:
            com.google.android.exoplayer2.MediaPeriodQueue r12 = r6.queue
            com.google.android.exoplayer2.MediaPeriodHolder r12 = r12.getLoadingPeriod()
            com.google.android.exoplayer2.PlaybackInfo r0 = r6.playbackInfo
            long r1 = r12.getBufferedPositionUs()
            r0.bufferedPositionUs = r1
            com.google.android.exoplayer2.PlaybackInfo r12 = r6.playbackInfo
            long r0 = r6.getTotalBufferedDurationUs()
            r12.totalBufferedDurationUs = r0
            return
    }

    private void updatePlayingPeriodRenderers(com.google.android.exoplayer2.MediaPeriodHolder r11, boolean r12) throws com.google.android.exoplayer2.ExoPlaybackException {
            r10 = this;
            com.google.android.exoplayer2.MediaPeriodQueue r0 = r10.queue
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r0.getPlayingPeriod()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "updatePlayingPeriodRenderers() IN oldPeriodHolder: "
            r1.<init>(r2)
            java.lang.String r2 = "null"
            if (r11 == 0) goto L14
            java.lang.Object r3 = r11.uid
            goto L15
        L14:
            r3 = r2
        L15:
            r1.append(r3)
            java.lang.String r3 = " newPlayingPeriodHolder: "
            r1.append(r3)
            if (r0 == 0) goto L21
            java.lang.Object r2 = r0.uid
        L21:
            r1.append(r2)
            java.lang.String r2 = " disableOldRenderers: "
            r1.append(r2)
            r1.append(r12)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "ExoPlayerImplInternal"
            com.google.android.exoplayer2.util.Log.d(r2, r1)
            if (r0 == 0) goto Lfa
            if (r11 != r0) goto L3b
            goto Lfa
        L3b:
            com.google.android.exoplayer2.Renderer[] r1 = r10.renderers
            int r1 = r1.length
            boolean[] r1 = new boolean[r1]
            r3 = 0
            r4 = r3
            r5 = r4
        L43:
            com.google.android.exoplayer2.Renderer[] r6 = r10.renderers
            int r7 = r6.length
            if (r4 >= r7) goto Lcf
            r6 = r6[r4]
            int r7 = r6.getState()
            if (r7 == 0) goto L52
            r7 = 1
            goto L53
        L52:
            r7 = r3
        L53:
            r1[r4] = r7
            com.google.android.exoplayer2.trackselection.TrackSelectorResult r7 = r0.getTrackSelectorResult()
            boolean r7 = r7.isRendererEnabled(r4)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "updatePlayingPeriodRenderers() renderer: "
            r8.<init>(r9)
            java.lang.Class r9 = r6.getClass()
            java.lang.String r9 = r9.getSimpleName()
            r8.append(r9)
            java.lang.String r9 = " state: "
            r8.append(r9)
            int r9 = r6.getState()
            r8.append(r9)
            java.lang.String r9 = " wasEnabled: "
            r8.append(r9)
            boolean r9 = r1[r4]
            r8.append(r9)
            java.lang.String r9 = " isEnabledInTrackSelection: "
            r8.append(r9)
            r8.append(r7)
            java.lang.String r7 = r8.toString()
            com.google.android.exoplayer2.util.Log.d(r2, r7)
            com.google.android.exoplayer2.trackselection.TrackSelectorResult r7 = r0.getTrackSelectorResult()
            boolean r7 = r7.isRendererEnabled(r4)
            if (r7 == 0) goto La0
            int r5 = r5 + 1
        La0:
            boolean r7 = r1[r4]
            if (r7 == 0) goto Lcb
            com.google.android.exoplayer2.trackselection.TrackSelectorResult r7 = r0.getTrackSelectorResult()
            boolean r7 = r7.isRendererEnabled(r4)
            if (r7 == 0) goto Lc0
            boolean r7 = r6.isCurrentStreamFinal()
            if (r7 == 0) goto Lcb
            if (r11 == 0) goto Lc0
            com.google.android.exoplayer2.source.SampleStream r7 = r6.getStream()
            com.google.android.exoplayer2.source.SampleStream[] r8 = r11.sampleStreams
            r8 = r8[r4]
            if (r7 != r8) goto Lcb
        Lc0:
            if (r12 == 0) goto Lc6
            r10.disableRenderer(r6)
            goto Lcb
        Lc6:
            com.google.android.exoplayer2.DefaultMediaClock r7 = r10.mediaClock
            r7.onRendererDisabled(r6)
        Lcb:
            int r4 = r4 + 1
            goto L43
        Lcf:
            com.google.android.exoplayer2.PlaybackInfo r11 = r10.playbackInfo
            com.google.android.exoplayer2.source.TrackGroupArray r12 = r0.getTrackGroups()
            com.google.android.exoplayer2.trackselection.TrackSelectorResult r0 = r0.getTrackSelectorResult()
            com.google.android.exoplayer2.PlaybackInfo r11 = r11.copyWithTrackInfo(r12, r0)
            r10.playbackInfo = r11
            com.google.android.exoplayer2.MediaPeriodQueue r11 = r10.queue
            com.google.android.exoplayer2.MediaPeriodHolder r11 = r11.getPlayingPeriod()
            r10.enableRenderers(r11, r1, r5)
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "updatePlayingPeriodRenderers() OUT enabledRendererCount: "
            r10.<init>(r11)
            r10.append(r5)
            java.lang.String r10 = r10.toString()
            com.google.android.exoplayer2.util.Log.d(r2, r10)
            return
        Lfa:
            java.lang.String r10 = "updatePlayingPeriodRenderers() NULL or same New and Old"
            com.google.android.exoplayer2.util.Log.d(r2, r10)
            return
    }

    private void updateTrackSelectionPlaybackSpeed(float r5) {
            r4 = this;
            com.google.android.exoplayer2.MediaPeriodQueue r4 = r4.queue
            com.google.android.exoplayer2.MediaPeriodHolder r4 = r4.getPlayingPeriod()
        L6:
            if (r4 == 0) goto L25
            com.google.android.exoplayer2.trackselection.TrackSelectorResult r0 = r4.getTrackSelectorResult()
            com.google.android.exoplayer2.trackselection.TrackSelectionArray r0 = r0.selections
            com.google.android.exoplayer2.trackselection.TrackSelection[] r0 = r0.getAll()
            int r1 = r0.length
            r2 = 0
        L14:
            if (r2 >= r1) goto L20
            r3 = r0[r2]
            if (r3 == 0) goto L1d
            r3.onPlaybackSpeed(r5)
        L1d:
            int r2 = r2 + 1
            goto L14
        L20:
            com.google.android.exoplayer2.MediaPeriodHolder r4 = r4.getNext()
            goto L6
        L25:
            return
    }

    private synchronized void waitUninterruptibly(java.util.function.Supplier<java.lang.Boolean> r6, long r7) {
            r5 = this;
            monitor-enter(r5)
            com.google.android.exoplayer2.util.Clock r0 = r5.clock     // Catch: java.lang.Throwable -> L1f
            long r0 = r0.elapsedRealtime()     // Catch: java.lang.Throwable -> L1f
            long r0 = r0 + r7
            r2 = 0
        L9:
            java.lang.Object r3 = r6.get()     // Catch: java.lang.Throwable -> L1f
            java.lang.Boolean r3 = (java.lang.Boolean) r3     // Catch: java.lang.Throwable -> L1f
            boolean r3 = r3.booleanValue()     // Catch: java.lang.Throwable -> L1f
            if (r3 != 0) goto L2c
            r3 = 0
            int r3 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r3 <= 0) goto L2c
            r5.wait(r7)     // Catch: java.lang.Throwable -> L1f java.lang.InterruptedException -> L21
            goto L23
        L1f:
            r6 = move-exception
            goto L37
        L21:
            r7 = 1
            r2 = r7
        L23:
            com.google.android.exoplayer2.util.Clock r7 = r5.clock     // Catch: java.lang.Throwable -> L1f
            long r7 = r7.elapsedRealtime()     // Catch: java.lang.Throwable -> L1f
            long r7 = r0 - r7
            goto L9
        L2c:
            if (r2 == 0) goto L35
            java.lang.Thread r6 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L1f
            r6.interrupt()     // Catch: java.lang.Throwable -> L1f
        L35:
            monitor-exit(r5)
            return
        L37:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1f
            throw r6
    }

    public long getCurrentPositionExact() {
            r3 = this;
            r3.updatePlaybackPositions()     // Catch: java.lang.Exception -> L4
            goto Lc
        L4:
            r0 = move-exception
            java.lang.String r1 = "ExoPlayerImplInternal"
            java.lang.String r2 = "Failed to update playback position "
            com.google.android.exoplayer2.util.Log.w(r1, r2, r0)
        Lc:
            com.google.android.exoplayer2.PlaybackInfo r3 = r3.playbackInfo
            long r0 = r3.positionUs
            return r0
    }

    public android.os.Looper getPlaybackLooper() {
            r0 = this;
            android.os.HandlerThread r0 = r0.internalPlaybackThread
            android.os.Looper r0 = r0.getLooper()
            return r0
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(android.os.Message r6) {
            r5 = this;
            java.lang.String r0 = "ExoPlayerImplInternal"
            r1 = 1
            r2 = 0
            int r3 = r6.what     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L25 com.google.android.exoplayer2.ExoPlaybackException -> L28
            r4 = 50
            if (r3 == r4) goto Ld0
            r4 = 51
            if (r3 == r4) goto Lcc
            switch(r3) {
                case 0: goto Lb6;
                case 1: goto Lab;
                case 2: goto La7;
                case 3: goto L9f;
                case 4: goto L97;
                case 5: goto L8f;
                case 6: goto L84;
                case 7: goto L80;
                case 8: goto L77;
                case 9: goto L6e;
                case 10: goto L65;
                case 11: goto L60;
                case 12: goto L59;
                case 13: goto L4d;
                case 14: goto L3d;
                case 15: goto L34;
                case 16: goto L2b;
                case 17: goto L12;
                default: goto L11;
            }     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L25 com.google.android.exoplayer2.ExoPlaybackException -> L28
        L11:
            return r2
        L12:
            java.lang.Object r3 = r6.obj     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L25 com.google.android.exoplayer2.ExoPlaybackException -> L28
            com.google.android.exoplayer2.PlaybackParameters r3 = (com.google.android.exoplayer2.PlaybackParameters) r3     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L25 com.google.android.exoplayer2.ExoPlaybackException -> L28
            int r6 = r6.arg1     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L25 com.google.android.exoplayer2.ExoPlaybackException -> L28
            if (r6 == 0) goto L1c
            r6 = r1
            goto L1d
        L1c:
            r6 = r2
        L1d:
            r5.handlePlaybackParameters(r3, r6)     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L25 com.google.android.exoplayer2.ExoPlaybackException -> L28
            goto Ld3
        L22:
            r6 = move-exception
            goto Ld7
        L25:
            r6 = move-exception
            goto Lfc
        L28:
            r6 = move-exception
            goto L114
        L2b:
            java.lang.Object r6 = r6.obj     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L25 com.google.android.exoplayer2.ExoPlaybackException -> L28
            com.google.android.exoplayer2.PlayerMessage r6 = (com.google.android.exoplayer2.PlayerMessage) r6     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L25 com.google.android.exoplayer2.ExoPlaybackException -> L28
            r5.sendMessageToTargetThread(r6)     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L25 com.google.android.exoplayer2.ExoPlaybackException -> L28
            goto Ld3
        L34:
            java.lang.Object r6 = r6.obj     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L25 com.google.android.exoplayer2.ExoPlaybackException -> L28
            com.google.android.exoplayer2.PlayerMessage r6 = (com.google.android.exoplayer2.PlayerMessage) r6     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L25 com.google.android.exoplayer2.ExoPlaybackException -> L28
            r5.sendMessageInternal(r6)     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L25 com.google.android.exoplayer2.ExoPlaybackException -> L28
            goto Ld3
        L3d:
            int r3 = r6.arg1     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L25 com.google.android.exoplayer2.ExoPlaybackException -> L28
            if (r3 == 0) goto L43
            r3 = r1
            goto L44
        L43:
            r3 = r2
        L44:
            java.lang.Object r6 = r6.obj     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L25 com.google.android.exoplayer2.ExoPlaybackException -> L28
            java.util.concurrent.atomic.AtomicBoolean r6 = (java.util.concurrent.atomic.AtomicBoolean) r6     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L25 com.google.android.exoplayer2.ExoPlaybackException -> L28
            r5.setForegroundModeInternal(r3, r6)     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L25 com.google.android.exoplayer2.ExoPlaybackException -> L28
            goto Ld3
        L4d:
            int r6 = r6.arg1     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L25 com.google.android.exoplayer2.ExoPlaybackException -> L28
            if (r6 == 0) goto L53
            r6 = r1
            goto L54
        L53:
            r6 = r2
        L54:
            r5.setShuffleModeEnabledInternal(r6)     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L25 com.google.android.exoplayer2.ExoPlaybackException -> L28
            goto Ld3
        L59:
            int r6 = r6.arg1     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L25 com.google.android.exoplayer2.ExoPlaybackException -> L28
            r5.setRepeatModeInternal(r6)     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L25 com.google.android.exoplayer2.ExoPlaybackException -> L28
            goto Ld3
        L60:
            r5.reselectTracksInternal()     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L25 com.google.android.exoplayer2.ExoPlaybackException -> L28
            goto Ld3
        L65:
            java.lang.Object r6 = r6.obj     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L25 com.google.android.exoplayer2.ExoPlaybackException -> L28
            com.google.android.exoplayer2.source.MediaPeriod r6 = (com.google.android.exoplayer2.source.MediaPeriod) r6     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L25 com.google.android.exoplayer2.ExoPlaybackException -> L28
            r5.handleContinueLoadingRequested(r6)     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L25 com.google.android.exoplayer2.ExoPlaybackException -> L28
            goto Ld3
        L6e:
            java.lang.Object r6 = r6.obj     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L25 com.google.android.exoplayer2.ExoPlaybackException -> L28
            com.google.android.exoplayer2.source.MediaPeriod r6 = (com.google.android.exoplayer2.source.MediaPeriod) r6     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L25 com.google.android.exoplayer2.ExoPlaybackException -> L28
            r5.handlePeriodPrepared(r6)     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L25 com.google.android.exoplayer2.ExoPlaybackException -> L28
            goto Ld3
        L77:
            java.lang.Object r6 = r6.obj     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L25 com.google.android.exoplayer2.ExoPlaybackException -> L28
            com.google.android.exoplayer2.ExoPlayerImplInternal$MediaSourceRefreshInfo r6 = (com.google.android.exoplayer2.ExoPlayerImplInternal.MediaSourceRefreshInfo) r6     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L25 com.google.android.exoplayer2.ExoPlaybackException -> L28
            r5.handleSourceInfoRefreshed(r6)     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L25 com.google.android.exoplayer2.ExoPlaybackException -> L28
            goto Ld3
        L80:
            r5.releaseInternal()     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L25 com.google.android.exoplayer2.ExoPlaybackException -> L28
            return r1
        L84:
            int r6 = r6.arg1     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L25 com.google.android.exoplayer2.ExoPlaybackException -> L28
            if (r6 == 0) goto L8a
            r6 = r1
            goto L8b
        L8a:
            r6 = r2
        L8b:
            r5.stopInternal(r2, r6, r1)     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L25 com.google.android.exoplayer2.ExoPlaybackException -> L28
            goto Ld3
        L8f:
            java.lang.Object r6 = r6.obj     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L25 com.google.android.exoplayer2.ExoPlaybackException -> L28
            com.google.android.exoplayer2.SeekParameters r6 = (com.google.android.exoplayer2.SeekParameters) r6     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L25 com.google.android.exoplayer2.ExoPlaybackException -> L28
            r5.setSeekParametersInternal(r6)     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L25 com.google.android.exoplayer2.ExoPlaybackException -> L28
            goto Ld3
        L97:
            java.lang.Object r6 = r6.obj     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L25 com.google.android.exoplayer2.ExoPlaybackException -> L28
            com.google.android.exoplayer2.PlaybackParameters r6 = (com.google.android.exoplayer2.PlaybackParameters) r6     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L25 com.google.android.exoplayer2.ExoPlaybackException -> L28
            r5.setPlaybackParametersInternal(r6)     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L25 com.google.android.exoplayer2.ExoPlaybackException -> L28
            goto Ld3
        L9f:
            java.lang.Object r6 = r6.obj     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L25 com.google.android.exoplayer2.ExoPlaybackException -> L28
            com.google.android.exoplayer2.ExoPlayerImplInternal$SeekPosition r6 = (com.google.android.exoplayer2.ExoPlayerImplInternal.SeekPosition) r6     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L25 com.google.android.exoplayer2.ExoPlaybackException -> L28
            r5.seekToInternal(r6)     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L25 com.google.android.exoplayer2.ExoPlaybackException -> L28
            goto Ld3
        La7:
            r5.doSomeWork()     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L25 com.google.android.exoplayer2.ExoPlaybackException -> L28
            goto Ld3
        Lab:
            int r6 = r6.arg1     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L25 com.google.android.exoplayer2.ExoPlaybackException -> L28
            if (r6 == 0) goto Lb1
            r6 = r1
            goto Lb2
        Lb1:
            r6 = r2
        Lb2:
            r5.setPlayWhenReadyInternal(r6)     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L25 com.google.android.exoplayer2.ExoPlaybackException -> L28
            goto Ld3
        Lb6:
            java.lang.Object r3 = r6.obj     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L25 com.google.android.exoplayer2.ExoPlaybackException -> L28
            com.google.android.exoplayer2.source.MediaSource r3 = (com.google.android.exoplayer2.source.MediaSource) r3     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L25 com.google.android.exoplayer2.ExoPlaybackException -> L28
            int r4 = r6.arg1     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L25 com.google.android.exoplayer2.ExoPlaybackException -> L28
            if (r4 == 0) goto Lc0
            r4 = r1
            goto Lc1
        Lc0:
            r4 = r2
        Lc1:
            int r6 = r6.arg2     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L25 com.google.android.exoplayer2.ExoPlaybackException -> L28
            if (r6 == 0) goto Lc7
            r6 = r1
            goto Lc8
        Lc7:
            r6 = r2
        Lc8:
            r5.prepareInternal(r3, r4, r6)     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L25 com.google.android.exoplayer2.ExoPlaybackException -> L28
            goto Ld3
        Lcc:
            r5.invalidateNonPlayingMediaPeriodQueueInternal()     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L25 com.google.android.exoplayer2.ExoPlaybackException -> L28
            goto Ld3
        Ld0:
            r5.invalidateMediaPeriodQueueInternal()     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L25 com.google.android.exoplayer2.ExoPlaybackException -> L28
        Ld3:
            r5.maybeNotifyPlaybackInfoChanged()     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L25 com.google.android.exoplayer2.ExoPlaybackException -> L28
            goto L129
        Ld7:
            java.lang.String r3 = "Internal runtime error."
            com.google.android.exoplayer2.util.Log.e(r0, r3, r6)
            boolean r0 = r6 instanceof java.lang.OutOfMemoryError
            if (r0 == 0) goto Le7
            java.lang.OutOfMemoryError r6 = (java.lang.OutOfMemoryError) r6
            com.google.android.exoplayer2.ExoPlaybackException r6 = com.google.android.exoplayer2.ExoPlaybackException.createForOutOfMemoryError(r6)
            goto Led
        Le7:
            java.lang.RuntimeException r6 = (java.lang.RuntimeException) r6
            com.google.android.exoplayer2.ExoPlaybackException r6 = com.google.android.exoplayer2.ExoPlaybackException.createForUnexpected(r6)
        Led:
            r5.stopInternal(r1, r2, r2)
            com.google.android.exoplayer2.PlaybackInfo r0 = r5.playbackInfo
            com.google.android.exoplayer2.PlaybackInfo r6 = r0.copyWithPlaybackError(r6)
            r5.playbackInfo = r6
            r5.maybeNotifyPlaybackInfoChanged()
            goto L129
        Lfc:
            java.lang.String r3 = "Source error."
            com.google.android.exoplayer2.util.Log.e(r0, r3, r6)
            r5.stopInternal(r2, r2, r2)
            com.google.android.exoplayer2.PlaybackInfo r0 = r5.playbackInfo
            com.google.android.exoplayer2.ExoPlaybackException r6 = com.google.android.exoplayer2.ExoPlaybackException.createForSource(r6)
            com.google.android.exoplayer2.PlaybackInfo r6 = r0.copyWithPlaybackError(r6)
            r5.playbackInfo = r6
            r5.maybeNotifyPlaybackInfoChanged()
            goto L129
        L114:
            java.lang.String r3 = r5.getExoPlaybackExceptionMessage(r6)
            com.google.android.exoplayer2.util.Log.e(r0, r3, r6)
            r5.stopInternal(r1, r2, r2)
            com.google.android.exoplayer2.PlaybackInfo r0 = r5.playbackInfo
            com.google.android.exoplayer2.PlaybackInfo r6 = r0.copyWithPlaybackError(r6)
            r5.playbackInfo = r6
            r5.maybeNotifyPlaybackInfoChanged()
        L129:
            return r1
    }

    public void invalidateMediaPeriodQueue() {
            r1 = this;
            com.google.android.exoplayer2.util.HandlerWrapper r1 = r1.handler
            r0 = 50
            android.os.Message r1 = r1.obtainMessage(r0)
            r1.sendToTarget()
            return
    }

    public void invalidateNonPlayingMediaPeriodQueue() {
            r1 = this;
            com.google.android.exoplayer2.util.HandlerWrapper r1 = r1.handler
            r0 = 51
            android.os.Message r1 = r1.obtainMessage(r0)
            r1.sendToTarget()
            return
    }

    public void onContinueLoadingRequested(com.google.android.exoplayer2.source.MediaPeriod r2) {
            r1 = this;
            com.google.android.exoplayer2.util.HandlerWrapper r1 = r1.handler
            r0 = 10
            android.os.Message r1 = r1.obtainMessage(r0, r2)
            r1.sendToTarget()
            return
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader.Callback
    public /* bridge */ /* synthetic */ void onContinueLoadingRequested(com.google.android.exoplayer2.source.SequenceableLoader r1) {
            r0 = this;
            com.google.android.exoplayer2.source.MediaPeriod r1 = (com.google.android.exoplayer2.source.MediaPeriod) r1
            r0.onContinueLoadingRequested(r1)
            return
    }

    @Override // com.google.android.exoplayer2.DefaultMediaClock.PlaybackParameterListener
    public void onPlaybackParametersChanged(com.google.android.exoplayer2.PlaybackParameters r2) {
            r1 = this;
            r0 = 0
            r1.sendPlaybackParametersChangedInternal(r2, r0)
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod.Callback
    public void onPrepared(com.google.android.exoplayer2.source.MediaPeriod r2) {
            r1 = this;
            com.google.android.exoplayer2.util.HandlerWrapper r1 = r1.handler
            r0 = 9
            android.os.Message r1 = r1.obtainMessage(r0, r2)
            r1.sendToTarget()
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller
    public void onSourceInfoRefreshed(com.google.android.exoplayer2.source.MediaSource r2, com.google.android.exoplayer2.Timeline r3) {
            r1 = this;
            com.google.android.exoplayer2.util.HandlerWrapper r1 = r1.handler
            com.google.android.exoplayer2.ExoPlayerImplInternal$MediaSourceRefreshInfo r0 = new com.google.android.exoplayer2.ExoPlayerImplInternal$MediaSourceRefreshInfo
            r0.<init>(r2, r3)
            r2 = 8
            android.os.Message r1 = r1.obtainMessage(r2, r0)
            r1.sendToTarget()
            return
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelector.InvalidationListener
    public void onTrackSelectionsInvalidated() {
            r1 = this;
            com.google.android.exoplayer2.util.HandlerWrapper r1 = r1.handler
            r0 = 11
            r1.sendEmptyMessage(r0)
            return
    }

    public void prepare(com.google.android.exoplayer2.source.MediaSource r2, boolean r3, boolean r4) {
            r1 = this;
            com.google.android.exoplayer2.util.HandlerWrapper r1 = r1.handler
            r0 = 0
            android.os.Message r1 = r1.obtainMessage(r0, r3, r4, r2)
            r1.sendToTarget()
            return
    }

    public synchronized void release() {
            r2 = this;
            monitor-enter(r2)
            boolean r0 = r2.released     // Catch: java.lang.Throwable -> L1d
            if (r0 != 0) goto L2c
            android.os.HandlerThread r0 = r2.internalPlaybackThread     // Catch: java.lang.Throwable -> L1d
            boolean r0 = r0.isAlive()     // Catch: java.lang.Throwable -> L1d
            if (r0 != 0) goto Le
            goto L2c
        Le:
            com.google.android.exoplayer2.util.HandlerWrapper r0 = r2.handler     // Catch: java.lang.Throwable -> L1d
            r1 = 7
            r0.sendEmptyMessage(r1)     // Catch: java.lang.Throwable -> L1d
            r0 = 0
        L15:
            boolean r1 = r2.released     // Catch: java.lang.Throwable -> L1d
            if (r1 != 0) goto L21
            r2.wait()     // Catch: java.lang.Throwable -> L1d java.lang.InterruptedException -> L1f
            goto L15
        L1d:
            r0 = move-exception
            goto L2e
        L1f:
            r0 = 1
            goto L15
        L21:
            if (r0 == 0) goto L2a
            java.lang.Thread r0 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L1d
            r0.interrupt()     // Catch: java.lang.Throwable -> L1d
        L2a:
            monitor-exit(r2)
            return
        L2c:
            monitor-exit(r2)
            return
        L2e:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1d
            throw r0
    }

    public void seekTo(com.google.android.exoplayer2.Timeline r2, int r3, long r4) {
            r1 = this;
            com.google.android.exoplayer2.util.HandlerWrapper r1 = r1.handler
            com.google.android.exoplayer2.ExoPlayerImplInternal$SeekPosition r0 = new com.google.android.exoplayer2.ExoPlayerImplInternal$SeekPosition
            r0.<init>(r2, r3, r4)
            r2 = 3
            android.os.Message r1 = r1.obtainMessage(r2, r0)
            r1.sendToTarget()
            return
    }

    @Override // com.google.android.exoplayer2.PlayerMessage.Sender
    public synchronized void sendMessage(com.google.android.exoplayer2.PlayerMessage r3) {
            r2 = this;
            monitor-enter(r2)
            boolean r0 = r2.released     // Catch: java.lang.Throwable -> L1b
            if (r0 != 0) goto L1d
            android.os.HandlerThread r0 = r2.internalPlaybackThread     // Catch: java.lang.Throwable -> L1b
            boolean r0 = r0.isAlive()     // Catch: java.lang.Throwable -> L1b
            if (r0 != 0) goto Le
            goto L1d
        Le:
            com.google.android.exoplayer2.util.HandlerWrapper r0 = r2.handler     // Catch: java.lang.Throwable -> L1b
            r1 = 15
            android.os.Message r3 = r0.obtainMessage(r1, r3)     // Catch: java.lang.Throwable -> L1b
            r3.sendToTarget()     // Catch: java.lang.Throwable -> L1b
            monitor-exit(r2)
            return
        L1b:
            r3 = move-exception
            goto L2a
        L1d:
            java.lang.String r0 = "ExoPlayerImplInternal"
            java.lang.String r1 = "Ignoring messages sent after release."
            com.google.android.exoplayer2.util.Log.w(r0, r1)     // Catch: java.lang.Throwable -> L1b
            r0 = 0
            r3.markAsProcessed(r0)     // Catch: java.lang.Throwable -> L1b
            monitor-exit(r2)
            return
        L2a:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1b
            throw r3
    }

    public synchronized boolean setForegroundMode(boolean r6) {
            r5 = this;
            monitor-enter(r5)
            boolean r0 = r5.released     // Catch: java.lang.Throwable -> L1f
            r1 = 1
            if (r0 != 0) goto L54
            android.os.HandlerThread r0 = r5.internalPlaybackThread     // Catch: java.lang.Throwable -> L1f
            boolean r0 = r0.isAlive()     // Catch: java.lang.Throwable -> L1f
            if (r0 != 0) goto Lf
            goto L54
        Lf:
            r0 = 14
            r2 = 0
            if (r6 == 0) goto L21
            com.google.android.exoplayer2.util.HandlerWrapper r6 = r5.handler     // Catch: java.lang.Throwable -> L1f
            android.os.Message r6 = r6.obtainMessage(r0, r1, r2)     // Catch: java.lang.Throwable -> L1f
            r6.sendToTarget()     // Catch: java.lang.Throwable -> L1f
            monitor-exit(r5)
            return r1
        L1f:
            r6 = move-exception
            goto L56
        L21:
            java.util.concurrent.atomic.AtomicBoolean r6 = new java.util.concurrent.atomic.AtomicBoolean     // Catch: java.lang.Throwable -> L1f
            r6.<init>()     // Catch: java.lang.Throwable -> L1f
            com.google.android.exoplayer2.util.HandlerWrapper r3 = r5.handler     // Catch: java.lang.Throwable -> L1f
            android.os.Message r0 = r3.obtainMessage(r0, r2, r2, r6)     // Catch: java.lang.Throwable -> L1f
            r0.sendToTarget()     // Catch: java.lang.Throwable -> L1f
            long r3 = r5.DEFAULT_RELEASE_TIMEOUT_MS     // Catch: java.lang.Throwable -> L1f
            com.google.android.exoplayer2.p r0 = new com.google.android.exoplayer2.p     // Catch: java.lang.Throwable -> L1f
            r0.<init>(r6)     // Catch: java.lang.Throwable -> L1f
            r5.waitUninterruptibly(r0, r3)     // Catch: java.lang.Throwable -> L1f
        L39:
            boolean r0 = r6.get()     // Catch: java.lang.Throwable -> L1f
            if (r0 != 0) goto L45
            r5.wait()     // Catch: java.lang.Throwable -> L1f java.lang.InterruptedException -> L43
            goto L39
        L43:
            r2 = r1
            goto L39
        L45:
            if (r2 == 0) goto L4e
            java.lang.Thread r0 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L1f
            r0.interrupt()     // Catch: java.lang.Throwable -> L1f
        L4e:
            boolean r6 = r6.get()     // Catch: java.lang.Throwable -> L1f
            monitor-exit(r5)
            return r6
        L54:
            monitor-exit(r5)
            return r1
        L56:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1f
            throw r6
    }

    public void setPlayWhenReady(boolean r3) {
            r2 = this;
            com.google.android.exoplayer2.util.HandlerWrapper r2 = r2.handler
            r0 = 0
            r1 = 1
            android.os.Message r2 = r2.obtainMessage(r1, r3, r0)
            r2.sendToTarget()
            return
    }

    public void setPlaybackParameters(com.google.android.exoplayer2.PlaybackParameters r2) {
            r1 = this;
            com.google.android.exoplayer2.util.HandlerWrapper r1 = r1.handler
            r0 = 4
            android.os.Message r1 = r1.obtainMessage(r0, r2)
            r1.sendToTarget()
            return
    }

    public void setRepeatMode(int r3) {
            r2 = this;
            com.google.android.exoplayer2.util.HandlerWrapper r2 = r2.handler
            r0 = 12
            r1 = 0
            android.os.Message r2 = r2.obtainMessage(r0, r3, r1)
            r2.sendToTarget()
            return
    }

    public void setSeekParameters(com.google.android.exoplayer2.SeekParameters r2) {
            r1 = this;
            com.google.android.exoplayer2.util.HandlerWrapper r1 = r1.handler
            r0 = 5
            android.os.Message r1 = r1.obtainMessage(r0, r2)
            r1.sendToTarget()
            return
    }

    public void setShuffleModeEnabled(boolean r3) {
            r2 = this;
            com.google.android.exoplayer2.util.HandlerWrapper r2 = r2.handler
            r0 = 0
            r1 = 13
            android.os.Message r2 = r2.obtainMessage(r1, r3, r0)
            r2.sendToTarget()
            return
    }

    public void stop(boolean r3) {
            r2 = this;
            com.google.android.exoplayer2.util.HandlerWrapper r2 = r2.handler
            r0 = 0
            r1 = 6
            android.os.Message r2 = r2.obtainMessage(r1, r3, r0)
            r2.sendToTarget()
            return
    }
}
