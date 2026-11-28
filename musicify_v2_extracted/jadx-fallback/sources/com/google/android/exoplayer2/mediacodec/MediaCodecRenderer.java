package com.google.android.exoplayer2.mediacodec;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class MediaCodecRenderer extends com.google.android.exoplayer2.BaseRenderer {
    private static final byte[] ADAPTATION_WORKAROUND_BUFFER = null;
    private static final int ADAPTATION_WORKAROUND_MODE_ALWAYS = 2;
    private static final int ADAPTATION_WORKAROUND_MODE_NEVER = 0;
    private static final int ADAPTATION_WORKAROUND_MODE_SAME_RESOLUTION = 1;
    private static final int ADAPTATION_WORKAROUND_SLICE_WIDTH_HEIGHT = 32;
    protected static final float CODEC_OPERATING_RATE_UNSET = -1.0f;
    private static final int DRAIN_ACTION_FLUSH = 1;
    private static final int DRAIN_ACTION_NONE = 0;
    private static final int DRAIN_ACTION_REINITIALIZE = 3;
    private static final int DRAIN_ACTION_UPDATE_DRM_SESSION = 2;
    private static final int DRAIN_STATE_NONE = 0;
    private static final int DRAIN_STATE_SIGNAL_END_OF_STREAM = 1;
    private static final int DRAIN_STATE_WAIT_END_OF_STREAM = 2;
    protected static final int KEEP_CODEC_RESULT_NO = 0;
    protected static final int KEEP_CODEC_RESULT_YES_WITHOUT_RECONFIGURATION = 3;
    protected static final int KEEP_CODEC_RESULT_YES_WITH_FLUSH = 1;
    protected static final int KEEP_CODEC_RESULT_YES_WITH_RECONFIGURATION = 2;
    private static final long MAX_CODEC_HOTSWAP_TIME_MS = 1000;
    private static final int RECONFIGURATION_STATE_NONE = 0;
    private static final int RECONFIGURATION_STATE_QUEUE_PENDING = 2;
    private static final int RECONFIGURATION_STATE_WRITE_PENDING = 1;
    private static final java.lang.String TAG = "MediaCodecRenderer";
    private final float assumedMinimumCodecOperatingRate;
    private java.util.ArrayDeque<com.google.android.exoplayer2.mediacodec.MediaCodecInfo> availableCodecInfos;
    private final com.google.android.exoplayer2.decoder.DecoderInputBuffer buffer;
    private android.media.MediaCodec codec;
    private int codecAdaptationWorkaroundMode;
    private int codecDrainAction;
    private int codecDrainState;
    private com.google.android.exoplayer2.drm.DrmSession<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> codecDrmSession;
    private com.google.android.exoplayer2.Format codecFormat;
    private long codecHotswapDeadlineMs;
    private com.google.android.exoplayer2.mediacodec.MediaCodecInfo codecInfo;
    private boolean codecNeedsAdaptationWorkaroundBuffer;
    private boolean codecNeedsDiscardToSpsWorkaround;
    private boolean codecNeedsEosFlushWorkaround;
    private boolean codecNeedsEosOutputExceptionWorkaround;
    private boolean codecNeedsEosPropagation;
    private boolean codecNeedsFlushWorkaround;
    private boolean codecNeedsMonoChannelCountWorkaround;
    private boolean codecNeedsReconfigureWorkaround;
    private float codecOperatingRate;
    private boolean codecReceivedBuffers;
    private boolean codecReceivedEos;
    private int codecReconfigurationState;
    private boolean codecReconfigured;
    protected final java.util.ArrayList<java.lang.Long> decodeOnlyPresentationTimestamps;
    protected com.google.android.exoplayer2.decoder.DecoderCounters decoderCounters;
    private final com.google.android.exoplayer2.appleextersion.DecoderInputBufferProcessor decoderInputBufferProcessor;
    private boolean drmResourcesAcquired;
    private final com.google.android.exoplayer2.drm.DrmSessionManager<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> drmSessionManager;
    private final boolean enableDecoderFallback;
    private final com.google.android.exoplayer2.decoder.DecoderInputBuffer flagsOnlyBuffer;
    private final com.google.android.exoplayer2.util.TimedValueQueue<com.google.android.exoplayer2.Format> formatQueue;
    private java.nio.ByteBuffer[] inputBuffers;
    private com.google.android.exoplayer2.Format inputFormat;
    private int inputIndex;
    private boolean inputStreamEnded;
    private boolean isDecodeOnlyOutputBuffer;
    private boolean isLastOutputBuffer;
    private long largestQueuedPresentationTimeUs;
    private long lastBufferInStreamPresentationTimeUs;
    private final com.google.android.exoplayer2.mediacodec.MediaCodecSelector mediaCodecSelector;
    private android.media.MediaCrypto mediaCrypto;
    private boolean mediaCryptoRequiresSecureDecoder;
    private java.nio.ByteBuffer outputBuffer;
    private final android.media.MediaCodec.BufferInfo outputBufferInfo;
    private java.nio.ByteBuffer[] outputBuffers;
    private com.google.android.exoplayer2.Format outputFormat;
    private int outputIndex;
    private boolean outputStreamEnded;
    private boolean pendingOutputEndOfStream;
    private final boolean playClearSamplesWithoutKeys;
    private com.google.android.exoplayer2.mediacodec.MediaCodecRenderer.DecoderInitializationException preferredDecoderInitializationException;
    private long renderTimeLimitMs;
    private float rendererOperatingRate;
    private boolean shouldSkipAdaptationWorkaroundOutputBuffer;
    private boolean skipMediaCodecStopOnRelease;
    private com.google.android.exoplayer2.drm.DrmSession<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> sourceDrmSession;
    private boolean waitingForFirstSampleInFormat;
    private boolean waitingForFirstSyncSample;
    private boolean waitingForKeys;

    /* JADX INFO: compiled from: MusicApp */
    public static class DecoderException extends java.lang.Exception {
        public final com.google.android.exoplayer2.mediacodec.MediaCodecInfo codecInfo;
        public final java.lang.String diagnosticInfo;

        public DecoderException(java.lang.Throwable r4, com.google.android.exoplayer2.mediacodec.MediaCodecInfo r5) {
                r3 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Decoder failed: "
                r0.<init>(r1)
                r1 = 0
                if (r5 != 0) goto Lc
                r2 = r1
                goto Le
            Lc:
                java.lang.String r2 = r5.name
            Le:
                r0.append(r2)
                java.lang.String r0 = r0.toString()
                r3.<init>(r0, r4)
                r3.codecInfo = r5
                int r5 = com.google.android.exoplayer2.util.Util.SDK_INT
                r0 = 21
                if (r5 < r0) goto L24
                java.lang.String r1 = getDiagnosticInfoV21(r4)
            L24:
                r3.diagnosticInfo = r1
                return
        }

        @android.annotation.TargetApi(21)
        private static java.lang.String getDiagnosticInfoV21(java.lang.Throwable r1) {
                boolean r0 = r1 instanceof android.media.MediaCodec.CodecException
                if (r0 == 0) goto Lb
                android.media.MediaCodec$CodecException r1 = (android.media.MediaCodec.CodecException) r1
                java.lang.String r1 = r1.getDiagnosticInfo()
                return r1
            Lb:
                r1 = 0
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class DecoderInitializationException extends java.lang.Exception {
        private static final int CUSTOM_ERROR_CODE_BASE = -50000;
        private static final int DECODER_QUERY_ERROR = -49998;
        private static final int NO_SUITABLE_DECODER_ERROR = -49999;
        public final com.google.android.exoplayer2.mediacodec.MediaCodecInfo codecInfo;
        public final java.lang.String diagnosticInfo;
        public final com.google.android.exoplayer2.mediacodec.MediaCodecRenderer.DecoderInitializationException fallbackDecoderInitializationException;
        public final java.lang.String mimeType;
        public final boolean secureDecoderRequired;

        public DecoderInitializationException(com.google.android.exoplayer2.Format r11, java.lang.Throwable r12, boolean r13, int r14) {
                r10 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Decoder init failed: ["
                r0.<init>(r1)
                r0.append(r14)
                java.lang.String r1 = "], "
                r0.append(r1)
                r0.append(r11)
                java.lang.String r3 = r0.toString()
                java.lang.String r5 = r11.sampleMimeType
                java.lang.String r8 = buildCustomDiagnosticInfo(r14)
                r9 = 0
                r7 = 0
                r2 = r10
                r4 = r12
                r6 = r13
                r2.<init>(r3, r4, r5, r6, r7, r8, r9)
                return
        }

        public DecoderInitializationException(com.google.android.exoplayer2.Format r11, java.lang.Throwable r12, boolean r13, com.google.android.exoplayer2.mediacodec.MediaCodecInfo r14) {
                r10 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Decoder init failed: "
                r0.<init>(r1)
                java.lang.String r1 = r14.name
                r0.append(r1)
                java.lang.String r1 = ", "
                r0.append(r1)
                r0.append(r11)
                java.lang.String r3 = r0.toString()
                java.lang.String r5 = r11.sampleMimeType
                int r11 = com.google.android.exoplayer2.util.Util.SDK_INT
                r0 = 21
                if (r11 < r0) goto L26
                java.lang.String r11 = getDiagnosticInfoV21(r12)
            L24:
                r8 = r11
                goto L28
            L26:
                r11 = 0
                goto L24
            L28:
                r9 = 0
                r2 = r10
                r4 = r12
                r6 = r13
                r7 = r14
                r2.<init>(r3, r4, r5, r6, r7, r8, r9)
                return
        }

        private DecoderInitializationException(java.lang.String r1, java.lang.Throwable r2, java.lang.String r3, boolean r4, com.google.android.exoplayer2.mediacodec.MediaCodecInfo r5, java.lang.String r6, com.google.android.exoplayer2.mediacodec.MediaCodecRenderer.DecoderInitializationException r7) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.mimeType = r3
                r0.secureDecoderRequired = r4
                r0.codecInfo = r5
                r0.diagnosticInfo = r6
                r0.fallbackDecoderInitializationException = r7
                return
        }

        public static /* synthetic */ com.google.android.exoplayer2.mediacodec.MediaCodecRenderer.DecoderInitializationException access$000(com.google.android.exoplayer2.mediacodec.MediaCodecRenderer.DecoderInitializationException r0, com.google.android.exoplayer2.mediacodec.MediaCodecRenderer.DecoderInitializationException r1) {
                com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$DecoderInitializationException r0 = r0.copyWithFallbackException(r1)
                return r0
        }

        private static java.lang.String buildCustomDiagnosticInfo(int r3) {
                if (r3 >= 0) goto L5
                java.lang.String r0 = "neg_"
                goto L7
            L5:
                java.lang.String r0 = ""
            L7:
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "com.google.android.exoplayer2.mediacodec.MediaCodecRenderer_"
                r1.<init>(r2)
                r1.append(r0)
                int r3 = java.lang.Math.abs(r3)
                r1.append(r3)
                java.lang.String r3 = r1.toString()
                return r3
        }

        private com.google.android.exoplayer2.mediacodec.MediaCodecRenderer.DecoderInitializationException copyWithFallbackException(com.google.android.exoplayer2.mediacodec.MediaCodecRenderer.DecoderInitializationException r9) {
                r8 = this;
                com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$DecoderInitializationException r0 = new com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$DecoderInitializationException
                java.lang.String r1 = r8.getMessage()
                java.lang.Throwable r2 = r8.getCause()
                java.lang.String r3 = r8.mimeType
                boolean r4 = r8.secureDecoderRequired
                com.google.android.exoplayer2.mediacodec.MediaCodecInfo r5 = r8.codecInfo
                java.lang.String r6 = r8.diagnosticInfo
                r7 = r9
                r0.<init>(r1, r2, r3, r4, r5, r6, r7)
                return r0
        }

        @android.annotation.TargetApi(21)
        private static java.lang.String getDiagnosticInfoV21(java.lang.Throwable r1) {
                boolean r0 = r1 instanceof android.media.MediaCodec.CodecException
                if (r0 == 0) goto Lb
                android.media.MediaCodec$CodecException r1 = (android.media.MediaCodec.CodecException) r1
                java.lang.String r1 = r1.getDiagnosticInfo()
                return r1
            Lb:
                r1 = 0
                return r1
        }
    }

    static {
            r0 = 38
            byte[] r0 = new byte[r0]
            r0 = {x000a: FILL_ARRAY_DATA , data: [0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120} // fill-array
            com.google.android.exoplayer2.mediacodec.MediaCodecRenderer.ADAPTATION_WORKAROUND_BUFFER = r0
            return
    }

    public MediaCodecRenderer(int r1, com.google.android.exoplayer2.mediacodec.MediaCodecSelector r2, com.google.android.exoplayer2.drm.DrmSessionManager<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r3, boolean r4, boolean r5, float r6) {
            r0 = this;
            r0.<init>(r1)
            java.lang.Object r1 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r2)
            com.google.android.exoplayer2.mediacodec.MediaCodecSelector r1 = (com.google.android.exoplayer2.mediacodec.MediaCodecSelector) r1
            r0.mediaCodecSelector = r1
            r0.drmSessionManager = r3
            r0.playClearSamplesWithoutKeys = r4
            r0.enableDecoderFallback = r5
            r0.assumedMinimumCodecOperatingRate = r6
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r1 = new com.google.android.exoplayer2.decoder.DecoderInputBuffer
            r2 = 0
            r1.<init>(r2)
            r0.buffer = r1
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r1 = com.google.android.exoplayer2.decoder.DecoderInputBuffer.newFlagsOnlyInstance()
            r0.flagsOnlyBuffer = r1
            com.google.android.exoplayer2.util.TimedValueQueue r1 = new com.google.android.exoplayer2.util.TimedValueQueue
            r1.<init>()
            r0.formatQueue = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.decodeOnlyPresentationTimestamps = r1
            android.media.MediaCodec$BufferInfo r1 = new android.media.MediaCodec$BufferInfo
            r1.<init>()
            r0.outputBufferInfo = r1
            r0.codecReconfigurationState = r2
            r0.codecDrainState = r2
            r0.codecDrainAction = r2
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            r0.codecOperatingRate = r1
            r1 = 1065353216(0x3f800000, float:1.0)
            r0.rendererOperatingRate = r1
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r0.renderTimeLimitMs = r1
            r1 = 0
            r0.decoderInputBufferProcessor = r1
            return
    }

    public MediaCodecRenderer(int r1, com.google.android.exoplayer2.mediacodec.MediaCodecSelector r2, com.google.android.exoplayer2.drm.DrmSessionManager<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r3, boolean r4, boolean r5, float r6, com.google.android.exoplayer2.drm.appledrm.DrmManager r7, com.google.android.exoplayer2.appleextersion.DecryptoProxyWrapper r8) {
            r0 = this;
            r0.<init>(r1)
            java.lang.Object r1 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r2)
            com.google.android.exoplayer2.mediacodec.MediaCodecSelector r1 = (com.google.android.exoplayer2.mediacodec.MediaCodecSelector) r1
            r0.mediaCodecSelector = r1
            r0.drmSessionManager = r3
            r0.playClearSamplesWithoutKeys = r4
            r0.enableDecoderFallback = r5
            r0.assumedMinimumCodecOperatingRate = r6
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r1 = new com.google.android.exoplayer2.decoder.DecoderInputBuffer
            r2 = 0
            r1.<init>(r2)
            r0.buffer = r1
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r1 = com.google.android.exoplayer2.decoder.DecoderInputBuffer.newFlagsOnlyInstance()
            r0.flagsOnlyBuffer = r1
            com.google.android.exoplayer2.util.TimedValueQueue r1 = new com.google.android.exoplayer2.util.TimedValueQueue
            r1.<init>()
            r0.formatQueue = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.decodeOnlyPresentationTimestamps = r1
            android.media.MediaCodec$BufferInfo r1 = new android.media.MediaCodec$BufferInfo
            r1.<init>()
            r0.outputBufferInfo = r1
            r0.codecReconfigurationState = r2
            r0.codecDrainState = r2
            r0.codecDrainAction = r2
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            r0.codecOperatingRate = r1
            r1 = 1065353216(0x3f800000, float:1.0)
            r0.rendererOperatingRate = r1
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r0.renderTimeLimitMs = r1
            com.google.android.exoplayer2.appleextersion.DecoderInputBufferProcessor r1 = new com.google.android.exoplayer2.appleextersion.DecoderInputBufferProcessor
            r1.<init>(r8, r7)
            r0.decoderInputBufferProcessor = r1
            return
    }

    private int codecAdaptationWorkaroundMode(java.lang.String r3) {
            r2 = this;
            int r2 = com.google.android.exoplayer2.util.Util.SDK_INT
            r0 = 25
            if (r2 > r0) goto L32
            java.lang.String r0 = "OMX.Exynos.avc.dec.secure"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L32
            java.lang.String r0 = com.google.android.exoplayer2.util.Util.MODEL
            java.lang.String r1 = "SM-T585"
            boolean r1 = r0.startsWith(r1)
            if (r1 != 0) goto L30
            java.lang.String r1 = "SM-A510"
            boolean r1 = r0.startsWith(r1)
            if (r1 != 0) goto L30
            java.lang.String r1 = "SM-A520"
            boolean r1 = r0.startsWith(r1)
            if (r1 != 0) goto L30
            java.lang.String r1 = "SM-J700"
            boolean r0 = r0.startsWith(r1)
            if (r0 == 0) goto L32
        L30:
            r2 = 2
            return r2
        L32:
            r0 = 24
            if (r2 >= r0) goto L6a
            java.lang.String r2 = "OMX.Nvidia.h264.decode"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L46
            java.lang.String r2 = "OMX.Nvidia.h264.decode.secure"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L6a
        L46:
            java.lang.String r2 = com.google.android.exoplayer2.util.Util.DEVICE
            java.lang.String r3 = "flounder"
            boolean r3 = r3.equals(r2)
            if (r3 != 0) goto L68
            java.lang.String r3 = "flounder_lte"
            boolean r3 = r3.equals(r2)
            if (r3 != 0) goto L68
            java.lang.String r3 = "grouper"
            boolean r3 = r3.equals(r2)
            if (r3 != 0) goto L68
            java.lang.String r3 = "tilapia"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L6a
        L68:
            r2 = 1
            return r2
        L6a:
            r2 = 0
            return r2
    }

    private static boolean codecNeedsDiscardToSpsWorkaround(java.lang.String r2, com.google.android.exoplayer2.Format r3) {
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r1 = 21
            if (r0 >= r1) goto L18
            java.util.List<byte[]> r3 = r3.initializationData
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L18
            java.lang.String r3 = "OMX.MTK.VIDEO.DECODER.AVC"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L18
            r2 = 1
            return r2
        L18:
            r2 = 0
            return r2
    }

    private static boolean codecNeedsEosFlushWorkaround(java.lang.String r2) {
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r1 = 23
            if (r0 > r1) goto Le
            java.lang.String r1 = "OMX.google.vorbis.decoder"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L34
        Le:
            r1 = 19
            if (r0 > r1) goto L36
            java.lang.String r0 = com.google.android.exoplayer2.util.Util.DEVICE
            java.lang.String r1 = "hb2000"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L24
            java.lang.String r1 = "stvm8"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L36
        L24:
            java.lang.String r0 = "OMX.amlogic.avc.decoder.awesome"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L34
            java.lang.String r0 = "OMX.amlogic.avc.decoder.awesome.secure"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L36
        L34:
            r2 = 1
            return r2
        L36:
            r2 = 0
            return r2
    }

    private static boolean codecNeedsEosOutputExceptionWorkaround(java.lang.String r2) {
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r1 = 21
            if (r0 != r1) goto L10
            java.lang.String r0 = "OMX.google.aac.decoder"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L10
            r2 = 1
            return r2
        L10:
            r2 = 0
            return r2
    }

    private static boolean codecNeedsEosPropagationWorkaround(com.google.android.exoplayer2.mediacodec.MediaCodecInfo r3) {
            java.lang.String r0 = r3.name
            int r1 = com.google.android.exoplayer2.util.Util.SDK_INT
            r2 = 25
            if (r1 > r2) goto L10
            java.lang.String r2 = "OMX.rk.video_decoder.avc"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L34
        L10:
            r2 = 17
            if (r1 > r2) goto L1c
            java.lang.String r1 = "OMX.allwinner.video.decoder.avc"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L34
        L1c:
            java.lang.String r0 = "Amazon"
            java.lang.String r1 = com.google.android.exoplayer2.util.Util.MANUFACTURER
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L36
            java.lang.String r0 = "AFTS"
            java.lang.String r1 = com.google.android.exoplayer2.util.Util.MODEL
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L36
            boolean r3 = r3.secure
            if (r3 == 0) goto L36
        L34:
            r3 = 1
            return r3
        L36:
            r3 = 0
            return r3
    }

    private static boolean codecNeedsFlushWorkaround(java.lang.String r2) {
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r1 = 18
            if (r0 < r1) goto L39
            if (r0 != r1) goto L18
            java.lang.String r1 = "OMX.SEC.avc.dec"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L39
            java.lang.String r1 = "OMX.SEC.avc.dec.secure"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L39
        L18:
            r1 = 19
            if (r0 != r1) goto L37
            java.lang.String r0 = com.google.android.exoplayer2.util.Util.MODEL
            java.lang.String r1 = "SM-G800"
            boolean r0 = r0.startsWith(r1)
            if (r0 == 0) goto L37
            java.lang.String r0 = "OMX.Exynos.avc.dec"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L39
            java.lang.String r0 = "OMX.Exynos.avc.dec.secure"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L37
            goto L39
        L37:
            r2 = 0
            return r2
        L39:
            r2 = 1
            return r2
    }

    private static boolean codecNeedsMonoChannelCountWorkaround(java.lang.String r2, com.google.android.exoplayer2.Format r3) {
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r1 = 18
            if (r0 > r1) goto L14
            int r3 = r3.channelCount
            r0 = 1
            if (r3 != r0) goto L14
            java.lang.String r3 = "OMX.MTK.AUDIO.DECODER.MP3"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L14
            return r0
        L14:
            r2 = 0
            return r2
    }

    private static boolean codecNeedsReconfigureWorkaround(java.lang.String r2) {
            java.lang.String r0 = com.google.android.exoplayer2.util.Util.MODEL
            java.lang.String r1 = "SM-T230"
            boolean r0 = r0.startsWith(r1)
            if (r0 == 0) goto L14
            java.lang.String r0 = "OMX.MARVELL.VIDEO.HW.CODA7542DECODER"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L14
            r2 = 1
            return r2
        L14:
            r2 = 0
            return r2
    }

    private void drainAndFlushCodec() {
            r1 = this;
            boolean r0 = r1.codecReceivedBuffers
            if (r0 == 0) goto L9
            r0 = 1
            r1.codecDrainState = r0
            r1.codecDrainAction = r0
        L9:
            return
    }

    private void drainAndReinitializeCodec() throws com.google.android.exoplayer2.ExoPlaybackException {
            r1 = this;
            boolean r0 = r1.codecReceivedBuffers
            if (r0 == 0) goto Lb
            r0 = 1
            r1.codecDrainState = r0
            r0 = 3
            r1.codecDrainAction = r0
            return
        Lb:
            r1.reinitializeCodec()
            return
    }

    private void drainAndUpdateCodecDrmSession() throws com.google.android.exoplayer2.ExoPlaybackException {
            r2 = this;
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r1 = 23
            if (r0 >= r1) goto La
            r2.drainAndReinitializeCodec()
            return
        La:
            boolean r0 = r2.codecReceivedBuffers
            if (r0 == 0) goto L15
            r0 = 1
            r2.codecDrainState = r0
            r0 = 2
            r2.codecDrainAction = r0
            return
        L15:
            r2.updateDrmSessionOrReinitializeCodecV23()
            return
    }

    private boolean drainOutputBuffer(long r17, long r19) throws com.google.android.exoplayer2.ExoPlaybackException {
            r16 = this;
            r0 = r16
            boolean r1 = r0.hasOutputBuffer()
            r14 = 1
            r15 = 0
            if (r1 != 0) goto Lac
            boolean r1 = r0.codecNeedsEosOutputExceptionWorkaround
            if (r1 == 0) goto L2a
            boolean r1 = r0.codecReceivedEos
            if (r1 == 0) goto L2a
            android.media.MediaCodec r1 = r0.codec     // Catch: java.lang.IllegalStateException -> L1f
            android.media.MediaCodec$BufferInfo r2 = r0.outputBufferInfo     // Catch: java.lang.IllegalStateException -> L1f
            long r3 = r0.getDequeueOutputBufferTimeoutUs()     // Catch: java.lang.IllegalStateException -> L1f
            int r1 = r1.dequeueOutputBuffer(r2, r3)     // Catch: java.lang.IllegalStateException -> L1f
            goto L36
        L1f:
            r0.processEndOfStream()
            boolean r1 = r0.outputStreamEnded
            if (r1 == 0) goto L29
            r0.releaseCodec()
        L29:
            return r15
        L2a:
            android.media.MediaCodec r1 = r0.codec
            android.media.MediaCodec$BufferInfo r2 = r0.outputBufferInfo
            long r3 = r0.getDequeueOutputBufferTimeoutUs()
            int r1 = r1.dequeueOutputBuffer(r2, r3)
        L36:
            if (r1 >= 0) goto L57
            r2 = -2
            if (r1 != r2) goto L3f
            r0.processOutputFormat()
            return r14
        L3f:
            r2 = -3
            if (r1 != r2) goto L46
            r0.processOutputBuffersChanged()
            return r14
        L46:
            boolean r1 = r0.codecNeedsEosPropagation
            if (r1 == 0) goto L56
            boolean r1 = r0.inputStreamEnded
            if (r1 != 0) goto L53
            int r1 = r0.codecDrainState
            r2 = 2
            if (r1 != r2) goto L56
        L53:
            r0.processEndOfStream()
        L56:
            return r15
        L57:
            boolean r2 = r0.shouldSkipAdaptationWorkaroundOutputBuffer
            if (r2 == 0) goto L63
            r0.shouldSkipAdaptationWorkaroundOutputBuffer = r15
            android.media.MediaCodec r0 = r0.codec
            r0.releaseOutputBuffer(r1, r15)
            return r14
        L63:
            android.media.MediaCodec$BufferInfo r2 = r0.outputBufferInfo
            int r3 = r2.size
            if (r3 != 0) goto L73
            int r2 = r2.flags
            r2 = r2 & 4
            if (r2 == 0) goto L73
            r0.processEndOfStream()
            return r15
        L73:
            r0.outputIndex = r1
            java.nio.ByteBuffer r1 = r0.getOutputBuffer(r1)
            r0.outputBuffer = r1
            if (r1 == 0) goto L90
            android.media.MediaCodec$BufferInfo r2 = r0.outputBufferInfo
            int r2 = r2.offset
            r1.position(r2)
            java.nio.ByteBuffer r1 = r0.outputBuffer
            android.media.MediaCodec$BufferInfo r2 = r0.outputBufferInfo
            int r3 = r2.offset
            int r2 = r2.size
            int r3 = r3 + r2
            r1.limit(r3)
        L90:
            android.media.MediaCodec$BufferInfo r1 = r0.outputBufferInfo
            long r1 = r1.presentationTimeUs
            boolean r1 = r0.isDecodeOnlyBuffer(r1)
            r0.isDecodeOnlyOutputBuffer = r1
            long r1 = r0.lastBufferInStreamPresentationTimeUs
            android.media.MediaCodec$BufferInfo r3 = r0.outputBufferInfo
            long r3 = r3.presentationTimeUs
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto La6
            r1 = r14
            goto La7
        La6:
            r1 = r15
        La7:
            r0.isLastOutputBuffer = r1
            r0.updateOutputFormatForTime(r3)
        Lac:
            boolean r1 = r0.codecNeedsEosOutputExceptionWorkaround
            if (r1 == 0) goto Lda
            boolean r1 = r0.codecReceivedEos
            if (r1 == 0) goto Lda
            android.media.MediaCodec r5 = r0.codec     // Catch: java.lang.IllegalStateException -> Lcf
            java.nio.ByteBuffer r6 = r0.outputBuffer     // Catch: java.lang.IllegalStateException -> Lcf
            int r7 = r0.outputIndex     // Catch: java.lang.IllegalStateException -> Lcf
            android.media.MediaCodec$BufferInfo r1 = r0.outputBufferInfo     // Catch: java.lang.IllegalStateException -> Lcf
            int r8 = r1.flags     // Catch: java.lang.IllegalStateException -> Lcf
            long r9 = r1.presentationTimeUs     // Catch: java.lang.IllegalStateException -> Lcf
            boolean r11 = r0.isDecodeOnlyOutputBuffer     // Catch: java.lang.IllegalStateException -> Lcf
            boolean r12 = r0.isLastOutputBuffer     // Catch: java.lang.IllegalStateException -> Lcf
            com.google.android.exoplayer2.Format r13 = r0.outputFormat     // Catch: java.lang.IllegalStateException -> Lcf
            r1 = r17
            r3 = r19
            boolean r1 = r0.processOutputBuffer(r1, r3, r5, r6, r7, r8, r9, r11, r12, r13)     // Catch: java.lang.IllegalStateException -> Lcf
            goto Lf4
        Lcf:
            r0.processEndOfStream()
            boolean r1 = r0.outputStreamEnded
            if (r1 == 0) goto Ld9
            r0.releaseCodec()
        Ld9:
            return r15
        Lda:
            android.media.MediaCodec r5 = r0.codec
            java.nio.ByteBuffer r6 = r0.outputBuffer
            int r7 = r0.outputIndex
            android.media.MediaCodec$BufferInfo r1 = r0.outputBufferInfo
            int r8 = r1.flags
            long r9 = r1.presentationTimeUs
            boolean r11 = r0.isDecodeOnlyOutputBuffer
            boolean r12 = r0.isLastOutputBuffer
            com.google.android.exoplayer2.Format r13 = r0.outputFormat
            r1 = r17
            r3 = r19
            boolean r1 = r0.processOutputBuffer(r1, r3, r5, r6, r7, r8, r9, r11, r12, r13)
        Lf4:
            if (r1 == 0) goto L111
            android.media.MediaCodec$BufferInfo r1 = r0.outputBufferInfo
            long r1 = r1.presentationTimeUs
            r0.onProcessedOutputBuffer(r1)
            android.media.MediaCodec$BufferInfo r1 = r0.outputBufferInfo
            int r1 = r1.flags
            r1 = r1 & 4
            if (r1 == 0) goto L107
            r1 = r14
            goto L108
        L107:
            r1 = r15
        L108:
            r0.resetOutputBuffer()
            if (r1 != 0) goto L10e
            return r14
        L10e:
            r0.processEndOfStream()
        L111:
            return r15
    }

    private boolean feedInputBuffer() throws com.google.android.exoplayer2.ExoPlaybackException {
            r12 = this;
            android.media.MediaCodec r0 = r12.codec
            r1 = 0
            if (r0 == 0) goto L1e8
            int r2 = r12.codecDrainState
            r3 = 2
            if (r2 == r3) goto L1e8
            boolean r2 = r12.inputStreamEnded
            if (r2 == 0) goto L10
            goto L1e8
        L10:
            int r2 = r12.inputIndex
            if (r2 >= 0) goto L2c
            r4 = 0
            int r0 = r0.dequeueInputBuffer(r4)
            r12.inputIndex = r0
            if (r0 >= 0) goto L1f
            return r1
        L1f:
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r2 = r12.buffer
            java.nio.ByteBuffer r0 = r12.getInputBuffer(r0)
            r2.data = r0
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r0 = r12.buffer
            r0.clear()
        L2c:
            int r0 = r12.codecDrainState
            r2 = 1
            if (r0 != r2) goto L4a
            boolean r0 = r12.codecNeedsEosPropagation
            if (r0 == 0) goto L36
            goto L47
        L36:
            r12.codecReceivedEos = r2
            android.media.MediaCodec r4 = r12.codec
            int r5 = r12.inputIndex
            r8 = 0
            r10 = 4
            r6 = 0
            r7 = 0
            r4.queueInputBuffer(r5, r6, r7, r8, r10)
            r12.resetInputBuffer()
        L47:
            r12.codecDrainState = r3
            return r1
        L4a:
            boolean r0 = r12.codecNeedsAdaptationWorkaroundBuffer
            if (r0 == 0) goto L6b
            r12.codecNeedsAdaptationWorkaroundBuffer = r1
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r0 = r12.buffer
            java.nio.ByteBuffer r0 = r0.data
            byte[] r1 = com.google.android.exoplayer2.mediacodec.MediaCodecRenderer.ADAPTATION_WORKAROUND_BUFFER
            r0.put(r1)
            android.media.MediaCodec r3 = r12.codec
            int r4 = r12.inputIndex
            int r6 = r1.length
            r7 = 0
            r9 = 0
            r5 = 0
            r3.queueInputBuffer(r4, r5, r6, r7, r9)
            r12.resetInputBuffer()
            r12.codecReceivedBuffers = r2
            return r2
        L6b:
            com.google.android.exoplayer2.FormatHolder r4 = r12.getFormatHolder()
            boolean r0 = r12.waitingForKeys
            r5 = -4
            if (r0 == 0) goto L77
            r0 = r1
            r6 = r5
            goto Laa
        L77:
            int r0 = r12.codecReconfigurationState
            if (r0 != r2) goto L9c
            r0 = r1
        L7c:
            com.google.android.exoplayer2.Format r6 = r12.codecFormat
            java.util.List<byte[]> r6 = r6.initializationData
            int r6 = r6.size()
            if (r0 >= r6) goto L9a
            com.google.android.exoplayer2.Format r6 = r12.codecFormat
            java.util.List<byte[]> r6 = r6.initializationData
            java.lang.Object r6 = r6.get(r0)
            byte[] r6 = (byte[]) r6
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r7 = r12.buffer
            java.nio.ByteBuffer r7 = r7.data
            r7.put(r6)
            int r0 = r0 + 1
            goto L7c
        L9a:
            r12.codecReconfigurationState = r3
        L9c:
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r0 = r12.buffer
            java.nio.ByteBuffer r0 = r0.data
            int r0 = r0.position()
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r6 = r12.buffer
            int r6 = r12.readSource(r4, r6, r1)
        Laa:
            boolean r7 = r12.hasReadStreamToEnd()
            if (r7 == 0) goto Lb4
            long r7 = r12.largestQueuedPresentationTimeUs
            r12.lastBufferInStreamPresentationTimeUs = r7
        Lb4:
            r7 = -3
            if (r6 != r7) goto Lb8
            return r1
        Lb8:
            r7 = -5
            if (r6 != r7) goto Lca
            int r0 = r12.codecReconfigurationState
            if (r0 != r3) goto Lc6
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r0 = r12.buffer
            r0.clear()
            r12.codecReconfigurationState = r2
        Lc6:
            r12.onInputFormatChanged(r4)
            return r2
        Lca:
            if (r6 != r5) goto Le7
            com.google.android.exoplayer2.appleextersion.DecoderInputBufferProcessor r5 = r12.decoderInputBufferProcessor
            if (r5 == 0) goto Le7
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r6 = r12.buffer     // Catch: java.lang.Throwable -> Ld6
            r5.process(r6)     // Catch: java.lang.Throwable -> Ld6
            goto Le7
        Ld6:
            r0 = move-exception
            int r12 = r12.getIndex()
            if (r4 != 0) goto Ldf
            r1 = 0
            goto Le1
        Ldf:
            com.google.android.exoplayer2.Format r1 = r4.format
        Le1:
            r2 = 4
            com.google.android.exoplayer2.ExoPlaybackException r12 = com.google.android.exoplayer2.ExoPlaybackException.createForRenderer(r0, r12, r1, r2)
            throw r12
        Le7:
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r4 = r12.buffer
            boolean r4 = r4.isEndOfStream()
            if (r4 == 0) goto L123
            int r0 = r12.codecReconfigurationState
            if (r0 != r3) goto Lfa
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r0 = r12.buffer
            r0.clear()
            r12.codecReconfigurationState = r2
        Lfa:
            r12.inputStreamEnded = r2
            boolean r0 = r12.codecReceivedBuffers
            if (r0 != 0) goto L104
            r12.processEndOfStream()
            return r1
        L104:
            boolean r0 = r12.codecNeedsEosPropagation     // Catch: android.media.MediaCodec.CryptoException -> L11b
            if (r0 == 0) goto L109
            goto L11a
        L109:
            r12.codecReceivedEos = r2     // Catch: android.media.MediaCodec.CryptoException -> L11b
            android.media.MediaCodec r3 = r12.codec     // Catch: android.media.MediaCodec.CryptoException -> L11b
            int r4 = r12.inputIndex     // Catch: android.media.MediaCodec.CryptoException -> L11b
            r7 = 0
            r9 = 4
            r5 = 0
            r6 = 0
            r3.queueInputBuffer(r4, r5, r6, r7, r9)     // Catch: android.media.MediaCodec.CryptoException -> L11b
            r12.resetInputBuffer()     // Catch: android.media.MediaCodec.CryptoException -> L11b
        L11a:
            return r1
        L11b:
            r0 = move-exception
            com.google.android.exoplayer2.Format r1 = r12.inputFormat
            com.google.android.exoplayer2.ExoPlaybackException r12 = r12.createRendererException(r0, r1)
            throw r12
        L123:
            boolean r4 = r12.waitingForFirstSyncSample
            if (r4 == 0) goto L13b
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r4 = r12.buffer
            boolean r4 = r4.isKeyFrame()
            if (r4 != 0) goto L13b
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r0 = r12.buffer
            r0.clear()
            int r0 = r12.codecReconfigurationState
            if (r0 != r3) goto L13a
            r12.codecReconfigurationState = r2
        L13a:
            return r2
        L13b:
            r12.waitingForFirstSyncSample = r1
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r3 = r12.buffer
            boolean r3 = r3.isEncrypted()
            boolean r4 = r12.shouldWaitForKeys(r3)
            r12.waitingForKeys = r4
            if (r4 == 0) goto L14c
            return r1
        L14c:
            boolean r4 = r12.codecNeedsDiscardToSpsWorkaround
            if (r4 == 0) goto L166
            if (r3 != 0) goto L166
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r4 = r12.buffer
            java.nio.ByteBuffer r4 = r4.data
            com.google.android.exoplayer2.util.NalUnitUtil.discardToSps(r4)
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r4 = r12.buffer
            java.nio.ByteBuffer r4 = r4.data
            int r4 = r4.position()
            if (r4 != 0) goto L164
            return r2
        L164:
            r12.codecNeedsDiscardToSpsWorkaround = r1
        L166:
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r4 = r12.buffer     // Catch: android.media.MediaCodec.CryptoException -> L17a
            long r9 = r4.timeUs     // Catch: android.media.MediaCodec.CryptoException -> L17a
            boolean r4 = r4.isDecodeOnly()     // Catch: android.media.MediaCodec.CryptoException -> L17a
            if (r4 == 0) goto L17c
            java.util.ArrayList<java.lang.Long> r4 = r12.decodeOnlyPresentationTimestamps     // Catch: android.media.MediaCodec.CryptoException -> L17a
            java.lang.Long r5 = java.lang.Long.valueOf(r9)     // Catch: android.media.MediaCodec.CryptoException -> L17a
            r4.add(r5)     // Catch: android.media.MediaCodec.CryptoException -> L17a
            goto L17c
        L17a:
            r0 = move-exception
            goto L1e1
        L17c:
            boolean r4 = r12.waitingForFirstSampleInFormat     // Catch: android.media.MediaCodec.CryptoException -> L17a
            if (r4 == 0) goto L189
            com.google.android.exoplayer2.util.TimedValueQueue<com.google.android.exoplayer2.Format> r4 = r12.formatQueue     // Catch: android.media.MediaCodec.CryptoException -> L17a
            com.google.android.exoplayer2.Format r5 = r12.inputFormat     // Catch: android.media.MediaCodec.CryptoException -> L17a
            r4.add(r9, r5)     // Catch: android.media.MediaCodec.CryptoException -> L17a
            r12.waitingForFirstSampleInFormat = r1     // Catch: android.media.MediaCodec.CryptoException -> L17a
        L189:
            long r4 = r12.largestQueuedPresentationTimeUs     // Catch: android.media.MediaCodec.CryptoException -> L17a
            long r4 = java.lang.Math.max(r4, r9)     // Catch: android.media.MediaCodec.CryptoException -> L17a
            r12.largestQueuedPresentationTimeUs = r4     // Catch: android.media.MediaCodec.CryptoException -> L17a
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r4 = r12.buffer     // Catch: android.media.MediaCodec.CryptoException -> L17a
            r4.flip()     // Catch: android.media.MediaCodec.CryptoException -> L17a
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r4 = r12.buffer     // Catch: android.media.MediaCodec.CryptoException -> L17a
            boolean r4 = r4.hasSupplementalData()     // Catch: android.media.MediaCodec.CryptoException -> L17a
            if (r4 == 0) goto L1a3
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r4 = r12.buffer     // Catch: android.media.MediaCodec.CryptoException -> L17a
            r12.handleInputBufferSupplementalData(r4)     // Catch: android.media.MediaCodec.CryptoException -> L17a
        L1a3:
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r4 = r12.buffer     // Catch: android.media.MediaCodec.CryptoException -> L17a
            r12.onQueueInputBuffer(r4)     // Catch: android.media.MediaCodec.CryptoException -> L17a
            if (r3 == 0) goto L1c1
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r3 = r12.buffer     // Catch: android.media.MediaCodec.CryptoException -> L17a
            com.google.android.exoplayer2.appleextersion.AppCryptoInfo r4 = r3.appCryptoInfo     // Catch: android.media.MediaCodec.CryptoException -> L17a
            int r4 = r4.protectionType     // Catch: android.media.MediaCodec.CryptoException -> L17a
            r5 = 7
            if (r4 == r5) goto L1c1
            android.media.MediaCodec$CryptoInfo r8 = getFrameworkCryptoInfo(r3, r0)     // Catch: android.media.MediaCodec.CryptoException -> L17a
            android.media.MediaCodec r5 = r12.codec     // Catch: android.media.MediaCodec.CryptoException -> L17a
            int r6 = r12.inputIndex     // Catch: android.media.MediaCodec.CryptoException -> L17a
            r7 = 0
            r11 = 0
            r5.queueSecureInputBuffer(r6, r7, r8, r9, r11)     // Catch: android.media.MediaCodec.CryptoException -> L17a
            goto L1d2
        L1c1:
            android.media.MediaCodec r5 = r12.codec     // Catch: android.media.MediaCodec.CryptoException -> L17a
            int r6 = r12.inputIndex     // Catch: android.media.MediaCodec.CryptoException -> L17a
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r0 = r12.buffer     // Catch: android.media.MediaCodec.CryptoException -> L17a
            java.nio.ByteBuffer r0 = r0.data     // Catch: android.media.MediaCodec.CryptoException -> L17a
            int r8 = r0.limit()     // Catch: android.media.MediaCodec.CryptoException -> L17a
            r11 = 0
            r7 = 0
            r5.queueInputBuffer(r6, r7, r8, r9, r11)     // Catch: android.media.MediaCodec.CryptoException -> L17a
        L1d2:
            r12.resetInputBuffer()     // Catch: android.media.MediaCodec.CryptoException -> L17a
            r12.codecReceivedBuffers = r2     // Catch: android.media.MediaCodec.CryptoException -> L17a
            r12.codecReconfigurationState = r1     // Catch: android.media.MediaCodec.CryptoException -> L17a
            com.google.android.exoplayer2.decoder.DecoderCounters r0 = r12.decoderCounters     // Catch: android.media.MediaCodec.CryptoException -> L17a
            int r1 = r0.inputBufferCount     // Catch: android.media.MediaCodec.CryptoException -> L17a
            int r1 = r1 + r2
            r0.inputBufferCount = r1     // Catch: android.media.MediaCodec.CryptoException -> L17a
            return r2
        L1e1:
            com.google.android.exoplayer2.Format r1 = r12.inputFormat
            com.google.android.exoplayer2.ExoPlaybackException r12 = r12.createRendererException(r0, r1)
            throw r12
        L1e8:
            return r1
    }

    private java.util.List<com.google.android.exoplayer2.mediacodec.MediaCodecInfo> getAvailableCodecInfos(boolean r3) throws com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException {
            r2 = this;
            com.google.android.exoplayer2.mediacodec.MediaCodecSelector r0 = r2.mediaCodecSelector
            com.google.android.exoplayer2.Format r1 = r2.inputFormat
            java.util.List r0 = r2.getDecoderInfos(r0, r1, r3)
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L44
            if (r3 == 0) goto L44
            com.google.android.exoplayer2.mediacodec.MediaCodecSelector r3 = r2.mediaCodecSelector
            com.google.android.exoplayer2.Format r0 = r2.inputFormat
            r1 = 0
            java.util.List r3 = r2.getDecoderInfos(r3, r0, r1)
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L43
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Drm session requires secure decoder for "
            r0.<init>(r1)
            com.google.android.exoplayer2.Format r2 = r2.inputFormat
            java.lang.String r2 = r2.sampleMimeType
            r0.append(r2)
            java.lang.String r2 = ", but no secure decoder available. Trying to proceed with "
            r0.append(r2)
            r0.append(r3)
            java.lang.String r2 = "."
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            java.lang.String r0 = "MediaCodecRenderer"
            com.google.android.exoplayer2.util.Log.w(r0, r2)
        L43:
            return r3
        L44:
            return r0
    }

    private void getCodecBuffers(android.media.MediaCodec r3) {
            r2 = this;
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r1 = 21
            if (r0 >= r1) goto L12
            java.nio.ByteBuffer[] r0 = r3.getInputBuffers()
            r2.inputBuffers = r0
            java.nio.ByteBuffer[] r3 = r3.getOutputBuffers()
            r2.outputBuffers = r3
        L12:
            return
    }

    private static android.media.MediaCodec.CryptoInfo getFrameworkCryptoInfo(com.google.android.exoplayer2.decoder.DecoderInputBuffer r3, int r4) {
            com.google.android.exoplayer2.decoder.CryptoInfo r3 = r3.cryptoInfo
            android.media.MediaCodec$CryptoInfo r3 = r3.getFrameworkCryptoInfo()
            if (r4 != 0) goto L9
            return r3
        L9:
            int[] r0 = r3.numBytesOfClearData
            if (r0 != 0) goto L12
            r0 = 1
            int[] r0 = new int[r0]
            r3.numBytesOfClearData = r0
        L12:
            int[] r0 = r3.numBytesOfClearData
            r1 = 0
            r2 = r0[r1]
            int r2 = r2 + r4
            r0[r1] = r2
            return r3
    }

    private java.nio.ByteBuffer getInputBuffer(int r3) {
            r2 = this;
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r1 = 21
            if (r0 < r1) goto Ld
            android.media.MediaCodec r2 = r2.codec
            java.nio.ByteBuffer r2 = r2.getInputBuffer(r3)
            return r2
        Ld:
            java.nio.ByteBuffer[] r2 = r2.inputBuffers
            r2 = r2[r3]
            return r2
    }

    private java.nio.ByteBuffer getOutputBuffer(int r3) {
            r2 = this;
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r1 = 21
            if (r0 < r1) goto Ld
            android.media.MediaCodec r2 = r2.codec
            java.nio.ByteBuffer r2 = r2.getOutputBuffer(r3)
            return r2
        Ld:
            java.nio.ByteBuffer[] r2 = r2.outputBuffers
            r2 = r2[r3]
            return r2
    }

    private boolean hasOutputBuffer() {
            r0 = this;
            int r0 = r0.outputIndex
            if (r0 < 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    private void initCodec(com.google.android.exoplayer2.mediacodec.MediaCodecInfo r14, android.media.MediaCrypto r15) throws java.lang.Exception {
            r13 = this;
            java.lang.String r0 = "createCodec:"
            java.lang.String r2 = r14.name
            int r1 = com.google.android.exoplayer2.util.Util.SDK_INT
            r3 = 23
            r4 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r1 >= r3) goto Le
            r1 = r4
            goto L1a
        Le:
            float r1 = r13.rendererOperatingRate
            com.google.android.exoplayer2.Format r3 = r13.inputFormat
            com.google.android.exoplayer2.Format[] r5 = r13.getStreamFormats()
            float r1 = r13.getCodecOperatingRateV23(r1, r3, r5)
        L1a:
            float r3 = r13.assumedMinimumCodecOperatingRate
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 > 0) goto L22
            r10 = r4
            goto L23
        L22:
            r10 = r1
        L23:
            r1 = 0
            long r3 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Exception -> Lfc
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lfc
            r5.<init>(r0)     // Catch: java.lang.Exception -> Lfc
            r5.append(r2)     // Catch: java.lang.Exception -> Lfc
            java.lang.String r0 = r5.toString()     // Catch: java.lang.Exception -> Lfc
            com.google.android.exoplayer2.util.TraceUtil.beginSection(r0)     // Catch: java.lang.Exception -> Lfc
            android.media.MediaCodec r7 = android.media.MediaCodec.createByCodecName(r2)     // Catch: java.lang.Exception -> Lfc
            com.google.android.exoplayer2.util.TraceUtil.endSection()     // Catch: java.lang.Exception -> Lf9
            java.lang.String r0 = "configureCodec"
            com.google.android.exoplayer2.util.TraceUtil.beginSection(r0)     // Catch: java.lang.Exception -> Lf9
            com.google.android.exoplayer2.Format r8 = r13.inputFormat     // Catch: java.lang.Exception -> Lf9
            r5 = r13
            r6 = r14
            r9 = r15
            r5.configureCodec(r6, r7, r8, r9, r10)     // Catch: java.lang.Exception -> Lf7
            r1 = r5
            com.google.android.exoplayer2.util.TraceUtil.endSection()     // Catch: java.lang.Exception -> Lf2
            java.lang.String r13 = "startCodec"
            com.google.android.exoplayer2.util.TraceUtil.beginSection(r13)     // Catch: java.lang.Exception -> Lf2
            r7.start()     // Catch: java.lang.Exception -> Lf2
            com.google.android.exoplayer2.util.TraceUtil.endSection()     // Catch: java.lang.Exception -> Lf2
            r13 = r3
            long r3 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Exception -> Lf2
            r1.getCodecBuffers(r7)     // Catch: java.lang.Exception -> Lf2
            r1.codec = r7
            r1.codecInfo = r6
            r1.codecOperatingRate = r10
            com.google.android.exoplayer2.Format r15 = r1.inputFormat
            r1.codecFormat = r15
            int r15 = r1.codecAdaptationWorkaroundMode(r2)
            r1.codecAdaptationWorkaroundMode = r15
            boolean r15 = codecNeedsReconfigureWorkaround(r2)
            r1.codecNeedsReconfigureWorkaround = r15
            com.google.android.exoplayer2.Format r15 = r1.codecFormat
            boolean r15 = codecNeedsDiscardToSpsWorkaround(r2, r15)
            r1.codecNeedsDiscardToSpsWorkaround = r15
            boolean r15 = codecNeedsFlushWorkaround(r2)
            r1.codecNeedsFlushWorkaround = r15
            boolean r15 = codecNeedsEosFlushWorkaround(r2)
            r1.codecNeedsEosFlushWorkaround = r15
            boolean r15 = codecNeedsEosOutputExceptionWorkaround(r2)
            r1.codecNeedsEosOutputExceptionWorkaround = r15
            com.google.android.exoplayer2.Format r15 = r1.codecFormat
            boolean r15 = codecNeedsMonoChannelCountWorkaround(r2, r15)
            r1.codecNeedsMonoChannelCountWorkaround = r15
            boolean r15 = codecNeedsEosPropagationWorkaround(r6)
            r0 = 1
            r5 = 0
            if (r15 != 0) goto Lab
            boolean r15 = r1.getCodecNeedsEosPropagation()
            if (r15 == 0) goto La9
            goto Lab
        La9:
            r15 = r5
            goto Lac
        Lab:
            r15 = r0
        Lac:
            r1.codecNeedsEosPropagation = r15
            r1.resetInputBuffer()
            r1.resetOutputBuffer()
            int r15 = r1.getState()
            r6 = 2
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r15 != r6) goto Lc8
            long r9 = android.os.SystemClock.elapsedRealtime()
            r11 = 1000(0x3e8, double:4.94E-321)
            long r9 = r9 + r11
            goto Lc9
        Lc8:
            r9 = r7
        Lc9:
            r1.codecHotswapDeadlineMs = r9
            r1.codecReconfigured = r5
            r1.codecReconfigurationState = r5
            r1.codecReceivedEos = r5
            r1.codecReceivedBuffers = r5
            r1.largestQueuedPresentationTimeUs = r7
            r1.lastBufferInStreamPresentationTimeUs = r7
            r1.codecDrainState = r5
            r1.codecDrainAction = r5
            r1.codecNeedsAdaptationWorkaroundBuffer = r5
            r1.shouldSkipAdaptationWorkaroundOutputBuffer = r5
            r1.isDecodeOnlyOutputBuffer = r5
            r1.isLastOutputBuffer = r5
            r1.waitingForFirstSyncSample = r0
            com.google.android.exoplayer2.decoder.DecoderCounters r15 = r1.decoderCounters
            int r5 = r15.decoderInitCount
            int r5 = r5 + r0
            r15.decoderInitCount = r5
            long r5 = r3 - r13
            r1.onCodecInitialized(r2, r3, r5)
            return
        Lf2:
            r0 = move-exception
            r5 = r1
        Lf4:
            r13 = r0
            r1 = r7
            goto Lff
        Lf7:
            r0 = move-exception
            goto Lf4
        Lf9:
            r0 = move-exception
            r5 = r13
            goto Lf4
        Lfc:
            r0 = move-exception
            r5 = r13
            r13 = r0
        Lff:
            if (r1 == 0) goto L107
            r5.resetCodecBuffers()
            r1.release()
        L107:
            throw r13
    }

    private static boolean isMediaCodecException(java.lang.IllegalStateException r3) {
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r1 = 21
            r2 = 1
            if (r0 < r1) goto Le
            boolean r0 = isMediaCodecExceptionV21(r3)
            if (r0 == 0) goto Le
            return r2
        Le:
            java.lang.StackTraceElement[] r3 = r3.getStackTrace()
            int r0 = r3.length
            r1 = 0
            if (r0 <= 0) goto L25
            r3 = r3[r1]
            java.lang.String r3 = r3.getClassName()
            java.lang.String r0 = "android.media.MediaCodec"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L25
            return r2
        L25:
            return r1
    }

    @android.annotation.TargetApi(21)
    private static boolean isMediaCodecExceptionV21(java.lang.IllegalStateException r0) {
            boolean r0 = r0 instanceof android.media.MediaCodec.CodecException
            return r0
    }

    private void maybeInitCodecWithFallback(android.media.MediaCrypto r7, boolean r8) throws com.google.android.exoplayer2.mediacodec.MediaCodecRenderer.DecoderInitializationException {
            r6 = this;
            java.lang.String r0 = "maybeInitCodecWithFallback()"
            java.lang.String r1 = "MediaCodecRenderer"
            com.google.android.exoplayer2.util.Log.d(r1, r0)
            java.util.ArrayDeque<com.google.android.exoplayer2.mediacodec.MediaCodecInfo> r0 = r6.availableCodecInfos
            r2 = 0
            if (r0 != 0) goto L41
            java.util.List r0 = r6.getAvailableCodecInfos(r8)     // Catch: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException -> L1f
            java.util.ArrayDeque r3 = new java.util.ArrayDeque     // Catch: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException -> L1f
            r3.<init>()     // Catch: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException -> L1f
            r6.availableCodecInfos = r3     // Catch: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException -> L1f
            boolean r4 = r6.enableDecoderFallback     // Catch: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException -> L1f
            if (r4 == 0) goto L21
            r3.addAll(r0)     // Catch: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException -> L1f
            goto L33
        L1f:
            r7 = move-exception
            goto L36
        L21:
            boolean r3 = r0.isEmpty()     // Catch: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException -> L1f
            if (r3 != 0) goto L33
            java.util.ArrayDeque<com.google.android.exoplayer2.mediacodec.MediaCodecInfo> r3 = r6.availableCodecInfos     // Catch: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException -> L1f
            r4 = 0
            java.lang.Object r0 = r0.get(r4)     // Catch: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException -> L1f
            com.google.android.exoplayer2.mediacodec.MediaCodecInfo r0 = (com.google.android.exoplayer2.mediacodec.MediaCodecInfo) r0     // Catch: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException -> L1f
            r3.add(r0)     // Catch: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException -> L1f
        L33:
            r6.preferredDecoderInitializationException = r2     // Catch: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException -> L1f
            goto L41
        L36:
            com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$DecoderInitializationException r0 = new com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$DecoderInitializationException
            com.google.android.exoplayer2.Format r6 = r6.inputFormat
            r1 = -49998(0xffffffffffff3cb2, float:NaN)
            r0.<init>(r6, r7, r8, r1)
            throw r0
        L41:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "maybeInitCodecWithFallback() numOfAvailableCodecInfos: "
            r0.<init>(r3)
            java.util.ArrayDeque<com.google.android.exoplayer2.mediacodec.MediaCodecInfo> r3 = r6.availableCodecInfos
            int r3 = r3.size()
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            com.google.android.exoplayer2.util.Log.e(r1, r0)
            java.util.ArrayDeque<com.google.android.exoplayer2.mediacodec.MediaCodecInfo> r0 = r6.availableCodecInfos
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Lc0
        L60:
            android.media.MediaCodec r0 = r6.codec
            if (r0 != 0) goto Lbd
            java.util.ArrayDeque<com.google.android.exoplayer2.mediacodec.MediaCodecInfo> r0 = r6.availableCodecInfos
            java.lang.Object r0 = r0.peekFirst()
            com.google.android.exoplayer2.mediacodec.MediaCodecInfo r0 = (com.google.android.exoplayer2.mediacodec.MediaCodecInfo) r0
            boolean r3 = r6.shouldInitCodec(r0)
            if (r3 != 0) goto L78
            java.lang.String r6 = "maybeInitCodecWithFallback() NO NEED TO INIT"
            com.google.android.exoplayer2.util.Log.d(r1, r6)
            return
        L78:
            java.lang.String r3 = "maybeInitCodecWithFallback() initCodec in progress..."
            com.google.android.exoplayer2.util.Log.d(r1, r3)     // Catch: java.lang.Exception -> L86
            r6.initCodec(r0, r7)     // Catch: java.lang.Exception -> L86
            java.lang.String r3 = "maybeInitCodecWithFallback() success"
            com.google.android.exoplayer2.util.Log.d(r1, r3)     // Catch: java.lang.Exception -> L86
            goto L60
        L86:
            r3 = move-exception
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Failed to initialize decoder: "
            r4.<init>(r5)
            r4.append(r0)
            java.lang.String r4 = r4.toString()
            com.google.android.exoplayer2.util.Log.w(r1, r4, r3)
            java.util.ArrayDeque<com.google.android.exoplayer2.mediacodec.MediaCodecInfo> r4 = r6.availableCodecInfos
            r4.removeFirst()
            com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$DecoderInitializationException r4 = new com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$DecoderInitializationException
            com.google.android.exoplayer2.Format r5 = r6.inputFormat
            r4.<init>(r5, r3, r8, r0)
            com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$DecoderInitializationException r0 = r6.preferredDecoderInitializationException
            if (r0 != 0) goto Lab
            r6.preferredDecoderInitializationException = r4
            goto Lb1
        Lab:
            com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$DecoderInitializationException r0 = com.google.android.exoplayer2.mediacodec.MediaCodecRenderer.DecoderInitializationException.access$000(r0, r4)
            r6.preferredDecoderInitializationException = r0
        Lb1:
            java.util.ArrayDeque<com.google.android.exoplayer2.mediacodec.MediaCodecInfo> r0 = r6.availableCodecInfos
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Lba
            goto L60
        Lba:
            com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$DecoderInitializationException r6 = r6.preferredDecoderInitializationException
            throw r6
        Lbd:
            r6.availableCodecInfos = r2
            return
        Lc0:
            com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$DecoderInitializationException r7 = new com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$DecoderInitializationException
            com.google.android.exoplayer2.Format r6 = r6.inputFormat
            r0 = -49999(0xffffffffffff3cb1, float:NaN)
            r7.<init>(r6, r2, r8, r0)
            throw r7
    }

    private static boolean maybeRequiresSecureDecoder(com.google.android.exoplayer2.drm.DrmSession<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r3, com.google.android.exoplayer2.Format r4) {
            com.google.android.exoplayer2.drm.ExoMediaCrypto r3 = r3.getMediaCrypto()
            com.google.android.exoplayer2.drm.FrameworkMediaCrypto r3 = (com.google.android.exoplayer2.drm.FrameworkMediaCrypto) r3
            r0 = 1
            if (r3 != 0) goto La
            return r0
        La:
            boolean r1 = r3.forceAllowInsecureDecoderComponents
            if (r1 == 0) goto L10
            r3 = 0
            return r3
        L10:
            android.media.MediaCrypto r1 = new android.media.MediaCrypto     // Catch: android.media.MediaCryptoException -> L28
            java.util.UUID r2 = r3.uuid     // Catch: android.media.MediaCryptoException -> L28
            byte[] r3 = r3.sessionId     // Catch: android.media.MediaCryptoException -> L28
            r1.<init>(r2, r3)     // Catch: android.media.MediaCryptoException -> L28
            java.lang.String r3 = r4.sampleMimeType     // Catch: java.lang.Throwable -> L23
            boolean r3 = r1.requiresSecureDecoderComponent(r3)     // Catch: java.lang.Throwable -> L23
            r1.release()
            return r3
        L23:
            r3 = move-exception
            r1.release()
            throw r3
        L28:
            return r0
    }

    private void processEndOfStream() throws com.google.android.exoplayer2.ExoPlaybackException {
            r3 = this;
            int r0 = r3.codecDrainAction
            r1 = 1
            if (r0 == r1) goto L19
            r2 = 2
            if (r0 == r2) goto L15
            r2 = 3
            if (r0 == r2) goto L11
            r3.outputStreamEnded = r1
            r3.renderToEndOfStream()
            return
        L11:
            r3.reinitializeCodec()
            return
        L15:
            r3.updateDrmSessionOrReinitializeCodecV23()
            return
        L19:
            r3.flushOrReinitializeCodec()
            return
    }

    private void processOutputBuffersChanged() {
            r2 = this;
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r1 = 21
            if (r0 >= r1) goto Le
            android.media.MediaCodec r0 = r2.codec
            java.nio.ByteBuffer[] r0 = r0.getOutputBuffers()
            r2.outputBuffers = r0
        Le:
            return
    }

    private void processOutputFormat() throws com.google.android.exoplayer2.ExoPlaybackException {
            r4 = this;
            android.media.MediaCodec r0 = r4.codec
            android.media.MediaFormat r0 = r0.getOutputFormat()
            int r1 = r4.codecAdaptationWorkaroundMode
            r2 = 1
            if (r1 == 0) goto L20
            java.lang.String r1 = "width"
            int r1 = r0.getInteger(r1)
            r3 = 32
            if (r1 != r3) goto L20
            java.lang.String r1 = "height"
            int r1 = r0.getInteger(r1)
            if (r1 != r3) goto L20
            r4.shouldSkipAdaptationWorkaroundOutputBuffer = r2
            return
        L20:
            boolean r1 = r4.codecNeedsMonoChannelCountWorkaround
            if (r1 == 0) goto L29
            java.lang.String r1 = "channel-count"
            r0.setInteger(r1, r2)
        L29:
            android.media.MediaCodec r1 = r4.codec
            r4.onOutputFormatChanged(r1, r0)
            return
    }

    private boolean readToFlagsOnlyBuffer(boolean r4) throws com.google.android.exoplayer2.ExoPlaybackException {
            r3 = this;
            com.google.android.exoplayer2.FormatHolder r0 = r3.getFormatHolder()
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r1 = r3.flagsOnlyBuffer
            r1.clear()
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r1 = r3.flagsOnlyBuffer
            int r4 = r3.readSource(r0, r1, r4)
            r1 = -5
            r2 = 1
            if (r4 != r1) goto L17
            r3.onInputFormatChanged(r0)
            return r2
        L17:
            r0 = -4
            if (r4 != r0) goto L27
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r4 = r3.flagsOnlyBuffer
            boolean r4 = r4.isEndOfStream()
            if (r4 == 0) goto L27
            r3.inputStreamEnded = r2
            r3.processEndOfStream()
        L27:
            r3 = 0
            return r3
    }

    private void reinitializeCodec() throws com.google.android.exoplayer2.ExoPlaybackException {
            r0 = this;
            r0.releaseCodec()
            r0.maybeInitCodec()
            return
    }

    private void resetCodecBuffers() {
            r2 = this;
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r1 = 21
            if (r0 >= r1) goto Lb
            r0 = 0
            r2.inputBuffers = r0
            r2.outputBuffers = r0
        Lb:
            return
    }

    private void resetInputBuffer() {
            r1 = this;
            r0 = -1
            r1.inputIndex = r0
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r1 = r1.buffer
            r0 = 0
            r1.data = r0
            return
    }

    private void resetOutputBuffer() {
            r1 = this;
            r0 = -1
            r1.outputIndex = r0
            r0 = 0
            r1.outputBuffer = r0
            return
    }

    private void setCodecDrmSession(com.google.android.exoplayer2.drm.DrmSession<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r2) {
            r1 = this;
            com.google.android.exoplayer2.drm.DrmSession<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r0 = r1.codecDrmSession
            com.google.android.exoplayer2.drm.DrmSession.replaceSession(r0, r2)
            r1.codecDrmSession = r2
            return
    }

    private void setSourceDrmSession(com.google.android.exoplayer2.drm.DrmSession<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r2) {
            r1 = this;
            com.google.android.exoplayer2.drm.DrmSession<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r0 = r1.sourceDrmSession
            com.google.android.exoplayer2.drm.DrmSession.replaceSession(r0, r2)
            r1.sourceDrmSession = r2
            return
    }

    private boolean shouldContinueFeeding(long r5) {
            r4 = this;
            long r0 = r4.renderTimeLimitMs
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L19
            long r0 = android.os.SystemClock.elapsedRealtime()
            long r0 = r0 - r5
            long r4 = r4.renderTimeLimitMs
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r4 >= 0) goto L17
            goto L19
        L17:
            r4 = 0
            return r4
        L19:
            r4 = 1
            return r4
    }

    private boolean shouldWaitForKeys(boolean r3) throws com.google.android.exoplayer2.ExoPlaybackException {
            r2 = this;
            com.google.android.exoplayer2.drm.DrmSession<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r0 = r2.codecDrmSession
            r1 = 0
            if (r0 == 0) goto L2d
            if (r3 != 0) goto L12
            boolean r3 = r2.playClearSamplesWithoutKeys
            if (r3 != 0) goto L2d
            boolean r3 = r0.playClearSamplesWithoutKeys()
            if (r3 == 0) goto L12
            goto L2d
        L12:
            com.google.android.exoplayer2.drm.DrmSession<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r3 = r2.codecDrmSession
            int r3 = r3.getState()
            r0 = 1
            if (r3 == r0) goto L20
            r2 = 4
            if (r3 == r2) goto L1f
            return r0
        L1f:
            return r1
        L20:
            com.google.android.exoplayer2.drm.DrmSession<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r3 = r2.codecDrmSession
            com.google.android.exoplayer2.drm.DrmSession$DrmSessionException r3 = r3.getError()
            com.google.android.exoplayer2.Format r0 = r2.inputFormat
            com.google.android.exoplayer2.ExoPlaybackException r2 = r2.createRendererException(r3, r0)
            throw r2
        L2d:
            return r1
    }

    private void updateCodecOperatingRate() throws com.google.android.exoplayer2.ExoPlaybackException {
            r4 = this;
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r1 = 23
            if (r0 >= r1) goto L7
            goto L2f
        L7:
            float r0 = r4.rendererOperatingRate
            com.google.android.exoplayer2.Format r1 = r4.codecFormat
            com.google.android.exoplayer2.Format[] r2 = r4.getStreamFormats()
            float r0 = r4.getCodecOperatingRateV23(r0, r1, r2)
            float r1 = r4.codecOperatingRate
            int r2 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r2 != 0) goto L1a
            goto L2f
        L1a:
            r2 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r3 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r3 != 0) goto L24
            r4.drainAndReinitializeCodec()
            return
        L24:
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 != 0) goto L30
            float r1 = r4.assumedMinimumCodecOperatingRate
            int r1 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r1 <= 0) goto L2f
            goto L30
        L2f:
            return
        L30:
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            java.lang.String r2 = "operating-rate"
            r1.putFloat(r2, r0)
            android.media.MediaCodec r2 = r4.codec
            r2.setParameters(r1)
            r4.codecOperatingRate = r0
            return
    }

    @android.annotation.TargetApi(23)
    private void updateDrmSessionOrReinitializeCodecV23() throws com.google.android.exoplayer2.ExoPlaybackException {
            r3 = this;
            com.google.android.exoplayer2.drm.DrmSession<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r0 = r3.sourceDrmSession
            com.google.android.exoplayer2.drm.ExoMediaCrypto r0 = r0.getMediaCrypto()
            com.google.android.exoplayer2.drm.FrameworkMediaCrypto r0 = (com.google.android.exoplayer2.drm.FrameworkMediaCrypto) r0
            if (r0 != 0) goto Le
            r3.reinitializeCodec()
            return
        Le:
            java.util.UUID r1 = com.google.android.exoplayer2.C.PLAYREADY_UUID
            java.util.UUID r2 = r0.uuid
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L1c
            r3.reinitializeCodec()
            return
        L1c:
            boolean r1 = r3.flushOrReinitializeCodec()
            if (r1 == 0) goto L23
            return
        L23:
            android.media.MediaCrypto r1 = r3.mediaCrypto     // Catch: android.media.MediaCryptoException -> L35
            byte[] r0 = r0.sessionId     // Catch: android.media.MediaCryptoException -> L35
            r1.setMediaDrmSession(r0)     // Catch: android.media.MediaCryptoException -> L35
            com.google.android.exoplayer2.drm.DrmSession<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r0 = r3.sourceDrmSession
            r3.setCodecDrmSession(r0)
            r0 = 0
            r3.codecDrainState = r0
            r3.codecDrainAction = r0
            return
        L35:
            r0 = move-exception
            com.google.android.exoplayer2.Format r1 = r3.inputFormat
            com.google.android.exoplayer2.ExoPlaybackException r3 = r3.createRendererException(r0, r1)
            throw r3
    }

    public int canKeepCodec(android.media.MediaCodec r1, com.google.android.exoplayer2.mediacodec.MediaCodecInfo r2, com.google.android.exoplayer2.Format r3, com.google.android.exoplayer2.Format r4) {
            r0 = this;
            r0 = 0
            return r0
    }

    public abstract void configureCodec(com.google.android.exoplayer2.mediacodec.MediaCodecInfo r1, android.media.MediaCodec r2, com.google.android.exoplayer2.Format r3, android.media.MediaCrypto r4, float r5);

    public com.google.android.exoplayer2.mediacodec.MediaCodecRenderer.DecoderException createDecoderException(java.lang.Throwable r1, com.google.android.exoplayer2.mediacodec.MediaCodecInfo r2) {
            r0 = this;
            com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$DecoderException r0 = new com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$DecoderException
            r0.<init>(r1, r2)
            return r0
    }

    public void experimental_setRenderTimeLimitMs(long r1) {
            r0 = this;
            r0.renderTimeLimitMs = r1
            return
    }

    public void experimental_setSkipMediaCodecStopOnRelease(boolean r1) {
            r0 = this;
            r0.skipMediaCodecStopOnRelease = r1
            return
    }

    public final boolean flushOrReinitializeCodec() throws com.google.android.exoplayer2.ExoPlaybackException {
            r1 = this;
            boolean r0 = r1.flushOrReleaseCodec()
            if (r0 == 0) goto L9
            r1.maybeInitCodec()
        L9:
            return r0
    }

    public boolean flushOrReleaseCodec() {
            r5 = this;
            android.media.MediaCodec r0 = r5.codec
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            int r2 = r5.codecDrainAction
            r3 = 3
            r4 = 1
            if (r2 == r3) goto L4b
            boolean r2 = r5.codecNeedsFlushWorkaround
            if (r2 != 0) goto L4b
            boolean r2 = r5.codecNeedsEosFlushWorkaround
            if (r2 == 0) goto L19
            boolean r2 = r5.codecReceivedEos
            if (r2 == 0) goto L19
            goto L4b
        L19:
            r0.flush()
            r5.resetInputBuffer()
            r5.resetOutputBuffer()
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5.codecHotswapDeadlineMs = r2
            r5.codecReceivedEos = r1
            r5.codecReceivedBuffers = r1
            r5.waitingForFirstSyncSample = r4
            r5.codecNeedsAdaptationWorkaroundBuffer = r1
            r5.shouldSkipAdaptationWorkaroundOutputBuffer = r1
            r5.isDecodeOnlyOutputBuffer = r1
            r5.isLastOutputBuffer = r1
            r5.waitingForKeys = r1
            java.util.ArrayList<java.lang.Long> r0 = r5.decodeOnlyPresentationTimestamps
            r0.clear()
            r5.largestQueuedPresentationTimeUs = r2
            r5.lastBufferInStreamPresentationTimeUs = r2
            r5.codecDrainState = r1
            r5.codecDrainAction = r1
            boolean r0 = r5.codecReconfigured
            r5.codecReconfigurationState = r0
            return r1
        L4b:
            r5.releaseCodec()
            return r4
    }

    public final android.media.MediaCodec getCodec() {
            r0 = this;
            android.media.MediaCodec r0 = r0.codec
            return r0
    }

    public final com.google.android.exoplayer2.mediacodec.MediaCodecInfo getCodecInfo() {
            r0 = this;
            com.google.android.exoplayer2.mediacodec.MediaCodecInfo r0 = r0.codecInfo
            return r0
    }

    public boolean getCodecNeedsEosPropagation() {
            r0 = this;
            r0 = 0
            return r0
    }

    public float getCodecOperatingRateV23(float r1, com.google.android.exoplayer2.Format r2, com.google.android.exoplayer2.Format[] r3) {
            r0 = this;
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            return r0
    }

    public abstract java.util.List<com.google.android.exoplayer2.mediacodec.MediaCodecInfo> getDecoderInfos(com.google.android.exoplayer2.mediacodec.MediaCodecSelector r1, com.google.android.exoplayer2.Format r2, boolean r3) throws com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException;

    public long getDequeueOutputBufferTimeoutUs() {
            r2 = this;
            r0 = 0
            return r0
    }

    public void handleInputBufferSupplementalData(com.google.android.exoplayer2.decoder.DecoderInputBuffer r1) throws com.google.android.exoplayer2.ExoPlaybackException {
            r0 = this;
            return
    }

    public boolean isDecodeOnlyBuffer(long r6) {
            r5 = this;
            java.util.ArrayList<java.lang.Long> r0 = r5.decodeOnlyPresentationTimestamps
            int r0 = r0.size()
            r1 = 0
            r2 = r1
        L8:
            if (r2 >= r0) goto L24
            java.util.ArrayList<java.lang.Long> r3 = r5.decodeOnlyPresentationTimestamps
            java.lang.Object r3 = r3.get(r2)
            java.lang.Long r3 = (java.lang.Long) r3
            long r3 = r3.longValue()
            int r3 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r3 != 0) goto L21
            java.util.ArrayList<java.lang.Long> r5 = r5.decodeOnlyPresentationTimestamps
            r5.remove(r2)
            r5 = 1
            return r5
        L21:
            int r2 = r2 + 1
            goto L8
        L24:
            return r1
    }

    @Override // com.google.android.exoplayer2.Renderer
    public boolean isEnded() {
            r0 = this;
            boolean r0 = r0.outputStreamEnded
            return r0
    }

    @Override // com.google.android.exoplayer2.Renderer
    public boolean isReady() {
            r4 = this;
            com.google.android.exoplayer2.Format r0 = r4.inputFormat
            if (r0 == 0) goto L2b
            boolean r0 = r4.waitingForKeys
            if (r0 != 0) goto L2b
            boolean r0 = r4.isSourceReady()
            if (r0 != 0) goto L29
            boolean r0 = r4.hasOutputBuffer()
            if (r0 != 0) goto L29
            long r0 = r4.codecHotswapDeadlineMs
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L2b
            long r0 = android.os.SystemClock.elapsedRealtime()
            long r2 = r4.codecHotswapDeadlineMs
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 >= 0) goto L2b
        L29:
            r4 = 1
            return r4
        L2b:
            r4 = 0
            return r4
    }

    public final void maybeInitCodec() throws com.google.android.exoplayer2.ExoPlaybackException {
            r6 = this;
            android.media.MediaCodec r0 = r6.codec
            if (r0 != 0) goto L90
            com.google.android.exoplayer2.Format r0 = r6.inputFormat
            if (r0 != 0) goto La
            goto L90
        La:
            com.google.android.exoplayer2.drm.DrmSession<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r0 = r6.sourceDrmSession
            r6.setCodecDrmSession(r0)
            com.google.android.exoplayer2.Format r0 = r6.inputFormat
            java.lang.String r0 = r0.sampleMimeType
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "maybeInitCodec() mimeType: "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "MediaCodecRenderer"
            com.google.android.exoplayer2.util.Log.e(r2, r1)
            com.google.android.exoplayer2.drm.DrmSession<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r1 = r6.codecDrmSession
            if (r1 == 0) goto L80
            android.media.MediaCrypto r2 = r6.mediaCrypto
            r3 = 1
            if (r2 != 0) goto L63
            com.google.android.exoplayer2.drm.ExoMediaCrypto r1 = r1.getMediaCrypto()
            com.google.android.exoplayer2.drm.FrameworkMediaCrypto r1 = (com.google.android.exoplayer2.drm.FrameworkMediaCrypto) r1
            if (r1 != 0) goto L40
            com.google.android.exoplayer2.drm.DrmSession<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r0 = r6.codecDrmSession
            com.google.android.exoplayer2.drm.DrmSession$DrmSessionException r0 = r0.getError()
            if (r0 == 0) goto L90
            goto L63
        L40:
            android.media.MediaCrypto r2 = new android.media.MediaCrypto     // Catch: android.media.MediaCryptoException -> L5b
            java.util.UUID r4 = r1.uuid     // Catch: android.media.MediaCryptoException -> L5b
            byte[] r5 = r1.sessionId     // Catch: android.media.MediaCryptoException -> L5b
            r2.<init>(r4, r5)     // Catch: android.media.MediaCryptoException -> L5b
            r6.mediaCrypto = r2     // Catch: android.media.MediaCryptoException -> L5b
            boolean r1 = r1.forceAllowInsecureDecoderComponents
            if (r1 != 0) goto L57
            boolean r0 = r2.requiresSecureDecoderComponent(r0)
            if (r0 == 0) goto L57
            r0 = r3
            goto L58
        L57:
            r0 = 0
        L58:
            r6.mediaCryptoRequiresSecureDecoder = r0
            goto L63
        L5b:
            r0 = move-exception
            com.google.android.exoplayer2.Format r1 = r6.inputFormat
            com.google.android.exoplayer2.ExoPlaybackException r6 = r6.createRendererException(r0, r1)
            throw r6
        L63:
            boolean r0 = com.google.android.exoplayer2.drm.FrameworkMediaCrypto.WORKAROUND_DEVICE_NEEDS_KEYS_TO_CONFIGURE_CODEC
            if (r0 == 0) goto L80
            com.google.android.exoplayer2.drm.DrmSession<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r0 = r6.codecDrmSession
            int r0 = r0.getState()
            if (r0 == r3) goto L73
            r1 = 4
            if (r0 == r1) goto L80
            goto L90
        L73:
            com.google.android.exoplayer2.drm.DrmSession<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r0 = r6.codecDrmSession
            com.google.android.exoplayer2.drm.DrmSession$DrmSessionException r0 = r0.getError()
            com.google.android.exoplayer2.Format r1 = r6.inputFormat
            com.google.android.exoplayer2.ExoPlaybackException r6 = r6.createRendererException(r0, r1)
            throw r6
        L80:
            android.media.MediaCrypto r0 = r6.mediaCrypto     // Catch: com.google.android.exoplayer2.mediacodec.MediaCodecRenderer.DecoderInitializationException -> L88
            boolean r1 = r6.mediaCryptoRequiresSecureDecoder     // Catch: com.google.android.exoplayer2.mediacodec.MediaCodecRenderer.DecoderInitializationException -> L88
            r6.maybeInitCodecWithFallback(r0, r1)     // Catch: com.google.android.exoplayer2.mediacodec.MediaCodecRenderer.DecoderInitializationException -> L88
            return
        L88:
            r0 = move-exception
            com.google.android.exoplayer2.Format r1 = r6.inputFormat
            com.google.android.exoplayer2.ExoPlaybackException r6 = r6.createRendererException(r0, r1)
            throw r6
        L90:
            return
    }

    public void onCodecInitialized(java.lang.String r1, long r2, long r4) {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    public void onDisabled() {
            r2 = this;
            java.lang.String r0 = "MediaCodecRenderer"
            java.lang.String r1 = "onDisabled()"
            com.google.android.exoplayer2.util.Log.i(r0, r1)
            r0 = 0
            r2.inputFormat = r0
            com.google.android.exoplayer2.appleextersion.DecoderInputBufferProcessor r0 = r2.decoderInputBufferProcessor
            if (r0 == 0) goto L14
            r0.release()
            r2.onReset()
        L14:
            com.google.android.exoplayer2.drm.DrmSession<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r0 = r2.sourceDrmSession
            if (r0 != 0) goto L21
            com.google.android.exoplayer2.drm.DrmSession<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r0 = r2.codecDrmSession
            if (r0 == 0) goto L1d
            goto L21
        L1d:
            r2.flushOrReleaseCodec()
            return
        L21:
            r2.onReset()
            return
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    public void onEnabled(boolean r2) throws com.google.android.exoplayer2.ExoPlaybackException {
            r1 = this;
            java.lang.String r2 = "MediaCodecRenderer"
            java.lang.String r0 = "onEnabled()"
            com.google.android.exoplayer2.util.Log.i(r2, r0)
            com.google.android.exoplayer2.drm.DrmSessionManager<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r2 = r1.drmSessionManager
            if (r2 == 0) goto L15
            boolean r0 = r1.drmResourcesAcquired
            if (r0 != 0) goto L15
            r0 = 1
            r1.drmResourcesAcquired = r0
            r2.prepare()
        L15:
            com.google.android.exoplayer2.decoder.DecoderCounters r2 = new com.google.android.exoplayer2.decoder.DecoderCounters
            r2.<init>()
            r1.decoderCounters = r2
            return
    }

    public void onInputFormatChanged(com.google.android.exoplayer2.FormatHolder r5) throws com.google.android.exoplayer2.ExoPlaybackException {
            r4 = this;
            java.lang.String r0 = "MediaCodecRenderer"
            java.lang.String r1 = "onInputFormatChanged()"
            com.google.android.exoplayer2.util.Log.d(r0, r1)
            r0 = 1
            r4.waitingForFirstSampleInFormat = r0
            com.google.android.exoplayer2.Format r1 = r5.format
            java.lang.Object r1 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r1)
            com.google.android.exoplayer2.Format r1 = (com.google.android.exoplayer2.Format) r1
            boolean r2 = r5.includesDrmSession
            if (r2 == 0) goto L1c
            com.google.android.exoplayer2.drm.DrmSession<?> r5 = r5.drmSession
            r4.setSourceDrmSession(r5)
            goto L28
        L1c:
            com.google.android.exoplayer2.Format r5 = r4.inputFormat
            com.google.android.exoplayer2.drm.DrmSessionManager<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r2 = r4.drmSessionManager
            com.google.android.exoplayer2.drm.DrmSession<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r3 = r4.sourceDrmSession
            com.google.android.exoplayer2.drm.DrmSession r5 = r4.getUpdatedSourceDrmSession(r5, r1, r2, r3)
            r4.sourceDrmSession = r5
        L28:
            r4.inputFormat = r1
            android.media.MediaCodec r5 = r4.codec
            if (r5 != 0) goto L32
            r4.maybeInitCodec()
            return
        L32:
            com.google.android.exoplayer2.drm.DrmSession<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r5 = r4.sourceDrmSession
            if (r5 != 0) goto L3a
            com.google.android.exoplayer2.drm.DrmSession<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r2 = r4.codecDrmSession
            if (r2 != 0) goto L5c
        L3a:
            if (r5 == 0) goto L40
            com.google.android.exoplayer2.drm.DrmSession<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r2 = r4.codecDrmSession
            if (r2 == 0) goto L5c
        L40:
            com.google.android.exoplayer2.drm.DrmSession<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r2 = r4.codecDrmSession
            if (r5 == r2) goto L50
            com.google.android.exoplayer2.mediacodec.MediaCodecInfo r2 = r4.codecInfo
            boolean r2 = r2.secure
            if (r2 != 0) goto L50
            boolean r5 = maybeRequiresSecureDecoder(r5, r1)
            if (r5 != 0) goto L5c
        L50:
            int r5 = com.google.android.exoplayer2.util.Util.SDK_INT
            r2 = 23
            if (r5 >= r2) goto L60
            com.google.android.exoplayer2.drm.DrmSession<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r5 = r4.sourceDrmSession
            com.google.android.exoplayer2.drm.DrmSession<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r2 = r4.codecDrmSession
            if (r5 == r2) goto L60
        L5c:
            r4.drainAndReinitializeCodec()
            return
        L60:
            android.media.MediaCodec r5 = r4.codec
            com.google.android.exoplayer2.mediacodec.MediaCodecInfo r2 = r4.codecInfo
            com.google.android.exoplayer2.Format r3 = r4.codecFormat
            int r5 = r4.canKeepCodec(r5, r2, r3, r1)
            if (r5 == 0) goto Lcf
            if (r5 == r0) goto Lbc
            r2 = 2
            if (r5 == r2) goto L89
            r0 = 3
            if (r5 != r0) goto L83
            r4.codecFormat = r1
            r4.updateCodecOperatingRate()
            com.google.android.exoplayer2.drm.DrmSession<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r5 = r4.sourceDrmSession
            com.google.android.exoplayer2.drm.DrmSession<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r0 = r4.codecDrmSession
            if (r5 == r0) goto Lbb
            r4.drainAndUpdateCodecDrmSession()
            return
        L83:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            r4.<init>()
            throw r4
        L89:
            boolean r5 = r4.codecNeedsReconfigureWorkaround
            if (r5 == 0) goto L91
            r4.drainAndReinitializeCodec()
            return
        L91:
            r4.codecReconfigured = r0
            r4.codecReconfigurationState = r0
            int r5 = r4.codecAdaptationWorkaroundMode
            if (r5 == r2) goto Lab
            if (r5 != r0) goto Laa
            int r5 = r1.width
            com.google.android.exoplayer2.Format r2 = r4.codecFormat
            int r3 = r2.width
            if (r5 != r3) goto Laa
            int r5 = r1.height
            int r2 = r2.height
            if (r5 != r2) goto Laa
            goto Lab
        Laa:
            r0 = 0
        Lab:
            r4.codecNeedsAdaptationWorkaroundBuffer = r0
            r4.codecFormat = r1
            r4.updateCodecOperatingRate()
            com.google.android.exoplayer2.drm.DrmSession<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r5 = r4.sourceDrmSession
            com.google.android.exoplayer2.drm.DrmSession<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r0 = r4.codecDrmSession
            if (r5 == r0) goto Lbb
            r4.drainAndUpdateCodecDrmSession()
        Lbb:
            return
        Lbc:
            r4.codecFormat = r1
            r4.updateCodecOperatingRate()
            com.google.android.exoplayer2.drm.DrmSession<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r5 = r4.sourceDrmSession
            com.google.android.exoplayer2.drm.DrmSession<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r0 = r4.codecDrmSession
            if (r5 == r0) goto Lcb
            r4.drainAndUpdateCodecDrmSession()
            return
        Lcb:
            r4.drainAndFlushCodec()
            return
        Lcf:
            r4.drainAndReinitializeCodec()
            return
    }

    public void onOutputFormatChanged(android.media.MediaCodec r1, android.media.MediaFormat r2) throws com.google.android.exoplayer2.ExoPlaybackException {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    public void onPositionReset(long r3, boolean r5) throws com.google.android.exoplayer2.ExoPlaybackException {
            r2 = this;
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r0 = "onPositionReset() position: "
            r5.<init>(r0)
            r0 = 1000(0x3e8, double:4.94E-321)
            long r3 = r3 / r0
            r5.append(r3)
            java.lang.String r3 = r5.toString()
            java.lang.String r4 = "MediaCodecRenderer"
            com.google.android.exoplayer2.util.Log.d(r4, r3)
            r3 = 0
            r2.inputStreamEnded = r3
            r2.outputStreamEnded = r3
            r2.pendingOutputEndOfStream = r3
            r2.flushOrReinitializeCodec()
            com.google.android.exoplayer2.util.TimedValueQueue<com.google.android.exoplayer2.Format> r2 = r2.formatQueue
            r2.clear()
            return
    }

    public void onProcessedOutputBuffer(long r1) {
            r0 = this;
            return
    }

    public void onQueueInputBuffer(com.google.android.exoplayer2.decoder.DecoderInputBuffer r1) {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    public void onReset() {
            r2 = this;
            java.lang.String r0 = "MediaCodecRenderer"
            java.lang.String r1 = "onReset()"
            com.google.android.exoplayer2.util.Log.i(r0, r1)
            r0 = 0
            r2.releaseCodec()     // Catch: java.lang.Throwable -> L1d
            r2.setSourceDrmSession(r0)
            com.google.android.exoplayer2.drm.DrmSessionManager<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r0 = r2.drmSessionManager
            if (r0 == 0) goto L1c
            boolean r1 = r2.drmResourcesAcquired
            if (r1 == 0) goto L1c
            r1 = 0
            r2.drmResourcesAcquired = r1
            r0.release()
        L1c:
            return
        L1d:
            r1 = move-exception
            r2.setSourceDrmSession(r0)
            throw r1
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    public void onStarted() {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    public void onStopped() {
            r0 = this;
            return
    }

    public abstract boolean processOutputBuffer(long r1, long r3, android.media.MediaCodec r5, java.nio.ByteBuffer r6, int r7, int r8, long r9, boolean r11, boolean r12, com.google.android.exoplayer2.Format r13) throws com.google.android.exoplayer2.ExoPlaybackException;

    public void releaseCodec() {
            r5 = this;
            java.lang.String r0 = "MediaCodecRenderer"
            java.lang.String r1 = "releaseCodec()"
            com.google.android.exoplayer2.util.Log.i(r0, r1)
            r0 = 0
            r5.availableCodecInfos = r0
            r5.codecInfo = r0
            r5.codecFormat = r0
            r5.resetInputBuffer()
            r5.resetOutputBuffer()
            r5.resetCodecBuffers()
            r1 = 0
            r5.waitingForKeys = r1
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5.codecHotswapDeadlineMs = r2
            java.util.ArrayList<java.lang.Long> r4 = r5.decodeOnlyPresentationTimestamps
            r4.clear()
            r5.largestQueuedPresentationTimeUs = r2
            r5.lastBufferInStreamPresentationTimeUs = r2
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r2 = r5.buffer
            com.google.android.exoplayer2.appleextersion.AppCryptoInfo r2 = r2.appCryptoInfo
            if (r2 == 0) goto L33
            r2.reset()
        L33:
            android.media.MediaCodec r2 = r5.codec     // Catch: java.lang.Throwable -> L4f
            if (r2 == 0) goto L57
            com.google.android.exoplayer2.decoder.DecoderCounters r3 = r5.decoderCounters     // Catch: java.lang.Throwable -> L4f
            int r4 = r3.decoderReleaseCount     // Catch: java.lang.Throwable -> L4f
            int r4 = r4 + 1
            r3.decoderReleaseCount = r4     // Catch: java.lang.Throwable -> L4f
            boolean r3 = r5.skipMediaCodecStopOnRelease     // Catch: java.lang.Throwable -> L47
            if (r3 != 0) goto L49
            r2.stop()     // Catch: java.lang.Throwable -> L47
            goto L49
        L47:
            r2 = move-exception
            goto L51
        L49:
            android.media.MediaCodec r2 = r5.codec     // Catch: java.lang.Throwable -> L4f
            r2.release()     // Catch: java.lang.Throwable -> L4f
            goto L57
        L4f:
            r2 = move-exception
            goto L73
        L51:
            android.media.MediaCodec r3 = r5.codec     // Catch: java.lang.Throwable -> L4f
            r3.release()     // Catch: java.lang.Throwable -> L4f
            throw r2     // Catch: java.lang.Throwable -> L4f
        L57:
            r5.codec = r0
            android.media.MediaCrypto r2 = r5.mediaCrypto     // Catch: java.lang.Throwable -> L61
            if (r2 == 0) goto L63
            r2.release()     // Catch: java.lang.Throwable -> L61
            goto L63
        L61:
            r2 = move-exception
            goto L6b
        L63:
            r5.mediaCrypto = r0
            r5.mediaCryptoRequiresSecureDecoder = r1
            r5.setCodecDrmSession(r0)
            return
        L6b:
            r5.mediaCrypto = r0
            r5.mediaCryptoRequiresSecureDecoder = r1
            r5.setCodecDrmSession(r0)
            throw r2
        L73:
            r5.codec = r0
            android.media.MediaCrypto r3 = r5.mediaCrypto     // Catch: java.lang.Throwable -> L7d
            if (r3 == 0) goto L7f
            r3.release()     // Catch: java.lang.Throwable -> L7d
            goto L7f
        L7d:
            r2 = move-exception
            goto L87
        L7f:
            r5.mediaCrypto = r0
            r5.mediaCryptoRequiresSecureDecoder = r1
            r5.setCodecDrmSession(r0)
            throw r2
        L87:
            r5.mediaCrypto = r0
            r5.mediaCryptoRequiresSecureDecoder = r1
            r5.setCodecDrmSession(r0)
            throw r2
    }

    @Override // com.google.android.exoplayer2.Renderer
    public void render(long r4, long r6) throws com.google.android.exoplayer2.ExoPlaybackException {
            r3 = this;
            boolean r0 = r3.pendingOutputEndOfStream
            r1 = 0
            if (r0 == 0) goto La
            r3.pendingOutputEndOfStream = r1
            r3.processEndOfStream()
        La:
            boolean r0 = r3.outputStreamEnded     // Catch: java.lang.IllegalStateException -> L12
            if (r0 == 0) goto L14
            r3.renderToEndOfStream()     // Catch: java.lang.IllegalStateException -> L12
            return
        L12:
            r4 = move-exception
            goto L5c
        L14:
            com.google.android.exoplayer2.Format r0 = r3.inputFormat     // Catch: java.lang.IllegalStateException -> L12
            if (r0 != 0) goto L20
            r0 = 1
            boolean r0 = r3.readToFlagsOnlyBuffer(r0)     // Catch: java.lang.IllegalStateException -> L12
            if (r0 != 0) goto L20
            return
        L20:
            r3.maybeInitCodec()     // Catch: java.lang.IllegalStateException -> L12
            android.media.MediaCodec r0 = r3.codec     // Catch: java.lang.IllegalStateException -> L12
            if (r0 == 0) goto L48
            long r0 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.IllegalStateException -> L12
            java.lang.String r2 = "drainAndFeed"
            com.google.android.exoplayer2.util.TraceUtil.beginSection(r2)     // Catch: java.lang.IllegalStateException -> L12
        L30:
            boolean r2 = r3.drainOutputBuffer(r4, r6)     // Catch: java.lang.IllegalStateException -> L12
            if (r2 == 0) goto L37
            goto L30
        L37:
            boolean r4 = r3.feedInputBuffer()     // Catch: java.lang.IllegalStateException -> L12
            if (r4 == 0) goto L44
            boolean r4 = r3.shouldContinueFeeding(r0)     // Catch: java.lang.IllegalStateException -> L12
            if (r4 == 0) goto L44
            goto L37
        L44:
            com.google.android.exoplayer2.util.TraceUtil.endSection()     // Catch: java.lang.IllegalStateException -> L12
            goto L56
        L48:
            com.google.android.exoplayer2.decoder.DecoderCounters r6 = r3.decoderCounters     // Catch: java.lang.IllegalStateException -> L12
            int r7 = r6.skippedInputBufferCount     // Catch: java.lang.IllegalStateException -> L12
            int r4 = r3.skipSource(r4)     // Catch: java.lang.IllegalStateException -> L12
            int r7 = r7 + r4
            r6.skippedInputBufferCount = r7     // Catch: java.lang.IllegalStateException -> L12
            r3.readToFlagsOnlyBuffer(r1)     // Catch: java.lang.IllegalStateException -> L12
        L56:
            com.google.android.exoplayer2.decoder.DecoderCounters r4 = r3.decoderCounters     // Catch: java.lang.IllegalStateException -> L12
            r4.ensureUpdated()     // Catch: java.lang.IllegalStateException -> L12
            return
        L5c:
            boolean r5 = isMediaCodecException(r4)
            if (r5 == 0) goto L69
            com.google.android.exoplayer2.Format r5 = r3.inputFormat
            com.google.android.exoplayer2.ExoPlaybackException r3 = r3.createRendererException(r4, r5)
            throw r3
        L69:
            throw r4
    }

    public void renderToEndOfStream() throws com.google.android.exoplayer2.ExoPlaybackException {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void setOperatingRate(float r2) throws com.google.android.exoplayer2.ExoPlaybackException {
            r1 = this;
            r1.rendererOperatingRate = r2
            android.media.MediaCodec r2 = r1.codec
            if (r2 == 0) goto L14
            int r2 = r1.codecDrainAction
            r0 = 3
            if (r2 == r0) goto L14
            int r2 = r1.getState()
            if (r2 == 0) goto L14
            r1.updateCodecOperatingRate()
        L14:
            return
    }

    public final void setPendingOutputEndOfStream() {
            r1 = this;
            r0 = 1
            r1.pendingOutputEndOfStream = r0
            return
    }

    public boolean shouldInitCodec(com.google.android.exoplayer2.mediacodec.MediaCodecInfo r1) {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.google.android.exoplayer2.RendererCapabilities
    public final int supportsFormat(com.google.android.exoplayer2.Format r3) throws com.google.android.exoplayer2.ExoPlaybackException {
            r2 = this;
            com.google.android.exoplayer2.mediacodec.MediaCodecSelector r0 = r2.mediaCodecSelector     // Catch: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException -> L9
            com.google.android.exoplayer2.drm.DrmSessionManager<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r1 = r2.drmSessionManager     // Catch: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException -> L9
            int r2 = r2.supportsFormat(r0, r1, r3)     // Catch: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException -> L9
            return r2
        L9:
            r0 = move-exception
            com.google.android.exoplayer2.ExoPlaybackException r2 = r2.createRendererException(r0, r3)
            throw r2
    }

    public abstract int supportsFormat(com.google.android.exoplayer2.mediacodec.MediaCodecSelector r1, com.google.android.exoplayer2.drm.DrmSessionManager<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r2, com.google.android.exoplayer2.Format r3) throws com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException;

    @Override // com.google.android.exoplayer2.BaseRenderer, com.google.android.exoplayer2.RendererCapabilities
    public final int supportsMixedMimeTypeAdaptation() {
            r0 = this;
            r0 = 8
            return r0
    }

    public final com.google.android.exoplayer2.Format updateOutputFormatForTime(long r2) {
            r1 = this;
            com.google.android.exoplayer2.util.TimedValueQueue<com.google.android.exoplayer2.Format> r0 = r1.formatQueue
            java.lang.Object r2 = r0.pollFloor(r2)
            com.google.android.exoplayer2.Format r2 = (com.google.android.exoplayer2.Format) r2
            if (r2 == 0) goto Lc
            r1.outputFormat = r2
        Lc:
            return r2
    }
}
