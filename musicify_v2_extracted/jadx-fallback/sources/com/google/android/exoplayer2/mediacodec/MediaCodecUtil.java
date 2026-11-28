package com.google.android.exoplayer2.mediacodec;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@android.annotation.SuppressLint({"InlinedApi"})
public final class MediaCodecUtil {
    private static final android.util.SparseIntArray AV1_LEVEL_NUMBER_TO_CONST = null;
    private static final android.util.SparseIntArray AVC_LEVEL_NUMBER_TO_CONST = null;
    private static final android.util.SparseIntArray AVC_PROFILE_NUMBER_TO_CONST = null;
    private static final java.lang.String CODEC_ID_AV01 = "av01";
    private static final java.lang.String CODEC_ID_AVC1 = "avc1";
    private static final java.lang.String CODEC_ID_AVC2 = "avc2";
    private static final java.lang.String CODEC_ID_HEV1 = "hev1";
    private static final java.lang.String CODEC_ID_HVC1 = "hvc1";
    private static final java.lang.String CODEC_ID_MP4A = "mp4a";
    private static final java.lang.String CODEC_ID_VP09 = "vp09";
    private static final java.util.Map<java.lang.String, java.lang.Integer> DOLBY_VISION_STRING_TO_LEVEL = null;
    private static final java.util.Map<java.lang.String, java.lang.Integer> DOLBY_VISION_STRING_TO_PROFILE = null;
    private static final java.util.Map<java.lang.String, java.lang.Integer> HEVC_CODEC_STRING_TO_PROFILE_LEVEL = null;
    private static final android.util.SparseIntArray MP4A_AUDIO_OBJECT_TYPE_TO_PROFILE = null;
    private static final java.util.regex.Pattern PROFILE_PATTERN = null;
    private static final java.lang.String TAG = "MediaCodecUtil";
    private static final android.util.SparseIntArray VP9_LEVEL_NUMBER_TO_CONST = null;
    private static final android.util.SparseIntArray VP9_PROFILE_NUMBER_TO_CONST = null;
    private static final java.util.HashMap<com.google.android.exoplayer2.mediacodec.MediaCodecUtil.CodecKey, java.util.List<com.google.android.exoplayer2.mediacodec.MediaCodecInfo>> decoderInfosCache = null;
    private static int maxH264DecodableFrameSize;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.mediacodec.MediaCodecUtil$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class AnonymousClass1 {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class CodecKey {
        public final java.lang.String mimeType;
        public final boolean secure;
        public final boolean tunneling;

        public CodecKey(java.lang.String r1, boolean r2, boolean r3) {
                r0 = this;
                r0.<init>()
                r0.mimeType = r1
                r0.secure = r2
                r0.tunneling = r3
                return
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                r1 = 0
                if (r5 == 0) goto L29
                java.lang.Class r2 = r5.getClass()
                java.lang.Class<com.google.android.exoplayer2.mediacodec.MediaCodecUtil$CodecKey> r3 = com.google.android.exoplayer2.mediacodec.MediaCodecUtil.CodecKey.class
                if (r2 == r3) goto L10
                goto L29
            L10:
                com.google.android.exoplayer2.mediacodec.MediaCodecUtil$CodecKey r5 = (com.google.android.exoplayer2.mediacodec.MediaCodecUtil.CodecKey) r5
                java.lang.String r2 = r4.mimeType
                java.lang.String r3 = r5.mimeType
                boolean r2 = android.text.TextUtils.equals(r2, r3)
                if (r2 == 0) goto L29
                boolean r2 = r4.secure
                boolean r3 = r5.secure
                if (r2 != r3) goto L29
                boolean r4 = r4.tunneling
                boolean r5 = r5.tunneling
                if (r4 != r5) goto L29
                return r0
            L29:
                return r1
        }

        public int hashCode() {
                r5 = this;
                java.lang.String r0 = r5.mimeType
                r1 = 31
                int r0 = J3.C.a(r1, r1, r0)
                boolean r2 = r5.secure
                r3 = 1237(0x4d5, float:1.733E-42)
                r4 = 1231(0x4cf, float:1.725E-42)
                if (r2 == 0) goto L12
                r2 = r4
                goto L13
            L12:
                r2 = r3
            L13:
                int r0 = r0 + r2
                int r0 = r0 * r1
                boolean r5 = r5.tunneling
                if (r5 == 0) goto L1a
                r3 = r4
            L1a:
                int r0 = r0 + r3
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class DecoderQueryException extends java.lang.Exception {
        private DecoderQueryException(java.lang.Throwable r2) {
                r1 = this;
                java.lang.String r0 = "Failed to query underlying media codecs"
                r1.<init>(r0, r2)
                return
        }

        public /* synthetic */ DecoderQueryException(java.lang.Throwable r1, com.google.android.exoplayer2.mediacodec.MediaCodecUtil.AnonymousClass1 r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface MediaCodecListCompat {
        int getCodecCount();

        android.media.MediaCodecInfo getCodecInfoAt(int r1);

        boolean isFeatureRequired(java.lang.String r1, java.lang.String r2, android.media.MediaCodecInfo.CodecCapabilities r3);

        boolean isFeatureSupported(java.lang.String r1, java.lang.String r2, android.media.MediaCodecInfo.CodecCapabilities r3);

        boolean secureDecodersExplicit();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class MediaCodecListCompatV16 implements com.google.android.exoplayer2.mediacodec.MediaCodecUtil.MediaCodecListCompat {
        private MediaCodecListCompatV16() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ MediaCodecListCompatV16(com.google.android.exoplayer2.mediacodec.MediaCodecUtil.AnonymousClass1 r1) {
                r0 = this;
                r0.<init>()
                return
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.MediaCodecListCompat
        public int getCodecCount() {
                r0 = this;
                int r0 = android.media.MediaCodecList.getCodecCount()
                return r0
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.MediaCodecListCompat
        public android.media.MediaCodecInfo getCodecInfoAt(int r1) {
                r0 = this;
                android.media.MediaCodecInfo r0 = android.media.MediaCodecList.getCodecInfoAt(r1)
                return r0
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.MediaCodecListCompat
        public boolean isFeatureRequired(java.lang.String r1, java.lang.String r2, android.media.MediaCodecInfo.CodecCapabilities r3) {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.MediaCodecListCompat
        public boolean isFeatureSupported(java.lang.String r1, java.lang.String r2, android.media.MediaCodecInfo.CodecCapabilities r3) {
                r0 = this;
                java.lang.String r0 = "secure-playback"
                boolean r0 = r0.equals(r1)
                if (r0 == 0) goto L12
                java.lang.String r0 = "video/avc"
                boolean r0 = r0.equals(r2)
                if (r0 == 0) goto L12
                r0 = 1
                return r0
            L12:
                r0 = 0
                return r0
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.MediaCodecListCompat
        public boolean secureDecodersExplicit() {
                r0 = this;
                r0 = 0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @android.annotation.TargetApi(21)
    public static final class MediaCodecListCompatV21 implements com.google.android.exoplayer2.mediacodec.MediaCodecUtil.MediaCodecListCompat {
        private final int codecKind;
        private android.media.MediaCodecInfo[] mediaCodecInfos;

        public MediaCodecListCompatV21(boolean r1, boolean r2) {
                r0 = this;
                r0.<init>()
                if (r1 != 0) goto La
                if (r2 == 0) goto L8
                goto La
            L8:
                r1 = 0
                goto Lb
            La:
                r1 = 1
            Lb:
                r0.codecKind = r1
                return
        }

        private void ensureMediaCodecInfosInitialized() {
                r2 = this;
                android.media.MediaCodecInfo[] r0 = r2.mediaCodecInfos
                if (r0 != 0) goto L11
                android.media.MediaCodecList r0 = new android.media.MediaCodecList
                int r1 = r2.codecKind
                r0.<init>(r1)
                android.media.MediaCodecInfo[] r0 = r0.getCodecInfos()
                r2.mediaCodecInfos = r0
            L11:
                return
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.MediaCodecListCompat
        public int getCodecCount() {
                r0 = this;
                r0.ensureMediaCodecInfosInitialized()
                android.media.MediaCodecInfo[] r0 = r0.mediaCodecInfos
                int r0 = r0.length
                return r0
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.MediaCodecListCompat
        public android.media.MediaCodecInfo getCodecInfoAt(int r1) {
                r0 = this;
                r0.ensureMediaCodecInfosInitialized()
                android.media.MediaCodecInfo[] r0 = r0.mediaCodecInfos
                r0 = r0[r1]
                return r0
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.MediaCodecListCompat
        public boolean isFeatureRequired(java.lang.String r1, java.lang.String r2, android.media.MediaCodecInfo.CodecCapabilities r3) {
                r0 = this;
                boolean r0 = r3.isFeatureRequired(r1)
                return r0
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.MediaCodecListCompat
        public boolean isFeatureSupported(java.lang.String r1, java.lang.String r2, android.media.MediaCodecInfo.CodecCapabilities r3) {
                r0 = this;
                boolean r0 = r3.isFeatureSupported(r1)
                return r0
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.MediaCodecListCompat
        public boolean secureDecodersExplicit() {
                r0 = this;
                r0 = 1
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface ScoreProvider<T> {
        int getScore(T r1);
    }

    static {
            java.lang.String r0 = "^\\D?(\\d+)$"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.android.exoplayer2.mediacodec.MediaCodecUtil.PROFILE_PATTERN = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            com.google.android.exoplayer2.mediacodec.MediaCodecUtil.decoderInfosCache = r0
            r0 = -1
            com.google.android.exoplayer2.mediacodec.MediaCodecUtil.maxH264DecodableFrameSize = r0
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            com.google.android.exoplayer2.mediacodec.MediaCodecUtil.AVC_PROFILE_NUMBER_TO_CONST = r0
            r1 = 66
            r2 = 1
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            r0.put(r1, r2)
            r1 = 77
            r4 = 2
            java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
            r0.put(r1, r4)
            r1 = 88
            r6 = 4
            java.lang.Integer r7 = java.lang.Integer.valueOf(r6)
            r0.put(r1, r6)
            r1 = 100
            r8 = 8
            java.lang.Integer r9 = java.lang.Integer.valueOf(r8)
            r0.put(r1, r8)
            r1 = 110(0x6e, float:1.54E-43)
            r10 = 16
            java.lang.Integer r11 = java.lang.Integer.valueOf(r10)
            r0.put(r1, r10)
            r1 = 122(0x7a, float:1.71E-43)
            r12 = 32
            java.lang.Integer r13 = java.lang.Integer.valueOf(r12)
            r0.put(r1, r12)
            r1 = 244(0xf4, float:3.42E-43)
            r14 = 64
            java.lang.Integer r15 = java.lang.Integer.valueOf(r14)
            r0.put(r1, r14)
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            com.google.android.exoplayer2.mediacodec.MediaCodecUtil.AVC_LEVEL_NUMBER_TO_CONST = r0
            r1 = 10
            r0.put(r1, r2)
            r1 = 11
            r0.put(r1, r6)
            r1 = 12
            r0.put(r1, r8)
            r1 = 13
            r0.put(r1, r10)
            r1 = 20
            r0.put(r1, r12)
            r10 = 21
            r0.put(r10, r14)
            r14 = 22
            r10 = 128(0x80, float:1.8E-43)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r10)
            r0.put(r14, r10)
            r14 = 30
            r10 = 256(0x100, float:3.59E-43)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r10)
            r0.put(r14, r10)
            r14 = 31
            r10 = 512(0x200, float:7.17E-43)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r10)
            r0.put(r14, r10)
            r14 = 1024(0x400, float:1.435E-42)
            r0.put(r12, r14)
            r16 = r14
            r14 = 40
            r10 = 2048(0x800, float:2.87E-42)
            r0.put(r14, r10)
            r14 = 41
            r10 = 4096(0x1000, float:5.74E-42)
            r0.put(r14, r10)
            r14 = 42
            r10 = 8192(0x2000, float:1.148E-41)
            r0.put(r14, r10)
            r14 = 50
            r10 = 16384(0x4000, float:2.2959E-41)
            r0.put(r14, r10)
            r14 = 51
            r10 = 32768(0x8000, float:4.5918E-41)
            r0.put(r14, r10)
            r14 = 52
            r10 = 65536(0x10000, float:9.1835E-41)
            r0.put(r14, r10)
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            com.google.android.exoplayer2.mediacodec.MediaCodecUtil.VP9_PROFILE_NUMBER_TO_CONST = r0
            r10 = 0
            r0.put(r10, r2)
            r0.put(r2, r4)
            r10 = 4
            r0.put(r4, r10)
            r14 = 3
            r12 = 8
            r0.put(r14, r12)
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            com.google.android.exoplayer2.mediacodec.MediaCodecUtil.VP9_LEVEL_NUMBER_TO_CONST = r0
            r14 = 10
            r0.put(r14, r2)
            r14 = 11
            r0.put(r14, r4)
            r14 = 20
            r0.put(r14, r10)
            r10 = 21
            r0.put(r10, r12)
            r10 = 30
            r12 = 16
            r0.put(r10, r12)
            r10 = 31
            r12 = 32
            r0.put(r10, r12)
            r10 = 40
            r12 = 64
            r0.put(r10, r12)
            r10 = 41
            r12 = 128(0x80, float:1.8E-43)
            r0.put(r10, r12)
            r10 = 50
            r12 = 256(0x100, float:3.59E-43)
            r0.put(r10, r12)
            r10 = 51
            r12 = 512(0x200, float:7.17E-43)
            r0.put(r10, r12)
            r10 = 60
            r12 = 2048(0x800, float:2.87E-42)
            r0.put(r10, r12)
            r10 = 61
            r12 = 4096(0x1000, float:5.74E-42)
            r0.put(r10, r12)
            r10 = 62
            r12 = 8192(0x2000, float:1.148E-41)
            r0.put(r10, r12)
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            com.google.android.exoplayer2.mediacodec.MediaCodecUtil.HEVC_CODEC_STRING_TO_PROFILE_LEVEL = r0
            java.lang.String r10 = "L30"
            r0.put(r10, r3)
            java.lang.String r10 = "L60"
            r0.put(r10, r7)
            java.lang.String r10 = "L63"
            r0.put(r10, r11)
            java.lang.String r10 = "L90"
            r0.put(r10, r15)
            java.lang.String r10 = "L93"
            r0.put(r10, r8)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r16)
            java.lang.String r12 = "L120"
            r0.put(r12, r10)
            java.lang.String r10 = "L123"
            java.lang.String r12 = "L150"
            r4 = 16384(0x4000, float:2.2959E-41)
            r14 = 4096(0x1000, float:5.74E-42)
            F9.k.d(r14, r0, r10, r4, r12)
            r4 = 65536(0x10000, float:9.1835E-41)
            java.lang.String r10 = "L153"
            r12 = 262144(0x40000, float:3.67342E-40)
            java.lang.String r14 = "L156"
            F9.k.d(r4, r0, r10, r12, r14)
            r4 = 1048576(0x100000, float:1.469368E-39)
            java.lang.String r10 = "L180"
            r12 = 4194304(0x400000, float:5.877472E-39)
            java.lang.String r14 = "L183"
            F9.k.d(r4, r0, r10, r12, r14)
            r4 = 16777216(0x1000000, float:2.3509887E-38)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.String r10 = "L186"
            r0.put(r10, r4)
            java.lang.String r4 = "H30"
            r0.put(r4, r5)
            java.lang.String r4 = "H60"
            r0.put(r4, r9)
            java.lang.String r4 = "H63"
            r0.put(r4, r13)
            java.lang.String r4 = "H90"
            r0.put(r4, r1)
            java.lang.String r4 = "H93"
            r0.put(r4, r6)
            r17 = 2048(0x800, float:2.87E-42)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r17)
            java.lang.String r10 = "H120"
            r0.put(r10, r4)
            java.lang.String r4 = "H123"
            java.lang.String r10 = "H150"
            r12 = 8192(0x2000, float:1.148E-41)
            r14 = 32768(0x8000, float:4.5918E-41)
            F9.k.d(r12, r0, r4, r14, r10)
            r4 = 131072(0x20000, float:1.83671E-40)
            java.lang.String r10 = "H153"
            r12 = 524288(0x80000, float:7.34684E-40)
            java.lang.String r14 = "H156"
            F9.k.d(r4, r0, r10, r12, r14)
            r4 = 2097152(0x200000, float:2.938736E-39)
            java.lang.String r10 = "H180"
            r12 = 8388608(0x800000, float:1.1754944E-38)
            java.lang.String r14 = "H183"
            F9.k.d(r4, r0, r10, r12, r14)
            r4 = 33554432(0x2000000, float:9.403955E-38)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.String r10 = "H186"
            r0.put(r10, r4)
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DOLBY_VISION_STRING_TO_PROFILE = r0
            java.lang.String r4 = "00"
            r0.put(r4, r3)
            java.lang.String r4 = "01"
            r0.put(r4, r5)
            java.lang.String r4 = "02"
            r0.put(r4, r7)
            java.lang.String r4 = "03"
            r0.put(r4, r9)
            java.lang.String r4 = "04"
            r0.put(r4, r11)
            java.lang.String r4 = "05"
            r0.put(r4, r13)
            java.lang.String r4 = "06"
            r0.put(r4, r15)
            java.lang.String r4 = "07"
            r0.put(r4, r1)
            java.lang.String r4 = "08"
            r0.put(r4, r8)
            java.lang.String r4 = "09"
            r0.put(r4, r6)
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DOLBY_VISION_STRING_TO_LEVEL = r0
            java.lang.String r4 = "01"
            r0.put(r4, r3)
            java.lang.String r3 = "02"
            r0.put(r3, r5)
            java.lang.String r3 = "03"
            r0.put(r3, r7)
            java.lang.String r3 = "04"
            r0.put(r3, r9)
            java.lang.String r3 = "05"
            r0.put(r3, r11)
            java.lang.String r3 = "06"
            r0.put(r3, r13)
            java.lang.String r3 = "07"
            r0.put(r3, r15)
            java.lang.String r3 = "08"
            r0.put(r3, r1)
            java.lang.String r1 = "09"
            r0.put(r1, r8)
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            com.google.android.exoplayer2.mediacodec.MediaCodecUtil.AV1_LEVEL_NUMBER_TO_CONST = r0
            r1 = 0
            r0.put(r1, r2)
            r1 = 2
            r0.put(r2, r1)
            r10 = 4
            r0.put(r1, r10)
            r1 = 3
            r12 = 8
            r0.put(r1, r12)
            r1 = 16
            r0.put(r10, r1)
            r1 = 5
            r3 = 32
            r0.put(r1, r3)
            r1 = 6
            r3 = 64
            r0.put(r1, r3)
            r1 = 7
            r3 = 128(0x80, float:1.8E-43)
            r0.put(r1, r3)
            r1 = 256(0x100, float:3.59E-43)
            r0.put(r12, r1)
            r1 = 9
            r12 = 512(0x200, float:7.17E-43)
            r0.put(r1, r12)
            r1 = r16
            r14 = 10
            r0.put(r14, r1)
            r12 = 2048(0x800, float:2.87E-42)
            r14 = 11
            r0.put(r14, r12)
            r1 = 12
            r12 = 4096(0x1000, float:5.74E-42)
            r0.put(r1, r12)
            r1 = 13
            r12 = 8192(0x2000, float:1.148E-41)
            r0.put(r1, r12)
            r1 = 14
            r4 = 16384(0x4000, float:2.2959E-41)
            r0.put(r1, r4)
            r1 = 15
            r14 = 32768(0x8000, float:4.5918E-41)
            r0.put(r1, r14)
            r1 = 65536(0x10000, float:9.1835E-41)
            r12 = 16
            r0.put(r12, r1)
            r1 = 17
            r3 = 131072(0x20000, float:1.83671E-40)
            r0.put(r1, r3)
            r1 = 18
            r3 = 262144(0x40000, float:3.67342E-40)
            r0.put(r1, r3)
            r1 = 19
            r3 = 524288(0x80000, float:7.34684E-40)
            r0.put(r1, r3)
            r1 = 1048576(0x100000, float:1.469368E-39)
            r14 = 20
            r0.put(r14, r1)
            r1 = 2097152(0x200000, float:2.938736E-39)
            r10 = 21
            r0.put(r10, r1)
            r1 = 22
            r3 = 4194304(0x400000, float:5.877472E-39)
            r0.put(r1, r3)
            r1 = 23
            r3 = 8388608(0x800000, float:1.1754944E-38)
            r0.put(r1, r3)
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            com.google.android.exoplayer2.mediacodec.MediaCodecUtil.MP4A_AUDIO_OBJECT_TYPE_TO_PROFILE = r0
            r0.put(r2, r2)
            r1 = 2
            r0.put(r1, r1)
            r1 = 3
            r0.put(r1, r1)
            r10 = 4
            r0.put(r10, r10)
            r1 = 5
            r2 = 5
            r0.put(r1, r2)
            r1 = 6
            r2 = 6
            r0.put(r1, r2)
            r1 = 17
            r2 = 17
            r0.put(r1, r2)
            r14 = 20
            r0.put(r14, r14)
            r1 = 23
            r2 = 23
            r0.put(r1, r2)
            r1 = 29
            r2 = 29
            r0.put(r1, r2)
            r1 = 39
            r2 = 39
            r0.put(r1, r2)
            r1 = 42
            r0.put(r1, r1)
            return
    }

    private MediaCodecUtil() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ int a(com.google.android.exoplayer2.mediacodec.MediaCodecUtil.ScoreProvider r0, java.lang.Object r1, java.lang.Object r2) {
            int r0 = lambda$sortByScore$3(r0, r1, r2)
            return r0
    }

    private static void applyWorkarounds(java.lang.String r11, java.util.List<com.google.android.exoplayer2.mediacodec.MediaCodecInfo> r12) {
            java.lang.String r0 = "audio/raw"
            boolean r11 = r0.equals(r11)
            r0 = 1
            r1 = 0
            if (r11 == 0) goto L4b
            int r11 = com.google.android.exoplayer2.util.Util.SDK_INT
            r2 = 26
            if (r11 >= r2) goto L43
            java.lang.String r11 = com.google.android.exoplayer2.util.Util.DEVICE
            java.lang.String r2 = "R9"
            boolean r11 = r11.equals(r2)
            if (r11 == 0) goto L43
            int r11 = r12.size()
            if (r11 != r0) goto L43
            java.lang.Object r11 = r12.get(r1)
            com.google.android.exoplayer2.mediacodec.MediaCodecInfo r11 = (com.google.android.exoplayer2.mediacodec.MediaCodecInfo) r11
            java.lang.String r11 = r11.name
            java.lang.String r2 = "OMX.MTK.AUDIO.DECODER.RAW"
            boolean r11 = r11.equals(r2)
            if (r11 == 0) goto L43
            r9 = 0
            r10 = 0
            java.lang.String r2 = "OMX.google.raw.decoder"
            java.lang.String r3 = "audio/raw"
            java.lang.String r4 = "audio/raw"
            r5 = 0
            r6 = 0
            r7 = 1
            r8 = 0
            com.google.android.exoplayer2.mediacodec.MediaCodecInfo r11 = com.google.android.exoplayer2.mediacodec.MediaCodecInfo.newInstance(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r12.add(r11)
        L43:
            com.google.android.exoplayer2.mediacodec.b r11 = new com.google.android.exoplayer2.mediacodec.b
            r11.<init>()
            sortByScore(r12, r11)
        L4b:
            int r11 = com.google.android.exoplayer2.util.Util.SDK_INT
            r2 = 21
            if (r11 >= r2) goto L7f
            int r2 = r12.size()
            if (r2 <= r0) goto L7f
            java.lang.Object r2 = r12.get(r1)
            com.google.android.exoplayer2.mediacodec.MediaCodecInfo r2 = (com.google.android.exoplayer2.mediacodec.MediaCodecInfo) r2
            java.lang.String r2 = r2.name
            java.lang.String r3 = "OMX.SEC.mp3.dec"
            boolean r3 = r3.equals(r2)
            if (r3 != 0) goto L77
            java.lang.String r3 = "OMX.SEC.MP3.Decoder"
            boolean r3 = r3.equals(r2)
            if (r3 != 0) goto L77
            java.lang.String r3 = "OMX.brcm.audio.mp3.decoder"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L7f
        L77:
            com.google.android.exoplayer2.mediacodec.c r2 = new com.google.android.exoplayer2.mediacodec.c
            r2.<init>()
            sortByScore(r12, r2)
        L7f:
            r2 = 30
            if (r11 >= r2) goto La2
            int r11 = r12.size()
            if (r11 <= r0) goto La2
            java.lang.Object r11 = r12.get(r1)
            com.google.android.exoplayer2.mediacodec.MediaCodecInfo r11 = (com.google.android.exoplayer2.mediacodec.MediaCodecInfo) r11
            java.lang.String r11 = r11.name
            java.lang.String r0 = "OMX.qti.audio.decoder.flac"
            boolean r11 = r0.equals(r11)
            if (r11 == 0) goto La2
            java.lang.Object r11 = r12.remove(r1)
            com.google.android.exoplayer2.mediacodec.MediaCodecInfo r11 = (com.google.android.exoplayer2.mediacodec.MediaCodecInfo) r11
            r12.add(r11)
        La2:
            return
    }

    private static int avcLevelToMaxFrameSize(int r1) {
            r0 = 1
            if (r1 == r0) goto L2b
            r0 = 2
            if (r1 == r0) goto L2b
            switch(r1) {
                case 8: goto L27;
                case 16: goto L27;
                case 32: goto L27;
                case 64: goto L23;
                case 128: goto L1f;
                case 256: goto L1f;
                case 512: goto L1b;
                case 1024: goto L18;
                case 2048: goto L15;
                case 4096: goto L15;
                case 8192: goto L12;
                case 16384: goto Le;
                case 32768: goto Lb;
                case 65536: goto Lb;
                default: goto L9;
            }
        L9:
            r1 = -1
            return r1
        Lb:
            r1 = 9437184(0x900000, float:1.3224311E-38)
            return r1
        Le:
            r1 = 5652480(0x564000, float:7.920812E-39)
            return r1
        L12:
            r1 = 2228224(0x220000, float:3.122407E-39)
            return r1
        L15:
            r1 = 2097152(0x200000, float:2.938736E-39)
            return r1
        L18:
            r1 = 1310720(0x140000, float:1.83671E-39)
            return r1
        L1b:
            r1 = 921600(0xe1000, float:1.291437E-39)
            return r1
        L1f:
            r1 = 414720(0x65400, float:5.81146E-40)
            return r1
        L23:
            r1 = 202752(0x31800, float:2.84116E-40)
            return r1
        L27:
            r1 = 101376(0x18c00, float:1.42058E-40)
            return r1
        L2b:
            r1 = 25344(0x6300, float:3.5515E-41)
            return r1
    }

    public static /* synthetic */ int b(com.google.android.exoplayer2.mediacodec.MediaCodecInfo r0) {
            int r0 = lambda$applyWorkarounds$1(r0)
            return r0
    }

    public static /* synthetic */ int c(com.google.android.exoplayer2.mediacodec.MediaCodecInfo r0) {
            int r0 = lambda$applyWorkarounds$2(r0)
            return r0
    }

    private static boolean codecNeedsDisableAdaptationWorkaround(java.lang.String r2) {
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r1 = 22
            if (r0 > r1) goto L2a
            java.lang.String r0 = com.google.android.exoplayer2.util.Util.MODEL
            java.lang.String r1 = "ODROID-XU3"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L18
            java.lang.String r1 = "Nexus 10"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L2a
        L18:
            java.lang.String r0 = "OMX.Exynos.AVC.Decoder"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L28
            java.lang.String r0 = "OMX.Exynos.AVC.Decoder.secure"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L2a
        L28:
            r2 = 1
            return r2
        L2a:
            r2 = 0
            return r2
    }

    public static /* synthetic */ int d(com.google.android.exoplayer2.Format r0, com.google.android.exoplayer2.mediacodec.MediaCodecInfo r1) {
            int r0 = lambda$getDecoderInfosSortedByFormatSupport$0(r0, r1)
            return r0
    }

    private static android.util.Pair<java.lang.Integer, java.lang.Integer> getAacCodecProfileAndLevel(java.lang.String r5, java.lang.String[] r6) {
            int r0 = r6.length
            r1 = 3
            r2 = 0
            java.lang.String r3 = "Ignoring malformed MP4A codec string: "
            java.lang.String r4 = "MediaCodecUtil"
            if (r0 == r1) goto Ld
            C3.C0993k.i(r3, r5, r4)
            return r2
        Ld:
            r0 = 1
            r0 = r6[r0]     // Catch: java.lang.NumberFormatException -> L41
            r1 = 16
            int r0 = java.lang.Integer.parseInt(r0, r1)     // Catch: java.lang.NumberFormatException -> L41
            java.lang.String r0 = com.google.android.exoplayer2.util.MimeTypes.getMimeTypeFromMp4ObjectType(r0)     // Catch: java.lang.NumberFormatException -> L41
            java.lang.String r1 = "audio/mp4a-latm"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.NumberFormatException -> L41
            if (r0 == 0) goto L44
            r0 = 2
            r6 = r6[r0]     // Catch: java.lang.NumberFormatException -> L41
            int r6 = java.lang.Integer.parseInt(r6)     // Catch: java.lang.NumberFormatException -> L41
            android.util.SparseIntArray r0 = com.google.android.exoplayer2.mediacodec.MediaCodecUtil.MP4A_AUDIO_OBJECT_TYPE_TO_PROFILE     // Catch: java.lang.NumberFormatException -> L41
            r1 = -1
            int r6 = r0.get(r6, r1)     // Catch: java.lang.NumberFormatException -> L41
            if (r6 == r1) goto L44
            android.util.Pair r0 = new android.util.Pair     // Catch: java.lang.NumberFormatException -> L41
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch: java.lang.NumberFormatException -> L41
            r1 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.NumberFormatException -> L41
            r0.<init>(r6, r1)     // Catch: java.lang.NumberFormatException -> L41
            return r0
        L41:
            C3.C0993k.i(r3, r5, r4)
        L44:
            return r2
    }

    public static java.lang.String getAlternativeCodecMimeType(com.google.android.exoplayer2.Format r2) {
            java.lang.String r0 = r2.sampleMimeType
            java.lang.String r1 = "audio/eac3-joc"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto Ld
            java.lang.String r2 = "audio/eac3"
            return r2
        Ld:
            java.lang.String r0 = "video/dolby-vision"
            java.lang.String r1 = r2.sampleMimeType
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L3f
            android.util.Pair r2 = getCodecProfileAndLevel(r2)
            if (r2 == 0) goto L3f
            java.lang.Object r2 = r2.first
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r0 = 16
            if (r2 == r0) goto L3c
            r0 = 256(0x100, float:3.59E-43)
            if (r2 != r0) goto L2e
            goto L3c
        L2e:
            r0 = 512(0x200, float:7.17E-43)
            if (r2 != r0) goto L35
            java.lang.String r2 = "video/avc"
            return r2
        L35:
            r0 = 1024(0x400, float:1.435E-42)
            if (r2 != r0) goto L3f
            java.lang.String r2 = "video/av01"
            return r2
        L3c:
            java.lang.String r2 = "video/hevc"
            return r2
        L3f:
            r2 = 0
            return r2
    }

    private static android.util.Pair<java.lang.Integer, java.lang.Integer> getAv1ProfileAndLevel(java.lang.String r8, java.lang.String[] r9, com.google.android.exoplayer2.video.ColorInfo r10) {
            int r0 = r9.length
            r1 = 4
            java.lang.String r2 = "Ignoring malformed AV1 codec string: "
            r3 = 0
            java.lang.String r4 = "MediaCodecUtil"
            if (r0 >= r1) goto Ld
            C3.C0993k.i(r2, r8, r4)
            return r3
        Ld:
            r0 = 1
            r1 = r9[r0]     // Catch: java.lang.NumberFormatException -> L6f
            int r1 = java.lang.Integer.parseInt(r1)     // Catch: java.lang.NumberFormatException -> L6f
            r5 = 2
            r6 = r9[r5]     // Catch: java.lang.NumberFormatException -> L6f
            r7 = 0
            java.lang.String r6 = r6.substring(r7, r5)     // Catch: java.lang.NumberFormatException -> L6f
            int r6 = java.lang.Integer.parseInt(r6)     // Catch: java.lang.NumberFormatException -> L6f
            r7 = 3
            r9 = r9[r7]     // Catch: java.lang.NumberFormatException -> L6f
            int r8 = java.lang.Integer.parseInt(r9)     // Catch: java.lang.NumberFormatException -> L6f
            if (r1 == 0) goto L2f
            java.lang.String r8 = "Unknown AV1 profile: "
            J3.C1344j.g(r1, r8, r4)
            return r3
        L2f:
            r9 = 8
            if (r8 == r9) goto L3d
            r1 = 10
            if (r8 == r1) goto L3d
            java.lang.String r9 = "Unknown AV1 bit depth: "
            J3.C1344j.g(r8, r9, r4)
            return r3
        L3d:
            if (r8 != r9) goto L40
            goto L52
        L40:
            if (r10 == 0) goto L51
            byte[] r8 = r10.hdrStaticInfo
            if (r8 != 0) goto L4e
            int r8 = r10.colorTransfer
            r9 = 7
            if (r8 == r9) goto L4e
            r9 = 6
            if (r8 != r9) goto L51
        L4e:
            r0 = 4096(0x1000, float:5.74E-42)
            goto L52
        L51:
            r0 = r5
        L52:
            android.util.SparseIntArray r8 = com.google.android.exoplayer2.mediacodec.MediaCodecUtil.AV1_LEVEL_NUMBER_TO_CONST
            r9 = -1
            int r8 = r8.get(r6, r9)
            if (r8 != r9) goto L61
            java.lang.String r8 = "Unknown AV1 level: "
            J3.C1344j.g(r6, r8, r4)
            return r3
        L61:
            android.util.Pair r9 = new android.util.Pair
            java.lang.Integer r10 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            r9.<init>(r10, r8)
            return r9
        L6f:
            C3.C0993k.i(r2, r8, r4)
            return r3
    }

    private static android.util.Pair<java.lang.Integer, java.lang.Integer> getAvcProfileAndLevel(java.lang.String r7, java.lang.String[] r8) {
            int r0 = r8.length
            r1 = 0
            java.lang.String r2 = "MediaCodecUtil"
            java.lang.String r3 = "Ignoring malformed AVC codec string: "
            r4 = 2
            if (r0 >= r4) goto Ld
            C3.C0993k.i(r3, r7, r2)
            return r1
        Ld:
            r0 = 1
            r5 = r8[r0]     // Catch: java.lang.NumberFormatException -> L7c
            int r5 = r5.length()     // Catch: java.lang.NumberFormatException -> L7c
            r6 = 6
            if (r5 != r6) goto L30
            r5 = r8[r0]     // Catch: java.lang.NumberFormatException -> L7c
            r6 = 0
            java.lang.String r4 = r5.substring(r6, r4)     // Catch: java.lang.NumberFormatException -> L7c
            r5 = 16
            int r4 = java.lang.Integer.parseInt(r4, r5)     // Catch: java.lang.NumberFormatException -> L7c
            r8 = r8[r0]     // Catch: java.lang.NumberFormatException -> L7c
            r0 = 4
            java.lang.String r8 = r8.substring(r0)     // Catch: java.lang.NumberFormatException -> L7c
            int r7 = java.lang.Integer.parseInt(r8, r5)     // Catch: java.lang.NumberFormatException -> L7c
            goto L41
        L30:
            int r5 = r8.length     // Catch: java.lang.NumberFormatException -> L7c
            r6 = 3
            if (r5 < r6) goto L6c
            r0 = r8[r0]     // Catch: java.lang.NumberFormatException -> L7c
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.NumberFormatException -> L7c
            r8 = r8[r4]     // Catch: java.lang.NumberFormatException -> L7c
            int r7 = java.lang.Integer.parseInt(r8)     // Catch: java.lang.NumberFormatException -> L7c
            r4 = r0
        L41:
            android.util.SparseIntArray r8 = com.google.android.exoplayer2.mediacodec.MediaCodecUtil.AVC_PROFILE_NUMBER_TO_CONST
            r0 = -1
            int r8 = r8.get(r4, r0)
            if (r8 != r0) goto L50
            java.lang.String r7 = "Unknown AVC profile: "
            J3.C1344j.g(r4, r7, r2)
            return r1
        L50:
            android.util.SparseIntArray r3 = com.google.android.exoplayer2.mediacodec.MediaCodecUtil.AVC_LEVEL_NUMBER_TO_CONST
            int r3 = r3.get(r7, r0)
            if (r3 != r0) goto L5e
            java.lang.String r8 = "Unknown AVC level: "
            J3.C1344j.g(r7, r8, r2)
            return r1
        L5e:
            android.util.Pair r7 = new android.util.Pair
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r7.<init>(r8, r0)
            return r7
        L6c:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.NumberFormatException -> L7c
            r8.<init>(r3)     // Catch: java.lang.NumberFormatException -> L7c
            r8.append(r7)     // Catch: java.lang.NumberFormatException -> L7c
            java.lang.String r8 = r8.toString()     // Catch: java.lang.NumberFormatException -> L7c
            com.google.android.exoplayer2.util.Log.w(r2, r8)     // Catch: java.lang.NumberFormatException -> L7c
            return r1
        L7c:
            C3.C0993k.i(r3, r7, r2)
            return r1
    }

    private static java.lang.String getCodecMimeType(android.media.MediaCodecInfo r4, java.lang.String r5, boolean r6, java.lang.String r7) {
            boolean r6 = isCodecUsableDecoder(r4, r5, r6, r7)
            r0 = 0
            if (r6 != 0) goto L8
            return r0
        L8:
            java.lang.String[] r4 = r4.getSupportedTypes()
            int r6 = r4.length
            r1 = 0
        Le:
            if (r1 >= r6) goto L1c
            r2 = r4[r1]
            boolean r3 = r2.equalsIgnoreCase(r7)
            if (r3 == 0) goto L19
            return r2
        L19:
            int r1 = r1 + 1
            goto Le
        L1c:
            java.lang.String r4 = "video/dolby-vision"
            boolean r4 = r7.equals(r4)
            if (r4 == 0) goto L42
            java.lang.String r4 = "OMX.MS.HEVCDV.Decoder"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L2f
            java.lang.String r4 = "video/hevcdv"
            return r4
        L2f:
            java.lang.String r4 = "OMX.RTK.video.decoder"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L3f
            java.lang.String r4 = "OMX.realtek.video.decoder.tunneled"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L68
        L3f:
            java.lang.String r4 = "video/dv_hevc"
            return r4
        L42:
            java.lang.String r4 = "audio/alac"
            boolean r4 = r7.equals(r4)
            if (r4 == 0) goto L55
            java.lang.String r4 = "OMX.lge.alac.decoder"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L55
            java.lang.String r4 = "audio/x-lg-alac"
            return r4
        L55:
            java.lang.String r4 = "audio/flac"
            boolean r4 = r7.equals(r4)
            if (r4 == 0) goto L68
            java.lang.String r4 = "OMX.lge.flac.decoder"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L68
            java.lang.String r4 = "audio/x-lg-flac"
            return r4
        L68:
            return r0
    }

    public static android.util.Pair<java.lang.Integer, java.lang.Integer> getCodecProfileAndLevel(com.google.android.exoplayer2.Format r6) {
            r0 = 0
            java.lang.String r1 = r6.codecs
            r2 = 0
            if (r1 != 0) goto L7
            return r2
        L7:
            java.lang.String r3 = "\\."
            java.lang.String[] r1 = r1.split(r3)
            java.lang.String r3 = "video/dolby-vision"
            java.lang.String r4 = r6.sampleMimeType
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L1e
            java.lang.String r6 = r6.codecs
            android.util.Pair r6 = getDolbyVisionProfileAndLevel(r6, r1)
            return r6
        L1e:
            r3 = r1[r0]
            r3.getClass()
            r4 = -1
            int r5 = r3.hashCode()
            switch(r5) {
                case 3004662: goto L6f;
                case 3006243: goto L64;
                case 3006244: goto L59;
                case 3199032: goto L4e;
                case 3214780: goto L43;
                case 3356560: goto L38;
                case 3624515: goto L2d;
                default: goto L2b;
            }
        L2b:
            r0 = r4
            goto L78
        L2d:
            java.lang.String r0 = "vp09"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L36
            goto L2b
        L36:
            r0 = 6
            goto L78
        L38:
            java.lang.String r0 = "mp4a"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L41
            goto L2b
        L41:
            r0 = 5
            goto L78
        L43:
            java.lang.String r0 = "hvc1"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L4c
            goto L2b
        L4c:
            r0 = 4
            goto L78
        L4e:
            java.lang.String r0 = "hev1"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L57
            goto L2b
        L57:
            r0 = 3
            goto L78
        L59:
            java.lang.String r0 = "avc2"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L62
            goto L2b
        L62:
            r0 = 2
            goto L78
        L64:
            java.lang.String r0 = "avc1"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L6d
            goto L2b
        L6d:
            r0 = 1
            goto L78
        L6f:
            java.lang.String r5 = "av01"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L78
            goto L2b
        L78:
            switch(r0) {
                case 0: goto L98;
                case 1: goto L91;
                case 2: goto L91;
                case 3: goto L8a;
                case 4: goto L8a;
                case 5: goto L83;
                case 6: goto L7c;
                default: goto L7b;
            }
        L7b:
            return r2
        L7c:
            java.lang.String r6 = r6.codecs
            android.util.Pair r6 = getVp9ProfileAndLevel(r6, r1)
            return r6
        L83:
            java.lang.String r6 = r6.codecs
            android.util.Pair r6 = getAacCodecProfileAndLevel(r6, r1)
            return r6
        L8a:
            java.lang.String r6 = r6.codecs
            android.util.Pair r6 = getHevcProfileAndLevel(r6, r1)
            return r6
        L91:
            java.lang.String r6 = r6.codecs
            android.util.Pair r6 = getAvcProfileAndLevel(r6, r1)
            return r6
        L98:
            java.lang.String r0 = r6.codecs
            com.google.android.exoplayer2.video.ColorInfo r6 = r6.colorInfo
            android.util.Pair r6 = getAv1ProfileAndLevel(r0, r1, r6)
            return r6
    }

    public static com.google.android.exoplayer2.mediacodec.MediaCodecInfo getDecoderInfo(java.lang.String r0, boolean r1, boolean r2) throws com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException {
            java.util.List r0 = getDecoderInfos(r0, r1, r2)
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto Lc
            r0 = 0
            return r0
        Lc:
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            com.google.android.exoplayer2.mediacodec.MediaCodecInfo r0 = (com.google.android.exoplayer2.mediacodec.MediaCodecInfo) r0
            return r0
    }

    public static synchronized java.util.List<com.google.android.exoplayer2.mediacodec.MediaCodecInfo> getDecoderInfos(java.lang.String r8, boolean r9, boolean r10) throws com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException {
            java.lang.String r0 = "MediaCodecList API didn't list secure decoder for: "
            java.lang.Class<com.google.android.exoplayer2.mediacodec.MediaCodecUtil> r1 = com.google.android.exoplayer2.mediacodec.MediaCodecUtil.class
            monitor-enter(r1)
            com.google.android.exoplayer2.mediacodec.MediaCodecUtil$CodecKey r2 = new com.google.android.exoplayer2.mediacodec.MediaCodecUtil$CodecKey     // Catch: java.lang.Throwable -> L23
            r2.<init>(r8, r9, r10)     // Catch: java.lang.Throwable -> L23
            java.util.HashMap<com.google.android.exoplayer2.mediacodec.MediaCodecUtil$CodecKey, java.util.List<com.google.android.exoplayer2.mediacodec.MediaCodecInfo>> r3 = com.google.android.exoplayer2.mediacodec.MediaCodecUtil.decoderInfosCache     // Catch: java.lang.Throwable -> L23
            java.lang.Object r4 = r3.get(r2)     // Catch: java.lang.Throwable -> L23
            java.util.List r4 = (java.util.List) r4     // Catch: java.lang.Throwable -> L23
            if (r4 == 0) goto L16
            monitor-exit(r1)
            return r4
        L16:
            int r4 = com.google.android.exoplayer2.util.Util.SDK_INT     // Catch: java.lang.Throwable -> L23
            r5 = 0
            r6 = 21
            if (r4 < r6) goto L25
            com.google.android.exoplayer2.mediacodec.MediaCodecUtil$MediaCodecListCompatV21 r7 = new com.google.android.exoplayer2.mediacodec.MediaCodecUtil$MediaCodecListCompatV21     // Catch: java.lang.Throwable -> L23
            r7.<init>(r9, r10)     // Catch: java.lang.Throwable -> L23
            goto L2a
        L23:
            r8 = move-exception
            goto L79
        L25:
            com.google.android.exoplayer2.mediacodec.MediaCodecUtil$MediaCodecListCompatV16 r7 = new com.google.android.exoplayer2.mediacodec.MediaCodecUtil$MediaCodecListCompatV16     // Catch: java.lang.Throwable -> L23
            r7.<init>(r5)     // Catch: java.lang.Throwable -> L23
        L2a:
            java.util.ArrayList r10 = getDecoderInfosInternal(r2, r7)     // Catch: java.lang.Throwable -> L23
            if (r9 == 0) goto L6d
            boolean r9 = r10.isEmpty()     // Catch: java.lang.Throwable -> L23
            if (r9 == 0) goto L6d
            if (r6 > r4) goto L6d
            r9 = 23
            if (r4 > r9) goto L6d
            com.google.android.exoplayer2.mediacodec.MediaCodecUtil$MediaCodecListCompatV16 r9 = new com.google.android.exoplayer2.mediacodec.MediaCodecUtil$MediaCodecListCompatV16     // Catch: java.lang.Throwable -> L23
            r9.<init>(r5)     // Catch: java.lang.Throwable -> L23
            java.util.ArrayList r10 = getDecoderInfosInternal(r2, r9)     // Catch: java.lang.Throwable -> L23
            boolean r9 = r10.isEmpty()     // Catch: java.lang.Throwable -> L23
            if (r9 != 0) goto L6d
            java.lang.String r9 = "MediaCodecUtil"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L23
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L23
            r4.append(r8)     // Catch: java.lang.Throwable -> L23
            java.lang.String r0 = ". Assuming: "
            r4.append(r0)     // Catch: java.lang.Throwable -> L23
            r0 = 0
            java.lang.Object r0 = r10.get(r0)     // Catch: java.lang.Throwable -> L23
            com.google.android.exoplayer2.mediacodec.MediaCodecInfo r0 = (com.google.android.exoplayer2.mediacodec.MediaCodecInfo) r0     // Catch: java.lang.Throwable -> L23
            java.lang.String r0 = r0.name     // Catch: java.lang.Throwable -> L23
            r4.append(r0)     // Catch: java.lang.Throwable -> L23
            java.lang.String r0 = r4.toString()     // Catch: java.lang.Throwable -> L23
            com.google.android.exoplayer2.util.Log.w(r9, r0)     // Catch: java.lang.Throwable -> L23
        L6d:
            applyWorkarounds(r8, r10)     // Catch: java.lang.Throwable -> L23
            java.util.List r8 = java.util.Collections.unmodifiableList(r10)     // Catch: java.lang.Throwable -> L23
            r3.put(r2, r8)     // Catch: java.lang.Throwable -> L23
            monitor-exit(r1)
            return r8
        L79:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L23
            throw r8
    }

    private static java.util.ArrayList<com.google.android.exoplayer2.mediacodec.MediaCodecInfo> getDecoderInfosInternal(com.google.android.exoplayer2.mediacodec.MediaCodecUtil.CodecKey r19, com.google.android.exoplayer2.mediacodec.MediaCodecUtil.MediaCodecListCompat r20) throws com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException {
            r1 = r19
            r2 = r20
            java.lang.String r3 = "secure-playback"
            java.lang.String r4 = "tunneled-playback"
            java.util.ArrayList r5 = new java.util.ArrayList     // Catch: java.lang.Exception -> L13a
            r5.<init>()     // Catch: java.lang.Exception -> L13a
            java.lang.String r7 = r1.mimeType     // Catch: java.lang.Exception -> L13a
            int r15 = r2.getCodecCount()     // Catch: java.lang.Exception -> L13a
            boolean r6 = r2.secureDecodersExplicit()     // Catch: java.lang.Exception -> L13a
            r0 = 0
            r8 = r0
        L19:
            if (r8 >= r15) goto L139
            android.media.MediaCodecInfo r0 = r2.getCodecInfoAt(r8)     // Catch: java.lang.Exception -> L13a
            java.lang.String r9 = r0.getName()     // Catch: java.lang.Exception -> L13a
            r10 = r8
            java.lang.String r8 = getCodecMimeType(r0, r9, r6, r7)     // Catch: java.lang.Exception -> L13a
            if (r8 != 0) goto L30
            r16 = r6
            r17 = r10
            goto L10f
        L30:
            r11 = r6
            r6 = r9
            android.media.MediaCodecInfo$CodecCapabilities r9 = r0.getCapabilitiesForType(r8)     // Catch: java.lang.Exception -> Le2
            boolean r12 = r2.isFeatureSupported(r4, r8, r9)     // Catch: java.lang.Exception -> Le2
            boolean r13 = r2.isFeatureRequired(r4, r8, r9)     // Catch: java.lang.Exception -> Le2
            boolean r14 = r1.tunneling     // Catch: java.lang.Exception -> Le2
            if (r14 != 0) goto L44
            if (r13 != 0) goto L48
        L44:
            if (r14 == 0) goto L4e
            if (r12 != 0) goto L4e
        L48:
            r17 = r10
            r16 = r11
            goto L10f
        L4e:
            boolean r12 = r2.isFeatureSupported(r3, r8, r9)     // Catch: java.lang.Exception -> Le2
            boolean r13 = r2.isFeatureRequired(r3, r8, r9)     // Catch: java.lang.Exception -> Le2
            boolean r14 = r1.secure     // Catch: java.lang.Exception -> Le2
            if (r14 != 0) goto L5c
            if (r13 != 0) goto L48
        L5c:
            if (r14 == 0) goto L61
            if (r12 != 0) goto L61
            goto L48
        L61:
            r13 = r10
            boolean r10 = isHardwareAccelerated(r0)     // Catch: java.lang.Exception -> Ldb
            r14 = r11
            boolean r11 = isSoftwareOnly(r0)     // Catch: java.lang.Exception -> Ld6
            boolean r0 = isVendor(r0)     // Catch: java.lang.Exception -> Ld6
            r16 = r13
            boolean r13 = codecNeedsDisableAdaptationWorkaround(r6)     // Catch: java.lang.Exception -> L80
            if (r14 == 0) goto L88
            r17 = r0
            boolean r0 = r1.secure     // Catch: java.lang.Exception -> L80
            if (r0 == r12) goto L7e
            goto L8a
        L7e:
            r12 = r14
            goto L91
        L80:
            r0 = move-exception
            r1 = r6
            r17 = r16
        L84:
            r16 = r14
            goto Le8
        L88:
            r17 = r0
        L8a:
            if (r14 != 0) goto La6
            boolean r0 = r1.secure     // Catch: java.lang.Exception -> Lae
            if (r0 != 0) goto La6
            goto L7e
        L91:
            r14 = 0
            r18 = r16
            r16 = r12
            r12 = r17
            r17 = r18
            com.google.android.exoplayer2.mediacodec.MediaCodecInfo r0 = com.google.android.exoplayer2.mediacodec.MediaCodecInfo.newInstance(r6, r7, r8, r9, r10, r11, r12, r13, r14)     // Catch: java.lang.Exception -> La3
            r5.add(r0)     // Catch: java.lang.Exception -> La3
            goto L10f
        La3:
            r0 = move-exception
        La4:
            r1 = r6
            goto Le8
        La6:
            r0 = r12
            r12 = r17
            r17 = r16
            r16 = r14
            goto Lb4
        Lae:
            r0 = move-exception
            r17 = r16
            r16 = r14
            goto La4
        Lb4:
            if (r16 != 0) goto L10f
            if (r0 == 0) goto L10f
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> La3
            r0.<init>()     // Catch: java.lang.Exception -> La3
            r0.append(r6)     // Catch: java.lang.Exception -> La3
            java.lang.String r14 = ".secure"
            r0.append(r14)     // Catch: java.lang.Exception -> La3
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Exception -> La3
            r14 = 1
            r1 = r6
            r6 = r0
            com.google.android.exoplayer2.mediacodec.MediaCodecInfo r0 = com.google.android.exoplayer2.mediacodec.MediaCodecInfo.newInstance(r6, r7, r8, r9, r10, r11, r12, r13, r14)     // Catch: java.lang.Exception -> Ld4
            r5.add(r0)     // Catch: java.lang.Exception -> Ld4
            goto L139
        Ld4:
            r0 = move-exception
            goto Le8
        Ld6:
            r0 = move-exception
            r1 = r6
            r17 = r13
            goto L84
        Ldb:
            r0 = move-exception
            r1 = r6
            r16 = r11
            r17 = r13
            goto Le8
        Le2:
            r0 = move-exception
            r1 = r6
            r17 = r10
            r16 = r11
        Le8:
            int r6 = com.google.android.exoplayer2.util.Util.SDK_INT     // Catch: java.lang.Exception -> L13a
            r9 = 23
            java.lang.String r10 = "MediaCodecUtil"
            if (r6 > r9) goto L117
            boolean r6 = r5.isEmpty()     // Catch: java.lang.Exception -> L13a
            if (r6 != 0) goto L117
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L13a
            r0.<init>()     // Catch: java.lang.Exception -> L13a
            java.lang.String r6 = "Skipping codec "
            r0.append(r6)     // Catch: java.lang.Exception -> L13a
            r0.append(r1)     // Catch: java.lang.Exception -> L13a
            java.lang.String r1 = " (failed to query capabilities)"
            r0.append(r1)     // Catch: java.lang.Exception -> L13a
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Exception -> L13a
            com.google.android.exoplayer2.util.Log.e(r10, r0)     // Catch: java.lang.Exception -> L13a
        L10f:
            int r8 = r17 + 1
            r1 = r19
            r6 = r16
            goto L19
        L117:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L13a
            r2.<init>()     // Catch: java.lang.Exception -> L13a
            java.lang.String r3 = "Failed to query codec "
            r2.append(r3)     // Catch: java.lang.Exception -> L13a
            r2.append(r1)     // Catch: java.lang.Exception -> L13a
            java.lang.String r1 = " ("
            r2.append(r1)     // Catch: java.lang.Exception -> L13a
            r2.append(r8)     // Catch: java.lang.Exception -> L13a
            java.lang.String r1 = ")"
            r2.append(r1)     // Catch: java.lang.Exception -> L13a
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> L13a
            com.google.android.exoplayer2.util.Log.e(r10, r1)     // Catch: java.lang.Exception -> L13a
            throw r0     // Catch: java.lang.Exception -> L13a
        L139:
            return r5
        L13a:
            r0 = move-exception
            com.google.android.exoplayer2.mediacodec.MediaCodecUtil$DecoderQueryException r1 = new com.google.android.exoplayer2.mediacodec.MediaCodecUtil$DecoderQueryException
            r2 = 0
            r1.<init>(r0, r2)
            throw r1
    }

    public static java.util.List<com.google.android.exoplayer2.mediacodec.MediaCodecInfo> getDecoderInfosSortedByFormatSupport(java.util.List<com.google.android.exoplayer2.mediacodec.MediaCodecInfo> r1, com.google.android.exoplayer2.Format r2) {
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r1)
            com.google.android.exoplayer2.mediacodec.d r1 = new com.google.android.exoplayer2.mediacodec.d
            r1.<init>(r2)
            sortByScore(r0, r1)
            return r0
    }

    private static android.util.Pair<java.lang.Integer, java.lang.Integer> getDolbyVisionProfileAndLevel(java.lang.String r6, java.lang.String[] r7) {
            int r0 = r7.length
            r1 = 3
            java.lang.String r2 = "Ignoring malformed Dolby Vision codec string: "
            r3 = 0
            java.lang.String r4 = "MediaCodecUtil"
            if (r0 >= r1) goto Ld
            C3.C0993k.i(r2, r6, r4)
            return r3
        Ld:
            java.util.regex.Pattern r0 = com.google.android.exoplayer2.mediacodec.MediaCodecUtil.PROFILE_PATTERN
            r1 = 1
            r5 = r7[r1]
            java.util.regex.Matcher r0 = r0.matcher(r5)
            boolean r5 = r0.matches()
            if (r5 != 0) goto L20
            C3.C0993k.i(r2, r6, r4)
            return r3
        L20:
            java.lang.String r6 = r0.group(r1)
            java.util.Map<java.lang.String, java.lang.Integer> r0 = com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DOLBY_VISION_STRING_TO_PROFILE
            java.lang.Object r0 = r0.get(r6)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 != 0) goto L34
            java.lang.String r7 = "Unknown Dolby Vision profile string: "
            C3.C0993k.i(r7, r6, r4)
            return r3
        L34:
            r6 = 2
            r6 = r7[r6]
            java.util.Map<java.lang.String, java.lang.Integer> r7 = com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DOLBY_VISION_STRING_TO_LEVEL
            java.lang.Object r7 = r7.get(r6)
            java.lang.Integer r7 = (java.lang.Integer) r7
            if (r7 != 0) goto L47
            java.lang.String r7 = "Unknown Dolby Vision level string: "
            C3.C0993k.i(r7, r6, r4)
            return r3
        L47:
            android.util.Pair r6 = new android.util.Pair
            r6.<init>(r0, r7)
            return r6
    }

    private static android.util.Pair<java.lang.Integer, java.lang.Integer> getHevcProfileAndLevel(java.lang.String r6, java.lang.String[] r7) {
            int r0 = r7.length
            r1 = 4
            java.lang.String r2 = "Ignoring malformed HEVC codec string: "
            r3 = 0
            java.lang.String r4 = "MediaCodecUtil"
            if (r0 >= r1) goto Ld
            C3.C0993k.i(r2, r6, r4)
            return r3
        Ld:
            java.util.regex.Pattern r0 = com.google.android.exoplayer2.mediacodec.MediaCodecUtil.PROFILE_PATTERN
            r1 = 1
            r5 = r7[r1]
            java.util.regex.Matcher r0 = r0.matcher(r5)
            boolean r5 = r0.matches()
            if (r5 != 0) goto L20
            C3.C0993k.i(r2, r6, r4)
            return r3
        L20:
            java.lang.String r6 = r0.group(r1)
            java.lang.String r0 = "1"
            boolean r0 = r0.equals(r6)
            if (r0 == 0) goto L2d
            goto L36
        L2d:
            java.lang.String r0 = "2"
            boolean r0 = r0.equals(r6)
            if (r0 == 0) goto L53
            r1 = 2
        L36:
            r6 = 3
            r6 = r7[r6]
            java.util.Map<java.lang.String, java.lang.Integer> r7 = com.google.android.exoplayer2.mediacodec.MediaCodecUtil.HEVC_CODEC_STRING_TO_PROFILE_LEVEL
            java.lang.Object r7 = r7.get(r6)
            java.lang.Integer r7 = (java.lang.Integer) r7
            if (r7 != 0) goto L49
            java.lang.String r7 = "Unknown HEVC level string: "
            C3.C0993k.i(r7, r6, r4)
            return r3
        L49:
            android.util.Pair r6 = new android.util.Pair
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            r6.<init>(r0, r7)
            return r6
        L53:
            java.lang.String r7 = "Unknown HEVC profile string: "
            C3.C0993k.i(r7, r6, r4)
            return r3
    }

    public static com.google.android.exoplayer2.mediacodec.MediaCodecInfo getPassthroughDecoderInfo() throws com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException {
            java.lang.String r0 = "audio/raw"
            r1 = 0
            com.google.android.exoplayer2.mediacodec.MediaCodecInfo r0 = getDecoderInfo(r0, r1, r1)
            if (r0 != 0) goto Lb
            r0 = 0
            return r0
        Lb:
            java.lang.String r0 = r0.name
            com.google.android.exoplayer2.mediacodec.MediaCodecInfo r0 = com.google.android.exoplayer2.mediacodec.MediaCodecInfo.newPassthroughInstance(r0)
            return r0
    }

    private static android.util.Pair<java.lang.Integer, java.lang.Integer> getVp9ProfileAndLevel(java.lang.String r5, java.lang.String[] r6) {
            int r0 = r6.length
            r1 = 3
            java.lang.String r2 = "Ignoring malformed VP9 codec string: "
            r3 = 0
            java.lang.String r4 = "MediaCodecUtil"
            if (r0 >= r1) goto Ld
            C3.C0993k.i(r2, r5, r4)
            return r3
        Ld:
            r0 = 1
            r0 = r6[r0]     // Catch: java.lang.NumberFormatException -> L46
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.NumberFormatException -> L46
            r1 = 2
            r6 = r6[r1]     // Catch: java.lang.NumberFormatException -> L46
            int r5 = java.lang.Integer.parseInt(r6)     // Catch: java.lang.NumberFormatException -> L46
            android.util.SparseIntArray r6 = com.google.android.exoplayer2.mediacodec.MediaCodecUtil.VP9_PROFILE_NUMBER_TO_CONST
            r1 = -1
            int r6 = r6.get(r0, r1)
            if (r6 != r1) goto L2a
            java.lang.String r5 = "Unknown VP9 profile: "
            J3.C1344j.g(r0, r5, r4)
            return r3
        L2a:
            android.util.SparseIntArray r0 = com.google.android.exoplayer2.mediacodec.MediaCodecUtil.VP9_LEVEL_NUMBER_TO_CONST
            int r0 = r0.get(r5, r1)
            if (r0 != r1) goto L38
            java.lang.String r6 = "Unknown VP9 level: "
            J3.C1344j.g(r5, r6, r4)
            return r3
        L38:
            android.util.Pair r5 = new android.util.Pair
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r5.<init>(r6, r0)
            return r5
        L46:
            C3.C0993k.i(r2, r5, r4)
            return r3
    }

    private static boolean isCodecUsableDecoder(android.media.MediaCodecInfo r4, java.lang.String r5, boolean r6, java.lang.String r7) {
            boolean r4 = r4.isEncoder()
            r0 = 0
            if (r4 != 0) goto L1d5
            if (r6 != 0) goto L13
            java.lang.String r4 = ".secure"
            boolean r4 = r5.endsWith(r4)
            if (r4 == 0) goto L13
            goto L1d5
        L13:
            int r4 = com.google.android.exoplayer2.util.Util.SDK_INT
            r6 = 21
            if (r4 >= r6) goto L4a
            java.lang.String r6 = "CIPAACDecoder"
            boolean r6 = r6.equals(r5)
            if (r6 != 0) goto L49
            java.lang.String r6 = "CIPMP3Decoder"
            boolean r6 = r6.equals(r5)
            if (r6 != 0) goto L49
            java.lang.String r6 = "CIPVorbisDecoder"
            boolean r6 = r6.equals(r5)
            if (r6 != 0) goto L49
            java.lang.String r6 = "CIPAMRNBDecoder"
            boolean r6 = r6.equals(r5)
            if (r6 != 0) goto L49
            java.lang.String r6 = "AACDecoder"
            boolean r6 = r6.equals(r5)
            if (r6 != 0) goto L49
            java.lang.String r6 = "MP3Decoder"
            boolean r6 = r6.equals(r5)
            if (r6 == 0) goto L4a
        L49:
            return r0
        L4a:
            r6 = 18
            if (r4 >= r6) goto L73
            java.lang.String r6 = "OMX.MTK.AUDIO.DECODER.AAC"
            boolean r6 = r6.equals(r5)
            if (r6 == 0) goto L73
            java.lang.String r6 = com.google.android.exoplayer2.util.Util.DEVICE
            java.lang.String r1 = "a70"
            boolean r1 = r1.equals(r6)
            if (r1 != 0) goto L72
            java.lang.String r1 = "Xiaomi"
            java.lang.String r2 = com.google.android.exoplayer2.util.Util.MANUFACTURER
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L73
            java.lang.String r1 = "HM"
            boolean r6 = r6.startsWith(r1)
            if (r6 == 0) goto L73
        L72:
            return r0
        L73:
            r6 = 16
            if (r4 != r6) goto Le2
            java.lang.String r1 = "OMX.qcom.audio.decoder.mp3"
            boolean r1 = r1.equals(r5)
            if (r1 == 0) goto Le2
            java.lang.String r1 = com.google.android.exoplayer2.util.Util.DEVICE
            java.lang.String r2 = "dlxu"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto Le1
            java.lang.String r2 = "protou"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto Le1
            java.lang.String r2 = "ville"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto Le1
            java.lang.String r2 = "villeplus"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto Le1
            java.lang.String r2 = "villec2"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto Le1
            java.lang.String r2 = "gee"
            boolean r2 = r1.startsWith(r2)
            if (r2 != 0) goto Le1
            java.lang.String r2 = "C6602"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto Le1
            java.lang.String r2 = "C6603"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto Le1
            java.lang.String r2 = "C6606"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto Le1
            java.lang.String r2 = "C6616"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto Le1
            java.lang.String r2 = "L36h"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto Le1
            java.lang.String r2 = "SO-02E"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto Le2
        Le1:
            return r0
        Le2:
            if (r4 != r6) goto L10f
            java.lang.String r6 = "OMX.qcom.audio.decoder.aac"
            boolean r6 = r6.equals(r5)
            if (r6 == 0) goto L10f
            java.lang.String r6 = com.google.android.exoplayer2.util.Util.DEVICE
            java.lang.String r1 = "C1504"
            boolean r1 = r1.equals(r6)
            if (r1 != 0) goto L10e
            java.lang.String r1 = "C1505"
            boolean r1 = r1.equals(r6)
            if (r1 != 0) goto L10e
            java.lang.String r1 = "C1604"
            boolean r1 = r1.equals(r6)
            if (r1 != 0) goto L10e
            java.lang.String r1 = "C1605"
            boolean r6 = r1.equals(r6)
            if (r6 == 0) goto L10f
        L10e:
            return r0
        L10f:
            r6 = 24
            java.lang.String r1 = "samsung"
            if (r4 >= r6) goto L170
            java.lang.String r6 = "OMX.SEC.aac.dec"
            boolean r6 = r6.equals(r5)
            if (r6 != 0) goto L125
            java.lang.String r6 = "OMX.Exynos.AAC.Decoder"
            boolean r6 = r6.equals(r5)
            if (r6 == 0) goto L170
        L125:
            java.lang.String r6 = com.google.android.exoplayer2.util.Util.MANUFACTURER
            boolean r6 = r1.equals(r6)
            if (r6 == 0) goto L170
            java.lang.String r6 = com.google.android.exoplayer2.util.Util.DEVICE
            java.lang.String r2 = "zeroflte"
            boolean r2 = r6.startsWith(r2)
            if (r2 != 0) goto L16f
            java.lang.String r2 = "zerolte"
            boolean r2 = r6.startsWith(r2)
            if (r2 != 0) goto L16f
            java.lang.String r2 = "zenlte"
            boolean r2 = r6.startsWith(r2)
            if (r2 != 0) goto L16f
            java.lang.String r2 = "SC-05G"
            boolean r2 = r2.equals(r6)
            if (r2 != 0) goto L16f
            java.lang.String r2 = "marinelteatt"
            boolean r2 = r2.equals(r6)
            if (r2 != 0) goto L16f
            java.lang.String r2 = "404SC"
            boolean r2 = r2.equals(r6)
            if (r2 != 0) goto L16f
            java.lang.String r2 = "SC-04G"
            boolean r2 = r2.equals(r6)
            if (r2 != 0) goto L16f
            java.lang.String r2 = "SCV31"
            boolean r6 = r2.equals(r6)
            if (r6 == 0) goto L170
        L16f:
            return r0
        L170:
            java.lang.String r6 = "jflte"
            r2 = 19
            if (r4 > r2) goto L1af
            java.lang.String r3 = "OMX.SEC.vp8.dec"
            boolean r3 = r3.equals(r5)
            if (r3 == 0) goto L1af
            java.lang.String r3 = com.google.android.exoplayer2.util.Util.MANUFACTURER
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L1af
            java.lang.String r1 = com.google.android.exoplayer2.util.Util.DEVICE
            java.lang.String r3 = "d2"
            boolean r3 = r1.startsWith(r3)
            if (r3 != 0) goto L1ae
            java.lang.String r3 = "serrano"
            boolean r3 = r1.startsWith(r3)
            if (r3 != 0) goto L1ae
            boolean r3 = r1.startsWith(r6)
            if (r3 != 0) goto L1ae
            java.lang.String r3 = "santos"
            boolean r3 = r1.startsWith(r3)
            if (r3 != 0) goto L1ae
            java.lang.String r3 = "t0"
            boolean r1 = r1.startsWith(r3)
            if (r1 == 0) goto L1af
        L1ae:
            return r0
        L1af:
            if (r4 > r2) goto L1c2
            java.lang.String r4 = com.google.android.exoplayer2.util.Util.DEVICE
            boolean r4 = r4.startsWith(r6)
            if (r4 == 0) goto L1c2
            java.lang.String r4 = "OMX.qcom.video.decoder.vp8"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L1c2
            return r0
        L1c2:
            java.lang.String r4 = "audio/eac3-joc"
            boolean r4 = r4.equals(r7)
            if (r4 == 0) goto L1d3
            java.lang.String r4 = "OMX.MTK.AUDIO.DECODER.DSPAC3"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L1d3
            return r0
        L1d3:
            r4 = 1
            return r4
        L1d5:
            return r0
    }

    private static boolean isHardwareAccelerated(android.media.MediaCodecInfo r2) {
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r1 = 29
            if (r0 < r1) goto Lb
            boolean r2 = isHardwareAcceleratedV29(r2)
            return r2
        Lb:
            boolean r2 = isSoftwareOnly(r2)
            r2 = r2 ^ 1
            return r2
    }

    @android.annotation.TargetApi(29)
    private static boolean isHardwareAcceleratedV29(android.media.MediaCodecInfo r0) {
            boolean r0 = r0.isHardwareAccelerated()
            return r0
    }

    private static boolean isSoftwareOnly(android.media.MediaCodecInfo r2) {
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r1 = 29
            if (r0 < r1) goto Lb
            boolean r2 = isSoftwareOnlyV29(r2)
            return r2
        Lb:
            java.lang.String r2 = r2.getName()
            java.lang.String r2 = com.google.android.exoplayer2.util.Util.toLowerInvariant(r2)
            java.lang.String r0 = "arc."
            boolean r0 = r2.startsWith(r0)
            r1 = 0
            if (r0 == 0) goto L1d
            return r1
        L1d:
            java.lang.String r0 = "omx.google."
            boolean r0 = r2.startsWith(r0)
            if (r0 != 0) goto L67
            java.lang.String r0 = "omx.ffmpeg."
            boolean r0 = r2.startsWith(r0)
            if (r0 != 0) goto L67
            java.lang.String r0 = "omx.sec."
            boolean r0 = r2.startsWith(r0)
            if (r0 == 0) goto L3d
            java.lang.String r0 = ".sw."
            boolean r0 = r2.contains(r0)
            if (r0 != 0) goto L67
        L3d:
            java.lang.String r0 = "omx.qcom.video.decoder.hevcswvdec"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L67
            java.lang.String r0 = "c2.android."
            boolean r0 = r2.startsWith(r0)
            if (r0 != 0) goto L67
            java.lang.String r0 = "c2.google."
            boolean r0 = r2.startsWith(r0)
            if (r0 != 0) goto L67
            java.lang.String r0 = "omx."
            boolean r0 = r2.startsWith(r0)
            if (r0 != 0) goto L66
            java.lang.String r0 = "c2."
            boolean r2 = r2.startsWith(r0)
            if (r2 != 0) goto L66
            goto L67
        L66:
            return r1
        L67:
            r2 = 1
            return r2
    }

    @android.annotation.TargetApi(29)
    private static boolean isSoftwareOnlyV29(android.media.MediaCodecInfo r0) {
            boolean r0 = r0.isSoftwareOnly()
            return r0
    }

    private static boolean isVendor(android.media.MediaCodecInfo r2) {
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r1 = 29
            if (r0 < r1) goto Lb
            boolean r2 = isVendorV29(r2)
            return r2
        Lb:
            java.lang.String r2 = r2.getName()
            java.lang.String r2 = com.google.android.exoplayer2.util.Util.toLowerInvariant(r2)
            java.lang.String r0 = "omx.google."
            boolean r0 = r2.startsWith(r0)
            if (r0 != 0) goto L2d
            java.lang.String r0 = "c2.android."
            boolean r0 = r2.startsWith(r0)
            if (r0 != 0) goto L2d
            java.lang.String r0 = "c2.google."
            boolean r2 = r2.startsWith(r0)
            if (r2 != 0) goto L2d
            r2 = 1
            return r2
        L2d:
            r2 = 0
            return r2
    }

    @android.annotation.TargetApi(29)
    private static boolean isVendorV29(android.media.MediaCodecInfo r0) {
            boolean r0 = r0.isVendor()
            return r0
    }

    private static /* synthetic */ int lambda$applyWorkarounds$1(com.google.android.exoplayer2.mediacodec.MediaCodecInfo r2) {
            java.lang.String r2 = r2.name
            java.lang.String r0 = "OMX.google"
            boolean r0 = r2.startsWith(r0)
            if (r0 != 0) goto L25
            java.lang.String r0 = "c2.android"
            boolean r0 = r2.startsWith(r0)
            if (r0 == 0) goto L13
            goto L25
        L13:
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r1 = 26
            if (r0 >= r1) goto L23
            java.lang.String r0 = "OMX.MTK.AUDIO.DECODER.RAW"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L23
            r2 = -1
            return r2
        L23:
            r2 = 0
            return r2
        L25:
            r2 = 1
            return r2
    }

    private static /* synthetic */ int lambda$applyWorkarounds$2(com.google.android.exoplayer2.mediacodec.MediaCodecInfo r1) {
            java.lang.String r1 = r1.name
            java.lang.String r0 = "OMX.google"
            boolean r1 = r1.startsWith(r0)
            return r1
    }

    private static /* synthetic */ int lambda$getDecoderInfosSortedByFormatSupport$0(com.google.android.exoplayer2.Format r0, com.google.android.exoplayer2.mediacodec.MediaCodecInfo r1) {
            boolean r0 = r1.isFormatSupported(r0)     // Catch: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException -> L5
            return r0
        L5:
            r0 = -1
            return r0
    }

    private static /* synthetic */ int lambda$sortByScore$3(com.google.android.exoplayer2.mediacodec.MediaCodecUtil.ScoreProvider r0, java.lang.Object r1, java.lang.Object r2) {
            int r2 = r0.getScore(r2)
            int r0 = r0.getScore(r1)
            int r2 = r2 - r0
            return r2
    }

    public static int maxH264DecodableFrameSize() throws com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException {
            int r0 = com.google.android.exoplayer2.mediacodec.MediaCodecUtil.maxH264DecodableFrameSize
            r1 = -1
            if (r0 != r1) goto L38
            java.lang.String r0 = "video/avc"
            r1 = 0
            com.google.android.exoplayer2.mediacodec.MediaCodecInfo r0 = getDecoderInfo(r0, r1, r1)
            if (r0 == 0) goto L36
            android.media.MediaCodecInfo$CodecProfileLevel[] r0 = r0.getProfileLevels()
            int r2 = r0.length
            r3 = r1
        L14:
            if (r1 >= r2) goto L25
            r4 = r0[r1]
            int r4 = r4.level
            int r4 = avcLevelToMaxFrameSize(r4)
            int r3 = java.lang.Math.max(r4, r3)
            int r1 = r1 + 1
            goto L14
        L25:
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r1 = 21
            if (r0 < r1) goto L2f
            r0 = 345600(0x54600, float:4.84289E-40)
            goto L32
        L2f:
            r0 = 172800(0x2a300, float:2.42144E-40)
        L32:
            int r1 = java.lang.Math.max(r3, r0)
        L36:
            com.google.android.exoplayer2.mediacodec.MediaCodecUtil.maxH264DecodableFrameSize = r1
        L38:
            int r0 = com.google.android.exoplayer2.mediacodec.MediaCodecUtil.maxH264DecodableFrameSize
            return r0
    }

    private static <T> void sortByScore(java.util.List<T> r1, com.google.android.exoplayer2.mediacodec.MediaCodecUtil.ScoreProvider<T> r2) {
            com.google.android.exoplayer2.mediacodec.a r0 = new com.google.android.exoplayer2.mediacodec.a
            r0.<init>(r2)
            java.util.Collections.sort(r1, r0)
            return
    }

    public static void warmDecoderInfoCache(java.lang.String r0, boolean r1, boolean r2) {
            getDecoderInfos(r0, r1, r2)     // Catch: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException -> L4
            return
        L4:
            r0 = move-exception
            java.lang.String r1 = "MediaCodecUtil"
            java.lang.String r2 = "Codec warming failed"
            com.google.android.exoplayer2.util.Log.e(r1, r2, r0)
            return
    }
}
