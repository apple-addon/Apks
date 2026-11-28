package com.google.android.exoplayer2.video;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class SimpleDecoderVideoRenderer extends com.google.android.exoplayer2.BaseRenderer {
    private static final int REINITIALIZATION_STATE_NONE = 0;
    private static final int REINITIALIZATION_STATE_SIGNAL_END_OF_STREAM = 1;
    private static final int REINITIALIZATION_STATE_WAIT_END_OF_STREAM = 2;
    private final long allowedJoiningTimeMs;
    private int buffersInCodecCount;
    private int consecutiveDroppedFrameCount;
    private com.google.android.exoplayer2.decoder.SimpleDecoder<com.google.android.exoplayer2.video.VideoDecoderInputBuffer, ? extends com.google.android.exoplayer2.video.VideoDecoderOutputBuffer, ? extends com.google.android.exoplayer2.video.VideoDecoderException> decoder;
    protected com.google.android.exoplayer2.decoder.DecoderCounters decoderCounters;
    private com.google.android.exoplayer2.drm.DrmSession<com.google.android.exoplayer2.drm.ExoMediaCrypto> decoderDrmSession;
    private boolean decoderReceivedBuffers;
    private int decoderReinitializationState;
    private boolean drmResourcesAcquired;
    private final com.google.android.exoplayer2.drm.DrmSessionManager<com.google.android.exoplayer2.drm.ExoMediaCrypto> drmSessionManager;
    private long droppedFrameAccumulationStartTimeMs;
    private int droppedFrames;
    private final com.google.android.exoplayer2.video.VideoRendererEventListener.EventDispatcher eventDispatcher;
    private final com.google.android.exoplayer2.decoder.DecoderInputBuffer flagsOnlyBuffer;
    private final com.google.android.exoplayer2.util.TimedValueQueue<com.google.android.exoplayer2.Format> formatQueue;
    private long initialPositionUs;
    private com.google.android.exoplayer2.video.VideoDecoderInputBuffer inputBuffer;
    private com.google.android.exoplayer2.Format inputFormat;
    private boolean inputStreamEnded;
    private long joiningDeadlineMs;
    private long lastRenderTimeUs;
    private final int maxDroppedFramesToNotify;
    private com.google.android.exoplayer2.video.VideoDecoderOutputBuffer outputBuffer;
    private com.google.android.exoplayer2.video.VideoDecoderOutputBufferRenderer outputBufferRenderer;
    private com.google.android.exoplayer2.Format outputFormat;
    private int outputMode;
    private boolean outputStreamEnded;
    private long outputStreamOffsetUs;
    private final boolean playClearSamplesWithoutKeys;
    private boolean renderedFirstFrame;
    private int reportedHeight;
    private int reportedWidth;
    private com.google.android.exoplayer2.drm.DrmSession<com.google.android.exoplayer2.drm.ExoMediaCrypto> sourceDrmSession;
    private android.view.Surface surface;
    private boolean waitingForFirstSampleInFormat;
    private boolean waitingForKeys;

    public SimpleDecoderVideoRenderer(long r2, android.os.Handler r4, com.google.android.exoplayer2.video.VideoRendererEventListener r5, int r6, com.google.android.exoplayer2.drm.DrmSessionManager<com.google.android.exoplayer2.drm.ExoMediaCrypto> r7, boolean r8) {
            r1 = this;
            r0 = 2
            r1.<init>(r0)
            r1.allowedJoiningTimeMs = r2
            r1.maxDroppedFramesToNotify = r6
            r1.drmSessionManager = r7
            r1.playClearSamplesWithoutKeys = r8
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r1.joiningDeadlineMs = r2
            r1.clearReportedVideoSize()
            com.google.android.exoplayer2.util.TimedValueQueue r2 = new com.google.android.exoplayer2.util.TimedValueQueue
            r2.<init>()
            r1.formatQueue = r2
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r2 = com.google.android.exoplayer2.decoder.DecoderInputBuffer.newFlagsOnlyInstance()
            r1.flagsOnlyBuffer = r2
            com.google.android.exoplayer2.video.VideoRendererEventListener$EventDispatcher r2 = new com.google.android.exoplayer2.video.VideoRendererEventListener$EventDispatcher
            r2.<init>(r4, r5)
            r1.eventDispatcher = r2
            r2 = 0
            r1.decoderReinitializationState = r2
            r2 = -1
            r1.outputMode = r2
            return
    }

    private void clearRenderedFirstFrame() {
            r1 = this;
            r0 = 0
            r1.renderedFirstFrame = r0
            return
    }

    private void clearReportedVideoSize() {
            r1 = this;
            r0 = -1
            r1.reportedWidth = r0
            r1.reportedHeight = r0
            return
    }

    private boolean drainOutputBuffer(long r5, long r7) throws com.google.android.exoplayer2.ExoPlaybackException, com.google.android.exoplayer2.video.VideoDecoderException {
            r4 = this;
            com.google.android.exoplayer2.video.VideoDecoderOutputBuffer r0 = r4.outputBuffer
            r1 = 0
            if (r0 != 0) goto L20
            com.google.android.exoplayer2.decoder.SimpleDecoder<com.google.android.exoplayer2.video.VideoDecoderInputBuffer, ? extends com.google.android.exoplayer2.video.VideoDecoderOutputBuffer, ? extends com.google.android.exoplayer2.video.VideoDecoderException> r0 = r4.decoder
            com.google.android.exoplayer2.decoder.OutputBuffer r0 = r0.dequeueOutputBuffer()
            com.google.android.exoplayer2.video.VideoDecoderOutputBuffer r0 = (com.google.android.exoplayer2.video.VideoDecoderOutputBuffer) r0
            r4.outputBuffer = r0
            if (r0 != 0) goto L12
            return r1
        L12:
            com.google.android.exoplayer2.decoder.DecoderCounters r2 = r4.decoderCounters
            int r3 = r2.skippedOutputBufferCount
            int r0 = r0.skippedOutputBufferCount
            int r3 = r3 + r0
            r2.skippedOutputBufferCount = r3
            int r2 = r4.buffersInCodecCount
            int r2 = r2 - r0
            r4.buffersInCodecCount = r2
        L20:
            com.google.android.exoplayer2.video.VideoDecoderOutputBuffer r0 = r4.outputBuffer
            boolean r0 = r0.isEndOfStream()
            r2 = 0
            if (r0 == 0) goto L40
            int r5 = r4.decoderReinitializationState
            r6 = 2
            if (r5 != r6) goto L35
            r4.releaseDecoder()
            r4.maybeInitDecoder()
            goto L3f
        L35:
            com.google.android.exoplayer2.video.VideoDecoderOutputBuffer r5 = r4.outputBuffer
            r5.release()
            r4.outputBuffer = r2
            r5 = 1
            r4.outputStreamEnded = r5
        L3f:
            return r1
        L40:
            boolean r5 = r4.processOutputBuffer(r5, r7)
            if (r5 == 0) goto L4f
            com.google.android.exoplayer2.video.VideoDecoderOutputBuffer r6 = r4.outputBuffer
            long r6 = r6.timeUs
            r4.onProcessedOutputBuffer(r6)
            r4.outputBuffer = r2
        L4f:
            return r5
    }

    private boolean feedInputBuffer() throws com.google.android.exoplayer2.video.VideoDecoderException, com.google.android.exoplayer2.ExoPlaybackException {
            r7 = this;
            com.google.android.exoplayer2.decoder.SimpleDecoder<com.google.android.exoplayer2.video.VideoDecoderInputBuffer, ? extends com.google.android.exoplayer2.video.VideoDecoderOutputBuffer, ? extends com.google.android.exoplayer2.video.VideoDecoderException> r0 = r7.decoder
            r1 = 0
            if (r0 == 0) goto Lae
            int r2 = r7.decoderReinitializationState
            r3 = 2
            if (r2 == r3) goto Lae
            boolean r2 = r7.inputStreamEnded
            if (r2 == 0) goto L10
            goto Lae
        L10:
            com.google.android.exoplayer2.video.VideoDecoderInputBuffer r2 = r7.inputBuffer
            if (r2 != 0) goto L1f
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r0 = r0.dequeueInputBuffer()
            com.google.android.exoplayer2.video.VideoDecoderInputBuffer r0 = (com.google.android.exoplayer2.video.VideoDecoderInputBuffer) r0
            r7.inputBuffer = r0
            if (r0 != 0) goto L1f
            return r1
        L1f:
            int r0 = r7.decoderReinitializationState
            r2 = 0
            r4 = 1
            if (r0 != r4) goto L37
            com.google.android.exoplayer2.video.VideoDecoderInputBuffer r0 = r7.inputBuffer
            r4 = 4
            r0.setFlags(r4)
            com.google.android.exoplayer2.decoder.SimpleDecoder<com.google.android.exoplayer2.video.VideoDecoderInputBuffer, ? extends com.google.android.exoplayer2.video.VideoDecoderOutputBuffer, ? extends com.google.android.exoplayer2.video.VideoDecoderException> r0 = r7.decoder
            com.google.android.exoplayer2.video.VideoDecoderInputBuffer r4 = r7.inputBuffer
            r0.queueInputBuffer(r4)
            r7.inputBuffer = r2
            r7.decoderReinitializationState = r3
            return r1
        L37:
            com.google.android.exoplayer2.FormatHolder r0 = r7.getFormatHolder()
            boolean r3 = r7.waitingForKeys
            if (r3 == 0) goto L41
            r3 = -4
            goto L47
        L41:
            com.google.android.exoplayer2.video.VideoDecoderInputBuffer r3 = r7.inputBuffer
            int r3 = r7.readSource(r0, r3, r1)
        L47:
            r5 = -3
            if (r3 != r5) goto L4b
            return r1
        L4b:
            r5 = -5
            if (r3 != r5) goto L52
            r7.onInputFormatChanged(r0)
            return r4
        L52:
            com.google.android.exoplayer2.video.VideoDecoderInputBuffer r0 = r7.inputBuffer
            boolean r0 = r0.isEndOfStream()
            if (r0 == 0) goto L66
            r7.inputStreamEnded = r4
            com.google.android.exoplayer2.decoder.SimpleDecoder<com.google.android.exoplayer2.video.VideoDecoderInputBuffer, ? extends com.google.android.exoplayer2.video.VideoDecoderOutputBuffer, ? extends com.google.android.exoplayer2.video.VideoDecoderException> r0 = r7.decoder
            com.google.android.exoplayer2.video.VideoDecoderInputBuffer r3 = r7.inputBuffer
            r0.queueInputBuffer(r3)
            r7.inputBuffer = r2
            return r1
        L66:
            com.google.android.exoplayer2.video.VideoDecoderInputBuffer r0 = r7.inputBuffer
            boolean r0 = r0.isEncrypted()
            boolean r0 = r7.shouldWaitForKeys(r0)
            r7.waitingForKeys = r0
            if (r0 == 0) goto L75
            return r1
        L75:
            boolean r0 = r7.waitingForFirstSampleInFormat
            if (r0 == 0) goto L86
            com.google.android.exoplayer2.util.TimedValueQueue<com.google.android.exoplayer2.Format> r0 = r7.formatQueue
            com.google.android.exoplayer2.video.VideoDecoderInputBuffer r3 = r7.inputBuffer
            long r5 = r3.timeUs
            com.google.android.exoplayer2.Format r3 = r7.inputFormat
            r0.add(r5, r3)
            r7.waitingForFirstSampleInFormat = r1
        L86:
            com.google.android.exoplayer2.video.VideoDecoderInputBuffer r0 = r7.inputBuffer
            r0.flip()
            com.google.android.exoplayer2.video.VideoDecoderInputBuffer r0 = r7.inputBuffer
            com.google.android.exoplayer2.Format r1 = r7.inputFormat
            com.google.android.exoplayer2.video.ColorInfo r1 = r1.colorInfo
            r0.colorInfo = r1
            r7.onQueueInputBuffer(r0)
            com.google.android.exoplayer2.decoder.SimpleDecoder<com.google.android.exoplayer2.video.VideoDecoderInputBuffer, ? extends com.google.android.exoplayer2.video.VideoDecoderOutputBuffer, ? extends com.google.android.exoplayer2.video.VideoDecoderException> r0 = r7.decoder
            com.google.android.exoplayer2.video.VideoDecoderInputBuffer r1 = r7.inputBuffer
            r0.queueInputBuffer(r1)
            int r0 = r7.buffersInCodecCount
            int r0 = r0 + r4
            r7.buffersInCodecCount = r0
            r7.decoderReceivedBuffers = r4
            com.google.android.exoplayer2.decoder.DecoderCounters r0 = r7.decoderCounters
            int r1 = r0.inputBufferCount
            int r1 = r1 + r4
            r0.inputBufferCount = r1
            r7.inputBuffer = r2
            return r4
        Lae:
            return r1
    }

    private boolean hasOutput() {
            r1 = this;
            int r1 = r1.outputMode
            r0 = -1
            if (r1 == r0) goto L7
            r1 = 1
            return r1
        L7:
            r1 = 0
            return r1
    }

    private static boolean isBufferLate(long r2) {
            r0 = -30000(0xffffffffffff8ad0, double:NaN)
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 >= 0) goto L8
            r2 = 1
            return r2
        L8:
            r2 = 0
            return r2
    }

    private static boolean isBufferVeryLate(long r2) {
            r0 = -500000(0xfffffffffff85ee0, double:NaN)
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 >= 0) goto L9
            r2 = 1
            return r2
        L9:
            r2 = 0
            return r2
    }

    private void maybeInitDecoder() throws com.google.android.exoplayer2.ExoPlaybackException {
            r9 = this;
            com.google.android.exoplayer2.decoder.SimpleDecoder<com.google.android.exoplayer2.video.VideoDecoderInputBuffer, ? extends com.google.android.exoplayer2.video.VideoDecoderOutputBuffer, ? extends com.google.android.exoplayer2.video.VideoDecoderException> r0 = r9.decoder
            if (r0 == 0) goto L5
            goto L1d
        L5:
            com.google.android.exoplayer2.drm.DrmSession<com.google.android.exoplayer2.drm.ExoMediaCrypto> r0 = r9.sourceDrmSession
            r9.setDecoderDrmSession(r0)
            com.google.android.exoplayer2.drm.DrmSession<com.google.android.exoplayer2.drm.ExoMediaCrypto> r0 = r9.decoderDrmSession
            if (r0 == 0) goto L1e
            com.google.android.exoplayer2.drm.ExoMediaCrypto r0 = r0.getMediaCrypto()
            if (r0 != 0) goto L1f
            com.google.android.exoplayer2.drm.DrmSession<com.google.android.exoplayer2.drm.ExoMediaCrypto> r1 = r9.decoderDrmSession
            com.google.android.exoplayer2.drm.DrmSession$DrmSessionException r1 = r1.getError()
            if (r1 == 0) goto L1d
            goto L1f
        L1d:
            return
        L1e:
            r0 = 0
        L1f:
            long r1 = android.os.SystemClock.elapsedRealtime()     // Catch: com.google.android.exoplayer2.video.VideoDecoderException -> L4c
            com.google.android.exoplayer2.Format r3 = r9.inputFormat     // Catch: com.google.android.exoplayer2.video.VideoDecoderException -> L4c
            com.google.android.exoplayer2.decoder.SimpleDecoder r0 = r9.createDecoder(r3, r0)     // Catch: com.google.android.exoplayer2.video.VideoDecoderException -> L4c
            r9.decoder = r0     // Catch: com.google.android.exoplayer2.video.VideoDecoderException -> L4c
            int r0 = r9.outputMode     // Catch: com.google.android.exoplayer2.video.VideoDecoderException -> L4c
            r9.setDecoderOutputMode(r0)     // Catch: com.google.android.exoplayer2.video.VideoDecoderException -> L4c
            long r5 = android.os.SystemClock.elapsedRealtime()     // Catch: com.google.android.exoplayer2.video.VideoDecoderException -> L4c
            com.google.android.exoplayer2.decoder.SimpleDecoder<com.google.android.exoplayer2.video.VideoDecoderInputBuffer, ? extends com.google.android.exoplayer2.video.VideoDecoderOutputBuffer, ? extends com.google.android.exoplayer2.video.VideoDecoderException> r0 = r9.decoder     // Catch: com.google.android.exoplayer2.video.VideoDecoderException -> L4c
            java.lang.String r4 = r0.getName()     // Catch: com.google.android.exoplayer2.video.VideoDecoderException -> L4c
            long r7 = r5 - r1
            r3 = r9
            r3.onDecoderInitialized(r4, r5, r7)     // Catch: com.google.android.exoplayer2.video.VideoDecoderException -> L49
            com.google.android.exoplayer2.decoder.DecoderCounters r9 = r3.decoderCounters     // Catch: com.google.android.exoplayer2.video.VideoDecoderException -> L49
            int r0 = r9.decoderInitCount     // Catch: com.google.android.exoplayer2.video.VideoDecoderException -> L49
            int r0 = r0 + 1
            r9.decoderInitCount = r0     // Catch: com.google.android.exoplayer2.video.VideoDecoderException -> L49
            return
        L49:
            r0 = move-exception
        L4a:
            r9 = r0
            goto L4f
        L4c:
            r0 = move-exception
            r3 = r9
            goto L4a
        L4f:
            com.google.android.exoplayer2.Format r0 = r3.inputFormat
            com.google.android.exoplayer2.ExoPlaybackException r9 = r3.createRendererException(r9, r0)
            throw r9
    }

    private void maybeNotifyDroppedFrames() {
            r6 = this;
            int r0 = r6.droppedFrames
            if (r0 <= 0) goto L18
            long r0 = android.os.SystemClock.elapsedRealtime()
            long r2 = r6.droppedFrameAccumulationStartTimeMs
            long r2 = r0 - r2
            com.google.android.exoplayer2.video.VideoRendererEventListener$EventDispatcher r4 = r6.eventDispatcher
            int r5 = r6.droppedFrames
            r4.droppedFrames(r5, r2)
            r2 = 0
            r6.droppedFrames = r2
            r6.droppedFrameAccumulationStartTimeMs = r0
        L18:
            return
    }

    private void maybeNotifyRenderedFirstFrame() {
            r1 = this;
            boolean r0 = r1.renderedFirstFrame
            if (r0 != 0) goto Le
            r0 = 1
            r1.renderedFirstFrame = r0
            com.google.android.exoplayer2.video.VideoRendererEventListener$EventDispatcher r0 = r1.eventDispatcher
            android.view.Surface r1 = r1.surface
            r0.renderedFirstFrame(r1)
        Le:
            return
    }

    private void maybeNotifyVideoSizeChanged(int r3, int r4) {
            r2 = this;
            int r0 = r2.reportedWidth
            if (r0 != r3) goto La
            int r0 = r2.reportedHeight
            if (r0 == r4) goto L9
            goto La
        L9:
            return
        La:
            r2.reportedWidth = r3
            r2.reportedHeight = r4
            com.google.android.exoplayer2.video.VideoRendererEventListener$EventDispatcher r2 = r2.eventDispatcher
            r0 = 0
            r1 = 1065353216(0x3f800000, float:1.0)
            r2.videoSizeChanged(r3, r4, r0, r1)
            return
    }

    private void maybeRenotifyRenderedFirstFrame() {
            r1 = this;
            boolean r0 = r1.renderedFirstFrame
            if (r0 == 0) goto Lb
            com.google.android.exoplayer2.video.VideoRendererEventListener$EventDispatcher r0 = r1.eventDispatcher
            android.view.Surface r1 = r1.surface
            r0.renderedFirstFrame(r1)
        Lb:
            return
    }

    private void maybeRenotifyVideoSizeChanged() {
            r4 = this;
            int r0 = r4.reportedWidth
            r1 = -1
            if (r0 != r1) goto Lb
            int r2 = r4.reportedHeight
            if (r2 == r1) goto La
            goto Lb
        La:
            return
        Lb:
            com.google.android.exoplayer2.video.VideoRendererEventListener$EventDispatcher r1 = r4.eventDispatcher
            int r4 = r4.reportedHeight
            r2 = 0
            r3 = 1065353216(0x3f800000, float:1.0)
            r1.videoSizeChanged(r0, r4, r2, r3)
            return
    }

    private void onOutputChanged() {
            r2 = this;
            r2.maybeRenotifyVideoSizeChanged()
            r2.clearRenderedFirstFrame()
            int r0 = r2.getState()
            r1 = 2
            if (r0 != r1) goto L10
            r2.setJoiningDeadlineMs()
        L10:
            return
    }

    private void onOutputRemoved() {
            r0 = this;
            r0.clearReportedVideoSize()
            r0.clearRenderedFirstFrame()
            return
    }

    private void onOutputReset() {
            r0 = this;
            r0.maybeRenotifyVideoSizeChanged()
            r0.maybeRenotifyRenderedFirstFrame()
            return
    }

    private boolean processOutputBuffer(long r12, long r14) throws com.google.android.exoplayer2.ExoPlaybackException, com.google.android.exoplayer2.video.VideoDecoderException {
            r11 = this;
            long r0 = r11.initialPositionUs
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto Ld
            r11.initialPositionUs = r12
        Ld:
            com.google.android.exoplayer2.video.VideoDecoderOutputBuffer r0 = r11.outputBuffer
            long r0 = r0.timeUs
            long r0 = r0 - r12
            boolean r2 = r11.hasOutput()
            r3 = 0
            r4 = 1
            if (r2 != 0) goto L27
            boolean r12 = isBufferLate(r0)
            if (r12 == 0) goto L26
            com.google.android.exoplayer2.video.VideoDecoderOutputBuffer r12 = r11.outputBuffer
            r11.skipOutputBuffer(r12)
            return r4
        L26:
            return r3
        L27:
            com.google.android.exoplayer2.video.VideoDecoderOutputBuffer r2 = r11.outputBuffer
            long r5 = r2.timeUs
            long r7 = r11.outputStreamOffsetUs
            long r5 = r5 - r7
            com.google.android.exoplayer2.util.TimedValueQueue<com.google.android.exoplayer2.Format> r2 = r11.formatQueue
            java.lang.Object r2 = r2.pollFloor(r5)
            com.google.android.exoplayer2.Format r2 = (com.google.android.exoplayer2.Format) r2
            if (r2 == 0) goto L3a
            r11.outputFormat = r2
        L3a:
            long r7 = android.os.SystemClock.elapsedRealtime()
            r9 = 1000(0x3e8, double:4.94E-321)
            long r7 = r7 * r9
            int r2 = r11.getState()
            r9 = 2
            if (r2 != r9) goto L4a
            r2 = r4
            goto L4b
        L4a:
            r2 = r3
        L4b:
            boolean r9 = r11.renderedFirstFrame
            if (r9 == 0) goto L8c
            if (r2 == 0) goto L5b
            long r9 = r11.lastRenderTimeUs
            long r7 = r7 - r9
            boolean r7 = r11.shouldForceRenderOutputBuffer(r0, r7)
            if (r7 == 0) goto L5b
            goto L8c
        L5b:
            if (r2 == 0) goto L8b
            long r7 = r11.initialPositionUs
            int r2 = (r12 > r7 ? 1 : (r12 == r7 ? 0 : -1))
            if (r2 != 0) goto L64
            goto L8b
        L64:
            boolean r2 = r11.shouldDropBuffersToKeyframe(r0, r14)
            if (r2 == 0) goto L71
            boolean r12 = r11.maybeDropBuffersToKeyframe(r12)
            if (r12 == 0) goto L71
            return r3
        L71:
            boolean r12 = r11.shouldDropOutputBuffer(r0, r14)
            if (r12 == 0) goto L7d
            com.google.android.exoplayer2.video.VideoDecoderOutputBuffer r12 = r11.outputBuffer
            r11.dropOutputBuffer(r12)
            return r4
        L7d:
            r12 = 30000(0x7530, double:1.4822E-319)
            int r12 = (r0 > r12 ? 1 : (r0 == r12 ? 0 : -1))
            if (r12 >= 0) goto L8b
            com.google.android.exoplayer2.video.VideoDecoderOutputBuffer r12 = r11.outputBuffer
            com.google.android.exoplayer2.Format r13 = r11.outputFormat
            r11.renderOutputBuffer(r12, r5, r13)
            return r4
        L8b:
            return r3
        L8c:
            com.google.android.exoplayer2.video.VideoDecoderOutputBuffer r12 = r11.outputBuffer
            com.google.android.exoplayer2.Format r13 = r11.outputFormat
            r11.renderOutputBuffer(r12, r5, r13)
            return r4
    }

    private void setDecoderDrmSession(com.google.android.exoplayer2.drm.DrmSession<com.google.android.exoplayer2.drm.ExoMediaCrypto> r2) {
            r1 = this;
            com.google.android.exoplayer2.drm.DrmSession<com.google.android.exoplayer2.drm.ExoMediaCrypto> r0 = r1.decoderDrmSession
            com.google.android.exoplayer2.drm.DrmSession.replaceSession(r0, r2)
            r1.decoderDrmSession = r2
            return
    }

    private void setJoiningDeadlineMs() {
            r4 = this;
            long r0 = r4.allowedJoiningTimeMs
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L10
            long r0 = android.os.SystemClock.elapsedRealtime()
            long r2 = r4.allowedJoiningTimeMs
            long r0 = r0 + r2
            goto L15
        L10:
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L15:
            r4.joiningDeadlineMs = r0
            return
    }

    private void setSourceDrmSession(com.google.android.exoplayer2.drm.DrmSession<com.google.android.exoplayer2.drm.ExoMediaCrypto> r2) {
            r1 = this;
            com.google.android.exoplayer2.drm.DrmSession<com.google.android.exoplayer2.drm.ExoMediaCrypto> r0 = r1.sourceDrmSession
            com.google.android.exoplayer2.drm.DrmSession.replaceSession(r0, r2)
            r1.sourceDrmSession = r2
            return
    }

    private boolean shouldWaitForKeys(boolean r3) throws com.google.android.exoplayer2.ExoPlaybackException {
            r2 = this;
            com.google.android.exoplayer2.drm.DrmSession<com.google.android.exoplayer2.drm.ExoMediaCrypto> r0 = r2.decoderDrmSession
            r1 = 0
            if (r0 == 0) goto L2d
            if (r3 != 0) goto L12
            boolean r3 = r2.playClearSamplesWithoutKeys
            if (r3 != 0) goto L2d
            boolean r3 = r0.playClearSamplesWithoutKeys()
            if (r3 == 0) goto L12
            goto L2d
        L12:
            com.google.android.exoplayer2.drm.DrmSession<com.google.android.exoplayer2.drm.ExoMediaCrypto> r3 = r2.decoderDrmSession
            int r3 = r3.getState()
            r0 = 1
            if (r3 == r0) goto L20
            r2 = 4
            if (r3 == r2) goto L1f
            return r0
        L1f:
            return r1
        L20:
            com.google.android.exoplayer2.drm.DrmSession<com.google.android.exoplayer2.drm.ExoMediaCrypto> r3 = r2.decoderDrmSession
            com.google.android.exoplayer2.drm.DrmSession$DrmSessionException r3 = r3.getError()
            com.google.android.exoplayer2.Format r0 = r2.inputFormat
            com.google.android.exoplayer2.ExoPlaybackException r2 = r2.createRendererException(r3, r0)
            throw r2
        L2d:
            return r1
    }

    public abstract com.google.android.exoplayer2.decoder.SimpleDecoder<com.google.android.exoplayer2.video.VideoDecoderInputBuffer, ? extends com.google.android.exoplayer2.video.VideoDecoderOutputBuffer, ? extends com.google.android.exoplayer2.video.VideoDecoderException> createDecoder(com.google.android.exoplayer2.Format r1, com.google.android.exoplayer2.drm.ExoMediaCrypto r2) throws com.google.android.exoplayer2.video.VideoDecoderException;

    public void dropOutputBuffer(com.google.android.exoplayer2.video.VideoDecoderOutputBuffer r2) {
            r1 = this;
            r0 = 1
            r1.updateDroppedBufferCounters(r0)
            r2.release()
            return
    }

    public void flushDecoder() throws com.google.android.exoplayer2.ExoPlaybackException {
            r3 = this;
            r0 = 0
            r3.waitingForKeys = r0
            r3.buffersInCodecCount = r0
            int r1 = r3.decoderReinitializationState
            if (r1 == 0) goto L10
            r3.releaseDecoder()
            r3.maybeInitDecoder()
            return
        L10:
            r1 = 0
            r3.inputBuffer = r1
            com.google.android.exoplayer2.video.VideoDecoderOutputBuffer r2 = r3.outputBuffer
            if (r2 == 0) goto L1c
            r2.release()
            r3.outputBuffer = r1
        L1c:
            com.google.android.exoplayer2.decoder.SimpleDecoder<com.google.android.exoplayer2.video.VideoDecoderInputBuffer, ? extends com.google.android.exoplayer2.video.VideoDecoderOutputBuffer, ? extends com.google.android.exoplayer2.video.VideoDecoderException> r1 = r3.decoder
            r1.flush()
            r3.decoderReceivedBuffers = r0
            return
    }

    @Override // com.google.android.exoplayer2.Renderer
    public boolean isEnded() {
            r0 = this;
            boolean r0 = r0.outputStreamEnded
            return r0
    }

    @Override // com.google.android.exoplayer2.Renderer
    public boolean isReady() {
            r9 = this;
            boolean r0 = r9.waitingForKeys
            r1 = 0
            if (r0 == 0) goto L6
            return r1
        L6:
            com.google.android.exoplayer2.Format r0 = r9.inputFormat
            r2 = 1
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r0 == 0) goto L27
            boolean r0 = r9.isSourceReady()
            if (r0 != 0) goto L1a
            com.google.android.exoplayer2.video.VideoDecoderOutputBuffer r0 = r9.outputBuffer
            if (r0 == 0) goto L27
        L1a:
            boolean r0 = r9.renderedFirstFrame
            if (r0 != 0) goto L24
            boolean r0 = r9.hasOutput()
            if (r0 != 0) goto L27
        L24:
            r9.joiningDeadlineMs = r3
            return r2
        L27:
            long r5 = r9.joiningDeadlineMs
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 != 0) goto L2e
            return r1
        L2e:
            long r5 = android.os.SystemClock.elapsedRealtime()
            long r7 = r9.joiningDeadlineMs
            int r0 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r0 >= 0) goto L39
            return r2
        L39:
            r9.joiningDeadlineMs = r3
            return r1
    }

    public boolean maybeDropBuffersToKeyframe(long r3) throws com.google.android.exoplayer2.ExoPlaybackException {
            r2 = this;
            int r3 = r2.skipSource(r3)
            if (r3 != 0) goto L8
            r2 = 0
            return r2
        L8:
            com.google.android.exoplayer2.decoder.DecoderCounters r4 = r2.decoderCounters
            int r0 = r4.droppedToKeyframeCount
            r1 = 1
            int r0 = r0 + r1
            r4.droppedToKeyframeCount = r0
            int r4 = r2.buffersInCodecCount
            int r4 = r4 + r3
            r2.updateDroppedBufferCounters(r4)
            r2.flushDecoder()
            return r1
    }

    public void onDecoderInitialized(java.lang.String r1, long r2, long r4) {
            r0 = this;
            com.google.android.exoplayer2.video.VideoRendererEventListener$EventDispatcher r0 = r0.eventDispatcher
            r0.decoderInitialized(r1, r2, r4)
            return
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    public void onDisabled() {
            r2 = this;
            r0 = 0
            r2.inputFormat = r0
            r1 = 0
            r2.waitingForKeys = r1
            r2.clearReportedVideoSize()
            r2.clearRenderedFirstFrame()
            r2.setSourceDrmSession(r0)     // Catch: java.lang.Throwable -> L1a
            r2.releaseDecoder()     // Catch: java.lang.Throwable -> L1a
            com.google.android.exoplayer2.video.VideoRendererEventListener$EventDispatcher r0 = r2.eventDispatcher
            com.google.android.exoplayer2.decoder.DecoderCounters r2 = r2.decoderCounters
            r0.disabled(r2)
            return
        L1a:
            r0 = move-exception
            com.google.android.exoplayer2.video.VideoRendererEventListener$EventDispatcher r1 = r2.eventDispatcher
            com.google.android.exoplayer2.decoder.DecoderCounters r2 = r2.decoderCounters
            r1.disabled(r2)
            throw r0
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    public void onEnabled(boolean r2) throws com.google.android.exoplayer2.ExoPlaybackException {
            r1 = this;
            com.google.android.exoplayer2.drm.DrmSessionManager<com.google.android.exoplayer2.drm.ExoMediaCrypto> r2 = r1.drmSessionManager
            if (r2 == 0) goto Le
            boolean r0 = r1.drmResourcesAcquired
            if (r0 != 0) goto Le
            r0 = 1
            r1.drmResourcesAcquired = r0
            r2.prepare()
        Le:
            com.google.android.exoplayer2.decoder.DecoderCounters r2 = new com.google.android.exoplayer2.decoder.DecoderCounters
            r2.<init>()
            r1.decoderCounters = r2
            com.google.android.exoplayer2.video.VideoRendererEventListener$EventDispatcher r1 = r1.eventDispatcher
            r1.enabled(r2)
            return
    }

    public void onInputFormatChanged(com.google.android.exoplayer2.FormatHolder r5) throws com.google.android.exoplayer2.ExoPlaybackException {
            r4 = this;
            r0 = 1
            r4.waitingForFirstSampleInFormat = r0
            com.google.android.exoplayer2.Format r1 = r5.format
            java.lang.Object r1 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r1)
            com.google.android.exoplayer2.Format r1 = (com.google.android.exoplayer2.Format) r1
            boolean r2 = r5.includesDrmSession
            if (r2 == 0) goto L15
            com.google.android.exoplayer2.drm.DrmSession<?> r5 = r5.drmSession
            r4.setSourceDrmSession(r5)
            goto L21
        L15:
            com.google.android.exoplayer2.Format r5 = r4.inputFormat
            com.google.android.exoplayer2.drm.DrmSessionManager<com.google.android.exoplayer2.drm.ExoMediaCrypto> r2 = r4.drmSessionManager
            com.google.android.exoplayer2.drm.DrmSession<com.google.android.exoplayer2.drm.ExoMediaCrypto> r3 = r4.sourceDrmSession
            com.google.android.exoplayer2.drm.DrmSession r5 = r4.getUpdatedSourceDrmSession(r5, r1, r2, r3)
            r4.sourceDrmSession = r5
        L21:
            r4.inputFormat = r1
            com.google.android.exoplayer2.drm.DrmSession<com.google.android.exoplayer2.drm.ExoMediaCrypto> r5 = r4.sourceDrmSession
            com.google.android.exoplayer2.drm.DrmSession<com.google.android.exoplayer2.drm.ExoMediaCrypto> r1 = r4.decoderDrmSession
            if (r5 == r1) goto L36
            boolean r5 = r4.decoderReceivedBuffers
            if (r5 == 0) goto L30
            r4.decoderReinitializationState = r0
            goto L36
        L30:
            r4.releaseDecoder()
            r4.maybeInitDecoder()
        L36:
            com.google.android.exoplayer2.video.VideoRendererEventListener$EventDispatcher r5 = r4.eventDispatcher
            r0 = 0
            com.google.android.exoplayer2.Format r4 = r4.inputFormat
            r5.inputFormatChanged(r0, r4)
            return
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    public void onPositionReset(long r3, boolean r5) throws com.google.android.exoplayer2.ExoPlaybackException {
            r2 = this;
            r3 = 0
            r2.inputStreamEnded = r3
            r2.outputStreamEnded = r3
            r2.clearRenderedFirstFrame()
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r2.initialPositionUs = r0
            r2.consecutiveDroppedFrameCount = r3
            com.google.android.exoplayer2.decoder.SimpleDecoder<com.google.android.exoplayer2.video.VideoDecoderInputBuffer, ? extends com.google.android.exoplayer2.video.VideoDecoderOutputBuffer, ? extends com.google.android.exoplayer2.video.VideoDecoderException> r3 = r2.decoder
            if (r3 == 0) goto L18
            r2.flushDecoder()
        L18:
            if (r5 == 0) goto L1e
            r2.setJoiningDeadlineMs()
            goto L20
        L1e:
            r2.joiningDeadlineMs = r0
        L20:
            com.google.android.exoplayer2.util.TimedValueQueue<com.google.android.exoplayer2.Format> r2 = r2.formatQueue
            r2.clear()
            return
    }

    public void onProcessedOutputBuffer(long r1) {
            r0 = this;
            int r1 = r0.buffersInCodecCount
            int r1 = r1 + (-1)
            r0.buffersInCodecCount = r1
            return
    }

    public void onQueueInputBuffer(com.google.android.exoplayer2.video.VideoDecoderInputBuffer r1) {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    public void onReset() {
            r2 = this;
            com.google.android.exoplayer2.drm.DrmSessionManager<com.google.android.exoplayer2.drm.ExoMediaCrypto> r0 = r2.drmSessionManager
            if (r0 == 0) goto Le
            boolean r1 = r2.drmResourcesAcquired
            if (r1 == 0) goto Le
            r1 = 0
            r2.drmResourcesAcquired = r1
            r0.release()
        Le:
            return
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    public void onStarted() {
            r4 = this;
            r0 = 0
            r4.droppedFrames = r0
            long r0 = android.os.SystemClock.elapsedRealtime()
            r4.droppedFrameAccumulationStartTimeMs = r0
            long r0 = android.os.SystemClock.elapsedRealtime()
            r2 = 1000(0x3e8, double:4.94E-321)
            long r0 = r0 * r2
            r4.lastRenderTimeUs = r0
            return
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    public void onStopped() {
            r2 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r2.joiningDeadlineMs = r0
            r2.maybeNotifyDroppedFrames()
            return
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    public void onStreamChanged(com.google.android.exoplayer2.Format[] r1, long r2) throws com.google.android.exoplayer2.ExoPlaybackException {
            r0 = this;
            r0.outputStreamOffsetUs = r2
            super.onStreamChanged(r1, r2)
            return
    }

    public void releaseDecoder() {
            r3 = this;
            r0 = 0
            r3.inputBuffer = r0
            r3.outputBuffer = r0
            r1 = 0
            r3.decoderReinitializationState = r1
            r3.decoderReceivedBuffers = r1
            r3.buffersInCodecCount = r1
            com.google.android.exoplayer2.decoder.SimpleDecoder<com.google.android.exoplayer2.video.VideoDecoderInputBuffer, ? extends com.google.android.exoplayer2.video.VideoDecoderOutputBuffer, ? extends com.google.android.exoplayer2.video.VideoDecoderException> r1 = r3.decoder
            if (r1 == 0) goto L1d
            r1.release()
            r3.decoder = r0
            com.google.android.exoplayer2.decoder.DecoderCounters r1 = r3.decoderCounters
            int r2 = r1.decoderReleaseCount
            int r2 = r2 + 1
            r1.decoderReleaseCount = r2
        L1d:
            r3.setDecoderDrmSession(r0)
            return
    }

    @Override // com.google.android.exoplayer2.Renderer
    public void render(long r5, long r7) throws com.google.android.exoplayer2.ExoPlaybackException {
            r4 = this;
            boolean r0 = r4.outputStreamEnded
            if (r0 == 0) goto L5
            goto L5c
        L5:
            com.google.android.exoplayer2.Format r0 = r4.inputFormat
            if (r0 != 0) goto L31
            com.google.android.exoplayer2.FormatHolder r0 = r4.getFormatHolder()
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r1 = r4.flagsOnlyBuffer
            r1.clear()
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r1 = r4.flagsOnlyBuffer
            r2 = 1
            int r1 = r4.readSource(r0, r1, r2)
            r3 = -5
            if (r1 != r3) goto L20
            r4.onInputFormatChanged(r0)
            goto L31
        L20:
            r5 = -4
            if (r1 != r5) goto L5c
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r5 = r4.flagsOnlyBuffer
            boolean r5 = r5.isEndOfStream()
            com.google.android.exoplayer2.util.Assertions.checkState(r5)
            r4.inputStreamEnded = r2
            r4.outputStreamEnded = r2
            return
        L31:
            r4.maybeInitDecoder()
            com.google.android.exoplayer2.decoder.SimpleDecoder<com.google.android.exoplayer2.video.VideoDecoderInputBuffer, ? extends com.google.android.exoplayer2.video.VideoDecoderOutputBuffer, ? extends com.google.android.exoplayer2.video.VideoDecoderException> r0 = r4.decoder
            if (r0 == 0) goto L5c
            java.lang.String r0 = "drainAndFeed"
            com.google.android.exoplayer2.util.TraceUtil.beginSection(r0)     // Catch: com.google.android.exoplayer2.video.VideoDecoderException -> L54
        L3d:
            boolean r0 = r4.drainOutputBuffer(r5, r7)     // Catch: com.google.android.exoplayer2.video.VideoDecoderException -> L54
            if (r0 == 0) goto L44
            goto L3d
        L44:
            boolean r5 = r4.feedInputBuffer()     // Catch: com.google.android.exoplayer2.video.VideoDecoderException -> L54
            if (r5 == 0) goto L4b
            goto L44
        L4b:
            com.google.android.exoplayer2.util.TraceUtil.endSection()     // Catch: com.google.android.exoplayer2.video.VideoDecoderException -> L54
            com.google.android.exoplayer2.decoder.DecoderCounters r4 = r4.decoderCounters
            r4.ensureUpdated()
            return
        L54:
            r5 = move-exception
            com.google.android.exoplayer2.Format r6 = r4.inputFormat
            com.google.android.exoplayer2.ExoPlaybackException r4 = r4.createRendererException(r5, r6)
            throw r4
        L5c:
            return
    }

    public void renderOutputBuffer(com.google.android.exoplayer2.video.VideoDecoderOutputBuffer r3, long r4, com.google.android.exoplayer2.Format r6) throws com.google.android.exoplayer2.video.VideoDecoderException {
            r2 = this;
            long r4 = android.os.SystemClock.elapsedRealtime()
            r0 = 1000(0x3e8, double:4.94E-321)
            long r4 = r4 * r0
            long r4 = com.google.android.exoplayer2.C.msToUs(r4)
            r2.lastRenderTimeUs = r4
            int r4 = r3.mode
            r5 = 0
            r6 = 1
            if (r4 != r6) goto L19
            android.view.Surface r0 = r2.surface
            if (r0 == 0) goto L19
            r0 = r6
            goto L1a
        L19:
            r0 = r5
        L1a:
            if (r4 != 0) goto L22
            com.google.android.exoplayer2.video.VideoDecoderOutputBufferRenderer r4 = r2.outputBufferRenderer
            if (r4 == 0) goto L22
            r4 = r6
            goto L23
        L22:
            r4 = r5
        L23:
            if (r4 != 0) goto L2b
            if (r0 != 0) goto L2b
            r2.dropOutputBuffer(r3)
            return
        L2b:
            int r0 = r3.width
            int r1 = r3.height
            r2.maybeNotifyVideoSizeChanged(r0, r1)
            if (r4 == 0) goto L3a
            com.google.android.exoplayer2.video.VideoDecoderOutputBufferRenderer r4 = r2.outputBufferRenderer
            r4.setOutputBuffer(r3)
            goto L3f
        L3a:
            android.view.Surface r4 = r2.surface
            r2.renderOutputBufferToSurface(r3, r4)
        L3f:
            r2.consecutiveDroppedFrameCount = r5
            com.google.android.exoplayer2.decoder.DecoderCounters r3 = r2.decoderCounters
            int r4 = r3.renderedOutputBufferCount
            int r4 = r4 + r6
            r3.renderedOutputBufferCount = r4
            r2.maybeNotifyRenderedFirstFrame()
            return
    }

    public abstract void renderOutputBufferToSurface(com.google.android.exoplayer2.video.VideoDecoderOutputBuffer r1, android.view.Surface r2) throws com.google.android.exoplayer2.video.VideoDecoderException;

    public abstract void setDecoderOutputMode(int r1);

    public final void setOutputBufferRenderer(com.google.android.exoplayer2.video.VideoDecoderOutputBufferRenderer r2) {
            r1 = this;
            com.google.android.exoplayer2.video.VideoDecoderOutputBufferRenderer r0 = r1.outputBufferRenderer
            if (r0 == r2) goto L20
            r1.outputBufferRenderer = r2
            if (r2 == 0) goto L19
            r2 = 0
            r1.surface = r2
            r2 = 0
            r1.outputMode = r2
            com.google.android.exoplayer2.decoder.SimpleDecoder<com.google.android.exoplayer2.video.VideoDecoderInputBuffer, ? extends com.google.android.exoplayer2.video.VideoDecoderOutputBuffer, ? extends com.google.android.exoplayer2.video.VideoDecoderException> r0 = r1.decoder
            if (r0 == 0) goto L15
            r1.setDecoderOutputMode(r2)
        L15:
            r1.onOutputChanged()
            return
        L19:
            r2 = -1
            r1.outputMode = r2
            r1.onOutputRemoved()
            return
        L20:
            if (r2 == 0) goto L25
            r1.onOutputReset()
        L25:
            return
    }

    public final void setOutputSurface(android.view.Surface r2) {
            r1 = this;
            android.view.Surface r0 = r1.surface
            if (r0 == r2) goto L20
            r1.surface = r2
            if (r2 == 0) goto L19
            r2 = 0
            r1.outputBufferRenderer = r2
            r2 = 1
            r1.outputMode = r2
            com.google.android.exoplayer2.decoder.SimpleDecoder<com.google.android.exoplayer2.video.VideoDecoderInputBuffer, ? extends com.google.android.exoplayer2.video.VideoDecoderOutputBuffer, ? extends com.google.android.exoplayer2.video.VideoDecoderException> r0 = r1.decoder
            if (r0 == 0) goto L15
            r1.setDecoderOutputMode(r2)
        L15:
            r1.onOutputChanged()
            return
        L19:
            r2 = -1
            r1.outputMode = r2
            r1.onOutputRemoved()
            return
        L20:
            if (r2 == 0) goto L25
            r1.onOutputReset()
        L25:
            return
    }

    public boolean shouldDropBuffersToKeyframe(long r1, long r3) {
            r0 = this;
            boolean r0 = isBufferVeryLate(r1)
            return r0
    }

    public boolean shouldDropOutputBuffer(long r1, long r3) {
            r0 = this;
            boolean r0 = isBufferLate(r1)
            return r0
    }

    public boolean shouldForceRenderOutputBuffer(long r1, long r3) {
            r0 = this;
            boolean r0 = isBufferLate(r1)
            if (r0 == 0) goto Lf
            r0 = 100000(0x186a0, double:4.94066E-319)
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 <= 0) goto Lf
            r0 = 1
            return r0
        Lf:
            r0 = 0
            return r0
    }

    public void skipOutputBuffer(com.google.android.exoplayer2.video.VideoDecoderOutputBuffer r2) {
            r1 = this;
            com.google.android.exoplayer2.decoder.DecoderCounters r1 = r1.decoderCounters
            int r0 = r1.skippedOutputBufferCount
            int r0 = r0 + 1
            r1.skippedOutputBufferCount = r0
            r2.release()
            return
    }

    @Override // com.google.android.exoplayer2.RendererCapabilities
    public final int supportsFormat(com.google.android.exoplayer2.Format r2) {
            r1 = this;
            com.google.android.exoplayer2.drm.DrmSessionManager<com.google.android.exoplayer2.drm.ExoMediaCrypto> r0 = r1.drmSessionManager
            int r1 = r1.supportsFormatInternal(r0, r2)
            return r1
    }

    public abstract int supportsFormatInternal(com.google.android.exoplayer2.drm.DrmSessionManager<com.google.android.exoplayer2.drm.ExoMediaCrypto> r1, com.google.android.exoplayer2.Format r2);

    public void updateDroppedBufferCounters(int r3) {
            r2 = this;
            com.google.android.exoplayer2.decoder.DecoderCounters r0 = r2.decoderCounters
            int r1 = r0.droppedBufferCount
            int r1 = r1 + r3
            r0.droppedBufferCount = r1
            int r1 = r2.droppedFrames
            int r1 = r1 + r3
            r2.droppedFrames = r1
            int r1 = r2.consecutiveDroppedFrameCount
            int r1 = r1 + r3
            r2.consecutiveDroppedFrameCount = r1
            int r3 = r0.maxConsecutiveDroppedBufferCount
            int r3 = java.lang.Math.max(r1, r3)
            r0.maxConsecutiveDroppedBufferCount = r3
            int r3 = r2.maxDroppedFramesToNotify
            if (r3 <= 0) goto L24
            int r0 = r2.droppedFrames
            if (r0 < r3) goto L24
            r2.maybeNotifyDroppedFrames()
        L24:
            return
    }
}
