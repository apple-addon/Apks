package com.apple.android.music.playback.player.mediasource;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class AppleHlsPlaylistParser implements com.google.android.exoplayer2.upstream.ParsingLoadable.Parser<com.google.android.exoplayer2.source.hls.playlist.HlsPlaylist> {
    private static final java.lang.String ATTR_CLOSED_CAPTIONS_NONE = "CLOSED-CAPTIONS=NONE";
    private static final java.lang.String AUDIO_GROUP_BINAURAL = "binaural";
    private static final java.lang.String AUDIO_GROUP_DOWNMIX = "downmix";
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
    private static final java.util.regex.Pattern REGEX_BIT_DEPTH = null;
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
    private java.lang.String dedicateDownloadedPlaylist;
    private final com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist masterPlaylist;
    private final boolean persistentEncryptionKey;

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
            com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_AVERAGE_BANDWIDTH = r0
            java.lang.String r0 = "VIDEO=\"(.+?)\""
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_VIDEO = r0
            java.lang.String r0 = "AUDIO=\"(.+?)\""
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_AUDIO = r0
            java.lang.String r0 = "SUBTITLES=\"(.+?)\""
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_SUBTITLES = r0
            java.lang.String r0 = "CLOSED-CAPTIONS=\"(.+?)\""
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_CLOSED_CAPTIONS = r0
            java.lang.String r0 = "[^-]BANDWIDTH=(\\d+)\\b"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_BANDWIDTH = r0
            java.lang.String r0 = "CHANNELS=\"(.+?)\""
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_CHANNELS = r0
            java.lang.String r0 = "CODECS=\"(.+?)\""
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_CODECS = r0
            java.lang.String r0 = "RESOLUTION=(\\d+x\\d+)"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_RESOLUTION = r0
            java.lang.String r0 = "FRAME-RATE=([\\d\\.]+)\\b"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_FRAME_RATE = r0
            java.lang.String r0 = "#EXT-X-TARGETDURATION:(\\d+)\\b"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_TARGET_DURATION = r0
            java.lang.String r0 = "#EXT-X-VERSION:(\\d+)\\b"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_VERSION = r0
            java.lang.String r0 = "#EXT-X-PLAYLIST-TYPE:(.+)\\b"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_PLAYLIST_TYPE = r0
            java.lang.String r0 = "#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_MEDIA_SEQUENCE = r0
            java.lang.String r0 = "#EXTINF:([\\d\\.]+)\\b"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_MEDIA_DURATION = r0
            java.lang.String r0 = "#EXTINF:[\\d\\.]+\\b,(.+)"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_MEDIA_TITLE = r0
            java.lang.String r0 = "TIME-OFFSET=(-?[\\d\\.]+)\\b"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_TIME_OFFSET = r0
            java.lang.String r0 = "#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_BYTERANGE = r0
            java.lang.String r0 = "BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\""
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_ATTR_BYTERANGE = r0
            java.lang.String r0 = "BIT-DEPTH=(\\d+)\\b"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_BIT_DEPTH = r0
            java.lang.String r0 = "URI=\"(.+?)\""
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_URI = r0
            java.lang.String r0 = "IV=([^,.*]+)"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_IV = r0
            java.lang.String r0 = "SAMPLE-RATE=(\\d+)\\b"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_SAMPLERATE = r0
            java.lang.String r0 = "KEYFORMAT=\"(.+?)\""
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_KEYFORMAT = r0
            java.lang.String r0 = "KEYFORMATVERSIONS=\"(.+?)\""
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_KEYFORMATVERSIONS = r0
            java.lang.String r0 = "METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(?:,|$)"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_METHOD = r0
            java.lang.String r0 = "TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_TYPE = r0
            java.lang.String r0 = "LANGUAGE=\"(.+?)\""
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_LANGUAGE = r0
            java.lang.String r0 = "NAME=\"(.+?)\""
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_NAME = r0
            java.lang.String r0 = "GROUP-ID=\"(.+?)\""
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_GROUP_ID = r0
            java.lang.String r0 = "CHARACTERISTICS=\"(.+?)\""
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_CHARACTERISTICS = r0
            java.lang.String r0 = "INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\""
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_INSTREAM_ID = r0
            java.lang.String r0 = "AUTOSELECT"
            java.util.regex.Pattern r0 = compileBooleanAttrPattern(r0)
            com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_AUTOSELECT = r0
            java.lang.String r0 = "DEFAULT"
            java.util.regex.Pattern r0 = compileBooleanAttrPattern(r0)
            com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_DEFAULT = r0
            java.lang.String r0 = "FORCED"
            java.util.regex.Pattern r0 = compileBooleanAttrPattern(r0)
            com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_FORCED = r0
            java.lang.String r0 = "VALUE=\"(.+?)\""
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_VALUE = r0
            java.lang.String r0 = "IMPORT=\"(.+?)\""
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_IMPORT = r0
            java.lang.String r0 = "\\{\\$([a-zA-Z0-9\\-_]+)\\}"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_VARIABLE_REFERENCE = r0
            return
    }

    public AppleHlsPlaylistParser(com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.masterPlaylist = r1
            r0.persistentEncryptionKey = r2
            return
    }

    public AppleHlsPlaylistParser(boolean r2) {
            r1 = this;
            com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist r0 = com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist.EMPTY
            r1.<init>(r0, r2)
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
            java.util.regex.Pattern r0 = com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_KEYFORMATVERSIONS
            java.lang.String r1 = "1"
            java.lang.String r0 = parseOptionalStringAttr(r6, r0, r1, r8)
            java.lang.String r2 = "urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed"
            boolean r2 = r2.equals(r7)
            r3 = 0
            r4 = 44
            java.lang.String r5 = "video/mp4"
            if (r2 == 0) goto L2f
            java.util.regex.Pattern r7 = com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_URI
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
            java.util.regex.Pattern r7 = com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_URI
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

    private static com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist parseMasterPlaylist(com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.LineIterator r42, java.lang.String r43, java.lang.String r44) throws java.io.IOException {
            r1 = r43
            r0 = r44
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            java.util.HashMap r11 = new java.util.HashMap
            r11.<init>()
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
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>()
            java.util.HashMap r15 = new java.util.HashMap
            r15.<init>()
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            r16 = 1
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            r18 = r10
            r10 = 0
            r17 = 0
        L4c:
            boolean r19 = r42.hasNext()
            r20 = -1082130432(0xffffffffbf800000, float:-1.0)
            java.lang.String r3 = "/"
            if (r19 == 0) goto L230
            r19 = r10
            java.lang.String r10 = r42.next()
            r22 = r9
            java.lang.String r9 = "#EXT"
            boolean r9 = r10.startsWith(r9)
            if (r9 == 0) goto L69
            r14.add(r10)
        L69:
            java.lang.String r9 = "#EXT-X-DEFINE"
            boolean r9 = r10.startsWith(r9)
            if (r9 == 0) goto L87
            java.util.regex.Pattern r3 = com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_NAME
            java.lang.String r3 = parseStringAttr(r10, r3, r11)
            java.util.regex.Pattern r9 = com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_VALUE
            java.lang.String r9 = parseStringAttr(r10, r9, r11)
            r11.put(r3, r9)
            r10 = r2
            r24 = r8
            r23 = r14
            goto L21d
        L87:
            java.lang.String r9 = "#EXT-X-INDEPENDENT-SEGMENTS"
            boolean r9 = r10.equals(r9)
            if (r9 == 0) goto L94
            r10 = r16
            r9 = r22
            goto L4c
        L94:
            java.lang.String r9 = "#EXT-X-MEDIA"
            boolean r9 = r10.startsWith(r9)
            if (r9 == 0) goto Le0
            r12.add(r10)
            java.util.regex.Pattern r9 = com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_GROUP_ID
            java.lang.String r9 = parseStringAttr(r10, r9, r11)
            r23 = r14
            java.util.regex.Pattern r14 = com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_SAMPLERATE
            r24 = r8
            r8 = -1
            int r14 = parseOptionalIntAttr(r10, r14, r8)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r14)
            r15.put(r9, r8)
            java.util.regex.Pattern r8 = com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_BIT_DEPTH
            r14 = 0
            int r8 = parseOptionalIntAttr(r10, r8, r14)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            r2.put(r9, r8)
            java.util.regex.Pattern r8 = com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_CHANNELS
            java.lang.String r8 = parseOptionalStringAttr(r10, r8, r11)
            if (r8 == 0) goto L1d7
            java.lang.String[] r3 = com.google.android.exoplayer2.util.Util.splitAtFirst(r8, r3)     // Catch: java.lang.NumberFormatException -> L1d7
            r3 = r3[r14]     // Catch: java.lang.NumberFormatException -> L1d7
            int r3 = java.lang.Integer.parseInt(r3)     // Catch: java.lang.NumberFormatException -> L1d7
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.NumberFormatException -> L1d7
            r4.put(r9, r3)     // Catch: java.lang.NumberFormatException -> L1d7
            goto L1d7
        Le0:
            r24 = r8
            r23 = r14
            java.lang.String r3 = "#EXT-X-SESSION-KEY"
            boolean r3 = r10.startsWith(r3)
            if (r3 == 0) goto L112
            java.util.regex.Pattern r3 = com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_KEYFORMAT
            java.lang.String r8 = "identity"
            java.lang.String r3 = parseOptionalStringAttr(r10, r3, r8, r11)
            com.google.android.exoplayer2.drm.DrmInitData$SchemeData r3 = parseDrmSchemeData(r10, r3, r11)
            if (r3 == 0) goto L1d7
            java.util.regex.Pattern r8 = com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_METHOD
            java.lang.String r8 = parseStringAttr(r10, r8, r11)
            java.lang.String r8 = parseEncryptionScheme(r8)
            com.google.android.exoplayer2.drm.DrmInitData r9 = new com.google.android.exoplayer2.drm.DrmInitData
            com.google.android.exoplayer2.drm.DrmInitData$SchemeData[] r3 = new com.google.android.exoplayer2.drm.DrmInitData.SchemeData[]{r3}
            r9.<init>(r8, r3)
            r13.add(r9)
            goto L1d7
        L112:
            java.lang.String r3 = "#EXT-X-STREAM-INF"
            boolean r3 = r10.startsWith(r3)
            if (r3 == 0) goto L1d7
            java.lang.String r3 = "CLOSED-CAPTIONS=NONE"
            boolean r3 = r10.contains(r3)
            r17 = r17 | r3
            java.util.regex.Pattern r3 = com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_BANDWIDTH
            int r31 = parseIntAttr(r10, r3)
            java.util.regex.Pattern r3 = com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_AVERAGE_BANDWIDTH
            r8 = -1
            parseOptionalIntAttr(r10, r3, r8)
            java.util.regex.Pattern r3 = com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_CODECS
            java.lang.String r29 = parseOptionalStringAttr(r10, r3, r11)
            java.util.regex.Pattern r3 = com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_RESOLUTION
            java.lang.String r3 = parseOptionalStringAttr(r10, r3, r11)
            if (r3 == 0) goto L15b
            java.lang.String r9 = "x"
            java.lang.String[] r3 = r3.split(r9)
            r21 = 0
            r9 = r3[r21]
            int r9 = java.lang.Integer.parseInt(r9)
            r3 = r3[r16]
            int r3 = java.lang.Integer.parseInt(r3)
            if (r9 <= 0) goto L154
            if (r3 > 0) goto L156
        L154:
            r3 = r8
            r9 = r3
        L156:
            r33 = r3
            r32 = r9
            goto L15f
        L15b:
            r32 = r8
            r33 = r32
        L15f:
            java.util.regex.Pattern r3 = com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_FRAME_RATE
            java.lang.String r3 = parseOptionalStringAttr(r10, r3, r11)
            if (r3 == 0) goto L16b
            float r20 = java.lang.Float.parseFloat(r3)
        L16b:
            r34 = r20
            java.util.regex.Pattern r3 = com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_VIDEO
            java.lang.String r3 = parseOptionalStringAttr(r10, r3, r11)
            java.util.regex.Pattern r9 = com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_AUDIO
            java.lang.String r9 = parseOptionalStringAttr(r10, r9, r11)
            java.util.regex.Pattern r14 = com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_SUBTITLES
            java.lang.String r40 = parseOptionalStringAttr(r10, r14, r11)
            java.util.regex.Pattern r14 = com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_CLOSED_CAPTIONS
            java.lang.String r41 = parseOptionalStringAttr(r10, r14, r11)
            boolean r10 = r42.hasNext()
            if (r10 == 0) goto L228
            java.lang.String r10 = r42.next()
            java.lang.String r10 = replaceVariableReferences(r10, r11)
            android.net.Uri r10 = com.google.android.exoplayer2.util.UriUtil.resolveToUri(r1, r10)
            boolean r14 = r15.containsKey(r9)
            if (r14 == 0) goto L1aa
            java.lang.Object r14 = r15.get(r9)
            java.lang.Integer r14 = (java.lang.Integer) r14
            int r14 = r14.intValue()
            r35 = r14
            goto L1ac
        L1aa:
            r35 = r8
        L1ac:
            int r14 = r6.size()
            java.lang.String r25 = java.lang.Integer.toString(r14)
            r37 = 0
            r38 = 0
            r26 = 0
            java.lang.String r27 = "application/x-mpegURL"
            r28 = 0
            r30 = 0
            r36 = 0
            com.google.android.exoplayer2.Format r14 = com.google.android.exoplayer2.Format.createVideoContainerFormat(r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38)
            r8 = r31
            r38 = r3
            if (r0 == 0) goto L1d9
            java.lang.String r3 = r10.getLastPathSegment()
            boolean r3 = r0.equals(r3)
            if (r3 == 0) goto L1d7
            goto L1d9
        L1d7:
            r10 = r2
            goto L21d
        L1d9:
            java.lang.Object r3 = r2.get(r9)
            if (r3 != 0) goto L1e1
            r3 = 0
            goto L1eb
        L1e1:
            java.lang.Object r3 = r2.get(r9)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
        L1eb:
            r14.bitDepth = r3
            com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist$Variant r35 = new com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist$Variant
            r39 = r9
            r36 = r10
            r37 = r14
            r35.<init>(r36, r37, r38, r39, r40, r41)
            r9 = r35
            r3 = r36
            r6.add(r9)
            java.lang.Object r9 = r5.get(r3)
            java.util.ArrayList r9 = (java.util.ArrayList) r9
            if (r9 != 0) goto L20f
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            r5.put(r3, r9)
        L20f:
            com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry$VariantInfo r35 = new com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry$VariantInfo
            r10 = r2
            long r2 = (long) r8
            r36 = r2
            r35.<init>(r36, r38, r39, r40, r41)
            r2 = r35
            r9.add(r2)
        L21d:
            r2 = r10
            r10 = r19
            r9 = r22
            r14 = r23
            r8 = r24
            goto L4c
        L228:
            com.google.android.exoplayer2.ParserException r0 = new com.google.android.exoplayer2.ParserException
            java.lang.String r1 = "#EXT-X-STREAM-INF tag must be followed by another line"
            r0.<init>(r1)
            throw r0
        L230:
            r24 = r8
            r22 = r9
            r19 = r10
            r23 = r14
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.HashSet r2 = new java.util.HashSet
            r2.<init>()
            r4 = 0
        L243:
            int r8 = r6.size()
            r9 = 0
            if (r4 >= r8) goto L29f
            java.lang.Object r8 = r6.get(r4)
            com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist$Variant r8 = (com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist.Variant) r8
            android.net.Uri r10 = r8.url
            boolean r10 = r2.add(r10)
            if (r10 == 0) goto L295
            com.google.android.exoplayer2.Format r10 = r8.format
            com.google.android.exoplayer2.metadata.Metadata r10 = r10.metadata
            if (r10 != 0) goto L261
            r10 = r16
            goto L262
        L261:
            r10 = 0
        L262:
            com.google.android.exoplayer2.util.Assertions.checkState(r10)
            com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry r10 = new com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry
            android.net.Uri r14 = r8.url
            java.lang.Object r14 = r5.get(r14)
            java.util.ArrayList r14 = (java.util.ArrayList) r14
            java.lang.Object r14 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r14)
            java.util.List r14 = (java.util.List) r14
            r10.<init>(r9, r9, r14)
            com.google.android.exoplayer2.Format r9 = r8.format
            com.google.android.exoplayer2.metadata.Metadata r14 = new com.google.android.exoplayer2.metadata.Metadata
            r42 = r2
            r15 = r16
            com.google.android.exoplayer2.metadata.Metadata$Entry[] r2 = new com.google.android.exoplayer2.metadata.Metadata.Entry[r15]
            r21 = 0
            r2[r21] = r10
            r14.<init>(r2)
            com.google.android.exoplayer2.Format r2 = r9.copyWithMetadata(r14)
            com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist$Variant r2 = r8.copyWithFormat(r2)
            r0.add(r2)
            goto L299
        L295:
            r42 = r2
            r15 = r16
        L299:
            int r4 = r4 + r15
            r2 = r42
            r16 = r15
            goto L243
        L29f:
            r2 = r9
            r8 = r2
            r14 = 0
        L2a2:
            int r4 = r12.size()
            if (r14 >= r4) goto L4c3
            java.lang.Object r4 = r12.get(r14)
            java.lang.String r4 = (java.lang.String) r4
            java.util.regex.Pattern r5 = com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_GROUP_ID
            java.lang.String r5 = parseStringAttr(r4, r5, r11)
            java.util.regex.Pattern r10 = com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_NAME
            java.lang.String r10 = parseStringAttr(r4, r10, r11)
            java.util.regex.Pattern r15 = com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_URI
            java.lang.String r15 = parseOptionalStringAttr(r4, r15, r11)
            if (r15 != 0) goto L2c4
            r15 = r9
            goto L2c8
        L2c4:
            android.net.Uri r15 = com.google.android.exoplayer2.util.UriUtil.resolveToUri(r1, r15)
        L2c8:
            java.util.regex.Pattern r9 = com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_LANGUAGE
            java.lang.String r33 = parseOptionalStringAttr(r4, r9, r11)
            int r31 = parseSelectionFlags(r4)
            int r32 = parseRoleFlags(r4, r11)
            java.lang.String r9 = ":"
            java.lang.String r25 = J3.C1334e.a(r5, r9, r10)
            com.google.android.exoplayer2.metadata.Metadata r9 = new com.google.android.exoplayer2.metadata.Metadata
            com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry r1 = new com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry
            r44 = r2
            java.util.List r2 = java.util.Collections.EMPTY_LIST
            r1.<init>(r5, r10, r2)
            r26 = r1
            r2 = 1
            com.google.android.exoplayer2.metadata.Metadata$Entry[] r1 = new com.google.android.exoplayer2.metadata.Metadata.Entry[r2]
            r21 = 0
            r1[r21] = r26
            r9.<init>(r1)
            java.util.regex.Pattern r1 = com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_TYPE
            java.lang.String r1 = parseStringAttr(r4, r1, r11)
            r1.getClass()
            int r2 = r1.hashCode()
            switch(r2) {
                case -959297733: goto L326;
                case -333210994: goto L31b;
                case 62628790: goto L310;
                case 81665115: goto L305;
                default: goto L303;
            }
        L303:
            r1 = -1
            goto L330
        L305:
            java.lang.String r2 = "VIDEO"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L30e
            goto L303
        L30e:
            r1 = 3
            goto L330
        L310:
            java.lang.String r2 = "AUDIO"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L319
            goto L303
        L319:
            r1 = 2
            goto L330
        L31b:
            java.lang.String r2 = "CLOSED-CAPTIONS"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L324
            goto L303
        L324:
            r1 = 1
            goto L330
        L326:
            java.lang.String r2 = "SUBTITLES"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L32f
            goto L303
        L32f:
            r1 = 0
        L330:
            switch(r1) {
                case 0: goto L488;
                case 1: goto L438;
                case 2: goto L39e;
                case 3: goto L340;
                default: goto L333;
            }
        L333:
            r39 = r3
            r38 = r6
            r2 = r22
            r1 = r24
            r4 = 2
            r21 = 0
            goto L4af
        L340:
            com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist$Variant r1 = getVariantWithVideoGroup(r6, r5)
            if (r1 == 0) goto L362
            com.google.android.exoplayer2.Format r1 = r1.format
            java.lang.String r2 = r1.codecs
            r4 = 2
            java.lang.String r2 = com.google.android.exoplayer2.util.Util.getCodecsOfType(r2, r4)
            int r4 = r1.width
            r26 = r2
            int r2 = r1.height
            float r1 = r1.frameRate
            r34 = r1
            r33 = r2
            r29 = r26
            r36 = r32
            r32 = r4
            goto L36c
        L362:
            r34 = r20
            r36 = r32
            r29 = 0
            r32 = -1
            r33 = -1
        L36c:
            if (r29 == 0) goto L377
            java.lang.String r1 = com.google.android.exoplayer2.util.MimeTypes.getMediaMimeType(r29)
            r28 = r1
        L374:
            r35 = r31
            goto L37a
        L377:
            r28 = 0
            goto L374
        L37a:
            r31 = -1
            r37 = r36
            r36 = r35
            r35 = 0
            java.lang.String r27 = "application/x-mpegURL"
            r30 = 0
            r26 = r10
            com.google.android.exoplayer2.Format r1 = com.google.android.exoplayer2.Format.createVideoContainerFormat(r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37)
            r2 = r26
            com.google.android.exoplayer2.Format r1 = r1.copyWithMetadata(r9)
            if (r15 != 0) goto L395
            goto L333
        L395:
            com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist$Rendition r4 = new com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist$Rendition
            r4.<init>(r15, r1, r5, r2)
            r7.add(r4)
            goto L333
        L39e:
            r2 = r10
            com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist$Variant r1 = getVariantWithAudioGroup(r6, r5)
            if (r1 == 0) goto L3b1
            com.google.android.exoplayer2.Format r10 = r1.format
            java.lang.String r10 = r10.codecs
            r26 = r2
            r2 = 1
            java.lang.String r10 = com.google.android.exoplayer2.util.Util.getCodecsOfType(r10, r2)
            goto L3b4
        L3b1:
            r26 = r2
            r10 = 0
        L3b4:
            if (r10 == 0) goto L3bd
            java.lang.String r2 = com.google.android.exoplayer2.util.MimeTypes.getMediaMimeType(r10)
        L3ba:
            r38 = r6
            goto L3bf
        L3bd:
            r2 = 0
            goto L3ba
        L3bf:
            java.util.regex.Pattern r6 = com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_CHANNELS
            java.lang.String r4 = parseOptionalStringAttr(r4, r6, r11)
            if (r4 == 0) goto L3f7
            java.lang.String[] r6 = com.google.android.exoplayer2.util.Util.splitAtFirst(r4, r3)
            r21 = 0
            r6 = r6[r21]
            int r6 = java.lang.Integer.parseInt(r6)
            r39 = r3
            java.lang.String r3 = "audio/eac3"
            boolean r3 = r3.equals(r2)
            if (r3 == 0) goto L3ec
            java.lang.String r3 = "/JOC"
            boolean r3 = r4.endsWith(r3)
            if (r3 == 0) goto L3ec
            updateVariantToDolbyAtmosFormat(r1, r0, r5)
            java.lang.String r2 = "audio/eac3-joc"
            java.lang.String r10 = "ec+3"
        L3ec:
            r28 = r2
            r29 = r10
            r36 = r32
            r37 = r33
            r32 = r6
            goto L405
        L3f7:
            r39 = r3
            r21 = 0
            r28 = r2
            r29 = r10
            r36 = r32
            r37 = r33
            r32 = -1
        L405:
            r33 = -1
            r34 = 0
            java.lang.String r27 = "application/x-mpegURL"
            r30 = 0
            r35 = r31
            r31 = -1
            com.google.android.exoplayer2.Format r1 = com.google.android.exoplayer2.Format.createAudioContainerFormat(r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37)
            r2 = r26
            if (r15 != 0) goto L425
            r3 = r44
            r8 = r1
            r2 = r22
            r1 = r24
            r4 = 2
        L421:
            r16 = 1
            goto L4b3
        L425:
            com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist$Rendition r3 = new com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist$Rendition
            com.google.android.exoplayer2.Format r1 = r1.copyWithMetadata(r9)
            r3.<init>(r15, r1, r5, r2)
            r1 = r24
            r1.add(r3)
            r2 = r22
            r4 = 2
            goto L4af
        L438:
            r39 = r3
            r38 = r6
            r2 = r10
            r1 = r24
            r21 = 0
            java.util.regex.Pattern r3 = com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_INSTREAM_ID
            java.lang.String r3 = parseStringAttr(r4, r3, r11)
            java.lang.String r4 = "CC"
            boolean r4 = r3.startsWith(r4)
            if (r4 == 0) goto L45f
            r4 = 2
            java.lang.String r3 = r3.substring(r4)
            int r3 = java.lang.Integer.parseInt(r3)
            java.lang.String r5 = "application/cea-608"
        L45a:
            r34 = r3
            r28 = r5
            goto L46c
        L45f:
            r4 = 2
            r5 = 7
            java.lang.String r3 = r3.substring(r5)
            int r3 = java.lang.Integer.parseInt(r3)
            java.lang.String r5 = "application/cea-708"
            goto L45a
        L46c:
            if (r44 != 0) goto L474
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            goto L476
        L474:
            r3 = r44
        L476:
            r29 = 0
            r30 = -1
            r27 = 0
            r26 = r2
            com.google.android.exoplayer2.Format r2 = com.google.android.exoplayer2.Format.createTextContainerFormat(r25, r26, r27, r28, r29, r30, r31, r32, r33, r34)
            r3.add(r2)
            r2 = r22
            goto L421
        L488:
            r39 = r3
            r38 = r6
            r26 = r10
            r1 = r24
            r4 = 2
            r21 = 0
            r29 = 0
            r30 = -1
            java.lang.String r27 = "application/x-mpegURL"
            java.lang.String r28 = "text/vtt"
            com.google.android.exoplayer2.Format r2 = com.google.android.exoplayer2.Format.createTextContainerFormat(r25, r26, r27, r28, r29, r30, r31, r32, r33)
            r3 = r26
            com.google.android.exoplayer2.Format r2 = r2.copyWithMetadata(r9)
            com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist$Rendition r6 = new com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist$Rendition
            r6.<init>(r15, r2, r5, r3)
            r2 = r22
            r2.add(r6)
        L4af:
            r3 = r44
            goto L421
        L4b3:
            int r14 = r14 + 1
            r24 = r1
            r22 = r2
            r2 = r3
            r6 = r38
            r3 = r39
            r9 = 0
            r1 = r43
            goto L2a2
        L4c3:
            r44 = r2
            r2 = r22
            r1 = r24
            if (r17 == 0) goto L4d0
            java.util.List r3 = java.util.Collections.EMPTY_LIST
            r9 = r3
        L4ce:
            r3 = r0
            goto L4d3
        L4d0:
            r9 = r44
            goto L4ce
        L4d3:
            com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist r0 = new com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist
            r5 = r1
            r6 = r2
            r4 = r7
            r12 = r13
            r7 = r18
            r10 = r19
            r2 = r23
            r1 = r43
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return r0
    }

    private static com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist parseMediaPlaylist(com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist r61, boolean r62, com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.LineIterator r63, java.lang.String r64) throws java.io.IOException {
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
            boolean r31 = r63.hasNext()
            if (r31 == 0) goto L3e5
            r54 = 0
            java.lang.String r5 = r63.next()
            java.lang.String r11 = "#EXT"
            boolean r11 = r5.startsWith(r11)
            if (r11 == 0) goto L6a
            r6.add(r5)
        L6a:
            java.lang.String r11 = "#EXT-X-PLAYLIST-TYPE"
            boolean r11 = r5.startsWith(r11)
            r31 = 2
            if (r11 == 0) goto L8f
            java.util.regex.Pattern r11 = com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_PLAYLIST_TYPE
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
            java.util.regex.Pattern r7 = com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_TIME_OFFSET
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
            java.util.regex.Pattern r11 = com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_URI
            java.lang.String r11 = parseStringAttr(r5, r11, r2)
            r57 = r6
            java.util.regex.Pattern r6 = com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_ATTR_BYTERANGE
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
            r39 = r62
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
            java.util.regex.Pattern r1 = com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_TARGET_DURATION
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
            java.util.regex.Pattern r1 = com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_MEDIA_SEQUENCE
            long r49 = parseLongAttr(r5, r1)
            r35 = r11
            r23 = r49
            goto L116
        L130:
            java.lang.String r6 = "#EXT-X-VERSION"
            boolean r6 = r5.startsWith(r6)
            if (r6 == 0) goto L13f
            java.util.regex.Pattern r1 = com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_VERSION
            int r15 = parseIntAttr(r5, r1)
            goto L114
        L13f:
            java.lang.String r6 = "#EXT-X-DEFINE"
            boolean r6 = r5.startsWith(r6)
            if (r6 == 0) goto L17d
            java.util.regex.Pattern r1 = com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_IMPORT
            java.lang.String r1 = parseOptionalStringAttr(r5, r1, r2)
            if (r1 == 0) goto L15d
            java.util.Map<java.lang.String, java.lang.String> r5 = r0.variableDefinitions
            java.lang.Object r5 = r5.get(r1)
            java.lang.String r5 = (java.lang.String) r5
            if (r5 == 0) goto L16c
            r2.put(r1, r5)
            goto L16c
        L15d:
            java.util.regex.Pattern r1 = com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_NAME
            java.lang.String r1 = parseStringAttr(r5, r1, r2)
            java.util.regex.Pattern r6 = com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_VALUE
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
            goto L3cf
        L17d:
            java.lang.String r6 = "#EXTINF"
            boolean r6 = r5.startsWith(r6)
            if (r6 == 0) goto L1a0
            java.util.regex.Pattern r1 = com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_MEDIA_DURATION
            double r34 = parseDoubleAttr(r5, r1)
            double r0 = r34 * r32
            long r0 = (long) r0
            java.util.regex.Pattern r6 = com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_MEDIA_TITLE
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
            if (r0 == 0) goto L233
            java.util.regex.Pattern r0 = com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_METHOD
            java.lang.String r0 = parseStringAttr(r5, r0, r2)
            java.util.regex.Pattern r1 = com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_KEYFORMAT
            java.lang.String r6 = "identity"
            java.lang.String r11 = parseOptionalStringAttr(r5, r1, r6, r2)
            r58 = r7
            java.lang.String r7 = "NONE"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L1c8
            r4.clear()
            r35 = 0
            r41 = 0
            goto L229
        L1c8:
            java.util.regex.Pattern r7 = com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_IV
            java.lang.String r7 = parseOptionalStringAttr(r5, r7, r2)
            boolean r6 = r6.equals(r11)
            if (r6 != 0) goto L1f9
            java.lang.String r6 = "com.apple.streamingkeydelivery"
            boolean r8 = r6.equals(r11)
            if (r8 != 0) goto L1f9
            if (r11 != 0) goto L1df
            goto L1f9
        L1df:
            boolean r1 = r6.equals(r11)
            if (r1 == 0) goto L1f6
            if (r12 != 0) goto L1eb
            java.lang.String r12 = parseEncryptionScheme(r0)
        L1eb:
            com.google.android.exoplayer2.drm.DrmInitData$SchemeData r0 = parseDrmSchemeData(r5, r11, r2)
            if (r0 == 0) goto L1f6
            r4.put(r11, r0)
            r41 = 0
        L1f6:
            r35 = r7
            goto L229
        L1f9:
            java.lang.String r6 = "AES-128"
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L20a
            java.util.regex.Pattern r0 = com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_URI
            java.lang.String r0 = parseStringAttr(r5, r0, r2)
            r38 = r0
            goto L1f6
        L20a:
            java.lang.String r6 = "SAMPLE-AES"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L1f6
            java.lang.String r0 = parseStringAttr(r5, r1, r2)
            java.util.regex.Pattern r1 = com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_URI
            java.lang.String r1 = parseStringAttr(r5, r1, r2)
            java.util.regex.Pattern r6 = com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_KEYFORMATVERSIONS
            java.lang.String r5 = parseStringAttr(r5, r6, r2)
            r46 = r0
            r38 = r1
            r47 = r5
            goto L1f6
        L229:
            r0 = r61
        L22b:
            r1 = r56
            r6 = r57
            r7 = r58
            goto L53
        L233:
            r58 = r7
            java.lang.String r0 = "#EXT-X-BYTERANGE"
            boolean r0 = r5.startsWith(r0)
            if (r0 == 0) goto L25e
            java.util.regex.Pattern r0 = com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_BYTERANGE
            java.lang.String r0 = parseStringAttr(r5, r0, r2)
            java.lang.String[] r0 = r0.split(r1)
            r1 = r0[r54]
            long r42 = java.lang.Long.parseLong(r1)
            int r1 = r0.length
            r6 = 1
            if (r1 <= r6) goto L259
            r0 = r0[r6]
            long r0 = java.lang.Long.parseLong(r0)
            r28 = r0
        L259:
            r0 = r61
            r35 = r11
            goto L22b
        L25e:
            r6 = 1
            java.lang.String r0 = "#EXT-X-DISCONTINUITY-SEQUENCE"
            boolean r0 = r5.startsWith(r0)
            r1 = 58
            if (r0 == 0) goto L284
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
        L284:
            java.lang.String r0 = "#EXT-X-DISCONTINUITY"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L28f
            int r40 = r40 + 1
            goto L259
        L28f:
            java.lang.String r0 = "#EXT-X-PROGRAM-DATE-TIME"
            boolean r0 = r5.startsWith(r0)
            if (r0 == 0) goto L2c1
            int r0 = (r9 > r19 ? 1 : (r9 == r19 ? 0 : -1))
            if (r0 != 0) goto L2b2
            int r0 = r5.indexOf(r1)
            r55 = 1
            int r0 = r0 + 1
            java.lang.String r0 = r5.substring(r0)
            long r0 = com.google.android.exoplayer2.util.Util.parseXsDateTime(r0)
            long r0 = com.google.android.exoplayer2.C.msToUs(r0)
            long r9 = r0 - r44
            goto L259
        L2b2:
            r55 = 1
        L2b4:
            r34 = r40
            r35 = r44
            r31 = r48
            r32 = r51
            r44 = r53
            r1 = 0
            goto L3cf
        L2c1:
            r55 = 1
            java.lang.String r0 = "#EXT-X-GAP"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L2d3
            r0 = r61
            r35 = r11
            r53 = r55
            goto L22b
        L2d3:
            java.lang.String r0 = "#EXT-X-INDEPENDENT-SEGMENTS"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L2e3
            r0 = r61
            r35 = r11
            r18 = r55
            goto L22b
        L2e3:
            java.lang.String r0 = "#EXT-X-ENDLIST"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L2f3
            r0 = r61
            r35 = r11
            r14 = r55
            goto L22b
        L2f3:
            java.lang.String r0 = "#"
            boolean r0 = r5.startsWith(r0)
            if (r0 != 0) goto L2b4
            if (r38 != 0) goto L300
            r39 = 0
            goto L30b
        L300:
            if (r11 == 0) goto L305
            r39 = r11
            goto L30b
        L305:
            java.lang.String r35 = java.lang.Long.toHexString(r49)
            r39 = r35
        L30b:
            r0 = 1
            long r49 = r49 + r0
            int r0 = (r42 > r25 ? 1 : (r42 == r25 ? 0 : -1))
            if (r0 != 0) goto L315
            r28 = r19
        L315:
            if (r41 != 0) goto L359
            boolean r1 = r4.isEmpty()
            if (r1 != 0) goto L359
            java.util.Collection r1 = r4.values()
            r6 = r54
            com.google.android.exoplayer2.drm.DrmInitData$SchemeData[] r7 = new com.google.android.exoplayer2.drm.DrmInitData.SchemeData[r6]
            java.lang.Object[] r1 = r1.toArray(r7)
            com.google.android.exoplayer2.drm.DrmInitData$SchemeData[] r1 = (com.google.android.exoplayer2.drm.DrmInitData.SchemeData[]) r1
            com.google.android.exoplayer2.drm.DrmInitData r7 = new com.google.android.exoplayer2.drm.DrmInitData
            r7.<init>(r12, r1)
            if (r27 != 0) goto L355
            int r8 = r1.length
            com.google.android.exoplayer2.drm.DrmInitData$SchemeData[] r8 = new com.google.android.exoplayer2.drm.DrmInitData.SchemeData[r8]
            r60 = r0
        L337:
            int r0 = r1.length
            if (r6 >= r0) goto L34a
            r0 = r1[r6]
            r32 = r1
            r1 = 0
            com.google.android.exoplayer2.drm.DrmInitData$SchemeData r0 = r0.copyWithData(r1)
            r8[r6] = r0
            int r6 = r6 + 1
            r1 = r32
            goto L337
        L34a:
            r1 = 0
            com.google.android.exoplayer2.drm.DrmInitData r0 = new com.google.android.exoplayer2.drm.DrmInitData
            r0.<init>(r12, r8)
            r27 = r0
        L352:
            r37 = r7
            goto L35e
        L355:
            r60 = r0
            r1 = 0
            goto L352
        L359:
            r60 = r0
            r1 = 0
            r37 = r41
        L35e:
            if (r46 == 0) goto L397
            java.lang.String r0 = ".mp4"
            boolean r0 = r5.endsWith(r0)
            if (r0 != 0) goto L37c
            int r0 = r5.length()
            int r0 = r0 + (-4)
            java.lang.String r6 = ".m4"
            boolean r0 = r5.startsWith(r6, r0)
            if (r0 == 0) goto L377
            goto L37c
        L377:
            r34 = r40
            r40 = r28
            goto L37f
        L37c:
            r31 = 3
            goto L377
        L37f:
            com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist$Segment r28 = new com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist$Segment
            java.lang.String r29 = replaceVariableReferences(r5, r2)
            r35 = r44
            r32 = r51
            r44 = r53
            r45 = r31
            r31 = r48
            r48 = r62
            r28.<init>(r29, r30, r31, r32, r34, r35, r37, r38, r39, r40, r42, r44, r45, r46, r47, r48)
        L394:
            r0 = r28
            goto L3ad
        L397:
            r34 = r40
            r35 = r44
            r31 = r48
            r32 = r51
            r44 = r53
            r40 = r28
            com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist$Segment r28 = new com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist$Segment
            java.lang.String r29 = replaceVariableReferences(r5, r2)
            r28.<init>(r29, r30, r31, r32, r34, r35, r37, r38, r39, r40, r42, r44)
            goto L394
        L3ad:
            r3.add(r0)
            long r44 = r35 + r32
            if (r60 == 0) goto L3b7
            long r28 = r40 + r42
            goto L3b9
        L3b7:
            r28 = r40
        L3b9:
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
        L3cf:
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
        L3e5:
            r56 = r1
            r57 = r6
            r58 = r7
            r55 = 1
            com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist r0 = new com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist
            int r1 = (r9 > r19 ? 1 : (r9 == r19 ? 0 : -1))
            if (r1 == 0) goto L40b
            r20 = r55
        L3f5:
            r5 = r64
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
            goto L40e
        L40b:
            r20 = 0
            goto L3f5
        L40e:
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
            java.util.regex.Pattern r0 = com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_CHARACTERISTICS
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
            java.util.regex.Pattern r0 = com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_DEFAULT
            r1 = 0
            boolean r0 = parseOptionalBooleanAttribute(r3, r0, r1)
            java.util.regex.Pattern r2 = com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_FORCED
            boolean r2 = parseOptionalBooleanAttribute(r3, r2, r1)
            if (r2 == 0) goto L11
            r0 = r0 | 2
        L11:
            java.util.regex.Pattern r2 = com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_AUTOSELECT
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
            java.util.regex.Pattern r0 = com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser.REGEX_VARIABLE_REFERENCE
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

    private static void updateVariantToDolbyAtmosFormat(com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist.Variant r3, java.util.ArrayList<com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist.Variant> r4, java.lang.String r5) {
            com.google.android.exoplayer2.Format r3 = r3.format
            java.lang.String r3 = r3.codecs
            java.lang.String r0 = "ec+3"
            if (r3 == 0) goto Le
            java.lang.String r1 = "ec-3"
            java.lang.String r0 = r3.replaceAll(r1, r0)
        Le:
            r3 = 0
        Lf:
            int r1 = r4.size()
            if (r3 >= r1) goto L38
            java.lang.Object r1 = r4.get(r3)
            com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist$Variant r1 = (com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist.Variant) r1
            java.lang.String r2 = r1.audioGroupId
            if (r2 == 0) goto L35
            boolean r2 = r2.equals(r5)
            if (r2 == 0) goto L35
            com.google.android.exoplayer2.Format r5 = r1.format
            java.lang.String r2 = "audio/eac3-joc"
            com.google.android.exoplayer2.Format r5 = r5.copyWithMimeTypeAndCodec(r2, r0)
            com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist$Variant r5 = r1.copyWithFormat(r5)
            r4.set(r3, r5)
            return
        L35:
            int r3 = r3 + 1
            goto Lf
        L38:
            return
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.exoplayer2.upstream.ParsingLoadable.Parser
    public com.google.android.exoplayer2.source.hls.playlist.HlsPlaylist parse(android.net.Uri r4, java.io.InputStream r5) throws java.io.IOException {
            r3 = this;
            java.lang.String r0 = "Input does not start with the #EXTM3U header."
            java.io.BufferedReader r1 = new java.io.BufferedReader
            java.io.InputStreamReader r2 = new java.io.InputStreamReader
            r2.<init>(r5)
            r1.<init>(r2)
            java.util.ArrayDeque r5 = new java.util.ArrayDeque
            r5.<init>()
            r2 = 200(0xc8, float:2.8E-43)
            r1.mark(r2)     // Catch: java.lang.Throwable -> L4b
            boolean r2 = checkPlaylistHeader(r1)     // Catch: java.lang.Throwable -> L4b
            if (r2 == 0) goto Lb6
        L1c:
            java.lang.String r0 = r1.readLine()     // Catch: java.lang.Throwable -> L4b
            if (r0 == 0) goto Lab
            java.lang.String r0 = r0.trim()     // Catch: java.lang.Throwable -> L4b
            boolean r2 = r0.isEmpty()     // Catch: java.lang.Throwable -> L4b
            if (r2 == 0) goto L2d
            goto L1c
        L2d:
            java.lang.String r2 = "#EXT-X-STREAM-INF"
            boolean r2 = r0.startsWith(r2)     // Catch: java.lang.Throwable -> L4b
            if (r2 == 0) goto L4e
            r5.add(r0)     // Catch: java.lang.Throwable -> L4b
            com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser$LineIterator r0 = new com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser$LineIterator     // Catch: java.lang.Throwable -> L4b
            r0.<init>(r5, r1)     // Catch: java.lang.Throwable -> L4b
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L4b
            java.lang.String r3 = r3.dedicateDownloadedPlaylist     // Catch: java.lang.Throwable -> L4b
            com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist r3 = parseMasterPlaylist(r0, r4, r3)     // Catch: java.lang.Throwable -> L4b
            com.google.android.exoplayer2.util.Util.closeQuietly(r1)
            return r3
        L4b:
            r3 = move-exception
            goto Le4
        L4e:
            java.lang.String r2 = "#EXT-X-TARGETDURATION"
            boolean r2 = r0.startsWith(r2)     // Catch: java.lang.Throwable -> L4b
            if (r2 != 0) goto L93
            java.lang.String r2 = "#EXT-X-MEDIA-SEQUENCE"
            boolean r2 = r0.startsWith(r2)     // Catch: java.lang.Throwable -> L4b
            if (r2 != 0) goto L93
            java.lang.String r2 = "#EXTINF"
            boolean r2 = r0.startsWith(r2)     // Catch: java.lang.Throwable -> L4b
            if (r2 != 0) goto L93
            java.lang.String r2 = "#EXT-X-KEY"
            boolean r2 = r0.startsWith(r2)     // Catch: java.lang.Throwable -> L4b
            if (r2 != 0) goto L93
            java.lang.String r2 = "#EXT-X-BYTERANGE"
            boolean r2 = r0.startsWith(r2)     // Catch: java.lang.Throwable -> L4b
            if (r2 != 0) goto L93
            java.lang.String r2 = "#EXT-X-DISCONTINUITY"
            boolean r2 = r0.equals(r2)     // Catch: java.lang.Throwable -> L4b
            if (r2 != 0) goto L93
            java.lang.String r2 = "#EXT-X-DISCONTINUITY-SEQUENCE"
            boolean r2 = r0.equals(r2)     // Catch: java.lang.Throwable -> L4b
            if (r2 != 0) goto L93
            java.lang.String r2 = "#EXT-X-ENDLIST"
            boolean r2 = r0.equals(r2)     // Catch: java.lang.Throwable -> L4b
            if (r2 == 0) goto L8f
            goto L93
        L8f:
            r5.add(r0)     // Catch: java.lang.Throwable -> L4b
            goto L1c
        L93:
            r5.add(r0)     // Catch: java.lang.Throwable -> L4b
            com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist r0 = r3.masterPlaylist     // Catch: java.lang.Throwable -> L4b
            boolean r3 = r3.persistentEncryptionKey     // Catch: java.lang.Throwable -> L4b
            com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser$LineIterator r2 = new com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser$LineIterator     // Catch: java.lang.Throwable -> L4b
            r2.<init>(r5, r1)     // Catch: java.lang.Throwable -> L4b
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L4b
            com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist r3 = parseMediaPlaylist(r0, r3, r2, r4)     // Catch: java.lang.Throwable -> L4b
            com.google.android.exoplayer2.util.Util.closeQuietly(r1)
            return r3
        Lab:
            com.google.android.exoplayer2.util.Util.closeQuietly(r1)
            com.google.android.exoplayer2.ParserException r3 = new com.google.android.exoplayer2.ParserException
            java.lang.String r4 = "Failed to parse the playlist, could not identify any tags."
            r3.<init>(r4)
            throw r3
        Lb6:
            r1.reset()     // Catch: java.lang.Throwable -> L4b
            r3 = 100
            char[] r5 = new char[r3]     // Catch: java.lang.Throwable -> L4b
            r2 = 0
            r1.read(r5, r2, r3)     // Catch: java.lang.Throwable -> L4b
            com.google.android.exoplayer2.source.UnrecognizedInputFormatException r3 = new com.google.android.exoplayer2.source.UnrecognizedInputFormatException     // Catch: java.lang.Throwable -> L4b
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L4b
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L4b
            java.lang.String r0 = r4.toString()     // Catch: java.lang.Throwable -> L4b
            r2.append(r0)     // Catch: java.lang.Throwable -> L4b
            java.lang.String r0 = " "
            r2.append(r0)     // Catch: java.lang.Throwable -> L4b
            java.lang.String r0 = new java.lang.String     // Catch: java.lang.Throwable -> L4b
            r0.<init>(r5)     // Catch: java.lang.Throwable -> L4b
            r2.append(r0)     // Catch: java.lang.Throwable -> L4b
            java.lang.String r5 = r2.toString()     // Catch: java.lang.Throwable -> L4b
            r3.<init>(r5, r4)     // Catch: java.lang.Throwable -> L4b
            throw r3     // Catch: java.lang.Throwable -> L4b
        Le4:
            com.google.android.exoplayer2.util.Util.closeQuietly(r1)
            throw r3
    }

    @Override // com.google.android.exoplayer2.upstream.ParsingLoadable.Parser
    public /* bridge */ /* synthetic */ com.google.android.exoplayer2.source.hls.playlist.HlsPlaylist parse(android.net.Uri r1, java.io.InputStream r2) throws java.io.IOException {
            r0 = this;
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylist r0 = r0.parse(r1, r2)
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.ParsingLoadable.Parser
    public void setDedicateDownloadedPlaylist(java.lang.String r1) {
            r0 = this;
            r0.dedicateDownloadedPlaylist = r1
            return
    }
}
