package com.google.android.exoplayer2.mediacodec;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class MediaCodecInfo {
    public static final int MAX_SUPPORTED_INSTANCES_UNKNOWN = -1;
    public static final java.lang.String TAG = "MediaCodecInfo";
    public final boolean adaptive;
    public final android.media.MediaCodecInfo.CodecCapabilities capabilities;
    public final java.lang.String codecMimeType;
    public final boolean hardwareAccelerated;
    private final boolean isVideo;
    public final java.lang.String mimeType;
    public final java.lang.String name;
    public final boolean passthrough;
    public final boolean secure;
    public final boolean softwareOnly;
    public final boolean tunneling;
    public final boolean vendor;

    private MediaCodecInfo(java.lang.String r1, java.lang.String r2, java.lang.String r3, android.media.MediaCodecInfo.CodecCapabilities r4, boolean r5, boolean r6, boolean r7, boolean r8, boolean r9, boolean r10) {
            r0 = this;
            r0.<init>()
            java.lang.Object r1 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r1)
            java.lang.String r1 = (java.lang.String) r1
            r0.name = r1
            r0.mimeType = r2
            r0.codecMimeType = r3
            r0.capabilities = r4
            r0.passthrough = r5
            r0.hardwareAccelerated = r6
            r0.softwareOnly = r7
            r0.vendor = r8
            r1 = 0
            r3 = 1
            if (r9 != 0) goto L27
            if (r4 == 0) goto L27
            boolean r5 = isAdaptive(r4)
            if (r5 == 0) goto L27
            r5 = r3
            goto L28
        L27:
            r5 = r1
        L28:
            r0.adaptive = r5
            if (r4 == 0) goto L34
            boolean r5 = isTunneling(r4)
            if (r5 == 0) goto L34
            r5 = r3
            goto L35
        L34:
            r5 = r1
        L35:
            r0.tunneling = r5
            if (r10 != 0) goto L41
            if (r4 == 0) goto L42
            boolean r4 = isSecure(r4)
            if (r4 == 0) goto L42
        L41:
            r1 = r3
        L42:
            r0.secure = r1
            boolean r1 = com.google.android.exoplayer2.util.MimeTypes.isVideo(r2)
            r0.isVideo = r1
            return
    }

    private static int adjustMaxInputChannelCount(java.lang.String r3, java.lang.String r4, int r5) {
            r0 = 1
            if (r5 > r0) goto L99
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r1 = 26
            if (r0 < r1) goto Ld
            if (r5 <= 0) goto Ld
            goto L99
        Ld:
            java.lang.String r0 = "audio/mpeg"
            boolean r0 = r0.equals(r4)
            if (r0 != 0) goto L99
            java.lang.String r0 = "audio/3gpp"
            boolean r0 = r0.equals(r4)
            if (r0 != 0) goto L99
            java.lang.String r0 = "audio/amr-wb"
            boolean r0 = r0.equals(r4)
            if (r0 != 0) goto L99
            java.lang.String r0 = "audio/mp4a-latm"
            boolean r0 = r0.equals(r4)
            if (r0 != 0) goto L99
            java.lang.String r0 = "audio/vorbis"
            boolean r0 = r0.equals(r4)
            if (r0 != 0) goto L99
            java.lang.String r0 = "audio/opus"
            boolean r0 = r0.equals(r4)
            if (r0 != 0) goto L99
            java.lang.String r0 = "audio/raw"
            boolean r0 = r0.equals(r4)
            if (r0 != 0) goto L99
            java.lang.String r0 = "audio/flac"
            boolean r0 = r0.equals(r4)
            if (r0 != 0) goto L99
            java.lang.String r0 = "audio/g711-alaw"
            boolean r0 = r0.equals(r4)
            if (r0 != 0) goto L99
            java.lang.String r0 = "audio/g711-mlaw"
            boolean r0 = r0.equals(r4)
            if (r0 != 0) goto L99
            java.lang.String r0 = "audio/gsm"
            boolean r0 = r0.equals(r4)
            if (r0 == 0) goto L66
            goto L99
        L66:
            java.lang.String r0 = "audio/ac3"
            boolean r0 = r0.equals(r4)
            if (r0 == 0) goto L70
            r4 = 6
            goto L7d
        L70:
            java.lang.String r0 = "audio/eac3"
            boolean r4 = r0.equals(r4)
            if (r4 == 0) goto L7b
            r4 = 16
            goto L7d
        L7b:
            r4 = 30
        L7d:
            java.lang.String r0 = "AssumedMaxChannelAdjustment: "
            java.lang.String r1 = ", ["
            java.lang.String r2 = " to "
            java.lang.StringBuilder r3 = J3.G.c(r0, r5, r3, r1, r2)
            r3.append(r4)
            java.lang.String r5 = "]"
            r3.append(r5)
            java.lang.String r3 = r3.toString()
            java.lang.String r5 = "MediaCodecInfo"
            com.google.android.exoplayer2.util.Log.w(r5, r3)
            return r4
        L99:
            return r5
    }

    @android.annotation.TargetApi(21)
    private static android.graphics.Point alignVideoSizeV21(android.media.MediaCodecInfo.VideoCapabilities r2, int r3, int r4) {
            int r0 = r2.getWidthAlignment()
            int r2 = r2.getHeightAlignment()
            android.graphics.Point r1 = new android.graphics.Point
            int r3 = com.google.android.exoplayer2.util.Util.ceilDivide(r3, r0)
            int r3 = r3 * r0
            int r4 = com.google.android.exoplayer2.util.Util.ceilDivide(r4, r2)
            int r4 = r4 * r2
            r1.<init>(r3, r4)
            return r1
    }

    @android.annotation.TargetApi(21)
    private static boolean areSizeAndRateSupportedV21(android.media.MediaCodecInfo.VideoCapabilities r2, int r3, int r4, double r5) {
            android.graphics.Point r3 = alignVideoSizeV21(r2, r3, r4)
            int r4 = r3.x
            int r3 = r3.y
            r0 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 == 0) goto L1e
            r0 = 0
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 > 0) goto L15
            goto L1e
        L15:
            double r5 = java.lang.Math.floor(r5)
            boolean r2 = r2.areSizeAndRateSupported(r4, r3, r5)
            return r2
        L1e:
            boolean r2 = r2.isSizeSupported(r4, r3)
            return r2
    }

    private static final boolean enableRotatedVerticalResolutionWorkaround(java.lang.String r1) {
            java.lang.String r0 = "OMX.MTK.VIDEO.DECODER.HEVC"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L14
            java.lang.String r1 = "mcv5a"
            java.lang.String r0 = com.google.android.exoplayer2.util.Util.DEVICE
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L14
            r1 = 0
            return r1
        L14:
            r1 = 1
            return r1
    }

    @android.annotation.TargetApi(23)
    private static int getMaxSupportedInstancesV23(android.media.MediaCodecInfo.CodecCapabilities r0) {
            int r0 = r0.getMaxSupportedInstances()
            return r0
    }

    private static boolean isAdaptive(android.media.MediaCodecInfo.CodecCapabilities r2) {
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r1 = 19
            if (r0 < r1) goto Le
            boolean r2 = isAdaptiveV19(r2)
            if (r2 == 0) goto Le
            r2 = 1
            return r2
        Le:
            r2 = 0
            return r2
    }

    @android.annotation.TargetApi(19)
    private static boolean isAdaptiveV19(android.media.MediaCodecInfo.CodecCapabilities r1) {
            java.lang.String r0 = "adaptive-playback"
            boolean r1 = r1.isFeatureSupported(r0)
            return r1
    }

    private boolean isSampleMimeTypeSupported(com.google.android.exoplayer2.Format r4) {
            r3 = this;
            java.lang.String r0 = r4.codecs
            r1 = 1
            if (r0 == 0) goto L2a
            java.lang.String r2 = r3.mimeType
            if (r2 != 0) goto La
            goto L2a
        La:
            java.lang.String r0 = com.google.android.exoplayer2.util.MimeTypes.getMediaMimeType(r0)
            if (r0 != 0) goto L11
            return r1
        L11:
            java.lang.String r0 = r3.mimeType
            java.lang.String r2 = r4.sampleMimeType
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L2a
            java.lang.String r3 = r3.mimeType
            java.lang.String r4 = com.google.android.exoplayer2.mediacodec.MediaCodecUtil.getAlternativeCodecMimeType(r4)
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L28
            goto L2a
        L28:
            r3 = 0
            return r3
        L2a:
            return r1
    }

    private static boolean isSecure(android.media.MediaCodecInfo.CodecCapabilities r2) {
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r1 = 21
            if (r0 < r1) goto Le
            boolean r2 = isSecureV21(r2)
            if (r2 == 0) goto Le
            r2 = 1
            return r2
        Le:
            r2 = 0
            return r2
    }

    @android.annotation.TargetApi(21)
    private static boolean isSecureV21(android.media.MediaCodecInfo.CodecCapabilities r1) {
            java.lang.String r0 = "secure-playback"
            boolean r1 = r1.isFeatureSupported(r0)
            return r1
    }

    private static boolean isTunneling(android.media.MediaCodecInfo.CodecCapabilities r2) {
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r1 = 21
            if (r0 < r1) goto Le
            boolean r2 = isTunnelingV21(r2)
            if (r2 == 0) goto Le
            r2 = 1
            return r2
        Le:
            r2 = 0
            return r2
    }

    @android.annotation.TargetApi(21)
    private static boolean isTunnelingV21(android.media.MediaCodecInfo.CodecCapabilities r1) {
            java.lang.String r0 = "tunneled-playback"
            boolean r1 = r1.isFeatureSupported(r0)
            return r1
    }

    private void logAssumedSupport(java.lang.String r3) {
            r2 = this;
            java.lang.String r0 = "AssumedSupport ["
            java.lang.String r1 = "] ["
            java.lang.StringBuilder r3 = H.C1151a.h(r0, r3, r1)
            java.lang.String r0 = r2.name
            r3.append(r0)
            java.lang.String r0 = ", "
            r3.append(r0)
            java.lang.String r2 = r2.mimeType
            r3.append(r2)
            r3.append(r1)
            java.lang.String r2 = com.google.android.exoplayer2.util.Util.DEVICE_DEBUG_INFO
            r3.append(r2)
            java.lang.String r2 = "]"
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            java.lang.String r3 = "MediaCodecInfo"
            com.google.android.exoplayer2.util.Log.d(r3, r2)
            return
    }

    private void logNoSupport(java.lang.String r3) {
            r2 = this;
            java.lang.String r0 = "NoSupport ["
            java.lang.String r1 = "] ["
            java.lang.StringBuilder r3 = H.C1151a.h(r0, r3, r1)
            java.lang.String r0 = r2.name
            r3.append(r0)
            java.lang.String r0 = ", "
            r3.append(r0)
            java.lang.String r2 = r2.mimeType
            r3.append(r2)
            r3.append(r1)
            java.lang.String r2 = com.google.android.exoplayer2.util.Util.DEVICE_DEBUG_INFO
            r3.append(r2)
            java.lang.String r2 = "]"
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            java.lang.String r3 = "MediaCodecInfo"
            com.google.android.exoplayer2.util.Log.d(r3, r2)
            return
    }

    public static com.google.android.exoplayer2.mediacodec.MediaCodecInfo newInstance(java.lang.String r11, java.lang.String r12, java.lang.String r13, android.media.MediaCodecInfo.CodecCapabilities r14, boolean r15, boolean r16, boolean r17, boolean r18, boolean r19) {
            com.google.android.exoplayer2.mediacodec.MediaCodecInfo r0 = new com.google.android.exoplayer2.mediacodec.MediaCodecInfo
            r5 = 0
            r1 = r11
            r2 = r12
            r3 = r13
            r4 = r14
            r6 = r15
            r7 = r16
            r8 = r17
            r9 = r18
            r10 = r19
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return r0
    }

    public static com.google.android.exoplayer2.mediacodec.MediaCodecInfo newPassthroughInstance(java.lang.String r11) {
            com.google.android.exoplayer2.mediacodec.MediaCodecInfo r0 = new com.google.android.exoplayer2.mediacodec.MediaCodecInfo
            r9 = 0
            r10 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 1
            r6 = 0
            r7 = 1
            r8 = 0
            r1 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return r0
    }

    @android.annotation.TargetApi(21)
    public android.graphics.Point alignVideoSizeV21(int r2, int r3) {
            r1 = this;
            android.media.MediaCodecInfo$CodecCapabilities r1 = r1.capabilities
            r0 = 0
            if (r1 != 0) goto L6
            return r0
        L6:
            android.media.MediaCodecInfo$VideoCapabilities r1 = r1.getVideoCapabilities()
            if (r1 != 0) goto Ld
            return r0
        Ld:
            android.graphics.Point r1 = alignVideoSizeV21(r1, r2, r3)
            return r1
    }

    public int getMaxSupportedInstances() {
            r2 = this;
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r1 = 23
            if (r0 < r1) goto L10
            android.media.MediaCodecInfo$CodecCapabilities r2 = r2.capabilities
            if (r2 != 0) goto Lb
            goto L10
        Lb:
            int r2 = getMaxSupportedInstancesV23(r2)
            return r2
        L10:
            r2 = -1
            return r2
    }

    public android.media.MediaCodecInfo.CodecProfileLevel[] getProfileLevels() {
            r0 = this;
            android.media.MediaCodecInfo$CodecCapabilities r0 = r0.capabilities
            if (r0 == 0) goto La
            android.media.MediaCodecInfo$CodecProfileLevel[] r0 = r0.profileLevels
            if (r0 != 0) goto L9
            goto La
        L9:
            return r0
        La:
            r0 = 0
            android.media.MediaCodecInfo$CodecProfileLevel[] r0 = new android.media.MediaCodecInfo.CodecProfileLevel[r0]
            return r0
    }

    @android.annotation.TargetApi(21)
    public boolean isAudioChannelCountSupportedV21(int r5) {
            r4 = this;
            android.media.MediaCodecInfo$CodecCapabilities r0 = r4.capabilities
            r1 = 0
            if (r0 != 0) goto Lb
            java.lang.String r5 = "channelCount.caps"
            r4.logNoSupport(r5)
            return r1
        Lb:
            android.media.MediaCodecInfo$AudioCapabilities r0 = r0.getAudioCapabilities()
            if (r0 != 0) goto L17
            java.lang.String r5 = "channelCount.aCaps"
            r4.logNoSupport(r5)
            return r1
        L17:
            java.lang.String r2 = r4.name
            java.lang.String r3 = r4.mimeType
            int r0 = r0.getMaxInputChannelCount()
            int r0 = adjustMaxInputChannelCount(r2, r3, r0)
            if (r0 >= r5) goto L2f
            java.lang.String r0 = "channelCount.support, "
            java.lang.String r5 = F9.c.a(r5, r0)
            r4.logNoSupport(r5)
            return r1
        L2f:
            r4 = 1
            return r4
    }

    @android.annotation.TargetApi(21)
    public boolean isAudioSampleRateSupportedV21(int r3) {
            r2 = this;
            android.media.MediaCodecInfo$CodecCapabilities r0 = r2.capabilities
            r1 = 0
            if (r0 != 0) goto Lb
            java.lang.String r3 = "sampleRate.caps"
            r2.logNoSupport(r3)
            return r1
        Lb:
            android.media.MediaCodecInfo$AudioCapabilities r0 = r0.getAudioCapabilities()
            if (r0 != 0) goto L17
            java.lang.String r3 = "sampleRate.aCaps"
            r2.logNoSupport(r3)
            return r1
        L17:
            boolean r0 = r0.isSampleRateSupported(r3)
            if (r0 != 0) goto L27
            java.lang.String r0 = "sampleRate.support, "
            java.lang.String r3 = F9.c.a(r3, r0)
            r2.logNoSupport(r3)
            return r1
        L27:
            r2 = 1
            return r2
    }

    public boolean isCodecSupported(com.google.android.exoplayer2.Format r10) {
            r9 = this;
            boolean r0 = r9.isSampleMimeTypeSupported(r10)
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            android.util.Pair r0 = com.google.android.exoplayer2.mediacodec.MediaCodecUtil.getCodecProfileAndLevel(r10)
            r2 = 1
            if (r0 != 0) goto L10
            return r2
        L10:
            java.lang.Object r3 = r0.first
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            java.lang.Object r0 = r0.second
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            boolean r4 = r9.isVideo
            if (r4 != 0) goto L29
            r4 = 42
            if (r3 == r4) goto L29
            return r2
        L29:
            android.media.MediaCodecInfo$CodecProfileLevel[] r4 = r9.getProfileLevels()
            int r5 = r4.length
            r6 = r1
        L2f:
            if (r6 >= r5) goto L3f
            r7 = r4[r6]
            int r8 = r7.profile
            if (r8 != r3) goto L3c
            int r7 = r7.level
            if (r7 < r0) goto L3c
            return r2
        L3c:
            int r6 = r6 + 1
            goto L2f
        L3f:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "codec.profileLevel, "
            r0.<init>(r2)
            java.lang.String r10 = r10.codecs
            r0.append(r10)
            java.lang.String r10 = ", "
            r0.append(r10)
            java.lang.String r10 = r9.codecMimeType
            r0.append(r10)
            java.lang.String r10 = r0.toString()
            r9.logNoSupport(r10)
            return r1
    }

    public boolean isFormatSupported(com.google.android.exoplayer2.Format r7) throws com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException {
            r6 = this;
            boolean r0 = r6.isCodecSupported(r7)
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            boolean r0 = r6.isVideo
            r2 = 21
            r3 = 1
            if (r0 == 0) goto L4d
            int r0 = r7.width
            if (r0 <= 0) goto L4c
            int r4 = r7.height
            if (r4 > 0) goto L18
            goto L4c
        L18:
            int r5 = com.google.android.exoplayer2.util.Util.SDK_INT
            if (r5 < r2) goto L24
            float r7 = r7.frameRate
            double r1 = (double) r7
            boolean r6 = r6.isVideoSizeAndRateSupportedV21(r0, r4, r1)
            return r6
        L24:
            int r0 = r0 * r4
            int r2 = com.google.android.exoplayer2.mediacodec.MediaCodecUtil.maxH264DecodableFrameSize()
            if (r0 > r2) goto L2c
            r1 = r3
        L2c:
            if (r1 != 0) goto L4b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "legacyFrameSize, "
            r0.<init>(r2)
            int r2 = r7.width
            r0.append(r2)
            java.lang.String r2 = "x"
            r0.append(r2)
            int r7 = r7.height
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            r6.logNoSupport(r7)
        L4b:
            return r1
        L4c:
            return r3
        L4d:
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            if (r0 < r2) goto L68
            int r0 = r7.sampleRate
            r2 = -1
            if (r0 == r2) goto L5c
            boolean r0 = r6.isAudioSampleRateSupportedV21(r0)
            if (r0 == 0) goto L67
        L5c:
            int r7 = r7.channelCount
            if (r7 == r2) goto L68
            boolean r6 = r6.isAudioChannelCountSupportedV21(r7)
            if (r6 == 0) goto L67
            goto L68
        L67:
            return r1
        L68:
            return r3
    }

    public boolean isHdr10PlusOutOfBandMetadataSupported() {
            r5 = this;
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r1 = 29
            r2 = 0
            if (r0 < r1) goto L26
            java.lang.String r0 = "video/x-vnd.on2.vp9"
            java.lang.String r1 = r5.mimeType
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L26
            android.media.MediaCodecInfo$CodecProfileLevel[] r5 = r5.getProfileLevels()
            int r0 = r5.length
            r1 = r2
        L17:
            if (r1 >= r0) goto L26
            r3 = r5[r1]
            int r3 = r3.profile
            r4 = 16384(0x4000, float:2.2959E-41)
            if (r3 != r4) goto L23
            r5 = 1
            return r5
        L23:
            int r1 = r1 + 1
            goto L17
        L26:
            return r2
    }

    public boolean isSeamlessAdaptationSupported(com.google.android.exoplayer2.Format r2) {
            r1 = this;
            boolean r0 = r1.isVideo
            if (r0 == 0) goto L7
            boolean r1 = r1.adaptive
            return r1
        L7:
            android.util.Pair r1 = com.google.android.exoplayer2.mediacodec.MediaCodecUtil.getCodecProfileAndLevel(r2)
            if (r1 == 0) goto L1b
            java.lang.Object r1 = r1.first
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            r2 = 42
            if (r1 != r2) goto L1b
            r1 = 1
            return r1
        L1b:
            r1 = 0
            return r1
    }

    public boolean isSeamlessAdaptationSupported(com.google.android.exoplayer2.Format r5, com.google.android.exoplayer2.Format r6, boolean r7) {
            r4 = this;
            boolean r0 = r4.isVideo
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L38
            java.lang.String r0 = r5.sampleMimeType
            java.lang.String r3 = r6.sampleMimeType
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L37
            int r0 = r5.rotationDegrees
            int r3 = r6.rotationDegrees
            if (r0 != r3) goto L37
            boolean r4 = r4.adaptive
            if (r4 != 0) goto L26
            int r4 = r5.width
            int r0 = r6.width
            if (r4 != r0) goto L37
            int r4 = r5.height
            int r0 = r6.height
            if (r4 != r0) goto L37
        L26:
            if (r7 != 0) goto L2c
            com.google.android.exoplayer2.video.ColorInfo r4 = r6.colorInfo
            if (r4 == 0) goto L36
        L2c:
            com.google.android.exoplayer2.video.ColorInfo r4 = r5.colorInfo
            com.google.android.exoplayer2.video.ColorInfo r5 = r6.colorInfo
            boolean r4 = com.google.android.exoplayer2.util.Util.areEqual(r4, r5)
            if (r4 == 0) goto L37
        L36:
            return r1
        L37:
            return r2
        L38:
            java.lang.String r7 = "audio/mp4a-latm"
            java.lang.String r4 = r4.mimeType
            boolean r4 = r7.equals(r4)
            if (r4 == 0) goto L7d
            java.lang.String r4 = r5.sampleMimeType
            java.lang.String r7 = r6.sampleMimeType
            boolean r4 = r4.equals(r7)
            if (r4 == 0) goto L7d
            int r4 = r5.channelCount
            int r7 = r6.channelCount
            if (r4 != r7) goto L7d
            int r4 = r5.sampleRate
            int r7 = r6.sampleRate
            if (r4 == r7) goto L59
            goto L7d
        L59:
            android.util.Pair r4 = com.google.android.exoplayer2.mediacodec.MediaCodecUtil.getCodecProfileAndLevel(r5)
            android.util.Pair r5 = com.google.android.exoplayer2.mediacodec.MediaCodecUtil.getCodecProfileAndLevel(r6)
            if (r4 == 0) goto L7d
            if (r5 != 0) goto L66
            goto L7d
        L66:
            java.lang.Object r4 = r4.first
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            java.lang.Object r5 = r5.first
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            r6 = 42
            if (r4 != r6) goto L7d
            if (r5 != r6) goto L7d
            return r1
        L7d:
            return r2
    }

    @android.annotation.TargetApi(21)
    public boolean isVideoSizeAndRateSupportedV21(int r5, int r6, double r7) {
            r4 = this;
            android.media.MediaCodecInfo$CodecCapabilities r0 = r4.capabilities
            r1 = 0
            if (r0 != 0) goto Lb
            java.lang.String r5 = "sizeAndRate.caps"
            r4.logNoSupport(r5)
            return r1
        Lb:
            android.media.MediaCodecInfo$VideoCapabilities r0 = r0.getVideoCapabilities()
            if (r0 != 0) goto L17
            java.lang.String r5 = "sizeAndRate.vCaps"
            r4.logNoSupport(r5)
            return r1
        L17:
            boolean r2 = areSizeAndRateSupportedV21(r0, r5, r6, r7)
            if (r2 != 0) goto L52
            java.lang.String r2 = "x"
            if (r5 >= r6) goto L41
            java.lang.String r3 = r4.name
            boolean r3 = enableRotatedVerticalResolutionWorkaround(r3)
            if (r3 == 0) goto L41
            boolean r0 = areSizeAndRateSupportedV21(r0, r6, r5, r7)
            if (r0 != 0) goto L30
            goto L41
        L30:
            java.lang.String r0 = "sizeAndRate.rotated, "
            java.lang.StringBuilder r5 = A.e.d(r0, r5, r2, r6, r2)
            r5.append(r7)
            java.lang.String r5 = r5.toString()
            r4.logAssumedSupport(r5)
            goto L52
        L41:
            java.lang.String r0 = "sizeAndRate.support, "
            java.lang.StringBuilder r5 = A.e.d(r0, r5, r2, r6, r2)
            r5.append(r7)
            java.lang.String r5 = r5.toString()
            r4.logNoSupport(r5)
            return r1
        L52:
            r4 = 1
            return r4
    }

    public java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = r0.name
            return r0
    }
}
