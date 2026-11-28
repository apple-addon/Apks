package com.google.android.exoplayer2.audio;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class DefaultAudioSink implements com.google.android.exoplayer2.audio.AudioSink {
    private static final int AC3_BUFFER_MULTIPLICATION_FACTOR = 2;
    private static final int BUFFER_MULTIPLICATION_FACTOR = 4;
    private static final int ERROR_BAD_VALUE = -2;
    private static final long MAX_BUFFER_DURATION_US = 750000;
    private static final long MIN_BUFFER_DURATION_US = 250000;
    private static final int MODE_STATIC = 0;
    private static final int MODE_STREAM = 1;
    private static final long PASSTHROUGH_BUFFER_DURATION_US = 250000;
    private static final int START_IN_SYNC = 1;
    private static final int START_NEED_SYNC = 2;
    private static final int START_NOT_SET = 0;
    private static final int STATE_INITIALIZED = 1;
    private static final java.lang.String TAG = "DefaultAudioSink";

    @android.annotation.SuppressLint({"InlinedApi"})
    private static final int WRITE_NON_BLOCKING = 1;
    public static boolean enablePreV21AudioSessionWorkaround = false;
    public static boolean failOnSpuriousAudioTimestamp = false;
    private com.google.android.exoplayer2.audio.AudioProcessor[] activeAudioProcessors;
    private com.google.android.exoplayer2.PlaybackParameters afterDrainPlaybackParameters;
    private com.google.android.exoplayer2.audio.AudioAttributes audioAttributes;
    private final com.google.android.exoplayer2.audio.AudioCapabilities audioCapabilities;
    private final com.google.android.exoplayer2.audio.DefaultAudioSink.AudioProcessorChain audioProcessorChain;
    private int audioSessionId;
    private final java.util.concurrent.ExecutorService audioSinkReleaseService;
    private android.media.AudioTrack audioTrack;
    private final com.google.android.exoplayer2.audio.AudioTrackPositionTracker audioTrackPositionTracker;
    private boolean audioTrackReconfiguring;
    private com.google.android.exoplayer2.audio.AuxEffectInfo auxEffectInfo;
    private java.nio.ByteBuffer avSyncHeader;
    private int bytesUntilNextAvSync;
    private final com.google.android.exoplayer2.audio.ChannelMappingAudioProcessor channelMappingAudioProcessor;
    private com.google.android.exoplayer2.audio.DefaultAudioSink.Configuration configuration;
    private int drainingAudioProcessorIndex;
    private final boolean enableConvertHighResIntPcmToFloat;
    private final boolean enableDelayOnAudioTrackReconfiguration;
    private int framesPerEncodedSample;
    private boolean handledEndOfStream;
    private java.nio.ByteBuffer inputBuffer;
    private android.media.AudioTrack keepSessionIdAudioTrack;
    private long lastFeedElapsedRealtimeMs;
    private com.google.android.exoplayer2.audio.AudioSink.Listener listener;
    private java.nio.ByteBuffer outputBuffer;
    private java.nio.ByteBuffer[] outputBuffers;
    private com.google.android.exoplayer2.audio.DefaultAudioSink.Configuration pendingConfiguration;
    private com.google.android.exoplayer2.PlaybackParameters playbackParameters;
    private final java.util.ArrayDeque<com.google.android.exoplayer2.audio.DefaultAudioSink.PlaybackParametersCheckpoint> playbackParametersCheckpoints;
    private long playbackParametersOffsetUs;
    private long playbackParametersPositionUs;
    private boolean playing;
    private byte[] preV21OutputBuffer;
    private int preV21OutputBufferOffset;
    private final android.os.ConditionVariable releasingConditionVariable;
    private int startMediaTimeState;
    private long startMediaTimeUs;
    private boolean stoppedAudioTrack;
    private long submittedEncodedFrames;
    private long submittedPcmBytes;
    private final com.google.android.exoplayer2.audio.AudioProcessor[] toFloatPcmAvailableAudioProcessors;
    private final com.google.android.exoplayer2.audio.AudioProcessor[] toIntPcmAvailableAudioProcessors;
    private final com.google.android.exoplayer2.audio.TrimmingAudioProcessor trimmingAudioProcessor;
    private boolean tunneling;
    private float volume;
    private long writtenEncodedFrames;
    private long writtenPcmBytes;


    /* JADX INFO: compiled from: MusicApp */
    public interface AudioProcessorChain {
        com.google.android.exoplayer2.PlaybackParameters applyPlaybackParameters(com.google.android.exoplayer2.PlaybackParameters r1);

        com.google.android.exoplayer2.audio.AudioProcessor[] getAudioProcessors();

        long getMediaDuration(long r1);

        long getSkippedOutputFrameCount();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class Configuration {
        public final com.google.android.exoplayer2.audio.AudioProcessor[] availableAudioProcessors;
        public final int bufferSize;
        public final boolean canApplyPlaybackParameters;
        public final int inputPcmFrameSize;
        public final int inputSampleRate;
        public final boolean isInputPcm;
        public final int outputChannelConfig;
        public final int outputEncoding;
        public final int outputPcmFrameSize;
        public final int outputSampleRate;
        public final boolean processingEnabled;

        public Configuration(boolean r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, boolean r9, boolean r10, com.google.android.exoplayer2.audio.AudioProcessor[] r11) {
                r0 = this;
                r0.<init>()
                r0.isInputPcm = r1
                r0.inputPcmFrameSize = r2
                r0.inputSampleRate = r3
                r0.outputPcmFrameSize = r4
                r0.outputSampleRate = r5
                r0.outputChannelConfig = r6
                r0.outputEncoding = r7
                if (r8 == 0) goto L14
                goto L18
            L14:
                int r8 = r0.getDefaultBufferSize()
            L18:
                r0.bufferSize = r8
                r0.processingEnabled = r9
                r0.canApplyPlaybackParameters = r10
                r0.availableAudioProcessors = r11
                return
        }

        @android.annotation.TargetApi(21)
        private android.media.AudioTrack createAudioTrackV21(boolean r7, com.google.android.exoplayer2.audio.AudioAttributes r8, int r9) {
                r6 = this;
                if (r7 == 0) goto L1d
                android.media.AudioAttributes$Builder r7 = new android.media.AudioAttributes$Builder
                r7.<init>()
                r8 = 3
                android.media.AudioAttributes$Builder r7 = r7.setContentType(r8)
                r8 = 16
                android.media.AudioAttributes$Builder r7 = r7.setFlags(r8)
                r8 = 1
                android.media.AudioAttributes$Builder r7 = r7.setUsage(r8)
                android.media.AudioAttributes r7 = r7.build()
            L1b:
                r1 = r7
                goto L22
            L1d:
                android.media.AudioAttributes r7 = r8.getAudioAttributesV21()
                goto L1b
            L22:
                android.media.AudioFormat$Builder r7 = new android.media.AudioFormat$Builder
                r7.<init>()
                int r8 = r6.outputChannelConfig
                android.media.AudioFormat$Builder r7 = r7.setChannelMask(r8)
                int r8 = r6.outputEncoding
                android.media.AudioFormat$Builder r7 = r7.setEncoding(r8)
                int r8 = r6.outputSampleRate
                android.media.AudioFormat$Builder r7 = r7.setSampleRate(r8)
                android.media.AudioFormat r2 = r7.build()
                android.media.AudioTrack r0 = new android.media.AudioTrack
                int r3 = r6.bufferSize
                if (r9 == 0) goto L45
            L43:
                r5 = r9
                goto L47
            L45:
                r9 = 0
                goto L43
            L47:
                r4 = 1
                r0.<init>(r1, r2, r3, r4, r5)
                return r0
        }

        private int getDefaultBufferSize() {
                r10 = this;
                boolean r0 = r10.isInputPcm
                r1 = 250000(0x3d090, double:1.235164E-318)
                if (r0 == 0) goto L3a
                int r0 = r10.outputSampleRate
                int r3 = r10.outputChannelConfig
                int r4 = r10.outputEncoding
                int r0 = android.media.AudioTrack.getMinBufferSize(r0, r3, r4)
                r3 = -2
                if (r0 == r3) goto L16
                r3 = 1
                goto L17
            L16:
                r3 = 0
            L17:
                com.google.android.exoplayer2.util.Assertions.checkState(r3)
                int r3 = r0 * 4
                long r1 = r10.durationUsToFrames(r1)
                int r1 = (int) r1
                int r2 = r10.outputPcmFrameSize
                int r1 = r1 * r2
                long r4 = (long) r0
                r6 = 750000(0xb71b0, double:3.70549E-318)
                long r6 = r10.durationUsToFrames(r6)
                int r10 = r10.outputPcmFrameSize
                long r8 = (long) r10
                long r6 = r6 * r8
                long r4 = java.lang.Math.max(r4, r6)
                int r10 = (int) r4
                int r10 = com.google.android.exoplayer2.util.Util.constrainValue(r3, r1, r10)
                return r10
            L3a:
                int r0 = r10.outputEncoding
                int r0 = com.google.android.exoplayer2.audio.DefaultAudioSink.access$1000(r0)
                int r10 = r10.outputEncoding
                r3 = 5
                if (r10 != r3) goto L47
                int r0 = r0 * 2
            L47:
                long r3 = (long) r0
                long r3 = r3 * r1
                r0 = 1000000(0xf4240, double:4.940656E-318)
                long r3 = r3 / r0
                int r10 = (int) r3
                return r10
        }

        public android.media.AudioTrack buildAudioTrack(boolean r11, com.google.android.exoplayer2.audio.AudioAttributes r12, int r13) throws com.google.android.exoplayer2.audio.AudioSink.InitializationException {
                r10 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "buildAudioTrack() called with: tunneling = ["
                r0.<init>(r1)
                r0.append(r11)
                java.lang.String r1 = "], audioAttributes = ["
                r0.append(r1)
                r0.append(r12)
                java.lang.String r1 = "], audioSessionId = ["
                r0.append(r1)
                r0.append(r13)
                java.lang.String r1 = "]"
                r0.append(r1)
                java.lang.String r0 = r0.toString()
                java.lang.String r1 = "DefaultAudioSink"
                com.google.android.exoplayer2.util.Log.d(r1, r0)
                int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
                r2 = 21
                if (r0 < r2) goto L33
                android.media.AudioTrack r11 = r10.createAudioTrackV21(r11, r12, r13)
                goto L5b
            L33:
                int r11 = r12.usage
                int r3 = com.google.android.exoplayer2.util.Util.getStreamTypeForAudioUsage(r11)
                if (r13 != 0) goto L4b
                android.media.AudioTrack r2 = new android.media.AudioTrack
                int r4 = r10.outputSampleRate
                int r5 = r10.outputChannelConfig
                int r6 = r10.outputEncoding
                int r7 = r10.bufferSize
                r8 = 1
                r2.<init>(r3, r4, r5, r6, r7, r8)
            L49:
                r11 = r2
                goto L5b
            L4b:
                android.media.AudioTrack r2 = new android.media.AudioTrack
                int r4 = r10.outputSampleRate
                int r5 = r10.outputChannelConfig
                int r6 = r10.outputEncoding
                int r7 = r10.bufferSize
                r8 = 1
                r9 = r13
                r2.<init>(r3, r4, r5, r6, r7, r8, r9)
                goto L49
            L5b:
                int r12 = r11.getState()
                r13 = 1
                if (r12 != r13) goto L63
                return r11
            L63:
                java.lang.String r13 = "buildAudioTrack() AudioTrack not initialized, calling release on AudioTrack"
                com.google.android.exoplayer2.util.Log.d(r1, r13)     // Catch: java.lang.Exception -> L6b
                r11.release()     // Catch: java.lang.Exception -> L6b
            L6b:
                com.google.android.exoplayer2.audio.AudioSink$InitializationException r11 = new com.google.android.exoplayer2.audio.AudioSink$InitializationException
                int r13 = r10.outputSampleRate
                int r0 = r10.outputChannelConfig
                int r10 = r10.bufferSize
                r11.<init>(r12, r13, r0, r10)
                throw r11
        }

        public boolean canReuseAudioTrack(com.google.android.exoplayer2.audio.DefaultAudioSink.Configuration r3) {
                r2 = this;
                int r0 = r3.outputEncoding
                int r1 = r2.outputEncoding
                if (r0 != r1) goto L14
                int r0 = r3.outputSampleRate
                int r1 = r2.outputSampleRate
                if (r0 != r1) goto L14
                int r3 = r3.outputChannelConfig
                int r2 = r2.outputChannelConfig
                if (r3 != r2) goto L14
                r2 = 1
                return r2
            L14:
                r2 = 0
                return r2
        }

        public long durationUsToFrames(long r3) {
                r2 = this;
                int r2 = r2.outputSampleRate
                long r0 = (long) r2
                long r3 = r3 * r0
                r0 = 1000000(0xf4240, double:4.940656E-318)
                long r3 = r3 / r0
                return r3
        }

        public long framesToDurationUs(long r3) {
                r2 = this;
                r0 = 1000000(0xf4240, double:4.940656E-318)
                long r3 = r3 * r0
                int r2 = r2.outputSampleRate
                long r0 = (long) r2
                long r3 = r3 / r0
                return r3
        }

        public long inputFramesToDurationUs(long r3) {
                r2 = this;
                r0 = 1000000(0xf4240, double:4.940656E-318)
                long r3 = r3 * r0
                int r2 = r2.inputSampleRate
                long r0 = (long) r2
                long r3 = r3 / r0
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class DefaultAudioProcessorChain implements com.google.android.exoplayer2.audio.DefaultAudioSink.AudioProcessorChain {
        private final com.google.android.exoplayer2.audio.AudioProcessor[] audioProcessors;
        private final com.google.android.exoplayer2.audio.SilenceSkippingAudioProcessor silenceSkippingAudioProcessor;
        private final com.google.android.exoplayer2.audio.SonicAudioProcessor sonicAudioProcessor;

        public DefaultAudioProcessorChain(com.google.android.exoplayer2.audio.AudioProcessor... r5) {
                r4 = this;
                r4.<init>()
                int r0 = r5.length
                r1 = 2
                int r0 = r0 + r1
                com.google.android.exoplayer2.audio.AudioProcessor[] r0 = new com.google.android.exoplayer2.audio.AudioProcessor[r0]
                r4.audioProcessors = r0
                com.google.android.exoplayer2.audio.SilenceSkippingAudioProcessor r2 = new com.google.android.exoplayer2.audio.SilenceSkippingAudioProcessor
                r2.<init>()
                r4.silenceSkippingAudioProcessor = r2
                com.google.android.exoplayer2.audio.SonicAudioProcessor r3 = new com.google.android.exoplayer2.audio.SonicAudioProcessor
                r3.<init>()
                r4.sonicAudioProcessor = r3
                r4 = 0
                r0[r4] = r2
                r2 = 1
                r0[r2] = r3
                int r2 = r5.length
                java.lang.System.arraycopy(r5, r4, r0, r1, r2)
                return
        }

        @Override // com.google.android.exoplayer2.audio.DefaultAudioSink.AudioProcessorChain
        public com.google.android.exoplayer2.PlaybackParameters applyPlaybackParameters(com.google.android.exoplayer2.PlaybackParameters r4) {
                r3 = this;
                com.google.android.exoplayer2.audio.SilenceSkippingAudioProcessor r0 = r3.silenceSkippingAudioProcessor
                boolean r1 = r4.skipSilence
                r0.setEnabled(r1)
                com.google.android.exoplayer2.PlaybackParameters r0 = new com.google.android.exoplayer2.PlaybackParameters
                com.google.android.exoplayer2.audio.SonicAudioProcessor r1 = r3.sonicAudioProcessor
                float r2 = r4.speed
                float r1 = r1.setSpeed(r2)
                com.google.android.exoplayer2.audio.SonicAudioProcessor r3 = r3.sonicAudioProcessor
                float r2 = r4.pitch
                float r3 = r3.setPitch(r2)
                boolean r4 = r4.skipSilence
                r0.<init>(r1, r3, r4)
                return r0
        }

        @Override // com.google.android.exoplayer2.audio.DefaultAudioSink.AudioProcessorChain
        public com.google.android.exoplayer2.audio.AudioProcessor[] getAudioProcessors() {
                r0 = this;
                com.google.android.exoplayer2.audio.AudioProcessor[] r0 = r0.audioProcessors
                return r0
        }

        @Override // com.google.android.exoplayer2.audio.DefaultAudioSink.AudioProcessorChain
        public long getMediaDuration(long r1) {
                r0 = this;
                com.google.android.exoplayer2.audio.SonicAudioProcessor r0 = r0.sonicAudioProcessor
                long r0 = r0.scaleDurationForSpeedup(r1)
                return r0
        }

        @Override // com.google.android.exoplayer2.audio.DefaultAudioSink.AudioProcessorChain
        public long getSkippedOutputFrameCount() {
                r2 = this;
                com.google.android.exoplayer2.audio.SilenceSkippingAudioProcessor r2 = r2.silenceSkippingAudioProcessor
                long r0 = r2.getSkippedFrames()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class InvalidAudioTrackTimestampException extends java.lang.RuntimeException {
        private InvalidAudioTrackTimestampException(java.lang.String r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        public /* synthetic */ InvalidAudioTrackTimestampException(java.lang.String r1, com.google.android.exoplayer2.audio.DefaultAudioSink.AnonymousClass1 r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class PlaybackParametersCheckpoint {
        private final long mediaTimeUs;
        private final com.google.android.exoplayer2.PlaybackParameters playbackParameters;
        private final long positionUs;

        private PlaybackParametersCheckpoint(com.google.android.exoplayer2.PlaybackParameters r1, long r2, long r4) {
                r0 = this;
                r0.<init>()
                r0.playbackParameters = r1
                r0.mediaTimeUs = r2
                r0.positionUs = r4
                return
        }

        public /* synthetic */ PlaybackParametersCheckpoint(com.google.android.exoplayer2.PlaybackParameters r1, long r2, long r4, com.google.android.exoplayer2.audio.DefaultAudioSink.AnonymousClass1 r6) {
                r0 = this;
                r0.<init>(r1, r2, r4)
                return
        }

        public static /* synthetic */ com.google.android.exoplayer2.PlaybackParameters access$100(com.google.android.exoplayer2.audio.DefaultAudioSink.PlaybackParametersCheckpoint r0) {
                com.google.android.exoplayer2.PlaybackParameters r0 = r0.playbackParameters
                return r0
        }

        public static /* synthetic */ long access$300(com.google.android.exoplayer2.audio.DefaultAudioSink.PlaybackParametersCheckpoint r2) {
                long r0 = r2.positionUs
                return r0
        }

        public static /* synthetic */ long access$400(com.google.android.exoplayer2.audio.DefaultAudioSink.PlaybackParametersCheckpoint r2) {
                long r0 = r2.mediaTimeUs
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class PositionTrackerListener implements com.google.android.exoplayer2.audio.AudioTrackPositionTracker.Listener {
        final /* synthetic */ com.google.android.exoplayer2.audio.DefaultAudioSink this$0;

        private PositionTrackerListener(com.google.android.exoplayer2.audio.DefaultAudioSink r1) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                return
        }

        public /* synthetic */ PositionTrackerListener(com.google.android.exoplayer2.audio.DefaultAudioSink r1, com.google.android.exoplayer2.audio.DefaultAudioSink.AnonymousClass1 r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        @Override // com.google.android.exoplayer2.audio.AudioTrackPositionTracker.Listener
        public void onInvalidLatency(long r2) {
                r1 = this;
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r0 = "Ignoring impossibly large audio latency: "
                r1.<init>(r0)
                r1.append(r2)
                java.lang.String r1 = r1.toString()
                java.lang.String r2 = "DefaultAudioSink"
                com.google.android.exoplayer2.util.Log.w(r2, r1)
                return
        }

        @Override // com.google.android.exoplayer2.audio.AudioTrackPositionTracker.Listener
        public void onPositionFramesMismatch(long r3, long r5, long r7, long r9) {
                r2 = this;
                java.lang.String r0 = "Spurious audio timestamp (frame position mismatch): "
                java.lang.String r1 = ", "
                java.lang.StringBuilder r3 = H.C1151a.g(r3, r0, r1)
                r3.append(r5)
                J3.B.c(r3, r1, r7, r1)
                r3.append(r9)
                r3.append(r1)
                com.google.android.exoplayer2.audio.DefaultAudioSink r4 = r2.this$0
                long r4 = com.google.android.exoplayer2.audio.DefaultAudioSink.access$500(r4)
                r3.append(r4)
                r3.append(r1)
                com.google.android.exoplayer2.audio.DefaultAudioSink r2 = r2.this$0
                long r4 = com.google.android.exoplayer2.audio.DefaultAudioSink.access$600(r2)
                r3.append(r4)
                java.lang.String r2 = r3.toString()
                boolean r3 = com.google.android.exoplayer2.audio.DefaultAudioSink.failOnSpuriousAudioTimestamp
                if (r3 != 0) goto L37
                java.lang.String r3 = "DefaultAudioSink"
                com.google.android.exoplayer2.util.Log.w(r3, r2)
                return
            L37:
                com.google.android.exoplayer2.audio.DefaultAudioSink$InvalidAudioTrackTimestampException r3 = new com.google.android.exoplayer2.audio.DefaultAudioSink$InvalidAudioTrackTimestampException
                r4 = 0
                r3.<init>(r2, r4)
                throw r3
        }

        @Override // com.google.android.exoplayer2.audio.AudioTrackPositionTracker.Listener
        public void onSystemTimeUsMismatch(long r3, long r5, long r7, long r9) {
                r2 = this;
                java.lang.String r0 = "Spurious audio timestamp (system clock mismatch): "
                java.lang.String r1 = ", "
                java.lang.StringBuilder r3 = H.C1151a.g(r3, r0, r1)
                r3.append(r5)
                J3.B.c(r3, r1, r7, r1)
                r3.append(r9)
                r3.append(r1)
                com.google.android.exoplayer2.audio.DefaultAudioSink r4 = r2.this$0
                long r4 = com.google.android.exoplayer2.audio.DefaultAudioSink.access$500(r4)
                r3.append(r4)
                r3.append(r1)
                com.google.android.exoplayer2.audio.DefaultAudioSink r2 = r2.this$0
                long r4 = com.google.android.exoplayer2.audio.DefaultAudioSink.access$600(r2)
                r3.append(r4)
                java.lang.String r2 = r3.toString()
                boolean r3 = com.google.android.exoplayer2.audio.DefaultAudioSink.failOnSpuriousAudioTimestamp
                if (r3 != 0) goto L37
                java.lang.String r3 = "DefaultAudioSink"
                com.google.android.exoplayer2.util.Log.w(r3, r2)
                return
            L37:
                com.google.android.exoplayer2.audio.DefaultAudioSink$InvalidAudioTrackTimestampException r3 = new com.google.android.exoplayer2.audio.DefaultAudioSink$InvalidAudioTrackTimestampException
                r4 = 0
                r3.<init>(r2, r4)
                throw r3
        }

        @Override // com.google.android.exoplayer2.audio.AudioTrackPositionTracker.Listener
        public void onUnderrun(int r11, long r12) {
                r10 = this;
                com.google.android.exoplayer2.audio.DefaultAudioSink r0 = r10.this$0
                com.google.android.exoplayer2.audio.AudioSink$Listener r0 = com.google.android.exoplayer2.audio.DefaultAudioSink.access$800(r0)
                if (r0 == 0) goto L1f
                long r0 = android.os.SystemClock.elapsedRealtime()
                com.google.android.exoplayer2.audio.DefaultAudioSink r2 = r10.this$0
                long r2 = com.google.android.exoplayer2.audio.DefaultAudioSink.access$900(r2)
                long r8 = r0 - r2
                com.google.android.exoplayer2.audio.DefaultAudioSink r10 = r10.this$0
                com.google.android.exoplayer2.audio.AudioSink$Listener r4 = com.google.android.exoplayer2.audio.DefaultAudioSink.access$800(r10)
                r5 = r11
                r6 = r12
                r4.onUnderrun(r5, r6, r8)
            L1f:
                return
        }
    }

    public DefaultAudioSink(com.google.android.exoplayer2.audio.AudioCapabilities r5, com.google.android.exoplayer2.audio.DefaultAudioSink.AudioProcessorChain r6, boolean r7, boolean r8) {
            r4 = this;
            r4.<init>()
            r4.audioCapabilities = r5
            java.lang.Object r5 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r6)
            com.google.android.exoplayer2.audio.DefaultAudioSink$AudioProcessorChain r5 = (com.google.android.exoplayer2.audio.DefaultAudioSink.AudioProcessorChain) r5
            r4.audioProcessorChain = r5
            r4.enableConvertHighResIntPcmToFloat = r7
            r4.enableDelayOnAudioTrackReconfiguration = r8
            android.os.ConditionVariable r5 = new android.os.ConditionVariable
            r7 = 1
            r5.<init>(r7)
            r4.releasingConditionVariable = r5
            com.google.android.exoplayer2.audio.AudioTrackPositionTracker r5 = new com.google.android.exoplayer2.audio.AudioTrackPositionTracker
            com.google.android.exoplayer2.audio.DefaultAudioSink$PositionTrackerListener r8 = new com.google.android.exoplayer2.audio.DefaultAudioSink$PositionTrackerListener
            r0 = 0
            r8.<init>(r4, r0)
            r5.<init>(r8)
            r4.audioTrackPositionTracker = r5
            com.google.android.exoplayer2.audio.ChannelMappingAudioProcessor r5 = new com.google.android.exoplayer2.audio.ChannelMappingAudioProcessor
            r5.<init>()
            r4.channelMappingAudioProcessor = r5
            com.google.android.exoplayer2.audio.TrimmingAudioProcessor r8 = new com.google.android.exoplayer2.audio.TrimmingAudioProcessor
            r8.<init>()
            r4.trimmingAudioProcessor = r8
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.google.android.exoplayer2.audio.ResamplingAudioProcessor r1 = new com.google.android.exoplayer2.audio.ResamplingAudioProcessor
            r1.<init>()
            r2 = 3
            com.google.android.exoplayer2.audio.BaseAudioProcessor[] r2 = new com.google.android.exoplayer2.audio.BaseAudioProcessor[r2]
            r3 = 0
            r2[r3] = r1
            r2[r7] = r5
            r5 = 2
            r2[r5] = r8
            java.util.Collections.addAll(r0, r2)
            com.google.android.exoplayer2.audio.AudioProcessor[] r5 = r6.getAudioProcessors()
            java.util.Collections.addAll(r0, r5)
            com.google.android.exoplayer2.audio.AudioProcessor[] r5 = new com.google.android.exoplayer2.audio.AudioProcessor[r3]
            java.lang.Object[] r5 = r0.toArray(r5)
            com.google.android.exoplayer2.audio.AudioProcessor[] r5 = (com.google.android.exoplayer2.audio.AudioProcessor[]) r5
            r4.toIntPcmAvailableAudioProcessors = r5
            com.google.android.exoplayer2.audio.FloatResamplingAudioProcessor r5 = new com.google.android.exoplayer2.audio.FloatResamplingAudioProcessor
            r5.<init>()
            com.google.android.exoplayer2.audio.AudioProcessor[] r6 = new com.google.android.exoplayer2.audio.AudioProcessor[r7]
            r6[r3] = r5
            r4.toFloatPcmAvailableAudioProcessors = r6
            r5 = 1065353216(0x3f800000, float:1.0)
            r4.volume = r5
            r4.startMediaTimeState = r3
            com.google.android.exoplayer2.audio.AudioAttributes r5 = com.google.android.exoplayer2.audio.AudioAttributes.DEFAULT
            r4.audioAttributes = r5
            r4.audioSessionId = r3
            com.google.android.exoplayer2.audio.AuxEffectInfo r5 = new com.google.android.exoplayer2.audio.AuxEffectInfo
            r6 = 0
            r5.<init>(r3, r6)
            r4.auxEffectInfo = r5
            com.google.android.exoplayer2.PlaybackParameters r5 = com.google.android.exoplayer2.PlaybackParameters.DEFAULT
            r4.playbackParameters = r5
            r5 = -1
            r4.drainingAudioProcessorIndex = r5
            com.google.android.exoplayer2.audio.AudioProcessor[] r5 = new com.google.android.exoplayer2.audio.AudioProcessor[r3]
            r4.activeAudioProcessors = r5
            java.nio.ByteBuffer[] r5 = new java.nio.ByteBuffer[r3]
            r4.outputBuffers = r5
            java.util.ArrayDeque r5 = new java.util.ArrayDeque
            r5.<init>()
            r4.playbackParametersCheckpoints = r5
            com.google.android.exoplayer2.audio.e r5 = new com.google.android.exoplayer2.audio.e
            r5.<init>()
            java.util.concurrent.ExecutorService r5 = java.util.concurrent.Executors.newFixedThreadPool(r7, r5)
            r4.audioSinkReleaseService = r5
            return
    }

    public DefaultAudioSink(com.google.android.exoplayer2.audio.AudioCapabilities r2, com.google.android.exoplayer2.audio.AudioProcessor[] r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0, r0)
            return
    }

    public DefaultAudioSink(com.google.android.exoplayer2.audio.AudioCapabilities r2, com.google.android.exoplayer2.audio.AudioProcessor[] r3, boolean r4, boolean r5) {
            r1 = this;
            com.google.android.exoplayer2.audio.DefaultAudioSink$DefaultAudioProcessorChain r0 = new com.google.android.exoplayer2.audio.DefaultAudioSink$DefaultAudioProcessorChain
            r0.<init>(r3)
            r1.<init>(r2, r0, r4, r5)
            return
    }

    public static /* synthetic */ java.lang.Thread a(java.lang.Runnable r0) {
            java.lang.Thread r0 = lambda$new$0(r0)
            return r0
    }

    public static /* synthetic */ int access$1000(int r0) {
            int r0 = getMaximumEncodedRateBytesPerSecond(r0)
            return r0
    }

    public static /* synthetic */ long access$500(com.google.android.exoplayer2.audio.DefaultAudioSink r2) {
            long r0 = r2.getSubmittedFrames()
            return r0
    }

    public static /* synthetic */ long access$600(com.google.android.exoplayer2.audio.DefaultAudioSink r2) {
            long r0 = r2.getWrittenFrames()
            return r0
    }

    public static /* synthetic */ com.google.android.exoplayer2.audio.AudioSink.Listener access$800(com.google.android.exoplayer2.audio.DefaultAudioSink r0) {
            com.google.android.exoplayer2.audio.AudioSink$Listener r0 = r0.listener
            return r0
    }

    public static /* synthetic */ long access$900(com.google.android.exoplayer2.audio.DefaultAudioSink r2) {
            long r0 = r2.lastFeedElapsedRealtimeMs
            return r0
    }

    private void applyAppleDelayIfNeeded() {
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "applyAppleDelayIfNeeded() enableDelay "
            r0.<init>(r1)
            boolean r1 = r4.enableDelayOnAudioTrackReconfiguration
            r0.append(r1)
            java.lang.String r1 = " audioTrackReconfiguring: "
            r0.append(r1)
            boolean r1 = r4.audioTrackReconfiguring
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "DefaultAudioSink"
            com.google.android.exoplayer2.util.Log.d(r1, r0)
            boolean r0 = r4.enableDelayOnAudioTrackReconfiguration
            if (r0 == 0) goto L3b
            boolean r0 = r4.audioTrackReconfiguring
            if (r0 == 0) goto L3b
            r0 = 0
            r4.audioTrackReconfiguring = r0
            java.lang.String r4 = "applyAppleDelayIfNeeded() delaying for audio track reconfiguration"
            com.google.android.exoplayer2.util.Log.d(r1, r4)
            r2 = 1000(0x3e8, double:4.94E-321)
            java.lang.Thread.sleep(r2)     // Catch: java.lang.InterruptedException -> L35
            return
        L35:
            r4 = move-exception
            java.lang.String r0 = "applyAppleDelayIfNeeded() Caught Exception: "
            com.google.android.exoplayer2.util.Log.e(r1, r0, r4)
        L3b:
            return
    }

    private void applyPlaybackParameters(com.google.android.exoplayer2.PlaybackParameters r8, long r9) {
            r7 = this;
            com.google.android.exoplayer2.audio.DefaultAudioSink$Configuration r0 = r7.configuration
            boolean r0 = r0.canApplyPlaybackParameters
            if (r0 == 0) goto Le
            com.google.android.exoplayer2.audio.DefaultAudioSink$AudioProcessorChain r0 = r7.audioProcessorChain
            com.google.android.exoplayer2.PlaybackParameters r8 = r0.applyPlaybackParameters(r8)
        Lc:
            r1 = r8
            goto L11
        Le:
            com.google.android.exoplayer2.PlaybackParameters r8 = com.google.android.exoplayer2.PlaybackParameters.DEFAULT
            goto Lc
        L11:
            java.util.ArrayDeque<com.google.android.exoplayer2.audio.DefaultAudioSink$PlaybackParametersCheckpoint> r8 = r7.playbackParametersCheckpoints
            com.google.android.exoplayer2.audio.DefaultAudioSink$PlaybackParametersCheckpoint r0 = new com.google.android.exoplayer2.audio.DefaultAudioSink$PlaybackParametersCheckpoint
            r2 = 0
            long r2 = java.lang.Math.max(r2, r9)
            com.google.android.exoplayer2.audio.DefaultAudioSink$Configuration r9 = r7.configuration
            long r4 = r7.getWrittenFrames()
            long r4 = r9.framesToDurationUs(r4)
            r6 = 0
            r0.<init>(r1, r2, r4, r6)
            r8.add(r0)
            r7.setupAudioProcessors()
            return
    }

    private long applySkipping(long r4) {
            r3 = this;
            com.google.android.exoplayer2.audio.DefaultAudioSink$Configuration r0 = r3.configuration
            com.google.android.exoplayer2.audio.DefaultAudioSink$AudioProcessorChain r3 = r3.audioProcessorChain
            long r1 = r3.getSkippedOutputFrameCount()
            long r0 = r0.framesToDurationUs(r1)
            long r4 = r4 + r0
            return r4
    }

    private long applySpeedup(long r6) {
            r5 = this;
            r0 = 0
        L1:
            java.util.ArrayDeque<com.google.android.exoplayer2.audio.DefaultAudioSink$PlaybackParametersCheckpoint> r1 = r5.playbackParametersCheckpoints
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L22
            java.util.ArrayDeque<com.google.android.exoplayer2.audio.DefaultAudioSink$PlaybackParametersCheckpoint> r1 = r5.playbackParametersCheckpoints
            java.lang.Object r1 = r1.getFirst()
            com.google.android.exoplayer2.audio.DefaultAudioSink$PlaybackParametersCheckpoint r1 = (com.google.android.exoplayer2.audio.DefaultAudioSink.PlaybackParametersCheckpoint) r1
            long r1 = com.google.android.exoplayer2.audio.DefaultAudioSink.PlaybackParametersCheckpoint.access$300(r1)
            int r1 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r1 < 0) goto L22
            java.util.ArrayDeque<com.google.android.exoplayer2.audio.DefaultAudioSink$PlaybackParametersCheckpoint> r0 = r5.playbackParametersCheckpoints
            java.lang.Object r0 = r0.remove()
            com.google.android.exoplayer2.audio.DefaultAudioSink$PlaybackParametersCheckpoint r0 = (com.google.android.exoplayer2.audio.DefaultAudioSink.PlaybackParametersCheckpoint) r0
            goto L1
        L22:
            if (r0 == 0) goto L39
            com.google.android.exoplayer2.PlaybackParameters r1 = com.google.android.exoplayer2.audio.DefaultAudioSink.PlaybackParametersCheckpoint.access$100(r0)
            r5.playbackParameters = r1
            long r1 = com.google.android.exoplayer2.audio.DefaultAudioSink.PlaybackParametersCheckpoint.access$300(r0)
            r5.playbackParametersPositionUs = r1
            long r0 = com.google.android.exoplayer2.audio.DefaultAudioSink.PlaybackParametersCheckpoint.access$400(r0)
            long r2 = r5.startMediaTimeUs
            long r0 = r0 - r2
            r5.playbackParametersOffsetUs = r0
        L39:
            com.google.android.exoplayer2.PlaybackParameters r0 = r5.playbackParameters
            float r0 = r0.speed
            r1 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L4a
            long r0 = r5.playbackParametersOffsetUs
            long r6 = r6 + r0
            long r0 = r5.playbackParametersPositionUs
            long r6 = r6 - r0
            return r6
        L4a:
            java.util.ArrayDeque<com.google.android.exoplayer2.audio.DefaultAudioSink$PlaybackParametersCheckpoint> r0 = r5.playbackParametersCheckpoints
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L5f
            long r0 = r5.playbackParametersOffsetUs
            com.google.android.exoplayer2.audio.DefaultAudioSink$AudioProcessorChain r2 = r5.audioProcessorChain
            long r3 = r5.playbackParametersPositionUs
            long r6 = r6 - r3
            long r5 = r2.getMediaDuration(r6)
        L5d:
            long r5 = r5 + r0
            return r5
        L5f:
            long r0 = r5.playbackParametersOffsetUs
            long r2 = r5.playbackParametersPositionUs
            long r6 = r6 - r2
            com.google.android.exoplayer2.PlaybackParameters r5 = r5.playbackParameters
            float r5 = r5.speed
            long r5 = com.google.android.exoplayer2.util.Util.getMediaDurationForPlayoutDuration(r6, r5)
            goto L5d
    }

    public static /* synthetic */ void b(com.google.android.exoplayer2.audio.DefaultAudioSink r0, android.media.AudioTrack r1) {
            r0.lambda$flush$1(r1)
            return
    }

    private android.util.Pair<java.lang.Boolean, java.lang.Integer> canDevicePlayRequestedSampleRate(android.media.AudioTrack r6) {
            r5 = this;
            android.media.AudioDeviceInfo r6 = r6.getRoutedDevice()
            java.lang.String r0 = "DefaultAudioSink"
            r1 = 0
            if (r6 != 0) goto L1a
            java.lang.String r5 = "Unable to get the routed device."
            com.google.android.exoplayer2.util.Log.w(r0, r5)
            android.util.Pair r5 = new android.util.Pair
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            r5.<init>(r6, r0)
            return r5
        L1a:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "RoutedDevice = "
            r2.<init>(r3)
            java.lang.String r3 = r6.toString()
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            com.google.android.exoplayer2.util.Log.i(r0, r2)
            int[] r6 = r6.getSampleRates()
            r0 = r1
            r2 = r0
            r3 = r2
        L36:
            int r4 = r6.length
            if (r0 >= r4) goto L4e
            if (r2 != 0) goto L46
            r2 = r6[r0]
            com.google.android.exoplayer2.audio.DefaultAudioSink$Configuration r4 = r5.configuration
            int r4 = r4.outputSampleRate
            if (r2 < r4) goto L45
            r2 = 1
            goto L46
        L45:
            r2 = r1
        L46:
            r4 = r6[r0]
            if (r3 >= r4) goto L4b
            r3 = r4
        L4b:
            int r0 = r0 + 1
            goto L36
        L4e:
            android.util.Pair r5 = new android.util.Pair
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r2)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r5.<init>(r6, r0)
            return r5
    }

    private boolean drainAudioProcessorsToEndOfStream() throws com.google.android.exoplayer2.audio.AudioSink.WriteException {
            r9 = this;
            int r0 = r9.drainingAudioProcessorIndex
            r1 = 1
            r2 = 0
            r3 = -1
            if (r0 != r3) goto L16
            com.google.android.exoplayer2.audio.DefaultAudioSink$Configuration r0 = r9.configuration
            boolean r0 = r0.processingEnabled
            if (r0 == 0) goto Lf
            r0 = r2
            goto L12
        Lf:
            com.google.android.exoplayer2.audio.AudioProcessor[] r0 = r9.activeAudioProcessors
            int r0 = r0.length
        L12:
            r9.drainingAudioProcessorIndex = r0
        L14:
            r0 = r1
            goto L17
        L16:
            r0 = r2
        L17:
            int r4 = r9.drainingAudioProcessorIndex
            com.google.android.exoplayer2.audio.AudioProcessor[] r5 = r9.activeAudioProcessors
            int r6 = r5.length
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r4 >= r6) goto L3a
            r4 = r5[r4]
            if (r0 == 0) goto L2a
            r4.queueEndOfStream()
        L2a:
            r9.processBuffers(r7)
            boolean r0 = r4.isEnded()
            if (r0 != 0) goto L34
            return r2
        L34:
            int r0 = r9.drainingAudioProcessorIndex
            int r0 = r0 + r1
            r9.drainingAudioProcessorIndex = r0
            goto L14
        L3a:
            java.nio.ByteBuffer r0 = r9.outputBuffer
            if (r0 == 0) goto L46
            r9.writeBuffer(r0, r7)
            java.nio.ByteBuffer r0 = r9.outputBuffer
            if (r0 == 0) goto L46
            return r2
        L46:
            r9.drainingAudioProcessorIndex = r3
            return r1
    }

    private void flushAudioProcessors() {
            r3 = this;
            r0 = 0
        L1:
            com.google.android.exoplayer2.audio.AudioProcessor[] r1 = r3.activeAudioProcessors
            int r2 = r1.length
            if (r0 >= r2) goto L16
            r1 = r1[r0]
            r1.flush()
            java.nio.ByteBuffer[] r2 = r3.outputBuffers
            java.nio.ByteBuffer r1 = r1.getOutput()
            r2[r0] = r1
            int r0 = r0 + 1
            goto L1
        L16:
            return
    }

    private static int getChannelConfig(int r2, boolean r3) {
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r1 = 28
            if (r0 > r1) goto L18
            if (r3 != 0) goto L18
            r1 = 7
            if (r2 != r1) goto Le
            r2 = 8
            goto L18
        Le:
            r1 = 3
            if (r2 == r1) goto L17
            r1 = 4
            if (r2 == r1) goto L17
            r1 = 5
            if (r2 != r1) goto L18
        L17:
            r2 = 6
        L18:
            r1 = 26
            if (r0 > r1) goto L2c
            java.lang.String r0 = "fugu"
            java.lang.String r1 = com.google.android.exoplayer2.util.Util.DEVICE
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L2c
            if (r3 != 0) goto L2c
            r3 = 1
            if (r2 != r3) goto L2c
            r2 = 2
        L2c:
            int r2 = com.google.android.exoplayer2.util.Util.getAudioTrackChannelConfig(r2)
            return r2
    }

    private static int getFramesPerEncodedSample(int r1, java.nio.ByteBuffer r2) {
            r0 = 14
            if (r1 == r0) goto L37
            r0 = 17
            if (r1 == r0) goto L32
            r0 = 18
            if (r1 == r0) goto L2d
            switch(r1) {
                case 5: goto L2d;
                case 6: goto L2d;
                case 7: goto L28;
                case 8: goto L28;
                case 9: goto L1b;
                default: goto Lf;
            }
        Lf:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r0 = "Unexpected audio encoding: "
            java.lang.String r1 = F9.c.a(r1, r0)
            r2.<init>(r1)
            throw r2
        L1b:
            int r1 = r2.position()
            byte r1 = r2.get(r1)
            int r1 = com.google.android.exoplayer2.extractor.MpegAudioHeader.getFrameSampleCount(r1)
            return r1
        L28:
            int r1 = com.google.android.exoplayer2.audio.DtsUtil.parseDtsAudioSampleCount(r2)
            return r1
        L2d:
            int r1 = com.google.android.exoplayer2.audio.Ac3Util.parseAc3SyncframeAudioSampleCount(r2)
            return r1
        L32:
            int r1 = com.google.android.exoplayer2.audio.Ac4Util.parseAc4SyncframeAudioSampleCount(r2)
            return r1
        L37:
            int r1 = com.google.android.exoplayer2.audio.Ac3Util.findTrueHdSyncframeOffset(r2)
            r0 = -1
            if (r1 != r0) goto L40
            r1 = 0
            return r1
        L40:
            int r1 = com.google.android.exoplayer2.audio.Ac3Util.parseTrueHdSyncframeAudioSampleCount(r2, r1)
            int r1 = r1 * 16
            return r1
    }

    private static int getMaximumEncodedRateBytesPerSecond(int r1) {
            r0 = 5
            if (r1 == r0) goto L34
            r0 = 6
            if (r1 == r0) goto L30
            r0 = 7
            if (r1 == r0) goto L2c
            r0 = 8
            if (r1 == r0) goto L28
            r0 = 14
            if (r1 == r0) goto L24
            r0 = 17
            if (r1 == r0) goto L20
            r0 = 18
            if (r1 != r0) goto L1a
            goto L30
        L1a:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            r1.<init>()
            throw r1
        L20:
            r1 = 336000(0x52080, float:4.70836E-40)
            return r1
        L24:
            r1 = 3062500(0x2ebae4, float:4.291477E-39)
            return r1
        L28:
            r1 = 2250000(0x225510, float:3.152922E-39)
            return r1
        L2c:
            r1 = 192000(0x2ee00, float:2.6905E-40)
            return r1
        L30:
            r1 = 768000(0xbb800, float:1.076197E-39)
            return r1
        L34:
            r1 = 80000(0x13880, float:1.12104E-40)
            return r1
    }

    private long getSubmittedFrames() {
            r5 = this;
            com.google.android.exoplayer2.audio.DefaultAudioSink$Configuration r0 = r5.configuration
            boolean r1 = r0.isInputPcm
            if (r1 == 0) goto Ld
            long r1 = r5.submittedPcmBytes
            int r5 = r0.inputPcmFrameSize
            long r3 = (long) r5
            long r1 = r1 / r3
            return r1
        Ld:
            long r0 = r5.submittedEncodedFrames
            return r0
    }

    private long getWrittenFrames() {
            r5 = this;
            com.google.android.exoplayer2.audio.DefaultAudioSink$Configuration r0 = r5.configuration
            boolean r1 = r0.isInputPcm
            if (r1 == 0) goto Ld
            long r1 = r5.writtenPcmBytes
            int r5 = r0.outputPcmFrameSize
            long r3 = (long) r5
            long r1 = r1 / r3
            return r1
        Ld:
            long r0 = r5.writtenEncodedFrames
            return r0
    }

    private void initialize(long r6) throws com.google.android.exoplayer2.audio.AudioSink.InitializationException {
            r5 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "initialize() called with: presentationTimeUs = ["
            r0.<init>(r1)
            r0.append(r6)
            java.lang.String r1 = "]"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "DefaultAudioSink"
            com.google.android.exoplayer2.util.Log.d(r1, r0)
            android.os.ConditionVariable r0 = r5.releasingConditionVariable
            r0.block()
            java.lang.String r0 = "initialize() ReleasingConditionVariable unblocked."
            com.google.android.exoplayer2.util.Log.d(r1, r0)
            r5.applyAppleDelayIfNeeded()
            com.google.android.exoplayer2.audio.DefaultAudioSink$Configuration r0 = r5.configuration
            java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
            com.google.android.exoplayer2.audio.DefaultAudioSink$Configuration r0 = (com.google.android.exoplayer2.audio.DefaultAudioSink.Configuration) r0
            boolean r2 = r5.tunneling
            com.google.android.exoplayer2.audio.AudioAttributes r3 = r5.audioAttributes
            int r4 = r5.audioSessionId
            android.media.AudioTrack r0 = r0.buildAudioTrack(r2, r3, r4)
            r5.audioTrack = r0
            com.google.android.exoplayer2.audio.AudioSink$Listener r2 = r5.listener
            if (r2 == 0) goto L5c
            android.util.Pair r0 = r5.canDevicePlayRequestedSampleRate(r0)
            java.lang.Object r2 = r0.first
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            java.lang.Object r0 = r0.second
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            if (r2 != 0) goto L5c
            com.google.android.exoplayer2.audio.AudioSink$Listener r2 = r5.listener
            com.google.android.exoplayer2.audio.DefaultAudioSink$Configuration r3 = r5.configuration
            int r3 = r3.outputSampleRate
            r2.onDeviceWithLowerSampleRate(r0, r3)
        L5c:
            android.media.AudioTrack r0 = r5.audioTrack
            int r0 = r0.getAudioSessionId()
            boolean r2 = com.google.android.exoplayer2.audio.DefaultAudioSink.enablePreV21AudioSessionWorkaround
            if (r2 == 0) goto L83
            int r2 = com.google.android.exoplayer2.util.Util.SDK_INT
            r3 = 21
            if (r2 >= r3) goto L83
            android.media.AudioTrack r2 = r5.keepSessionIdAudioTrack
            if (r2 == 0) goto L79
            int r2 = r2.getAudioSessionId()
            if (r0 == r2) goto L79
            r5.releaseKeepSessionIdAudioTrack()
        L79:
            android.media.AudioTrack r2 = r5.keepSessionIdAudioTrack
            if (r2 != 0) goto L83
            android.media.AudioTrack r2 = initializeKeepSessionIdAudioTrack(r0)
            r5.keepSessionIdAudioTrack = r2
        L83:
            int r2 = r5.audioSessionId
            if (r2 == r0) goto L90
            r5.audioSessionId = r0
            com.google.android.exoplayer2.audio.AudioSink$Listener r2 = r5.listener
            if (r2 == 0) goto L90
            r2.onAudioSessionId(r0)
        L90:
            com.google.android.exoplayer2.PlaybackParameters r0 = r5.playbackParameters
            r5.applyPlaybackParameters(r0, r6)
            com.google.android.exoplayer2.audio.AudioTrackPositionTracker r6 = r5.audioTrackPositionTracker
            android.media.AudioTrack r7 = r5.audioTrack
            com.google.android.exoplayer2.audio.DefaultAudioSink$Configuration r0 = r5.configuration
            int r2 = r0.outputEncoding
            int r3 = r0.outputPcmFrameSize
            int r0 = r0.bufferSize
            r6.setAudioTrack(r7, r2, r3, r0)
            r5.setVolumeInternal()
            com.google.android.exoplayer2.audio.AuxEffectInfo r6 = r5.auxEffectInfo
            int r6 = r6.effectId
            if (r6 == 0) goto Lbb
            android.media.AudioTrack r7 = r5.audioTrack
            r7.attachAuxEffect(r6)
            android.media.AudioTrack r6 = r5.audioTrack
            com.google.android.exoplayer2.audio.AuxEffectInfo r5 = r5.auxEffectInfo
            float r5 = r5.sendLevel
            r6.setAuxEffectSendLevel(r5)
        Lbb:
            java.lang.String r5 = "initialize() returned"
            com.google.android.exoplayer2.util.Log.d(r1, r5)
            return
    }

    private static android.media.AudioTrack initializeKeepSessionIdAudioTrack(int r8) {
            android.media.AudioTrack r0 = new android.media.AudioTrack
            r1 = 3
            r6 = 0
            r2 = 4000(0xfa0, float:5.605E-42)
            r3 = 4
            r4 = 2
            r5 = 2
            r7 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r0
    }

    private boolean isInitialized() {
            r0 = this;
            android.media.AudioTrack r0 = r0.audioTrack
            if (r0 == 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    private /* synthetic */ void lambda$flush$1(android.media.AudioTrack r4) {
            r3 = this;
            java.lang.String r0 = "flush() called END"
            java.lang.String r1 = "flush() called"
            java.lang.String r2 = "DefaultAudioSink_audioSinkReleaseServiceThread"
            com.google.android.exoplayer2.util.Log.d(r2, r1)
            r4.flush()     // Catch: java.lang.Throwable -> L1b
            r4.release()     // Catch: java.lang.Throwable -> L1b
            r3.applyAppleDelayIfNeeded()     // Catch: java.lang.Throwable -> L1b
            android.os.ConditionVariable r3 = r3.releasingConditionVariable
            r3.open()
            com.google.android.exoplayer2.util.Log.d(r2, r0)
            return
        L1b:
            r4 = move-exception
            android.os.ConditionVariable r3 = r3.releasingConditionVariable
            r3.open()
            com.google.android.exoplayer2.util.Log.d(r2, r0)
            throw r4
    }

    private static /* synthetic */ java.lang.Thread lambda$new$0(java.lang.Runnable r2) {
            java.lang.Thread r0 = new java.lang.Thread
            java.lang.String r1 = "AudioSinkReleaseServiceThread"
            r0.<init>(r2, r1)
            java.lang.Thread r2 = java.lang.Thread.currentThread()
            int r2 = r2.getPriority()
            r0.setPriority(r2)
            return r0
    }

    private void playPendingData() {
            r3 = this;
            boolean r0 = r3.stoppedAudioTrack
            if (r0 != 0) goto L18
            r0 = 1
            r3.stoppedAudioTrack = r0
            com.google.android.exoplayer2.audio.AudioTrackPositionTracker r0 = r3.audioTrackPositionTracker
            long r1 = r3.getWrittenFrames()
            r0.handleEndOfStream(r1)
            android.media.AudioTrack r0 = r3.audioTrack
            r0.stop()
            r0 = 0
            r3.bytesUntilNextAvSync = r0
        L18:
            return
    }

    private void processBuffers(long r6) throws com.google.android.exoplayer2.audio.AudioSink.WriteException {
            r5 = this;
            com.google.android.exoplayer2.audio.AudioProcessor[] r0 = r5.activeAudioProcessors
            int r0 = r0.length
            r1 = r0
        L4:
            if (r1 < 0) goto L3e
            if (r1 <= 0) goto Lf
            java.nio.ByteBuffer[] r2 = r5.outputBuffers
            int r3 = r1 + (-1)
            r2 = r2[r3]
            goto L16
        Lf:
            java.nio.ByteBuffer r2 = r5.inputBuffer
            if (r2 == 0) goto L14
            goto L16
        L14:
            java.nio.ByteBuffer r2 = com.google.android.exoplayer2.audio.AudioProcessor.EMPTY_BUFFER
        L16:
            if (r1 != r0) goto L1c
            r5.writeBuffer(r2, r6)
            goto L34
        L1c:
            com.google.android.exoplayer2.audio.AudioProcessor[] r3 = r5.activeAudioProcessors
            r3 = r3[r1]
            r3.queueInput(r2)
            java.nio.ByteBuffer r3 = r3.getOutput()
            java.nio.ByteBuffer[] r4 = r5.outputBuffers
            r4[r1] = r3
            boolean r3 = r3.hasRemaining()
            if (r3 == 0) goto L34
            int r1 = r1 + 1
            goto L4
        L34:
            boolean r2 = r2.hasRemaining()
            if (r2 == 0) goto L3b
            goto L3e
        L3b:
            int r1 = r1 + (-1)
            goto L4
        L3e:
            return
    }

    private void releaseKeepSessionIdAudioTrack() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "releaseKeepSessionIdAudioTrack() called. keepSessionIdAudioTrack: "
            r0.<init>(r1)
            android.media.AudioTrack r1 = r3.keepSessionIdAudioTrack
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "DefaultAudioSink"
            com.google.android.exoplayer2.util.Log.d(r1, r0)
            android.media.AudioTrack r0 = r3.keepSessionIdAudioTrack
            if (r0 != 0) goto L1a
            return
        L1a:
            r2 = 0
            r3.keepSessionIdAudioTrack = r2
            com.google.android.exoplayer2.audio.DefaultAudioSink$1 r2 = new com.google.android.exoplayer2.audio.DefaultAudioSink$1
            r2.<init>(r3, r0)
            r2.start()
            java.lang.String r3 = "releaseKeepSessionIdAudioTrack() returned."
            com.google.android.exoplayer2.util.Log.d(r1, r3)
            return
    }

    private void setVolumeInternal() {
            r2 = this;
            boolean r0 = r2.isInitialized()
            if (r0 != 0) goto L7
            return
        L7:
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r1 = 21
            if (r0 < r1) goto L15
            android.media.AudioTrack r0 = r2.audioTrack
            float r2 = r2.volume
            setVolumeInternalV21(r0, r2)
            return
        L15:
            android.media.AudioTrack r0 = r2.audioTrack
            float r2 = r2.volume
            setVolumeInternalV3(r0, r2)
            return
    }

    @android.annotation.TargetApi(21)
    private static void setVolumeInternalV21(android.media.AudioTrack r0, float r1) {
            r0.setVolume(r1)
            return
    }

    private static void setVolumeInternalV3(android.media.AudioTrack r0, float r1) {
            r0.setStereoVolume(r1, r1)
            return
    }

    private void setupAudioProcessors() {
            r6 = this;
            com.google.android.exoplayer2.audio.DefaultAudioSink$Configuration r0 = r6.configuration
            com.google.android.exoplayer2.audio.AudioProcessor[] r0 = r0.availableAudioProcessors
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            int r2 = r0.length
            r3 = 0
        Lb:
            if (r3 >= r2) goto L1f
            r4 = r0[r3]
            boolean r5 = r4.isActive()
            if (r5 == 0) goto L19
            r1.add(r4)
            goto L1c
        L19:
            r4.flush()
        L1c:
            int r3 = r3 + 1
            goto Lb
        L1f:
            int r0 = r1.size()
            com.google.android.exoplayer2.audio.AudioProcessor[] r2 = new com.google.android.exoplayer2.audio.AudioProcessor[r0]
            java.lang.Object[] r1 = r1.toArray(r2)
            com.google.android.exoplayer2.audio.AudioProcessor[] r1 = (com.google.android.exoplayer2.audio.AudioProcessor[]) r1
            r6.activeAudioProcessors = r1
            java.nio.ByteBuffer[] r0 = new java.nio.ByteBuffer[r0]
            r6.outputBuffers = r0
            r6.flushAudioProcessors()
            return
    }

    private void writeBuffer(java.nio.ByteBuffer r13, long r14) throws com.google.android.exoplayer2.audio.AudioSink.WriteException {
            r12 = this;
            boolean r0 = r12.stoppedAudioTrack
            if (r0 == 0) goto L6
            goto Lba
        L6:
            boolean r0 = r13.hasRemaining()
            if (r0 != 0) goto Le
            goto Lba
        Le:
            java.nio.ByteBuffer r0 = r12.outputBuffer
            r1 = 21
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L1f
            if (r0 != r13) goto L1a
            r0 = r2
            goto L1b
        L1a:
            r0 = r3
        L1b:
            com.google.android.exoplayer2.util.Assertions.checkArgument(r0)
            goto L42
        L1f:
            r12.outputBuffer = r13
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            if (r0 >= r1) goto L42
            int r0 = r13.remaining()
            byte[] r4 = r12.preV21OutputBuffer
            if (r4 == 0) goto L30
            int r4 = r4.length
            if (r4 >= r0) goto L34
        L30:
            byte[] r4 = new byte[r0]
            r12.preV21OutputBuffer = r4
        L34:
            int r4 = r13.position()
            byte[] r5 = r12.preV21OutputBuffer
            r13.get(r5, r3, r0)
            r13.position(r4)
            r12.preV21OutputBufferOffset = r3
        L42:
            int r9 = r13.remaining()
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            if (r0 >= r1) goto L73
            com.google.android.exoplayer2.audio.AudioTrackPositionTracker r14 = r12.audioTrackPositionTracker
            long r0 = r12.writtenPcmBytes
            int r14 = r14.getAvailableBufferSize(r0)
            if (r14 <= 0) goto L71
            int r14 = java.lang.Math.min(r9, r14)
            android.media.AudioTrack r15 = r12.audioTrack
            byte[] r0 = r12.preV21OutputBuffer
            int r1 = r12.preV21OutputBufferOffset
            int r3 = r15.write(r0, r1, r14)
            if (r3 <= 0) goto L71
            int r14 = r12.preV21OutputBufferOffset
            int r14 = r14 + r3
            r12.preV21OutputBufferOffset = r14
            int r14 = r13.position()
            int r14 = r14 + r3
            r13.position(r14)
        L71:
            r6 = r12
            goto L97
        L73:
            boolean r0 = r12.tunneling
            if (r0 == 0) goto L8f
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r14 > r0 ? 1 : (r14 == r0 ? 0 : -1))
            if (r0 == 0) goto L81
            goto L82
        L81:
            r2 = r3
        L82:
            com.google.android.exoplayer2.util.Assertions.checkState(r2)
            android.media.AudioTrack r7 = r12.audioTrack
            r6 = r12
            r8 = r13
            r10 = r14
            int r3 = r6.writeNonBlockingWithAvSyncV21(r7, r8, r9, r10)
            goto L97
        L8f:
            r6 = r12
            r8 = r13
            android.media.AudioTrack r12 = r6.audioTrack
            int r3 = writeNonBlockingV21(r12, r8, r9)
        L97:
            long r12 = android.os.SystemClock.elapsedRealtime()
            r6.lastFeedElapsedRealtimeMs = r12
            if (r3 < 0) goto Lbb
            com.google.android.exoplayer2.audio.DefaultAudioSink$Configuration r12 = r6.configuration
            boolean r12 = r12.isInputPcm
            if (r12 == 0) goto Lab
            long r13 = r6.writtenPcmBytes
            long r0 = (long) r3
            long r13 = r13 + r0
            r6.writtenPcmBytes = r13
        Lab:
            if (r3 != r9) goto Lba
            if (r12 != 0) goto Lb7
            long r12 = r6.writtenEncodedFrames
            int r14 = r6.framesPerEncodedSample
            long r14 = (long) r14
            long r12 = r12 + r14
            r6.writtenEncodedFrames = r12
        Lb7:
            r12 = 0
            r6.outputBuffer = r12
        Lba:
            return
        Lbb:
            com.google.android.exoplayer2.audio.AudioSink$WriteException r12 = new com.google.android.exoplayer2.audio.AudioSink$WriteException
            r12.<init>(r3)
            throw r12
    }

    @android.annotation.TargetApi(21)
    private static int writeNonBlockingV21(android.media.AudioTrack r1, java.nio.ByteBuffer r2, int r3) {
            r0 = 1
            int r1 = r1.write(r2, r3, r0)
            return r1
    }

    @android.annotation.TargetApi(21)
    private int writeNonBlockingWithAvSyncV21(android.media.AudioTrack r7, java.nio.ByteBuffer r8, int r9, long r10) {
            r6 = this;
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r1 = 26
            r2 = 1000(0x3e8, double:4.94E-321)
            if (r0 < r1) goto L12
            r6 = r7
            r7 = r8
            r8 = r9
            r9 = 1
            long r10 = r10 * r2
            int r6 = r6.write(r7, r8, r9, r10)
            return r6
        L12:
            r5 = r9
            r9 = r6
            r6 = r7
            r7 = r8
            r8 = r5
            java.nio.ByteBuffer r0 = r9.avSyncHeader
            if (r0 != 0) goto L30
            r0 = 16
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.allocate(r0)
            r9.avSyncHeader = r0
            java.nio.ByteOrder r1 = java.nio.ByteOrder.BIG_ENDIAN
            r0.order(r1)
            java.nio.ByteBuffer r0 = r9.avSyncHeader
            r1 = 1431633921(0x55550001, float:1.463725E13)
            r0.putInt(r1)
        L30:
            int r0 = r9.bytesUntilNextAvSync
            r1 = 0
            if (r0 != 0) goto L4a
            java.nio.ByteBuffer r0 = r9.avSyncHeader
            r4 = 4
            r0.putInt(r4, r8)
            java.nio.ByteBuffer r0 = r9.avSyncHeader
            r4 = 8
            long r10 = r10 * r2
            r0.putLong(r4, r10)
            java.nio.ByteBuffer r10 = r9.avSyncHeader
            r10.position(r1)
            r9.bytesUntilNextAvSync = r8
        L4a:
            java.nio.ByteBuffer r10 = r9.avSyncHeader
            int r10 = r10.remaining()
            if (r10 <= 0) goto L61
            java.nio.ByteBuffer r11 = r9.avSyncHeader
            r0 = 1
            int r11 = r6.write(r11, r10, r0)
            if (r11 >= 0) goto L5e
            r9.bytesUntilNextAvSync = r1
            return r11
        L5e:
            if (r11 >= r10) goto L61
            return r1
        L61:
            int r6 = writeNonBlockingV21(r6, r7, r8)
            if (r6 >= 0) goto L6a
            r9.bytesUntilNextAvSync = r1
            return r6
        L6a:
            int r7 = r9.bytesUntilNextAvSync
            int r7 = r7 - r6
            r9.bytesUntilNextAvSync = r7
            return r6
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void configure(int r19, int r20, int r21, int r22, int[] r23, int r24, int r25) throws com.google.android.exoplayer2.audio.AudioSink.ConfigurationException {
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r20
            int r3 = com.google.android.exoplayer2.util.Util.SDK_INT
            r4 = 21
            r5 = 0
            if (r3 >= r4) goto L1e
            r3 = 8
            if (r2 != r3) goto L1e
            if (r23 != 0) goto L1e
            r3 = 6
            int[] r4 = new int[r3]
            r6 = r5
        L17:
            if (r6 >= r3) goto L20
            r4[r6] = r6
            int r6 = r6 + 1
            goto L17
        L1e:
            r4 = r23
        L20:
            boolean r7 = com.google.android.exoplayer2.util.Util.isEncodingLinearPcm(r1)
            r3 = 4
            r6 = 1
            if (r7 == 0) goto L2c
            if (r1 == r3) goto L2c
            r15 = r6
            goto L2d
        L2c:
            r15 = r5
        L2d:
            boolean r8 = r0.enableConvertHighResIntPcmToFloat
            if (r8 == 0) goto L3f
            boolean r3 = r0.supportsOutput(r2, r3)
            if (r3 == 0) goto L3f
            boolean r3 = com.google.android.exoplayer2.util.Util.isEncodingHighResolutionIntegerPcm(r1)
            if (r3 == 0) goto L3f
            r3 = r6
            goto L40
        L3f:
            r3 = r5
        L40:
            if (r3 == 0) goto L45
            com.google.android.exoplayer2.audio.AudioProcessor[] r8 = r0.toFloatPcmAvailableAudioProcessors
            goto L47
        L45:
            com.google.android.exoplayer2.audio.AudioProcessor[] r8 = r0.toIntPcmAvailableAudioProcessors
        L47:
            if (r15 == 0) goto L85
            com.google.android.exoplayer2.audio.TrimmingAudioProcessor r9 = r0.trimmingAudioProcessor
            r10 = r24
            r11 = r25
            r9.setTrimFrameCount(r10, r11)
            com.google.android.exoplayer2.audio.ChannelMappingAudioProcessor r9 = r0.channelMappingAudioProcessor
            r9.setChannelMap(r4)
            com.google.android.exoplayer2.audio.AudioProcessor$AudioFormat r4 = new com.google.android.exoplayer2.audio.AudioProcessor$AudioFormat
            r9 = r21
            r4.<init>(r9, r2, r1)
            int r10 = r8.length
            r11 = r4
            r12 = r5
        L61:
            if (r12 >= r10) goto L7b
            r4 = r8[r12]
            com.google.android.exoplayer2.audio.AudioProcessor$AudioFormat r13 = r4.configure(r11)     // Catch: com.google.android.exoplayer2.audio.AudioProcessor.UnhandledAudioFormatException -> L74
            boolean r4 = r4.isActive()
            if (r4 == 0) goto L70
            r11 = r13
        L70:
            int r12 = r12 + 1
            r4 = r13
            goto L61
        L74:
            r0 = move-exception
            com.google.android.exoplayer2.audio.AudioSink$ConfigurationException r1 = new com.google.android.exoplayer2.audio.AudioSink$ConfigurationException
            r1.<init>(r0)
            throw r1
        L7b:
            int r10 = r4.sampleRate
            int r11 = r4.channelCount
            int r4 = r4.encoding
            r13 = r4
            r4 = r11
            r11 = r10
            goto L8a
        L85:
            r9 = r21
            r13 = r1
            r4 = r2
            r11 = r9
        L8a:
            int r12 = getChannelConfig(r4, r7)
            if (r12 == 0) goto Lbe
            r10 = -1
            if (r7 == 0) goto L98
            int r1 = com.google.android.exoplayer2.util.Util.getPcmFrameSize(r19, r20)
            goto L99
        L98:
            r1 = r10
        L99:
            if (r7 == 0) goto L9f
            int r10 = com.google.android.exoplayer2.util.Util.getPcmFrameSize(r13, r4)
        L9f:
            if (r15 == 0) goto La6
            if (r3 != 0) goto La6
            r16 = r6
            goto La8
        La6:
            r16 = r5
        La8:
            com.google.android.exoplayer2.audio.DefaultAudioSink$Configuration r6 = new com.google.android.exoplayer2.audio.DefaultAudioSink$Configuration
            r14 = r22
            r17 = r8
            r8 = r1
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            boolean r1 = r0.isInitialized()
            if (r1 == 0) goto Lbb
            r0.pendingConfiguration = r6
            return
        Lbb:
            r0.configuration = r6
            return
        Lbe:
            com.google.android.exoplayer2.audio.AudioSink$ConfigurationException r0 = new com.google.android.exoplayer2.audio.AudioSink$ConfigurationException
            java.lang.String r1 = "Unsupported channel count: "
            java.lang.String r1 = F9.c.a(r4, r1)
            r0.<init>(r1)
            throw r0
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void disableTunneling() {
            r1 = this;
            boolean r0 = r1.tunneling
            if (r0 == 0) goto Lc
            r0 = 0
            r1.tunneling = r0
            r1.audioSessionId = r0
            r1.flush()
        Lc:
            return
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void enableTunnelingV21(int r4) {
            r3 = this;
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r1 = 21
            r2 = 1
            if (r0 < r1) goto L9
            r0 = r2
            goto La
        L9:
            r0 = 0
        La:
            com.google.android.exoplayer2.util.Assertions.checkState(r0)
            boolean r0 = r3.tunneling
            if (r0 == 0) goto L17
            int r0 = r3.audioSessionId
            if (r0 == r4) goto L16
            goto L17
        L16:
            return
        L17:
            r3.tunneling = r2
            r3.audioSessionId = r4
            r3.flush()
            return
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void flush() {
            r6 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "flush() called isInitialized(): "
            r0.<init>(r1)
            boolean r1 = r6.isInitialized()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "DefaultAudioSink"
            com.google.android.exoplayer2.util.Log.d(r1, r0)
            boolean r0 = r6.isInitialized()
            if (r0 == 0) goto L9f
            r2 = 0
            r6.submittedPcmBytes = r2
            r6.submittedEncodedFrames = r2
            r6.writtenPcmBytes = r2
            r6.writtenEncodedFrames = r2
            r0 = 0
            r6.framesPerEncodedSample = r0
            com.google.android.exoplayer2.PlaybackParameters r4 = r6.afterDrainPlaybackParameters
            r5 = 0
            if (r4 == 0) goto L34
            r6.playbackParameters = r4
            r6.afterDrainPlaybackParameters = r5
            goto L4a
        L34:
            java.util.ArrayDeque<com.google.android.exoplayer2.audio.DefaultAudioSink$PlaybackParametersCheckpoint> r4 = r6.playbackParametersCheckpoints
            boolean r4 = r4.isEmpty()
            if (r4 != 0) goto L4a
            java.util.ArrayDeque<com.google.android.exoplayer2.audio.DefaultAudioSink$PlaybackParametersCheckpoint> r4 = r6.playbackParametersCheckpoints
            java.lang.Object r4 = r4.getLast()
            com.google.android.exoplayer2.audio.DefaultAudioSink$PlaybackParametersCheckpoint r4 = (com.google.android.exoplayer2.audio.DefaultAudioSink.PlaybackParametersCheckpoint) r4
            com.google.android.exoplayer2.PlaybackParameters r4 = com.google.android.exoplayer2.audio.DefaultAudioSink.PlaybackParametersCheckpoint.access$100(r4)
            r6.playbackParameters = r4
        L4a:
            java.util.ArrayDeque<com.google.android.exoplayer2.audio.DefaultAudioSink$PlaybackParametersCheckpoint> r4 = r6.playbackParametersCheckpoints
            r4.clear()
            r6.playbackParametersOffsetUs = r2
            r6.playbackParametersPositionUs = r2
            com.google.android.exoplayer2.audio.TrimmingAudioProcessor r2 = r6.trimmingAudioProcessor
            r2.resetTrimmedFrameCount()
            r6.flushAudioProcessors()
            r6.inputBuffer = r5
            r6.outputBuffer = r5
            r6.stoppedAudioTrack = r0
            r6.handledEndOfStream = r0
            r2 = -1
            r6.drainingAudioProcessorIndex = r2
            r6.avSyncHeader = r5
            r6.bytesUntilNextAvSync = r0
            r6.startMediaTimeState = r0
            com.google.android.exoplayer2.audio.AudioTrackPositionTracker r0 = r6.audioTrackPositionTracker
            boolean r0 = r0.isPlaying()
            if (r0 == 0) goto L7e
            java.lang.String r0 = "flush() Calling pause on audioTrack"
            com.google.android.exoplayer2.util.Log.d(r1, r0)
            android.media.AudioTrack r0 = r6.audioTrack
            r0.pause()
        L7e:
            android.media.AudioTrack r0 = r6.audioTrack
            r6.audioTrack = r5
            com.google.android.exoplayer2.audio.DefaultAudioSink$Configuration r2 = r6.pendingConfiguration
            if (r2 == 0) goto L8a
            r6.configuration = r2
            r6.pendingConfiguration = r5
        L8a:
            com.google.android.exoplayer2.audio.AudioTrackPositionTracker r2 = r6.audioTrackPositionTracker
            r2.reset()
            android.os.ConditionVariable r2 = r6.releasingConditionVariable
            r2.close()
            java.util.concurrent.ExecutorService r2 = r6.audioSinkReleaseService
            I3.A r3 = new I3.A
            r4 = 1
            r3.<init>(r6, r4, r0)
            r2.submit(r3)
        L9f:
            java.lang.String r6 = "flush() called END"
            com.google.android.exoplayer2.util.Log.d(r1, r6)
            return
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public long getCurrentPositionUs(boolean r5) {
            r4 = this;
            boolean r0 = r4.isInitialized()
            if (r0 == 0) goto L2b
            int r0 = r4.startMediaTimeState
            if (r0 != 0) goto Lb
            goto L2b
        Lb:
            com.google.android.exoplayer2.audio.AudioTrackPositionTracker r0 = r4.audioTrackPositionTracker
            long r0 = r0.getCurrentPositionUs(r5)
            com.google.android.exoplayer2.audio.DefaultAudioSink$Configuration r5 = r4.configuration
            long r2 = r4.getWrittenFrames()
            long r2 = r5.framesToDurationUs(r2)
            long r0 = java.lang.Math.min(r0, r2)
            long r2 = r4.startMediaTimeUs
            long r0 = r4.applySpeedup(r0)
            long r4 = r4.applySkipping(r0)
            long r2 = r2 + r4
            return r2
        L2b:
            r4 = -9223372036854775808
            return r4
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public com.google.android.exoplayer2.PlaybackParameters getPlaybackParameters() {
            r1 = this;
            com.google.android.exoplayer2.PlaybackParameters r0 = r1.afterDrainPlaybackParameters
            if (r0 == 0) goto L5
            return r0
        L5:
            java.util.ArrayDeque<com.google.android.exoplayer2.audio.DefaultAudioSink$PlaybackParametersCheckpoint> r0 = r1.playbackParametersCheckpoints
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L1a
            java.util.ArrayDeque<com.google.android.exoplayer2.audio.DefaultAudioSink$PlaybackParametersCheckpoint> r1 = r1.playbackParametersCheckpoints
            java.lang.Object r1 = r1.getLast()
            com.google.android.exoplayer2.audio.DefaultAudioSink$PlaybackParametersCheckpoint r1 = (com.google.android.exoplayer2.audio.DefaultAudioSink.PlaybackParametersCheckpoint) r1
            com.google.android.exoplayer2.PlaybackParameters r1 = com.google.android.exoplayer2.audio.DefaultAudioSink.PlaybackParametersCheckpoint.access$100(r1)
            return r1
        L1a:
            com.google.android.exoplayer2.PlaybackParameters r1 = r1.playbackParameters
            return r1
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public boolean handleBuffer(java.nio.ByteBuffer r19, long r20) throws com.google.android.exoplayer2.audio.AudioSink.InitializationException, com.google.android.exoplayer2.audio.AudioSink.WriteException {
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r20
            java.nio.ByteBuffer r4 = r0.inputBuffer
            r5 = 0
            r6 = 1
            if (r4 == 0) goto L11
            if (r1 != r4) goto Lf
            goto L11
        Lf:
            r4 = r5
            goto L12
        L11:
            r4 = r6
        L12:
            com.google.android.exoplayer2.util.Assertions.checkArgument(r4)
            com.google.android.exoplayer2.audio.DefaultAudioSink$Configuration r4 = r0.pendingConfiguration
            r7 = 0
            if (r4 == 0) goto L46
            boolean r4 = r0.drainAudioProcessorsToEndOfStream()
            if (r4 != 0) goto L21
            return r5
        L21:
            com.google.android.exoplayer2.audio.DefaultAudioSink$Configuration r4 = r0.pendingConfiguration
            com.google.android.exoplayer2.audio.DefaultAudioSink$Configuration r8 = r0.configuration
            boolean r4 = r4.canReuseAudioTrack(r8)
            if (r4 != 0) goto L3b
            r0.playPendingData()
            boolean r4 = r0.hasPendingData()
            if (r4 == 0) goto L35
            return r5
        L35:
            r0.audioTrackReconfiguring = r6
            r0.flush()
            goto L41
        L3b:
            com.google.android.exoplayer2.audio.DefaultAudioSink$Configuration r4 = r0.pendingConfiguration
            r0.configuration = r4
            r0.pendingConfiguration = r7
        L41:
            com.google.android.exoplayer2.PlaybackParameters r4 = r0.playbackParameters
            r0.applyPlaybackParameters(r4, r2)
        L46:
            boolean r4 = r0.isInitialized()
            if (r4 != 0) goto L56
            r0.initialize(r2)
            boolean r4 = r0.playing
            if (r4 == 0) goto L56
            r0.play()
        L56:
            com.google.android.exoplayer2.audio.AudioTrackPositionTracker r4 = r0.audioTrackPositionTracker
            long r8 = r0.getWrittenFrames()
            boolean r4 = r4.mayHandleBuffer(r8)
            if (r4 != 0) goto L63
            return r5
        L63:
            java.nio.ByteBuffer r4 = r0.inputBuffer
            java.lang.String r8 = "DefaultAudioSink"
            if (r4 != 0) goto L118
            boolean r4 = r1.hasRemaining()
            if (r4 != 0) goto L70
            return r6
        L70:
            com.google.android.exoplayer2.audio.DefaultAudioSink$Configuration r4 = r0.configuration
            boolean r9 = r4.isInputPcm
            if (r9 != 0) goto L85
            int r9 = r0.framesPerEncodedSample
            if (r9 != 0) goto L85
            int r4 = r4.outputEncoding
            int r4 = getFramesPerEncodedSample(r4, r1)
            r0.framesPerEncodedSample = r4
            if (r4 != 0) goto L85
            return r6
        L85:
            com.google.android.exoplayer2.PlaybackParameters r4 = r0.afterDrainPlaybackParameters
            if (r4 == 0) goto L97
            boolean r4 = r0.drainAudioProcessorsToEndOfStream()
            if (r4 != 0) goto L90
            return r5
        L90:
            com.google.android.exoplayer2.PlaybackParameters r4 = r0.afterDrainPlaybackParameters
            r0.afterDrainPlaybackParameters = r7
            r0.applyPlaybackParameters(r4, r2)
        L97:
            int r4 = r0.startMediaTimeState
            r9 = 0
            if (r4 != 0) goto La6
            long r9 = java.lang.Math.max(r9, r2)
            r0.startMediaTimeUs = r9
            r0.startMediaTimeState = r6
            goto Lfd
        La6:
            long r11 = r0.startMediaTimeUs
            com.google.android.exoplayer2.audio.DefaultAudioSink$Configuration r4 = r0.configuration
            long r13 = r0.getSubmittedFrames()
            com.google.android.exoplayer2.audio.TrimmingAudioProcessor r15 = r0.trimmingAudioProcessor
            long r15 = r15.getTrimmedFrameCount()
            long r13 = r13 - r15
            long r13 = r4.inputFramesToDurationUs(r13)
            long r11 = r11 + r13
            int r4 = r0.startMediaTimeState
            r13 = 2
            if (r4 != r6) goto Le5
            long r14 = r11 - r2
            long r14 = java.lang.Math.abs(r14)
            r16 = 200000(0x30d40, double:9.8813E-319)
            int r4 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r4 <= 0) goto Le5
            java.lang.String r4 = "Discontinuity detected [expected "
            java.lang.String r14 = ", got "
            java.lang.StringBuilder r4 = H.C1151a.g(r11, r4, r14)
            r4.append(r2)
            java.lang.String r14 = "]"
            r4.append(r14)
            java.lang.String r4 = r4.toString()
            com.google.android.exoplayer2.util.Log.e(r8, r4)
            r0.startMediaTimeState = r13
        Le5:
            int r4 = r0.startMediaTimeState
            if (r4 != r13) goto Lfd
            long r11 = r2 - r11
            long r13 = r0.startMediaTimeUs
            long r13 = r13 + r11
            r0.startMediaTimeUs = r13
            r0.startMediaTimeState = r6
            com.google.android.exoplayer2.audio.AudioSink$Listener r4 = r0.listener
            if (r4 == 0) goto Lfd
            int r9 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            if (r9 == 0) goto Lfd
            r4.onPositionDiscontinuity()
        Lfd:
            com.google.android.exoplayer2.audio.DefaultAudioSink$Configuration r4 = r0.configuration
            boolean r4 = r4.isInputPcm
            if (r4 == 0) goto L10e
            long r9 = r0.submittedPcmBytes
            int r4 = r1.remaining()
            long r11 = (long) r4
            long r9 = r9 + r11
            r0.submittedPcmBytes = r9
            goto L116
        L10e:
            long r9 = r0.submittedEncodedFrames
            int r4 = r0.framesPerEncodedSample
            long r11 = (long) r4
            long r9 = r9 + r11
            r0.submittedEncodedFrames = r9
        L116:
            r0.inputBuffer = r1
        L118:
            com.google.android.exoplayer2.audio.DefaultAudioSink$Configuration r1 = r0.configuration
            boolean r1 = r1.processingEnabled
            if (r1 == 0) goto L122
            r0.processBuffers(r2)
            goto L127
        L122:
            java.nio.ByteBuffer r1 = r0.inputBuffer
            r0.writeBuffer(r1, r2)
        L127:
            java.nio.ByteBuffer r1 = r0.inputBuffer
            boolean r1 = r1.hasRemaining()
            if (r1 != 0) goto L132
            r0.inputBuffer = r7
            return r6
        L132:
            com.google.android.exoplayer2.audio.AudioTrackPositionTracker r1 = r0.audioTrackPositionTracker
            long r2 = r0.getWrittenFrames()
            boolean r1 = r1.isStalled(r2)
            if (r1 == 0) goto L147
            java.lang.String r1 = "Resetting stalled audio track"
            com.google.android.exoplayer2.util.Log.w(r8, r1)
            r0.flush()
            return r6
        L147:
            return r5
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void handleDiscontinuity() {
            r2 = this;
            int r0 = r2.startMediaTimeState
            r1 = 1
            if (r0 != r1) goto L8
            r0 = 2
            r2.startMediaTimeState = r0
        L8:
            return
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public boolean hasPendingData() {
            r3 = this;
            boolean r0 = r3.isInitialized()
            if (r0 == 0) goto L14
            com.google.android.exoplayer2.audio.AudioTrackPositionTracker r0 = r3.audioTrackPositionTracker
            long r1 = r3.getWrittenFrames()
            boolean r3 = r0.hasPendingData(r1)
            if (r3 == 0) goto L14
            r3 = 1
            return r3
        L14:
            r3 = 0
            return r3
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public boolean isEnded() {
            r1 = this;
            boolean r0 = r1.isInitialized()
            if (r0 == 0) goto L13
            boolean r0 = r1.handledEndOfStream
            if (r0 == 0) goto L11
            boolean r1 = r1.hasPendingData()
            if (r1 != 0) goto L11
            goto L13
        L11:
            r1 = 0
            return r1
        L13:
            r1 = 1
            return r1
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void pause() {
            r2 = this;
            java.lang.String r0 = "pause() called"
            java.lang.String r1 = "DefaultAudioSink"
            com.google.android.exoplayer2.util.Log.d(r1, r0)
            r0 = 0
            r2.playing = r0
            boolean r0 = r2.isInitialized()
            if (r0 == 0) goto L22
            com.google.android.exoplayer2.audio.AudioTrackPositionTracker r0 = r2.audioTrackPositionTracker
            boolean r0 = r0.pause()
            if (r0 == 0) goto L22
            java.lang.String r0 = "pause() Calling Pause on AudioTrack"
            com.google.android.exoplayer2.util.Log.d(r1, r0)
            android.media.AudioTrack r2 = r2.audioTrack
            r2.pause()
        L22:
            java.lang.String r2 = "pause() called END"
            com.google.android.exoplayer2.util.Log.d(r1, r2)
            return
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void play() {
            r2 = this;
            java.lang.String r0 = "play() called"
            java.lang.String r1 = "DefaultAudioSink"
            com.google.android.exoplayer2.util.Log.d(r1, r0)
            r0 = 1
            r2.playing = r0
            boolean r0 = r2.isInitialized()
            if (r0 == 0) goto L1f
            java.lang.String r0 = "play() Calling play on AudioTrack"
            com.google.android.exoplayer2.util.Log.d(r1, r0)
            com.google.android.exoplayer2.audio.AudioTrackPositionTracker r0 = r2.audioTrackPositionTracker
            r0.start()
            android.media.AudioTrack r2 = r2.audioTrack
            r2.play()
        L1f:
            java.lang.String r2 = "play() called END"
            com.google.android.exoplayer2.util.Log.d(r1, r2)
            return
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void playToEndOfStream() throws com.google.android.exoplayer2.audio.AudioSink.WriteException {
            r1 = this;
            boolean r0 = r1.handledEndOfStream
            if (r0 != 0) goto L16
            boolean r0 = r1.isInitialized()
            if (r0 == 0) goto L16
            boolean r0 = r1.drainAudioProcessorsToEndOfStream()
            if (r0 == 0) goto L16
            r1.playPendingData()
            r0 = 1
            r1.handledEndOfStream = r0
        L16:
            return
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void reset() {
            r5 = this;
            r5.flush()
            r5.releaseKeepSessionIdAudioTrack()
            com.google.android.exoplayer2.audio.AudioProcessor[] r0 = r5.toIntPcmAvailableAudioProcessors
            int r1 = r0.length
            r2 = 0
            r3 = r2
        Lb:
            if (r3 >= r1) goto L15
            r4 = r0[r3]
            r4.reset()
            int r3 = r3 + 1
            goto Lb
        L15:
            com.google.android.exoplayer2.audio.AudioProcessor[] r0 = r5.toFloatPcmAvailableAudioProcessors
            int r1 = r0.length
            r3 = r2
        L19:
            if (r3 >= r1) goto L23
            r4 = r0[r3]
            r4.reset()
            int r3 = r3 + 1
            goto L19
        L23:
            r5.audioSessionId = r2
            r0 = 1
            r5.audioTrackReconfiguring = r0
            r5.playing = r2
            return
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void setAudioAttributes(com.google.android.exoplayer2.audio.AudioAttributes r2) {
            r1 = this;
            com.google.android.exoplayer2.audio.AudioAttributes r0 = r1.audioAttributes
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L9
            goto Lf
        L9:
            r1.audioAttributes = r2
            boolean r2 = r1.tunneling
            if (r2 == 0) goto L10
        Lf:
            return
        L10:
            r1.flush()
            r2 = 0
            r1.audioSessionId = r2
            return
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void setAudioSessionId(int r2) {
            r1 = this;
            int r0 = r1.audioSessionId
            if (r0 == r2) goto L9
            r1.audioSessionId = r2
            r1.flush()
        L9:
            return
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void setAuxEffectInfo(com.google.android.exoplayer2.audio.AuxEffectInfo r5) {
            r4 = this;
            com.google.android.exoplayer2.audio.AuxEffectInfo r0 = r4.auxEffectInfo
            boolean r0 = r0.equals(r5)
            if (r0 == 0) goto L9
            return
        L9:
            int r0 = r5.effectId
            float r1 = r5.sendLevel
            android.media.AudioTrack r2 = r4.audioTrack
            if (r2 == 0) goto L21
            com.google.android.exoplayer2.audio.AuxEffectInfo r3 = r4.auxEffectInfo
            int r3 = r3.effectId
            if (r3 == r0) goto L1a
            r2.attachAuxEffect(r0)
        L1a:
            if (r0 == 0) goto L21
            android.media.AudioTrack r0 = r4.audioTrack
            r0.setAuxEffectSendLevel(r1)
        L21:
            r4.auxEffectInfo = r5
            return
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void setListener(com.google.android.exoplayer2.audio.AudioSink.Listener r1) {
            r0 = this;
            r0.listener = r1
            return
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void setPlaybackParameters(com.google.android.exoplayer2.PlaybackParameters r2) {
            r1 = this;
            com.google.android.exoplayer2.audio.DefaultAudioSink$Configuration r0 = r1.configuration
            if (r0 == 0) goto Ld
            boolean r0 = r0.canApplyPlaybackParameters
            if (r0 != 0) goto Ld
            com.google.android.exoplayer2.PlaybackParameters r2 = com.google.android.exoplayer2.PlaybackParameters.DEFAULT
            r1.playbackParameters = r2
            return
        Ld:
            com.google.android.exoplayer2.PlaybackParameters r0 = r1.getPlaybackParameters()
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L22
            boolean r0 = r1.isInitialized()
            if (r0 == 0) goto L20
            r1.afterDrainPlaybackParameters = r2
            return
        L20:
            r1.playbackParameters = r2
        L22:
            return
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void setVolume(float r2) {
            r1 = this;
            float r0 = r1.volume
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto Lb
            r1.volume = r2
            r1.setVolumeInternal()
        Lb:
            return
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public boolean supportsOutput(int r6, int r7) {
            r5 = this;
            java.lang.String r0 = "supportsOutput() channelCount: "
            java.lang.String r1 = " encoding: "
            java.lang.String r2 = ", audioCapabilities: "
            java.lang.StringBuilder r0 = A.e.d(r0, r6, r1, r7, r2)
            com.google.android.exoplayer2.audio.AudioCapabilities r1 = r5.audioCapabilities
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "DefaultAudioSink"
            com.google.android.exoplayer2.util.Log.d(r1, r0)
            boolean r0 = com.google.android.exoplayer2.util.Util.isEncodingLinearPcm(r7)
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L2c
            r5 = 4
            if (r7 != r5) goto L2b
            int r5 = com.google.android.exoplayer2.util.Util.SDK_INT
            r6 = 21
            if (r5 < r6) goto L2a
            goto L2b
        L2a:
            return r3
        L2b:
            return r2
        L2c:
            com.google.android.exoplayer2.audio.AudioCapabilities r0 = r5.audioCapabilities
            if (r0 == 0) goto L55
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r4 = "supportsOutput() supportsEncoding: "
            r0.<init>(r4)
            com.google.android.exoplayer2.audio.AudioCapabilities r4 = r5.audioCapabilities
            boolean r4 = r4.supportsEncoding(r7)
            r0.append(r4)
            java.lang.String r4 = " maxChannelCount: "
            r0.append(r4)
            com.google.android.exoplayer2.audio.AudioCapabilities r4 = r5.audioCapabilities
            int r4 = r4.getMaxChannelCount()
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            com.google.android.exoplayer2.util.Log.d(r1, r0)
        L55:
            com.google.android.exoplayer2.audio.AudioCapabilities r0 = r5.audioCapabilities
            if (r0 == 0) goto L6b
            boolean r7 = r0.supportsEncoding(r7)
            if (r7 == 0) goto L6b
            r7 = -1
            if (r6 == r7) goto L6a
            com.google.android.exoplayer2.audio.AudioCapabilities r5 = r5.audioCapabilities
            int r5 = r5.getMaxChannelCount()
            if (r6 > r5) goto L6b
        L6a:
            return r2
        L6b:
            return r3
    }
}
