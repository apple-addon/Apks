package com.google.android.exoplayer2.source.hls.playlist;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class HlsPlaylistParser implements com.google.android.exoplayer2.upstream.ParsingLoadable.Parser<com.google.android.exoplayer2.source.hls.playlist.HlsPlaylist> {
    private static final java.lang.String ATTR_CLOSED_CAPTIONS_NONE = "CLOSED-CAPTIONS=NONE";
    private static final java.lang.String BOOLEAN_FALSE = "NO";
    private static final java.lang.String BOOLEAN_TRUE = "YES";
    private static final java.lang.String FORMAT_APPLE_KEY_DELIVERY = "com.apple.streamingkeydelivery";
    private static final java.lang.String KEYFORMAT_APPLE_STREAMING_KEY_DELIVERY = "com.apple.streamingkeydelivery";
    private static final java.lang.String KEYFORMAT_IDENTITY = "identity";
    private static final java.lang.String KEYFORMAT_PLAYREADY = "com.microsoft.playready";
    private static final java.lang.String KEYFORMAT_WIDEVINE_PSSH_BINARY = "urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed";
    private static final java.lang.String KEYFORMAT_WIDEVINE_PSSH_JSON = "com.widevine";
    private static final long MAX_BITRATE = 1356000;
    private static final java.lang.String METHOD_AES_128 = "AES-128";
    private static final java.lang.String METHOD_NONE = "NONE";
    private static final java.lang.String METHOD_SAMPLE_AES = "SAMPLE-AES";
    private static final java.lang.String METHOD_SAMPLE_AES_CENC = "SAMPLE-AES-CENC";
    private static final java.lang.String METHOD_SAMPLE_AES_CTR = "SAMPLE-AES-CTR";
    private static final java.lang.String PLAYLIST_HEADER = "#EXTM3U";
    private static final java.util.regex.Pattern REGEX_ATTR_BYTERANGE = null;
    private static final java.util.regex.Pattern REGEX_AUDIO = null;
    private static final java.util.regex.Pattern REGEX_AUTOSELECT = null;
    private static final java.util.regex.Pattern REGEX_AVERAGE_BANDWIDTH = null;
    private static final java.util.regex.Pattern REGEX_BANDWIDTH = null;
    private static final java.util.regex.Pattern REGEX_BYTERANGE = null;
    private static final java.util.regex.Pattern REGEX_CHANNELS = null;
    private static final java.util.regex.Pattern REGEX_CHARACTERISTICS = null;
    private static final java.util.regex.Pattern REGEX_CLOSED_CAPTIONS = null;
    private static final java.util.regex.Pattern REGEX_CODECS = null;
    private static final java.util.regex.Pattern REGEX_DEFAULT = null;
    private static final java.util.regex.Pattern REGEX_FORCED = null;
    private static final java.util.regex.Pattern REGEX_FRAME_RATE = null;
    private static final java.util.regex.Pattern REGEX_GROUP_ID = null;
    private static final java.util.regex.Pattern REGEX_IMPORT = null;
    private static final java.util.regex.Pattern REGEX_INSTREAM_ID = null;
    private static final java.util.regex.Pattern REGEX_IV = null;
    private static final java.util.regex.Pattern REGEX_KEYFORMAT = null;
    private static final java.util.regex.Pattern REGEX_KEYFORMATVERSIONS = null;
    private static final java.util.regex.Pattern REGEX_LANGUAGE = null;
    private static final java.util.regex.Pattern REGEX_MEDIA_DURATION = null;
    private static final java.util.regex.Pattern REGEX_MEDIA_SEQUENCE = null;
    private static final java.util.regex.Pattern REGEX_MEDIA_TITLE = null;
    private static final java.util.regex.Pattern REGEX_METHOD = null;
    private static final java.util.regex.Pattern REGEX_NAME = null;
    private static final java.util.regex.Pattern REGEX_PLAYLIST_TYPE = null;
    private static final java.util.regex.Pattern REGEX_RESOLUTION = null;
    private static final java.util.regex.Pattern REGEX_SAMPLERATE = null;
    private static final java.util.regex.Pattern REGEX_SUBTITLES = null;
    private static final java.util.regex.Pattern REGEX_TARGET_DURATION = null;
    private static final java.util.regex.Pattern REGEX_TIME_OFFSET = null;
    private static final java.util.regex.Pattern REGEX_TYPE = null;
    private static final java.util.regex.Pattern REGEX_URI = null;
    private static final java.util.regex.Pattern REGEX_VALUE = null;
    private static final java.util.regex.Pattern REGEX_VARIABLE_REFERENCE = null;
    private static final java.util.regex.Pattern REGEX_VERSION = null;
    private static final java.util.regex.Pattern REGEX_VIDEO = null;
    private static final java.lang.String TAG_BYTERANGE = "#EXT-X-BYTERANGE";
    private static final java.lang.String TAG_DEFINE = "#EXT-X-DEFINE";
    private static final java.lang.String TAG_DISCONTINUITY = "#EXT-X-DISCONTINUITY";
    private static final java.lang.String TAG_DISCONTINUITY_SEQUENCE = "#EXT-X-DISCONTINUITY-SEQUENCE";
    private static final java.lang.String TAG_ENDLIST = "#EXT-X-ENDLIST";
    private static final java.lang.String TAG_GAP = "#EXT-X-GAP";
    private static final java.lang.String TAG_INDEPENDENT_SEGMENTS = "#EXT-X-INDEPENDENT-SEGMENTS";
    private static final java.lang.String TAG_INIT_SEGMENT = "#EXT-X-MAP";
    private static final java.lang.String TAG_KEY = "#EXT-X-KEY";
    private static final java.lang.String TAG_MEDIA = "#EXT-X-MEDIA";
    private static final java.lang.String TAG_MEDIA_DURATION = "#EXTINF";
    private static final java.lang.String TAG_MEDIA_SEQUENCE = "#EXT-X-MEDIA-SEQUENCE";
    private static final java.lang.String TAG_PLAYLIST_TYPE = "#EXT-X-PLAYLIST-TYPE";
    private static final java.lang.String TAG_PREFIX = "#EXT";
    private static final java.lang.String TAG_PROGRAM_DATE_TIME = "#EXT-X-PROGRAM-DATE-TIME";
    private static final java.lang.String TAG_SESSION_KEY = "#EXT-X-SESSION-KEY";
    private static final java.lang.String TAG_START = "#EXT-X-START";
    private static final java.lang.String TAG_STREAM_INF = "#EXT-X-STREAM-INF";
    private static final java.lang.String TAG_TARGET_DURATION = "#EXT-X-TARGETDURATION";
    private static final java.lang.String TAG_VERSION = "#EXT-X-VERSION";
    private static final java.lang.String TYPE_AUDIO = "AUDIO";
    private static final java.lang.String TYPE_CLOSED_CAPTIONS = "CLOSED-CAPTIONS";
    private static final java.lang.String TYPE_SUBTITLES = "SUBTITLES";
    private static final java.lang.String TYPE_VIDEO = "VIDEO";
    private final com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist masterPlaylist;

    /* JADX INFO: compiled from: MusicApp */
    public static class LineIterator {
        private final java.util.Queue<java.lang.String> extraLines;
        private java.lang.String next;
        private final java.io.BufferedReader reader;

        public LineIterator(java.util.Queue<java.lang.String> r1, java.io.BufferedReader r2) {
                r0 = this;
                r0.<init>()
                r0.extraLines = r1
                r0.reader = r2
                return
        }

        public boolean hasNext() throws java.io.IOException {
                r2 = this;
                java.lang.String r0 = r2.next
                r1 = 1
                if (r0 == 0) goto L6
                return r1
            L6:
                java.util.Queue<java.lang.String> r0 = r2.extraLines
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L1f
                java.util.Queue<java.lang.String> r0 = r2.extraLines
                java.lang.Object r0 = r0.poll()
                java.lang.String r0 = (java.lang.String) r0
                java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
                java.lang.String r0 = (java.lang.String) r0
                r2.next = r0
                return r1
            L1f:
                java.io.BufferedReader r0 = r2.reader
                java.lang.String r0 = r0.readLine()
                r2.next = r0
                if (r0 == 0) goto L36
                java.lang.String r0 = r0.trim()
                r2.next = r0
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L1f
                return r1
            L36:
                r2 = 0
                return r2
        }

        public java.lang.String next() throws java.io.IOException {
                r2 = this;
                boolean r0 = r2.hasNext()
                if (r0 == 0) goto Lc
                java.lang.String r0 = r2.next
                r1 = 0
                r2.next = r1
                return r0
            Lc:
                java.util.NoSuchElementException r2 = new java.util.NoSuchElementException
                r2.<init>()
                throw r2
        }
    }

    static {
            java.lang.String r0 = "AVERAGE-BANDWIDTH=(\\d+)\\b"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_AVERAGE_BANDWIDTH = r0
            java.lang.String r0 = "VIDEO=\"(.+?)\""
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_VIDEO = r0
            java.lang.String r0 = "AUDIO=\"(.+?)\""
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_AUDIO = r0
            java.lang.String r0 = "SUBTITLES=\"(.+?)\""
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_SUBTITLES = r0
            java.lang.String r0 = "CLOSED-CAPTIONS=\"(.+?)\""
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_CLOSED_CAPTIONS = r0
            java.lang.String r0 = "[^-]BANDWIDTH=(\\d+)\\b"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_BANDWIDTH = r0
            java.lang.String r0 = "CHANNELS=\"(.+?)\""
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_CHANNELS = r0
            java.lang.String r0 = "CODECS=\"(.+?)\""
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_CODECS = r0
            java.lang.String r0 = "RESOLUTION=(\\d+x\\d+)"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_RESOLUTION = r0
            java.lang.String r0 = "FRAME-RATE=([\\d\\.]+)\\b"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_FRAME_RATE = r0
            java.lang.String r0 = "#EXT-X-TARGETDURATION:(\\d+)\\b"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_TARGET_DURATION = r0
            java.lang.String r0 = "#EXT-X-VERSION:(\\d+)\\b"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_VERSION = r0
            java.lang.String r0 = "#EXT-X-PLAYLIST-TYPE:(.+)\\b"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_PLAYLIST_TYPE = r0
            java.lang.String r0 = "#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_MEDIA_SEQUENCE = r0
            java.lang.String r0 = "#EXTINF:([\\d\\.]+)\\b"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_MEDIA_DURATION = r0
            java.lang.String r0 = "#EXTINF:[\\d\\.]+\\b,(.+)"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_MEDIA_TITLE = r0
            java.lang.String r0 = "TIME-OFFSET=(-?[\\d\\.]+)\\b"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_TIME_OFFSET = r0
            java.lang.String r0 = "#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_BYTERANGE = r0
            java.lang.String r0 = "BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\""
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_ATTR_BYTERANGE = r0
            java.lang.String r0 = "URI=\"(.+?)\""
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_URI = r0
            java.lang.String r0 = "IV=([^,.*]+)"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_IV = r0
            java.lang.String r0 = "SAMPLE-RATE=(\\d+)\\b"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_SAMPLERATE = r0
            java.lang.String r0 = "KEYFORMAT=\"(.+?)\""
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_KEYFORMAT = r0
            java.lang.String r0 = "KEYFORMATVERSIONS=\"(.+?)\""
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_KEYFORMATVERSIONS = r0
            java.lang.String r0 = "METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(?:,|$)"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_METHOD = r0
            java.lang.String r0 = "TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_TYPE = r0
            java.lang.String r0 = "LANGUAGE=\"(.+?)\""
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_LANGUAGE = r0
            java.lang.String r0 = "NAME=\"(.+?)\""
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_NAME = r0
            java.lang.String r0 = "GROUP-ID=\"(.+?)\""
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_GROUP_ID = r0
            java.lang.String r0 = "CHARACTERISTICS=\"(.+?)\""
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_CHARACTERISTICS = r0
            java.lang.String r0 = "INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\""
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_INSTREAM_ID = r0
            java.lang.String r0 = "AUTOSELECT"
            java.util.regex.Pattern r0 = compileBooleanAttrPattern(r0)
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_AUTOSELECT = r0
            java.lang.String r0 = "DEFAULT"
            java.util.regex.Pattern r0 = compileBooleanAttrPattern(r0)
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_DEFAULT = r0
            java.lang.String r0 = "FORCED"
            java.util.regex.Pattern r0 = compileBooleanAttrPattern(r0)
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_FORCED = r0
            java.lang.String r0 = "VALUE=\"(.+?)\""
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_VALUE = r0
            java.lang.String r0 = "IMPORT=\"(.+?)\""
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_IMPORT = r0
            java.lang.String r0 = "\\{\\$([a-zA-Z0-9\\-_]+)\\}"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_VARIABLE_REFERENCE = r0
            return
    }

    public HlsPlaylistParser() {
            r1 = this;
            com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist r0 = com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist.EMPTY
            r1.<init>(r0)
            return
    }

    public HlsPlaylistParser(com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist r1) {
            r0 = this;
            r0.<init>()
            r0.masterPlaylist = r1
            return
    }

    private static boolean checkPlaylistHeader(java.io.BufferedReader r4) throws java.io.IOException {
            int r0 = r4.read()
            r1 = 239(0xef, float:3.35E-43)
            r2 = 0
            if (r0 != r1) goto L20
            int r0 = r4.read()
            r1 = 187(0xbb, float:2.62E-43)
            if (r0 != r1) goto L1f
            int r0 = r4.read()
            r1 = 191(0xbf, float:2.68E-43)
            if (r0 == r1) goto L1a
            goto L1f
        L1a:
            int r0 = r4.read()
            goto L20
        L1f:
            return r2
        L20:
            r1 = 1
            int r0 = skipIgnorableWhitespace(r4, r1, r0)
            r1 = r2
        L26:
            r3 = 7
            if (r1 >= r3) goto L39
            java.lang.String r3 = "#EXTM3U"
            char r3 = r3.charAt(r1)
            if (r0 == r3) goto L32
            return r2
        L32:
            int r0 = r4.read()
            int r1 = r1 + 1
            goto L26
        L39:
            int r4 = skipIgnorableWhitespace(r4, r2, r0)
            boolean r4 = com.google.android.exoplayer2.util.Util.isLinebreak(r4)
            return r4
    }

    private static java.util.regex.Pattern compileBooleanAttrPattern(java.lang.String r1) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r1)
            java.lang.String r1 = "=(NO|YES)"
            r0.append(r1)
            java.lang.String r1 = r0.toString()
            java.util.regex.Pattern r1 = java.util.regex.Pattern.compile(r1)
            return r1
    }

    private static com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist.Variant getVariantWithAudioGroup(java.util.ArrayList<com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist.Variant> r3, java.lang.String r4) {
            r0 = 0
        L1:
            int r1 = r3.size()
            if (r0 >= r1) goto L19
            java.lang.Object r1 = r3.get(r0)
            com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist$Variant r1 = (com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist.Variant) r1
            java.lang.String r2 = r1.audioGroupId
            boolean r2 = r4.equals(r2)
            if (r2 == 0) goto L16
            return r1
        L16:
            int r0 = r0 + 1
            goto L1
        L19:
            r3 = 0
            return r3
    }

    private static com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist.Variant getVariantWithVideoGroup(java.util.ArrayList<com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist.Variant> r3, java.lang.String r4) {
            r0 = 0
        L1:
            int r1 = r3.size()
            if (r0 >= r1) goto L19
            java.lang.Object r1 = r3.get(r0)
            com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist$Variant r1 = (com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist.Variant) r1
            java.lang.String r2 = r1.videoGroupId
            boolean r2 = r4.equals(r2)
            if (r2 == 0) goto L16
            return r1
        L16:
            int r0 = r0 + 1
            goto L1
        L19:
            r3 = 0
            return r3
    }

    private static double parseDoubleAttr(java.lang.String r1, java.util.regex.Pattern r2) throws com.google.android.exoplayer2.ParserException {
            java.util.Map r0 = java.util.Collections.EMPTY_MAP
            java.lang.String r1 = parseStringAttr(r1, r2, r0)
            double r1 = java.lang.Double.parseDouble(r1)
            return r1
    }

    private static com.google.android.exoplayer2.drm.DrmInitData.SchemeData parseDrmSchemeData(java.lang.String r6, java.lang.String r7, java.util.Map<java.lang.String, java.lang.String> r8) throws com.google.android.exoplayer2.ParserException {
            java.util.regex.Pattern r0 = com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_KEYFORMATVERSIONS
            java.lang.String r1 = "1"
            java.lang.String r0 = parseOptionalStringAttr(r6, r0, r1, r8)
            java.lang.String r2 = "urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed"
            boolean r2 = r2.equals(r7)
            r3 = 0
            r4 = 44
            java.lang.String r5 = "video/mp4"
            if (r2 == 0) goto L2f
            java.util.regex.Pattern r7 = com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_URI
            java.lang.String r6 = parseStringAttr(r6, r7, r8)
            com.google.android.exoplayer2.drm.DrmInitData$SchemeData r7 = new com.google.android.exoplayer2.drm.DrmInitData$SchemeData
            java.util.UUID r8 = com.google.android.exoplayer2.C.WIDEVINE_UUID
            int r0 = r6.indexOf(r4)
            java.lang.String r6 = r6.substring(r0)
            byte[] r6 = android.util.Base64.decode(r6, r3)
            r7.<init>(r8, r5, r6)
            return r7
        L2f:
            java.lang.String r2 = "com.widevine"
            boolean r2 = r2.equals(r7)
            if (r2 == 0) goto L45
            com.google.android.exoplayer2.drm.DrmInitData$SchemeData r7 = new com.google.android.exoplayer2.drm.DrmInitData$SchemeData
            java.util.UUID r8 = com.google.android.exoplayer2.C.WIDEVINE_UUID
            java.lang.String r0 = "hls"
            byte[] r6 = com.google.android.exoplayer2.util.Util.getUtf8Bytes(r6)
            r7.<init>(r8, r0, r6)
            return r7
        L45:
            java.lang.String r2 = "com.microsoft.playready"
            boolean r7 = r2.equals(r7)
            if (r7 == 0) goto L71
            boolean r7 = r1.equals(r0)
            if (r7 == 0) goto L71
            java.util.regex.Pattern r7 = com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_URI
            java.lang.String r6 = parseStringAttr(r6, r7, r8)
            int r7 = r6.indexOf(r4)
            java.lang.String r6 = r6.substring(r7)
            byte[] r6 = android.util.Base64.decode(r6, r3)
            java.util.UUID r7 = com.google.android.exoplayer2.C.PLAYREADY_UUID
            byte[] r6 = com.google.android.exoplayer2.extractor.mp4.PsshAtomUtil.buildPsshAtom(r7, r6)
            com.google.android.exoplayer2.drm.DrmInitData$SchemeData r8 = new com.google.android.exoplayer2.drm.DrmInitData$SchemeData
            r8.<init>(r7, r5, r6)
            return r8
        L71:
            r6 = 0
            return r6
    }

    private static java.lang.String parseEncryptionScheme(java.lang.String r1) {
            java.lang.String r0 = "SAMPLE-AES-CENC"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L14
            java.lang.String r0 = "SAMPLE-AES-CTR"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L11
            goto L14
        L11:
            java.lang.String r1 = "cbcs"
            return r1
        L14:
            java.lang.String r1 = "cenc"
            return r1
    }

    private static int parseIntAttr(java.lang.String r1, java.util.regex.Pattern r2) throws com.google.android.exoplayer2.ParserException {
            java.util.Map r0 = java.util.Collections.EMPTY_MAP
            java.lang.String r1 = parseStringAttr(r1, r2, r0)
            int r1 = java.lang.Integer.parseInt(r1)
            return r1
    }

    private static long parseLongAttr(java.lang.String r1, java.util.regex.Pattern r2) throws com.google.android.exoplayer2.ParserException {
            java.util.Map r0 = java.util.Collections.EMPTY_MAP
            java.lang.String r1 = parseStringAttr(r1, r2, r0)
            long r1 = java.lang.Long.parseLong(r1)
            return r1
    }

    private static com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist parseMasterPlaylist(com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.LineIterator r38, java.lang.String r39) throws java.io.IOException {
            r1 = r39
            r2 = -1
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            java.util.HashMap r11 = new java.util.HashMap
            r11.<init>()
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            java.util.HashMap r14 = new java.util.HashMap
            r14.<init>()
            r16 = 0
            r17 = 0
        L3e:
            boolean r18 = r38.hasNext()
            r19 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r18 == 0) goto L1be
            r18 = 0
            java.lang.String r15 = r38.next()
            java.lang.String r0 = "#EXT"
            boolean r0 = r15.startsWith(r0)
            if (r0 == 0) goto L57
            r13.add(r15)
        L57:
            java.lang.String r0 = "#EXT-X-DEFINE"
            boolean r0 = r15.startsWith(r0)
            if (r0 == 0) goto L74
            java.util.regex.Pattern r0 = com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_NAME
            java.lang.String r0 = parseStringAttr(r15, r0, r11)
            r20 = 1
            java.util.regex.Pattern r3 = com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_VALUE
            java.lang.String r3 = parseStringAttr(r15, r3, r11)
            r11.put(r0, r3)
        L70:
            r0 = r12
            r3 = r13
            goto L1b1
        L74:
            r20 = 1
            java.lang.String r0 = "#EXT-X-INDEPENDENT-SEGMENTS"
            boolean r0 = r15.equals(r0)
            if (r0 == 0) goto L81
            r17 = r20
            goto L3e
        L81:
            java.lang.String r0 = "#EXT-X-MEDIA"
            boolean r0 = r15.startsWith(r0)
            if (r0 == 0) goto La0
            r10.add(r15)
            java.util.regex.Pattern r0 = com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_GROUP_ID
            java.lang.String r0 = parseStringAttr(r15, r0, r11)
            java.util.regex.Pattern r3 = com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_SAMPLERATE
            int r3 = parseOptionalIntAttr(r15, r3, r2)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r14.put(r0, r3)
            goto L70
        La0:
            java.lang.String r0 = "#EXT-X-SESSION-KEY"
            boolean r0 = r15.startsWith(r0)
            if (r0 == 0) goto Lcd
            java.util.regex.Pattern r0 = com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_KEYFORMAT
            java.lang.String r3 = "identity"
            java.lang.String r0 = parseOptionalStringAttr(r15, r0, r3, r11)
            com.google.android.exoplayer2.drm.DrmInitData$SchemeData r0 = parseDrmSchemeData(r15, r0, r11)
            if (r0 == 0) goto L70
            java.util.regex.Pattern r3 = com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_METHOD
            java.lang.String r3 = parseStringAttr(r15, r3, r11)
            java.lang.String r3 = parseEncryptionScheme(r3)
            com.google.android.exoplayer2.drm.DrmInitData r15 = new com.google.android.exoplayer2.drm.DrmInitData
            com.google.android.exoplayer2.drm.DrmInitData$SchemeData[] r0 = new com.google.android.exoplayer2.drm.DrmInitData.SchemeData[]{r0}
            r15.<init>(r3, r0)
            r12.add(r15)
            goto L70
        Lcd:
            java.lang.String r0 = "#EXT-X-STREAM-INF"
            boolean r0 = r15.startsWith(r0)
            if (r0 == 0) goto L70
            java.lang.String r0 = "CLOSED-CAPTIONS=NONE"
            boolean r0 = r15.contains(r0)
            r16 = r16 | r0
            java.util.regex.Pattern r0 = com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_BANDWIDTH
            int r27 = parseIntAttr(r15, r0)
            java.util.regex.Pattern r0 = com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_AVERAGE_BANDWIDTH
            parseOptionalIntAttr(r15, r0, r2)
            java.util.regex.Pattern r0 = com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_CODECS
            java.lang.String r25 = parseOptionalStringAttr(r15, r0, r11)
            java.util.regex.Pattern r0 = com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_RESOLUTION
            java.lang.String r0 = parseOptionalStringAttr(r15, r0, r11)
            if (r0 == 0) goto L113
            java.lang.String r3 = "x"
            java.lang.String[] r0 = r0.split(r3)
            r3 = r0[r18]
            int r3 = java.lang.Integer.parseInt(r3)
            r0 = r0[r20]
            int r0 = java.lang.Integer.parseInt(r0)
            if (r3 <= 0) goto L10c
            if (r0 > 0) goto L10e
        L10c:
            r0 = r2
            r3 = r0
        L10e:
            r29 = r0
            r28 = r3
            goto L117
        L113:
            r28 = r2
            r29 = r28
        L117:
            java.util.regex.Pattern r0 = com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_FRAME_RATE
            java.lang.String r0 = parseOptionalStringAttr(r15, r0, r11)
            if (r0 == 0) goto L123
            float r19 = java.lang.Float.parseFloat(r0)
        L123:
            r30 = r19
            java.util.regex.Pattern r0 = com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_VIDEO
            java.lang.String r0 = parseOptionalStringAttr(r15, r0, r11)
            java.util.regex.Pattern r3 = com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_AUDIO
            java.lang.String r3 = parseOptionalStringAttr(r15, r3, r11)
            java.util.regex.Pattern r2 = com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_SUBTITLES
            java.lang.String r36 = parseOptionalStringAttr(r15, r2, r11)
            java.util.regex.Pattern r2 = com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_CLOSED_CAPTIONS
            java.lang.String r37 = parseOptionalStringAttr(r15, r2, r11)
            boolean r2 = r38.hasNext()
            if (r2 == 0) goto L1b6
            java.lang.String r2 = r38.next()
            java.lang.String r2 = replaceVariableReferences(r2, r11)
            android.net.Uri r2 = com.google.android.exoplayer2.util.UriUtil.resolveToUri(r1, r2)
            boolean r15 = r14.containsKey(r3)
            if (r15 == 0) goto L162
            java.lang.Object r15 = r14.get(r3)
            java.lang.Integer r15 = (java.lang.Integer) r15
            int r15 = r15.intValue()
            r31 = r15
            goto L164
        L162:
            r31 = -1
        L164:
            int r15 = r5.size()
            java.lang.String r21 = java.lang.Integer.toString(r15)
            r33 = 0
            r34 = 0
            r22 = 0
            java.lang.String r23 = "application/x-mpegURL"
            r24 = 0
            r26 = 0
            r32 = 0
            com.google.android.exoplayer2.Format r33 = com.google.android.exoplayer2.Format.createVideoContainerFormat(r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34)
            r15 = r27
            com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist$Variant r31 = new com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist$Variant
            r34 = r0
            r32 = r2
            r35 = r3
            r31.<init>(r32, r33, r34, r35, r36, r37)
            r2 = r31
            r0 = r32
            r5.add(r2)
            java.lang.Object r2 = r4.get(r0)
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            if (r2 != 0) goto L1a2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r4.put(r0, r2)
        L1a2:
            com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry$VariantInfo r31 = new com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry$VariantInfo
            r0 = r12
            r3 = r13
            long r12 = (long) r15
            r32 = r12
            r31.<init>(r32, r34, r35, r36, r37)
            r12 = r31
            r2.add(r12)
        L1b1:
            r12 = r0
            r13 = r3
            r2 = -1
            goto L3e
        L1b6:
            com.google.android.exoplayer2.ParserException r0 = new com.google.android.exoplayer2.ParserException
            java.lang.String r1 = "#EXT-X-STREAM-INF tag must be followed by another line"
            r0.<init>(r1)
            throw r0
        L1be:
            r0 = r12
            r3 = r13
            r18 = 0
            r20 = 1
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.HashSet r12 = new java.util.HashSet
            r12.<init>()
            r13 = r18
        L1d0:
            int r14 = r5.size()
            if (r13 >= r14) goto L23d
            java.lang.Object r14 = r5.get(r13)
            com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist$Variant r14 = (com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist.Variant) r14
            android.net.Uri r15 = r14.url
            boolean r15 = r12.add(r15)
            if (r15 == 0) goto L227
            com.google.android.exoplayer2.Format r15 = r14.format
            com.google.android.exoplayer2.metadata.Metadata r15 = r15.metadata
            if (r15 != 0) goto L1ed
            r15 = r20
            goto L1ef
        L1ed:
            r15 = r18
        L1ef:
            com.google.android.exoplayer2.util.Assertions.checkState(r15)
            com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry r15 = new com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry
            r21 = r0
            android.net.Uri r0 = r14.url
            java.lang.Object r0 = r4.get(r0)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
            java.util.List r0 = (java.util.List) r0
            r22 = r3
            r3 = 0
            r15.<init>(r3, r3, r0)
            com.google.android.exoplayer2.Format r0 = r14.format
            com.google.android.exoplayer2.metadata.Metadata r3 = new com.google.android.exoplayer2.metadata.Metadata
            r23 = r4
            r24 = r9
            r4 = r20
            com.google.android.exoplayer2.metadata.Metadata$Entry[] r9 = new com.google.android.exoplayer2.metadata.Metadata.Entry[r4]
            r9[r18] = r15
            r3.<init>(r9)
            com.google.android.exoplayer2.Format r0 = r0.copyWithMetadata(r3)
            com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist$Variant r0 = r14.copyWithFormat(r0)
            r2.add(r0)
            goto L231
        L227:
            r21 = r0
            r22 = r3
            r23 = r4
            r24 = r9
            r4 = r20
        L231:
            int r13 = r13 + r4
            r20 = r4
            r0 = r21
            r3 = r22
            r4 = r23
            r9 = r24
            goto L1d0
        L23d:
            r21 = r0
            r22 = r3
            r24 = r9
            r3 = 0
            r4 = r3
            r9 = r4
            r0 = r18
        L248:
            int r12 = r10.size()
            if (r0 >= r12) goto L418
            java.lang.Object r12 = r10.get(r0)
            java.lang.String r12 = (java.lang.String) r12
            java.util.regex.Pattern r13 = com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_GROUP_ID
            java.lang.String r13 = parseStringAttr(r12, r13, r11)
            java.util.regex.Pattern r14 = com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_NAME
            java.lang.String r14 = parseStringAttr(r12, r14, r11)
            java.util.regex.Pattern r15 = com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_URI
            java.lang.String r15 = parseOptionalStringAttr(r12, r15, r11)
            if (r15 != 0) goto L26a
            r15 = r3
            goto L26e
        L26a:
            android.net.Uri r15 = com.google.android.exoplayer2.util.UriUtil.resolveToUri(r1, r15)
        L26e:
            java.util.regex.Pattern r3 = com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_LANGUAGE
            java.lang.String r33 = parseOptionalStringAttr(r12, r3, r11)
            int r31 = parseSelectionFlags(r12)
            int r32 = parseRoleFlags(r12, r11)
            java.lang.String r3 = ":"
            java.lang.String r25 = J3.C1334e.a(r13, r3, r14)
            com.google.android.exoplayer2.metadata.Metadata r3 = new com.google.android.exoplayer2.metadata.Metadata
            r23 = r0
            com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry r0 = new com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry
            java.util.List r1 = java.util.Collections.EMPTY_LIST
            r0.<init>(r13, r14, r1)
            r26 = r0
            r1 = 1
            com.google.android.exoplayer2.metadata.Metadata$Entry[] r0 = new com.google.android.exoplayer2.metadata.Metadata.Entry[r1]
            r0[r18] = r26
            r3.<init>(r0)
            java.util.regex.Pattern r0 = com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_TYPE
            java.lang.String r0 = parseStringAttr(r12, r0, r11)
            r0.getClass()
            int r1 = r0.hashCode()
            switch(r1) {
                case -959297733: goto L2ca;
                case -333210994: goto L2bf;
                case 62628790: goto L2b4;
                case 81665115: goto L2a9;
                default: goto L2a7;
            }
        L2a7:
            r0 = -1
            goto L2d5
        L2a9:
            java.lang.String r1 = "VIDEO"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L2b2
            goto L2a7
        L2b2:
            r0 = 3
            goto L2d5
        L2b4:
            java.lang.String r1 = "AUDIO"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L2bd
            goto L2a7
        L2bd:
            r0 = 2
            goto L2d5
        L2bf:
            java.lang.String r1 = "CLOSED-CAPTIONS"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L2c8
            goto L2a7
        L2c8:
            r0 = 1
            goto L2d5
        L2ca:
            java.lang.String r1 = "SUBTITLES"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L2d3
            goto L2a7
        L2d3:
            r0 = r18
        L2d5:
            switch(r0) {
                case 0: goto L3f3;
                case 1: goto L3b0;
                case 2: goto L333;
                case 3: goto L2da;
                default: goto L2d8;
            }
        L2d8:
            goto L39d
        L2da:
            com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist$Variant r0 = getVariantWithVideoGroup(r5, r13)
            if (r0 == 0) goto L2f8
            com.google.android.exoplayer2.Format r0 = r0.format
            java.lang.String r1 = r0.codecs
            r12 = 2
            java.lang.String r1 = com.google.android.exoplayer2.util.Util.getCodecsOfType(r1, r12)
            int r12 = r0.width
            r26 = r1
            int r1 = r0.height
            float r0 = r0.frameRate
            r34 = r0
            r33 = r1
            r29 = r26
            goto L2ff
        L2f8:
            r34 = r19
            r12 = -1
            r29 = 0
            r33 = -1
        L2ff:
            if (r29 == 0) goto L30a
            java.lang.String r0 = com.google.android.exoplayer2.util.MimeTypes.getMediaMimeType(r29)
            r28 = r0
        L307:
            r35 = r31
            goto L30d
        L30a:
            r28 = 0
            goto L307
        L30d:
            r31 = -1
            r36 = r35
            r35 = 0
            java.lang.String r27 = "application/x-mpegURL"
            r30 = 0
            r26 = r14
            r37 = r32
            r32 = r12
            com.google.android.exoplayer2.Format r0 = com.google.android.exoplayer2.Format.createVideoContainerFormat(r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37)
            r1 = r26
            com.google.android.exoplayer2.Format r0 = r0.copyWithMetadata(r3)
            if (r15 != 0) goto L32a
            goto L2d8
        L32a:
            com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist$Rendition r3 = new com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist$Rendition
            r3.<init>(r15, r0, r13, r1)
            r6.add(r3)
            goto L2d8
        L333:
            r1 = r14
            com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist$Variant r0 = getVariantWithAudioGroup(r5, r13)
            if (r0 == 0) goto L346
            com.google.android.exoplayer2.Format r0 = r0.format
            java.lang.String r0 = r0.codecs
            r14 = 1
            java.lang.String r0 = com.google.android.exoplayer2.util.Util.getCodecsOfType(r0, r14)
            r29 = r0
            goto L348
        L346:
            r29 = 0
        L348:
            if (r29 == 0) goto L34f
            java.lang.String r0 = com.google.android.exoplayer2.util.MimeTypes.getMediaMimeType(r29)
            goto L350
        L34f:
            r0 = 0
        L350:
            java.util.regex.Pattern r14 = com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_CHANNELS
            java.lang.String r12 = parseOptionalStringAttr(r12, r14, r11)
            if (r12 == 0) goto L37d
            java.lang.String r14 = "/"
            java.lang.String[] r14 = com.google.android.exoplayer2.util.Util.splitAtFirst(r12, r14)
            r14 = r14[r18]
            int r14 = java.lang.Integer.parseInt(r14)
            r26 = r1
            java.lang.String r1 = "audio/eac3"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L378
            java.lang.String r1 = "/JOC"
            boolean r1 = r12.endsWith(r1)
            if (r1 == 0) goto L378
            java.lang.String r0 = "audio/eac3-joc"
        L378:
            r28 = r0
            r37 = r33
            goto L384
        L37d:
            r26 = r1
            r28 = r0
            r37 = r33
            r14 = -1
        L384:
            r33 = -1
            r34 = 0
            java.lang.String r27 = "application/x-mpegURL"
            r30 = 0
            r35 = r31
            r31 = -1
            r36 = r32
            r32 = r14
            com.google.android.exoplayer2.Format r0 = com.google.android.exoplayer2.Format.createAudioContainerFormat(r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37)
            r1 = r26
            if (r15 != 0) goto L3a2
            r4 = r0
        L39d:
            r12 = 2
        L39e:
            r20 = 1
            goto L411
        L3a2:
            com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist$Rendition r12 = new com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist$Rendition
            com.google.android.exoplayer2.Format r0 = r0.copyWithMetadata(r3)
            r12.<init>(r15, r0, r13, r1)
            r7.add(r12)
            goto L2d8
        L3b0:
            r1 = r14
            java.util.regex.Pattern r0 = com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_INSTREAM_ID
            java.lang.String r0 = parseStringAttr(r12, r0, r11)
            java.lang.String r3 = "CC"
            boolean r3 = r0.startsWith(r3)
            if (r3 == 0) goto L3cf
            r12 = 2
            java.lang.String r0 = r0.substring(r12)
            int r0 = java.lang.Integer.parseInt(r0)
            java.lang.String r3 = "application/cea-608"
        L3ca:
            r34 = r0
            r28 = r3
            goto L3dc
        L3cf:
            r12 = 2
            r3 = 7
            java.lang.String r0 = r0.substring(r3)
            int r0 = java.lang.Integer.parseInt(r0)
            java.lang.String r3 = "application/cea-708"
            goto L3ca
        L3dc:
            if (r9 != 0) goto L3e3
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
        L3e3:
            r29 = 0
            r30 = -1
            r27 = 0
            r26 = r1
            com.google.android.exoplayer2.Format r0 = com.google.android.exoplayer2.Format.createTextContainerFormat(r25, r26, r27, r28, r29, r30, r31, r32, r33, r34)
            r9.add(r0)
            goto L39e
        L3f3:
            r26 = r14
            r12 = 2
            r29 = 0
            r30 = -1
            java.lang.String r27 = "application/x-mpegURL"
            java.lang.String r28 = "text/vtt"
            com.google.android.exoplayer2.Format r0 = com.google.android.exoplayer2.Format.createTextContainerFormat(r25, r26, r27, r28, r29, r30, r31, r32, r33)
            r1 = r26
            com.google.android.exoplayer2.Format r0 = r0.copyWithMetadata(r3)
            com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist$Rendition r3 = new com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist$Rendition
            r3.<init>(r15, r0, r13, r1)
            r8.add(r3)
            goto L39e
        L411:
            int r0 = r23 + 1
            r1 = r39
            r3 = 0
            goto L248
        L418:
            if (r16 == 0) goto L41c
            java.util.List r9 = java.util.Collections.EMPTY_LIST
        L41c:
            com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist r0 = new com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist
            r1 = r8
            r8 = r4
            r4 = r6
            r6 = r1
            r1 = r39
            r3 = r2
            r5 = r7
            r10 = r17
            r12 = r21
            r2 = r22
            r7 = r24
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return r0
    }

    private static com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist parseMediaPlaylist(com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist r61, com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.LineIterator r62, java.lang.String r63) throws java.io.IOException {
            r0 = r61
            boolean r1 = r0.hasIndependentSegments
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.TreeMap r4 = new java.util.TreeMap
            r4.<init>()
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r9 = 0
            java.lang.String r13 = ""
            r14 = -1
            r18 = r1
            r16 = r7
            r19 = r9
            r23 = r19
            r28 = r23
            r44 = r28
            r49 = r44
            r51 = r49
            r48 = r13
            r25 = r14
            r42 = r25
            r1 = 0
            r12 = 0
            r14 = 0
            r15 = 1
            r21 = 0
            r22 = 0
            r27 = 0
            r30 = 0
            r35 = 0
            r38 = 0
            r40 = 0
            r41 = 0
            r46 = 0
            r47 = 0
        L51:
            r53 = 0
        L53:
            boolean r31 = r62.hasNext()
            if (r31 == 0) goto L3e0
            r54 = 0
            java.lang.String r5 = r62.next()
            java.lang.String r11 = "#EXT"
            boolean r11 = r5.startsWith(r11)
            if (r11 == 0) goto L6a
            r6.add(r5)
        L6a:
            java.lang.String r11 = "#EXT-X-PLAYLIST-TYPE"
            boolean r11 = r5.startsWith(r11)
            r31 = 2
            if (r11 == 0) goto L8f
            java.util.regex.Pattern r11 = com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_PLAYLIST_TYPE
            java.lang.String r5 = parseStringAttr(r5, r11, r2)
            java.lang.String r11 = "VOD"
            boolean r11 = r11.equals(r5)
            if (r11 == 0) goto L84
            r1 = 1
            goto L53
        L84:
            java.lang.String r11 = "EVENT"
            boolean r5 = r11.equals(r5)
            if (r5 == 0) goto L53
            r1 = r31
            goto L53
        L8f:
            java.lang.String r11 = "#EXT-X-START"
            boolean r11 = r5.startsWith(r11)
            r32 = 4696837146684686336(0x412e848000000000, double:1000000.0)
            if (r11 == 0) goto La6
            java.util.regex.Pattern r7 = com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_TIME_OFFSET
            double r7 = parseDoubleAttr(r5, r7)
            double r7 = r7 * r32
            long r7 = (long) r7
            goto L53
        La6:
            java.lang.String r11 = "#EXT-X-MAP"
            boolean r11 = r5.startsWith(r11)
            r56 = r1
            java.lang.String r1 = "@"
            if (r11 == 0) goto Lfb
            java.util.regex.Pattern r11 = com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_URI
            java.lang.String r11 = parseStringAttr(r5, r11, r2)
            r57 = r6
            java.util.regex.Pattern r6 = com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_ATTR_BYTERANGE
            java.lang.String r5 = parseOptionalStringAttr(r5, r6, r2)
            if (r5 == 0) goto Ld6
            java.lang.String[] r1 = r5.split(r1)
            r5 = r1[r54]
            long r42 = java.lang.Long.parseLong(r5)
            int r5 = r1.length
            r6 = 1
            if (r5 <= r6) goto Ld6
            r1 = r1[r6]
            long r28 = java.lang.Long.parseLong(r1)
        Ld6:
            r30 = r28
            r32 = r42
            com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist$Segment r28 = new com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist$Segment
            r36 = 3
            r39 = 0
            r29 = r11
            r34 = r38
            r37 = r46
            r38 = r47
            r28.<init>(r29, r30, r32, r34, r35, r36, r37, r38, r39)
            r6 = r35
            r38 = r34
            r42 = r25
            r30 = r28
            r1 = r56
            r6 = r57
            r28 = r19
            goto L53
        Lfb:
            r57 = r6
            r6 = r35
            java.lang.String r11 = "#EXT-X-TARGETDURATION"
            boolean r11 = r5.startsWith(r11)
            if (r11 == 0) goto L11c
            java.util.regex.Pattern r1 = com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_TARGET_DURATION
            int r1 = parseIntAttr(r5, r1)
            r11 = r6
            long r5 = (long) r1
            r16 = 1000000(0xf4240, double:4.940656E-318)
            long r16 = r16 * r5
        L114:
            r35 = r11
        L116:
            r1 = r56
            r6 = r57
            goto L53
        L11c:
            r11 = r6
            java.lang.String r6 = "#EXT-X-MEDIA-SEQUENCE"
            boolean r6 = r5.startsWith(r6)
            if (r6 == 0) goto L130
            java.util.regex.Pattern r1 = com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_MEDIA_SEQUENCE
            long r49 = parseLongAttr(r5, r1)
            r35 = r11
            r23 = r49
            goto L116
        L130:
            java.lang.String r6 = "#EXT-X-VERSION"
            boolean r6 = r5.startsWith(r6)
            if (r6 == 0) goto L13f
            java.util.regex.Pattern r1 = com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_VERSION
            int r15 = parseIntAttr(r5, r1)
            goto L114
        L13f:
            java.lang.String r6 = "#EXT-X-DEFINE"
            boolean r6 = r5.startsWith(r6)
            if (r6 == 0) goto L17d
            java.util.regex.Pattern r1 = com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_IMPORT
            java.lang.String r1 = parseOptionalStringAttr(r5, r1, r2)
            if (r1 == 0) goto L15d
            java.util.Map<java.lang.String, java.lang.String> r5 = r0.variableDefinitions
            java.lang.Object r5 = r5.get(r1)
            java.lang.String r5 = (java.lang.String) r5
            if (r5 == 0) goto L16c
            r2.put(r1, r5)
            goto L16c
        L15d:
            java.util.regex.Pattern r1 = com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_NAME
            java.lang.String r1 = parseStringAttr(r5, r1, r2)
            java.util.regex.Pattern r6 = com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_VALUE
            java.lang.String r5 = parseStringAttr(r5, r6, r2)
            r2.put(r1, r5)
        L16c:
            r58 = r7
            r34 = r40
            r35 = r44
            r31 = r48
            r32 = r51
            r44 = r53
            r1 = 0
            r55 = 1
            goto L3ca
        L17d:
            java.lang.String r6 = "#EXTINF"
            boolean r6 = r5.startsWith(r6)
            if (r6 == 0) goto L1a0
            java.util.regex.Pattern r1 = com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_MEDIA_DURATION
            double r34 = parseDoubleAttr(r5, r1)
            double r0 = r34 * r32
            long r0 = (long) r0
            java.util.regex.Pattern r6 = com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_MEDIA_TITLE
            java.lang.String r48 = parseOptionalStringAttr(r5, r6, r13, r2)
            r51 = r0
            r35 = r11
            r1 = r56
            r6 = r57
            r0 = r61
            goto L53
        L1a0:
            java.lang.String r0 = "#EXT-X-KEY"
            boolean r0 = r5.startsWith(r0)
            if (r0 == 0) goto L22e
            java.util.regex.Pattern r0 = com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_METHOD
            java.lang.String r0 = parseStringAttr(r5, r0, r2)
            java.util.regex.Pattern r1 = com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_KEYFORMAT
            java.lang.String r6 = "identity"
            java.lang.String r11 = parseOptionalStringAttr(r5, r1, r6, r2)
            r58 = r7
            java.lang.String r7 = "NONE"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L1c8
            r4.clear()
            r35 = 0
        L1c5:
            r41 = 0
            goto L224
        L1c8:
            java.util.regex.Pattern r7 = com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_IV
            java.lang.String r7 = parseOptionalStringAttr(r5, r7, r2)
            boolean r6 = r6.equals(r11)
            if (r6 != 0) goto L1f4
            java.lang.String r6 = "com.apple.streamingkeydelivery"
            boolean r6 = r6.equals(r11)
            if (r6 != 0) goto L1f4
            if (r11 != 0) goto L1df
            goto L1f4
        L1df:
            if (r12 != 0) goto L1e5
            java.lang.String r12 = parseEncryptionScheme(r0)
        L1e5:
            com.google.android.exoplayer2.drm.DrmInitData$SchemeData r0 = parseDrmSchemeData(r5, r11, r2)
            if (r0 == 0) goto L1f1
            r4.put(r11, r0)
            r35 = r7
            goto L1c5
        L1f1:
            r35 = r7
            goto L224
        L1f4:
            java.lang.String r6 = "AES-128"
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L205
            java.util.regex.Pattern r0 = com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_URI
            java.lang.String r0 = parseStringAttr(r5, r0, r2)
            r38 = r0
            goto L1f1
        L205:
            java.lang.String r6 = "SAMPLE-AES"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L1f1
            java.lang.String r0 = parseStringAttr(r5, r1, r2)
            java.util.regex.Pattern r1 = com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_URI
            java.lang.String r1 = parseStringAttr(r5, r1, r2)
            java.util.regex.Pattern r6 = com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_KEYFORMATVERSIONS
            java.lang.String r5 = parseStringAttr(r5, r6, r2)
            r46 = r0
            r38 = r1
            r47 = r5
            goto L1f1
        L224:
            r0 = r61
        L226:
            r1 = r56
            r6 = r57
            r7 = r58
            goto L53
        L22e:
            r58 = r7
            java.lang.String r0 = "#EXT-X-BYTERANGE"
            boolean r0 = r5.startsWith(r0)
            if (r0 == 0) goto L259
            java.util.regex.Pattern r0 = com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_BYTERANGE
            java.lang.String r0 = parseStringAttr(r5, r0, r2)
            java.lang.String[] r0 = r0.split(r1)
            r1 = r0[r54]
            long r42 = java.lang.Long.parseLong(r1)
            int r1 = r0.length
            r6 = 1
            if (r1 <= r6) goto L254
            r0 = r0[r6]
            long r0 = java.lang.Long.parseLong(r0)
            r28 = r0
        L254:
            r0 = r61
            r35 = r11
            goto L226
        L259:
            r6 = 1
            java.lang.String r0 = "#EXT-X-DISCONTINUITY-SEQUENCE"
            boolean r0 = r5.startsWith(r0)
            r1 = 58
            if (r0 == 0) goto L27f
            int r0 = r5.indexOf(r1)
            int r0 = r0 + r6
            java.lang.String r0 = r5.substring(r0)
            int r22 = java.lang.Integer.parseInt(r0)
            r0 = r61
            r35 = r11
            r1 = r56
            r6 = r57
            r7 = r58
            r21 = 1
            goto L53
        L27f:
            java.lang.String r0 = "#EXT-X-DISCONTINUITY"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L28a
            int r40 = r40 + 1
            goto L254
        L28a:
            java.lang.String r0 = "#EXT-X-PROGRAM-DATE-TIME"
            boolean r0 = r5.startsWith(r0)
            if (r0 == 0) goto L2bc
            int r0 = (r9 > r19 ? 1 : (r9 == r19 ? 0 : -1))
            if (r0 != 0) goto L2ad
            int r0 = r5.indexOf(r1)
            r55 = 1
            int r0 = r0 + 1
            java.lang.String r0 = r5.substring(r0)
            long r0 = com.google.android.exoplayer2.util.Util.parseXsDateTime(r0)
            long r0 = com.google.android.exoplayer2.C.msToUs(r0)
            long r9 = r0 - r44
            goto L254
        L2ad:
            r55 = 1
        L2af:
            r34 = r40
            r35 = r44
            r31 = r48
            r32 = r51
            r44 = r53
            r1 = 0
            goto L3ca
        L2bc:
            r55 = 1
            java.lang.String r0 = "#EXT-X-GAP"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L2ce
            r0 = r61
            r35 = r11
            r53 = r55
            goto L226
        L2ce:
            java.lang.String r0 = "#EXT-X-INDEPENDENT-SEGMENTS"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L2de
            r0 = r61
            r35 = r11
            r18 = r55
            goto L226
        L2de:
            java.lang.String r0 = "#EXT-X-ENDLIST"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L2ee
            r0 = r61
            r35 = r11
            r14 = r55
            goto L226
        L2ee:
            java.lang.String r0 = "#"
            boolean r0 = r5.startsWith(r0)
            if (r0 != 0) goto L2af
            if (r38 != 0) goto L2fb
            r39 = 0
            goto L306
        L2fb:
            if (r11 == 0) goto L300
            r39 = r11
            goto L306
        L300:
            java.lang.String r35 = java.lang.Long.toHexString(r49)
            r39 = r35
        L306:
            r0 = 1
            long r49 = r49 + r0
            int r0 = (r42 > r25 ? 1 : (r42 == r25 ? 0 : -1))
            if (r0 != 0) goto L310
            r28 = r19
        L310:
            if (r41 != 0) goto L354
            boolean r1 = r4.isEmpty()
            if (r1 != 0) goto L354
            java.util.Collection r1 = r4.values()
            r6 = r54
            com.google.android.exoplayer2.drm.DrmInitData$SchemeData[] r7 = new com.google.android.exoplayer2.drm.DrmInitData.SchemeData[r6]
            java.lang.Object[] r1 = r1.toArray(r7)
            com.google.android.exoplayer2.drm.DrmInitData$SchemeData[] r1 = (com.google.android.exoplayer2.drm.DrmInitData.SchemeData[]) r1
            com.google.android.exoplayer2.drm.DrmInitData r7 = new com.google.android.exoplayer2.drm.DrmInitData
            r7.<init>(r12, r1)
            if (r27 != 0) goto L350
            int r8 = r1.length
            com.google.android.exoplayer2.drm.DrmInitData$SchemeData[] r8 = new com.google.android.exoplayer2.drm.DrmInitData.SchemeData[r8]
            r60 = r0
        L332:
            int r0 = r1.length
            if (r6 >= r0) goto L345
            r0 = r1[r6]
            r32 = r1
            r1 = 0
            com.google.android.exoplayer2.drm.DrmInitData$SchemeData r0 = r0.copyWithData(r1)
            r8[r6] = r0
            int r6 = r6 + 1
            r1 = r32
            goto L332
        L345:
            r1 = 0
            com.google.android.exoplayer2.drm.DrmInitData r0 = new com.google.android.exoplayer2.drm.DrmInitData
            r0.<init>(r12, r8)
            r27 = r0
        L34d:
            r37 = r7
            goto L359
        L350:
            r60 = r0
            r1 = 0
            goto L34d
        L354:
            r60 = r0
            r1 = 0
            r37 = r41
        L359:
            if (r46 == 0) goto L392
            java.lang.String r0 = ".mp4"
            boolean r0 = r5.endsWith(r0)
            if (r0 != 0) goto L377
            int r0 = r5.length()
            int r0 = r0 + (-4)
            java.lang.String r6 = ".m4"
            boolean r0 = r5.startsWith(r6, r0)
            if (r0 == 0) goto L372
            goto L377
        L372:
            r34 = r40
            r40 = r28
            goto L37a
        L377:
            r31 = 3
            goto L372
        L37a:
            com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist$Segment r28 = new com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist$Segment
            java.lang.String r29 = replaceVariableReferences(r5, r2)
            r35 = r44
            r45 = r31
            r31 = r48
            r48 = 0
            r32 = r51
            r44 = r53
            r28.<init>(r29, r30, r31, r32, r34, r35, r37, r38, r39, r40, r42, r44, r45, r46, r47, r48)
        L38f:
            r0 = r28
            goto L3a8
        L392:
            r34 = r40
            r35 = r44
            r31 = r48
            r32 = r51
            r44 = r53
            r40 = r28
            com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist$Segment r28 = new com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist$Segment
            java.lang.String r29 = replaceVariableReferences(r5, r2)
            r28.<init>(r29, r30, r31, r32, r34, r35, r37, r38, r39, r40, r42, r44)
            goto L38f
        L3a8:
            r3.add(r0)
            long r44 = r35 + r32
            if (r60 == 0) goto L3b2
            long r28 = r40 + r42
            goto L3b4
        L3b2:
            r28 = r40
        L3b4:
            r0 = r61
            r35 = r11
            r48 = r13
            r51 = r19
            r42 = r25
            r40 = r34
            r41 = r37
            r1 = r56
            r6 = r57
            r7 = r58
            goto L51
        L3ca:
            r0 = r61
            r48 = r31
            r51 = r32
            r40 = r34
            r53 = r44
            r1 = r56
            r6 = r57
            r7 = r58
            r44 = r35
            r35 = r11
            goto L53
        L3e0:
            r56 = r1
            r57 = r6
            r58 = r7
            r55 = 1
            com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist r0 = new com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist
            int r1 = (r9 > r19 ? 1 : (r9 == r19 ? 0 : -1))
            if (r1 == 0) goto L406
            r20 = r55
        L3f0:
            r5 = r63
            r19 = r14
            r11 = r21
            r12 = r22
            r13 = r23
            r21 = r27
            r4 = r56
            r6 = r57
            r7 = r58
            r22 = r3
            r3 = r0
            goto L409
        L406:
            r20 = 0
            goto L3f0
        L409:
            r3.<init>(r4, r5, r6, r7, r9, r11, r12, r13, r15, r16, r18, r19, r20, r21, r22)
            return r3
    }

    private static boolean parseOptionalBooleanAttribute(java.lang.String r0, java.util.regex.Pattern r1, boolean r2) {
            java.util.regex.Matcher r0 = r1.matcher(r0)
            boolean r1 = r0.find()
            if (r1 == 0) goto L16
            r1 = 1
            java.lang.String r0 = r0.group(r1)
            java.lang.String r1 = "YES"
            boolean r0 = r0.equals(r1)
            return r0
        L16:
            return r2
    }

    private static int parseOptionalIntAttr(java.lang.String r0, java.util.regex.Pattern r1, int r2) {
            java.util.regex.Matcher r0 = r1.matcher(r0)
            boolean r1 = r0.find()
            if (r1 == 0) goto L14
            r1 = 1
            java.lang.String r0 = r0.group(r1)
            int r0 = java.lang.Integer.parseInt(r0)
            return r0
        L14:
            return r2
    }

    private static java.lang.String parseOptionalStringAttr(java.lang.String r0, java.util.regex.Pattern r1, java.lang.String r2, java.util.Map<java.lang.String, java.lang.String> r3) {
            java.util.regex.Matcher r0 = r1.matcher(r0)
            boolean r1 = r0.find()
            if (r1 == 0) goto Lf
            r1 = 1
            java.lang.String r2 = r0.group(r1)
        Lf:
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L1d
            if (r2 != 0) goto L18
            goto L1d
        L18:
            java.lang.String r0 = replaceVariableReferences(r2, r3)
            return r0
        L1d:
            return r2
    }

    private static java.lang.String parseOptionalStringAttr(java.lang.String r1, java.util.regex.Pattern r2, java.util.Map<java.lang.String, java.lang.String> r3) {
            r0 = 0
            java.lang.String r1 = parseOptionalStringAttr(r1, r2, r0, r3)
            return r1
    }

    private static int parseRoleFlags(java.lang.String r1, java.util.Map<java.lang.String, java.lang.String> r2) {
            java.util.regex.Pattern r0 = com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_CHARACTERISTICS
            java.lang.String r1 = parseOptionalStringAttr(r1, r0, r2)
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            r0 = 0
            if (r2 == 0) goto Le
            return r0
        Le:
            java.lang.String r2 = ","
            java.lang.String[] r1 = com.google.android.exoplayer2.util.Util.split(r1, r2)
            java.lang.String r2 = "public.accessibility.describes-video"
            boolean r2 = com.google.android.exoplayer2.util.Util.contains(r1, r2)
            if (r2 == 0) goto L1e
            r0 = 512(0x200, float:7.17E-43)
        L1e:
            java.lang.String r2 = "public.accessibility.transcribes-spoken-dialog"
            boolean r2 = com.google.android.exoplayer2.util.Util.contains(r1, r2)
            if (r2 == 0) goto L28
            r0 = r0 | 4096(0x1000, float:5.74E-42)
        L28:
            java.lang.String r2 = "public.accessibility.describes-music-and-sound"
            boolean r2 = com.google.android.exoplayer2.util.Util.contains(r1, r2)
            if (r2 == 0) goto L32
            r0 = r0 | 1024(0x400, float:1.435E-42)
        L32:
            java.lang.String r2 = "public.easy-to-read"
            boolean r1 = com.google.android.exoplayer2.util.Util.contains(r1, r2)
            if (r1 == 0) goto L3d
            r1 = r0 | 8192(0x2000, float:1.148E-41)
            return r1
        L3d:
            return r0
    }

    private static int parseSelectionFlags(java.lang.String r3) {
            java.util.regex.Pattern r0 = com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_DEFAULT
            r1 = 0
            boolean r0 = parseOptionalBooleanAttribute(r3, r0, r1)
            java.util.regex.Pattern r2 = com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_FORCED
            boolean r2 = parseOptionalBooleanAttribute(r3, r2, r1)
            if (r2 == 0) goto L11
            r0 = r0 | 2
        L11:
            java.util.regex.Pattern r2 = com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_AUTOSELECT
            boolean r3 = parseOptionalBooleanAttribute(r3, r2, r1)
            if (r3 == 0) goto L1c
            r3 = r0 | 4
            return r3
        L1c:
            return r0
    }

    private static java.lang.String parseStringAttr(java.lang.String r2, java.util.regex.Pattern r3, java.util.Map<java.lang.String, java.lang.String> r4) throws com.google.android.exoplayer2.ParserException {
            java.lang.String r4 = parseOptionalStringAttr(r2, r3, r4)
            if (r4 == 0) goto L7
            return r4
        L7:
            com.google.android.exoplayer2.ParserException r4 = new com.google.android.exoplayer2.ParserException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Couldn't match "
            r0.<init>(r1)
            java.lang.String r3 = r3.pattern()
            r0.append(r3)
            java.lang.String r3 = " in "
            r0.append(r3)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            r4.<init>(r2)
            throw r4
    }

    private static java.lang.String replaceVariableReferences(java.lang.String r3, java.util.Map<java.lang.String, java.lang.String> r4) {
            java.util.regex.Pattern r0 = com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.REGEX_VARIABLE_REFERENCE
            java.util.regex.Matcher r3 = r0.matcher(r3)
            java.lang.StringBuffer r0 = new java.lang.StringBuffer
            r0.<init>()
        Lb:
            boolean r1 = r3.find()
            if (r1 == 0) goto L2a
            r1 = 1
            java.lang.String r1 = r3.group(r1)
            boolean r2 = r4.containsKey(r1)
            if (r2 == 0) goto Lb
            java.lang.Object r1 = r4.get(r1)
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r1 = java.util.regex.Matcher.quoteReplacement(r1)
            r3.appendReplacement(r0, r1)
            goto Lb
        L2a:
            r3.appendTail(r0)
            java.lang.String r3 = r0.toString()
            return r3
    }

    private static int skipIgnorableWhitespace(java.io.BufferedReader r1, boolean r2, int r3) throws java.io.IOException {
        L0:
            r0 = -1
            if (r3 == r0) goto L16
            boolean r0 = java.lang.Character.isWhitespace(r3)
            if (r0 == 0) goto L16
            if (r2 != 0) goto L11
            boolean r0 = com.google.android.exoplayer2.util.Util.isLinebreak(r3)
            if (r0 != 0) goto L16
        L11:
            int r3 = r1.read()
            goto L0
        L16:
            return r3
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.exoplayer2.upstream.ParsingLoadable.Parser
    public com.google.android.exoplayer2.source.hls.playlist.HlsPlaylist parse(android.net.Uri r4, java.io.InputStream r5) throws java.io.IOException {
            r3 = this;
            java.io.BufferedReader r0 = new java.io.BufferedReader
            java.io.InputStreamReader r1 = new java.io.InputStreamReader
            r1.<init>(r5)
            r0.<init>(r1)
            java.util.ArrayDeque r5 = new java.util.ArrayDeque
            r5.<init>()
            boolean r1 = checkPlaylistHeader(r0)     // Catch: java.lang.Throwable -> L42
            if (r1 == 0) goto Laa
        L15:
            java.lang.String r1 = r0.readLine()     // Catch: java.lang.Throwable -> L42
            if (r1 == 0) goto L9f
            java.lang.String r1 = r1.trim()     // Catch: java.lang.Throwable -> L42
            boolean r2 = r1.isEmpty()     // Catch: java.lang.Throwable -> L42
            if (r2 == 0) goto L26
            goto L15
        L26:
            java.lang.String r2 = "#EXT-X-STREAM-INF"
            boolean r2 = r1.startsWith(r2)     // Catch: java.lang.Throwable -> L42
            if (r2 == 0) goto L44
            r5.add(r1)     // Catch: java.lang.Throwable -> L42
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser$LineIterator r3 = new com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser$LineIterator     // Catch: java.lang.Throwable -> L42
            r3.<init>(r5, r0)     // Catch: java.lang.Throwable -> L42
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L42
            com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist r3 = parseMasterPlaylist(r3, r4)     // Catch: java.lang.Throwable -> L42
            com.google.android.exoplayer2.util.Util.closeQuietly(r0)
            return r3
        L42:
            r3 = move-exception
            goto Lb2
        L44:
            java.lang.String r2 = "#EXT-X-TARGETDURATION"
            boolean r2 = r1.startsWith(r2)     // Catch: java.lang.Throwable -> L42
            if (r2 != 0) goto L89
            java.lang.String r2 = "#EXT-X-MEDIA-SEQUENCE"
            boolean r2 = r1.startsWith(r2)     // Catch: java.lang.Throwable -> L42
            if (r2 != 0) goto L89
            java.lang.String r2 = "#EXTINF"
            boolean r2 = r1.startsWith(r2)     // Catch: java.lang.Throwable -> L42
            if (r2 != 0) goto L89
            java.lang.String r2 = "#EXT-X-KEY"
            boolean r2 = r1.startsWith(r2)     // Catch: java.lang.Throwable -> L42
            if (r2 != 0) goto L89
            java.lang.String r2 = "#EXT-X-BYTERANGE"
            boolean r2 = r1.startsWith(r2)     // Catch: java.lang.Throwable -> L42
            if (r2 != 0) goto L89
            java.lang.String r2 = "#EXT-X-DISCONTINUITY"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Throwable -> L42
            if (r2 != 0) goto L89
            java.lang.String r2 = "#EXT-X-DISCONTINUITY-SEQUENCE"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Throwable -> L42
            if (r2 != 0) goto L89
            java.lang.String r2 = "#EXT-X-ENDLIST"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Throwable -> L42
            if (r2 == 0) goto L85
            goto L89
        L85:
            r5.add(r1)     // Catch: java.lang.Throwable -> L42
            goto L15
        L89:
            r5.add(r1)     // Catch: java.lang.Throwable -> L42
            com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist r3 = r3.masterPlaylist     // Catch: java.lang.Throwable -> L42
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser$LineIterator r1 = new com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser$LineIterator     // Catch: java.lang.Throwable -> L42
            r1.<init>(r5, r0)     // Catch: java.lang.Throwable -> L42
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L42
            com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist r3 = parseMediaPlaylist(r3, r1, r4)     // Catch: java.lang.Throwable -> L42
            com.google.android.exoplayer2.util.Util.closeQuietly(r0)
            return r3
        L9f:
            com.google.android.exoplayer2.util.Util.closeQuietly(r0)
            com.google.android.exoplayer2.ParserException r3 = new com.google.android.exoplayer2.ParserException
            java.lang.String r4 = "Failed to parse the playlist, could not identify any tags."
            r3.<init>(r4)
            throw r3
        Laa:
            com.google.android.exoplayer2.source.UnrecognizedInputFormatException r3 = new com.google.android.exoplayer2.source.UnrecognizedInputFormatException     // Catch: java.lang.Throwable -> L42
            java.lang.String r5 = "Input does not start with the #EXTM3U header."
            r3.<init>(r5, r4)     // Catch: java.lang.Throwable -> L42
            throw r3     // Catch: java.lang.Throwable -> L42
        Lb2:
            com.google.android.exoplayer2.util.Util.closeQuietly(r0)
            throw r3
    }

    @Override // com.google.android.exoplayer2.upstream.ParsingLoadable.Parser
    public /* bridge */ /* synthetic */ com.google.android.exoplayer2.source.hls.playlist.HlsPlaylist parse(android.net.Uri r1, java.io.InputStream r2) throws java.io.IOException {
            r0 = this;
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylist r0 = r0.parse(r1, r2)
            return r0
    }
}
