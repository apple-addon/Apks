package com.google.android.exoplayer2.analytics;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class PlaybackStats {
    public static final com.google.android.exoplayer2.analytics.PlaybackStats EMPTY = null;
    public static final int PLAYBACK_STATE_ABANDONED = 15;
    public static final int PLAYBACK_STATE_BUFFERING = 6;
    static final int PLAYBACK_STATE_COUNT = 16;
    public static final int PLAYBACK_STATE_ENDED = 11;
    public static final int PLAYBACK_STATE_FAILED = 13;
    public static final int PLAYBACK_STATE_INTERRUPTED_BY_AD = 14;
    public static final int PLAYBACK_STATE_JOINING_BACKGROUND = 1;
    public static final int PLAYBACK_STATE_JOINING_FOREGROUND = 2;
    public static final int PLAYBACK_STATE_NOT_STARTED = 0;
    public static final int PLAYBACK_STATE_PAUSED = 4;
    public static final int PLAYBACK_STATE_PAUSED_BUFFERING = 7;
    public static final int PLAYBACK_STATE_PLAYING = 3;
    public static final int PLAYBACK_STATE_SEEKING = 5;
    public static final int PLAYBACK_STATE_SEEK_BUFFERING = 8;
    public static final int PLAYBACK_STATE_STOPPED = 12;
    public static final int PLAYBACK_STATE_SUPPRESSED = 9;
    public static final int PLAYBACK_STATE_SUPPRESSED_BUFFERING = 10;
    public final int abandonedBeforeReadyCount;
    public final int adPlaybackCount;
    public final java.util.List<android.util.Pair<com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime, com.google.android.exoplayer2.Format>> audioFormatHistory;
    public final int backgroundJoiningCount;
    public final int endedCount;
    public final int fatalErrorCount;
    public final java.util.List<android.util.Pair<com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime, java.lang.Exception>> fatalErrorHistory;
    public final int fatalErrorPlaybackCount;
    public final long firstReportedTimeMs;
    public final int foregroundPlaybackCount;
    public final int initialAudioFormatBitrateCount;
    public final int initialVideoFormatBitrateCount;
    public final int initialVideoFormatHeightCount;
    public final long maxRebufferTimeMs;
    public final java.util.List<long[]> mediaTimeHistory;
    public final int nonFatalErrorCount;
    public final java.util.List<android.util.Pair<com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime, java.lang.Exception>> nonFatalErrorHistory;
    public final int playbackCount;
    private final long[] playbackStateDurationsMs;
    public final java.util.List<android.util.Pair<com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime, java.lang.Integer>> playbackStateHistory;
    public final long totalAudioFormatBitrateTimeProduct;
    public final long totalAudioFormatTimeMs;
    public final long totalAudioUnderruns;
    public final long totalBandwidthBytes;
    public final long totalBandwidthTimeMs;
    public final long totalDroppedFrames;
    public final long totalInitialAudioFormatBitrate;
    public final long totalInitialVideoFormatBitrate;
    public final int totalInitialVideoFormatHeight;
    public final int totalPauseBufferCount;
    public final int totalPauseCount;
    public final int totalRebufferCount;
    public final int totalSeekCount;
    public final long totalValidJoinTimeMs;
    public final long totalVideoFormatBitrateTimeMs;
    public final long totalVideoFormatBitrateTimeProduct;
    public final long totalVideoFormatHeightTimeMs;
    public final long totalVideoFormatHeightTimeProduct;
    public final int validJoinTimeCount;
    public final java.util.List<android.util.Pair<com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime, com.google.android.exoplayer2.Format>> videoFormatHistory;

    static {
            r0 = 0
            com.google.android.exoplayer2.analytics.PlaybackStats[] r0 = new com.google.android.exoplayer2.analytics.PlaybackStats[r0]
            com.google.android.exoplayer2.analytics.PlaybackStats r0 = merge(r0)
            com.google.android.exoplayer2.analytics.PlaybackStats.EMPTY = r0
            return
    }

    public PlaybackStats(int r1, long[] r2, java.util.List<android.util.Pair<com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime, java.lang.Integer>> r3, java.util.List<long[]> r4, long r5, int r7, int r8, int r9, int r10, long r11, int r13, int r14, int r15, int r16, int r17, long r18, int r20, java.util.List<android.util.Pair<com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime, com.google.android.exoplayer2.Format>> r21, java.util.List<android.util.Pair<com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime, com.google.android.exoplayer2.Format>> r22, long r23, long r25, long r27, long r29, long r31, long r33, int r35, int r36, int r37, long r38, int r40, long r41, long r43, long r45, long r47, long r49, int r51, int r52, int r53, java.util.List<android.util.Pair<com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime, java.lang.Exception>> r54, java.util.List<android.util.Pair<com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime, java.lang.Exception>> r55) {
            r0 = this;
            r0.<init>()
            r0.playbackCount = r1
            r0.playbackStateDurationsMs = r2
            java.util.List r1 = java.util.Collections.unmodifiableList(r3)
            r0.playbackStateHistory = r1
            java.util.List r1 = java.util.Collections.unmodifiableList(r4)
            r0.mediaTimeHistory = r1
            r0.firstReportedTimeMs = r5
            r0.foregroundPlaybackCount = r7
            r0.abandonedBeforeReadyCount = r8
            r0.endedCount = r9
            r0.backgroundJoiningCount = r10
            r0.totalValidJoinTimeMs = r11
            r0.validJoinTimeCount = r13
            r0.totalPauseCount = r14
            r0.totalPauseBufferCount = r15
            r1 = r16
            r0.totalSeekCount = r1
            r1 = r17
            r0.totalRebufferCount = r1
            r1 = r18
            r0.maxRebufferTimeMs = r1
            r1 = r20
            r0.adPlaybackCount = r1
            java.util.List r1 = java.util.Collections.unmodifiableList(r21)
            r0.videoFormatHistory = r1
            java.util.List r1 = java.util.Collections.unmodifiableList(r22)
            r0.audioFormatHistory = r1
            r1 = r23
            r0.totalVideoFormatHeightTimeMs = r1
            r1 = r25
            r0.totalVideoFormatHeightTimeProduct = r1
            r1 = r27
            r0.totalVideoFormatBitrateTimeMs = r1
            r1 = r29
            r0.totalVideoFormatBitrateTimeProduct = r1
            r1 = r31
            r0.totalAudioFormatTimeMs = r1
            r1 = r33
            r0.totalAudioFormatBitrateTimeProduct = r1
            r1 = r35
            r0.initialVideoFormatHeightCount = r1
            r1 = r36
            r0.initialVideoFormatBitrateCount = r1
            r1 = r37
            r0.totalInitialVideoFormatHeight = r1
            r1 = r38
            r0.totalInitialVideoFormatBitrate = r1
            r1 = r40
            r0.initialAudioFormatBitrateCount = r1
            r1 = r41
            r0.totalInitialAudioFormatBitrate = r1
            r1 = r43
            r0.totalBandwidthTimeMs = r1
            r1 = r45
            r0.totalBandwidthBytes = r1
            r1 = r47
            r0.totalDroppedFrames = r1
            r1 = r49
            r0.totalAudioUnderruns = r1
            r1 = r51
            r0.fatalErrorPlaybackCount = r1
            r1 = r52
            r0.fatalErrorCount = r1
            r1 = r53
            r0.nonFatalErrorCount = r1
            java.util.List r1 = java.util.Collections.unmodifiableList(r54)
            r0.fatalErrorHistory = r1
            java.util.List r1 = java.util.Collections.unmodifiableList(r55)
            r0.nonFatalErrorHistory = r1
            return
    }

    public static com.google.android.exoplayer2.analytics.PlaybackStats merge(com.google.android.exoplayer2.analytics.PlaybackStats... r65) {
            r0 = r65
            r1 = 16
            long[] r4 = new long[r1]
            int r2 = r0.length
            r3 = 0
            r7 = 0
            r10 = -1
            r14 = r3
            r17 = r14
            r20 = r17
            r21 = r20
            r22 = r21
            r23 = r22
            r24 = r23
            r39 = r24
            r40 = r39
            r41 = r40
            r53 = r41
            r56 = r53
            r57 = r56
            r58 = r57
            r25 = r7
            r27 = r25
            r29 = r27
            r31 = r29
            r33 = r31
            r35 = r33
            r45 = r35
            r47 = r45
            r49 = r47
            r51 = r49
            r15 = r10
            r43 = r15
            r54 = r43
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r8 = -1
            r12 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r18 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r37 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r7 = r58
            r10 = r7
            r11 = r10
        L59:
            if (r7 >= r2) goto L143
            r59 = r15
            r15 = r0[r7]
            int r9 = r15.playbackCount
            int r3 = r3 + r9
            r9 = 0
        L63:
            if (r9 >= r1) goto L74
            r61 = r4[r9]
            long[] r1 = r15.playbackStateDurationsMs
            r63 = r1[r9]
            long r61 = r61 + r63
            r4[r9] = r61
            int r9 = r9 + 1
            r1 = 16
            goto L63
        L74:
            int r1 = (r12 > r37 ? 1 : (r12 == r37 ? 0 : -1))
            if (r1 != 0) goto L7b
            long r12 = r15.firstReportedTimeMs
            goto L85
        L7b:
            long r0 = r15.firstReportedTimeMs
            int r9 = (r0 > r37 ? 1 : (r0 == r37 ? 0 : -1))
            if (r9 == 0) goto L85
            long r12 = java.lang.Math.min(r12, r0)
        L85:
            int r0 = r15.foregroundPlaybackCount
            int r14 = r14 + r0
            int r0 = r15.abandonedBeforeReadyCount
            int r10 = r10 + r0
            int r0 = r15.endedCount
            int r11 = r11 + r0
            int r0 = r15.backgroundJoiningCount
            int r17 = r17 + r0
            int r0 = (r18 > r37 ? 1 : (r18 == r37 ? 0 : -1))
            if (r0 != 0) goto L9b
            long r0 = r15.totalValidJoinTimeMs
            r18 = r0
            goto La3
        L9b:
            long r0 = r15.totalValidJoinTimeMs
            int r9 = (r0 > r37 ? 1 : (r0 == r37 ? 0 : -1))
            if (r9 == 0) goto La3
            long r18 = r18 + r0
        La3:
            int r0 = r15.validJoinTimeCount
            int r20 = r20 + r0
            int r0 = r15.totalPauseCount
            int r21 = r21 + r0
            int r0 = r15.totalPauseBufferCount
            int r22 = r22 + r0
            int r0 = r15.totalSeekCount
            int r23 = r23 + r0
            int r0 = r15.totalRebufferCount
            int r24 = r24 + r0
            int r0 = (r5 > r37 ? 1 : (r5 == r37 ? 0 : -1))
            if (r0 != 0) goto Lbe
            long r5 = r15.maxRebufferTimeMs
            goto Lc8
        Lbe:
            long r0 = r15.maxRebufferTimeMs
            int r9 = (r0 > r37 ? 1 : (r0 == r37 ? 0 : -1))
            if (r9 == 0) goto Lc8
            long r5 = java.lang.Math.max(r5, r0)
        Lc8:
            int r0 = r15.adPlaybackCount
            int r39 = r39 + r0
            long r0 = r15.totalVideoFormatHeightTimeMs
            long r25 = r25 + r0
            long r0 = r15.totalVideoFormatHeightTimeProduct
            long r27 = r27 + r0
            long r0 = r15.totalVideoFormatBitrateTimeMs
            long r29 = r29 + r0
            long r0 = r15.totalVideoFormatBitrateTimeProduct
            long r31 = r31 + r0
            long r0 = r15.totalAudioFormatTimeMs
            long r33 = r33 + r0
            long r0 = r15.totalAudioFormatBitrateTimeProduct
            long r35 = r35 + r0
            int r0 = r15.initialVideoFormatHeightCount
            int r40 = r40 + r0
            int r0 = r15.initialVideoFormatBitrateCount
            int r41 = r41 + r0
            r0 = -1
            if (r8 != r0) goto Lf2
            int r8 = r15.totalInitialVideoFormatHeight
            goto Lf7
        Lf2:
            int r1 = r15.totalInitialVideoFormatHeight
            if (r1 == r0) goto Lf7
            int r8 = r8 + r1
        Lf7:
            int r1 = (r43 > r59 ? 1 : (r43 == r59 ? 0 : -1))
            if (r1 != 0) goto L100
            long r0 = r15.totalInitialVideoFormatBitrate
            r43 = r0
            goto L108
        L100:
            long r0 = r15.totalInitialVideoFormatBitrate
            int r9 = (r0 > r59 ? 1 : (r0 == r59 ? 0 : -1))
            if (r9 == 0) goto L108
            long r43 = r43 + r0
        L108:
            int r0 = r15.initialAudioFormatBitrateCount
            int r53 = r53 + r0
            int r0 = (r54 > r59 ? 1 : (r54 == r59 ? 0 : -1))
            if (r0 != 0) goto L115
            long r0 = r15.totalInitialAudioFormatBitrate
            r54 = r0
            goto L11d
        L115:
            long r0 = r15.totalInitialAudioFormatBitrate
            int r9 = (r0 > r59 ? 1 : (r0 == r59 ? 0 : -1))
            if (r9 == 0) goto L11d
            long r54 = r54 + r0
        L11d:
            long r0 = r15.totalBandwidthTimeMs
            long r45 = r45 + r0
            long r0 = r15.totalBandwidthBytes
            long r47 = r47 + r0
            long r0 = r15.totalDroppedFrames
            long r49 = r49 + r0
            long r0 = r15.totalAudioUnderruns
            long r51 = r51 + r0
            int r0 = r15.fatalErrorPlaybackCount
            int r56 = r56 + r0
            int r0 = r15.fatalErrorCount
            int r57 = r57 + r0
            int r0 = r15.nonFatalErrorCount
            int r58 = r58 + r0
            int r7 = r7 + 1
            r0 = r65
            r15 = r59
            r1 = 16
            goto L59
        L143:
            com.google.android.exoplayer2.analytics.PlaybackStats r2 = new com.google.android.exoplayer2.analytics.PlaybackStats
            r15 = r20
            r16 = r21
            r20 = r5
            java.util.List r5 = java.util.Collections.EMPTY_LIST
            r6 = r5
            r9 = r39
            r39 = r8
            r7 = r12
            r12 = r17
            r17 = r22
            r22 = r9
            r9 = r14
            r13 = r18
            r18 = r23
            r23 = r5
            r19 = r24
            r24 = r5
            r42 = r53
            r53 = r56
            r56 = r5
            r37 = r40
            r38 = r41
            r40 = r43
            r43 = r54
            r54 = r57
            r57 = r5
            r55 = r58
            r2.<init>(r3, r4, r5, r6, r7, r9, r10, r11, r12, r13, r15, r16, r17, r18, r19, r20, r22, r23, r24, r25, r27, r29, r31, r33, r35, r37, r38, r39, r40, r42, r43, r45, r47, r49, r51, r53, r54, r55, r56, r57)
            return r2
    }

    public float getAbandonedBeforeReadyRatio() {
            r2 = this;
            int r0 = r2.abandonedBeforeReadyCount
            int r1 = r2.playbackCount
            int r2 = r2.foregroundPlaybackCount
            int r1 = r1 - r2
            int r0 = r0 - r1
            if (r2 != 0) goto Lc
            r2 = 0
            return r2
        Lc:
            float r0 = (float) r0
            float r2 = (float) r2
            float r0 = r0 / r2
            return r0
    }

    public float getAudioUnderrunRate() {
            r4 = this;
            long r0 = r4.getTotalPlayTimeMs()
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 != 0) goto Lc
            r4 = 0
            return r4
        Lc:
            long r2 = r4.totalAudioUnderruns
            float r4 = (float) r2
            r2 = 1148846080(0x447a0000, float:1000.0)
            float r4 = r4 * r2
            float r0 = (float) r0
            float r4 = r4 / r0
            return r4
    }

    public float getDroppedFramesRate() {
            r4 = this;
            long r0 = r4.getTotalPlayTimeMs()
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 != 0) goto Lc
            r4 = 0
            return r4
        Lc:
            long r2 = r4.totalDroppedFrames
            float r4 = (float) r2
            r2 = 1148846080(0x447a0000, float:1000.0)
            float r4 = r4 * r2
            float r0 = (float) r0
            float r4 = r4 / r0
            return r4
    }

    public float getEndedRatio() {
            r1 = this;
            int r0 = r1.foregroundPlaybackCount
            if (r0 != 0) goto L6
            r1 = 0
            return r1
        L6:
            int r1 = r1.endedCount
            float r1 = (float) r1
            float r0 = (float) r0
            float r1 = r1 / r0
            return r1
    }

    public float getFatalErrorRate() {
            r4 = this;
            long r0 = r4.getTotalPlayTimeMs()
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 != 0) goto Lc
            r4 = 0
            return r4
        Lc:
            int r4 = r4.fatalErrorCount
            float r4 = (float) r4
            r2 = 1148846080(0x447a0000, float:1000.0)
            float r4 = r4 * r2
            float r0 = (float) r0
            float r4 = r4 / r0
            return r4
    }

    public float getFatalErrorRatio() {
            r1 = this;
            int r0 = r1.foregroundPlaybackCount
            if (r0 != 0) goto L6
            r1 = 0
            return r1
        L6:
            int r1 = r1.fatalErrorPlaybackCount
            float r1 = (float) r1
            float r0 = (float) r0
            float r1 = r1 / r0
            return r1
    }

    public float getJoinTimeRatio() {
            r4 = this;
            long r0 = r4.getTotalPlayAndWaitTimeMs()
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 != 0) goto Lc
            r4 = 0
            return r4
        Lc:
            long r2 = r4.getTotalJoinTimeMs()
            float r4 = (float) r2
            float r0 = (float) r0
            float r4 = r4 / r0
            return r4
    }

    public int getMeanAudioFormatBitrate() {
            r4 = this;
            long r0 = r4.totalAudioFormatTimeMs
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 != 0) goto La
            r4 = -1
            return r4
        La:
            long r2 = r4.totalAudioFormatBitrateTimeProduct
            long r2 = r2 / r0
            int r4 = (int) r2
            return r4
    }

    public int getMeanBandwidth() {
            r6 = this;
            long r0 = r6.totalBandwidthTimeMs
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 != 0) goto La
            r6 = -1
            return r6
        La:
            long r2 = r6.totalBandwidthBytes
            r4 = 8000(0x1f40, double:3.9525E-320)
            long r2 = r2 * r4
            long r2 = r2 / r0
            int r6 = (int) r2
            return r6
    }

    public long getMeanElapsedTimeMs() {
            r4 = this;
            int r0 = r4.playbackCount
            if (r0 != 0) goto La
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            return r0
        La:
            long r0 = r4.getTotalElapsedTimeMs()
            int r4 = r4.playbackCount
            long r2 = (long) r4
            long r0 = r0 / r2
            return r0
    }

    public int getMeanInitialAudioFormatBitrate() {
            r5 = this;
            int r0 = r5.initialAudioFormatBitrateCount
            if (r0 != 0) goto L6
            r5 = -1
            return r5
        L6:
            long r1 = r5.totalInitialAudioFormatBitrate
            long r3 = (long) r0
            long r1 = r1 / r3
            int r5 = (int) r1
            return r5
    }

    public int getMeanInitialVideoFormatBitrate() {
            r5 = this;
            int r0 = r5.initialVideoFormatBitrateCount
            if (r0 != 0) goto L6
            r5 = -1
            return r5
        L6:
            long r1 = r5.totalInitialVideoFormatBitrate
            long r3 = (long) r0
            long r1 = r1 / r3
            int r5 = (int) r1
            return r5
    }

    public int getMeanInitialVideoFormatHeight() {
            r1 = this;
            int r0 = r1.initialVideoFormatHeightCount
            if (r0 != 0) goto L6
            r1 = -1
            return r1
        L6:
            int r1 = r1.totalInitialVideoFormatHeight
            int r1 = r1 / r0
            return r1
    }

    public long getMeanJoinTimeMs() {
            r5 = this;
            int r0 = r5.validJoinTimeCount
            if (r0 != 0) goto La
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            return r0
        La:
            long r1 = r5.totalValidJoinTimeMs
            long r3 = (long) r0
            long r1 = r1 / r3
            return r1
    }

    public float getMeanNonFatalErrorCount() {
            r1 = this;
            int r0 = r1.foregroundPlaybackCount
            if (r0 != 0) goto L6
            r1 = 0
            return r1
        L6:
            int r1 = r1.nonFatalErrorCount
            float r1 = (float) r1
            float r0 = (float) r0
            float r1 = r1 / r0
            return r1
    }

    public float getMeanPauseBufferCount() {
            r1 = this;
            int r0 = r1.foregroundPlaybackCount
            if (r0 != 0) goto L6
            r1 = 0
            return r1
        L6:
            int r1 = r1.totalPauseBufferCount
            float r1 = (float) r1
            float r0 = (float) r0
            float r1 = r1 / r0
            return r1
    }

    public float getMeanPauseCount() {
            r1 = this;
            int r0 = r1.foregroundPlaybackCount
            if (r0 != 0) goto L6
            r1 = 0
            return r1
        L6:
            int r1 = r1.totalPauseCount
            float r1 = (float) r1
            float r0 = (float) r0
            float r1 = r1 / r0
            return r1
    }

    public long getMeanPausedTimeMs() {
            r4 = this;
            int r0 = r4.foregroundPlaybackCount
            if (r0 != 0) goto La
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            return r0
        La:
            long r0 = r4.getTotalPausedTimeMs()
            int r4 = r4.foregroundPlaybackCount
            long r2 = (long) r4
            long r0 = r0 / r2
            return r0
    }

    public long getMeanPlayAndWaitTimeMs() {
            r4 = this;
            int r0 = r4.foregroundPlaybackCount
            if (r0 != 0) goto La
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            return r0
        La:
            long r0 = r4.getTotalPlayAndWaitTimeMs()
            int r4 = r4.foregroundPlaybackCount
            long r2 = (long) r4
            long r0 = r0 / r2
            return r0
    }

    public long getMeanPlayTimeMs() {
            r4 = this;
            int r0 = r4.foregroundPlaybackCount
            if (r0 != 0) goto La
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            return r0
        La:
            long r0 = r4.getTotalPlayTimeMs()
            int r4 = r4.foregroundPlaybackCount
            long r2 = (long) r4
            long r0 = r0 / r2
            return r0
    }

    public float getMeanRebufferCount() {
            r1 = this;
            int r0 = r1.foregroundPlaybackCount
            if (r0 != 0) goto L6
            r1 = 0
            return r1
        L6:
            int r1 = r1.totalRebufferCount
            float r1 = (float) r1
            float r0 = (float) r0
            float r1 = r1 / r0
            return r1
    }

    public long getMeanRebufferTimeMs() {
            r4 = this;
            int r0 = r4.foregroundPlaybackCount
            if (r0 != 0) goto La
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            return r0
        La:
            long r0 = r4.getTotalRebufferTimeMs()
            int r4 = r4.foregroundPlaybackCount
            long r2 = (long) r4
            long r0 = r0 / r2
            return r0
    }

    public float getMeanSeekCount() {
            r1 = this;
            int r0 = r1.foregroundPlaybackCount
            if (r0 != 0) goto L6
            r1 = 0
            return r1
        L6:
            int r1 = r1.totalSeekCount
            float r1 = (float) r1
            float r0 = (float) r0
            float r1 = r1 / r0
            return r1
    }

    public long getMeanSeekTimeMs() {
            r4 = this;
            int r0 = r4.foregroundPlaybackCount
            if (r0 != 0) goto La
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            return r0
        La:
            long r0 = r4.getTotalSeekTimeMs()
            int r4 = r4.foregroundPlaybackCount
            long r2 = (long) r4
            long r0 = r0 / r2
            return r0
    }

    public long getMeanSingleRebufferTimeMs() {
            r4 = this;
            int r0 = r4.totalRebufferCount
            if (r0 != 0) goto La
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            return r0
        La:
            r0 = 6
            long r0 = r4.getPlaybackStateDurationMs(r0)
            r2 = 7
            long r2 = r4.getPlaybackStateDurationMs(r2)
            long r2 = r2 + r0
            int r4 = r4.totalRebufferCount
            long r0 = (long) r4
            long r2 = r2 / r0
            return r2
    }

    public long getMeanSingleSeekTimeMs() {
            r4 = this;
            int r0 = r4.totalSeekCount
            if (r0 != 0) goto La
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            return r0
        La:
            long r0 = r4.getTotalSeekTimeMs()
            int r4 = r4.totalSeekCount
            long r2 = (long) r4
            long r0 = r0 / r2
            return r0
    }

    public float getMeanTimeBetweenFatalErrors() {
            r1 = this;
            r0 = 1065353216(0x3f800000, float:1.0)
            float r1 = r1.getFatalErrorRate()
            float r0 = r0 / r1
            return r0
    }

    public float getMeanTimeBetweenNonFatalErrors() {
            r1 = this;
            r0 = 1065353216(0x3f800000, float:1.0)
            float r1 = r1.getNonFatalErrorRate()
            float r0 = r0 / r1
            return r0
    }

    public float getMeanTimeBetweenRebuffers() {
            r1 = this;
            r0 = 1065353216(0x3f800000, float:1.0)
            float r1 = r1.getRebufferRate()
            float r0 = r0 / r1
            return r0
    }

    public int getMeanVideoFormatBitrate() {
            r4 = this;
            long r0 = r4.totalVideoFormatBitrateTimeMs
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 != 0) goto La
            r4 = -1
            return r4
        La:
            long r2 = r4.totalVideoFormatBitrateTimeProduct
            long r2 = r2 / r0
            int r4 = (int) r2
            return r4
    }

    public int getMeanVideoFormatHeight() {
            r4 = this;
            long r0 = r4.totalVideoFormatHeightTimeMs
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 != 0) goto La
            r4 = -1
            return r4
        La:
            long r2 = r4.totalVideoFormatHeightTimeProduct
            long r2 = r2 / r0
            int r4 = (int) r2
            return r4
    }

    public long getMeanWaitTimeMs() {
            r4 = this;
            int r0 = r4.foregroundPlaybackCount
            if (r0 != 0) goto La
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            return r0
        La:
            long r0 = r4.getTotalWaitTimeMs()
            int r4 = r4.foregroundPlaybackCount
            long r2 = (long) r4
            long r0 = r0 / r2
            return r0
    }

    public long getMediaTimeMsAtRealtimeMs(long r12) {
            r11 = this;
            java.util.List<long[]> r0 = r11.mediaTimeHistory
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Le
            r11 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            return r11
        Le:
            r0 = 0
            r1 = r0
        L10:
            java.util.List<long[]> r2 = r11.mediaTimeHistory
            int r2 = r2.size()
            if (r1 >= r2) goto L29
            java.util.List<long[]> r2 = r11.mediaTimeHistory
            java.lang.Object r2 = r2.get(r1)
            long[] r2 = (long[]) r2
            r2 = r2[r0]
            int r2 = (r2 > r12 ? 1 : (r2 == r12 ? 0 : -1))
            if (r2 > 0) goto L29
            int r1 = r1 + 1
            goto L10
        L29:
            r2 = 1
            if (r1 != 0) goto L37
            java.util.List<long[]> r11 = r11.mediaTimeHistory
            java.lang.Object r11 = r11.get(r0)
            long[] r11 = (long[]) r11
            r11 = r11[r2]
            return r11
        L37:
            java.util.List<long[]> r3 = r11.mediaTimeHistory
            int r3 = r3.size()
            if (r1 != r3) goto L4a
            java.util.List<long[]> r11 = r11.mediaTimeHistory
            java.lang.Object r11 = J3.C1366x.b(r2, r11)
            long[] r11 = (long[]) r11
            r11 = r11[r2]
            return r11
        L4a:
            java.util.List<long[]> r3 = r11.mediaTimeHistory
            int r4 = r1 + (-1)
            java.lang.Object r3 = r3.get(r4)
            long[] r3 = (long[]) r3
            r5 = r3[r0]
            java.util.List<long[]> r3 = r11.mediaTimeHistory
            java.lang.Object r3 = r3.get(r4)
            long[] r3 = (long[]) r3
            r3 = r3[r2]
            java.util.List<long[]> r7 = r11.mediaTimeHistory
            java.lang.Object r7 = r7.get(r1)
            long[] r7 = (long[]) r7
            r7 = r7[r0]
            java.util.List<long[]> r11 = r11.mediaTimeHistory
            java.lang.Object r11 = r11.get(r1)
            long[] r11 = (long[]) r11
            r0 = r11[r2]
            long r7 = r7 - r5
            r9 = 0
            int r11 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r11 != 0) goto L7c
            return r3
        L7c:
            long r12 = r12 - r5
            float r11 = (float) r12
            float r12 = (float) r7
            float r11 = r11 / r12
            long r0 = r0 - r3
            float r12 = (float) r0
            float r12 = r12 * r11
            long r11 = (long) r12
            long r3 = r3 + r11
            return r3
    }

    public float getNonFatalErrorRate() {
            r4 = this;
            long r0 = r4.getTotalPlayTimeMs()
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 != 0) goto Lc
            r4 = 0
            return r4
        Lc:
            int r4 = r4.nonFatalErrorCount
            float r4 = (float) r4
            r2 = 1148846080(0x447a0000, float:1000.0)
            float r4 = r4 * r2
            float r0 = (float) r0
            float r4 = r4 / r0
            return r4
    }

    public int getPlaybackStateAtTime(long r5) {
            r4 = this;
            java.util.List<android.util.Pair<com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime, java.lang.Integer>> r4 = r4.playbackStateHistory
            java.util.Iterator r4 = r4.iterator()
            r0 = 0
        L7:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L27
            java.lang.Object r1 = r4.next()
            android.util.Pair r1 = (android.util.Pair) r1
            java.lang.Object r2 = r1.first
            com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime r2 = (com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime) r2
            long r2 = r2.realtimeMs
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 <= 0) goto L1e
            goto L27
        L1e:
            java.lang.Object r0 = r1.second
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            goto L7
        L27:
            return r0
    }

    public long getPlaybackStateDurationMs(int r1) {
            r0 = this;
            long[] r0 = r0.playbackStateDurationsMs
            r0 = r0[r1]
            return r0
    }

    public float getRebufferRate() {
            r4 = this;
            long r0 = r4.getTotalPlayTimeMs()
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 != 0) goto Lc
            r4 = 0
            return r4
        Lc:
            int r4 = r4.totalRebufferCount
            float r4 = (float) r4
            r2 = 1148846080(0x447a0000, float:1000.0)
            float r4 = r4 * r2
            float r0 = (float) r0
            float r4 = r4 / r0
            return r4
    }

    public float getRebufferTimeRatio() {
            r4 = this;
            long r0 = r4.getTotalPlayAndWaitTimeMs()
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 != 0) goto Lc
            r4 = 0
            return r4
        Lc:
            long r2 = r4.getTotalRebufferTimeMs()
            float r4 = (float) r2
            float r0 = (float) r0
            float r4 = r4 / r0
            return r4
    }

    public float getSeekTimeRatio() {
            r4 = this;
            long r0 = r4.getTotalPlayAndWaitTimeMs()
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 != 0) goto Lc
            r4 = 0
            return r4
        Lc:
            long r2 = r4.getTotalSeekTimeMs()
            float r4 = (float) r2
            float r0 = (float) r0
            float r4 = r4 / r0
            return r4
    }

    public long getTotalElapsedTimeMs() {
            r5 = this;
            r0 = 0
            r2 = 0
        L3:
            r3 = 16
            if (r2 >= r3) goto Lf
            long[] r3 = r5.playbackStateDurationsMs
            r3 = r3[r2]
            long r0 = r0 + r3
            int r2 = r2 + 1
            goto L3
        Lf:
            return r0
    }

    public long getTotalJoinTimeMs() {
            r2 = this;
            r0 = 2
            long r0 = r2.getPlaybackStateDurationMs(r0)
            return r0
    }

    public long getTotalPausedTimeMs() {
            r4 = this;
            r0 = 4
            long r0 = r4.getPlaybackStateDurationMs(r0)
            r2 = 7
            long r2 = r4.getPlaybackStateDurationMs(r2)
            long r2 = r2 + r0
            return r2
    }

    public long getTotalPlayAndWaitTimeMs() {
            r4 = this;
            long r0 = r4.getTotalPlayTimeMs()
            long r2 = r4.getTotalWaitTimeMs()
            long r2 = r2 + r0
            return r2
    }

    public long getTotalPlayTimeMs() {
            r2 = this;
            r0 = 3
            long r0 = r2.getPlaybackStateDurationMs(r0)
            return r0
    }

    public long getTotalRebufferTimeMs() {
            r2 = this;
            r0 = 6
            long r0 = r2.getPlaybackStateDurationMs(r0)
            return r0
    }

    public long getTotalSeekTimeMs() {
            r4 = this;
            r0 = 5
            long r0 = r4.getPlaybackStateDurationMs(r0)
            r2 = 8
            long r2 = r4.getPlaybackStateDurationMs(r2)
            long r2 = r2 + r0
            return r2
    }

    public long getTotalWaitTimeMs() {
            r4 = this;
            r0 = 2
            long r0 = r4.getPlaybackStateDurationMs(r0)
            r2 = 6
            long r2 = r4.getPlaybackStateDurationMs(r2)
            long r2 = r2 + r0
            r0 = 5
            long r0 = r4.getPlaybackStateDurationMs(r0)
            long r0 = r0 + r2
            r2 = 8
            long r2 = r4.getPlaybackStateDurationMs(r2)
            long r2 = r2 + r0
            return r2
    }

    public float getWaitTimeRatio() {
            r4 = this;
            long r0 = r4.getTotalPlayAndWaitTimeMs()
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 != 0) goto Lc
            r4 = 0
            return r4
        Lc:
            long r2 = r4.getTotalWaitTimeMs()
            float r4 = (float) r2
            float r0 = (float) r0
            float r4 = r4 / r0
            return r4
    }
}
