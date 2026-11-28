package com.google.android.exoplayer2.video;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class MediaCodecVideoRenderer extends com.google.android.exoplayer2.mediacodec.MediaCodecRenderer {
    private static final float INITIAL_FORMAT_MAX_INPUT_SIZE_SCALE_FACTOR = 1.5f;
    private static final java.lang.String KEY_CROP_BOTTOM = "crop-bottom";
    private static final java.lang.String KEY_CROP_LEFT = "crop-left";
    private static final java.lang.String KEY_CROP_RIGHT = "crop-right";
    private static final java.lang.String KEY_CROP_TOP = "crop-top";
    private static final int MAX_PENDING_OUTPUT_STREAM_OFFSET_COUNT = 10;
    private static final int[] STANDARD_LONG_EDGE_VIDEO_PX = null;
    private static final java.lang.String TAG = "MediaCodecVideoRenderer";
    private static final long TUNNELING_EOS_PRESENTATION_TIME_US = Long.MAX_VALUE;
    private static boolean deviceNeedsSetOutputSurfaceWorkaround;
    private static boolean evaluatedDeviceNeedsSetOutputSurfaceWorkaround;
    private final long allowedJoiningTimeMs;
    private int buffersInCodecCount;
    private boolean codecHandlesHdr10PlusOutOfBandMetadata;
    private com.google.android.exoplayer2.video.MediaCodecVideoRenderer.CodecMaxValues codecMaxValues;
    private boolean codecNeedsSetOutputSurfaceWorkaround;
    private int consecutiveDroppedFrameCount;
    private final android.content.Context context;
    private int currentHeight;
    private android.media.MediaFormat currentMediaFormat;
    private float currentPixelWidthHeightRatio;
    private int currentUnappliedRotationDegrees;
    private int currentWidth;
    private final boolean deviceNeedsNoPostProcessWorkaround;
    private long droppedFrameAccumulationStartTimeMs;
    private int droppedFrames;
    private android.view.Surface dummySurface;
    private final com.google.android.exoplayer2.video.VideoRendererEventListener.EventDispatcher eventDispatcher;
    private com.google.android.exoplayer2.video.VideoFrameMetadataListener frameMetadataListener;
    private final com.google.android.exoplayer2.video.VideoFrameReleaseTimeHelper frameReleaseTimeHelper;
    private long initialPositionUs;
    private long joiningDeadlineMs;
    private long lastInputTimeUs;
    private long lastRenderTimeUs;
    private final int maxDroppedFramesToNotify;
    private long outputStreamOffsetUs;
    private int pendingOutputStreamOffsetCount;
    private final long[] pendingOutputStreamOffsetsUs;
    private final long[] pendingOutputStreamSwitchTimesUs;
    private float pendingPixelWidthHeightRatio;
    private int pendingRotationDegrees;
    private boolean renderedFirstFrame;
    private int reportedHeight;
    private float reportedPixelWidthHeightRatio;
    private int reportedUnappliedRotationDegrees;
    private int reportedWidth;
    private int scalingMode;
    private android.view.Surface surface;
    private boolean tunneling;
    private int tunnelingAudioSessionId;
    com.google.android.exoplayer2.video.MediaCodecVideoRenderer.OnFrameRenderedListenerV23 tunnelingOnFrameRenderedListener;

    /* JADX INFO: compiled from: MusicApp */
    public static final class CodecMaxValues {
        public final int height;
        public final int inputSize;
        public final int width;

        public CodecMaxValues(int r1, int r2, int r3) {
                r0 = this;
                r0.<init>()
                r0.width = r1
                r0.height = r2
                r0.inputSize = r3
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @android.annotation.TargetApi(23)
    public final class OnFrameRenderedListenerV23 implements android.media.MediaCodec.OnFrameRenderedListener, android.os.Handler.Callback {
        private static final int HANDLE_FRAME_RENDERED = 0;
        private final android.os.Handler handler;
        final /* synthetic */ com.google.android.exoplayer2.video.MediaCodecVideoRenderer this$0;

        public OnFrameRenderedListenerV23(com.google.android.exoplayer2.video.MediaCodecVideoRenderer r1, android.media.MediaCodec r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                android.os.Handler r1 = new android.os.Handler
                r1.<init>(r0)
                r0.handler = r1
                r2.setOnFrameRenderedListener(r0, r1)
                return
        }

        private void handleFrameRendered(long r4) {
                r3 = this;
                com.google.android.exoplayer2.video.MediaCodecVideoRenderer r0 = r3.this$0
                com.google.android.exoplayer2.video.MediaCodecVideoRenderer$OnFrameRenderedListenerV23 r1 = r0.tunnelingOnFrameRenderedListener
                if (r3 == r1) goto L7
                return
            L7:
                r1 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                int r3 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
                if (r3 != 0) goto L14
                com.google.android.exoplayer2.video.MediaCodecVideoRenderer.access$000(r0)
                return
            L14:
                r0.onProcessedTunneledBuffer(r4)
                return
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(android.os.Message r3) {
                r2 = this;
                int r0 = r3.what
                if (r0 == 0) goto L6
                r2 = 0
                return r2
            L6:
                int r0 = r3.arg1
                int r3 = r3.arg2
                long r0 = com.google.android.exoplayer2.util.Util.toLong(r0, r3)
                r2.handleFrameRendered(r0)
                r2 = 1
                return r2
        }

        @Override // android.media.MediaCodec.OnFrameRenderedListener
        public void onFrameRendered(android.media.MediaCodec r1, long r2, long r4) {
                r0 = this;
                int r1 = com.google.android.exoplayer2.util.Util.SDK_INT
                r4 = 30
                if (r1 >= r4) goto L19
                android.os.Handler r1 = r0.handler
                r4 = 32
                long r4 = r2 >> r4
                int r4 = (int) r4
                int r2 = (int) r2
                r3 = 0
                android.os.Message r1 = android.os.Message.obtain(r1, r3, r4, r2)
                android.os.Handler r0 = r0.handler
                r0.sendMessageAtFrontOfQueue(r1)
                return
            L19:
                r0.handleFrameRendered(r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class VideoDecoderException extends com.google.android.exoplayer2.mediacodec.MediaCodecRenderer.DecoderException {
        public final boolean isSurfaceValid;
        public final int surfaceIdentityHashCode;

        public VideoDecoderException(java.lang.Throwable r1, com.google.android.exoplayer2.mediacodec.MediaCodecInfo r2, android.view.Surface r3) {
                r0 = this;
                r0.<init>(r1, r2)
                int r1 = java.lang.System.identityHashCode(r3)
                r0.surfaceIdentityHashCode = r1
                if (r3 == 0) goto L14
                boolean r1 = r3.isValid()
                if (r1 == 0) goto L12
                goto L14
            L12:
                r1 = 0
                goto L15
            L14:
                r1 = 1
            L15:
                r0.isSurfaceValid = r1
                return
        }
    }

    static {
            r0 = 9
            int[] r0 = new int[r0]
            r0 = {x000a: FILL_ARRAY_DATA , data: [1920, 1600, 1440, 1280, 960, 854, 640, 540, 480} // fill-array
            com.google.android.exoplayer2.video.MediaCodecVideoRenderer.STANDARD_LONG_EDGE_VIDEO_PX = r0
            return
    }

    public MediaCodecVideoRenderer(android.content.Context r3, com.google.android.exoplayer2.mediacodec.MediaCodecSelector r4) {
            r2 = this;
            r0 = 0
            r2.<init>(r3, r4, r0)
            return
    }

    public MediaCodecVideoRenderer(android.content.Context r9, com.google.android.exoplayer2.mediacodec.MediaCodecSelector r10, long r11) {
            r8 = this;
            r6 = 0
            r7 = -1
            r5 = 0
            r0 = r8
            r1 = r9
            r2 = r10
            r3 = r11
            r0.<init>(r1, r2, r3, r5, r6, r7)
            return
    }

    public MediaCodecVideoRenderer(android.content.Context r11, com.google.android.exoplayer2.mediacodec.MediaCodecSelector r12, long r13, android.os.Handler r15, com.google.android.exoplayer2.video.VideoRendererEventListener r16, int r17) {
            r10 = this;
            r5 = 0
            r6 = 0
            r0 = r10
            r1 = r11
            r2 = r12
            r3 = r13
            r7 = r15
            r8 = r16
            r9 = r17
            r0.<init>(r1, r2, r3, r5, r6, r7, r8, r9)
            return
    }

    @java.lang.Deprecated
    public MediaCodecVideoRenderer(android.content.Context r12, com.google.android.exoplayer2.mediacodec.MediaCodecSelector r13, long r14, com.google.android.exoplayer2.drm.DrmSessionManager<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r16, boolean r17, android.os.Handler r18, com.google.android.exoplayer2.video.VideoRendererEventListener r19, int r20) {
            r11 = this;
            r7 = 0
            r0 = r11
            r1 = r12
            r2 = r13
            r3 = r14
            r5 = r16
            r6 = r17
            r8 = r18
            r9 = r19
            r10 = r20
            r0.<init>(r1, r2, r3, r5, r6, r7, r8, r9, r10)
            return
    }

    @java.lang.Deprecated
    public MediaCodecVideoRenderer(android.content.Context r8, com.google.android.exoplayer2.mediacodec.MediaCodecSelector r9, long r10, com.google.android.exoplayer2.drm.DrmSessionManager<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r12, boolean r13, boolean r14, android.os.Handler r15, com.google.android.exoplayer2.video.VideoRendererEventListener r16, int r17) {
            r7 = this;
            r1 = 2
            r6 = 1106247680(0x41f00000, float:30.0)
            r0 = r7
            r2 = r9
            r3 = r12
            r4 = r13
            r5 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.allowedJoiningTimeMs = r10
            r9 = r17
            r7.maxDroppedFramesToNotify = r9
            android.content.Context r8 = r8.getApplicationContext()
            r7.context = r8
            com.google.android.exoplayer2.video.VideoFrameReleaseTimeHelper r9 = new com.google.android.exoplayer2.video.VideoFrameReleaseTimeHelper
            r9.<init>(r8)
            r7.frameReleaseTimeHelper = r9
            com.google.android.exoplayer2.video.VideoRendererEventListener$EventDispatcher r8 = new com.google.android.exoplayer2.video.VideoRendererEventListener$EventDispatcher
            r9 = r16
            r8.<init>(r15, r9)
            r7.eventDispatcher = r8
            boolean r8 = deviceNeedsNoPostProcessWorkaround()
            r7.deviceNeedsNoPostProcessWorkaround = r8
            r8 = 10
            long[] r9 = new long[r8]
            r7.pendingOutputStreamOffsetsUs = r9
            long[] r8 = new long[r8]
            r7.pendingOutputStreamSwitchTimesUs = r8
            r8 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r7.outputStreamOffsetUs = r8
            r7.lastInputTimeUs = r8
            r7.joiningDeadlineMs = r8
            r8 = -1
            r7.currentWidth = r8
            r7.currentHeight = r8
            r8 = -1082130432(0xffffffffbf800000, float:-1.0)
            r7.currentPixelWidthHeightRatio = r8
            r7.pendingPixelWidthHeightRatio = r8
            r8 = 1
            r7.scalingMode = r8
            r7.clearReportedVideoSize()
            return
    }

    public MediaCodecVideoRenderer(android.content.Context r10, com.google.android.exoplayer2.mediacodec.MediaCodecSelector r11, long r12, com.google.android.exoplayer2.drm.DrmSessionManager<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r14, boolean r15, boolean r16, android.os.Handler r17, com.google.android.exoplayer2.video.VideoRendererEventListener r18, int r19, com.google.android.exoplayer2.drm.appledrm.DrmManager r20, com.google.android.exoplayer2.appleextersion.DecryptoProxyWrapper r21) {
            r9 = this;
            r1 = 2
            r6 = 1106247680(0x41f00000, float:30.0)
            r0 = r9
            r2 = r11
            r3 = r14
            r4 = r15
            r5 = r16
            r7 = r20
            r8 = r21
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.allowedJoiningTimeMs = r12
            r11 = r19
            r9.maxDroppedFramesToNotify = r11
            android.content.Context r10 = r10.getApplicationContext()
            r9.context = r10
            com.google.android.exoplayer2.video.VideoFrameReleaseTimeHelper r11 = new com.google.android.exoplayer2.video.VideoFrameReleaseTimeHelper
            r11.<init>(r10)
            r9.frameReleaseTimeHelper = r11
            com.google.android.exoplayer2.video.VideoRendererEventListener$EventDispatcher r10 = new com.google.android.exoplayer2.video.VideoRendererEventListener$EventDispatcher
            r11 = r17
            r12 = r18
            r10.<init>(r11, r12)
            r9.eventDispatcher = r10
            boolean r10 = deviceNeedsNoPostProcessWorkaround()
            r9.deviceNeedsNoPostProcessWorkaround = r10
            r10 = 10
            long[] r11 = new long[r10]
            r9.pendingOutputStreamOffsetsUs = r11
            long[] r10 = new long[r10]
            r9.pendingOutputStreamSwitchTimesUs = r10
            r10 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r9.outputStreamOffsetUs = r10
            r9.lastInputTimeUs = r10
            r9.joiningDeadlineMs = r10
            r10 = -1
            r9.currentWidth = r10
            r9.currentHeight = r10
            r10 = -1082130432(0xffffffffbf800000, float:-1.0)
            r9.currentPixelWidthHeightRatio = r10
            r9.pendingPixelWidthHeightRatio = r10
            r10 = 1
            r9.scalingMode = r10
            r9.clearReportedVideoSize()
            return
    }

    public MediaCodecVideoRenderer(android.content.Context r12, com.google.android.exoplayer2.mediacodec.MediaCodecSelector r13, long r14, boolean r16, android.os.Handler r17, com.google.android.exoplayer2.video.VideoRendererEventListener r18, int r19) {
            r11 = this;
            r5 = 0
            r6 = 0
            r0 = r11
            r1 = r12
            r2 = r13
            r3 = r14
            r7 = r16
            r8 = r17
            r9 = r18
            r10 = r19
            r0.<init>(r1, r2, r3, r5, r6, r7, r8, r9, r10)
            return
    }

    public MediaCodecVideoRenderer(android.content.Context r14, com.google.android.exoplayer2.mediacodec.MediaCodecSelector r15, android.os.Handler r16, com.google.android.exoplayer2.video.VideoRendererEventListener r17, com.google.android.exoplayer2.drm.appledrm.DrmManager r18, com.google.android.exoplayer2.appleextersion.DecryptoProxyWrapper r19) {
            r13 = this;
            r7 = 0
            r10 = -1
            r3 = 0
            r5 = 0
            r6 = 0
            r0 = r13
            r1 = r14
            r2 = r15
            r8 = r16
            r9 = r17
            r11 = r18
            r12 = r19
            r0.<init>(r1, r2, r3, r5, r6, r7, r8, r9, r10, r11, r12)
            return
    }

    public static /* synthetic */ void access$000(com.google.android.exoplayer2.video.MediaCodecVideoRenderer r0) {
            r0.onProcessedTunneledEndOfStream()
            return
    }

    private void clearRenderedFirstFrame() {
            r2 = this;
            r0 = 0
            r2.renderedFirstFrame = r0
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r1 = 23
            if (r0 < r1) goto L1a
            boolean r0 = r2.tunneling
            if (r0 == 0) goto L1a
            android.media.MediaCodec r0 = r2.getCodec()
            if (r0 == 0) goto L1a
            com.google.android.exoplayer2.video.MediaCodecVideoRenderer$OnFrameRenderedListenerV23 r1 = new com.google.android.exoplayer2.video.MediaCodecVideoRenderer$OnFrameRenderedListenerV23
            r1.<init>(r2, r0)
            r2.tunnelingOnFrameRenderedListener = r1
        L1a:
            return
    }

    private void clearReportedVideoSize() {
            r2 = this;
            r0 = -1
            r2.reportedWidth = r0
            r2.reportedHeight = r0
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            r2.reportedPixelWidthHeightRatio = r1
            r2.reportedUnappliedRotationDegrees = r0
            return
    }

    @android.annotation.TargetApi(21)
    private static void configureTunnelingV21(android.media.MediaFormat r2, int r3) {
            java.lang.String r0 = "tunneled-playback"
            r1 = 1
            r2.setFeatureEnabled(r0, r1)
            java.lang.String r0 = "audio-session-id"
            r2.setInteger(r0, r3)
            return
    }

    private static boolean deviceNeedsNoPostProcessWorkaround() {
            java.lang.String r0 = "NVIDIA"
            java.lang.String r1 = com.google.android.exoplayer2.util.Util.MANUFACTURER
            boolean r0 = r0.equals(r1)
            return r0
    }

    private static int getCodecMaxInputSize(com.google.android.exoplayer2.mediacodec.MediaCodecInfo r5, java.lang.String r6, int r7, int r8) {
            r0 = 4
            r1 = 3
            r2 = 2
            r3 = -1
            if (r7 == r3) goto L9b
            if (r8 != r3) goto La
            goto L9b
        La:
            r6.getClass()
            int r4 = r6.hashCode()
            switch(r4) {
                case -1664118616: goto L4d;
                case -1662541442: goto L42;
                case 1187890754: goto L37;
                case 1331836730: goto L2c;
                case 1599127256: goto L21;
                case 1599127257: goto L16;
                default: goto L14;
            }
        L14:
            r6 = r3
            goto L57
        L16:
            java.lang.String r4 = "video/x-vnd.on2.vp9"
            boolean r6 = r6.equals(r4)
            if (r6 != 0) goto L1f
            goto L14
        L1f:
            r6 = 5
            goto L57
        L21:
            java.lang.String r4 = "video/x-vnd.on2.vp8"
            boolean r6 = r6.equals(r4)
            if (r6 != 0) goto L2a
            goto L14
        L2a:
            r6 = r0
            goto L57
        L2c:
            java.lang.String r4 = "video/avc"
            boolean r6 = r6.equals(r4)
            if (r6 != 0) goto L35
            goto L14
        L35:
            r6 = r1
            goto L57
        L37:
            java.lang.String r4 = "video/mp4v-es"
            boolean r6 = r6.equals(r4)
            if (r6 != 0) goto L40
            goto L14
        L40:
            r6 = r2
            goto L57
        L42:
            java.lang.String r4 = "video/hevc"
            boolean r6 = r6.equals(r4)
            if (r6 != 0) goto L4b
            goto L14
        L4b:
            r6 = 1
            goto L57
        L4d:
            java.lang.String r4 = "video/3gpp"
            boolean r6 = r6.equals(r4)
            if (r6 != 0) goto L56
            goto L14
        L56:
            r6 = 0
        L57:
            switch(r6) {
                case 0: goto L5b;
                case 1: goto L96;
                case 2: goto L5b;
                case 3: goto L5e;
                case 4: goto L5b;
                case 5: goto L96;
                default: goto L5a;
            }
        L5a:
            return r3
        L5b:
            int r7 = r7 * r8
        L5c:
            r0 = r2
            goto L97
        L5e:
            java.lang.String r6 = com.google.android.exoplayer2.util.Util.MODEL
            java.lang.String r0 = "BRAVIA 4K 2015"
            boolean r0 = r0.equals(r6)
            if (r0 != 0) goto L95
            java.lang.String r0 = "Amazon"
            java.lang.String r4 = com.google.android.exoplayer2.util.Util.MANUFACTURER
            boolean r0 = r0.equals(r4)
            if (r0 == 0) goto L87
            java.lang.String r0 = "KFSOWI"
            boolean r0 = r0.equals(r6)
            if (r0 != 0) goto L95
            java.lang.String r0 = "AFTS"
            boolean r6 = r0.equals(r6)
            if (r6 == 0) goto L87
            boolean r5 = r5.secure
            if (r5 == 0) goto L87
            goto L95
        L87:
            r5 = 16
            int r6 = com.google.android.exoplayer2.util.Util.ceilDivide(r7, r5)
            int r5 = com.google.android.exoplayer2.util.Util.ceilDivide(r8, r5)
            int r5 = r5 * r6
            int r7 = r5 * 256
            goto L5c
        L95:
            return r3
        L96:
            int r7 = r7 * r8
        L97:
            int r7 = r7 * r1
            int r0 = r0 * r2
            int r7 = r7 / r0
            return r7
        L9b:
            return r3
    }

    private static android.graphics.Point getCodecMaxSize(com.google.android.exoplayer2.mediacodec.MediaCodecInfo r13, com.google.android.exoplayer2.Format r14) {
            int r0 = r14.height
            int r1 = r14.width
            r2 = 0
            if (r0 <= r1) goto L9
            r3 = 1
            goto La
        L9:
            r3 = r2
        La:
            if (r3 == 0) goto Le
            r4 = r0
            goto Lf
        Le:
            r4 = r1
        Lf:
            if (r3 == 0) goto L12
            r0 = r1
        L12:
            float r1 = (float) r0
            float r5 = (float) r4
            float r1 = r1 / r5
            int[] r5 = com.google.android.exoplayer2.video.MediaCodecVideoRenderer.STANDARD_LONG_EDGE_VIDEO_PX
            int r6 = r5.length
        L18:
            r7 = 0
            if (r2 >= r6) goto L6c
            r8 = r5[r2]
            float r9 = (float) r8
            float r9 = r9 * r1
            int r9 = (int) r9
            if (r8 <= r4) goto L6c
            if (r9 > r0) goto L25
            goto L6c
        L25:
            int r10 = com.google.android.exoplayer2.util.Util.SDK_INT
            r11 = 21
            if (r10 < r11) goto L46
            if (r3 == 0) goto L2f
            r7 = r9
            goto L30
        L2f:
            r7 = r8
        L30:
            if (r3 == 0) goto L33
            goto L34
        L33:
            r8 = r9
        L34:
            android.graphics.Point r7 = r13.alignVideoSizeV21(r7, r8)
            float r8 = r14.frameRate
            int r9 = r7.x
            int r10 = r7.y
            double r11 = (double) r8
            boolean r8 = r13.isVideoSizeAndRateSupportedV21(r9, r10, r11)
            if (r8 == 0) goto L69
            return r7
        L46:
            r10 = 16
            int r8 = com.google.android.exoplayer2.util.Util.ceilDivide(r8, r10)     // Catch: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException -> L6c
            int r8 = r8 * r10
            int r9 = com.google.android.exoplayer2.util.Util.ceilDivide(r9, r10)     // Catch: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException -> L6c
            int r9 = r9 * r10
            int r10 = r8 * r9
            int r11 = com.google.android.exoplayer2.mediacodec.MediaCodecUtil.maxH264DecodableFrameSize()     // Catch: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException -> L6c
            if (r10 > r11) goto L69
            android.graphics.Point r13 = new android.graphics.Point     // Catch: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException -> L6c
            if (r3 == 0) goto L60
            r14 = r9
            goto L61
        L60:
            r14 = r8
        L61:
            if (r3 == 0) goto L64
            goto L65
        L64:
            r8 = r9
        L65:
            r13.<init>(r14, r8)     // Catch: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException -> L6c
            return r13
        L69:
            int r2 = r2 + 1
            goto L18
        L6c:
            return r7
    }

    private static java.util.List<com.google.android.exoplayer2.mediacodec.MediaCodecInfo> getDecoderInfos(com.google.android.exoplayer2.mediacodec.MediaCodecSelector r3, com.google.android.exoplayer2.Format r4, boolean r5, boolean r6) throws com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException {
            java.lang.String r0 = r4.sampleMimeType
            if (r0 != 0) goto L7
            java.util.List r3 = java.util.Collections.EMPTY_LIST
            return r3
        L7:
            java.util.List r1 = r3.getDecoderInfos(r0, r5, r6)
            java.util.List r1 = com.google.android.exoplayer2.mediacodec.MediaCodecUtil.getDecoderInfosSortedByFormatSupport(r1, r4)
            java.lang.String r2 = "video/dolby-vision"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L45
            android.util.Pair r4 = com.google.android.exoplayer2.mediacodec.MediaCodecUtil.getCodecProfileAndLevel(r4)
            if (r4 == 0) goto L45
            java.lang.Object r4 = r4.first
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            r0 = 16
            if (r4 == r0) goto L3c
            r0 = 256(0x100, float:3.59E-43)
            if (r4 != r0) goto L2e
            goto L3c
        L2e:
            r0 = 512(0x200, float:7.17E-43)
            if (r4 != r0) goto L45
            java.lang.String r4 = "video/avc"
            java.util.List r3 = r3.getDecoderInfos(r4, r5, r6)
            r1.addAll(r3)
            goto L45
        L3c:
            java.lang.String r4 = "video/hevc"
            java.util.List r3 = r3.getDecoderInfos(r4, r5, r6)
            r1.addAll(r3)
        L45:
            java.util.List r3 = java.util.Collections.unmodifiableList(r1)
            return r3
    }

    private static int getMaxInputSize(com.google.android.exoplayer2.mediacodec.MediaCodecInfo r3, com.google.android.exoplayer2.Format r4) {
            int r0 = r4.maxInputSize
            r1 = -1
            if (r0 == r1) goto L20
            java.util.List<byte[]> r3 = r4.initializationData
            int r3 = r3.size()
            r0 = 0
            r1 = r0
        Ld:
            if (r0 >= r3) goto L1c
            java.util.List<byte[]> r2 = r4.initializationData
            java.lang.Object r2 = r2.get(r0)
            byte[] r2 = (byte[]) r2
            int r2 = r2.length
            int r1 = r1 + r2
            int r0 = r0 + 1
            goto Ld
        L1c:
            int r3 = r4.maxInputSize
            int r3 = r3 + r1
            return r3
        L20:
            java.lang.String r0 = r4.sampleMimeType
            int r1 = r4.width
            int r4 = r4.height
            int r3 = getCodecMaxInputSize(r3, r0, r1, r4)
            return r3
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

    private void maybeNotifyVideoSizeChanged() {
            r5 = this;
            int r0 = r5.currentWidth
            r1 = -1
            if (r0 != r1) goto L9
            int r2 = r5.currentHeight
            if (r2 == r1) goto L22
        L9:
            int r1 = r5.reportedWidth
            if (r1 != r0) goto L23
            int r1 = r5.reportedHeight
            int r2 = r5.currentHeight
            if (r1 != r2) goto L23
            int r1 = r5.reportedUnappliedRotationDegrees
            int r2 = r5.currentUnappliedRotationDegrees
            if (r1 != r2) goto L23
            float r1 = r5.reportedPixelWidthHeightRatio
            float r2 = r5.currentPixelWidthHeightRatio
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 == 0) goto L22
            goto L23
        L22:
            return
        L23:
            com.google.android.exoplayer2.video.VideoRendererEventListener$EventDispatcher r1 = r5.eventDispatcher
            int r2 = r5.currentHeight
            int r3 = r5.currentUnappliedRotationDegrees
            float r4 = r5.currentPixelWidthHeightRatio
            r1.videoSizeChanged(r0, r2, r3, r4)
            int r0 = r5.currentWidth
            r5.reportedWidth = r0
            int r0 = r5.currentHeight
            r5.reportedHeight = r0
            int r0 = r5.currentUnappliedRotationDegrees
            r5.reportedUnappliedRotationDegrees = r0
            float r0 = r5.currentPixelWidthHeightRatio
            r5.reportedPixelWidthHeightRatio = r0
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
            int r2 = r4.reportedHeight
            int r3 = r4.reportedUnappliedRotationDegrees
            float r4 = r4.reportedPixelWidthHeightRatio
            r1.videoSizeChanged(r0, r2, r3, r4)
            return
    }

    private void notifyFrameMetadataListener(long r1, long r3, com.google.android.exoplayer2.Format r5, android.media.MediaFormat r6) {
            r0 = this;
            com.google.android.exoplayer2.video.VideoFrameMetadataListener r0 = r0.frameMetadataListener
            if (r0 == 0) goto L7
            r0.onVideoFrameAboutToBeRendered(r1, r3, r5, r6)
        L7:
            return
    }

    private void onProcessedTunneledEndOfStream() {
            r0 = this;
            r0.setPendingOutputEndOfStream()
            return
    }

    private void processOutputFormat(android.media.MediaCodec r4, int r5, int r6) {
            r3 = this;
            r3.currentWidth = r5
            r3.currentHeight = r6
            float r0 = r3.pendingPixelWidthHeightRatio
            r3.currentPixelWidthHeightRatio = r0
            int r1 = com.google.android.exoplayer2.util.Util.SDK_INT
            r2 = 21
            if (r1 < r2) goto L22
            int r1 = r3.pendingRotationDegrees
            r2 = 90
            if (r1 == r2) goto L18
            r2 = 270(0x10e, float:3.78E-43)
            if (r1 != r2) goto L26
        L18:
            r3.currentWidth = r6
            r3.currentHeight = r5
            r5 = 1065353216(0x3f800000, float:1.0)
            float r5 = r5 / r0
            r3.currentPixelWidthHeightRatio = r5
            goto L26
        L22:
            int r5 = r3.pendingRotationDegrees
            r3.currentUnappliedRotationDegrees = r5
        L26:
            int r3 = r3.scalingMode
            r4.setVideoScalingMode(r3)
            return
    }

    @android.annotation.TargetApi(29)
    private static void setHdr10PlusInfoV29(android.media.MediaCodec r2, byte[] r3) {
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "hdr10-plus-info"
            r0.putByteArray(r1, r3)
            r2.setParameters(r0)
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

    @android.annotation.TargetApi(23)
    private static void setOutputSurfaceV23(android.media.MediaCodec r0, android.view.Surface r1) {
            r0.setOutputSurface(r1)
            return
    }

    private void setSurface(android.view.Surface r5) throws com.google.android.exoplayer2.ExoPlaybackException {
            r4 = this;
            if (r5 != 0) goto L1e
            android.view.Surface r0 = r4.dummySurface
            if (r0 == 0) goto L8
            r5 = r0
            goto L1e
        L8:
            com.google.android.exoplayer2.mediacodec.MediaCodecInfo r0 = r4.getCodecInfo()
            if (r0 == 0) goto L1e
            boolean r1 = r4.shouldUseDummySurface(r0)
            if (r1 == 0) goto L1e
            android.content.Context r5 = r4.context
            boolean r0 = r0.secure
            com.google.android.exoplayer2.video.DummySurface r5 = com.google.android.exoplayer2.video.DummySurface.newInstanceV17(r5, r0)
            r4.dummySurface = r5
        L1e:
            android.view.Surface r0 = r4.surface
            if (r0 == r5) goto L5e
            r4.surface = r5
            int r0 = r4.getState()
            android.media.MediaCodec r1 = r4.getCodec()
            if (r1 == 0) goto L44
            int r2 = com.google.android.exoplayer2.util.Util.SDK_INT
            r3 = 23
            if (r2 < r3) goto L3e
            if (r5 == 0) goto L3e
            boolean r2 = r4.codecNeedsSetOutputSurfaceWorkaround
            if (r2 != 0) goto L3e
            setOutputSurfaceV23(r1, r5)
            goto L44
        L3e:
            r4.releaseCodec()
            r4.maybeInitCodec()
        L44:
            if (r5 == 0) goto L57
            android.view.Surface r1 = r4.dummySurface
            if (r5 == r1) goto L57
            r4.maybeRenotifyVideoSizeChanged()
            r4.clearRenderedFirstFrame()
            r5 = 2
            if (r0 != r5) goto L6a
            r4.setJoiningDeadlineMs()
            return
        L57:
            r4.clearReportedVideoSize()
            r4.clearRenderedFirstFrame()
            return
        L5e:
            if (r5 == 0) goto L6a
            android.view.Surface r0 = r4.dummySurface
            if (r5 == r0) goto L6a
            r4.maybeRenotifyVideoSizeChanged()
            r4.maybeRenotifyRenderedFirstFrame()
        L6a:
            return
    }

    private boolean shouldUseDummySurface(com.google.android.exoplayer2.mediacodec.MediaCodecInfo r3) {
            r2 = this;
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r1 = 23
            if (r0 < r1) goto L20
            boolean r0 = r2.tunneling
            if (r0 != 0) goto L20
            java.lang.String r0 = r3.name
            boolean r0 = r2.codecNeedsSetOutputSurfaceWorkaround(r0)
            if (r0 != 0) goto L20
            boolean r3 = r3.secure
            if (r3 == 0) goto L1e
            android.content.Context r2 = r2.context
            boolean r2 = com.google.android.exoplayer2.video.DummySurface.isSecureSupported(r2)
            if (r2 == 0) goto L20
        L1e:
            r2 = 1
            return r2
        L20:
            r2 = 0
            return r2
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public int canKeepCodec(android.media.MediaCodec r3, com.google.android.exoplayer2.mediacodec.MediaCodecInfo r4, com.google.android.exoplayer2.Format r5, com.google.android.exoplayer2.Format r6) {
            r2 = this;
            r3 = 1
            boolean r3 = r4.isSeamlessAdaptationSupported(r5, r6, r3)
            if (r3 == 0) goto L29
            int r3 = r6.width
            com.google.android.exoplayer2.video.MediaCodecVideoRenderer$CodecMaxValues r0 = r2.codecMaxValues
            int r1 = r0.width
            if (r3 > r1) goto L29
            int r3 = r6.height
            int r0 = r0.height
            if (r3 > r0) goto L29
            int r3 = getMaxInputSize(r4, r6)
            com.google.android.exoplayer2.video.MediaCodecVideoRenderer$CodecMaxValues r2 = r2.codecMaxValues
            int r2 = r2.inputSize
            if (r3 > r2) goto L29
            boolean r2 = r5.initializationDataEquals(r6)
            if (r2 == 0) goto L27
            r2 = 3
            return r2
        L27:
            r2 = 2
            return r2
        L29:
            r2 = 0
            return r2
    }

    public boolean codecNeedsSetOutputSurfaceWorkaround(java.lang.String r7) {
            r6 = this;
            java.lang.String r6 = "OMX.google"
            boolean r6 = r7.startsWith(r6)
            r7 = 0
            if (r6 == 0) goto La
            return r7
        La:
            java.lang.Class<com.google.android.exoplayer2.video.MediaCodecVideoRenderer> r6 = com.google.android.exoplayer2.video.MediaCodecVideoRenderer.class
            monitor-enter(r6)
            boolean r0 = com.google.android.exoplayer2.video.MediaCodecVideoRenderer.evaluatedDeviceNeedsSetOutputSurfaceWorkaround     // Catch: java.lang.Throwable -> L20
            if (r0 != 0) goto L65f
            java.lang.String r0 = "dangal"
            java.lang.String r1 = com.google.android.exoplayer2.util.Util.DEVICE     // Catch: java.lang.Throwable -> L20
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Throwable -> L20
            r2 = 1
            if (r0 == 0) goto L23
            com.google.android.exoplayer2.video.MediaCodecVideoRenderer.deviceNeedsSetOutputSurfaceWorkaround = r2     // Catch: java.lang.Throwable -> L20
            goto L65d
        L20:
            r7 = move-exception
            goto L663
        L23:
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT     // Catch: java.lang.Throwable -> L20
            r3 = 27
            if (r0 > r3) goto L35
            java.lang.String r4 = "HWEML"
            boolean r4 = r4.equals(r1)     // Catch: java.lang.Throwable -> L20
            if (r4 == 0) goto L35
            com.google.android.exoplayer2.video.MediaCodecVideoRenderer.deviceNeedsSetOutputSurfaceWorkaround = r2     // Catch: java.lang.Throwable -> L20
            goto L65d
        L35:
            if (r0 < r3) goto L39
            goto L65d
        L39:
            int r0 = r1.hashCode()     // Catch: java.lang.Throwable -> L20
            r4 = -1
            r5 = 2
            switch(r0) {
                case -2144781245: goto L60e;
                case -2144781185: goto L603;
                case -2144781160: goto L5f8;
                case -2097309513: goto L5ed;
                case -2022874474: goto L5e2;
                case -1978993182: goto L5d7;
                case -1978990237: goto L5cc;
                case -1936688988: goto L5c1;
                case -1936688066: goto L5b6;
                case -1936688065: goto L5aa;
                case -1931988508: goto L59e;
                case -1696512866: goto L592;
                case -1680025915: goto L586;
                case -1615810839: goto L57a;
                case -1554255044: goto L56e;
                case -1481772737: goto L562;
                case -1481772730: goto L556;
                case -1481772729: goto L54a;
                case -1320080169: goto L53e;
                case -1217592143: goto L532;
                case -1180384755: goto L526;
                case -1139198265: goto L51a;
                case -1052835013: goto L50e;
                case -993250464: goto L503;
                case -993250458: goto L4f8;
                case -965403638: goto L4ec;
                case -958336948: goto L4e0;
                case -879245230: goto L4d4;
                case -842500323: goto L4c8;
                case -821392978: goto L4bd;
                case -797483286: goto L4b1;
                case -794946968: goto L4a5;
                case -788334647: goto L499;
                case -782144577: goto L48d;
                case -575125681: goto L481;
                case -521118391: goto L475;
                case -430914369: goto L469;
                case -290434366: goto L45d;
                case -282781963: goto L451;
                case -277133239: goto L445;
                case -173639913: goto L439;
                case -56598463: goto L42d;
                case 2126: goto L421;
                case 2564: goto L415;
                case 2715: goto L409;
                case 2719: goto L3fd;
                case 3483: goto L3f1;
                case 73405: goto L3e5;
                case 75739: goto L3d9;
                case 76779: goto L3cd;
                case 78669: goto L3c1;
                case 79305: goto L3b5;
                case 80618: goto L3a9;
                case 88274: goto L39d;
                case 98846: goto L391;
                case 98848: goto L385;
                case 99329: goto L379;
                case 101481: goto L36d;
                case 1513190: goto L362;
                case 1514184: goto L357;
                case 1514185: goto L34c;
                case 2436959: goto L340;
                case 2463773: goto L334;
                case 2464648: goto L328;
                case 2689555: goto L31c;
                case 3154429: goto L310;
                case 3284551: goto L304;
                case 3351335: goto L2f8;
                case 3386211: goto L2ec;
                case 41325051: goto L2e0;
                case 55178625: goto L2d4;
                case 61542055: goto L2c9;
                case 65355429: goto L2bd;
                case 66214468: goto L2b1;
                case 66214470: goto L2a5;
                case 66214473: goto L299;
                case 66215429: goto L28d;
                case 66215431: goto L281;
                case 66215433: goto L275;
                case 66216390: goto L269;
                case 76402249: goto L25d;
                case 76404105: goto L251;
                case 76404911: goto L245;
                case 80963634: goto L239;
                case 82882791: goto L22d;
                case 98715550: goto L221;
                case 101370885: goto L215;
                case 102844228: goto L209;
                case 165221241: goto L1fe;
                case 182191441: goto L1f2;
                case 245388979: goto L1e6;
                case 287431619: goto L1da;
                case 307593612: goto L1ce;
                case 308517133: goto L1c2;
                case 316215098: goto L1b6;
                case 316215116: goto L1aa;
                case 316246811: goto L19e;
                case 316246818: goto L192;
                case 407160593: goto L186;
                case 507412548: goto L17a;
                case 793982701: goto L16e;
                case 794038622: goto L162;
                case 794040393: goto L156;
                case 835649806: goto L14a;
                case 917340916: goto L13e;
                case 958008161: goto L132;
                case 1060579533: goto L126;
                case 1150207623: goto L11a;
                case 1176899427: goto L10e;
                case 1280332038: goto L102;
                case 1306947716: goto Lf6;
                case 1349174697: goto Lea;
                case 1522194893: goto Lde;
                case 1691543273: goto Ld2;
                case 1709443163: goto Lc6;
                case 1865889110: goto Lba;
                case 1906253259: goto Lae;
                case 1977196784: goto La2;
                case 2006372676: goto L96;
                case 2029784656: goto L8a;
                case 2030379515: goto L7e;
                case 2033393791: goto L72;
                case 2047190025: goto L68;
                case 2047252157: goto L5c;
                case 2048319463: goto L50;
                case 2048855701: goto L44;
                default: goto L42;
            }     // Catch: java.lang.Throwable -> L20
        L42:
            goto L619
        L44:
            java.lang.String r0 = "HWWAS-H"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 55
            goto L61a
        L50:
            java.lang.String r0 = "HWVNS-H"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 54
            goto L61a
        L5c:
            java.lang.String r0 = "ELUGA_Prim"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 28
            goto L61a
        L68:
            java.lang.String r0 = "ELUGA_Note"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            goto L61a
        L72:
            java.lang.String r0 = "ASUS_X00AD_2"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 12
            goto L61a
        L7e:
            java.lang.String r0 = "HWCAM-H"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 53
            goto L61a
        L8a:
            java.lang.String r0 = "HWBLN-H"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 52
            goto L61a
        L96:
            java.lang.String r0 = "BRAVIA_ATV3_4K"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 16
            goto L61a
        La2:
            java.lang.String r0 = "Infinix-X572"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 58
            goto L61a
        Lae:
            java.lang.String r0 = "PB2-670M"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 87
            goto L61a
        Lba:
            java.lang.String r0 = "santoni"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 103(0x67, float:1.44E-43)
            goto L61a
        Lc6:
            java.lang.String r0 = "iball8735_9806"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 57
            goto L61a
        Ld2:
            java.lang.String r0 = "CPH1609"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 20
            goto L61a
        Lde:
            java.lang.String r0 = "woods_f"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 119(0x77, float:1.67E-43)
            goto L61a
        Lea:
            java.lang.String r0 = "htc_e56ml_dtul"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 50
            goto L61a
        Lf6:
            java.lang.String r0 = "EverStar_S"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 30
            goto L61a
        L102:
            java.lang.String r0 = "hwALE-H"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 51
            goto L61a
        L10e:
            java.lang.String r0 = "itel_S41"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 60
            goto L61a
        L11a:
            java.lang.String r0 = "LS-5017"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 67
            goto L61a
        L126:
            java.lang.String r0 = "panell_d"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 83
            goto L61a
        L132:
            java.lang.String r0 = "j2xlteins"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 61
            goto L61a
        L13e:
            java.lang.String r0 = "A7000plus"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 8
            goto L61a
        L14a:
            java.lang.String r0 = "manning"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 69
            goto L61a
        L156:
            java.lang.String r0 = "GIONEE_WBL7519"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 48
            goto L61a
        L162:
            java.lang.String r0 = "GIONEE_WBL7365"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 47
            goto L61a
        L16e:
            java.lang.String r0 = "GIONEE_WBL5708"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 46
            goto L61a
        L17a:
            java.lang.String r0 = "QM16XE_U"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 101(0x65, float:1.42E-43)
            goto L61a
        L186:
            java.lang.String r0 = "Pixi5-10_4G"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 93
            goto L61a
        L192:
            java.lang.String r0 = "TB3-850M"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 111(0x6f, float:1.56E-43)
            goto L61a
        L19e:
            java.lang.String r0 = "TB3-850F"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 110(0x6e, float:1.54E-43)
            goto L61a
        L1aa:
            java.lang.String r0 = "TB3-730X"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 109(0x6d, float:1.53E-43)
            goto L61a
        L1b6:
            java.lang.String r0 = "TB3-730F"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 108(0x6c, float:1.51E-43)
            goto L61a
        L1c2:
            java.lang.String r0 = "A7020a48"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 10
            goto L61a
        L1ce:
            java.lang.String r0 = "A7010a48"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 9
            goto L61a
        L1da:
            java.lang.String r0 = "griffin"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 49
            goto L61a
        L1e6:
            java.lang.String r0 = "marino_f"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 70
            goto L61a
        L1f2:
            java.lang.String r0 = "CPY83_I00"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 21
            goto L61a
        L1fe:
            java.lang.String r0 = "A2016a40"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 6
            goto L61a
        L209:
            java.lang.String r0 = "le_x6"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 66
            goto L61a
        L215:
            java.lang.String r0 = "l5460"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 65
            goto L61a
        L221:
            java.lang.String r0 = "i9031"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 56
            goto L61a
        L22d:
            java.lang.String r0 = "X3_HK"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 121(0x79, float:1.7E-43)
            goto L61a
        L239:
            java.lang.String r0 = "V23GB"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 114(0x72, float:1.6E-43)
            goto L61a
        L245:
            java.lang.String r0 = "Q4310"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 99
            goto L61a
        L251:
            java.lang.String r0 = "Q4260"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 97
            goto L61a
        L25d:
            java.lang.String r0 = "PRO7S"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 95
            goto L61a
        L269:
            java.lang.String r0 = "F3311"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 37
            goto L61a
        L275:
            java.lang.String r0 = "F3215"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 36
            goto L61a
        L281:
            java.lang.String r0 = "F3213"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 35
            goto L61a
        L28d:
            java.lang.String r0 = "F3211"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 34
            goto L61a
        L299:
            java.lang.String r0 = "F3116"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 33
            goto L61a
        L2a5:
            java.lang.String r0 = "F3113"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 32
            goto L61a
        L2b1:
            java.lang.String r0 = "F3111"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 31
            goto L61a
        L2bd:
            java.lang.String r0 = "E5643"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 25
            goto L61a
        L2c9:
            java.lang.String r0 = "A1601"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 5
            goto L61a
        L2d4:
            java.lang.String r0 = "Aura_Note_2"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 13
            goto L61a
        L2e0:
            java.lang.String r0 = "MEIZU_M5"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 71
            goto L61a
        L2ec:
            java.lang.String r0 = "p212"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 80
            goto L61a
        L2f8:
            java.lang.String r0 = "mido"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 73
            goto L61a
        L304:
            java.lang.String r0 = "kate"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 64
            goto L61a
        L310:
            java.lang.String r0 = "fugu"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 39
            goto L61a
        L31c:
            java.lang.String r0 = "XE2X"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 122(0x7a, float:1.71E-43)
            goto L61a
        L328:
            java.lang.String r0 = "Q427"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 98
            goto L61a
        L334:
            java.lang.String r0 = "Q350"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 96
            goto L61a
        L340:
            java.lang.String r0 = "P681"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 81
            goto L61a
        L34c:
            java.lang.String r0 = "1714"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = r5
            goto L61a
        L357:
            java.lang.String r0 = "1713"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = r2
            goto L61a
        L362:
            java.lang.String r0 = "1601"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = r7
            goto L61a
        L36d:
            java.lang.String r0 = "flo"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 38
            goto L61a
        L379:
            java.lang.String r0 = "deb"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 24
            goto L61a
        L385:
            java.lang.String r0 = "cv3"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 23
            goto L61a
        L391:
            java.lang.String r0 = "cv1"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 22
            goto L61a
        L39d:
            java.lang.String r0 = "Z80"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 125(0x7d, float:1.75E-43)
            goto L61a
        L3a9:
            java.lang.String r0 = "QX1"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 102(0x66, float:1.43E-43)
            goto L61a
        L3b5:
            java.lang.String r0 = "PLE"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 94
            goto L61a
        L3c1:
            java.lang.String r0 = "P85"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 82
            goto L61a
        L3cd:
            java.lang.String r0 = "MX6"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 74
            goto L61a
        L3d9:
            java.lang.String r0 = "M5c"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 68
            goto L61a
        L3e5:
            java.lang.String r0 = "JGZ"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 62
            goto L61a
        L3f1:
            java.lang.String r0 = "mh"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 72
            goto L61a
        L3fd:
            java.lang.String r0 = "V5"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 115(0x73, float:1.61E-43)
            goto L61a
        L409:
            java.lang.String r0 = "V1"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 113(0x71, float:1.58E-43)
            goto L61a
        L415:
            java.lang.String r0 = "Q5"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 100
            goto L61a
        L421:
            java.lang.String r0 = "C1"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 17
            goto L61a
        L42d:
            java.lang.String r0 = "woods_fn"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 120(0x78, float:1.68E-43)
            goto L61a
        L439:
            java.lang.String r0 = "ELUGA_A3_Pro"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 26
            goto L61a
        L445:
            java.lang.String r0 = "Z12_PRO"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 124(0x7c, float:1.74E-43)
            goto L61a
        L451:
            java.lang.String r0 = "BLACK-1X"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 14
            goto L61a
        L45d:
            java.lang.String r0 = "taido_row"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 107(0x6b, float:1.5E-43)
            goto L61a
        L469:
            java.lang.String r0 = "Pixi4-7_3G"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 92
            goto L61a
        L475:
            java.lang.String r0 = "GIONEE_GBL7360"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 42
            goto L61a
        L481:
            java.lang.String r0 = "GiONEE_CBL7513"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 40
            goto L61a
        L48d:
            java.lang.String r0 = "OnePlus5T"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 79
            goto L61a
        L499:
            java.lang.String r0 = "whyred"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 118(0x76, float:1.65E-43)
            goto L61a
        L4a5:
            java.lang.String r0 = "watson"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 117(0x75, float:1.64E-43)
            goto L61a
        L4b1:
            java.lang.String r0 = "SVP-DTV15"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 105(0x69, float:1.47E-43)
            goto L61a
        L4bd:
            java.lang.String r0 = "A7000-a"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 7
            goto L61a
        L4c8:
            java.lang.String r0 = "nicklaus_f"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 76
            goto L61a
        L4d4:
            java.lang.String r0 = "tcl_eu"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 112(0x70, float:1.57E-43)
            goto L61a
        L4e0:
            java.lang.String r0 = "ELUGA_Ray_X"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 29
            goto L61a
        L4ec:
            java.lang.String r0 = "s905x018"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 106(0x6a, float:1.49E-43)
            goto L61a
        L4f8:
            java.lang.String r0 = "A10-70L"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 4
            goto L61a
        L503:
            java.lang.String r0 = "A10-70F"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 3
            goto L61a
        L50e:
            java.lang.String r0 = "namath"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 75
            goto L61a
        L51a:
            java.lang.String r0 = "Slate_Pro"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 104(0x68, float:1.46E-43)
            goto L61a
        L526:
            java.lang.String r0 = "iris60"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 59
            goto L61a
        L532:
            java.lang.String r0 = "BRAVIA_ATV2"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 15
            goto L61a
        L53e:
            java.lang.String r0 = "GiONEE_GBL7319"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 41
            goto L61a
        L54a:
            java.lang.String r0 = "panell_dt"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 86
            goto L61a
        L556:
            java.lang.String r0 = "panell_ds"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 85
            goto L61a
        L562:
            java.lang.String r0 = "panell_dl"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 84
            goto L61a
        L56e:
            java.lang.String r0 = "vernee_M5"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 116(0x74, float:1.63E-43)
            goto L61a
        L57a:
            java.lang.String r0 = "Phantom6"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 91
            goto L61a
        L586:
            java.lang.String r0 = "ComioS1"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 18
            goto L61a
        L592:
            java.lang.String r0 = "XT1663"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 123(0x7b, float:1.72E-43)
            goto L61a
        L59e:
            java.lang.String r0 = "AquaPowerM"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 11
            goto L61a
        L5aa:
            java.lang.String r0 = "PGN611"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 90
            goto L61a
        L5b6:
            java.lang.String r0 = "PGN610"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 89
            goto L61a
        L5c1:
            java.lang.String r0 = "PGN528"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 88
            goto L61a
        L5cc:
            java.lang.String r0 = "NX573J"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 78
            goto L61a
        L5d7:
            java.lang.String r0 = "NX541J"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 77
            goto L61a
        L5e2:
            java.lang.String r0 = "CP8676_I02"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 19
            goto L61a
        L5ed:
            java.lang.String r0 = "K50a40"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 63
            goto L61a
        L5f8:
            java.lang.String r0 = "GIONEE_SWW1631"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 45
            goto L61a
        L603:
            java.lang.String r0 = "GIONEE_SWW1627"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 44
            goto L61a
        L60e:
            java.lang.String r0 = "GIONEE_SWW1609"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L619
            r3 = 43
            goto L61a
        L619:
            r3 = r4
        L61a:
            switch(r3) {
                case 0: goto L61e;
                case 1: goto L61e;
                case 2: goto L61e;
                case 3: goto L61e;
                case 4: goto L61e;
                case 5: goto L61e;
                case 6: goto L61e;
                case 7: goto L61e;
                case 8: goto L61e;
                case 9: goto L61e;
                case 10: goto L61e;
                case 11: goto L61e;
                case 12: goto L61e;
                case 13: goto L61e;
                case 14: goto L61e;
                case 15: goto L61e;
                case 16: goto L61e;
                case 17: goto L61e;
                case 18: goto L61e;
                case 19: goto L61e;
                case 20: goto L61e;
                case 21: goto L61e;
                case 22: goto L61e;
                case 23: goto L61e;
                case 24: goto L61e;
                case 25: goto L61e;
                case 26: goto L61e;
                case 27: goto L61e;
                case 28: goto L61e;
                case 29: goto L61e;
                case 30: goto L61e;
                case 31: goto L61e;
                case 32: goto L61e;
                case 33: goto L61e;
                case 34: goto L61e;
                case 35: goto L61e;
                case 36: goto L61e;
                case 37: goto L61e;
                case 38: goto L61e;
                case 39: goto L61e;
                case 40: goto L61e;
                case 41: goto L61e;
                case 42: goto L61e;
                case 43: goto L61e;
                case 44: goto L61e;
                case 45: goto L61e;
                case 46: goto L61e;
                case 47: goto L61e;
                case 48: goto L61e;
                case 49: goto L61e;
                case 50: goto L61e;
                case 51: goto L61e;
                case 52: goto L61e;
                case 53: goto L61e;
                case 54: goto L61e;
                case 55: goto L61e;
                case 56: goto L61e;
                case 57: goto L61e;
                case 58: goto L61e;
                case 59: goto L61e;
                case 60: goto L61e;
                case 61: goto L61e;
                case 62: goto L61e;
                case 63: goto L61e;
                case 64: goto L61e;
                case 65: goto L61e;
                case 66: goto L61e;
                case 67: goto L61e;
                case 68: goto L61e;
                case 69: goto L61e;
                case 70: goto L61e;
                case 71: goto L61e;
                case 72: goto L61e;
                case 73: goto L61e;
                case 74: goto L61e;
                case 75: goto L61e;
                case 76: goto L61e;
                case 77: goto L61e;
                case 78: goto L61e;
                case 79: goto L61e;
                case 80: goto L61e;
                case 81: goto L61e;
                case 82: goto L61e;
                case 83: goto L61e;
                case 84: goto L61e;
                case 85: goto L61e;
                case 86: goto L61e;
                case 87: goto L61e;
                case 88: goto L61e;
                case 89: goto L61e;
                case 90: goto L61e;
                case 91: goto L61e;
                case 92: goto L61e;
                case 93: goto L61e;
                case 94: goto L61e;
                case 95: goto L61e;
                case 96: goto L61e;
                case 97: goto L61e;
                case 98: goto L61e;
                case 99: goto L61e;
                case 100: goto L61e;
                case 101: goto L61e;
                case 102: goto L61e;
                case 103: goto L61e;
                case 104: goto L61e;
                case 105: goto L61e;
                case 106: goto L61e;
                case 107: goto L61e;
                case 108: goto L61e;
                case 109: goto L61e;
                case 110: goto L61e;
                case 111: goto L61e;
                case 112: goto L61e;
                case 113: goto L61e;
                case 114: goto L61e;
                case 115: goto L61e;
                case 116: goto L61e;
                case 117: goto L61e;
                case 118: goto L61e;
                case 119: goto L61e;
                case 120: goto L61e;
                case 121: goto L61e;
                case 122: goto L61e;
                case 123: goto L61e;
                case 124: goto L61e;
                case 125: goto L61e;
                default: goto L61d;
            }     // Catch: java.lang.Throwable -> L20
        L61d:
            goto L620
        L61e:
            com.google.android.exoplayer2.video.MediaCodecVideoRenderer.deviceNeedsSetOutputSurfaceWorkaround = r2     // Catch: java.lang.Throwable -> L20
        L620:
            java.lang.String r0 = com.google.android.exoplayer2.util.Util.MODEL     // Catch: java.lang.Throwable -> L20
            int r1 = r0.hashCode()     // Catch: java.lang.Throwable -> L20
            r3 = -594534941(0xffffffffdc901de3, float:-3.2452206E17)
            if (r1 == r3) goto L649
            r3 = 2006354(0x1e9d52, float:2.811501E-39)
            if (r1 == r3) goto L640
            r7 = 2006367(0x1e9d5f, float:2.811519E-39)
            if (r1 == r7) goto L636
            goto L653
        L636:
            java.lang.String r7 = "AFTN"
            boolean r7 = r0.equals(r7)     // Catch: java.lang.Throwable -> L20
            if (r7 == 0) goto L653
            r7 = r2
            goto L654
        L640:
            java.lang.String r1 = "AFTA"
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L653
            goto L654
        L649:
            java.lang.String r7 = "JSN-L21"
            boolean r7 = r0.equals(r7)     // Catch: java.lang.Throwable -> L20
            if (r7 == 0) goto L653
            r7 = r5
            goto L654
        L653:
            r7 = r4
        L654:
            if (r7 == 0) goto L65b
            if (r7 == r2) goto L65b
            if (r7 == r5) goto L65b
            goto L65d
        L65b:
            com.google.android.exoplayer2.video.MediaCodecVideoRenderer.deviceNeedsSetOutputSurfaceWorkaround = r2     // Catch: java.lang.Throwable -> L20
        L65d:
            com.google.android.exoplayer2.video.MediaCodecVideoRenderer.evaluatedDeviceNeedsSetOutputSurfaceWorkaround = r2     // Catch: java.lang.Throwable -> L20
        L65f:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L20
            boolean r6 = com.google.android.exoplayer2.video.MediaCodecVideoRenderer.deviceNeedsSetOutputSurfaceWorkaround
            return r6
        L663:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L20
            throw r7
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public void configureCodec(com.google.android.exoplayer2.mediacodec.MediaCodecInfo r8, android.media.MediaCodec r9, com.google.android.exoplayer2.Format r10, android.media.MediaCrypto r11, float r12) {
            r7 = this;
            java.lang.String r2 = r8.codecMimeType
            com.google.android.exoplayer2.Format[] r0 = r7.getStreamFormats()
            com.google.android.exoplayer2.video.MediaCodecVideoRenderer$CodecMaxValues r3 = r7.getCodecMaxValues(r8, r10, r0)
            r7.codecMaxValues = r3
            boolean r5 = r7.deviceNeedsNoPostProcessWorkaround
            int r6 = r7.tunnelingAudioSessionId
            r0 = r7
            r1 = r10
            r4 = r12
            android.media.MediaFormat r7 = r0.getMediaFormat(r1, r2, r3, r4, r5, r6)
            android.view.Surface r10 = r0.surface
            if (r10 != 0) goto L34
            boolean r10 = r0.shouldUseDummySurface(r8)
            com.google.android.exoplayer2.util.Assertions.checkState(r10)
            android.view.Surface r10 = r0.dummySurface
            if (r10 != 0) goto L30
            android.content.Context r10 = r0.context
            boolean r8 = r8.secure
            com.google.android.exoplayer2.video.DummySurface r8 = com.google.android.exoplayer2.video.DummySurface.newInstanceV17(r10, r8)
            r0.dummySurface = r8
        L30:
            android.view.Surface r8 = r0.dummySurface
            r0.surface = r8
        L34:
            android.view.Surface r8 = r0.surface
            r10 = 0
            r9.configure(r7, r8, r11, r10)
            int r7 = com.google.android.exoplayer2.util.Util.SDK_INT
            r8 = 23
            if (r7 < r8) goto L4b
            boolean r7 = r0.tunneling
            if (r7 == 0) goto L4b
            com.google.android.exoplayer2.video.MediaCodecVideoRenderer$OnFrameRenderedListenerV23 r7 = new com.google.android.exoplayer2.video.MediaCodecVideoRenderer$OnFrameRenderedListenerV23
            r7.<init>(r0, r9)
            r0.tunnelingOnFrameRenderedListener = r7
        L4b:
            return
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public com.google.android.exoplayer2.mediacodec.MediaCodecRenderer.DecoderException createDecoderException(java.lang.Throwable r2, com.google.android.exoplayer2.mediacodec.MediaCodecInfo r3) {
            r1 = this;
            com.google.android.exoplayer2.video.MediaCodecVideoRenderer$VideoDecoderException r0 = new com.google.android.exoplayer2.video.MediaCodecVideoRenderer$VideoDecoderException
            android.view.Surface r1 = r1.surface
            r0.<init>(r2, r3, r1)
            return r0
    }

    public void dropOutputBuffer(android.media.MediaCodec r1, int r2, long r3) {
            r0 = this;
            java.lang.String r3 = "dropVideoBuffer"
            com.google.android.exoplayer2.util.TraceUtil.beginSection(r3)
            r3 = 0
            r1.releaseOutputBuffer(r2, r3)
            com.google.android.exoplayer2.util.TraceUtil.endSection()
            r1 = 1
            r0.updateDroppedBufferCounters(r1)
            return
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public boolean flushOrReleaseCodec() {
            r2 = this;
            java.lang.String r0 = "MediaCodecVideoRenderer"
            java.lang.String r1 = "flushOrReleaseCodec()"
            com.google.android.exoplayer2.util.Log.d(r0, r1)
            r0 = 0
            boolean r1 = super.flushOrReleaseCodec()     // Catch: java.lang.Throwable -> Lf
            r2.buffersInCodecCount = r0
            return r1
        Lf:
            r1 = move-exception
            r2.buffersInCodecCount = r0
            throw r1
    }

    public com.google.android.exoplayer2.video.MediaCodecVideoRenderer.CodecMaxValues getCodecMaxValues(com.google.android.exoplayer2.mediacodec.MediaCodecInfo r12, com.google.android.exoplayer2.Format r13, com.google.android.exoplayer2.Format[] r14) {
            r11 = this;
            int r11 = r13.width
            int r0 = r13.height
            int r1 = getMaxInputSize(r12, r13)
            int r2 = r14.length
            r3 = -1
            r4 = 1
            if (r2 != r4) goto L2a
            if (r1 == r3) goto L24
            java.lang.String r14 = r13.sampleMimeType
            int r2 = r13.width
            int r13 = r13.height
            int r12 = getCodecMaxInputSize(r12, r14, r2, r13)
            if (r12 == r3) goto L24
            float r13 = (float) r1
            r14 = 1069547520(0x3fc00000, float:1.5)
            float r13 = r13 * r14
            int r13 = (int) r13
            int r1 = java.lang.Math.min(r13, r12)
        L24:
            com.google.android.exoplayer2.video.MediaCodecVideoRenderer$CodecMaxValues r12 = new com.google.android.exoplayer2.video.MediaCodecVideoRenderer$CodecMaxValues
            r12.<init>(r11, r0, r1)
            return r12
        L2a:
            int r2 = r14.length
            r5 = 0
            r6 = r5
            r7 = r6
        L2e:
            if (r6 >= r2) goto L5a
            r8 = r14[r6]
            boolean r9 = r12.isSeamlessAdaptationSupported(r13, r8, r5)
            if (r9 == 0) goto L57
            int r9 = r8.width
            if (r9 == r3) goto L43
            int r10 = r8.height
            if (r10 != r3) goto L41
            goto L43
        L41:
            r10 = r5
            goto L44
        L43:
            r10 = r4
        L44:
            r7 = r7 | r10
            int r11 = java.lang.Math.max(r11, r9)
            int r9 = r8.height
            int r0 = java.lang.Math.max(r0, r9)
            int r8 = getMaxInputSize(r12, r8)
            int r1 = java.lang.Math.max(r1, r8)
        L57:
            int r6 = r6 + 1
            goto L2e
        L5a:
            if (r7 == 0) goto Laa
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r2 = "Resolutions unknown. Codec max resolution: "
            r14.<init>(r2)
            r14.append(r11)
            java.lang.String r2 = "x"
            r14.append(r2)
            r14.append(r0)
            java.lang.String r14 = r14.toString()
            java.lang.String r3 = "MediaCodecVideoRenderer"
            com.google.android.exoplayer2.util.Log.w(r3, r14)
            android.graphics.Point r14 = getCodecMaxSize(r12, r13)
            if (r14 == 0) goto Laa
            int r4 = r14.x
            int r11 = java.lang.Math.max(r11, r4)
            int r14 = r14.y
            int r0 = java.lang.Math.max(r0, r14)
            java.lang.String r13 = r13.sampleMimeType
            int r12 = getCodecMaxInputSize(r12, r13, r11, r0)
            int r1 = java.lang.Math.max(r1, r12)
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r13 = "Codec max resolution adjusted to: "
            r12.<init>(r13)
            r12.append(r11)
            r12.append(r2)
            r12.append(r0)
            java.lang.String r12 = r12.toString()
            com.google.android.exoplayer2.util.Log.w(r3, r12)
        Laa:
            com.google.android.exoplayer2.video.MediaCodecVideoRenderer$CodecMaxValues r12 = new com.google.android.exoplayer2.video.MediaCodecVideoRenderer$CodecMaxValues
            r12.<init>(r11, r0, r1)
            return r12
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public boolean getCodecNeedsEosPropagation() {
            r1 = this;
            boolean r1 = r1.tunneling
            if (r1 == 0) goto Lc
            int r1 = com.google.android.exoplayer2.util.Util.SDK_INT
            r0 = 23
            if (r1 >= r0) goto Lc
            r1 = 1
            return r1
        Lc:
            r1 = 0
            return r1
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public float getCodecOperatingRateV23(float r5, com.google.android.exoplayer2.Format r6, com.google.android.exoplayer2.Format[] r7) {
            r4 = this;
            int r4 = r7.length
            r6 = -1082130432(0xffffffffbf800000, float:-1.0)
            r0 = 0
            r1 = r6
        L5:
            if (r0 >= r4) goto L16
            r2 = r7[r0]
            float r2 = r2.frameRate
            int r3 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r3 == 0) goto L13
            float r1 = java.lang.Math.max(r1, r2)
        L13:
            int r0 = r0 + 1
            goto L5
        L16:
            int r4 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r4 != 0) goto L1b
            return r6
        L1b:
            float r1 = r1 * r5
            return r1
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public java.util.List<com.google.android.exoplayer2.mediacodec.MediaCodecInfo> getDecoderInfos(com.google.android.exoplayer2.mediacodec.MediaCodecSelector r1, com.google.android.exoplayer2.Format r2, boolean r3) throws com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException {
            r0 = this;
            boolean r0 = r0.tunneling
            java.util.List r0 = getDecoderInfos(r1, r2, r3, r0)
            return r0
    }

    @android.annotation.SuppressLint({"InlinedApi"})
    public android.media.MediaFormat getMediaFormat(com.google.android.exoplayer2.Format r2, java.lang.String r3, com.google.android.exoplayer2.video.MediaCodecVideoRenderer.CodecMaxValues r4, float r5, boolean r6, int r7) {
            r1 = this;
            android.media.MediaFormat r1 = new android.media.MediaFormat
            r1.<init>()
            java.lang.String r0 = "mime"
            r1.setString(r0, r3)
            int r3 = r2.width
            java.lang.String r0 = "width"
            r1.setInteger(r0, r3)
            java.lang.String r3 = "height"
            int r0 = r2.height
            r1.setInteger(r3, r0)
            java.util.List<byte[]> r3 = r2.initializationData
            com.google.android.exoplayer2.mediacodec.MediaFormatUtil.setCsdBuffers(r1, r3)
            java.lang.String r3 = "frame-rate"
            float r0 = r2.frameRate
            com.google.android.exoplayer2.mediacodec.MediaFormatUtil.maybeSetFloat(r1, r3, r0)
            java.lang.String r3 = "rotation-degrees"
            int r0 = r2.rotationDegrees
            com.google.android.exoplayer2.mediacodec.MediaFormatUtil.maybeSetInteger(r1, r3, r0)
            com.google.android.exoplayer2.video.ColorInfo r3 = r2.colorInfo
            com.google.android.exoplayer2.mediacodec.MediaFormatUtil.maybeSetColorInfo(r1, r3)
            java.lang.String r3 = "video/dolby-vision"
            java.lang.String r0 = r2.sampleMimeType
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L4d
            android.util.Pair r2 = com.google.android.exoplayer2.mediacodec.MediaCodecUtil.getCodecProfileAndLevel(r2)
            if (r2 == 0) goto L4d
            java.lang.Object r2 = r2.first
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            java.lang.String r3 = "profile"
            com.google.android.exoplayer2.mediacodec.MediaFormatUtil.maybeSetInteger(r1, r3, r2)
        L4d:
            int r2 = r4.width
            java.lang.String r3 = "max-width"
            r1.setInteger(r3, r2)
            java.lang.String r2 = "max-height"
            int r3 = r4.height
            r1.setInteger(r2, r3)
            java.lang.String r2 = "max-input-size"
            int r3 = r4.inputSize
            com.google.android.exoplayer2.mediacodec.MediaFormatUtil.maybeSetInteger(r1, r2, r3)
            int r2 = com.google.android.exoplayer2.util.Util.SDK_INT
            r3 = 23
            r4 = 0
            if (r2 < r3) goto L79
            java.lang.String r2 = "priority"
            r1.setInteger(r2, r4)
            r2 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r2 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r2 == 0) goto L79
            java.lang.String r2 = "operating-rate"
            r1.setFloat(r2, r5)
        L79:
            if (r6 == 0) goto L86
            java.lang.String r2 = "no-post-process"
            r3 = 1
            r1.setInteger(r2, r3)
            java.lang.String r2 = "auto-frc"
            r1.setInteger(r2, r4)
        L86:
            if (r7 == 0) goto L8b
            configureTunnelingV21(r1, r7)
        L8b:
            return r1
    }

    public long getOutputStreamOffsetUs() {
            r2 = this;
            long r0 = r2.outputStreamOffsetUs
            return r0
    }

    public android.view.Surface getSurface() {
            r0 = this;
            android.view.Surface r0 = r0.surface
            return r0
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public void handleInputBufferSupplementalData(com.google.android.exoplayer2.decoder.DecoderInputBuffer r8) throws com.google.android.exoplayer2.ExoPlaybackException {
            r7 = this;
            boolean r0 = r7.codecHandlesHdr10PlusOutOfBandMetadata
            if (r0 != 0) goto L5
            goto L4f
        L5:
            java.nio.ByteBuffer r8 = r8.supplementalData
            java.lang.Object r8 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r8)
            java.nio.ByteBuffer r8 = (java.nio.ByteBuffer) r8
            int r0 = r8.remaining()
            r1 = 7
            if (r0 < r1) goto L4f
            byte r0 = r8.get()
            short r1 = r8.getShort()
            short r2 = r8.getShort()
            byte r3 = r8.get()
            byte r4 = r8.get()
            r5 = 0
            r8.position(r5)
            r6 = -75
            if (r0 != r6) goto L4f
            r0 = 60
            if (r1 != r0) goto L4f
            r0 = 1
            if (r2 != r0) goto L4f
            r0 = 4
            if (r3 != r0) goto L4f
            if (r4 != 0) goto L4f
            int r0 = r8.remaining()
            byte[] r0 = new byte[r0]
            r8.get(r0)
            r8.position(r5)
            android.media.MediaCodec r7 = r7.getCodec()
            setHdr10PlusInfoV29(r7, r0)
        L4f:
            return
    }

    @Override // com.google.android.exoplayer2.BaseRenderer, com.google.android.exoplayer2.PlayerMessage.Target
    public void handleMessage(int r2, java.lang.Object r3) throws com.google.android.exoplayer2.ExoPlaybackException {
            r1 = this;
            r0 = 1
            if (r2 != r0) goto L9
            android.view.Surface r3 = (android.view.Surface) r3
            r1.setSurface(r3)
            return
        L9:
            r0 = 4
            if (r2 != r0) goto L20
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r2 = r3.intValue()
            r1.scalingMode = r2
            android.media.MediaCodec r2 = r1.getCodec()
            if (r2 == 0) goto L1f
            int r1 = r1.scalingMode
            r2.setVideoScalingMode(r1)
        L1f:
            return
        L20:
            r0 = 6
            if (r2 != r0) goto L28
            com.google.android.exoplayer2.video.VideoFrameMetadataListener r3 = (com.google.android.exoplayer2.video.VideoFrameMetadataListener) r3
            r1.frameMetadataListener = r3
            return
        L28:
            super.handleMessage(r2, r3)
            return
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.Renderer
    public boolean isReady() {
            r9 = this;
            boolean r0 = super.isReady()
            r1 = 1
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r0 == 0) goto L25
            boolean r0 = r9.renderedFirstFrame
            if (r0 != 0) goto L22
            android.view.Surface r0 = r9.dummySurface
            if (r0 == 0) goto L18
            android.view.Surface r4 = r9.surface
            if (r4 == r0) goto L22
        L18:
            android.media.MediaCodec r0 = r9.getCodec()
            if (r0 == 0) goto L22
            boolean r0 = r9.tunneling
            if (r0 == 0) goto L25
        L22:
            r9.joiningDeadlineMs = r2
            return r1
        L25:
            long r4 = r9.joiningDeadlineMs
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            r4 = 0
            if (r0 != 0) goto L2d
            return r4
        L2d:
            long r5 = android.os.SystemClock.elapsedRealtime()
            long r7 = r9.joiningDeadlineMs
            int r0 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r0 >= 0) goto L38
            return r1
        L38:
            r9.joiningDeadlineMs = r2
            return r4
    }

    public boolean maybeDropBuffersToKeyframe(android.media.MediaCodec r1, int r2, long r3, long r5, boolean r7) throws com.google.android.exoplayer2.ExoPlaybackException {
            r0 = this;
            int r1 = r0.skipSource(r5)
            if (r1 != 0) goto L8
            r0 = 0
            return r0
        L8:
            com.google.android.exoplayer2.decoder.DecoderCounters r2 = r0.decoderCounters
            int r3 = r2.droppedToKeyframeCount
            r4 = 1
            int r3 = r3 + r4
            r2.droppedToKeyframeCount = r3
            int r3 = r0.buffersInCodecCount
            int r3 = r3 + r1
            if (r7 == 0) goto L1b
            int r1 = r2.skippedOutputBufferCount
            int r1 = r1 + r3
            r2.skippedOutputBufferCount = r1
            goto L1e
        L1b:
            r0.updateDroppedBufferCounters(r3)
        L1e:
            r0.flushOrReinitializeCodec()
            return r4
    }

    public void maybeNotifyRenderedFirstFrame() {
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

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public void onCodecInitialized(java.lang.String r9, long r10, long r12) {
            r8 = this;
            java.lang.String r0 = "onCodecInitialized() name: "
            java.lang.String r1 = " initTimestamp: "
            java.lang.StringBuilder r0 = H.C1151a.h(r0, r9, r1)
            r1 = 1000(0x3e8, double:4.94E-321)
            long r3 = r10 / r1
            r0.append(r3)
            java.lang.String r3 = " initDuration: "
            r0.append(r3)
            long r1 = r12 / r1
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "MediaCodecVideoRenderer"
            com.google.android.exoplayer2.util.Log.d(r1, r0)
            com.google.android.exoplayer2.video.VideoRendererEventListener$EventDispatcher r2 = r8.eventDispatcher
            r3 = r9
            r4 = r10
            r6 = r12
            r2.decoderInitialized(r3, r4, r6)
            boolean r9 = r8.codecNeedsSetOutputSurfaceWorkaround(r3)
            r8.codecNeedsSetOutputSurfaceWorkaround = r9
            com.google.android.exoplayer2.mediacodec.MediaCodecInfo r9 = r8.getCodecInfo()
            java.lang.Object r9 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r9)
            com.google.android.exoplayer2.mediacodec.MediaCodecInfo r9 = (com.google.android.exoplayer2.mediacodec.MediaCodecInfo) r9
            boolean r9 = r9.isHdr10PlusOutOfBandMetadataSupported()
            r8.codecHandlesHdr10PlusOutOfBandMetadata = r9
            return
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    public void onDisabled() {
            r2 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r2.lastInputTimeUs = r0
            r2.outputStreamOffsetUs = r0
            r0 = 0
            r2.pendingOutputStreamOffsetCount = r0
            r0 = 0
            r2.currentMediaFormat = r0
            r2.clearReportedVideoSize()
            r2.clearRenderedFirstFrame()
            com.google.android.exoplayer2.video.VideoFrameReleaseTimeHelper r1 = r2.frameReleaseTimeHelper
            r1.disable()
            r2.tunnelingOnFrameRenderedListener = r0
            super.onDisabled()     // Catch: java.lang.Throwable -> L27
            com.google.android.exoplayer2.video.VideoRendererEventListener$EventDispatcher r0 = r2.eventDispatcher
            com.google.android.exoplayer2.decoder.DecoderCounters r2 = r2.decoderCounters
            r0.disabled(r2)
            return
        L27:
            r0 = move-exception
            com.google.android.exoplayer2.video.VideoRendererEventListener$EventDispatcher r1 = r2.eventDispatcher
            com.google.android.exoplayer2.decoder.DecoderCounters r2 = r2.decoderCounters
            r1.disabled(r2)
            throw r0
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    public void onEnabled(boolean r3) throws com.google.android.exoplayer2.ExoPlaybackException {
            r2 = this;
            java.lang.String r0 = "MediaCodecVideoRenderer"
            java.lang.String r1 = "onEnabled()"
            com.google.android.exoplayer2.util.Log.d(r0, r1)
            super.onEnabled(r3)
            int r3 = r2.tunnelingAudioSessionId
            com.google.android.exoplayer2.RendererConfiguration r0 = r2.getConfiguration()
            int r0 = r0.tunnelingAudioSessionId
            r2.tunnelingAudioSessionId = r0
            if (r0 == 0) goto L18
            r1 = 1
            goto L19
        L18:
            r1 = 0
        L19:
            r2.tunneling = r1
            if (r0 == r3) goto L20
            r2.releaseCodec()
        L20:
            com.google.android.exoplayer2.video.VideoRendererEventListener$EventDispatcher r3 = r2.eventDispatcher
            com.google.android.exoplayer2.decoder.DecoderCounters r0 = r2.decoderCounters
            r3.enabled(r0)
            com.google.android.exoplayer2.video.VideoFrameReleaseTimeHelper r2 = r2.frameReleaseTimeHelper
            r2.enable()
            return
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public void onInputFormatChanged(com.google.android.exoplayer2.FormatHolder r3) throws com.google.android.exoplayer2.ExoPlaybackException {
            r2 = this;
            java.lang.String r0 = "MediaCodecVideoRenderer"
            java.lang.String r1 = "onInputFormatChanged()"
            com.google.android.exoplayer2.util.Log.d(r0, r1)
            super.onInputFormatChanged(r3)
            com.google.android.exoplayer2.Format r3 = r3.format
            com.google.android.exoplayer2.video.VideoRendererEventListener$EventDispatcher r0 = r2.eventDispatcher
            r1 = 0
            r0.inputFormatChanged(r1, r3)
            float r0 = r3.pixelWidthHeightRatio
            r2.pendingPixelWidthHeightRatio = r0
            int r3 = r3.rotationDegrees
            r2.pendingRotationDegrees = r3
            return
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public void onOutputFormatChanged(android.media.MediaCodec r7, android.media.MediaFormat r8) {
            r6 = this;
            r6.currentMediaFormat = r8
            java.lang.String r0 = "crop-right"
            boolean r1 = r8.containsKey(r0)
            java.lang.String r2 = "crop-top"
            java.lang.String r3 = "crop-bottom"
            java.lang.String r4 = "crop-left"
            r5 = 1
            if (r1 == 0) goto L25
            boolean r1 = r8.containsKey(r4)
            if (r1 == 0) goto L25
            boolean r1 = r8.containsKey(r3)
            if (r1 == 0) goto L25
            boolean r1 = r8.containsKey(r2)
            if (r1 == 0) goto L25
            r1 = r5
            goto L26
        L25:
            r1 = 0
        L26:
            if (r1 == 0) goto L33
            int r0 = r8.getInteger(r0)
            int r4 = r8.getInteger(r4)
            int r0 = r0 - r4
            int r0 = r0 + r5
            goto L39
        L33:
            java.lang.String r0 = "width"
            int r0 = r8.getInteger(r0)
        L39:
            if (r1 == 0) goto L46
            int r1 = r8.getInteger(r3)
            int r8 = r8.getInteger(r2)
            int r1 = r1 - r8
            int r1 = r1 + r5
            goto L4c
        L46:
            java.lang.String r1 = "height"
            int r1 = r8.getInteger(r1)
        L4c:
            r6.processOutputFormat(r7, r0, r1)
            return
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    public void onPositionReset(long r4, boolean r6) throws com.google.android.exoplayer2.ExoPlaybackException {
            r3 = this;
            super.onPositionReset(r4, r6)
            r3.clearRenderedFirstFrame()
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r3.initialPositionUs = r4
            r0 = 0
            r3.consecutiveDroppedFrameCount = r0
            r3.lastInputTimeUs = r4
            int r1 = r3.pendingOutputStreamOffsetCount
            if (r1 == 0) goto L20
            long[] r2 = r3.pendingOutputStreamOffsetsUs
            int r1 = r1 + (-1)
            r1 = r2[r1]
            r3.outputStreamOffsetUs = r1
            r3.pendingOutputStreamOffsetCount = r0
        L20:
            if (r6 == 0) goto L26
            r3.setJoiningDeadlineMs()
            return
        L26:
            r3.joiningDeadlineMs = r4
            return
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public void onProcessedOutputBuffer(long r7) {
            r6 = this;
            boolean r0 = r6.tunneling
            r1 = 1
            if (r0 != 0) goto La
            int r0 = r6.buffersInCodecCount
            int r0 = r0 - r1
            r6.buffersInCodecCount = r0
        La:
            int r0 = r6.pendingOutputStreamOffsetCount
            if (r0 == 0) goto L2f
            long[] r2 = r6.pendingOutputStreamSwitchTimesUs
            r3 = 0
            r4 = r2[r3]
            int r2 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r2 < 0) goto L2f
            long[] r2 = r6.pendingOutputStreamOffsetsUs
            r4 = r2[r3]
            r6.outputStreamOffsetUs = r4
            int r0 = r0 + (-1)
            r6.pendingOutputStreamOffsetCount = r0
            java.lang.System.arraycopy(r2, r1, r2, r3, r0)
            long[] r0 = r6.pendingOutputStreamSwitchTimesUs
            int r2 = r6.pendingOutputStreamOffsetCount
            java.lang.System.arraycopy(r0, r1, r0, r3, r2)
            r6.clearRenderedFirstFrame()
            goto La
        L2f:
            return
    }

    public void onProcessedTunneledBuffer(long r4) {
            r3 = this;
            com.google.android.exoplayer2.Format r0 = r3.updateOutputFormatForTime(r4)
            if (r0 == 0) goto L11
            android.media.MediaCodec r1 = r3.getCodec()
            int r2 = r0.width
            int r0 = r0.height
            r3.processOutputFormat(r1, r2, r0)
        L11:
            r3.maybeNotifyVideoSizeChanged()
            r3.maybeNotifyRenderedFirstFrame()
            r3.onProcessedOutputBuffer(r4)
            return
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public void onQueueInputBuffer(com.google.android.exoplayer2.decoder.DecoderInputBuffer r5) {
            r4 = this;
            boolean r0 = r4.tunneling
            if (r0 != 0) goto La
            int r0 = r4.buffersInCodecCount
            int r0 = r0 + 1
            r4.buffersInCodecCount = r0
        La:
            long r0 = r5.timeUs
            long r2 = r4.lastInputTimeUs
            long r0 = java.lang.Math.max(r0, r2)
            r4.lastInputTimeUs = r0
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r1 = 23
            if (r0 >= r1) goto L23
            boolean r0 = r4.tunneling
            if (r0 == 0) goto L23
            long r0 = r5.timeUs
            r4.onProcessedTunneledBuffer(r0)
        L23:
            return
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    public void onReset() {
            r4 = this;
            r0 = 0
            super.onReset()     // Catch: java.lang.Throwable -> L14
            android.view.Surface r1 = r4.dummySurface
            if (r1 == 0) goto L13
            android.view.Surface r2 = r4.surface
            if (r2 != r1) goto Le
            r4.surface = r0
        Le:
            r1.release()
            r4.dummySurface = r0
        L13:
            return
        L14:
            r1 = move-exception
            android.view.Surface r2 = r4.dummySurface
            if (r2 == 0) goto L26
            android.view.Surface r2 = r4.surface
            android.view.Surface r3 = r4.dummySurface
            if (r2 != r3) goto L21
            r4.surface = r0
        L21:
            r3.release()
            r4.dummySurface = r0
        L26:
            throw r1
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    public void onStarted() {
            r4 = this;
            super.onStarted()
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

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    public void onStopped() {
            r2 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r2.joiningDeadlineMs = r0
            r2.maybeNotifyDroppedFrames()
            super.onStopped()
            return
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    public void onStreamChanged(com.google.android.exoplayer2.Format[] r7, long r8) throws com.google.android.exoplayer2.ExoPlaybackException {
            r6 = this;
            java.lang.String r0 = "onStreamChanged()"
            java.lang.String r1 = "MediaCodecVideoRenderer"
            com.google.android.exoplayer2.util.Log.d(r1, r0)
            long r2 = r6.outputStreamOffsetUs
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 != 0) goto L15
            r6.outputStreamOffsetUs = r8
            goto L4a
        L15:
            int r0 = r6.pendingOutputStreamOffsetCount
            long[] r2 = r6.pendingOutputStreamOffsetsUs
            int r2 = r2.length
            if (r0 != r2) goto L36
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Too many stream changes, so dropping offset: "
            r0.<init>(r2)
            long[] r2 = r6.pendingOutputStreamOffsetsUs
            int r3 = r6.pendingOutputStreamOffsetCount
            int r3 = r3 + (-1)
            r2 = r2[r3]
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            com.google.android.exoplayer2.util.Log.w(r1, r0)
            goto L3a
        L36:
            int r0 = r0 + 1
            r6.pendingOutputStreamOffsetCount = r0
        L3a:
            long[] r0 = r6.pendingOutputStreamOffsetsUs
            int r1 = r6.pendingOutputStreamOffsetCount
            int r2 = r1 + (-1)
            r0[r2] = r8
            long[] r0 = r6.pendingOutputStreamSwitchTimesUs
            int r1 = r1 + (-1)
            long r2 = r6.lastInputTimeUs
            r0[r1] = r2
        L4a:
            super.onStreamChanged(r7, r8)
            return
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public boolean processOutputBuffer(long r26, long r28, android.media.MediaCodec r30, java.nio.ByteBuffer r31, int r32, int r33, long r34, boolean r36, boolean r37, com.google.android.exoplayer2.Format r38) throws com.google.android.exoplayer2.ExoPlaybackException {
            r25 = this;
            r0 = r25
            r6 = r26
            r8 = r30
            r9 = r32
            r1 = r34
            long r3 = r0.initialPositionUs
            r10 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r3 = (r3 > r10 ? 1 : (r3 == r10 ? 0 : -1))
            if (r3 != 0) goto L17
            r0.initialPositionUs = r6
        L17:
            long r3 = r0.outputStreamOffsetUs
            long r3 = r1 - r3
            r12 = 1
            if (r36 == 0) goto L24
            if (r37 != 0) goto L24
            r0.skipOutputBuffer(r8, r9, r3)
            return r12
        L24:
            long r13 = r1 - r6
            android.view.Surface r5 = r0.surface
            android.view.Surface r15 = r0.dummySurface
            r16 = 0
            if (r5 != r15) goto L39
            boolean r1 = isBufferLate(r13)
            if (r1 == 0) goto L38
            r0.skipOutputBuffer(r8, r9, r3)
            return r12
        L38:
            return r16
        L39:
            long r17 = android.os.SystemClock.elapsedRealtime()
            r19 = 1000(0x3e8, double:4.94E-321)
            long r17 = r17 * r19
            r21 = r10
            long r10 = r0.lastRenderTimeUs
            long r10 = r17 - r10
            int r5 = r0.getState()
            r15 = 2
            r31 = r12
            if (r5 != r15) goto L55
            r5 = r31
        L52:
            r23 = r13
            goto L58
        L55:
            r5 = r16
            goto L52
        L58:
            long r12 = r0.joiningDeadlineMs
            int r12 = (r12 > r21 ? 1 : (r12 == r21 ? 0 : -1))
            r13 = 21
            if (r12 != 0) goto L99
            long r14 = r0.outputStreamOffsetUs
            int r12 = (r6 > r14 ? 1 : (r6 == r14 ? 0 : -1))
            if (r12 < 0) goto L99
            boolean r12 = r0.renderedFirstFrame
            if (r12 == 0) goto L77
            r14 = r23
            if (r5 == 0) goto L75
            boolean r10 = r0.shouldForceRenderOutputBuffer(r14, r10)
            if (r10 == 0) goto L75
            goto L77
        L75:
            r10 = r3
            goto L9c
        L77:
            long r5 = java.lang.System.nanoTime()
            r1 = r3
            r3 = r5
            android.media.MediaFormat r6 = r0.currentMediaFormat
            r5 = r38
            r0.notifyFrameMetadataListener(r1, r3, r5, r6)
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            if (r0 < r13) goto L92
            r0 = r25
            r5 = r3
            r3 = r1
            r1 = r8
            r2 = r9
            r0.renderOutputBufferV21(r1, r2, r3, r5)
            goto L98
        L92:
            r0 = r25
            r10 = r1
            r0.renderOutputBuffer(r8, r9, r10)
        L98:
            return r31
        L99:
            r10 = r3
            r14 = r23
        L9c:
            if (r5 == 0) goto L146
            long r3 = r0.initialPositionUs
            int r3 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r3 != 0) goto La6
            goto L146
        La6:
            long r17 = r17 - r28
            long r3 = r14 - r17
            long r14 = java.lang.System.nanoTime()
            long r3 = r3 * r19
            long r3 = r3 + r14
            com.google.android.exoplayer2.video.VideoFrameReleaseTimeHelper r5 = r0.frameReleaseTimeHelper
            long r17 = r5.adjustReleaseTime(r1, r3)
            long r1 = r17 - r14
            long r1 = r1 / r19
            long r3 = r0.joiningDeadlineMs
            int r3 = (r3 > r21 ? 1 : (r3 == r21 ? 0 : -1))
            if (r3 == 0) goto Lc8
            r12 = r31
        Lc3:
            r3 = r28
            r5 = r37
            goto Lcb
        Lc8:
            r12 = r16
            goto Lc3
        Lcb:
            boolean r14 = r0.shouldDropBuffersToKeyframe(r1, r3, r5)
            r21 = r1
            if (r14 == 0) goto Lea
            r0 = r25
            r5 = r6
            r1 = r8
            r2 = r9
            r3 = r10
            r7 = r12
            boolean r5 = r0.maybeDropBuffersToKeyframe(r1, r2, r3, r5, r7)
            if (r5 == 0) goto Le1
            return r16
        Le1:
            r0 = r25
            r3 = r28
            r5 = r37
            r1 = r21
            goto Lec
        Lea:
            r7 = r12
            goto Le1
        Lec:
            boolean r3 = r0.shouldDropOutputBuffer(r1, r3, r5)
            if (r3 == 0) goto Lfc
            if (r7 == 0) goto Lf8
            r0.skipOutputBuffer(r8, r9, r10)
            goto Lfb
        Lf8:
            r0.dropOutputBuffer(r8, r9, r10)
        Lfb:
            return r31
        Lfc:
            int r3 = com.google.android.exoplayer2.util.Util.SDK_INT
            if (r3 < r13) goto L119
            r3 = 50000(0xc350, double:2.47033E-319)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 >= 0) goto L146
            android.media.MediaFormat r6 = r0.currentMediaFormat
            r5 = r38
            r1 = r10
            r3 = r17
            r0.notifyFrameMetadataListener(r1, r3, r5, r6)
            r5 = r3
            r3 = r1
            r1 = r8
            r2 = r9
            r0.renderOutputBufferV21(r1, r2, r3, r5)
            return r31
        L119:
            r3 = r10
            r5 = r17
            r10 = 30000(0x7530, double:1.4822E-319)
            int r7 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1))
            if (r7 >= 0) goto L146
            r10 = 11000(0x2af8, double:5.4347E-320)
            int r7 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1))
            if (r7 <= 0) goto L130
            r10 = 10000(0x2710, double:4.9407E-320)
            long r1 = r1 - r10
            long r1 = r1 / r19
            java.lang.Thread.sleep(r1)     // Catch: java.lang.InterruptedException -> L133
        L130:
            r1 = r3
            r3 = r5
            goto L13b
        L133:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
            return r16
        L13b:
            android.media.MediaFormat r6 = r0.currentMediaFormat
            r5 = r38
            r0.notifyFrameMetadataListener(r1, r3, r5, r6)
            r0.renderOutputBuffer(r8, r9, r1)
            return r31
        L146:
            return r16
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public void releaseCodec() {
            r2 = this;
            java.lang.String r0 = "MediaCodecVideoRenderer"
            java.lang.String r1 = "releaseCodec()"
            com.google.android.exoplayer2.util.Log.d(r0, r1)
            r0 = 0
            super.releaseCodec()     // Catch: java.lang.Throwable -> Le
            r2.buffersInCodecCount = r0
            return
        Le:
            r1 = move-exception
            r2.buffersInCodecCount = r0
            throw r1
    }

    public void renderOutputBuffer(android.media.MediaCodec r3, int r4, long r5) {
            r2 = this;
            r2.maybeNotifyVideoSizeChanged()
            java.lang.String r5 = "releaseOutputBuffer"
            com.google.android.exoplayer2.util.TraceUtil.beginSection(r5)
            r5 = 1
            r3.releaseOutputBuffer(r4, r5)
            com.google.android.exoplayer2.util.TraceUtil.endSection()
            long r3 = android.os.SystemClock.elapsedRealtime()
            r0 = 1000(0x3e8, double:4.94E-321)
            long r3 = r3 * r0
            r2.lastRenderTimeUs = r3
            com.google.android.exoplayer2.decoder.DecoderCounters r3 = r2.decoderCounters
            int r4 = r3.renderedOutputBufferCount
            int r4 = r4 + r5
            r3.renderedOutputBufferCount = r4
            r3 = 0
            r2.consecutiveDroppedFrameCount = r3
            r2.maybeNotifyRenderedFirstFrame()
            return
    }

    @android.annotation.TargetApi(21)
    public void renderOutputBufferV21(android.media.MediaCodec r1, int r2, long r3, long r5) {
            r0 = this;
            r0.maybeNotifyVideoSizeChanged()
            java.lang.String r3 = "releaseOutputBuffer"
            com.google.android.exoplayer2.util.TraceUtil.beginSection(r3)
            r1.releaseOutputBuffer(r2, r5)
            com.google.android.exoplayer2.util.TraceUtil.endSection()
            long r1 = android.os.SystemClock.elapsedRealtime()
            r3 = 1000(0x3e8, double:4.94E-321)
            long r1 = r1 * r3
            r0.lastRenderTimeUs = r1
            com.google.android.exoplayer2.decoder.DecoderCounters r1 = r0.decoderCounters
            int r2 = r1.renderedOutputBufferCount
            int r2 = r2 + 1
            r1.renderedOutputBufferCount = r2
            r1 = 0
            r0.consecutiveDroppedFrameCount = r1
            r0.maybeNotifyRenderedFirstFrame()
            return
    }

    public boolean shouldDropBuffersToKeyframe(long r1, long r3) {
            r0 = this;
            boolean r0 = isBufferVeryLate(r1)
            return r0
    }

    public boolean shouldDropBuffersToKeyframe(long r1, long r3, boolean r5) {
            r0 = this;
            boolean r0 = isBufferVeryLate(r1)
            if (r0 == 0) goto La
            if (r5 != 0) goto La
            r0 = 1
            return r0
        La:
            r0 = 0
            return r0
    }

    public boolean shouldDropOutputBuffer(long r1, long r3, boolean r5) {
            r0 = this;
            boolean r0 = isBufferLate(r1)
            if (r0 == 0) goto La
            if (r5 != 0) goto La
            r0 = 1
            return r0
        La:
            r0 = 0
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

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public boolean shouldInitCodec(com.google.android.exoplayer2.mediacodec.MediaCodecInfo r2) {
            r1 = this;
            android.view.Surface r0 = r1.surface
            if (r0 != 0) goto Ld
            boolean r1 = r1.shouldUseDummySurface(r2)
            if (r1 == 0) goto Lb
            goto Ld
        Lb:
            r1 = 0
            return r1
        Ld:
            r1 = 1
            return r1
    }

    public void skipOutputBuffer(android.media.MediaCodec r1, int r2, long r3) {
            r0 = this;
            java.lang.String r3 = "skipVideoBuffer"
            com.google.android.exoplayer2.util.TraceUtil.beginSection(r3)
            r3 = 0
            r1.releaseOutputBuffer(r2, r3)
            com.google.android.exoplayer2.util.TraceUtil.endSection()
            com.google.android.exoplayer2.decoder.DecoderCounters r0 = r0.decoderCounters
            int r1 = r0.skippedOutputBufferCount
            int r1 = r1 + 1
            r0.skippedOutputBufferCount = r1
            return
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public int supportsFormat(com.google.android.exoplayer2.mediacodec.MediaCodecSelector r7, com.google.android.exoplayer2.drm.DrmSessionManager<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r8, com.google.android.exoplayer2.Format r9) throws com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException {
            r6 = this;
            java.lang.String r6 = r9.sampleMimeType
            boolean r6 = com.google.android.exoplayer2.util.MimeTypes.isVideo(r6)
            r0 = 0
            if (r6 != 0) goto Le
            int r6 = com.google.android.exoplayer2.RendererCapabilities.create(r0)
            return r6
        Le:
            com.google.android.exoplayer2.drm.DrmInitData r6 = r9.drmInitData
            r1 = 1
            if (r6 == 0) goto L15
            r2 = r1
            goto L16
        L15:
            r2 = r0
        L16:
            java.util.List r3 = getDecoderInfos(r7, r9, r2, r0)
            if (r2 == 0) goto L26
            boolean r4 = r3.isEmpty()
            if (r4 == 0) goto L26
            java.util.List r3 = getDecoderInfos(r7, r9, r0, r0)
        L26:
            boolean r4 = r3.isEmpty()
            if (r4 == 0) goto L31
            int r6 = com.google.android.exoplayer2.RendererCapabilities.create(r1)
            return r6
        L31:
            if (r6 == 0) goto L4e
            java.lang.Class<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r4 = com.google.android.exoplayer2.drm.FrameworkMediaCrypto.class
            java.lang.Class<? extends com.google.android.exoplayer2.drm.ExoMediaCrypto> r5 = r9.exoMediaCryptoType
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L4e
            java.lang.Class<? extends com.google.android.exoplayer2.drm.ExoMediaCrypto> r4 = r9.exoMediaCryptoType
            if (r4 != 0) goto L48
            boolean r6 = com.google.android.exoplayer2.BaseRenderer.supportsFormatDrm(r8, r6)
            if (r6 == 0) goto L48
            goto L4e
        L48:
            r6 = 2
            int r6 = com.google.android.exoplayer2.RendererCapabilities.create(r6)
            return r6
        L4e:
            java.lang.Object r6 = r3.get(r0)
            com.google.android.exoplayer2.mediacodec.MediaCodecInfo r6 = (com.google.android.exoplayer2.mediacodec.MediaCodecInfo) r6
            boolean r8 = r6.isFormatSupported(r9)
            boolean r6 = r6.isSeamlessAdaptationSupported(r9)
            if (r6 == 0) goto L61
            r6 = 16
            goto L63
        L61:
            r6 = 8
        L63:
            if (r8 == 0) goto L83
            java.util.List r7 = getDecoderInfos(r7, r9, r2, r1)
            boolean r1 = r7.isEmpty()
            if (r1 != 0) goto L83
            java.lang.Object r7 = r7.get(r0)
            com.google.android.exoplayer2.mediacodec.MediaCodecInfo r7 = (com.google.android.exoplayer2.mediacodec.MediaCodecInfo) r7
            boolean r1 = r7.isFormatSupported(r9)
            if (r1 == 0) goto L83
            boolean r7 = r7.isSeamlessAdaptationSupported(r9)
            if (r7 == 0) goto L83
            r0 = 32
        L83:
            if (r8 == 0) goto L87
            r7 = 4
            goto L88
        L87:
            r7 = 3
        L88:
            int r6 = com.google.android.exoplayer2.RendererCapabilities.create(r7, r6, r0)
            return r6
    }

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
