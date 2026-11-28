package com.google.android.exoplayer2.util;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class MimeTypes {
    public static final java.lang.String APPLICATION_CAMERA_MOTION = "application/x-camera-motion";
    public static final java.lang.String APPLICATION_CEA608 = "application/cea-608";
    public static final java.lang.String APPLICATION_CEA708 = "application/cea-708";
    public static final java.lang.String APPLICATION_DVBSUBS = "application/dvbsubs";
    public static final java.lang.String APPLICATION_EMSG = "application/x-emsg";
    public static final java.lang.String APPLICATION_EXIF = "application/x-exif";
    public static final java.lang.String APPLICATION_ICY = "application/x-icy";
    public static final java.lang.String APPLICATION_ID3 = "application/id3";
    public static final java.lang.String APPLICATION_M3U8 = "application/x-mpegURL";
    public static final java.lang.String APPLICATION_MP4 = "application/mp4";
    public static final java.lang.String APPLICATION_MP4CEA608 = "application/x-mp4-cea-608";
    public static final java.lang.String APPLICATION_MP4VTT = "application/x-mp4-vtt";
    public static final java.lang.String APPLICATION_MPD = "application/dash+xml";
    public static final java.lang.String APPLICATION_PGS = "application/pgs";
    public static final java.lang.String APPLICATION_RAWCC = "application/x-rawcc";
    public static final java.lang.String APPLICATION_SCTE35 = "application/x-scte35";
    public static final java.lang.String APPLICATION_SS = "application/vnd.ms-sstr+xml";
    public static final java.lang.String APPLICATION_SUBRIP = "application/x-subrip";
    public static final java.lang.String APPLICATION_TTML = "application/ttml+xml";
    public static final java.lang.String APPLICATION_TX3G = "application/x-quicktime-tx3g";
    public static final java.lang.String APPLICATION_VOBSUB = "application/vobsub";
    public static final java.lang.String APPLICATION_WEBM = "application/webm";
    public static final java.lang.String AUDIO_AAC = "audio/mp4a-latm";
    public static final java.lang.String AUDIO_AC3 = "audio/ac3";
    public static final java.lang.String AUDIO_AC4 = "audio/ac4";
    public static final java.lang.String AUDIO_ALAC = "audio/alac";
    public static final java.lang.String AUDIO_ALAW = "audio/g711-alaw";
    public static final java.lang.String AUDIO_AMR_NB = "audio/3gpp";
    public static final java.lang.String AUDIO_AMR_WB = "audio/amr-wb";
    public static final java.lang.String AUDIO_DTS = "audio/vnd.dts";
    public static final java.lang.String AUDIO_DTS_EXPRESS = "audio/vnd.dts.hd;profile=lbr";
    public static final java.lang.String AUDIO_DTS_HD = "audio/vnd.dts.hd";
    public static final java.lang.String AUDIO_E_AC3 = "audio/eac3";
    public static final java.lang.String AUDIO_E_AC3_JOC = "audio/eac3-joc";
    public static final java.lang.String AUDIO_FLAC = "audio/flac";
    public static final java.lang.String AUDIO_MLAW = "audio/g711-mlaw";
    public static final java.lang.String AUDIO_MP4 = "audio/mp4";
    public static final java.lang.String AUDIO_MPEG = "audio/mpeg";
    public static final java.lang.String AUDIO_MPEG_L1 = "audio/mpeg-L1";
    public static final java.lang.String AUDIO_MPEG_L2 = "audio/mpeg-L2";
    public static final java.lang.String AUDIO_MSGSM = "audio/gsm";
    public static final java.lang.String AUDIO_OPUS = "audio/opus";
    public static final java.lang.String AUDIO_RAW = "audio/raw";
    public static final java.lang.String AUDIO_TRUEHD = "audio/true-hd";
    public static final java.lang.String AUDIO_UNKNOWN = "audio/x-unknown";
    public static final java.lang.String AUDIO_VORBIS = "audio/vorbis";
    public static final java.lang.String AUDIO_WEBM = "audio/webm";
    public static final java.lang.String BASE_TYPE_APPLICATION = "application";
    public static final java.lang.String BASE_TYPE_AUDIO = "audio";
    public static final java.lang.String BASE_TYPE_TEXT = "text";
    public static final java.lang.String BASE_TYPE_VIDEO = "video";
    public static final java.lang.String TEXT_SSA = "text/x-ssa";
    public static final java.lang.String TEXT_VTT = "text/vtt";
    public static final java.lang.String VIDEO_AV1 = "video/av01";
    public static final java.lang.String VIDEO_DIVX = "video/divx";
    public static final java.lang.String VIDEO_DOLBY_VISION = "video/dolby-vision";
    public static final java.lang.String VIDEO_H263 = "video/3gpp";
    public static final java.lang.String VIDEO_H264 = "video/avc";
    public static final java.lang.String VIDEO_H265 = "video/hevc";
    public static final java.lang.String VIDEO_MP4 = "video/mp4";
    public static final java.lang.String VIDEO_MP4V = "video/mp4v-es";
    public static final java.lang.String VIDEO_MPEG = "video/mpeg";
    public static final java.lang.String VIDEO_MPEG2 = "video/mpeg2";
    public static final java.lang.String VIDEO_UNKNOWN = "video/x-unknown";
    public static final java.lang.String VIDEO_VC1 = "video/wvc1";
    public static final java.lang.String VIDEO_VP8 = "video/x-vnd.on2.vp8";
    public static final java.lang.String VIDEO_VP9 = "video/x-vnd.on2.vp9";
    public static final java.lang.String VIDEO_WEBM = "video/webm";
    private static final java.util.ArrayList<com.google.android.exoplayer2.util.MimeTypes.CustomMimeType> customMimeTypes = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class CustomMimeType {
        public final java.lang.String codecPrefix;
        public final java.lang.String mimeType;
        public final int trackType;

        public CustomMimeType(java.lang.String r1, java.lang.String r2, int r3) {
                r0 = this;
                r0.<init>()
                r0.mimeType = r1
                r0.codecPrefix = r2
                r0.trackType = r3
                return
        }
    }

    static {
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.google.android.exoplayer2.util.MimeTypes.customMimeTypes = r0
            return
    }

    private MimeTypes() {
            r0 = this;
            r0.<init>()
            return
    }

    public static boolean allSamplesAreSyncSamples(java.lang.String r4) {
            r0 = 1
            r1 = 0
            if (r4 != 0) goto L5
            return r1
        L5:
            r2 = -1
            int r3 = r4.hashCode()
            switch(r3) {
                case -432837260: goto L2f;
                case -432837259: goto L24;
                case -53558318: goto L19;
                case 1504831518: goto Le;
                default: goto Ld;
            }
        Ld:
            goto L39
        Le:
            java.lang.String r3 = "audio/mpeg"
            boolean r4 = r4.equals(r3)
            if (r4 != 0) goto L17
            goto L39
        L17:
            r2 = 3
            goto L39
        L19:
            java.lang.String r3 = "audio/mp4a-latm"
            boolean r4 = r4.equals(r3)
            if (r4 != 0) goto L22
            goto L39
        L22:
            r2 = 2
            goto L39
        L24:
            java.lang.String r3 = "audio/mpeg-L2"
            boolean r4 = r4.equals(r3)
            if (r4 != 0) goto L2d
            goto L39
        L2d:
            r2 = r0
            goto L39
        L2f:
            java.lang.String r3 = "audio/mpeg-L1"
            boolean r4 = r4.equals(r3)
            if (r4 != 0) goto L38
            goto L39
        L38:
            r2 = r1
        L39:
            switch(r2) {
                case 0: goto L3d;
                case 1: goto L3d;
                case 2: goto L3d;
                case 3: goto L3d;
                default: goto L3c;
            }
        L3c:
            return r1
        L3d:
            return r0
    }

    public static java.lang.String getAudioMediaMimeType(java.lang.String r5) {
            r0 = 0
            if (r5 != 0) goto L4
            return r0
        L4:
            java.lang.String[] r5 = com.google.android.exoplayer2.util.Util.splitCodecs(r5)
            int r1 = r5.length
            r2 = 0
        La:
            if (r2 >= r1) goto L1e
            r3 = r5[r2]
            java.lang.String r3 = getMediaMimeType(r3)
            if (r3 == 0) goto L1b
            boolean r4 = isAudio(r3)
            if (r4 == 0) goto L1b
            return r3
        L1b:
            int r2 = r2 + 1
            goto La
        L1e:
            return r0
    }

    private static java.lang.String getCustomMimeTypeForCodec(java.lang.String r4) {
            java.util.ArrayList<com.google.android.exoplayer2.util.MimeTypes$CustomMimeType> r0 = com.google.android.exoplayer2.util.MimeTypes.customMimeTypes
            int r0 = r0.size()
            r1 = 0
        L7:
            if (r1 >= r0) goto L1f
            java.util.ArrayList<com.google.android.exoplayer2.util.MimeTypes$CustomMimeType> r2 = com.google.android.exoplayer2.util.MimeTypes.customMimeTypes
            java.lang.Object r2 = r2.get(r1)
            com.google.android.exoplayer2.util.MimeTypes$CustomMimeType r2 = (com.google.android.exoplayer2.util.MimeTypes.CustomMimeType) r2
            java.lang.String r3 = r2.codecPrefix
            boolean r3 = r4.startsWith(r3)
            if (r3 == 0) goto L1c
            java.lang.String r4 = r2.mimeType
            return r4
        L1c:
            int r1 = r1 + 1
            goto L7
        L1f:
            r4 = 0
            return r4
    }

    public static int getEncoding(java.lang.String r6) {
            r0 = 7
            r1 = 6
            r2 = 5
            r3 = 0
            r6.getClass()
            r4 = -1
            int r5 = r6.hashCode()
            switch(r5) {
                case -2123537834: goto L5e;
                case -1095064472: goto L53;
                case 187078296: goto L48;
                case 187078297: goto L3d;
                case 1504578661: goto L32;
                case 1504831518: goto L27;
                case 1505942594: goto L1c;
                case 1556697186: goto L11;
                default: goto Lf;
            }
        Lf:
            goto L68
        L11:
            java.lang.String r5 = "audio/true-hd"
            boolean r6 = r6.equals(r5)
            if (r6 != 0) goto L1a
            goto L68
        L1a:
            r4 = r0
            goto L68
        L1c:
            java.lang.String r5 = "audio/vnd.dts.hd"
            boolean r6 = r6.equals(r5)
            if (r6 != 0) goto L25
            goto L68
        L25:
            r4 = r1
            goto L68
        L27:
            java.lang.String r5 = "audio/mpeg"
            boolean r6 = r6.equals(r5)
            if (r6 != 0) goto L30
            goto L68
        L30:
            r4 = r2
            goto L68
        L32:
            java.lang.String r5 = "audio/eac3"
            boolean r6 = r6.equals(r5)
            if (r6 != 0) goto L3b
            goto L68
        L3b:
            r4 = 4
            goto L68
        L3d:
            java.lang.String r5 = "audio/ac4"
            boolean r6 = r6.equals(r5)
            if (r6 != 0) goto L46
            goto L68
        L46:
            r4 = 3
            goto L68
        L48:
            java.lang.String r5 = "audio/ac3"
            boolean r6 = r6.equals(r5)
            if (r6 != 0) goto L51
            goto L68
        L51:
            r4 = 2
            goto L68
        L53:
            java.lang.String r5 = "audio/vnd.dts"
            boolean r6 = r6.equals(r5)
            if (r6 != 0) goto L5c
            goto L68
        L5c:
            r4 = 1
            goto L68
        L5e:
            java.lang.String r5 = "audio/eac3-joc"
            boolean r6 = r6.equals(r5)
            if (r6 != 0) goto L67
            goto L68
        L67:
            r4 = r3
        L68:
            switch(r4) {
                case 0: goto L7b;
                case 1: goto L7a;
                case 2: goto L79;
                case 3: goto L76;
                case 4: goto L75;
                case 5: goto L72;
                case 6: goto L6f;
                case 7: goto L6c;
                default: goto L6b;
            }
        L6b:
            return r3
        L6c:
            r6 = 14
            return r6
        L6f:
            r6 = 8
            return r6
        L72:
            r6 = 9
            return r6
        L75:
            return r1
        L76:
            r6 = 17
            return r6
        L79:
            return r2
        L7a:
            return r0
        L7b:
            r6 = 18
            return r6
    }

    public static java.lang.String getMediaMimeType(java.lang.String r3) {
            r0 = 0
            if (r3 != 0) goto L4
            return r0
        L4:
            java.lang.String r3 = r3.trim()
            java.lang.String r3 = com.google.android.exoplayer2.util.Util.toLowerInvariant(r3)
            java.lang.String r1 = "avc1"
            boolean r1 = r3.startsWith(r1)
            if (r1 != 0) goto L16d
            java.lang.String r1 = "avc3"
            boolean r1 = r3.startsWith(r1)
            if (r1 == 0) goto L1e
            goto L16d
        L1e:
            java.lang.String r1 = "hev1"
            boolean r1 = r3.startsWith(r1)
            if (r1 != 0) goto L16a
            java.lang.String r1 = "hvc1"
            boolean r1 = r3.startsWith(r1)
            if (r1 == 0) goto L30
            goto L16a
        L30:
            java.lang.String r1 = "dvav"
            boolean r1 = r3.startsWith(r1)
            if (r1 != 0) goto L167
            java.lang.String r1 = "dva1"
            boolean r1 = r3.startsWith(r1)
            if (r1 != 0) goto L167
            java.lang.String r1 = "dvhe"
            boolean r1 = r3.startsWith(r1)
            if (r1 != 0) goto L167
            java.lang.String r1 = "dvh1"
            boolean r1 = r3.startsWith(r1)
            if (r1 == 0) goto L52
            goto L167
        L52:
            java.lang.String r1 = "av01"
            boolean r1 = r3.startsWith(r1)
            if (r1 == 0) goto L5d
            java.lang.String r3 = "video/av01"
            return r3
        L5d:
            java.lang.String r1 = "vp9"
            boolean r1 = r3.startsWith(r1)
            if (r1 != 0) goto L164
            java.lang.String r1 = "vp09"
            boolean r1 = r3.startsWith(r1)
            if (r1 == 0) goto L6f
            goto L164
        L6f:
            java.lang.String r1 = "vp8"
            boolean r1 = r3.startsWith(r1)
            if (r1 != 0) goto L161
            java.lang.String r1 = "vp08"
            boolean r1 = r3.startsWith(r1)
            if (r1 == 0) goto L81
            goto L161
        L81:
            java.lang.String r1 = "mp4a"
            boolean r1 = r3.startsWith(r1)
            if (r1 == 0) goto Lb5
            java.lang.String r1 = "mp4a."
            boolean r1 = r3.startsWith(r1)
            if (r1 == 0) goto Lb0
            r1 = 5
            java.lang.String r3 = r3.substring(r1)
            int r1 = r3.length()
            r2 = 2
            if (r1 < r2) goto Lb0
            r1 = 0
            java.lang.String r3 = r3.substring(r1, r2)     // Catch: java.lang.NumberFormatException -> Lb0
            java.lang.String r3 = com.google.android.exoplayer2.util.Util.toUpperInvariant(r3)     // Catch: java.lang.NumberFormatException -> Lb0
            r1 = 16
            int r3 = java.lang.Integer.parseInt(r3, r1)     // Catch: java.lang.NumberFormatException -> Lb0
            java.lang.String r0 = getMimeTypeFromMp4ObjectType(r3)     // Catch: java.lang.NumberFormatException -> Lb0
        Lb0:
            if (r0 != 0) goto Lb4
            java.lang.String r0 = "audio/mp4a-latm"
        Lb4:
            return r0
        Lb5:
            java.lang.String r0 = "ac-3"
            boolean r0 = r3.startsWith(r0)
            if (r0 != 0) goto L15e
            java.lang.String r0 = "dac3"
            boolean r0 = r3.startsWith(r0)
            if (r0 == 0) goto Lc7
            goto L15e
        Lc7:
            java.lang.String r0 = "ec-3"
            boolean r0 = r3.startsWith(r0)
            if (r0 != 0) goto L15b
            java.lang.String r0 = "dec3"
            boolean r0 = r3.startsWith(r0)
            if (r0 == 0) goto Ld9
            goto L15b
        Ld9:
            java.lang.String r0 = "ec+3"
            boolean r0 = r3.startsWith(r0)
            if (r0 != 0) goto L158
            java.lang.String r0 = "eac3-joc"
            boolean r0 = r3.startsWith(r0)
            if (r0 == 0) goto Leb
            goto L158
        Leb:
            java.lang.String r0 = "ac-4"
            boolean r0 = r3.startsWith(r0)
            if (r0 != 0) goto L155
            java.lang.String r0 = "dac4"
            boolean r0 = r3.startsWith(r0)
            if (r0 == 0) goto Lfc
            goto L155
        Lfc:
            java.lang.String r0 = "dtsc"
            boolean r0 = r3.startsWith(r0)
            if (r0 != 0) goto L152
            java.lang.String r0 = "dtse"
            boolean r0 = r3.startsWith(r0)
            if (r0 == 0) goto L10d
            goto L152
        L10d:
            java.lang.String r0 = "dtsh"
            boolean r0 = r3.startsWith(r0)
            if (r0 != 0) goto L14f
            java.lang.String r0 = "dtsl"
            boolean r0 = r3.startsWith(r0)
            if (r0 == 0) goto L11e
            goto L14f
        L11e:
            java.lang.String r0 = "opus"
            boolean r0 = r3.startsWith(r0)
            if (r0 == 0) goto L129
            java.lang.String r3 = "audio/opus"
            return r3
        L129:
            java.lang.String r0 = "vorbis"
            boolean r0 = r3.startsWith(r0)
            if (r0 == 0) goto L134
            java.lang.String r3 = "audio/vorbis"
            return r3
        L134:
            java.lang.String r0 = "flac"
            boolean r0 = r3.startsWith(r0)
            if (r0 == 0) goto L13f
            java.lang.String r3 = "audio/flac"
            return r3
        L13f:
            java.lang.String r0 = "alac"
            boolean r0 = r3.startsWith(r0)
            if (r0 == 0) goto L14a
            java.lang.String r3 = "audio/alac"
            return r3
        L14a:
            java.lang.String r3 = getCustomMimeTypeForCodec(r3)
            return r3
        L14f:
            java.lang.String r3 = "audio/vnd.dts.hd"
            return r3
        L152:
            java.lang.String r3 = "audio/vnd.dts"
            return r3
        L155:
            java.lang.String r3 = "audio/ac4"
            return r3
        L158:
            java.lang.String r3 = "audio/eac3-joc"
            return r3
        L15b:
            java.lang.String r3 = "audio/eac3"
            return r3
        L15e:
            java.lang.String r3 = "audio/ac3"
            return r3
        L161:
            java.lang.String r3 = "video/x-vnd.on2.vp8"
            return r3
        L164:
            java.lang.String r3 = "video/x-vnd.on2.vp9"
            return r3
        L167:
            java.lang.String r3 = "video/dolby-vision"
            return r3
        L16a:
            java.lang.String r3 = "video/hevc"
            return r3
        L16d:
            java.lang.String r3 = "video/avc"
            return r3
    }

    public static java.lang.String getMimeTypeFromMp4ObjectType(int r1) {
            r0 = 32
            if (r1 == r0) goto L52
            r0 = 33
            if (r1 == r0) goto L4f
            r0 = 35
            if (r1 == r0) goto L4c
            r0 = 64
            if (r1 == r0) goto L49
            r0 = 163(0xa3, float:2.28E-43)
            if (r1 == r0) goto L46
            r0 = 177(0xb1, float:2.48E-43)
            if (r1 == r0) goto L43
            r0 = 165(0xa5, float:2.31E-43)
            if (r1 == r0) goto L40
            r0 = 166(0xa6, float:2.33E-43)
            if (r1 == r0) goto L3d
            switch(r1) {
                case 96: goto L3a;
                case 97: goto L3a;
                case 98: goto L3a;
                case 99: goto L3a;
                case 100: goto L3a;
                case 101: goto L3a;
                case 102: goto L49;
                case 103: goto L49;
                case 104: goto L49;
                case 105: goto L37;
                case 106: goto L34;
                case 107: goto L37;
                default: goto L23;
            }
        L23:
            switch(r1) {
                case 169: goto L31;
                case 170: goto L2e;
                case 171: goto L2e;
                case 172: goto L31;
                case 173: goto L2b;
                case 174: goto L28;
                default: goto L26;
            }
        L26:
            r1 = 0
            return r1
        L28:
            java.lang.String r1 = "audio/ac4"
            return r1
        L2b:
            java.lang.String r1 = "audio/opus"
            return r1
        L2e:
            java.lang.String r1 = "audio/vnd.dts.hd"
            return r1
        L31:
            java.lang.String r1 = "audio/vnd.dts"
            return r1
        L34:
            java.lang.String r1 = "video/mpeg"
            return r1
        L37:
            java.lang.String r1 = "audio/mpeg"
            return r1
        L3a:
            java.lang.String r1 = "video/mpeg2"
            return r1
        L3d:
            java.lang.String r1 = "audio/eac3"
            return r1
        L40:
            java.lang.String r1 = "audio/ac3"
            return r1
        L43:
            java.lang.String r1 = "video/x-vnd.on2.vp9"
            return r1
        L46:
            java.lang.String r1 = "video/wvc1"
            return r1
        L49:
            java.lang.String r1 = "audio/mp4a-latm"
            return r1
        L4c:
            java.lang.String r1 = "video/hevc"
            return r1
        L4f:
            java.lang.String r1 = "video/avc"
            return r1
        L52:
            java.lang.String r1 = "video/mp4v-es"
            return r1
    }

    private static java.lang.String getTopLevelType(java.lang.String r3) {
            r0 = 0
            if (r3 != 0) goto L4
            return r0
        L4:
            r1 = 47
            int r1 = r3.indexOf(r1)
            r2 = -1
            if (r1 != r2) goto Le
            return r0
        Le:
            r0 = 0
            java.lang.String r3 = r3.substring(r0, r1)
            return r3
    }

    public static int getTrackType(java.lang.String r1) {
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 == 0) goto L8
            r1 = -1
            return r1
        L8:
            boolean r0 = isAudio(r1)
            if (r0 == 0) goto L10
            r1 = 1
            return r1
        L10:
            boolean r0 = isVideo(r1)
            if (r0 == 0) goto L18
            r1 = 2
            return r1
        L18:
            boolean r0 = isText(r1)
            if (r0 != 0) goto La1
            java.lang.String r0 = "application/cea-608"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto La1
            java.lang.String r0 = "application/cea-708"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto La1
            java.lang.String r0 = "application/x-mp4-cea-608"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto La1
            java.lang.String r0 = "application/x-subrip"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto La1
            java.lang.String r0 = "application/ttml+xml"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto La1
            java.lang.String r0 = "application/x-quicktime-tx3g"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto La1
            java.lang.String r0 = "application/x-mp4-vtt"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto La1
            java.lang.String r0 = "application/x-rawcc"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto La1
            java.lang.String r0 = "application/vobsub"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto La1
            java.lang.String r0 = "application/pgs"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto La1
            java.lang.String r0 = "application/dvbsubs"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L77
            goto La1
        L77:
            java.lang.String r0 = "application/id3"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L9f
            java.lang.String r0 = "application/x-emsg"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L9f
            java.lang.String r0 = "application/x-scte35"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L90
            goto L9f
        L90:
            java.lang.String r0 = "application/x-camera-motion"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L9a
            r1 = 5
            return r1
        L9a:
            int r1 = getTrackTypeForCustomMimeType(r1)
            return r1
        L9f:
            r1 = 4
            return r1
        La1:
            r1 = 3
            return r1
    }

    private static int getTrackTypeForCustomMimeType(java.lang.String r4) {
            java.util.ArrayList<com.google.android.exoplayer2.util.MimeTypes$CustomMimeType> r0 = com.google.android.exoplayer2.util.MimeTypes.customMimeTypes
            int r0 = r0.size()
            r1 = 0
        L7:
            if (r1 >= r0) goto L1f
            java.util.ArrayList<com.google.android.exoplayer2.util.MimeTypes$CustomMimeType> r2 = com.google.android.exoplayer2.util.MimeTypes.customMimeTypes
            java.lang.Object r2 = r2.get(r1)
            com.google.android.exoplayer2.util.MimeTypes$CustomMimeType r2 = (com.google.android.exoplayer2.util.MimeTypes.CustomMimeType) r2
            java.lang.String r3 = r2.mimeType
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L1c
            int r4 = r2.trackType
            return r4
        L1c:
            int r1 = r1 + 1
            goto L7
        L1f:
            r4 = -1
            return r4
    }

    public static int getTrackTypeOfCodec(java.lang.String r0) {
            java.lang.String r0 = getMediaMimeType(r0)
            int r0 = getTrackType(r0)
            return r0
    }

    public static java.lang.String getVideoMediaMimeType(java.lang.String r5) {
            r0 = 0
            if (r5 != 0) goto L4
            return r0
        L4:
            java.lang.String[] r5 = com.google.android.exoplayer2.util.Util.splitCodecs(r5)
            int r1 = r5.length
            r2 = 0
        La:
            if (r2 >= r1) goto L1e
            r3 = r5[r2]
            java.lang.String r3 = getMediaMimeType(r3)
            if (r3 == 0) goto L1b
            boolean r4 = isVideo(r3)
            if (r4 == 0) goto L1b
            return r3
        L1b:
            int r2 = r2 + 1
            goto La
        L1e:
            return r0
    }

    public static boolean isApplication(java.lang.String r1) {
            java.lang.String r0 = "application"
            java.lang.String r1 = getTopLevelType(r1)
            boolean r1 = r0.equals(r1)
            return r1
    }

    public static boolean isAudio(java.lang.String r1) {
            java.lang.String r0 = "audio"
            java.lang.String r1 = getTopLevelType(r1)
            boolean r1 = r0.equals(r1)
            return r1
    }

    public static boolean isText(java.lang.String r1) {
            java.lang.String r0 = "text"
            java.lang.String r1 = getTopLevelType(r1)
            boolean r1 = r0.equals(r1)
            return r1
    }

    public static boolean isVideo(java.lang.String r1) {
            java.lang.String r0 = "video"
            java.lang.String r1 = getTopLevelType(r1)
            boolean r1 = r0.equals(r1)
            return r1
    }

    public static void registerCustomMimeType(java.lang.String r3, java.lang.String r4, int r5) {
            com.google.android.exoplayer2.util.MimeTypes$CustomMimeType r0 = new com.google.android.exoplayer2.util.MimeTypes$CustomMimeType
            r0.<init>(r3, r4, r5)
            java.util.ArrayList<com.google.android.exoplayer2.util.MimeTypes$CustomMimeType> r4 = com.google.android.exoplayer2.util.MimeTypes.customMimeTypes
            int r4 = r4.size()
            r5 = 0
        Lc:
            if (r5 >= r4) goto L25
            java.util.ArrayList<com.google.android.exoplayer2.util.MimeTypes$CustomMimeType> r1 = com.google.android.exoplayer2.util.MimeTypes.customMimeTypes
            java.lang.Object r2 = r1.get(r5)
            com.google.android.exoplayer2.util.MimeTypes$CustomMimeType r2 = (com.google.android.exoplayer2.util.MimeTypes.CustomMimeType) r2
            java.lang.String r2 = r2.mimeType
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L22
            r1.remove(r5)
            goto L25
        L22:
            int r5 = r5 + 1
            goto Lc
        L25:
            java.util.ArrayList<com.google.android.exoplayer2.util.MimeTypes$CustomMimeType> r3 = com.google.android.exoplayer2.util.MimeTypes.customMimeTypes
            r3.add(r0)
            return
    }
}
