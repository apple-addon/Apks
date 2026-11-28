package com.google.android.exoplayer2.audio;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class AudioTrackPositionTracker {
    private static final long FORCE_RESET_WORKAROUND_TIMEOUT_MS = 200;
    private static final long MAX_AUDIO_TIMESTAMP_OFFSET_US = 5000000;
    private static final long MAX_LATENCY_US = 5000000;
    private static final int MAX_PLAYHEAD_OFFSET_COUNT = 10;
    private static final int MIN_LATENCY_SAMPLE_INTERVAL_US = 500000;
    private static final int MIN_PLAYHEAD_OFFSET_SAMPLE_INTERVAL_US = 30000;
    private static final int PLAYSTATE_PAUSED = 2;
    private static final int PLAYSTATE_PLAYING = 3;
    private static final int PLAYSTATE_STOPPED = 1;
    private static final long RAW_PLAYBACK_HEAD_POSITION_UPDATE_INTERVAL_MS = 5;
    private com.google.android.exoplayer2.audio.AudioTimestampPoller audioTimestampPoller;
    private android.media.AudioTrack audioTrack;
    private int bufferSize;
    private long bufferSizeUs;
    private long endPlaybackHeadPosition;
    private long forceResetWorkaroundTimeMs;
    private java.lang.reflect.Method getLatencyMethod;
    private boolean hasData;
    private boolean isOutputPcm;
    private long lastLatencySampleTimeUs;
    private long lastPlayheadSampleTimeUs;
    private long lastRawPlaybackHeadPositionSampleTimeMs;
    private long latencyUs;
    private final com.google.android.exoplayer2.audio.AudioTrackPositionTracker.Listener listener;
    private boolean needsPassthroughWorkarounds;
    private int nextPlayheadOffsetIndex;
    private int outputPcmFrameSize;
    private int outputSampleRate;
    private long passthroughWorkaroundPauseOffset;
    private int playheadOffsetCount;
    private final long[] playheadOffsets;
    private long rawPlaybackHeadPosition;
    private long rawPlaybackHeadWrapCount;
    private long smoothedPlayheadOffsetUs;
    private long stopPlaybackHeadPosition;
    private long stopTimestampUs;

    /* JADX INFO: compiled from: MusicApp */
    public interface Listener {
        void onInvalidLatency(long r1);

        void onPositionFramesMismatch(long r1, long r3, long r5, long r7);

        void onSystemTimeUsMismatch(long r1, long r3, long r5, long r7);

        void onUnderrun(int r1, long r2);
    }

    public AudioTrackPositionTracker(com.google.android.exoplayer2.audio.AudioTrackPositionTracker.Listener r3) {
            r2 = this;
            r2.<init>()
            java.lang.Object r3 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r3)
            com.google.android.exoplayer2.audio.AudioTrackPositionTracker$Listener r3 = (com.google.android.exoplayer2.audio.AudioTrackPositionTracker.Listener) r3
            r2.listener = r3
            int r3 = com.google.android.exoplayer2.util.Util.SDK_INT
            r0 = 18
            if (r3 < r0) goto L1c
            java.lang.Class<android.media.AudioTrack> r3 = android.media.AudioTrack.class
            java.lang.String r0 = "getLatency"
            r1 = 0
            java.lang.reflect.Method r3 = r3.getMethod(r0, r1)     // Catch: java.lang.NoSuchMethodException -> L1c
            r2.getLatencyMethod = r3     // Catch: java.lang.NoSuchMethodException -> L1c
        L1c:
            r3 = 10
            long[] r3 = new long[r3]
            r2.playheadOffsets = r3
            return
    }

    private boolean forceHasPendingData() {
            r4 = this;
            boolean r0 = r4.needsPassthroughWorkarounds
            if (r0 == 0) goto L1f
            android.media.AudioTrack r0 = r4.audioTrack
            java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
            android.media.AudioTrack r0 = (android.media.AudioTrack) r0
            int r0 = r0.getPlayState()
            r1 = 2
            if (r0 != r1) goto L1f
            long r0 = r4.getPlaybackHeadPosition()
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto L1f
            r4 = 1
            return r4
        L1f:
            r4 = 0
            return r4
    }

    private long framesToDurationUs(long r3) {
            r2 = this;
            r0 = 1000000(0xf4240, double:4.940656E-318)
            long r3 = r3 * r0
            int r2 = r2.outputSampleRate
            long r0 = (long) r2
            long r3 = r3 / r0
            return r3
    }

    private long getPlaybackHeadPosition() {
            r6 = this;
            long r0 = android.os.SystemClock.elapsedRealtime()
            long r2 = r6.stopTimestampUs
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 == 0) goto L25
            r4 = 1000(0x3e8, double:4.94E-321)
            long r0 = r0 * r4
            long r0 = r0 - r2
            int r2 = r6.outputSampleRate
            long r2 = (long) r2
            long r0 = r0 * r2
            r2 = 1000000(0xf4240, double:4.940656E-318)
            long r0 = r0 / r2
            long r2 = r6.endPlaybackHeadPosition
            long r4 = r6.stopPlaybackHeadPosition
            long r4 = r4 + r0
            long r0 = java.lang.Math.min(r2, r4)
            return r0
        L25:
            long r2 = r6.lastRawPlaybackHeadPositionSampleTimeMs
            long r2 = r0 - r2
            r4 = 5
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 < 0) goto L34
            r6.updateRawPlaybackHeadPosition(r0)
            r6.lastRawPlaybackHeadPositionSampleTimeMs = r0
        L34:
            long r0 = r6.rawPlaybackHeadPosition
            long r2 = r6.rawPlaybackHeadWrapCount
            r6 = 32
            long r2 = r2 << r6
            long r0 = r0 + r2
            return r0
    }

    private long getPlaybackHeadPositionUs() {
            r2 = this;
            long r0 = r2.getPlaybackHeadPosition()
            long r0 = r2.framesToDurationUs(r0)
            return r0
    }

    private void maybePollAndCheckTimestamp(long r12, long r14) {
            r11 = this;
            com.google.android.exoplayer2.audio.AudioTimestampPoller r0 = r11.audioTimestampPoller
            java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
            com.google.android.exoplayer2.audio.AudioTimestampPoller r0 = (com.google.android.exoplayer2.audio.AudioTimestampPoller) r0
            boolean r1 = r0.maybePollTimestamp(r12)
            if (r1 != 0) goto Lf
            return
        Lf:
            long r5 = r0.getTimestampSystemTimeUs()
            long r3 = r0.getTimestampPositionFrames()
            long r1 = r5 - r12
            long r1 = java.lang.Math.abs(r1)
            r7 = 5000000(0x4c4b40, double:2.470328E-317)
            int r1 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r1 <= 0) goto L2f
            com.google.android.exoplayer2.audio.AudioTrackPositionTracker$Listener r2 = r11.listener
            r7 = r12
            r9 = r14
            r2.onSystemTimeUsMismatch(r3, r5, r7, r9)
            r0.rejectTimestamp()
            return
        L2f:
            r9 = r7
            r7 = r12
            r12 = r9
            r9 = r14
            long r14 = r11.framesToDurationUs(r3)
            long r14 = r14 - r9
            long r14 = java.lang.Math.abs(r14)
            int r12 = (r14 > r12 ? 1 : (r14 == r12 ? 0 : -1))
            if (r12 <= 0) goto L49
            com.google.android.exoplayer2.audio.AudioTrackPositionTracker$Listener r2 = r11.listener
            r2.onPositionFramesMismatch(r3, r5, r7, r9)
            r0.rejectTimestamp()
            return
        L49:
            r0.acceptTimestamp()
            return
    }

    private void maybeSampleSyncParams() {
            r12 = this;
            long r0 = r12.getPlaybackHeadPositionUs()
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto Lb
            goto L4e
        Lb:
            long r4 = java.lang.System.nanoTime()
            r6 = 1000(0x3e8, double:4.94E-321)
            long r4 = r4 / r6
            long r6 = r12.lastPlayheadSampleTimeUs
            long r6 = r4 - r6
            r8 = 30000(0x7530, double:1.4822E-319)
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 < 0) goto L4a
            long[] r6 = r12.playheadOffsets
            int r7 = r12.nextPlayheadOffsetIndex
            long r8 = r0 - r4
            r6[r7] = r8
            int r7 = r7 + 1
            r6 = 10
            int r7 = r7 % r6
            r12.nextPlayheadOffsetIndex = r7
            int r7 = r12.playheadOffsetCount
            if (r7 >= r6) goto L33
            int r7 = r7 + 1
            r12.playheadOffsetCount = r7
        L33:
            r12.lastPlayheadSampleTimeUs = r4
            r12.smoothedPlayheadOffsetUs = r2
            r2 = 0
        L38:
            int r3 = r12.playheadOffsetCount
            if (r2 >= r3) goto L4a
            long r6 = r12.smoothedPlayheadOffsetUs
            long[] r8 = r12.playheadOffsets
            r8 = r8[r2]
            long r10 = (long) r3
            long r8 = r8 / r10
            long r8 = r8 + r6
            r12.smoothedPlayheadOffsetUs = r8
            int r2 = r2 + 1
            goto L38
        L4a:
            boolean r2 = r12.needsPassthroughWorkarounds
            if (r2 == 0) goto L4f
        L4e:
            return
        L4f:
            r12.maybePollAndCheckTimestamp(r4, r0)
            r12.maybeUpdateLatency(r4)
            return
    }

    private void maybeUpdateLatency(long r7) {
            r6 = this;
            boolean r0 = r6.isOutputPcm
            if (r0 == 0) goto L51
            java.lang.reflect.Method r0 = r6.getLatencyMethod
            if (r0 == 0) goto L51
            long r1 = r6.lastLatencySampleTimeUs
            long r1 = r7 - r1
            r3 = 500000(0x7a120, double:2.47033E-318)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 < 0) goto L51
            android.media.AudioTrack r1 = r6.audioTrack     // Catch: java.lang.Exception -> L4c
            java.lang.Object r1 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r1)     // Catch: java.lang.Exception -> L4c
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch: java.lang.Exception -> L4c
            java.lang.Object r0 = r0.invoke(r1, r2)     // Catch: java.lang.Exception -> L4c
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch: java.lang.Exception -> L4c
            java.lang.Object r0 = com.google.android.exoplayer2.util.Util.castNonNull(r0)     // Catch: java.lang.Exception -> L4c
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch: java.lang.Exception -> L4c
            int r0 = r0.intValue()     // Catch: java.lang.Exception -> L4c
            long r0 = (long) r0     // Catch: java.lang.Exception -> L4c
            r2 = 1000(0x3e8, double:4.94E-321)
            long r0 = r0 * r2
            long r2 = r6.bufferSizeUs     // Catch: java.lang.Exception -> L4c
            long r0 = r0 - r2
            r6.latencyUs = r0     // Catch: java.lang.Exception -> L4c
            r2 = 0
            long r0 = java.lang.Math.max(r0, r2)     // Catch: java.lang.Exception -> L4c
            r6.latencyUs = r0     // Catch: java.lang.Exception -> L4c
            r4 = 5000000(0x4c4b40, double:2.470328E-317)
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r4 <= 0) goto L4f
            com.google.android.exoplayer2.audio.AudioTrackPositionTracker$Listener r4 = r6.listener     // Catch: java.lang.Exception -> L4c
            r4.onInvalidLatency(r0)     // Catch: java.lang.Exception -> L4c
            r6.latencyUs = r2     // Catch: java.lang.Exception -> L4c
            goto L4f
        L4c:
            r0 = 0
            r6.getLatencyMethod = r0
        L4f:
            r6.lastLatencySampleTimeUs = r7
        L51:
            return
    }

    private static boolean needsPassthroughWorkarounds(int r2) {
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r1 = 23
            if (r0 >= r1) goto Le
            r0 = 5
            if (r2 == r0) goto Lc
            r0 = 6
            if (r2 != r0) goto Le
        Lc:
            r2 = 1
            return r2
        Le:
            r2 = 0
            return r2
    }

    private void resetSyncParams() {
            r3 = this;
            r0 = 0
            r3.smoothedPlayheadOffsetUs = r0
            r2 = 0
            r3.playheadOffsetCount = r2
            r3.nextPlayheadOffsetIndex = r2
            r3.lastPlayheadSampleTimeUs = r0
            return
    }

    private void updateRawPlaybackHeadPosition(long r11) {
            r10 = this;
            android.media.AudioTrack r0 = r10.audioTrack
            java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
            android.media.AudioTrack r0 = (android.media.AudioTrack) r0
            int r1 = r0.getPlayState()
            r2 = 1
            if (r1 != r2) goto L10
            goto L4f
        L10:
            int r0 = r0.getPlaybackHeadPosition()
            long r2 = (long) r0
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r4
            boolean r0 = r10.needsPassthroughWorkarounds
            r4 = 0
            if (r0 == 0) goto L2f
            r0 = 2
            if (r1 != r0) goto L2c
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 != 0) goto L2c
            long r6 = r10.rawPlaybackHeadPosition
            r10.passthroughWorkaroundPauseOffset = r6
        L2c:
            long r6 = r10.passthroughWorkaroundPauseOffset
            long r2 = r2 + r6
        L2f:
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r6 = 29
            if (r0 > r6) goto L52
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r0 != 0) goto L50
            long r8 = r10.rawPlaybackHeadPosition
            int r0 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r0 <= 0) goto L50
            r0 = 3
            if (r1 != r0) goto L50
            long r0 = r10.forceResetWorkaroundTimeMs
            int r0 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r0 != 0) goto L4f
            r10.forceResetWorkaroundTimeMs = r11
        L4f:
            return
        L50:
            r10.forceResetWorkaroundTimeMs = r6
        L52:
            long r11 = r10.rawPlaybackHeadPosition
            int r11 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r11 <= 0) goto L5f
            long r11 = r10.rawPlaybackHeadWrapCount
            r0 = 1
            long r11 = r11 + r0
            r10.rawPlaybackHeadWrapCount = r11
        L5f:
            r10.rawPlaybackHeadPosition = r2
            return
    }

    public int getAvailableBufferSize(long r5) {
            r4 = this;
            long r0 = r4.getPlaybackHeadPosition()
            int r2 = r4.outputPcmFrameSize
            long r2 = (long) r2
            long r0 = r0 * r2
            long r5 = r5 - r0
            int r5 = (int) r5
            int r4 = r4.bufferSize
            int r4 = r4 - r5
            return r4
    }

    public long getCurrentPositionUs(boolean r6) {
            r5 = this;
            android.media.AudioTrack r0 = r5.audioTrack
            java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
            android.media.AudioTrack r0 = (android.media.AudioTrack) r0
            int r0 = r0.getPlayState()
            r1 = 3
            if (r0 != r1) goto L12
            r5.maybeSampleSyncParams()
        L12:
            long r0 = java.lang.System.nanoTime()
            r2 = 1000(0x3e8, double:4.94E-321)
            long r0 = r0 / r2
            com.google.android.exoplayer2.audio.AudioTimestampPoller r2 = r5.audioTimestampPoller
            java.lang.Object r2 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r2)
            com.google.android.exoplayer2.audio.AudioTimestampPoller r2 = (com.google.android.exoplayer2.audio.AudioTimestampPoller) r2
            boolean r3 = r2.hasTimestamp()
            if (r3 == 0) goto L3d
            long r3 = r2.getTimestampPositionFrames()
            long r5 = r5.framesToDurationUs(r3)
            boolean r3 = r2.isTimestampAdvancing()
            if (r3 != 0) goto L36
            return r5
        L36:
            long r2 = r2.getTimestampSystemTimeUs()
            long r0 = r0 - r2
            long r0 = r0 + r5
            return r0
        L3d:
            int r2 = r5.playheadOffsetCount
            if (r2 != 0) goto L46
            long r0 = r5.getPlaybackHeadPositionUs()
            goto L49
        L46:
            long r2 = r5.smoothedPlayheadOffsetUs
            long r0 = r0 + r2
        L49:
            if (r6 != 0) goto L4e
            long r5 = r5.latencyUs
            long r0 = r0 - r5
        L4e:
            return r0
    }

    public void handleEndOfStream(long r5) {
            r4 = this;
            long r0 = r4.getPlaybackHeadPosition()
            r4.stopPlaybackHeadPosition = r0
            long r0 = android.os.SystemClock.elapsedRealtime()
            r2 = 1000(0x3e8, double:4.94E-321)
            long r0 = r0 * r2
            r4.stopTimestampUs = r0
            r4.endPlaybackHeadPosition = r5
            return
    }

    public boolean hasPendingData(long r3) {
            r2 = this;
            long r0 = r2.getPlaybackHeadPosition()
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 > 0) goto L11
            boolean r2 = r2.forceHasPendingData()
            if (r2 == 0) goto Lf
            goto L11
        Lf:
            r2 = 0
            return r2
        L11:
            r2 = 1
            return r2
    }

    public boolean isPlaying() {
            r1 = this;
            android.media.AudioTrack r1 = r1.audioTrack
            java.lang.Object r1 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r1)
            android.media.AudioTrack r1 = (android.media.AudioTrack) r1
            int r1 = r1.getPlayState()
            r0 = 3
            if (r1 != r0) goto L11
            r1 = 1
            return r1
        L11:
            r1 = 0
            return r1
    }

    public boolean isStalled(long r5) {
            r4 = this;
            long r0 = r4.forceResetWorkaroundTimeMs
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L20
            r0 = 0
            int r5 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r5 <= 0) goto L20
            long r5 = android.os.SystemClock.elapsedRealtime()
            long r0 = r4.forceResetWorkaroundTimeMs
            long r5 = r5 - r0
            r0 = 200(0xc8, double:9.9E-322)
            int r4 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r4 < 0) goto L20
            r4 = 1
            return r4
        L20:
            r4 = 0
            return r4
    }

    public boolean mayHandleBuffer(long r9) {
            r8 = this;
            android.media.AudioTrack r0 = r8.audioTrack
            java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
            android.media.AudioTrack r0 = (android.media.AudioTrack) r0
            int r0 = r0.getPlayState()
            boolean r1 = r8.needsPassthroughWorkarounds
            r2 = 1
            if (r1 == 0) goto L25
            r1 = 2
            r3 = 0
            if (r0 != r1) goto L18
            r8.hasData = r3
            return r3
        L18:
            if (r0 != r2) goto L25
            long r4 = r8.getPlaybackHeadPosition()
            r6 = 0
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 != 0) goto L25
            return r3
        L25:
            boolean r1 = r8.hasData
            boolean r9 = r8.hasPendingData(r9)
            r8.hasData = r9
            if (r1 == 0) goto L42
            if (r9 != 0) goto L42
            if (r0 == r2) goto L42
            com.google.android.exoplayer2.audio.AudioTrackPositionTracker$Listener r9 = r8.listener
            if (r9 == 0) goto L42
            int r10 = r8.bufferSize
            long r0 = r8.bufferSizeUs
            long r0 = com.google.android.exoplayer2.C.usToMs(r0)
            r9.onUnderrun(r10, r0)
        L42:
            return r2
    }

    public boolean pause() {
            r4 = this;
            r4.resetSyncParams()
            long r0 = r4.stopTimestampUs
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L1b
            com.google.android.exoplayer2.audio.AudioTimestampPoller r4 = r4.audioTimestampPoller
            java.lang.Object r4 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r4)
            com.google.android.exoplayer2.audio.AudioTimestampPoller r4 = (com.google.android.exoplayer2.audio.AudioTimestampPoller) r4
            r4.reset()
            r4 = 1
            return r4
        L1b:
            r4 = 0
            return r4
    }

    public void reset() {
            r1 = this;
            r1.resetSyncParams()
            r0 = 0
            r1.audioTrack = r0
            r1.audioTimestampPoller = r0
            return
    }

    public void setAudioTrack(android.media.AudioTrack r3, int r4, int r5, int r6) {
            r2 = this;
            r2.audioTrack = r3
            r2.outputPcmFrameSize = r5
            r2.bufferSize = r6
            com.google.android.exoplayer2.audio.AudioTimestampPoller r0 = new com.google.android.exoplayer2.audio.AudioTimestampPoller
            r0.<init>(r3)
            r2.audioTimestampPoller = r0
            int r3 = r3.getSampleRate()
            r2.outputSampleRate = r3
            boolean r3 = needsPassthroughWorkarounds(r4)
            r2.needsPassthroughWorkarounds = r3
            boolean r3 = com.google.android.exoplayer2.util.Util.isEncodingLinearPcm(r4)
            r2.isOutputPcm = r3
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r3 == 0) goto L2d
            int r6 = r6 / r5
            long r3 = (long) r6
            long r3 = r2.framesToDurationUs(r3)
            goto L2e
        L2d:
            r3 = r0
        L2e:
            r2.bufferSizeUs = r3
            r3 = 0
            r2.rawPlaybackHeadPosition = r3
            r2.rawPlaybackHeadWrapCount = r3
            r2.passthroughWorkaroundPauseOffset = r3
            r5 = 0
            r2.hasData = r5
            r2.stopTimestampUs = r0
            r2.forceResetWorkaroundTimeMs = r0
            r2.latencyUs = r3
            return
    }

    public void start() {
            r0 = this;
            com.google.android.exoplayer2.audio.AudioTimestampPoller r0 = r0.audioTimestampPoller
            java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
            com.google.android.exoplayer2.audio.AudioTimestampPoller r0 = (com.google.android.exoplayer2.audio.AudioTimestampPoller) r0
            r0.reset()
            return
    }
}
