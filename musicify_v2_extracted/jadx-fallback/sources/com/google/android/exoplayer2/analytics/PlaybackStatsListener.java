package com.google.android.exoplayer2.analytics;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class PlaybackStatsListener implements com.google.android.exoplayer2.analytics.AnalyticsListener, com.google.android.exoplayer2.analytics.PlaybackSessionManager.Listener {
    private java.lang.String activeAdPlayback;
    private java.lang.String activeContentPlayback;
    private final com.google.android.exoplayer2.analytics.PlaybackStatsListener.Callback callback;
    private com.google.android.exoplayer2.analytics.PlaybackStats finishedPlaybackStats;
    private boolean isSuppressed;
    private final boolean keepHistory;
    private final com.google.android.exoplayer2.Timeline.Period period;
    private boolean playWhenReady;
    private float playbackSpeed;
    private int playbackState;
    private final java.util.Map<java.lang.String, com.google.android.exoplayer2.analytics.PlaybackStatsListener.PlaybackStatsTracker> playbackStatsTrackers;
    private final com.google.android.exoplayer2.analytics.PlaybackSessionManager sessionManager;
    private final java.util.Map<java.lang.String, com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime> sessionStartEventTimes;

    /* JADX INFO: compiled from: MusicApp */
    public interface Callback {
        void onPlaybackStatsReady(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1, com.google.android.exoplayer2.analytics.PlaybackStats r2);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class PlaybackStatsTracker {
        private long audioFormatBitrateTimeProduct;
        private final java.util.List<android.util.Pair<com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime, com.google.android.exoplayer2.Format>> audioFormatHistory;
        private long audioFormatTimeMs;
        private long audioUnderruns;
        private long bandwidthBytes;
        private long bandwidthTimeMs;
        private com.google.android.exoplayer2.Format currentAudioFormat;
        private float currentPlaybackSpeed;
        private int currentPlaybackState;
        private long currentPlaybackStateStartTimeMs;
        private com.google.android.exoplayer2.Format currentVideoFormat;
        private long droppedFrames;
        private int fatalErrorCount;
        private final java.util.List<android.util.Pair<com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime, java.lang.Exception>> fatalErrorHistory;
        private long firstReportedTimeMs;
        private boolean hasBeenReady;
        private boolean hasEnded;
        private boolean hasFatalError;
        private long initialAudioFormatBitrate;
        private long initialVideoFormatBitrate;
        private int initialVideoFormatHeight;
        private final boolean isAd;
        private boolean isFinished;
        private boolean isForeground;
        private boolean isInterruptedByAd;
        private boolean isJoinTimeInvalid;
        private boolean isSeeking;
        private boolean isSuppressed;
        private final boolean keepHistory;
        private long lastAudioFormatStartTimeMs;
        private long lastRebufferStartTimeMs;
        private long lastVideoFormatStartTimeMs;
        private long maxRebufferTimeMs;
        private final java.util.List<long[]> mediaTimeHistory;
        private int nonFatalErrorCount;
        private final java.util.List<android.util.Pair<com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime, java.lang.Exception>> nonFatalErrorHistory;
        private int pauseBufferCount;
        private int pauseCount;
        private boolean playWhenReady;
        private final long[] playbackStateDurationsMs;
        private final java.util.List<android.util.Pair<com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime, java.lang.Integer>> playbackStateHistory;
        private int playerPlaybackState;
        private int rebufferCount;
        private int seekCount;
        private boolean startedLoading;
        private long videoFormatBitrateTimeMs;
        private long videoFormatBitrateTimeProduct;
        private long videoFormatHeightTimeMs;
        private long videoFormatHeightTimeProduct;
        private final java.util.List<android.util.Pair<com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime, com.google.android.exoplayer2.Format>> videoFormatHistory;

        public PlaybackStatsTracker(boolean r4, com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r5) {
                r3 = this;
                r3.<init>()
                r3.keepHistory = r4
                r0 = 16
                long[] r0 = new long[r0]
                r3.playbackStateDurationsMs = r0
                if (r4 == 0) goto L13
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                goto L15
            L13:
                java.util.List r0 = java.util.Collections.EMPTY_LIST
            L15:
                r3.playbackStateHistory = r0
                if (r4 == 0) goto L1f
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                goto L21
            L1f:
                java.util.List r0 = java.util.Collections.EMPTY_LIST
            L21:
                r3.mediaTimeHistory = r0
                if (r4 == 0) goto L2b
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                goto L2d
            L2b:
                java.util.List r0 = java.util.Collections.EMPTY_LIST
            L2d:
                r3.videoFormatHistory = r0
                if (r4 == 0) goto L37
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                goto L39
            L37:
                java.util.List r0 = java.util.Collections.EMPTY_LIST
            L39:
                r3.audioFormatHistory = r0
                if (r4 == 0) goto L43
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                goto L45
            L43:
                java.util.List r0 = java.util.Collections.EMPTY_LIST
            L45:
                r3.fatalErrorHistory = r0
                if (r4 == 0) goto L4f
                java.util.ArrayList r4 = new java.util.ArrayList
                r4.<init>()
                goto L51
            L4f:
                java.util.List r4 = java.util.Collections.EMPTY_LIST
            L51:
                r3.nonFatalErrorHistory = r4
                r4 = 0
                r3.currentPlaybackState = r4
                long r0 = r5.realtimeMs
                r3.currentPlaybackStateStartTimeMs = r0
                r0 = 1
                r3.playerPlaybackState = r0
                r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r3.firstReportedTimeMs = r1
                r3.maxRebufferTimeMs = r1
                com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r5 = r5.mediaPeriodId
                if (r5 == 0) goto L71
                boolean r5 = r5.isAd()
                if (r5 == 0) goto L71
                r4 = r0
            L71:
                r3.isAd = r4
                r4 = -1
                r3.initialAudioFormatBitrate = r4
                r3.initialVideoFormatBitrate = r4
                r4 = -1
                r3.initialVideoFormatHeight = r4
                r4 = 1065353216(0x3f800000, float:1.0)
                r3.currentPlaybackSpeed = r4
                return
        }

        private long[] guessMediaTimeBasedOnElapsedRealtime(long r8) {
                r7 = this;
                java.util.List<long[]> r0 = r7.mediaTimeHistory
                r1 = 1
                java.lang.Object r0 = J3.C1366x.b(r1, r0)
                long[] r0 = (long[]) r0
                r2 = 0
                r3 = r0[r2]
                r5 = r0[r1]
                long r3 = r8 - r3
                float r0 = (float) r3
                float r7 = r7.currentPlaybackSpeed
                float r0 = r0 * r7
                long r3 = (long) r0
                long r5 = r5 + r3
                r7 = 2
                long[] r7 = new long[r7]
                r7[r2] = r8
                r7[r1] = r5
                return r7
        }

        private static boolean isInvalidJoinTransition(int r4, int r5) {
                r0 = 0
                r1 = 14
                r2 = 2
                r3 = 1
                if (r4 == r3) goto Lc
                if (r4 == r2) goto Lc
                if (r4 == r1) goto Lc
                return r0
            Lc:
                if (r5 == r3) goto L21
                if (r5 == r2) goto L21
                if (r5 == r1) goto L21
                r4 = 3
                if (r5 == r4) goto L21
                r4 = 4
                if (r5 == r4) goto L21
                r4 = 9
                if (r5 == r4) goto L21
                r4 = 11
                if (r5 == r4) goto L21
                return r3
            L21:
                return r0
        }

        private static boolean isPausedState(int r1) {
                r0 = 4
                if (r1 == r0) goto L9
                r0 = 7
                if (r1 != r0) goto L7
                goto L9
            L7:
                r1 = 0
                return r1
            L9:
                r1 = 1
                return r1
        }

        private static boolean isReadyState(int r1) {
                r0 = 3
                if (r1 == r0) goto Ld
                r0 = 4
                if (r1 == r0) goto Ld
                r0 = 9
                if (r1 != r0) goto Lb
                goto Ld
            Lb:
                r1 = 0
                return r1
            Ld:
                r1 = 1
                return r1
        }

        private static boolean isRebufferingState(int r1) {
                r0 = 6
                if (r1 == r0) goto Ld
                r0 = 7
                if (r1 == r0) goto Ld
                r0 = 10
                if (r1 != r0) goto Lb
                goto Ld
            Lb:
                r1 = 0
                return r1
            Ld:
                r1 = 1
                return r1
        }

        private void maybeRecordAudioFormatTime(long r8) {
                r7 = this;
                int r0 = r7.currentPlaybackState
                r1 = 3
                if (r0 != r1) goto L23
                com.google.android.exoplayer2.Format r0 = r7.currentAudioFormat
                if (r0 == 0) goto L23
                int r0 = r0.bitrate
                r1 = -1
                if (r0 == r1) goto L23
                long r1 = r7.lastAudioFormatStartTimeMs
                long r1 = r8 - r1
                float r1 = (float) r1
                float r2 = r7.currentPlaybackSpeed
                float r1 = r1 * r2
                long r1 = (long) r1
                long r3 = r7.audioFormatTimeMs
                long r3 = r3 + r1
                r7.audioFormatTimeMs = r3
                long r3 = r7.audioFormatBitrateTimeProduct
                long r5 = (long) r0
                long r1 = r1 * r5
                long r1 = r1 + r3
                r7.audioFormatBitrateTimeProduct = r1
            L23:
                r7.lastAudioFormatStartTimeMs = r8
                return
        }

        private void maybeRecordVideoFormatTime(long r10) {
                r9 = this;
                int r0 = r9.currentPlaybackState
                r1 = 3
                if (r0 != r1) goto L33
                com.google.android.exoplayer2.Format r0 = r9.currentVideoFormat
                if (r0 == 0) goto L33
                long r1 = r9.lastVideoFormatStartTimeMs
                long r1 = r10 - r1
                float r1 = (float) r1
                float r2 = r9.currentPlaybackSpeed
                float r1 = r1 * r2
                long r1 = (long) r1
                int r3 = r0.height
                r4 = -1
                if (r3 == r4) goto L23
                long r5 = r9.videoFormatHeightTimeMs
                long r5 = r5 + r1
                r9.videoFormatHeightTimeMs = r5
                long r5 = r9.videoFormatHeightTimeProduct
                long r7 = (long) r3
                long r7 = r7 * r1
                long r7 = r7 + r5
                r9.videoFormatHeightTimeProduct = r7
            L23:
                int r0 = r0.bitrate
                if (r0 == r4) goto L33
                long r3 = r9.videoFormatBitrateTimeMs
                long r3 = r3 + r1
                r9.videoFormatBitrateTimeMs = r3
                long r3 = r9.videoFormatBitrateTimeProduct
                long r5 = (long) r0
                long r1 = r1 * r5
                long r1 = r1 + r3
                r9.videoFormatBitrateTimeProduct = r1
            L33:
                r9.lastVideoFormatStartTimeMs = r10
                return
        }

        private void maybeUpdateAudioFormat(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r5, com.google.android.exoplayer2.Format r6) {
                r4 = this;
                com.google.android.exoplayer2.Format r0 = r4.currentAudioFormat
                boolean r0 = com.google.android.exoplayer2.util.Util.areEqual(r0, r6)
                if (r0 == 0) goto L9
                goto L2f
            L9:
                long r0 = r5.realtimeMs
                r4.maybeRecordAudioFormatTime(r0)
                if (r6 == 0) goto L20
                long r0 = r4.initialAudioFormatBitrate
                r2 = -1
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 != 0) goto L20
                int r0 = r6.bitrate
                r1 = -1
                if (r0 == r1) goto L20
                long r0 = (long) r0
                r4.initialAudioFormatBitrate = r0
            L20:
                r4.currentAudioFormat = r6
                boolean r0 = r4.keepHistory
                if (r0 == 0) goto L2f
                java.util.List<android.util.Pair<com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime, com.google.android.exoplayer2.Format>> r4 = r4.audioFormatHistory
                android.util.Pair r5 = android.util.Pair.create(r5, r6)
                r4.add(r5)
            L2f:
                return
        }

        private void maybeUpdateMaxRebufferTimeMs(long r5) {
                r4 = this;
                int r0 = r4.currentPlaybackState
                boolean r0 = isRebufferingState(r0)
                if (r0 == 0) goto L1c
                long r0 = r4.lastRebufferStartTimeMs
                long r5 = r5 - r0
                long r0 = r4.maxRebufferTimeMs
                r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r2 == 0) goto L1a
                int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
                if (r0 <= 0) goto L1c
            L1a:
                r4.maxRebufferTimeMs = r5
            L1c:
                return
        }

        private void maybeUpdateMediaTimeHistory(long r10, long r12) {
                r9 = this;
                r0 = 0
                r1 = 2
                int r2 = r9.currentPlaybackState
                r3 = 3
                r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r6 = 1
                if (r2 == r3) goto L33
                int r2 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
                if (r2 != 0) goto L12
                return
            L12:
                java.util.List<long[]> r2 = r9.mediaTimeHistory
                boolean r2 = r2.isEmpty()
                if (r2 != 0) goto L33
                java.util.List<long[]> r2 = r9.mediaTimeHistory
                java.lang.Object r2 = J3.C1366x.b(r6, r2)
                long[] r2 = (long[]) r2
                r2 = r2[r6]
                int r7 = (r2 > r12 ? 1 : (r2 == r12 ? 0 : -1))
                if (r7 == 0) goto L33
                java.util.List<long[]> r7 = r9.mediaTimeHistory
                long[] r8 = new long[r1]
                r8[r0] = r10
                r8[r6] = r2
                r7.add(r8)
            L33:
                java.util.List<long[]> r2 = r9.mediaTimeHistory
                int r3 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
                if (r3 != 0) goto L3e
                long[] r9 = r9.guessMediaTimeBasedOnElapsedRealtime(r10)
                goto L44
            L3e:
                long[] r9 = new long[r1]
                r9[r0] = r10
                r9[r6] = r12
            L44:
                r2.add(r9)
                return
        }

        private void maybeUpdatePlaybackState(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r12, boolean r13) {
                r11 = this;
                int r0 = r11.resolveNewPlaybackState()
                int r1 = r11.currentPlaybackState
                if (r0 != r1) goto La
                goto Lc7
            La:
                long r1 = r12.realtimeMs
                long r3 = r11.currentPlaybackStateStartTimeMs
                int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                r2 = 0
                r3 = 1
                if (r1 < 0) goto L16
                r1 = r3
                goto L17
            L16:
                r1 = r2
            L17:
                com.google.android.exoplayer2.util.Assertions.checkArgument(r1)
                long r4 = r12.realtimeMs
                long r6 = r11.currentPlaybackStateStartTimeMs
                long r6 = r4 - r6
                long[] r1 = r11.playbackStateDurationsMs
                int r8 = r11.currentPlaybackState
                r9 = r1[r8]
                long r9 = r9 + r6
                r1[r8] = r9
                long r6 = r11.firstReportedTimeMs
                r9 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                int r1 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
                if (r1 != 0) goto L36
                r11.firstReportedTimeMs = r4
            L36:
                boolean r1 = r11.isJoinTimeInvalid
                boolean r4 = isInvalidJoinTransition(r8, r0)
                r1 = r1 | r4
                r11.isJoinTimeInvalid = r1
                boolean r1 = r11.hasBeenReady
                boolean r4 = isReadyState(r0)
                r1 = r1 | r4
                r11.hasBeenReady = r1
                boolean r1 = r11.hasEnded
                r4 = 11
                if (r0 != r4) goto L4f
                r2 = r3
            L4f:
                r1 = r1 | r2
                r11.hasEnded = r1
                int r1 = r11.currentPlaybackState
                boolean r1 = isPausedState(r1)
                if (r1 != 0) goto L65
                boolean r1 = isPausedState(r0)
                if (r1 == 0) goto L65
                int r1 = r11.pauseCount
                int r1 = r1 + r3
                r11.pauseCount = r1
            L65:
                r1 = 5
                if (r0 != r1) goto L6d
                int r1 = r11.seekCount
                int r1 = r1 + r3
                r11.seekCount = r1
            L6d:
                int r1 = r11.currentPlaybackState
                boolean r1 = isRebufferingState(r1)
                if (r1 != 0) goto L84
                boolean r1 = isRebufferingState(r0)
                if (r1 == 0) goto L84
                int r1 = r11.rebufferCount
                int r1 = r1 + r3
                r11.rebufferCount = r1
                long r1 = r12.realtimeMs
                r11.lastRebufferStartTimeMs = r1
            L84:
                int r1 = r11.currentPlaybackState
                boolean r1 = isRebufferingState(r1)
                if (r1 == 0) goto L98
                int r1 = r11.currentPlaybackState
                r2 = 7
                if (r1 == r2) goto L98
                if (r0 != r2) goto L98
                int r1 = r11.pauseBufferCount
                int r1 = r1 + r3
                r11.pauseBufferCount = r1
            L98:
                long r1 = r12.realtimeMs
                if (r13 == 0) goto L9e
                long r9 = r12.eventPlaybackPositionMs
            L9e:
                r11.maybeUpdateMediaTimeHistory(r1, r9)
                long r1 = r12.realtimeMs
                r11.maybeUpdateMaxRebufferTimeMs(r1)
                long r1 = r12.realtimeMs
                r11.maybeRecordVideoFormatTime(r1)
                long r1 = r12.realtimeMs
                r11.maybeRecordAudioFormatTime(r1)
                r11.currentPlaybackState = r0
                long r1 = r12.realtimeMs
                r11.currentPlaybackStateStartTimeMs = r1
                boolean r13 = r11.keepHistory
                if (r13 == 0) goto Lc7
                java.util.List<android.util.Pair<com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime, java.lang.Integer>> r11 = r11.playbackStateHistory
                java.lang.Integer r13 = java.lang.Integer.valueOf(r0)
                android.util.Pair r12 = android.util.Pair.create(r12, r13)
                r11.add(r12)
            Lc7:
                return
        }

        private void maybeUpdateVideoFormat(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r7, com.google.android.exoplayer2.Format r8) {
                r6 = this;
                com.google.android.exoplayer2.Format r0 = r6.currentVideoFormat
                boolean r0 = com.google.android.exoplayer2.util.Util.areEqual(r0, r8)
                if (r0 == 0) goto L9
                goto L39
            L9:
                long r0 = r7.realtimeMs
                r6.maybeRecordVideoFormatTime(r0)
                if (r8 == 0) goto L2a
                int r0 = r6.initialVideoFormatHeight
                r1 = -1
                if (r0 != r1) goto L1b
                int r0 = r8.height
                if (r0 == r1) goto L1b
                r6.initialVideoFormatHeight = r0
            L1b:
                long r2 = r6.initialVideoFormatBitrate
                r4 = -1
                int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r0 != 0) goto L2a
                int r0 = r8.bitrate
                if (r0 == r1) goto L2a
                long r0 = (long) r0
                r6.initialVideoFormatBitrate = r0
            L2a:
                r6.currentVideoFormat = r8
                boolean r0 = r6.keepHistory
                if (r0 == 0) goto L39
                java.util.List<android.util.Pair<com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime, com.google.android.exoplayer2.Format>> r6 = r6.videoFormatHistory
                android.util.Pair r7 = android.util.Pair.create(r7, r8)
                r6.add(r7)
            L39:
                return
        }

        private int resolveNewPlaybackState() {
                r6 = this;
                boolean r0 = r6.isFinished
                r1 = 11
                if (r0 == 0) goto Le
                int r6 = r6.currentPlaybackState
                if (r6 != r1) goto Lb
                return r1
            Lb:
                r6 = 15
                return r6
            Le:
                boolean r0 = r6.isSeeking
                r2 = 5
                if (r0 == 0) goto L14
                return r2
            L14:
                boolean r0 = r6.hasFatalError
                if (r0 == 0) goto L1b
                r6 = 13
                return r6
            L1b:
                boolean r0 = r6.isForeground
                if (r0 != 0) goto L22
                boolean r6 = r6.startedLoading
                return r6
            L22:
                boolean r0 = r6.isInterruptedByAd
                r3 = 14
                if (r0 == 0) goto L29
                return r3
            L29:
                int r0 = r6.playerPlaybackState
                r4 = 4
                if (r0 != r4) goto L2f
                return r1
            L2f:
                r1 = 1
                r5 = 2
                if (r0 != r5) goto L56
                int r0 = r6.currentPlaybackState
                if (r0 == 0) goto L55
                if (r0 == r1) goto L55
                if (r0 == r5) goto L55
                if (r0 != r3) goto L3e
                goto L55
            L3e:
                r1 = 8
                if (r0 == r2) goto L54
                if (r0 != r1) goto L45
                goto L54
            L45:
                boolean r0 = r6.playWhenReady
                if (r0 != 0) goto L4b
                r6 = 7
                return r6
            L4b:
                boolean r6 = r6.isSuppressed
                if (r6 == 0) goto L52
                r6 = 10
                return r6
            L52:
                r6 = 6
                return r6
            L54:
                return r1
            L55:
                return r5
            L56:
                r2 = 3
                if (r0 != r2) goto L66
                boolean r0 = r6.playWhenReady
                if (r0 != 0) goto L5e
                return r4
            L5e:
                boolean r6 = r6.isSuppressed
                if (r6 == 0) goto L65
                r6 = 9
                return r6
            L65:
                return r2
            L66:
                if (r0 != r1) goto L6f
                int r0 = r6.currentPlaybackState
                if (r0 == 0) goto L6f
                r6 = 12
                return r6
            L6f:
                int r6 = r6.currentPlaybackState
                return r6
        }

        public com.google.android.exoplayer2.analytics.PlaybackStats build(boolean r64) {
                r63 = this;
                r0 = r63
                long[] r1 = r0.playbackStateDurationsMs
                java.util.List<long[]> r2 = r0.mediaTimeHistory
                r3 = 0
                if (r64 != 0) goto L48
                long r1 = android.os.SystemClock.elapsedRealtime()
                long[] r5 = r0.playbackStateDurationsMs
                r6 = 16
                long[] r5 = java.util.Arrays.copyOf(r5, r6)
                long r6 = r0.currentPlaybackStateStartTimeMs
                long r6 = r1 - r6
                long r6 = java.lang.Math.max(r3, r6)
                int r8 = r0.currentPlaybackState
                r9 = r5[r8]
                long r9 = r9 + r6
                r5[r8] = r9
                r0.maybeUpdateMaxRebufferTimeMs(r1)
                r0.maybeRecordVideoFormatTime(r1)
                r0.maybeRecordAudioFormatTime(r1)
                java.util.ArrayList r6 = new java.util.ArrayList
                java.util.List<long[]> r7 = r0.mediaTimeHistory
                r6.<init>(r7)
                boolean r7 = r0.keepHistory
                if (r7 == 0) goto L45
                int r7 = r0.currentPlaybackState
                r8 = 3
                if (r7 != r8) goto L45
                long[] r1 = r0.guessMediaTimeBasedOnElapsedRealtime(r1)
                r6.add(r1)
            L45:
                r9 = r5
                r11 = r6
                goto L4a
            L48:
                r9 = r1
                r11 = r2
            L4a:
                boolean r1 = r0.isJoinTimeInvalid
                r5 = 1
                if (r1 != 0) goto L56
                boolean r1 = r0.hasBeenReady
                if (r1 != 0) goto L54
                goto L56
            L54:
                r1 = 0
                goto L57
            L56:
                r1 = r5
            L57:
                if (r1 == 0) goto L61
                r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            L5e:
                r18 = r6
                goto L65
            L61:
                r6 = 2
                r6 = r9[r6]
                goto L5e
            L65:
                r6 = r9[r5]
                int r3 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
                if (r3 <= 0) goto L6e
                r17 = r5
                goto L70
            L6e:
                r17 = 0
            L70:
                if (r64 == 0) goto L77
                java.util.List<android.util.Pair<com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime, com.google.android.exoplayer2.Format>> r3 = r0.videoFormatHistory
            L74:
                r28 = r3
                goto L7f
            L77:
                java.util.ArrayList r3 = new java.util.ArrayList
                java.util.List<android.util.Pair<com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime, com.google.android.exoplayer2.Format>> r4 = r0.videoFormatHistory
                r3.<init>(r4)
                goto L74
            L7f:
                if (r64 == 0) goto L86
                java.util.List<android.util.Pair<com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime, com.google.android.exoplayer2.Format>> r3 = r0.audioFormatHistory
            L83:
                r29 = r3
                goto L8e
            L86:
                java.util.ArrayList r3 = new java.util.ArrayList
                java.util.List<android.util.Pair<com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime, com.google.android.exoplayer2.Format>> r4 = r0.audioFormatHistory
                r3.<init>(r4)
                goto L83
            L8e:
                com.google.android.exoplayer2.analytics.PlaybackStats r7 = new com.google.android.exoplayer2.analytics.PlaybackStats
                if (r64 == 0) goto L96
                java.util.List<android.util.Pair<com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime, java.lang.Integer>> r3 = r0.playbackStateHistory
            L94:
                r10 = r3
                goto L9e
            L96:
                java.util.ArrayList r3 = new java.util.ArrayList
                java.util.List<android.util.Pair<com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime, java.lang.Integer>> r4 = r0.playbackStateHistory
                r3.<init>(r4)
                goto L94
            L9e:
                long r12 = r0.firstReportedTimeMs
                boolean r14 = r0.isForeground
                boolean r3 = r0.hasBeenReady
                r15 = r3 ^ 1
                boolean r3 = r0.hasEnded
                r20 = r1 ^ 1
                int r1 = r0.pauseCount
                int r4 = r0.pauseBufferCount
                int r6 = r0.seekCount
                int r8 = r0.rebufferCount
                r21 = r3
                long r2 = r0.maxRebufferTimeMs
                boolean r5 = r0.isAd
                r23 = r1
                r25 = r2
                long r1 = r0.videoFormatHeightTimeMs
                r30 = r1
                long r1 = r0.videoFormatHeightTimeProduct
                r32 = r1
                long r1 = r0.videoFormatBitrateTimeMs
                r34 = r1
                long r1 = r0.videoFormatBitrateTimeProduct
                r36 = r1
                long r1 = r0.audioFormatTimeMs
                r38 = r1
                long r1 = r0.audioFormatBitrateTimeProduct
                int r3 = r0.initialVideoFormatHeight
                r40 = r1
                r1 = -1
                if (r3 != r1) goto Ldc
                r42 = 0
                goto Lde
            Ldc:
                r42 = 1
            Lde:
                long r1 = r0.initialVideoFormatBitrate
                r43 = -1
                int r24 = (r1 > r43 ? 1 : (r1 == r43 ? 0 : -1))
                r44 = r43
                if (r24 != 0) goto Led
                r43 = 0
            Lea:
                r46 = r1
                goto Lf0
            Led:
                r43 = 1
                goto Lea
            Lf0:
                long r1 = r0.initialAudioFormatBitrate
                int r24 = (r1 > r44 ? 1 : (r1 == r44 ? 0 : -1))
                r45 = r46
                if (r24 != 0) goto Lfd
                r47 = 0
            Lfa:
                r48 = r1
                goto L100
            Lfd:
                r47 = 1
                goto Lfa
            L100:
                long r1 = r0.bandwidthTimeMs
                r50 = r1
                long r1 = r0.bandwidthBytes
                r52 = r1
                long r1 = r0.droppedFrames
                r54 = r1
                long r1 = r0.audioUnderruns
                r56 = r1
                int r1 = r0.fatalErrorCount
                if (r1 <= 0) goto L117
                r58 = 1
                goto L119
            L117:
                r58 = 0
            L119:
                int r2 = r0.nonFatalErrorCount
                r59 = r1
                java.util.List<android.util.Pair<com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime, java.lang.Exception>> r1 = r0.fatalErrorHistory
                java.util.List<android.util.Pair<com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime, java.lang.Exception>> r0 = r0.nonFatalErrorHistory
                r24 = r8
                r8 = 1
                r62 = r0
                r61 = r1
                r60 = r2
                r44 = r3
                r22 = r4
                r27 = r5
                r16 = r21
                r21 = r23
                r23 = r6
                r7.<init>(r8, r9, r10, r11, r12, r14, r15, r16, r17, r18, r20, r21, r22, r23, r24, r25, r27, r28, r29, r30, r32, r34, r36, r38, r40, r42, r43, r44, r45, r47, r48, r50, r52, r54, r56, r58, r59, r60, r61, r62)
                return r7
        }

        public void onAudioUnderrun() {
                r4 = this;
                long r0 = r4.audioUnderruns
                r2 = 1
                long r0 = r0 + r2
                r4.audioUnderruns = r0
                return
        }

        public void onBandwidthData(long r3, long r5) {
                r2 = this;
                long r0 = r2.bandwidthTimeMs
                long r0 = r0 + r3
                r2.bandwidthTimeMs = r0
                long r3 = r2.bandwidthBytes
                long r3 = r3 + r5
                r2.bandwidthBytes = r3
                return
        }

        public void onDownstreamFormatChanged(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r3, com.google.android.exoplayer2.source.MediaSourceEventListener.MediaLoadData r4) {
                r2 = this;
                int r0 = r4.trackType
                r1 = 2
                if (r0 == r1) goto L11
                if (r0 != 0) goto L8
                goto L11
            L8:
                r1 = 1
                if (r0 != r1) goto L10
                com.google.android.exoplayer2.Format r4 = r4.trackFormat
                r2.maybeUpdateAudioFormat(r3, r4)
            L10:
                return
            L11:
                com.google.android.exoplayer2.Format r4 = r4.trackFormat
                r2.maybeUpdateVideoFormat(r3, r4)
                return
        }

        public void onDroppedVideoFrames(int r5) {
                r4 = this;
                long r0 = r4.droppedFrames
                long r2 = (long) r5
                long r0 = r0 + r2
                r4.droppedFrames = r0
                return
        }

        public void onFatalError(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r3, java.lang.Exception r4) {
                r2 = this;
                int r0 = r2.fatalErrorCount
                r1 = 1
                int r0 = r0 + r1
                r2.fatalErrorCount = r0
                boolean r0 = r2.keepHistory
                if (r0 == 0) goto L13
                java.util.List<android.util.Pair<com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime, java.lang.Exception>> r0 = r2.fatalErrorHistory
                android.util.Pair r4 = android.util.Pair.create(r3, r4)
                r0.add(r4)
            L13:
                r2.hasFatalError = r1
                r4 = 0
                r2.isInterruptedByAd = r4
                r2.isSeeking = r4
                r2.maybeUpdatePlaybackState(r3, r1)
                return
        }

        public void onFinished(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r2) {
                r1 = this;
                r0 = 1
                r1.isFinished = r0
                r0 = 0
                r1.maybeUpdatePlaybackState(r2, r0)
                return
        }

        public void onForeground(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r2) {
                r1 = this;
                r0 = 1
                r1.isForeground = r0
                r1.maybeUpdatePlaybackState(r2, r0)
                return
        }

        public void onInterruptedByAd(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r3) {
                r2 = this;
                r0 = 1
                r2.isInterruptedByAd = r0
                r1 = 0
                r2.isSeeking = r1
                r2.maybeUpdatePlaybackState(r3, r0)
                return
        }

        public void onIsSuppressedChanged(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1, boolean r2, boolean r3) {
                r0 = this;
                r0.isSuppressed = r2
                r0.maybeUpdatePlaybackState(r1, r3)
                return
        }

        public void onLoadStarted(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r2) {
                r1 = this;
                r0 = 1
                r1.startedLoading = r0
                r1.maybeUpdatePlaybackState(r2, r0)
                return
        }

        public void onNonFatalError(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r2, java.lang.Exception r3) {
                r1 = this;
                int r0 = r1.nonFatalErrorCount
                int r0 = r0 + 1
                r1.nonFatalErrorCount = r0
                boolean r0 = r1.keepHistory
                if (r0 == 0) goto L13
                java.util.List<android.util.Pair<com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime, java.lang.Exception>> r1 = r1.nonFatalErrorHistory
                android.util.Pair r2 = android.util.Pair.create(r2, r3)
                r1.add(r2)
            L13:
                return
        }

        public void onPlaybackSpeedChanged(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r5, float r6) {
                r4 = this;
                long r0 = r5.realtimeMs
                long r2 = r5.eventPlaybackPositionMs
                r4.maybeUpdateMediaTimeHistory(r0, r2)
                long r0 = r5.realtimeMs
                r4.maybeRecordVideoFormatTime(r0)
                long r0 = r5.realtimeMs
                r4.maybeRecordAudioFormatTime(r0)
                r4.currentPlaybackSpeed = r6
                return
        }

        public void onPlayerStateChanged(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r2, boolean r3, int r4, boolean r5) {
                r1 = this;
                r1.playWhenReady = r3
                r1.playerPlaybackState = r4
                r3 = 0
                r0 = 1
                if (r4 == r0) goto La
                r1.hasFatalError = r3
            La:
                if (r4 == r0) goto Lf
                r0 = 4
                if (r4 != r0) goto L11
            Lf:
                r1.isInterruptedByAd = r3
            L11:
                r1.maybeUpdatePlaybackState(r2, r5)
                return
        }

        public void onPositionDiscontinuity(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r2) {
                r1 = this;
                r0 = 0
                r1.isInterruptedByAd = r0
                r0 = 1
                r1.maybeUpdatePlaybackState(r2, r0)
                return
        }

        public void onSeekProcessed(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r2) {
                r1 = this;
                r0 = 0
                r1.isSeeking = r0
                r0 = 1
                r1.maybeUpdatePlaybackState(r2, r0)
                return
        }

        public void onSeekStarted(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r2) {
                r1 = this;
                r0 = 1
                r1.isSeeking = r0
                r1.maybeUpdatePlaybackState(r2, r0)
                return
        }

        public void onTracksChanged(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r9, com.google.android.exoplayer2.trackselection.TrackSelectionArray r10) {
                r8 = this;
                com.google.android.exoplayer2.trackselection.TrackSelection[] r10 = r10.getAll()
                int r0 = r10.length
                r1 = 0
                r2 = r1
                r3 = r2
                r4 = r3
            L9:
                if (r2 >= r0) goto L2b
                r5 = r10[r2]
                if (r5 == 0) goto L28
                int r6 = r5.length()
                if (r6 <= 0) goto L28
                com.google.android.exoplayer2.Format r5 = r5.getFormat(r1)
                java.lang.String r5 = r5.sampleMimeType
                int r5 = com.google.android.exoplayer2.util.MimeTypes.getTrackType(r5)
                r6 = 2
                r7 = 1
                if (r5 != r6) goto L25
                r3 = r7
                goto L28
            L25:
                if (r5 != r7) goto L28
                r4 = r7
            L28:
                int r2 = r2 + 1
                goto L9
            L2b:
                r10 = 0
                if (r3 != 0) goto L31
                r8.maybeUpdateVideoFormat(r9, r10)
            L31:
                if (r4 != 0) goto L36
                r8.maybeUpdateAudioFormat(r9, r10)
            L36:
                return
        }

        public void onVideoSizeChanged(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r4, int r5, int r6) {
                r3 = this;
                com.google.android.exoplayer2.Format r0 = r3.currentVideoFormat
                if (r0 == 0) goto L10
                int r1 = r0.height
                r2 = -1
                if (r1 != r2) goto L10
                com.google.android.exoplayer2.Format r5 = r0.copyWithVideoSize(r5, r6)
                r3.maybeUpdateVideoFormat(r4, r5)
            L10:
                return
        }
    }

    public PlaybackStatsListener(boolean r1, com.google.android.exoplayer2.analytics.PlaybackStatsListener.Callback r2) {
            r0 = this;
            r0.<init>()
            r0.callback = r2
            r0.keepHistory = r1
            com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager r1 = new com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager
            r1.<init>()
            r0.sessionManager = r1
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            r0.playbackStatsTrackers = r2
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            r0.sessionStartEventTimes = r2
            com.google.android.exoplayer2.analytics.PlaybackStats r2 = com.google.android.exoplayer2.analytics.PlaybackStats.EMPTY
            r0.finishedPlaybackStats = r2
            r2 = 0
            r0.playWhenReady = r2
            r2 = 1
            r0.playbackState = r2
            r2 = 1065353216(0x3f800000, float:1.0)
            r0.playbackSpeed = r2
            com.google.android.exoplayer2.Timeline$Period r2 = new com.google.android.exoplayer2.Timeline$Period
            r2.<init>()
            r0.period = r2
            r1.setListener(r0)
            return
    }

    public void finishAllSessions() {
            r14 = this;
            java.util.HashMap r0 = new java.util.HashMap
            java.util.Map<java.lang.String, com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker> r1 = r14.playbackStatsTrackers
            r0.<init>(r1)
            com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime r2 = new com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime
            long r3 = android.os.SystemClock.elapsedRealtime()
            com.google.android.exoplayer2.Timeline r5 = com.google.android.exoplayer2.Timeline.EMPTY
            r10 = 0
            r12 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r2.<init>(r3, r5, r6, r7, r8, r10, r12)
            java.util.Set r0 = r0.keySet()
            java.util.Iterator r0 = r0.iterator()
        L22:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L33
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            r3 = 0
            r14.onSessionFinished(r2, r1, r3)
            goto L22
        L33:
            return
    }

    public com.google.android.exoplayer2.analytics.PlaybackStats getCombinedPlaybackStats() {
            r5 = this;
            java.util.Map<java.lang.String, com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker> r0 = r5.playbackStatsTrackers
            int r0 = r0.size()
            r1 = 1
            int r0 = r0 + r1
            com.google.android.exoplayer2.analytics.PlaybackStats[] r0 = new com.google.android.exoplayer2.analytics.PlaybackStats[r0]
            com.google.android.exoplayer2.analytics.PlaybackStats r2 = r5.finishedPlaybackStats
            r3 = 0
            r0[r3] = r2
            java.util.Map<java.lang.String, com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker> r5 = r5.playbackStatsTrackers
            java.util.Collection r5 = r5.values()
            java.util.Iterator r5 = r5.iterator()
        L19:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto L2f
            java.lang.Object r2 = r5.next()
            com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker r2 = (com.google.android.exoplayer2.analytics.PlaybackStatsListener.PlaybackStatsTracker) r2
            int r4 = r1 + 1
            com.google.android.exoplayer2.analytics.PlaybackStats r2 = r2.build(r3)
            r0[r1] = r2
            r1 = r4
            goto L19
        L2f:
            com.google.android.exoplayer2.analytics.PlaybackStats r5 = com.google.android.exoplayer2.analytics.PlaybackStats.merge(r0)
            return r5
    }

    public com.google.android.exoplayer2.analytics.PlaybackStats getPlaybackStats() {
            r2 = this;
            java.lang.String r0 = r2.activeAdPlayback
            r1 = 0
            if (r0 == 0) goto Le
            java.util.Map<java.lang.String, com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker> r2 = r2.playbackStatsTrackers
            java.lang.Object r2 = r2.get(r0)
            com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker r2 = (com.google.android.exoplayer2.analytics.PlaybackStatsListener.PlaybackStatsTracker) r2
            goto L1c
        Le:
            java.lang.String r0 = r2.activeContentPlayback
            if (r0 == 0) goto L1b
            java.util.Map<java.lang.String, com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker> r2 = r2.playbackStatsTrackers
            java.lang.Object r2 = r2.get(r0)
            com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker r2 = (com.google.android.exoplayer2.analytics.PlaybackStatsListener.PlaybackStatsTracker) r2
            goto L1c
        L1b:
            r2 = r1
        L1c:
            if (r2 != 0) goto L1f
            return r1
        L1f:
            r0 = 0
            com.google.android.exoplayer2.analytics.PlaybackStats r2 = r2.build(r0)
            return r2
    }

    @Override // com.google.android.exoplayer2.analytics.PlaybackSessionManager.Listener
    public void onAdPlaybackStarted(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r17, java.lang.String r18, java.lang.String r19) {
            r16 = this;
            r0 = r16
            r1 = r17
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r2 = r1.mediaPeriodId
            java.lang.Object r2 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r2)
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r2 = (com.google.android.exoplayer2.source.MediaSource.MediaPeriodId) r2
            boolean r2 = r2.isAd()
            com.google.android.exoplayer2.util.Assertions.checkState(r2)
            com.google.android.exoplayer2.Timeline r2 = r1.timeline
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r3 = r1.mediaPeriodId
            java.lang.Object r3 = r3.periodUid
            com.google.android.exoplayer2.Timeline$Period r4 = r0.period
            com.google.android.exoplayer2.Timeline$Period r2 = r2.getPeriodByUid(r3, r4)
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r3 = r1.mediaPeriodId
            int r3 = r3.adGroupIndex
            long r2 = r2.getAdGroupTimeUs(r3)
            com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime r4 = new com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime
            long r5 = r1.realtimeMs
            com.google.android.exoplayer2.Timeline r7 = r1.timeline
            int r8 = r1.windowIndex
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r9 = new com.google.android.exoplayer2.source.MediaSource$MediaPeriodId
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r10 = r1.mediaPeriodId
            java.lang.Object r11 = r10.periodUid
            long r12 = r10.windowSequenceNumber
            int r10 = r10.adGroupIndex
            r9.<init>(r11, r12, r10)
            long r10 = com.google.android.exoplayer2.C.usToMs(r2)
            long r12 = r1.currentPlaybackPositionMs
            long r14 = r1.totalBufferedDurationMs
            r4.<init>(r5, r7, r8, r9, r10, r12, r14)
            java.util.Map<java.lang.String, com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker> r0 = r0.playbackStatsTrackers
            r1 = r18
            java.lang.Object r0 = r0.get(r1)
            com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker r0 = (com.google.android.exoplayer2.analytics.PlaybackStatsListener.PlaybackStatsTracker) r0
            java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
            com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker r0 = (com.google.android.exoplayer2.analytics.PlaybackStatsListener.PlaybackStatsTracker) r0
            r0.onInterruptedByAd(r4)
            return
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onAudioUnderrun(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1, int r2, long r3, long r5) {
            r0 = this;
            com.google.android.exoplayer2.analytics.PlaybackSessionManager r2 = r0.sessionManager
            r2.updateSessions(r1)
            java.util.Map<java.lang.String, com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker> r2 = r0.playbackStatsTrackers
            java.util.Set r2 = r2.keySet()
            java.util.Iterator r2 = r2.iterator()
        Lf:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L2f
            java.lang.Object r3 = r2.next()
            java.lang.String r3 = (java.lang.String) r3
            com.google.android.exoplayer2.analytics.PlaybackSessionManager r4 = r0.sessionManager
            boolean r4 = r4.belongsToSession(r1, r3)
            if (r4 == 0) goto Lf
            java.util.Map<java.lang.String, com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker> r4 = r0.playbackStatsTrackers
            java.lang.Object r3 = r4.get(r3)
            com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker r3 = (com.google.android.exoplayer2.analytics.PlaybackStatsListener.PlaybackStatsTracker) r3
            r3.onAudioUnderrun()
            goto Lf
        L2f:
            return
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onBandwidthEstimate(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r3, int r4, long r5, long r7) {
            r2 = this;
            com.google.android.exoplayer2.analytics.PlaybackSessionManager r7 = r2.sessionManager
            r7.updateSessions(r3)
            java.util.Map<java.lang.String, com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker> r7 = r2.playbackStatsTrackers
            java.util.Set r7 = r7.keySet()
            java.util.Iterator r7 = r7.iterator()
        Lf:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L30
            java.lang.Object r8 = r7.next()
            java.lang.String r8 = (java.lang.String) r8
            com.google.android.exoplayer2.analytics.PlaybackSessionManager r0 = r2.sessionManager
            boolean r0 = r0.belongsToSession(r3, r8)
            if (r0 == 0) goto Lf
            java.util.Map<java.lang.String, com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker> r0 = r2.playbackStatsTrackers
            java.lang.Object r8 = r0.get(r8)
            com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker r8 = (com.google.android.exoplayer2.analytics.PlaybackStatsListener.PlaybackStatsTracker) r8
            long r0 = (long) r4
            r8.onBandwidthData(r0, r5)
            goto Lf
        L30:
            return
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onDownstreamFormatChanged(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r4, com.google.android.exoplayer2.source.MediaSourceEventListener.MediaLoadData r5) {
            r3 = this;
            com.google.android.exoplayer2.analytics.PlaybackSessionManager r0 = r3.sessionManager
            r0.updateSessions(r4)
            java.util.Map<java.lang.String, com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker> r0 = r3.playbackStatsTrackers
            java.util.Set r0 = r0.keySet()
            java.util.Iterator r0 = r0.iterator()
        Lf:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L2f
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            com.google.android.exoplayer2.analytics.PlaybackSessionManager r2 = r3.sessionManager
            boolean r2 = r2.belongsToSession(r4, r1)
            if (r2 == 0) goto Lf
            java.util.Map<java.lang.String, com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker> r2 = r3.playbackStatsTrackers
            java.lang.Object r1 = r2.get(r1)
            com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker r1 = (com.google.android.exoplayer2.analytics.PlaybackStatsListener.PlaybackStatsTracker) r1
            r1.onDownstreamFormatChanged(r4, r5)
            goto Lf
        L2f:
            return
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onDrmSessionManagerError(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r4, java.lang.Exception r5) {
            r3 = this;
            com.google.android.exoplayer2.analytics.PlaybackSessionManager r0 = r3.sessionManager
            r0.updateSessions(r4)
            java.util.Map<java.lang.String, com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker> r0 = r3.playbackStatsTrackers
            java.util.Set r0 = r0.keySet()
            java.util.Iterator r0 = r0.iterator()
        Lf:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L2f
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            com.google.android.exoplayer2.analytics.PlaybackSessionManager r2 = r3.sessionManager
            boolean r2 = r2.belongsToSession(r4, r1)
            if (r2 == 0) goto Lf
            java.util.Map<java.lang.String, com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker> r2 = r3.playbackStatsTrackers
            java.lang.Object r1 = r2.get(r1)
            com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker r1 = (com.google.android.exoplayer2.analytics.PlaybackStatsListener.PlaybackStatsTracker) r1
            r1.onNonFatalError(r4, r5)
            goto Lf
        L2f:
            return
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onDroppedVideoFrames(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r2, int r3, long r4) {
            r1 = this;
            com.google.android.exoplayer2.analytics.PlaybackSessionManager r4 = r1.sessionManager
            r4.updateSessions(r2)
            java.util.Map<java.lang.String, com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker> r4 = r1.playbackStatsTrackers
            java.util.Set r4 = r4.keySet()
            java.util.Iterator r4 = r4.iterator()
        Lf:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L2f
            java.lang.Object r5 = r4.next()
            java.lang.String r5 = (java.lang.String) r5
            com.google.android.exoplayer2.analytics.PlaybackSessionManager r0 = r1.sessionManager
            boolean r0 = r0.belongsToSession(r2, r5)
            if (r0 == 0) goto Lf
            java.util.Map<java.lang.String, com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker> r0 = r1.playbackStatsTrackers
            java.lang.Object r5 = r0.get(r5)
            com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker r5 = (com.google.android.exoplayer2.analytics.PlaybackStatsListener.PlaybackStatsTracker) r5
            r5.onDroppedVideoFrames(r3)
            goto Lf
        L2f:
            return
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onLoadError(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1, com.google.android.exoplayer2.source.MediaSourceEventListener.LoadEventInfo r2, com.google.android.exoplayer2.source.MediaSourceEventListener.MediaLoadData r3, java.io.IOException r4, boolean r5) {
            r0 = this;
            com.google.android.exoplayer2.analytics.PlaybackSessionManager r2 = r0.sessionManager
            r2.updateSessions(r1)
            java.util.Map<java.lang.String, com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker> r2 = r0.playbackStatsTrackers
            java.util.Set r2 = r2.keySet()
            java.util.Iterator r2 = r2.iterator()
        Lf:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L2f
            java.lang.Object r3 = r2.next()
            java.lang.String r3 = (java.lang.String) r3
            com.google.android.exoplayer2.analytics.PlaybackSessionManager r5 = r0.sessionManager
            boolean r5 = r5.belongsToSession(r1, r3)
            if (r5 == 0) goto Lf
            java.util.Map<java.lang.String, com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker> r5 = r0.playbackStatsTrackers
            java.lang.Object r3 = r5.get(r3)
            com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker r3 = (com.google.android.exoplayer2.analytics.PlaybackStatsListener.PlaybackStatsTracker) r3
            r3.onNonFatalError(r1, r4)
            goto Lf
        L2f:
            return
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onLoadStarted(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r2, com.google.android.exoplayer2.source.MediaSourceEventListener.LoadEventInfo r3, com.google.android.exoplayer2.source.MediaSourceEventListener.MediaLoadData r4) {
            r1 = this;
            com.google.android.exoplayer2.analytics.PlaybackSessionManager r3 = r1.sessionManager
            r3.updateSessions(r2)
            java.util.Map<java.lang.String, com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker> r3 = r1.playbackStatsTrackers
            java.util.Set r3 = r3.keySet()
            java.util.Iterator r3 = r3.iterator()
        Lf:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L2f
            java.lang.Object r4 = r3.next()
            java.lang.String r4 = (java.lang.String) r4
            com.google.android.exoplayer2.analytics.PlaybackSessionManager r0 = r1.sessionManager
            boolean r0 = r0.belongsToSession(r2, r4)
            if (r0 == 0) goto Lf
            java.util.Map<java.lang.String, com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker> r0 = r1.playbackStatsTrackers
            java.lang.Object r4 = r0.get(r4)
            com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker r4 = (com.google.android.exoplayer2.analytics.PlaybackStatsListener.PlaybackStatsTracker) r4
            r4.onLoadStarted(r2)
            goto Lf
        L2f:
            return
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onPlaybackParametersChanged(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r3, com.google.android.exoplayer2.PlaybackParameters r4) {
            r2 = this;
            float r4 = r4.speed
            r2.playbackSpeed = r4
            com.google.android.exoplayer2.analytics.PlaybackSessionManager r4 = r2.sessionManager
            r4.updateSessions(r3)
            java.util.Map<java.lang.String, com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker> r4 = r2.playbackStatsTrackers
            java.util.Collection r4 = r4.values()
            java.util.Iterator r4 = r4.iterator()
        L13:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L25
            java.lang.Object r0 = r4.next()
            com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker r0 = (com.google.android.exoplayer2.analytics.PlaybackStatsListener.PlaybackStatsTracker) r0
            float r1 = r2.playbackSpeed
            r0.onPlaybackSpeedChanged(r3, r1)
            goto L13
        L25:
            return
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onPlaybackSuppressionReasonChanged(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r4, int r5) {
            r3 = this;
            if (r5 == 0) goto L4
            r5 = 1
            goto L5
        L4:
            r5 = 0
        L5:
            r3.isSuppressed = r5
            com.google.android.exoplayer2.analytics.PlaybackSessionManager r5 = r3.sessionManager
            r5.updateSessions(r4)
            java.util.Map<java.lang.String, com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker> r5 = r3.playbackStatsTrackers
            java.util.Set r5 = r5.keySet()
            java.util.Iterator r5 = r5.iterator()
        L16:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L36
            java.lang.Object r0 = r5.next()
            java.lang.String r0 = (java.lang.String) r0
            com.google.android.exoplayer2.analytics.PlaybackSessionManager r1 = r3.sessionManager
            boolean r1 = r1.belongsToSession(r4, r0)
            java.util.Map<java.lang.String, com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker> r2 = r3.playbackStatsTrackers
            java.lang.Object r0 = r2.get(r0)
            com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker r0 = (com.google.android.exoplayer2.analytics.PlaybackStatsListener.PlaybackStatsTracker) r0
            boolean r2 = r3.isSuppressed
            r0.onIsSuppressedChanged(r4, r2, r1)
            goto L16
        L36:
            return
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onPlayerError(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r4, com.google.android.exoplayer2.ExoPlaybackException r5) {
            r3 = this;
            com.google.android.exoplayer2.analytics.PlaybackSessionManager r0 = r3.sessionManager
            r0.updateSessions(r4)
            java.util.Map<java.lang.String, com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker> r0 = r3.playbackStatsTrackers
            java.util.Set r0 = r0.keySet()
            java.util.Iterator r0 = r0.iterator()
        Lf:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L2f
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            com.google.android.exoplayer2.analytics.PlaybackSessionManager r2 = r3.sessionManager
            boolean r2 = r2.belongsToSession(r4, r1)
            if (r2 == 0) goto Lf
            java.util.Map<java.lang.String, com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker> r2 = r3.playbackStatsTrackers
            java.lang.Object r1 = r2.get(r1)
            com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker r1 = (com.google.android.exoplayer2.analytics.PlaybackStatsListener.PlaybackStatsTracker) r1
            r1.onFatalError(r4, r5)
            goto Lf
        L2f:
            return
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onPlayerStateChanged(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r5, boolean r6, int r7) {
            r4 = this;
            r4.playWhenReady = r6
            r4.playbackState = r7
            com.google.android.exoplayer2.analytics.PlaybackSessionManager r0 = r4.sessionManager
            r0.updateSessions(r5)
            java.util.Map<java.lang.String, com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker> r0 = r4.playbackStatsTrackers
            java.util.Set r0 = r0.keySet()
            java.util.Iterator r0 = r0.iterator()
        L13:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L31
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            com.google.android.exoplayer2.analytics.PlaybackSessionManager r2 = r4.sessionManager
            boolean r2 = r2.belongsToSession(r5, r1)
            java.util.Map<java.lang.String, com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker> r3 = r4.playbackStatsTrackers
            java.lang.Object r1 = r3.get(r1)
            com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker r1 = (com.google.android.exoplayer2.analytics.PlaybackStatsListener.PlaybackStatsTracker) r1
            r1.onPlayerStateChanged(r5, r6, r7, r2)
            goto L13
        L31:
            return
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onPositionDiscontinuity(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r3, int r4) {
            r2 = this;
            com.google.android.exoplayer2.analytics.PlaybackSessionManager r0 = r2.sessionManager
            r0.handlePositionDiscontinuity(r3, r4)
            com.google.android.exoplayer2.analytics.PlaybackSessionManager r4 = r2.sessionManager
            r4.updateSessions(r3)
            java.util.Map<java.lang.String, com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker> r4 = r2.playbackStatsTrackers
            java.util.Set r4 = r4.keySet()
            java.util.Iterator r4 = r4.iterator()
        L14:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L34
            java.lang.Object r0 = r4.next()
            java.lang.String r0 = (java.lang.String) r0
            com.google.android.exoplayer2.analytics.PlaybackSessionManager r1 = r2.sessionManager
            boolean r1 = r1.belongsToSession(r3, r0)
            if (r1 == 0) goto L14
            java.util.Map<java.lang.String, com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker> r1 = r2.playbackStatsTrackers
            java.lang.Object r0 = r1.get(r0)
            com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker r0 = (com.google.android.exoplayer2.analytics.PlaybackStatsListener.PlaybackStatsTracker) r0
            r0.onPositionDiscontinuity(r3)
            goto L14
        L34:
            return
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onSeekProcessed(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r4) {
            r3 = this;
            com.google.android.exoplayer2.analytics.PlaybackSessionManager r0 = r3.sessionManager
            r0.updateSessions(r4)
            java.util.Map<java.lang.String, com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker> r0 = r3.playbackStatsTrackers
            java.util.Set r0 = r0.keySet()
            java.util.Iterator r0 = r0.iterator()
        Lf:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L2f
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            com.google.android.exoplayer2.analytics.PlaybackSessionManager r2 = r3.sessionManager
            boolean r2 = r2.belongsToSession(r4, r1)
            if (r2 == 0) goto Lf
            java.util.Map<java.lang.String, com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker> r2 = r3.playbackStatsTrackers
            java.lang.Object r1 = r2.get(r1)
            com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker r1 = (com.google.android.exoplayer2.analytics.PlaybackStatsListener.PlaybackStatsTracker) r1
            r1.onSeekProcessed(r4)
            goto Lf
        L2f:
            return
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onSeekStarted(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r4) {
            r3 = this;
            com.google.android.exoplayer2.analytics.PlaybackSessionManager r0 = r3.sessionManager
            r0.updateSessions(r4)
            java.util.Map<java.lang.String, com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker> r0 = r3.playbackStatsTrackers
            java.util.Set r0 = r0.keySet()
            java.util.Iterator r0 = r0.iterator()
        Lf:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L2f
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            com.google.android.exoplayer2.analytics.PlaybackSessionManager r2 = r3.sessionManager
            boolean r2 = r2.belongsToSession(r4, r1)
            if (r2 == 0) goto Lf
            java.util.Map<java.lang.String, com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker> r2 = r3.playbackStatsTrackers
            java.lang.Object r1 = r2.get(r1)
            com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker r1 = (com.google.android.exoplayer2.analytics.PlaybackStatsListener.PlaybackStatsTracker) r1
            r1.onSeekStarted(r4)
            goto Lf
        L2f:
            return
    }

    @Override // com.google.android.exoplayer2.analytics.PlaybackSessionManager.Listener
    public void onSessionActive(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r2, java.lang.String r3) {
            r1 = this;
            java.util.Map<java.lang.String, com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker> r0 = r1.playbackStatsTrackers
            java.lang.Object r0 = r0.get(r3)
            com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker r0 = (com.google.android.exoplayer2.analytics.PlaybackStatsListener.PlaybackStatsTracker) r0
            java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
            com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker r0 = (com.google.android.exoplayer2.analytics.PlaybackStatsListener.PlaybackStatsTracker) r0
            r0.onForeground(r2)
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r2 = r2.mediaPeriodId
            if (r2 == 0) goto L1e
            boolean r2 = r2.isAd()
            if (r2 == 0) goto L1e
            r1.activeAdPlayback = r3
            return
        L1e:
            r1.activeContentPlayback = r3
            return
    }

    @Override // com.google.android.exoplayer2.analytics.PlaybackSessionManager.Listener
    public void onSessionCreated(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r5, java.lang.String r6) {
            r4 = this;
            com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker r0 = new com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker
            boolean r1 = r4.keepHistory
            r0.<init>(r1, r5)
            boolean r1 = r4.playWhenReady
            int r2 = r4.playbackState
            r3 = 1
            r0.onPlayerStateChanged(r5, r1, r2, r3)
            boolean r1 = r4.isSuppressed
            r0.onIsSuppressedChanged(r5, r1, r3)
            float r1 = r4.playbackSpeed
            r0.onPlaybackSpeedChanged(r5, r1)
            java.util.Map<java.lang.String, com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker> r1 = r4.playbackStatsTrackers
            r1.put(r6, r0)
            java.util.Map<java.lang.String, com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime> r4 = r4.sessionStartEventTimes
            r4.put(r6, r5)
            return
    }

    @Override // com.google.android.exoplayer2.analytics.PlaybackSessionManager.Listener
    public void onSessionFinished(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r4, java.lang.String r5, boolean r6) {
            r3 = this;
            java.lang.String r0 = r3.activeAdPlayback
            boolean r0 = r5.equals(r0)
            r1 = 0
            if (r0 == 0) goto Lc
            r3.activeAdPlayback = r1
            goto L16
        Lc:
            java.lang.String r0 = r3.activeContentPlayback
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L16
            r3.activeContentPlayback = r1
        L16:
            java.util.Map<java.lang.String, com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker> r0 = r3.playbackStatsTrackers
            java.lang.Object r0 = r0.remove(r5)
            com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker r0 = (com.google.android.exoplayer2.analytics.PlaybackStatsListener.PlaybackStatsTracker) r0
            java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
            com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker r0 = (com.google.android.exoplayer2.analytics.PlaybackStatsListener.PlaybackStatsTracker) r0
            java.util.Map<java.lang.String, com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime> r1 = r3.sessionStartEventTimes
            java.lang.Object r5 = r1.remove(r5)
            com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime r5 = (com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime) r5
            java.lang.Object r5 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r5)
            com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime r5 = (com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime) r5
            r1 = 1
            if (r6 == 0) goto L3a
            r6 = 4
            r2 = 0
            r0.onPlayerStateChanged(r4, r1, r6, r2)
        L3a:
            r0.onFinished(r4)
            com.google.android.exoplayer2.analytics.PlaybackStats r4 = r0.build(r1)
            com.google.android.exoplayer2.analytics.PlaybackStats r6 = r3.finishedPlaybackStats
            com.google.android.exoplayer2.analytics.PlaybackStats[] r6 = new com.google.android.exoplayer2.analytics.PlaybackStats[]{r6, r4}
            com.google.android.exoplayer2.analytics.PlaybackStats r6 = com.google.android.exoplayer2.analytics.PlaybackStats.merge(r6)
            r3.finishedPlaybackStats = r6
            com.google.android.exoplayer2.analytics.PlaybackStatsListener$Callback r3 = r3.callback
            if (r3 == 0) goto L54
            r3.onPlaybackStatsReady(r5, r4)
        L54:
            return
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onTimelineChanged(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r3, int r4) {
            r2 = this;
            com.google.android.exoplayer2.analytics.PlaybackSessionManager r4 = r2.sessionManager
            r4.handleTimelineUpdate(r3)
            com.google.android.exoplayer2.analytics.PlaybackSessionManager r4 = r2.sessionManager
            r4.updateSessions(r3)
            java.util.Map<java.lang.String, com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker> r4 = r2.playbackStatsTrackers
            java.util.Set r4 = r4.keySet()
            java.util.Iterator r4 = r4.iterator()
        L14:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L34
            java.lang.Object r0 = r4.next()
            java.lang.String r0 = (java.lang.String) r0
            com.google.android.exoplayer2.analytics.PlaybackSessionManager r1 = r2.sessionManager
            boolean r1 = r1.belongsToSession(r3, r0)
            if (r1 == 0) goto L14
            java.util.Map<java.lang.String, com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker> r1 = r2.playbackStatsTrackers
            java.lang.Object r0 = r1.get(r0)
            com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker r0 = (com.google.android.exoplayer2.analytics.PlaybackStatsListener.PlaybackStatsTracker) r0
            r0.onPositionDiscontinuity(r3)
            goto L14
        L34:
            return
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onTracksChanged(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r3, com.google.android.exoplayer2.source.TrackGroupArray r4, com.google.android.exoplayer2.trackselection.TrackSelectionArray r5) {
            r2 = this;
            com.google.android.exoplayer2.analytics.PlaybackSessionManager r4 = r2.sessionManager
            r4.updateSessions(r3)
            java.util.Map<java.lang.String, com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker> r4 = r2.playbackStatsTrackers
            java.util.Set r4 = r4.keySet()
            java.util.Iterator r4 = r4.iterator()
        Lf:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L2f
            java.lang.Object r0 = r4.next()
            java.lang.String r0 = (java.lang.String) r0
            com.google.android.exoplayer2.analytics.PlaybackSessionManager r1 = r2.sessionManager
            boolean r1 = r1.belongsToSession(r3, r0)
            if (r1 == 0) goto Lf
            java.util.Map<java.lang.String, com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker> r1 = r2.playbackStatsTrackers
            java.lang.Object r0 = r1.get(r0)
            com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker r0 = (com.google.android.exoplayer2.analytics.PlaybackStatsListener.PlaybackStatsTracker) r0
            r0.onTracksChanged(r3, r5)
            goto Lf
        L2f:
            return
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onVideoSizeChanged(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r2, int r3, int r4, int r5, float r6) {
            r1 = this;
            com.google.android.exoplayer2.analytics.PlaybackSessionManager r5 = r1.sessionManager
            r5.updateSessions(r2)
            java.util.Map<java.lang.String, com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker> r5 = r1.playbackStatsTrackers
            java.util.Set r5 = r5.keySet()
            java.util.Iterator r5 = r5.iterator()
        Lf:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L2f
            java.lang.Object r6 = r5.next()
            java.lang.String r6 = (java.lang.String) r6
            com.google.android.exoplayer2.analytics.PlaybackSessionManager r0 = r1.sessionManager
            boolean r0 = r0.belongsToSession(r2, r6)
            if (r0 == 0) goto Lf
            java.util.Map<java.lang.String, com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker> r0 = r1.playbackStatsTrackers
            java.lang.Object r6 = r0.get(r6)
            com.google.android.exoplayer2.analytics.PlaybackStatsListener$PlaybackStatsTracker r6 = (com.google.android.exoplayer2.analytics.PlaybackStatsListener.PlaybackStatsTracker) r6
            r6.onVideoSizeChanged(r2, r3, r4)
            goto Lf
        L2f:
            return
    }
}
