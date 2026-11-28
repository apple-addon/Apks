package com.google.android.exoplayer2.audio;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class SimpleDecoderAudioRenderer extends com.google.android.exoplayer2.BaseRenderer implements com.google.android.exoplayer2.util.MediaClock {
    private static final int REINITIALIZATION_STATE_NONE = 0;
    private static final int REINITIALIZATION_STATE_SIGNAL_END_OF_STREAM = 1;
    private static final int REINITIALIZATION_STATE_WAIT_END_OF_STREAM = 2;
    private boolean allowFirstBufferPositionDiscontinuity;
    private boolean allowPositionDiscontinuity;
    private final com.google.android.exoplayer2.audio.AudioSink audioSink;
    private boolean audioTrackNeedsConfigure;
    private long currentPositionUs;
    private com.google.android.exoplayer2.decoder.SimpleDecoder<com.google.android.exoplayer2.decoder.DecoderInputBuffer, ? extends com.google.android.exoplayer2.decoder.SimpleOutputBuffer, ? extends com.google.android.exoplayer2.audio.AudioDecoderException> decoder;
    private com.google.android.exoplayer2.decoder.DecoderCounters decoderCounters;
    private com.google.android.exoplayer2.drm.DrmSession<com.google.android.exoplayer2.drm.ExoMediaCrypto> decoderDrmSession;
    private boolean decoderReceivedBuffers;
    private int decoderReinitializationState;
    private boolean drmResourcesAcquired;
    private final com.google.android.exoplayer2.drm.DrmSessionManager<com.google.android.exoplayer2.drm.ExoMediaCrypto> drmSessionManager;
    private int encoderDelay;
    private int encoderPadding;
    private final com.google.android.exoplayer2.audio.AudioRendererEventListener.EventDispatcher eventDispatcher;
    private final com.google.android.exoplayer2.decoder.DecoderInputBuffer flagsOnlyBuffer;
    private com.google.android.exoplayer2.decoder.DecoderInputBuffer inputBuffer;
    private com.google.android.exoplayer2.Format inputFormat;
    private boolean inputStreamEnded;
    private com.google.android.exoplayer2.decoder.SimpleOutputBuffer outputBuffer;
    private boolean outputStreamEnded;
    private final boolean playClearSamplesWithoutKeys;
    private com.google.android.exoplayer2.drm.DrmSession<com.google.android.exoplayer2.drm.ExoMediaCrypto> sourceDrmSession;
    private boolean waitingForKeys;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.audio.SimpleDecoderAudioRenderer$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class AnonymousClass1 {
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class AudioSinkListener implements com.google.android.exoplayer2.audio.AudioSink.Listener {
        final /* synthetic */ com.google.android.exoplayer2.audio.SimpleDecoderAudioRenderer this$0;

        private AudioSinkListener(com.google.android.exoplayer2.audio.SimpleDecoderAudioRenderer r1) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                return
        }

        public /* synthetic */ AudioSinkListener(com.google.android.exoplayer2.audio.SimpleDecoderAudioRenderer r1, com.google.android.exoplayer2.audio.SimpleDecoderAudioRenderer.AnonymousClass1 r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.Listener
        public void onAudioSessionId(int r2) {
                r1 = this;
                com.google.android.exoplayer2.audio.SimpleDecoderAudioRenderer r0 = r1.this$0
                com.google.android.exoplayer2.audio.AudioRendererEventListener$EventDispatcher r0 = com.google.android.exoplayer2.audio.SimpleDecoderAudioRenderer.access$100(r0)
                r0.audioSessionId(r2)
                com.google.android.exoplayer2.audio.SimpleDecoderAudioRenderer r1 = r1.this$0
                r1.onAudioSessionId(r2)
                return
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.Listener
        public void onDeviceWithLowerSampleRate(int r1, int r2) {
                r0 = this;
                return
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.Listener
        public void onPositionDiscontinuity() {
                r1 = this;
                com.google.android.exoplayer2.audio.SimpleDecoderAudioRenderer r0 = r1.this$0
                r0.onAudioTrackPositionDiscontinuity()
                com.google.android.exoplayer2.audio.SimpleDecoderAudioRenderer r1 = r1.this$0
                r0 = 1
                com.google.android.exoplayer2.audio.SimpleDecoderAudioRenderer.access$202(r1, r0)
                return
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.Listener
        public void onUnderrun(int r8, long r9, long r11) {
                r7 = this;
                com.google.android.exoplayer2.audio.SimpleDecoderAudioRenderer r0 = r7.this$0
                com.google.android.exoplayer2.audio.AudioRendererEventListener$EventDispatcher r1 = com.google.android.exoplayer2.audio.SimpleDecoderAudioRenderer.access$100(r0)
                r2 = r8
                r3 = r9
                r5 = r11
                r1.audioTrackUnderrun(r2, r3, r5)
                com.google.android.exoplayer2.audio.SimpleDecoderAudioRenderer r7 = r7.this$0
                r7.onAudioTrackUnderrun(r8, r9, r11)
                return
        }
    }

    public SimpleDecoderAudioRenderer() {
            r2 = this;
            r0 = 0
            com.google.android.exoplayer2.audio.AudioProcessor[] r0 = new com.google.android.exoplayer2.audio.AudioProcessor[r0]
            r1 = 0
            r2.<init>(r1, r1, r0)
            return
    }

    public SimpleDecoderAudioRenderer(android.os.Handler r9, com.google.android.exoplayer2.audio.AudioRendererEventListener r10, com.google.android.exoplayer2.audio.AudioCapabilities r11) {
            r8 = this;
            r0 = 0
            com.google.android.exoplayer2.audio.AudioProcessor[] r7 = new com.google.android.exoplayer2.audio.AudioProcessor[r0]
            r5 = 0
            r6 = 0
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return
    }

    public SimpleDecoderAudioRenderer(android.os.Handler r2, com.google.android.exoplayer2.audio.AudioRendererEventListener r3, com.google.android.exoplayer2.audio.AudioCapabilities r4, com.google.android.exoplayer2.drm.DrmSessionManager<com.google.android.exoplayer2.drm.ExoMediaCrypto> r5, boolean r6, com.google.android.exoplayer2.audio.AudioProcessor... r7) {
            r1 = this;
            r0 = r4
            r4 = r5
            r5 = r6
            com.google.android.exoplayer2.audio.DefaultAudioSink r6 = new com.google.android.exoplayer2.audio.DefaultAudioSink
            r6.<init>(r0, r7)
            r1.<init>(r2, r3, r4, r5, r6)
            return
    }

    public SimpleDecoderAudioRenderer(android.os.Handler r2, com.google.android.exoplayer2.audio.AudioRendererEventListener r3, com.google.android.exoplayer2.drm.DrmSessionManager<com.google.android.exoplayer2.drm.ExoMediaCrypto> r4, boolean r5, com.google.android.exoplayer2.audio.AudioSink r6) {
            r1 = this;
            r0 = 1
            r1.<init>(r0)
            r1.drmSessionManager = r4
            r1.playClearSamplesWithoutKeys = r5
            com.google.android.exoplayer2.audio.AudioRendererEventListener$EventDispatcher r4 = new com.google.android.exoplayer2.audio.AudioRendererEventListener$EventDispatcher
            r4.<init>(r2, r3)
            r1.eventDispatcher = r4
            r1.audioSink = r6
            com.google.android.exoplayer2.audio.SimpleDecoderAudioRenderer$AudioSinkListener r2 = new com.google.android.exoplayer2.audio.SimpleDecoderAudioRenderer$AudioSinkListener
            r3 = 0
            r2.<init>(r1, r3)
            r6.setListener(r2)
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r2 = com.google.android.exoplayer2.decoder.DecoderInputBuffer.newFlagsOnlyInstance()
            r1.flagsOnlyBuffer = r2
            r2 = 0
            r1.decoderReinitializationState = r2
            r1.audioTrackNeedsConfigure = r0
            return
    }

    public SimpleDecoderAudioRenderer(android.os.Handler r8, com.google.android.exoplayer2.audio.AudioRendererEventListener r9, com.google.android.exoplayer2.audio.AudioProcessor... r10) {
            r7 = this;
            r4 = 0
            r5 = 0
            r3 = 0
            r0 = r7
            r1 = r8
            r2 = r9
            r6 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public static /* synthetic */ com.google.android.exoplayer2.audio.AudioRendererEventListener.EventDispatcher access$100(com.google.android.exoplayer2.audio.SimpleDecoderAudioRenderer r0) {
            com.google.android.exoplayer2.audio.AudioRendererEventListener$EventDispatcher r0 = r0.eventDispatcher
            return r0
    }

    public static /* synthetic */ boolean access$202(com.google.android.exoplayer2.audio.SimpleDecoderAudioRenderer r0, boolean r1) {
            r0.allowPositionDiscontinuity = r1
            return r1
    }

    private boolean drainOutputBuffer() throws com.google.android.exoplayer2.ExoPlaybackException, com.google.android.exoplayer2.audio.AudioDecoderException, com.google.android.exoplayer2.audio.AudioSink.ConfigurationException, com.google.android.exoplayer2.audio.AudioSink.InitializationException, com.google.android.exoplayer2.audio.AudioSink.WriteException {
            r12 = this;
            com.google.android.exoplayer2.decoder.SimpleOutputBuffer r0 = r12.outputBuffer
            r1 = 0
            if (r0 != 0) goto L22
            com.google.android.exoplayer2.decoder.SimpleDecoder<com.google.android.exoplayer2.decoder.DecoderInputBuffer, ? extends com.google.android.exoplayer2.decoder.SimpleOutputBuffer, ? extends com.google.android.exoplayer2.audio.AudioDecoderException> r0 = r12.decoder
            com.google.android.exoplayer2.decoder.OutputBuffer r0 = r0.dequeueOutputBuffer()
            com.google.android.exoplayer2.decoder.SimpleOutputBuffer r0 = (com.google.android.exoplayer2.decoder.SimpleOutputBuffer) r0
            r12.outputBuffer = r0
            if (r0 != 0) goto L12
            return r1
        L12:
            int r0 = r0.skippedOutputBufferCount
            if (r0 <= 0) goto L22
            com.google.android.exoplayer2.decoder.DecoderCounters r2 = r12.decoderCounters
            int r3 = r2.skippedOutputBufferCount
            int r3 = r3 + r0
            r2.skippedOutputBufferCount = r3
            com.google.android.exoplayer2.audio.AudioSink r0 = r12.audioSink
            r0.handleDiscontinuity()
        L22:
            com.google.android.exoplayer2.decoder.SimpleOutputBuffer r0 = r12.outputBuffer
            boolean r0 = r0.isEndOfStream()
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L45
            int r0 = r12.decoderReinitializationState
            r4 = 2
            if (r0 != r4) goto L3a
            r12.releaseDecoder()
            r12.maybeInitDecoder()
            r12.audioTrackNeedsConfigure = r3
            goto L44
        L3a:
            com.google.android.exoplayer2.decoder.SimpleOutputBuffer r0 = r12.outputBuffer
            r0.release()
            r12.outputBuffer = r2
            r12.processEndOfStream()
        L44:
            return r1
        L45:
            boolean r0 = r12.audioTrackNeedsConfigure
            if (r0 == 0) goto L60
            com.google.android.exoplayer2.Format r0 = r12.getOutputFormat()
            com.google.android.exoplayer2.audio.AudioSink r4 = r12.audioSink
            int r5 = r0.pcmEncoding
            int r6 = r0.channelCount
            int r7 = r0.sampleRate
            int r10 = r12.encoderDelay
            int r11 = r12.encoderPadding
            r8 = 0
            r9 = 0
            r4.configure(r5, r6, r7, r8, r9, r10, r11)
            r12.audioTrackNeedsConfigure = r1
        L60:
            com.google.android.exoplayer2.audio.AudioSink r0 = r12.audioSink
            com.google.android.exoplayer2.decoder.SimpleOutputBuffer r4 = r12.outputBuffer
            java.nio.ByteBuffer r5 = r4.data
            long r6 = r4.timeUs
            boolean r0 = r0.handleBuffer(r5, r6)
            if (r0 == 0) goto L7d
            com.google.android.exoplayer2.decoder.DecoderCounters r0 = r12.decoderCounters
            int r1 = r0.renderedOutputBufferCount
            int r1 = r1 + r3
            r0.renderedOutputBufferCount = r1
            com.google.android.exoplayer2.decoder.SimpleOutputBuffer r0 = r12.outputBuffer
            r0.release()
            r12.outputBuffer = r2
            return r3
        L7d:
            return r1
    }

    private boolean feedInputBuffer() throws com.google.android.exoplayer2.audio.AudioDecoderException, com.google.android.exoplayer2.ExoPlaybackException {
            r6 = this;
            com.google.android.exoplayer2.decoder.SimpleDecoder<com.google.android.exoplayer2.decoder.DecoderInputBuffer, ? extends com.google.android.exoplayer2.decoder.SimpleOutputBuffer, ? extends com.google.android.exoplayer2.audio.AudioDecoderException> r0 = r6.decoder
            r1 = 0
            if (r0 == 0) goto L90
            int r2 = r6.decoderReinitializationState
            r3 = 2
            if (r2 == r3) goto L90
            boolean r2 = r6.inputStreamEnded
            if (r2 == 0) goto L10
            goto L90
        L10:
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r2 = r6.inputBuffer
            if (r2 != 0) goto L1d
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r0 = r0.dequeueInputBuffer()
            r6.inputBuffer = r0
            if (r0 != 0) goto L1d
            return r1
        L1d:
            int r0 = r6.decoderReinitializationState
            r2 = 0
            r4 = 1
            if (r0 != r4) goto L35
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r0 = r6.inputBuffer
            r4 = 4
            r0.setFlags(r4)
            com.google.android.exoplayer2.decoder.SimpleDecoder<com.google.android.exoplayer2.decoder.DecoderInputBuffer, ? extends com.google.android.exoplayer2.decoder.SimpleOutputBuffer, ? extends com.google.android.exoplayer2.audio.AudioDecoderException> r0 = r6.decoder
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r4 = r6.inputBuffer
            r0.queueInputBuffer(r4)
            r6.inputBuffer = r2
            r6.decoderReinitializationState = r3
            return r1
        L35:
            com.google.android.exoplayer2.FormatHolder r0 = r6.getFormatHolder()
            boolean r3 = r6.waitingForKeys
            if (r3 == 0) goto L3f
            r3 = -4
            goto L45
        L3f:
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r3 = r6.inputBuffer
            int r3 = r6.readSource(r0, r3, r1)
        L45:
            r5 = -3
            if (r3 != r5) goto L49
            return r1
        L49:
            r5 = -5
            if (r3 != r5) goto L50
            r6.onInputFormatChanged(r0)
            return r4
        L50:
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r0 = r6.inputBuffer
            boolean r0 = r0.isEndOfStream()
            if (r0 == 0) goto L64
            r6.inputStreamEnded = r4
            com.google.android.exoplayer2.decoder.SimpleDecoder<com.google.android.exoplayer2.decoder.DecoderInputBuffer, ? extends com.google.android.exoplayer2.decoder.SimpleOutputBuffer, ? extends com.google.android.exoplayer2.audio.AudioDecoderException> r0 = r6.decoder
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r3 = r6.inputBuffer
            r0.queueInputBuffer(r3)
            r6.inputBuffer = r2
            return r1
        L64:
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r0 = r6.inputBuffer
            boolean r0 = r0.isEncrypted()
            boolean r0 = r6.shouldWaitForKeys(r0)
            r6.waitingForKeys = r0
            if (r0 == 0) goto L73
            return r1
        L73:
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r0 = r6.inputBuffer
            r0.flip()
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r0 = r6.inputBuffer
            r6.onQueueInputBuffer(r0)
            com.google.android.exoplayer2.decoder.SimpleDecoder<com.google.android.exoplayer2.decoder.DecoderInputBuffer, ? extends com.google.android.exoplayer2.decoder.SimpleOutputBuffer, ? extends com.google.android.exoplayer2.audio.AudioDecoderException> r0 = r6.decoder
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r1 = r6.inputBuffer
            r0.queueInputBuffer(r1)
            r6.decoderReceivedBuffers = r4
            com.google.android.exoplayer2.decoder.DecoderCounters r0 = r6.decoderCounters
            int r1 = r0.inputBufferCount
            int r1 = r1 + r4
            r0.inputBufferCount = r1
            r6.inputBuffer = r2
            return r4
        L90:
            return r1
    }

    private void flushDecoder() throws com.google.android.exoplayer2.ExoPlaybackException {
            r3 = this;
            r0 = 0
            r3.waitingForKeys = r0
            int r1 = r3.decoderReinitializationState
            if (r1 == 0) goto Le
            r3.releaseDecoder()
            r3.maybeInitDecoder()
            return
        Le:
            r1 = 0
            r3.inputBuffer = r1
            com.google.android.exoplayer2.decoder.SimpleOutputBuffer r2 = r3.outputBuffer
            if (r2 == 0) goto L1a
            r2.release()
            r3.outputBuffer = r1
        L1a:
            com.google.android.exoplayer2.decoder.SimpleDecoder<com.google.android.exoplayer2.decoder.DecoderInputBuffer, ? extends com.google.android.exoplayer2.decoder.SimpleOutputBuffer, ? extends com.google.android.exoplayer2.audio.AudioDecoderException> r1 = r3.decoder
            r1.flush()
            r3.decoderReceivedBuffers = r0
            return
    }

    private void maybeInitDecoder() throws com.google.android.exoplayer2.ExoPlaybackException {
            r9 = this;
            com.google.android.exoplayer2.decoder.SimpleDecoder<com.google.android.exoplayer2.decoder.DecoderInputBuffer, ? extends com.google.android.exoplayer2.decoder.SimpleOutputBuffer, ? extends com.google.android.exoplayer2.audio.AudioDecoderException> r0 = r9.decoder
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
            long r1 = android.os.SystemClock.elapsedRealtime()     // Catch: com.google.android.exoplayer2.audio.AudioDecoderException -> L4d
            java.lang.String r3 = "createAudioDecoder"
            com.google.android.exoplayer2.util.TraceUtil.beginSection(r3)     // Catch: com.google.android.exoplayer2.audio.AudioDecoderException -> L4d
            com.google.android.exoplayer2.Format r3 = r9.inputFormat     // Catch: com.google.android.exoplayer2.audio.AudioDecoderException -> L4d
            com.google.android.exoplayer2.decoder.SimpleDecoder r0 = r9.createDecoder(r3, r0)     // Catch: com.google.android.exoplayer2.audio.AudioDecoderException -> L4d
            r9.decoder = r0     // Catch: com.google.android.exoplayer2.audio.AudioDecoderException -> L4d
            com.google.android.exoplayer2.util.TraceUtil.endSection()     // Catch: com.google.android.exoplayer2.audio.AudioDecoderException -> L4d
            long r5 = android.os.SystemClock.elapsedRealtime()     // Catch: com.google.android.exoplayer2.audio.AudioDecoderException -> L4d
            com.google.android.exoplayer2.audio.AudioRendererEventListener$EventDispatcher r3 = r9.eventDispatcher     // Catch: com.google.android.exoplayer2.audio.AudioDecoderException -> L4d
            com.google.android.exoplayer2.decoder.SimpleDecoder<com.google.android.exoplayer2.decoder.DecoderInputBuffer, ? extends com.google.android.exoplayer2.decoder.SimpleOutputBuffer, ? extends com.google.android.exoplayer2.audio.AudioDecoderException> r0 = r9.decoder     // Catch: com.google.android.exoplayer2.audio.AudioDecoderException -> L4d
            java.lang.String r4 = r0.getName()     // Catch: com.google.android.exoplayer2.audio.AudioDecoderException -> L4d
            long r7 = r5 - r1
            r3.decoderInitialized(r4, r5, r7)     // Catch: com.google.android.exoplayer2.audio.AudioDecoderException -> L4d
            com.google.android.exoplayer2.decoder.DecoderCounters r0 = r9.decoderCounters     // Catch: com.google.android.exoplayer2.audio.AudioDecoderException -> L4d
            int r1 = r0.decoderInitCount     // Catch: com.google.android.exoplayer2.audio.AudioDecoderException -> L4d
            int r1 = r1 + 1
            r0.decoderInitCount = r1     // Catch: com.google.android.exoplayer2.audio.AudioDecoderException -> L4d
            return
        L4d:
            r0 = move-exception
            com.google.android.exoplayer2.Format r1 = r9.inputFormat
            com.google.android.exoplayer2.ExoPlaybackException r9 = r9.createRendererException(r0, r1)
            throw r9
    }

    private void onInputFormatChanged(com.google.android.exoplayer2.FormatHolder r4) throws com.google.android.exoplayer2.ExoPlaybackException {
            r3 = this;
            com.google.android.exoplayer2.Format r0 = r4.format
            java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
            com.google.android.exoplayer2.Format r0 = (com.google.android.exoplayer2.Format) r0
            boolean r1 = r4.includesDrmSession
            if (r1 == 0) goto L12
            com.google.android.exoplayer2.drm.DrmSession<?> r4 = r4.drmSession
            r3.setSourceDrmSession(r4)
            goto L1e
        L12:
            com.google.android.exoplayer2.Format r4 = r3.inputFormat
            com.google.android.exoplayer2.drm.DrmSessionManager<com.google.android.exoplayer2.drm.ExoMediaCrypto> r1 = r3.drmSessionManager
            com.google.android.exoplayer2.drm.DrmSession<com.google.android.exoplayer2.drm.ExoMediaCrypto> r2 = r3.sourceDrmSession
            com.google.android.exoplayer2.drm.DrmSession r4 = r3.getUpdatedSourceDrmSession(r4, r0, r1, r2)
            r3.sourceDrmSession = r4
        L1e:
            com.google.android.exoplayer2.Format r4 = r3.inputFormat
            r3.inputFormat = r0
            boolean r4 = r3.canKeepCodec(r4, r0)
            if (r4 != 0) goto L38
            boolean r4 = r3.decoderReceivedBuffers
            r0 = 1
            if (r4 == 0) goto L30
            r3.decoderReinitializationState = r0
            goto L38
        L30:
            r3.releaseDecoder()
            r3.maybeInitDecoder()
            r3.audioTrackNeedsConfigure = r0
        L38:
            com.google.android.exoplayer2.Format r4 = r3.inputFormat
            int r0 = r4.encoderDelay
            r3.encoderDelay = r0
            int r0 = r4.encoderPadding
            r3.encoderPadding = r0
            com.google.android.exoplayer2.audio.AudioRendererEventListener$EventDispatcher r3 = r3.eventDispatcher
            r0 = 0
            r3.inputFormatChanged(r0, r4)
            return
    }

    private void onQueueInputBuffer(com.google.android.exoplayer2.decoder.DecoderInputBuffer r5) {
            r4 = this;
            boolean r0 = r4.allowFirstBufferPositionDiscontinuity
            if (r0 == 0) goto L21
            boolean r0 = r5.isDecodeOnly()
            if (r0 != 0) goto L21
            long r0 = r5.timeUs
            long r2 = r4.currentPositionUs
            long r0 = r0 - r2
            long r0 = java.lang.Math.abs(r0)
            r2 = 500000(0x7a120, double:2.47033E-318)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L1e
            long r0 = r5.timeUs
            r4.currentPositionUs = r0
        L1e:
            r5 = 0
            r4.allowFirstBufferPositionDiscontinuity = r5
        L21:
            return
    }

    private void processEndOfStream() throws com.google.android.exoplayer2.ExoPlaybackException {
            r2 = this;
            r0 = 1
            r2.outputStreamEnded = r0
            com.google.android.exoplayer2.audio.AudioSink r0 = r2.audioSink     // Catch: com.google.android.exoplayer2.audio.AudioSink.WriteException -> L9
            r0.playToEndOfStream()     // Catch: com.google.android.exoplayer2.audio.AudioSink.WriteException -> L9
            return
        L9:
            r0 = move-exception
            com.google.android.exoplayer2.Format r1 = r2.inputFormat
            com.google.android.exoplayer2.ExoPlaybackException r2 = r2.createRendererException(r0, r1)
            throw r2
    }

    private void releaseDecoder() {
            r3 = this;
            r0 = 0
            r3.inputBuffer = r0
            r3.outputBuffer = r0
            r1 = 0
            r3.decoderReinitializationState = r1
            r3.decoderReceivedBuffers = r1
            com.google.android.exoplayer2.decoder.SimpleDecoder<com.google.android.exoplayer2.decoder.DecoderInputBuffer, ? extends com.google.android.exoplayer2.decoder.SimpleOutputBuffer, ? extends com.google.android.exoplayer2.audio.AudioDecoderException> r1 = r3.decoder
            if (r1 == 0) goto L1b
            r1.release()
            r3.decoder = r0
            com.google.android.exoplayer2.decoder.DecoderCounters r1 = r3.decoderCounters
            int r2 = r1.decoderReleaseCount
            int r2 = r2 + 1
            r1.decoderReleaseCount = r2
        L1b:
            r3.setDecoderDrmSession(r0)
            return
    }

    private void setDecoderDrmSession(com.google.android.exoplayer2.drm.DrmSession<com.google.android.exoplayer2.drm.ExoMediaCrypto> r2) {
            r1 = this;
            com.google.android.exoplayer2.drm.DrmSession<com.google.android.exoplayer2.drm.ExoMediaCrypto> r0 = r1.decoderDrmSession
            com.google.android.exoplayer2.drm.DrmSession.replaceSession(r0, r2)
            r1.decoderDrmSession = r2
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

    private void updateCurrentPosition() {
            r4 = this;
            com.google.android.exoplayer2.audio.AudioSink r0 = r4.audioSink
            boolean r1 = r4.isEnded()
            long r0 = r0.getCurrentPositionUs(r1)
            r2 = -9223372036854775808
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L20
            boolean r2 = r4.allowPositionDiscontinuity
            if (r2 == 0) goto L15
            goto L1b
        L15:
            long r2 = r4.currentPositionUs
            long r0 = java.lang.Math.max(r2, r0)
        L1b:
            r4.currentPositionUs = r0
            r0 = 0
            r4.allowPositionDiscontinuity = r0
        L20:
            return
    }

    public boolean canKeepCodec(com.google.android.exoplayer2.Format r1, com.google.android.exoplayer2.Format r2) {
            r0 = this;
            r0 = 0
            return r0
    }

    public abstract com.google.android.exoplayer2.decoder.SimpleDecoder<com.google.android.exoplayer2.decoder.DecoderInputBuffer, ? extends com.google.android.exoplayer2.decoder.SimpleOutputBuffer, ? extends com.google.android.exoplayer2.audio.AudioDecoderException> createDecoder(com.google.android.exoplayer2.Format r1, com.google.android.exoplayer2.drm.ExoMediaCrypto r2) throws com.google.android.exoplayer2.audio.AudioDecoderException;

    @Override // com.google.android.exoplayer2.BaseRenderer, com.google.android.exoplayer2.Renderer
    public com.google.android.exoplayer2.util.MediaClock getMediaClock() {
            r0 = this;
            return r0
    }

    public abstract com.google.android.exoplayer2.Format getOutputFormat();

    @Override // com.google.android.exoplayer2.util.MediaClock
    public com.google.android.exoplayer2.PlaybackParameters getPlaybackParameters() {
            r0 = this;
            com.google.android.exoplayer2.audio.AudioSink r0 = r0.audioSink
            com.google.android.exoplayer2.PlaybackParameters r0 = r0.getPlaybackParameters()
            return r0
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    public long getPositionUs() {
            r2 = this;
            int r0 = r2.getState()
            r1 = 2
            if (r0 != r1) goto La
            r2.updateCurrentPosition()
        La:
            long r0 = r2.currentPositionUs
            return r0
    }

    @Override // com.google.android.exoplayer2.BaseRenderer, com.google.android.exoplayer2.PlayerMessage.Target
    public void handleMessage(int r2, java.lang.Object r3) throws com.google.android.exoplayer2.ExoPlaybackException {
            r1 = this;
            r0 = 2
            if (r2 == r0) goto L1d
            r0 = 3
            if (r2 == r0) goto L15
            r0 = 5
            if (r2 == r0) goto Ld
            super.handleMessage(r2, r3)
            return
        Ld:
            com.google.android.exoplayer2.audio.AuxEffectInfo r3 = (com.google.android.exoplayer2.audio.AuxEffectInfo) r3
            com.google.android.exoplayer2.audio.AudioSink r1 = r1.audioSink
            r1.setAuxEffectInfo(r3)
            return
        L15:
            com.google.android.exoplayer2.audio.AudioAttributes r3 = (com.google.android.exoplayer2.audio.AudioAttributes) r3
            com.google.android.exoplayer2.audio.AudioSink r1 = r1.audioSink
            r1.setAudioAttributes(r3)
            return
        L1d:
            com.google.android.exoplayer2.audio.AudioSink r1 = r1.audioSink
            java.lang.Float r3 = (java.lang.Float) r3
            float r2 = r3.floatValue()
            r1.setVolume(r2)
            return
    }

    @Override // com.google.android.exoplayer2.Renderer
    public boolean isEnded() {
            r1 = this;
            boolean r0 = r1.outputStreamEnded
            if (r0 == 0) goto Le
            com.google.android.exoplayer2.audio.AudioSink r1 = r1.audioSink
            boolean r1 = r1.isEnded()
            if (r1 == 0) goto Le
            r1 = 1
            return r1
        Le:
            r1 = 0
            return r1
    }

    @Override // com.google.android.exoplayer2.Renderer
    public boolean isReady() {
            r1 = this;
            com.google.android.exoplayer2.audio.AudioSink r0 = r1.audioSink
            boolean r0 = r0.hasPendingData()
            if (r0 != 0) goto L1d
            com.google.android.exoplayer2.Format r0 = r1.inputFormat
            if (r0 == 0) goto L1b
            boolean r0 = r1.waitingForKeys
            if (r0 != 0) goto L1b
            boolean r0 = r1.isSourceReady()
            if (r0 != 0) goto L1d
            com.google.android.exoplayer2.decoder.SimpleOutputBuffer r1 = r1.outputBuffer
            if (r1 == 0) goto L1b
            goto L1d
        L1b:
            r1 = 0
            return r1
        L1d:
            r1 = 1
            return r1
    }

    public void onAudioSessionId(int r1) {
            r0 = this;
            return
    }

    public void onAudioTrackPositionDiscontinuity() {
            r0 = this;
            return
    }

    public void onAudioTrackUnderrun(int r1, long r2, long r4) {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    public void onDisabled() {
            r2 = this;
            r0 = 0
            r2.inputFormat = r0
            r1 = 1
            r2.audioTrackNeedsConfigure = r1
            r1 = 0
            r2.waitingForKeys = r1
            r2.setSourceDrmSession(r0)     // Catch: java.lang.Throwable -> L1c
            r2.releaseDecoder()     // Catch: java.lang.Throwable -> L1c
            com.google.android.exoplayer2.audio.AudioSink r0 = r2.audioSink     // Catch: java.lang.Throwable -> L1c
            r0.reset()     // Catch: java.lang.Throwable -> L1c
            com.google.android.exoplayer2.audio.AudioRendererEventListener$EventDispatcher r0 = r2.eventDispatcher
            com.google.android.exoplayer2.decoder.DecoderCounters r2 = r2.decoderCounters
            r0.disabled(r2)
            return
        L1c:
            r0 = move-exception
            com.google.android.exoplayer2.audio.AudioRendererEventListener$EventDispatcher r1 = r2.eventDispatcher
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
            com.google.android.exoplayer2.audio.AudioRendererEventListener$EventDispatcher r0 = r1.eventDispatcher
            r0.enabled(r2)
            com.google.android.exoplayer2.RendererConfiguration r2 = r1.getConfiguration()
            int r2 = r2.tunnelingAudioSessionId
            if (r2 == 0) goto L28
            com.google.android.exoplayer2.audio.AudioSink r1 = r1.audioSink
            r1.enableTunnelingV21(r2)
            return
        L28:
            com.google.android.exoplayer2.audio.AudioSink r1 = r1.audioSink
            r1.disableTunneling()
            return
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    public void onPositionReset(long r1, boolean r3) throws com.google.android.exoplayer2.ExoPlaybackException {
            r0 = this;
            com.google.android.exoplayer2.audio.AudioSink r3 = r0.audioSink
            r3.flush()
            r0.currentPositionUs = r1
            r1 = 1
            r0.allowFirstBufferPositionDiscontinuity = r1
            r0.allowPositionDiscontinuity = r1
            r1 = 0
            r0.inputStreamEnded = r1
            r0.outputStreamEnded = r1
            com.google.android.exoplayer2.decoder.SimpleDecoder<com.google.android.exoplayer2.decoder.DecoderInputBuffer, ? extends com.google.android.exoplayer2.decoder.SimpleOutputBuffer, ? extends com.google.android.exoplayer2.audio.AudioDecoderException> r1 = r0.decoder
            if (r1 == 0) goto L18
            r0.flushDecoder()
        L18:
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
            r0 = this;
            com.google.android.exoplayer2.audio.AudioSink r0 = r0.audioSink
            r0.play()
            return
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    public void onStopped() {
            r0 = this;
            r0.updateCurrentPosition()
            com.google.android.exoplayer2.audio.AudioSink r0 = r0.audioSink
            r0.pause()
            return
    }

    @Override // com.google.android.exoplayer2.Renderer
    public void render(long r1, long r3) throws com.google.android.exoplayer2.ExoPlaybackException {
            r0 = this;
            boolean r1 = r0.outputStreamEnded
            if (r1 == 0) goto L12
            com.google.android.exoplayer2.audio.AudioSink r1 = r0.audioSink     // Catch: com.google.android.exoplayer2.audio.AudioSink.WriteException -> La
            r1.playToEndOfStream()     // Catch: com.google.android.exoplayer2.audio.AudioSink.WriteException -> La
            return
        La:
            r1 = move-exception
            com.google.android.exoplayer2.Format r2 = r0.inputFormat
            com.google.android.exoplayer2.ExoPlaybackException r0 = r0.createRendererException(r1, r2)
            throw r0
        L12:
            com.google.android.exoplayer2.Format r1 = r0.inputFormat
            if (r1 != 0) goto L3f
            com.google.android.exoplayer2.FormatHolder r1 = r0.getFormatHolder()
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r2 = r0.flagsOnlyBuffer
            r2.clear()
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r2 = r0.flagsOnlyBuffer
            r3 = 1
            int r2 = r0.readSource(r1, r2, r3)
            r4 = -5
            if (r2 != r4) goto L2d
            r0.onInputFormatChanged(r1)
            goto L3f
        L2d:
            r1 = -4
            if (r2 != r1) goto L6a
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r1 = r0.flagsOnlyBuffer
            boolean r1 = r1.isEndOfStream()
            com.google.android.exoplayer2.util.Assertions.checkState(r1)
            r0.inputStreamEnded = r3
            r0.processEndOfStream()
            return
        L3f:
            r0.maybeInitDecoder()
            com.google.android.exoplayer2.decoder.SimpleDecoder<com.google.android.exoplayer2.decoder.DecoderInputBuffer, ? extends com.google.android.exoplayer2.decoder.SimpleOutputBuffer, ? extends com.google.android.exoplayer2.audio.AudioDecoderException> r1 = r0.decoder
            if (r1 == 0) goto L6a
            java.lang.String r1 = "drainAndFeed"
            com.google.android.exoplayer2.util.TraceUtil.beginSection(r1)     // Catch: java.lang.Throwable -> L62
        L4b:
            boolean r1 = r0.drainOutputBuffer()     // Catch: java.lang.Throwable -> L62
            if (r1 == 0) goto L52
            goto L4b
        L52:
            boolean r1 = r0.feedInputBuffer()     // Catch: java.lang.Throwable -> L62
            if (r1 == 0) goto L59
            goto L52
        L59:
            com.google.android.exoplayer2.util.TraceUtil.endSection()     // Catch: java.lang.Throwable -> L62
            com.google.android.exoplayer2.decoder.DecoderCounters r0 = r0.decoderCounters
            r0.ensureUpdated()
            return
        L62:
            r1 = move-exception
            com.google.android.exoplayer2.Format r2 = r0.inputFormat
            com.google.android.exoplayer2.ExoPlaybackException r0 = r0.createRendererException(r1, r2)
            throw r0
        L6a:
            return
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    public void setPlaybackParameters(com.google.android.exoplayer2.PlaybackParameters r1) {
            r0 = this;
            com.google.android.exoplayer2.audio.AudioSink r0 = r0.audioSink
            r0.setPlaybackParameters(r1)
            return
    }

    @Override // com.google.android.exoplayer2.RendererCapabilities
    public final int supportsFormat(com.google.android.exoplayer2.Format r3) {
            r2 = this;
            java.lang.String r0 = r3.sampleMimeType
            boolean r0 = com.google.android.exoplayer2.util.MimeTypes.isAudio(r0)
            r1 = 0
            if (r0 != 0) goto Le
            int r2 = com.google.android.exoplayer2.RendererCapabilities.create(r1)
            return r2
        Le:
            com.google.android.exoplayer2.drm.DrmSessionManager<com.google.android.exoplayer2.drm.ExoMediaCrypto> r0 = r2.drmSessionManager
            int r2 = r2.supportsFormatInternal(r0, r3)
            r3 = 2
            if (r2 > r3) goto L1c
            int r2 = com.google.android.exoplayer2.RendererCapabilities.create(r2)
            return r2
        L1c:
            int r3 = com.google.android.exoplayer2.util.Util.SDK_INT
            r0 = 21
            if (r3 < r0) goto L24
            r1 = 32
        L24:
            r3 = 8
            int r2 = com.google.android.exoplayer2.RendererCapabilities.create(r2, r3, r1)
            return r2
    }

    public abstract int supportsFormatInternal(com.google.android.exoplayer2.drm.DrmSessionManager<com.google.android.exoplayer2.drm.ExoMediaCrypto> r1, com.google.android.exoplayer2.Format r2);

    public final boolean supportsOutput(int r1, int r2) {
            r0 = this;
            com.google.android.exoplayer2.audio.AudioSink r0 = r0.audioSink
            boolean r0 = r0.supportsOutput(r1, r2)
            return r0
    }
}
