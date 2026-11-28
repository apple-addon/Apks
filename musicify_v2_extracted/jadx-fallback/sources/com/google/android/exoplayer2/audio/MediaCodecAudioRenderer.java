package com.google.android.exoplayer2.audio;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class MediaCodecAudioRenderer extends com.google.android.exoplayer2.mediacodec.MediaCodecRenderer implements com.google.android.exoplayer2.util.MediaClock {
    private static final int MAX_PENDING_STREAM_CHANGE_COUNT = 10;
    private static final java.lang.String TAG = "MediaCodecAudioRenderer";
    private static final java.lang.String VIVO_BITS_PER_SAMPLE_KEY = "v-bits-per-sample";
    private boolean allowFirstBufferPositionDiscontinuity;
    private boolean allowPositionDiscontinuity;
    protected final com.google.android.exoplayer2.audio.AudioSink audioSink;
    private int codecMaxInputSize;
    private boolean codecNeedsDiscardChannelsWorkaround;
    private boolean codecNeedsEosBufferTimestampWorkaround;
    private final android.content.Context context;
    private long currentPositionUs;
    protected final com.google.android.exoplayer2.audio.AudioRendererEventListener.EventDispatcher eventDispatcher;
    private com.google.android.exoplayer2.Format inputFormat;
    private long lastInputTimeUs;
    private boolean passthroughEnabled;
    private android.media.MediaFormat passthroughMediaFormat;
    private int pendingStreamChangeCount;
    private final long[] pendingStreamChangeTimesUs;
    private boolean shouldSuppressDrc;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.audio.MediaCodecAudioRenderer$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class AnonymousClass1 {
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class AudioSinkListener implements com.google.android.exoplayer2.audio.AudioSink.Listener {
        final /* synthetic */ com.google.android.exoplayer2.audio.MediaCodecAudioRenderer this$0;

        private AudioSinkListener(com.google.android.exoplayer2.audio.MediaCodecAudioRenderer r1) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                return
        }

        public /* synthetic */ AudioSinkListener(com.google.android.exoplayer2.audio.MediaCodecAudioRenderer r1, com.google.android.exoplayer2.audio.MediaCodecAudioRenderer.AnonymousClass1 r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.Listener
        public void onAudioSessionId(int r2) {
                r1 = this;
                com.google.android.exoplayer2.audio.MediaCodecAudioRenderer r0 = r1.this$0
                com.google.android.exoplayer2.audio.AudioRendererEventListener$EventDispatcher r0 = r0.eventDispatcher
                r0.audioSessionId(r2)
                com.google.android.exoplayer2.audio.MediaCodecAudioRenderer r1 = r1.this$0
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
                com.google.android.exoplayer2.audio.MediaCodecAudioRenderer r0 = r1.this$0
                r0.onAudioTrackPositionDiscontinuity()
                com.google.android.exoplayer2.audio.MediaCodecAudioRenderer r1 = r1.this$0
                r0 = 1
                com.google.android.exoplayer2.audio.MediaCodecAudioRenderer.access$102(r1, r0)
                return
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.Listener
        public void onUnderrun(int r8, long r9, long r11) {
                r7 = this;
                com.google.android.exoplayer2.audio.MediaCodecAudioRenderer r0 = r7.this$0
                com.google.android.exoplayer2.audio.AudioRendererEventListener$EventDispatcher r1 = r0.eventDispatcher
                r2 = r8
                r3 = r9
                r5 = r11
                r1.audioTrackUnderrun(r2, r3, r5)
                com.google.android.exoplayer2.audio.MediaCodecAudioRenderer r7 = r7.this$0
                r7.onAudioTrackUnderrun(r8, r9, r11)
                return
        }
    }

    public MediaCodecAudioRenderer(android.content.Context r3, com.google.android.exoplayer2.mediacodec.MediaCodecSelector r4) {
            r2 = this;
            r0 = 0
            r1 = 0
            r2.<init>(r3, r4, r0, r1)
            return
    }

    public MediaCodecAudioRenderer(android.content.Context r8, com.google.android.exoplayer2.mediacodec.MediaCodecSelector r9, android.os.Handler r10, com.google.android.exoplayer2.audio.AudioRendererEventListener r11) {
            r7 = this;
            r3 = 0
            r4 = 0
            r0 = r7
            r1 = r8
            r2 = r9
            r5 = r10
            r6 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public MediaCodecAudioRenderer(android.content.Context r12, com.google.android.exoplayer2.mediacodec.MediaCodecSelector r13, android.os.Handler r14, com.google.android.exoplayer2.audio.AudioRendererEventListener r15, com.google.android.exoplayer2.drm.appledrm.DrmManager r16, com.google.android.exoplayer2.appleextersion.DecryptoProxyWrapper r17, com.google.android.exoplayer2.audio.AudioCapabilities r18, boolean r19, com.google.android.exoplayer2.audio.AudioProcessor... r20) {
            r11 = this;
            com.google.android.exoplayer2.audio.DefaultAudioSink r8 = new com.google.android.exoplayer2.audio.DefaultAudioSink
            r0 = 0
            r1 = r18
            r2 = r19
            r3 = r20
            r8.<init>(r1, r3, r0, r2)
            r3 = 0
            r4 = 0
            r5 = 0
            r0 = r11
            r1 = r12
            r2 = r13
            r6 = r14
            r7 = r15
            r9 = r16
            r10 = r17
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
    }

    @java.lang.Deprecated
    public MediaCodecAudioRenderer(android.content.Context r8, com.google.android.exoplayer2.mediacodec.MediaCodecSelector r9, com.google.android.exoplayer2.drm.DrmSessionManager<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r10, boolean r11) {
            r7 = this;
            r5 = 0
            r6 = 0
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    @java.lang.Deprecated
    public MediaCodecAudioRenderer(android.content.Context r11, com.google.android.exoplayer2.mediacodec.MediaCodecSelector r12, com.google.android.exoplayer2.drm.DrmSessionManager<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r13, boolean r14, android.os.Handler r15, com.google.android.exoplayer2.audio.AudioRendererEventListener r16) {
            r10 = this;
            r0 = 0
            com.google.android.exoplayer2.audio.AudioProcessor[] r9 = new com.google.android.exoplayer2.audio.AudioProcessor[r0]
            r8 = 0
            r1 = r10
            r2 = r11
            r3 = r12
            r4 = r13
            r5 = r14
            r6 = r15
            r7 = r16
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            return
    }

    @java.lang.Deprecated
    public MediaCodecAudioRenderer(android.content.Context r2, com.google.android.exoplayer2.mediacodec.MediaCodecSelector r3, com.google.android.exoplayer2.drm.DrmSessionManager<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r4, boolean r5, android.os.Handler r6, com.google.android.exoplayer2.audio.AudioRendererEventListener r7, com.google.android.exoplayer2.audio.AudioCapabilities r8, com.google.android.exoplayer2.audio.AudioProcessor... r9) {
            r1 = this;
            r0 = r8
            com.google.android.exoplayer2.audio.DefaultAudioSink r8 = new com.google.android.exoplayer2.audio.DefaultAudioSink
            r8.<init>(r0, r9)
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            return
    }

    @java.lang.Deprecated
    public MediaCodecAudioRenderer(android.content.Context r10, com.google.android.exoplayer2.mediacodec.MediaCodecSelector r11, com.google.android.exoplayer2.drm.DrmSessionManager<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r12, boolean r13, android.os.Handler r14, com.google.android.exoplayer2.audio.AudioRendererEventListener r15, com.google.android.exoplayer2.audio.AudioSink r16) {
            r9 = this;
            r5 = 0
            r0 = r9
            r1 = r10
            r2 = r11
            r3 = r12
            r4 = r13
            r6 = r14
            r7 = r15
            r8 = r16
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return
    }

    @java.lang.Deprecated
    public MediaCodecAudioRenderer(android.content.Context r8, com.google.android.exoplayer2.mediacodec.MediaCodecSelector r9, com.google.android.exoplayer2.drm.DrmSessionManager<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r10, boolean r11, boolean r12, android.os.Handler r13, com.google.android.exoplayer2.audio.AudioRendererEventListener r14, com.google.android.exoplayer2.audio.AudioSink r15) {
            r7 = this;
            r1 = 1
            r6 = 1194083328(0x472c4400, float:44100.0)
            r0 = r7
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7 = 0
            r0.shouldSuppressDrc = r7
            android.content.Context r7 = r8.getApplicationContext()
            r0.context = r7
            r0.audioSink = r15
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r0.lastInputTimeUs = r7
            r7 = 10
            long[] r7 = new long[r7]
            r0.pendingStreamChangeTimesUs = r7
            com.google.android.exoplayer2.audio.AudioRendererEventListener$EventDispatcher r7 = new com.google.android.exoplayer2.audio.AudioRendererEventListener$EventDispatcher
            r7.<init>(r13, r14)
            r0.eventDispatcher = r7
            com.google.android.exoplayer2.audio.MediaCodecAudioRenderer$AudioSinkListener r7 = new com.google.android.exoplayer2.audio.MediaCodecAudioRenderer$AudioSinkListener
            r8 = 0
            r7.<init>(r0, r8)
            r15.setListener(r7)
            return
    }

    @java.lang.Deprecated
    public MediaCodecAudioRenderer(android.content.Context r11, com.google.android.exoplayer2.mediacodec.MediaCodecSelector r12, com.google.android.exoplayer2.drm.DrmSessionManager<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r13, boolean r14, boolean r15, android.os.Handler r16, com.google.android.exoplayer2.audio.AudioRendererEventListener r17, com.google.android.exoplayer2.audio.AudioSink r18, com.google.android.exoplayer2.drm.appledrm.DrmManager r19, com.google.android.exoplayer2.appleextersion.DecryptoProxyWrapper r20) {
            r10 = this;
            r0 = r18
            r2 = 1
            r7 = 1194083328(0x472c4400, float:44100.0)
            r1 = r10
            r3 = r12
            r4 = r13
            r5 = r14
            r6 = r15
            r8 = r19
            r9 = r20
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            r12 = 0
            r10.shouldSuppressDrc = r12
            android.content.Context r11 = r11.getApplicationContext()
            r10.context = r11
            r10.audioSink = r0
            r11 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r10.lastInputTimeUs = r11
            r11 = 10
            long[] r11 = new long[r11]
            r10.pendingStreamChangeTimesUs = r11
            com.google.android.exoplayer2.audio.AudioRendererEventListener$EventDispatcher r11 = new com.google.android.exoplayer2.audio.AudioRendererEventListener$EventDispatcher
            r12 = r16
            r13 = r17
            r11.<init>(r12, r13)
            r10.eventDispatcher = r11
            com.google.android.exoplayer2.audio.MediaCodecAudioRenderer$AudioSinkListener r11 = new com.google.android.exoplayer2.audio.MediaCodecAudioRenderer$AudioSinkListener
            r12 = 0
            r11.<init>(r10, r12)
            r0.setListener(r11)
            return
    }

    @java.lang.Deprecated
    public MediaCodecAudioRenderer(android.content.Context r1, com.google.android.exoplayer2.mediacodec.MediaCodecSelector r2, com.google.android.exoplayer2.drm.DrmSessionManager<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r3, boolean r4, boolean r5, android.os.Handler r6, com.google.android.exoplayer2.audio.AudioRendererEventListener r7, com.google.android.exoplayer2.audio.AudioSink r8, boolean r9) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r0.shouldSuppressDrc = r9
            return
    }

    public MediaCodecAudioRenderer(android.content.Context r10, com.google.android.exoplayer2.mediacodec.MediaCodecSelector r11, boolean r12, android.os.Handler r13, com.google.android.exoplayer2.audio.AudioRendererEventListener r14, com.google.android.exoplayer2.audio.AudioSink r15) {
            r9 = this;
            r3 = 0
            r4 = 0
            r0 = r9
            r1 = r10
            r2 = r11
            r5 = r12
            r6 = r13
            r7 = r14
            r8 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return
    }

    public static /* synthetic */ boolean access$102(com.google.android.exoplayer2.audio.MediaCodecAudioRenderer r0, boolean r1) {
            r0.allowPositionDiscontinuity = r1
            return r1
    }

    private static boolean codecNeedsDiscardChannelsWorkaround(java.lang.String r2) {
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r1 = 24
            if (r0 >= r1) goto L34
            java.lang.String r0 = "OMX.SEC.aac.dec"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L34
            java.lang.String r2 = "samsung"
            java.lang.String r0 = com.google.android.exoplayer2.util.Util.MANUFACTURER
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L34
            java.lang.String r2 = com.google.android.exoplayer2.util.Util.DEVICE
            java.lang.String r0 = "zeroflte"
            boolean r0 = r2.startsWith(r0)
            if (r0 != 0) goto L32
            java.lang.String r0 = "herolte"
            boolean r0 = r2.startsWith(r0)
            if (r0 != 0) goto L32
            java.lang.String r0 = "heroqlte"
            boolean r2 = r2.startsWith(r0)
            if (r2 == 0) goto L34
        L32:
            r2 = 1
            return r2
        L34:
            r2 = 0
            return r2
    }

    private static boolean codecNeedsEosBufferTimestampWorkaround(java.lang.String r2) {
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r1 = 21
            if (r0 >= r1) goto L4c
            java.lang.String r0 = "OMX.SEC.mp3.dec"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L4c
            java.lang.String r2 = "samsung"
            java.lang.String r0 = com.google.android.exoplayer2.util.Util.MANUFACTURER
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L4c
            java.lang.String r2 = com.google.android.exoplayer2.util.Util.DEVICE
            java.lang.String r0 = "baffin"
            boolean r0 = r2.startsWith(r0)
            if (r0 != 0) goto L4a
            java.lang.String r0 = "grand"
            boolean r0 = r2.startsWith(r0)
            if (r0 != 0) goto L4a
            java.lang.String r0 = "fortuna"
            boolean r0 = r2.startsWith(r0)
            if (r0 != 0) goto L4a
            java.lang.String r0 = "gprimelte"
            boolean r0 = r2.startsWith(r0)
            if (r0 != 0) goto L4a
            java.lang.String r0 = "j2y18lte"
            boolean r0 = r2.startsWith(r0)
            if (r0 != 0) goto L4a
            java.lang.String r0 = "ms01"
            boolean r2 = r2.startsWith(r0)
            if (r2 == 0) goto L4c
        L4a:
            r2 = 1
            return r2
        L4c:
            r2 = 0
            return r2
    }

    private static boolean deviceDoesntSupportOperatingRate() {
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r1 = 23
            if (r0 != r1) goto L1a
            java.lang.String r0 = com.google.android.exoplayer2.util.Util.MODEL
            java.lang.String r1 = "ZTE B2017G"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L18
            java.lang.String r1 = "AXON 7 mini"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L1a
        L18:
            r0 = 1
            return r0
        L1a:
            r0 = 0
            return r0
    }

    private int getCodecMaxInputSize(com.google.android.exoplayer2.mediacodec.MediaCodecInfo r2, com.google.android.exoplayer2.Format r3) {
            r1 = this;
            java.lang.String r0 = "OMX.google.raw.decoder"
            java.lang.String r2 = r2.name
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L1e
            int r2 = com.google.android.exoplayer2.util.Util.SDK_INT
            r0 = 24
            if (r2 >= r0) goto L1e
            r0 = 23
            if (r2 != r0) goto L1c
            android.content.Context r1 = r1.context
            boolean r1 = com.google.android.exoplayer2.util.Util.isTv(r1)
            if (r1 != 0) goto L1e
        L1c:
            r1 = -1
            return r1
        L1e:
            int r1 = r3.maxInputSize
            return r1
    }

    private static int getPcmEncoding(com.google.android.exoplayer2.Format r2) {
            java.lang.String r0 = r2.sampleMimeType
            java.lang.String r1 = "audio/raw"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto Ld
            int r2 = r2.pcmEncoding
            return r2
        Ld:
            r2 = 2
            return r2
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

    public boolean allowPassthrough(int r1, java.lang.String r2) {
            r0 = this;
            int r0 = r0.getPassthroughEncoding(r1, r2)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public int canKeepCodec(android.media.MediaCodec r3, com.google.android.exoplayer2.mediacodec.MediaCodecInfo r4, com.google.android.exoplayer2.Format r5, com.google.android.exoplayer2.Format r6) {
            r2 = this;
            int r3 = r2.getCodecMaxInputSize(r4, r6)
            int r0 = r2.codecMaxInputSize
            r1 = 0
            if (r3 > r0) goto L2a
            int r3 = r5.encoderDelay
            if (r3 != 0) goto L2a
            int r3 = r5.encoderPadding
            if (r3 != 0) goto L2a
            int r3 = r6.encoderDelay
            if (r3 != 0) goto L2a
            int r3 = r6.encoderPadding
            if (r3 == 0) goto L1a
            goto L2a
        L1a:
            r3 = 1
            boolean r4 = r4.isSeamlessAdaptationSupported(r5, r6, r3)
            if (r4 == 0) goto L23
            r2 = 3
            return r2
        L23:
            boolean r2 = r2.canKeepCodecWithFlush(r5, r6)
            if (r2 == 0) goto L2a
            return r3
        L2a:
            return r1
    }

    public boolean canKeepCodecWithFlush(com.google.android.exoplayer2.Format r2, com.google.android.exoplayer2.Format r3) {
            r1 = this;
            java.lang.String r1 = r2.sampleMimeType
            java.lang.String r0 = r3.sampleMimeType
            boolean r1 = com.google.android.exoplayer2.util.Util.areEqual(r1, r0)
            if (r1 == 0) goto L2e
            int r1 = r2.channelCount
            int r0 = r3.channelCount
            if (r1 != r0) goto L2e
            int r1 = r2.sampleRate
            int r0 = r3.sampleRate
            if (r1 != r0) goto L2e
            int r1 = r2.pcmEncoding
            int r0 = r3.pcmEncoding
            if (r1 != r0) goto L2e
            boolean r1 = r2.initializationDataEquals(r3)
            if (r1 == 0) goto L2e
            java.lang.String r1 = "audio/opus"
            java.lang.String r2 = r2.sampleMimeType
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L2e
            r1 = 1
            return r1
        L2e:
            r1 = 0
            return r1
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public void configureCodec(com.google.android.exoplayer2.mediacodec.MediaCodecInfo r2, android.media.MediaCodec r3, com.google.android.exoplayer2.Format r4, android.media.MediaCrypto r5, float r6) {
            r1 = this;
            com.google.android.exoplayer2.Format[] r0 = r1.getStreamFormats()
            int r0 = r1.getCodecMaxInputSize(r2, r4, r0)
            r1.codecMaxInputSize = r0
            java.lang.String r0 = r2.name
            boolean r0 = codecNeedsDiscardChannelsWorkaround(r0)
            r1.codecNeedsDiscardChannelsWorkaround = r0
            java.lang.String r0 = r2.name
            boolean r0 = codecNeedsEosBufferTimestampWorkaround(r0)
            r1.codecNeedsEosBufferTimestampWorkaround = r0
            boolean r0 = r2.passthrough
            r1.passthroughEnabled = r0
            if (r0 == 0) goto L23
            java.lang.String r2 = "audio/raw"
            goto L25
        L23:
            java.lang.String r2 = r2.codecMimeType
        L25:
            int r0 = r1.codecMaxInputSize
            android.media.MediaFormat r2 = r1.getMediaFormat(r4, r2, r0, r6)
            r6 = 0
            r0 = 0
            r3.configure(r2, r0, r5, r6)
            boolean r3 = r1.passthroughEnabled
            if (r3 == 0) goto L3e
            r1.passthroughMediaFormat = r2
            java.lang.String r1 = "mime"
            java.lang.String r3 = r4.sampleMimeType
            r2.setString(r1, r3)
            return
        L3e:
            r1.passthroughMediaFormat = r0
            return
    }

    public int getCodecMaxInputSize(com.google.android.exoplayer2.mediacodec.MediaCodecInfo r7, com.google.android.exoplayer2.Format r8, com.google.android.exoplayer2.Format[] r9) {
            r6 = this;
            int r0 = r6.getCodecMaxInputSize(r7, r8)
            int r1 = r9.length
            r2 = 1
            if (r1 != r2) goto L9
            return r0
        L9:
            int r1 = r9.length
            r2 = 0
            r3 = r2
        Lc:
            if (r3 >= r1) goto L21
            r4 = r9[r3]
            boolean r5 = r7.isSeamlessAdaptationSupported(r8, r4, r2)
            if (r5 == 0) goto L1e
            int r4 = r6.getCodecMaxInputSize(r7, r4)
            int r0 = java.lang.Math.max(r0, r4)
        L1e:
            int r3 = r3 + 1
            goto Lc
        L21:
            return r0
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public float getCodecOperatingRateV23(float r4, com.google.android.exoplayer2.Format r5, com.google.android.exoplayer2.Format[] r6) {
            r3 = this;
            int r3 = r6.length
            r5 = -1
            r0 = 0
            r1 = r5
        L4:
            if (r0 >= r3) goto L13
            r2 = r6[r0]
            int r2 = r2.sampleRate
            if (r2 == r5) goto L10
            int r1 = java.lang.Math.max(r1, r2)
        L10:
            int r0 = r0 + 1
            goto L4
        L13:
            if (r1 != r5) goto L18
            r3 = -1082130432(0xffffffffbf800000, float:-1.0)
            return r3
        L18:
            float r3 = (float) r1
            float r3 = r3 * r4
            return r3
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public java.util.List<com.google.android.exoplayer2.mediacodec.MediaCodecInfo> getDecoderInfos(com.google.android.exoplayer2.mediacodec.MediaCodecSelector r3, com.google.android.exoplayer2.Format r4, boolean r5) throws com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException {
            r2 = this;
            java.lang.String r0 = r4.sampleMimeType
            if (r0 != 0) goto L7
            java.util.List r2 = java.util.Collections.EMPTY_LIST
            return r2
        L7:
            int r1 = r4.channelCount
            boolean r2 = r2.allowPassthrough(r1, r0)
            if (r2 == 0) goto L1a
            com.google.android.exoplayer2.mediacodec.MediaCodecInfo r2 = r3.getPassthroughDecoderInfo()
            if (r2 == 0) goto L1a
            java.util.List r2 = java.util.Collections.singletonList(r2)
            return r2
        L1a:
            r2 = 0
            java.util.List r1 = r3.getDecoderInfos(r0, r5, r2)
            java.util.List r4 = com.google.android.exoplayer2.mediacodec.MediaCodecUtil.getDecoderInfosSortedByFormatSupport(r1, r4)
            java.lang.String r1 = "audio/eac3-joc"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L3a
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r4)
            java.lang.String r4 = "audio/eac3"
            java.util.List r2 = r3.getDecoderInfos(r4, r5, r2)
            r0.addAll(r2)
            r4 = r0
        L3a:
            java.util.List r2 = java.util.Collections.unmodifiableList(r4)
            return r2
    }

    public com.google.android.exoplayer2.Format getInputFormat() {
            r0 = this;
            com.google.android.exoplayer2.Format r0 = r0.inputFormat
            return r0
    }

    @Override // com.google.android.exoplayer2.BaseRenderer, com.google.android.exoplayer2.Renderer
    public com.google.android.exoplayer2.util.MediaClock getMediaClock() {
            r0 = this;
            return r0
    }

    @android.annotation.SuppressLint({"InlinedApi"})
    public android.media.MediaFormat getMediaFormat(com.google.android.exoplayer2.Format r4, java.lang.String r5, int r6, float r7) {
            r3 = this;
            android.media.MediaFormat r0 = new android.media.MediaFormat
            r0.<init>()
            java.lang.String r1 = "mime"
            r0.setString(r1, r5)
            int r5 = r4.channelCount
            java.lang.String r1 = "channel-count"
            r0.setInteger(r1, r5)
            java.lang.String r5 = "sample-rate"
            int r1 = r4.sampleRate
            r0.setInteger(r5, r1)
            java.util.List<byte[]> r5 = r4.initializationData
            com.google.android.exoplayer2.mediacodec.MediaFormatUtil.setCsdBuffers(r0, r5)
            java.lang.String r5 = "max-input-size"
            com.google.android.exoplayer2.mediacodec.MediaFormatUtil.maybeSetInteger(r0, r5, r6)
            int r5 = com.google.android.exoplayer2.util.Util.SDK_INT
            r6 = 23
            r1 = 28
            if (r5 < r6) goto L52
            java.lang.String r6 = "priority"
            r2 = 0
            r0.setInteger(r6, r2)
            boolean r3 = r3.shouldSuppressDrc
            if (r3 == 0) goto L41
            java.lang.String r3 = "aac-target-ref-level"
            r6 = -1
            r0.setInteger(r3, r6)
            if (r5 < r1) goto L41
            java.lang.String r3 = "aac-drc-effect-type"
            r0.setInteger(r3, r6)
        L41:
            r3 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r3 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r3 == 0) goto L52
            boolean r3 = deviceDoesntSupportOperatingRate()
            if (r3 != 0) goto L52
            java.lang.String r3 = "operating-rate"
            r0.setFloat(r3, r7)
        L52:
            if (r5 > r1) goto L64
            java.lang.String r3 = "audio/ac4"
            java.lang.String r4 = r4.sampleMimeType
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L64
            java.lang.String r3 = "ac4-is-sync"
            r4 = 1
            r0.setInteger(r3, r4)
        L64:
            r3 = 32
            if (r5 < r3) goto L6f
            java.lang.String r3 = "max-output-channel-count"
            r4 = 99
            r0.setInteger(r3, r4)
        L6f:
            return r0
    }

    public int getPassthroughEncoding(int r6, java.lang.String r7) {
            r5 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "getPassthroughEncoding() channelCount: "
            r0.<init>(r1)
            r0.append(r6)
            java.lang.String r1 = " mimeType: "
            r0.append(r1)
            r0.append(r7)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "MediaCodecAudioRenderer"
            com.google.android.exoplayer2.util.Log.e(r1, r0)
            java.lang.String r0 = "audio/eac3-joc"
            boolean r2 = r0.equals(r7)
            java.lang.String r3 = "audio/eac3"
            if (r2 != 0) goto L2b
            boolean r2 = r3.equals(r7)
            if (r2 == 0) goto L46
        L2b:
            com.google.android.exoplayer2.audio.AudioSink r7 = r5.audioSink
            r2 = -1
            r4 = 18
            boolean r7 = r7.supportsOutput(r2, r4)
            if (r7 == 0) goto L40
            java.lang.String r5 = "getPassthroughEncoding() Audio sink supports E_AC3_JOC"
            com.google.android.exoplayer2.util.Log.e(r1, r5)
            int r5 = com.google.android.exoplayer2.util.MimeTypes.getEncoding(r0)
            return r5
        L40:
            java.lang.String r7 = "getPassthroughEncoding() E_AC3_JOC unsupported, falling back to E_AC3"
            com.google.android.exoplayer2.util.Log.e(r1, r7)
            r7 = r3
        L46:
            int r0 = com.google.android.exoplayer2.util.MimeTypes.getEncoding(r7)
            com.google.android.exoplayer2.audio.AudioSink r5 = r5.audioSink
            boolean r5 = r5.supportsOutput(r6, r0)
            if (r5 == 0) goto L64
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "getPassthroughEncoding() Audio sink supports encoding for mimeType: "
            r5.<init>(r6)
            r5.append(r7)
            java.lang.String r5 = r5.toString()
            com.google.android.exoplayer2.util.Log.e(r1, r5)
            return r0
        L64:
            r5 = 0
            return r5
    }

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
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r0 = "handleMessage() MSG_SET_VOLUME volume: "
            r2.<init>(r0)
            java.lang.Float r3 = (java.lang.Float) r3
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            java.lang.String r0 = "MediaCodecAudioRenderer"
            com.google.android.exoplayer2.util.Log.d(r0, r2)
            com.google.android.exoplayer2.audio.AudioSink r1 = r1.audioSink
            float r2 = r3.floatValue()
            r1.setVolume(r2)
            return
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public boolean isDecodeOnlyBuffer(long r7) {
            r6 = this;
            java.util.ArrayList<java.lang.Long> r0 = r6.decodeOnlyPresentationTimestamps
            int r0 = r0.size()
            if (r0 <= 0) goto L52
            java.util.ArrayList<java.lang.Long> r1 = r6.decodeOnlyPresentationTimestamps
            r2 = 1
            int r0 = r0 - r2
            java.lang.Object r0 = r1.get(r0)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            int r3 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            java.lang.String r4 = " lastDecodeOnlyPresentationTs: "
            java.lang.String r5 = "MediaCodecAudioRenderer"
            if (r3 > 0) goto L2f
            java.lang.String r6 = "isDecoderOnlyBuffer() IN RANGE presentationTs: "
            java.lang.StringBuilder r6 = H.C1151a.g(r7, r6, r4)
            r6.append(r0)
            java.lang.String r6 = r6.toString()
            com.google.android.exoplayer2.util.Log.d(r5, r6)
            return r2
        L2f:
            java.lang.String r2 = "isDecoderOnlyBuffer() OUT OF RANGE presentationTs: "
            java.lang.StringBuilder r7 = H.C1151a.g(r7, r2, r4)
            r7.append(r0)
            java.lang.String r8 = " numOfFrames: "
            r7.append(r8)
            java.util.ArrayList<java.lang.Long> r8 = r6.decodeOnlyPresentationTimestamps
            int r8 = r8.size()
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            com.google.android.exoplayer2.util.Log.d(r5, r7)
            java.util.ArrayList<java.lang.Long> r6 = r6.decodeOnlyPresentationTimestamps
            r6.clear()
        L52:
            r6 = 0
            return r6
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.Renderer
    public boolean isEnded() {
            r1 = this;
            boolean r0 = super.isEnded()
            if (r0 == 0) goto L10
            com.google.android.exoplayer2.audio.AudioSink r1 = r1.audioSink
            boolean r1 = r1.isEnded()
            if (r1 == 0) goto L10
            r1 = 1
            return r1
        L10:
            r1 = 0
            return r1
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.Renderer
    public boolean isReady() {
            r1 = this;
            com.google.android.exoplayer2.audio.AudioSink r0 = r1.audioSink
            boolean r0 = r0.hasPendingData()
            if (r0 != 0) goto L11
            boolean r1 = super.isReady()
            if (r1 == 0) goto Lf
            goto L11
        Lf:
            r1 = 0
            return r1
        L11:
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

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public void onCodecInitialized(java.lang.String r3, long r4, long r6) {
            r2 = this;
            java.lang.String r0 = "onCodecInitialized() name: "
            java.lang.String r1 = " inputFormat: "
            java.lang.StringBuilder r0 = H.C1151a.h(r0, r3, r1)
            android.media.MediaCodec r1 = r2.getCodec()
            android.media.MediaFormat r1 = r1.getInputFormat()
            r0.append(r1)
            java.lang.String r1 = " outputFormat: "
            r0.append(r1)
            android.media.MediaCodec r1 = r2.getCodec()
            android.media.MediaFormat r1 = r1.getOutputFormat()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "MediaCodecAudioRenderer"
            com.google.android.exoplayer2.util.Log.d(r1, r0)
            com.google.android.exoplayer2.audio.AudioRendererEventListener$EventDispatcher r2 = r2.eventDispatcher
            r2.decoderInitialized(r3, r4, r6)
            return
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    public void onDisabled() {
            r2 = this;
            java.lang.String r0 = "MediaCodecAudioRenderer"
            java.lang.String r1 = "onDisabled()"
            com.google.android.exoplayer2.util.Log.d(r0, r1)
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r2.lastInputTimeUs = r0     // Catch: java.lang.Throwable -> L2a
            r0 = 0
            r2.pendingStreamChangeCount = r0     // Catch: java.lang.Throwable -> L2a
            com.google.android.exoplayer2.audio.AudioSink r0 = r2.audioSink     // Catch: java.lang.Throwable -> L2a
            r0.flush()     // Catch: java.lang.Throwable -> L2a
            super.onDisabled()     // Catch: java.lang.Throwable -> L21
            com.google.android.exoplayer2.audio.AudioRendererEventListener$EventDispatcher r0 = r2.eventDispatcher
            com.google.android.exoplayer2.decoder.DecoderCounters r2 = r2.decoderCounters
            r0.disabled(r2)
            return
        L21:
            r0 = move-exception
            com.google.android.exoplayer2.audio.AudioRendererEventListener$EventDispatcher r1 = r2.eventDispatcher
            com.google.android.exoplayer2.decoder.DecoderCounters r2 = r2.decoderCounters
            r1.disabled(r2)
            throw r0
        L2a:
            r0 = move-exception
            super.onDisabled()     // Catch: java.lang.Throwable -> L36
            com.google.android.exoplayer2.audio.AudioRendererEventListener$EventDispatcher r1 = r2.eventDispatcher
            com.google.android.exoplayer2.decoder.DecoderCounters r2 = r2.decoderCounters
            r1.disabled(r2)
            throw r0
        L36:
            r0 = move-exception
            com.google.android.exoplayer2.audio.AudioRendererEventListener$EventDispatcher r1 = r2.eventDispatcher
            com.google.android.exoplayer2.decoder.DecoderCounters r2 = r2.decoderCounters
            r1.disabled(r2)
            throw r0
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    public void onEnabled(boolean r2) throws com.google.android.exoplayer2.ExoPlaybackException {
            r1 = this;
            super.onEnabled(r2)
            com.google.android.exoplayer2.audio.AudioRendererEventListener$EventDispatcher r2 = r1.eventDispatcher
            com.google.android.exoplayer2.decoder.DecoderCounters r0 = r1.decoderCounters
            r2.enabled(r0)
            com.google.android.exoplayer2.RendererConfiguration r2 = r1.getConfiguration()
            int r2 = r2.tunnelingAudioSessionId
            if (r2 == 0) goto L18
            com.google.android.exoplayer2.audio.AudioSink r1 = r1.audioSink
            r1.enableTunnelingV21(r2)
            return
        L18:
            com.google.android.exoplayer2.audio.AudioSink r1 = r1.audioSink
            r1.disableTunneling()
            return
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public void onInputFormatChanged(com.google.android.exoplayer2.FormatHolder r2) throws com.google.android.exoplayer2.ExoPlaybackException {
            r1 = this;
            super.onInputFormatChanged(r2)
            com.google.android.exoplayer2.Format r2 = r2.format
            r1.inputFormat = r2
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r0 = "onInputFormatChanged() inputFormat: "
            r2.<init>(r0)
            com.google.android.exoplayer2.Format r1 = r1.inputFormat
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            java.lang.String r2 = "MediaCodecAudioRenderer"
            com.google.android.exoplayer2.util.Log.d(r2, r1)
            return
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public void onOutputFormatChanged(android.media.MediaCodec r10, android.media.MediaFormat r11) throws com.google.android.exoplayer2.ExoPlaybackException {
            r9 = this;
            android.media.MediaFormat r10 = r9.passthroughMediaFormat
            java.lang.String r0 = "channel-count"
            if (r10 == 0) goto L17
            int r11 = r10.getInteger(r0)
            java.lang.String r1 = "mime"
            java.lang.String r1 = r10.getString(r1)
            int r11 = r9.getPassthroughEncoding(r11, r1)
            r2 = r11
            r11 = r10
            goto L30
        L17:
            java.lang.String r10 = "v-bits-per-sample"
            boolean r1 = r11.containsKey(r10)
            if (r1 == 0) goto L29
            int r10 = r11.getInteger(r10)
            int r10 = com.google.android.exoplayer2.util.Util.getPcmEncoding(r10)
        L27:
            r2 = r10
            goto L30
        L29:
            com.google.android.exoplayer2.Format r10 = r9.inputFormat
            int r10 = getPcmEncoding(r10)
            goto L27
        L30:
            int r3 = r11.getInteger(r0)
            java.lang.String r10 = "sample-rate"
            int r4 = r11.getInteger(r10)
            boolean r10 = r9.codecNeedsDiscardChannelsWorkaround
            if (r10 == 0) goto L57
            r10 = 6
            if (r3 != r10) goto L57
            com.google.android.exoplayer2.Format r11 = r9.inputFormat
            int r11 = r11.channelCount
            if (r11 >= r10) goto L57
            int[] r10 = new int[r11]
            r11 = 0
        L4a:
            com.google.android.exoplayer2.Format r0 = r9.inputFormat
            int r0 = r0.channelCount
            if (r11 >= r0) goto L55
            r10[r11] = r11
            int r11 = r11 + 1
            goto L4a
        L55:
            r6 = r10
            goto L59
        L57:
            r10 = 0
            goto L55
        L59:
            com.google.android.exoplayer2.audio.AudioSink r1 = r9.audioSink     // Catch: com.google.android.exoplayer2.audio.AudioSink.ConfigurationException -> L66
            com.google.android.exoplayer2.Format r10 = r9.inputFormat     // Catch: com.google.android.exoplayer2.audio.AudioSink.ConfigurationException -> L66
            int r7 = r10.encoderDelay     // Catch: com.google.android.exoplayer2.audio.AudioSink.ConfigurationException -> L66
            int r8 = r10.encoderPadding     // Catch: com.google.android.exoplayer2.audio.AudioSink.ConfigurationException -> L66
            r5 = 0
            r1.configure(r2, r3, r4, r5, r6, r7, r8)     // Catch: com.google.android.exoplayer2.audio.AudioSink.ConfigurationException -> L66
            return
        L66:
            r0 = move-exception
            r10 = r0
            com.google.android.exoplayer2.Format r11 = r9.inputFormat
            com.google.android.exoplayer2.ExoPlaybackException r9 = r9.createRendererException(r10, r11)
            throw r9
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    public void onPositionReset(long r1, boolean r3) throws com.google.android.exoplayer2.ExoPlaybackException {
            r0 = this;
            super.onPositionReset(r1, r3)
            com.google.android.exoplayer2.audio.AudioSink r3 = r0.audioSink
            r3.flush()
            r0.currentPositionUs = r1
            r1 = 1
            r0.allowFirstBufferPositionDiscontinuity = r1
            r0.allowPositionDiscontinuity = r1
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r0.lastInputTimeUs = r1
            r1 = 0
            r0.pendingStreamChangeCount = r1
            return
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public void onProcessedOutputBuffer(long r5) {
            r4 = this;
        L0:
            int r0 = r4.pendingStreamChangeCount
            if (r0 == 0) goto L1e
            long[] r0 = r4.pendingStreamChangeTimesUs
            r1 = 0
            r2 = r0[r1]
            int r0 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r0 < 0) goto L1e
            com.google.android.exoplayer2.audio.AudioSink r0 = r4.audioSink
            r0.handleDiscontinuity()
            int r0 = r4.pendingStreamChangeCount
            r2 = 1
            int r0 = r0 - r2
            r4.pendingStreamChangeCount = r0
            long[] r3 = r4.pendingStreamChangeTimesUs
            java.lang.System.arraycopy(r3, r2, r3, r1, r0)
            goto L0
        L1e:
            return
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public void onQueueInputBuffer(com.google.android.exoplayer2.decoder.DecoderInputBuffer r5) {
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
            r0 = 0
            r4.allowFirstBufferPositionDiscontinuity = r0
        L21:
            long r0 = r5.timeUs
            long r2 = r4.lastInputTimeUs
            long r0 = java.lang.Math.max(r0, r2)
            r4.lastInputTimeUs = r0
            return
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    public void onReset() {
            r1 = this;
            super.onReset()     // Catch: java.lang.Throwable -> L9
            com.google.android.exoplayer2.audio.AudioSink r1 = r1.audioSink
            r1.reset()
            return
        L9:
            r0 = move-exception
            com.google.android.exoplayer2.audio.AudioSink r1 = r1.audioSink
            r1.reset()
            throw r0
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    public void onStarted() {
            r0 = this;
            super.onStarted()
            com.google.android.exoplayer2.audio.AudioSink r0 = r0.audioSink
            r0.play()
            return
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    public void onStopped() {
            r2 = this;
            java.lang.String r0 = "MediaCodecAudioRenderer"
            java.lang.String r1 = "onStopped()"
            com.google.android.exoplayer2.util.Log.d(r0, r1)
            r2.updateCurrentPosition()
            com.google.android.exoplayer2.audio.AudioSink r0 = r2.audioSink
            r0.pause()
            super.onStopped()
            return
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    public void onStreamChanged(com.google.android.exoplayer2.Format[] r3, long r4) throws com.google.android.exoplayer2.ExoPlaybackException {
            r2 = this;
            super.onStreamChanged(r3, r4)
            long r3 = r2.lastInputTimeUs
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 == 0) goto L3f
            int r3 = r2.pendingStreamChangeCount
            long[] r4 = r2.pendingStreamChangeTimesUs
            int r4 = r4.length
            if (r3 != r4) goto L31
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Too many stream changes, so dropping change at "
            r3.<init>(r4)
            long[] r4 = r2.pendingStreamChangeTimesUs
            int r5 = r2.pendingStreamChangeCount
            int r5 = r5 + (-1)
            r4 = r4[r5]
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            java.lang.String r4 = "MediaCodecAudioRenderer"
            com.google.android.exoplayer2.util.Log.w(r4, r3)
            goto L35
        L31:
            int r3 = r3 + 1
            r2.pendingStreamChangeCount = r3
        L35:
            long[] r3 = r2.pendingStreamChangeTimesUs
            int r4 = r2.pendingStreamChangeCount
            int r4 = r4 + (-1)
            long r0 = r2.lastInputTimeUs
            r3[r4] = r0
        L3f:
            return
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public boolean processOutputBuffer(long r1, long r3, android.media.MediaCodec r5, java.nio.ByteBuffer r6, int r7, int r8, long r9, boolean r11, boolean r12, com.google.android.exoplayer2.Format r13) throws com.google.android.exoplayer2.ExoPlaybackException {
            r0 = this;
            boolean r1 = r0.codecNeedsEosBufferTimestampWorkaround
            if (r1 == 0) goto L1a
            r1 = 0
            int r1 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r1 != 0) goto L1a
            r1 = r8 & 4
            if (r1 == 0) goto L1a
            long r1 = r0.lastInputTimeUs
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 == 0) goto L1a
            r9 = r1
        L1a:
            boolean r1 = r0.passthroughEnabled
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L28
            r1 = r8 & 2
            if (r1 == 0) goto L28
            r5.releaseOutputBuffer(r7, r2)
            return r3
        L28:
            if (r11 == 0) goto L5d
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r4 = "processOutputBuffer() position: "
            r1.<init>(r4)
            int r4 = r6.position()
            r1.append(r4)
            java.lang.String r4 = " limit: "
            r1.append(r4)
            int r4 = r6.limit()
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            java.lang.String r4 = "MediaCodecAudioRenderer"
            com.google.android.exoplayer2.util.Log.d(r4, r1)
            r5.releaseOutputBuffer(r7, r2)
            com.google.android.exoplayer2.decoder.DecoderCounters r1 = r0.decoderCounters
            int r2 = r1.skippedOutputBufferCount
            int r2 = r2 + r3
            r1.skippedOutputBufferCount = r2
            com.google.android.exoplayer2.audio.AudioSink r0 = r0.audioSink
            r0.handleDiscontinuity()
            return r3
        L5d:
            com.google.android.exoplayer2.audio.AudioSink r1 = r0.audioSink     // Catch: java.lang.Throwable -> L70
            boolean r1 = r1.handleBuffer(r6, r9)     // Catch: java.lang.Throwable -> L70
            if (r1 == 0) goto L72
            r5.releaseOutputBuffer(r7, r2)     // Catch: java.lang.Throwable -> L70
            com.google.android.exoplayer2.decoder.DecoderCounters r1 = r0.decoderCounters     // Catch: java.lang.Throwable -> L70
            int r2 = r1.renderedOutputBufferCount     // Catch: java.lang.Throwable -> L70
            int r2 = r2 + r3
            r1.renderedOutputBufferCount = r2     // Catch: java.lang.Throwable -> L70
            return r3
        L70:
            r1 = move-exception
            goto L73
        L72:
            return r2
        L73:
            com.google.android.exoplayer2.Format r2 = r0.inputFormat
            com.google.android.exoplayer2.ExoPlaybackException r0 = r0.createRendererException(r1, r2)
            throw r0
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public void renderToEndOfStream() throws com.google.android.exoplayer2.ExoPlaybackException {
            r2 = this;
            com.google.android.exoplayer2.audio.AudioSink r0 = r2.audioSink     // Catch: com.google.android.exoplayer2.audio.AudioSink.WriteException -> L6
            r0.playToEndOfStream()     // Catch: com.google.android.exoplayer2.audio.AudioSink.WriteException -> L6
            return
        L6:
            r0 = move-exception
            com.google.android.exoplayer2.Format r1 = r2.inputFormat
            com.google.android.exoplayer2.ExoPlaybackException r2 = r2.createRendererException(r0, r1)
            throw r2
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    public void setPlaybackParameters(com.google.android.exoplayer2.PlaybackParameters r1) {
            r0 = this;
            com.google.android.exoplayer2.audio.AudioSink r0 = r0.audioSink
            r0.setPlaybackParameters(r1)
            return
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public int supportsFormat(com.google.android.exoplayer2.mediacodec.MediaCodecSelector r11, com.google.android.exoplayer2.drm.DrmSessionManager<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r12, com.google.android.exoplayer2.Format r13) throws com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException {
            r10 = this;
            java.lang.String r0 = r13.sampleMimeType
            boolean r1 = com.google.android.exoplayer2.util.MimeTypes.isAudio(r0)
            r2 = 0
            if (r1 != 0) goto Le
            int r10 = com.google.android.exoplayer2.RendererCapabilities.create(r2)
            return r10
        Le:
            int r1 = com.google.android.exoplayer2.util.Util.SDK_INT
            r3 = 21
            if (r1 < r3) goto L17
            r1 = 32
            goto L18
        L17:
            r1 = r2
        L18:
            com.google.android.exoplayer2.drm.DrmInitData r3 = r13.drmInitData
            r4 = 1
            if (r3 == 0) goto L36
            java.lang.Class<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r3 = com.google.android.exoplayer2.drm.FrameworkMediaCrypto.class
            java.lang.Class<? extends com.google.android.exoplayer2.drm.ExoMediaCrypto> r5 = r13.exoMediaCryptoType
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L36
            java.lang.Class<? extends com.google.android.exoplayer2.drm.ExoMediaCrypto> r3 = r13.exoMediaCryptoType
            if (r3 != 0) goto L34
            com.google.android.exoplayer2.drm.DrmInitData r3 = r13.drmInitData
            boolean r12 = com.google.android.exoplayer2.BaseRenderer.supportsFormatDrm(r12, r3)
            if (r12 == 0) goto L34
            goto L36
        L34:
            r12 = r2
            goto L37
        L36:
            r12 = r4
        L37:
            r3 = 8
            r5 = 4
            java.lang.String r6 = "MediaCodecAudioRenderer"
            if (r12 == 0) goto L62
            int r7 = r13.channelCount
            boolean r7 = r10.allowPassthrough(r7, r0)
            if (r7 == 0) goto L62
            com.google.android.exoplayer2.mediacodec.MediaCodecInfo r7 = r11.getPassthroughDecoderInfo()
            if (r7 == 0) goto L62
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "supportsFormat() tunnelingSupport: "
            r10.<init>(r11)
            r10.append(r1)
            java.lang.String r10 = r10.toString()
            com.google.android.exoplayer2.util.Log.d(r6, r10)
            int r10 = com.google.android.exoplayer2.RendererCapabilities.create(r5, r3, r1)
            return r10
        L62:
            java.lang.String r7 = "audio/raw"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L76
            com.google.android.exoplayer2.audio.AudioSink r7 = r10.audioSink
            int r8 = r13.channelCount
            int r9 = r13.pcmEncoding
            boolean r7 = r7.supportsOutput(r8, r9)
            if (r7 == 0) goto L81
        L76:
            com.google.android.exoplayer2.audio.AudioSink r7 = r10.audioSink
            int r8 = r13.channelCount
            r9 = 2
            boolean r7 = r7.supportsOutput(r8, r9)
            if (r7 != 0) goto L86
        L81:
            int r10 = com.google.android.exoplayer2.RendererCapabilities.create(r4)
            return r10
        L86:
            java.lang.String r7 = "audio/alac"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L98
            java.lang.String r10 = "We don't want platform ALAC decoders. We carry our own."
            com.google.android.exoplayer2.util.Log.i(r6, r10)
            int r10 = com.google.android.exoplayer2.RendererCapabilities.create(r4)
            return r10
        L98:
            java.util.List r10 = r10.getDecoderInfos(r11, r13, r2)
            boolean r11 = r10.isEmpty()
            if (r11 == 0) goto La7
            int r10 = com.google.android.exoplayer2.RendererCapabilities.create(r4)
            return r10
        La7:
            if (r12 != 0) goto Lae
            int r10 = com.google.android.exoplayer2.RendererCapabilities.create(r9)
            return r10
        Lae:
            java.lang.Object r10 = r10.get(r2)
            com.google.android.exoplayer2.mediacodec.MediaCodecInfo r10 = (com.google.android.exoplayer2.mediacodec.MediaCodecInfo) r10
            boolean r11 = r10.isFormatSupported(r13)
            if (r11 == 0) goto Lc2
            boolean r10 = r10.isSeamlessAdaptationSupported(r13)
            if (r10 == 0) goto Lc2
            r3 = 16
        Lc2:
            if (r11 == 0) goto Lc5
            goto Lc6
        Lc5:
            r5 = 3
        Lc6:
            int r10 = com.google.android.exoplayer2.RendererCapabilities.create(r5, r3, r1)
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "supportsFormat() format: "
            r11.<init>(r12)
            java.lang.String r12 = com.google.android.exoplayer2.Format.toLogString(r13)
            r11.append(r12)
            java.lang.String r12 = " formatSupport: "
            r11.append(r12)
            r11.append(r5)
            java.lang.String r12 = " adaptiveSupport: "
            r11.append(r12)
            java.lang.String r12 = " tunnelingSupport: "
            java.lang.String r13 = " score: "
            I3.C1283d.f(r11, r3, r12, r1, r13)
            r11.append(r10)
            java.lang.String r11 = r11.toString()
            com.google.android.exoplayer2.util.Log.d(r6, r11)
            return r10
    }
}
