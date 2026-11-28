package com.google.android.exoplayer2.source.hls.playlist;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.mp4.PsshAtomUtil;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.offline.DownloadRequest;
import com.google.android.exoplayer2.source.UnrecognizedInputFormatException;
import com.google.android.exoplayer2.source.hls.DefaultHlsExtractorFactory;
import com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry;
import com.google.android.exoplayer2.upstream.ParsingLoadable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.UriUtil;
import com.google.android.exoplayer2.util.Util;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.TreeMap;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p195J3.C2495e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class HlsPlaylistParser implements ParsingLoadable.Parser<HlsPlaylist> {
    private static final String ATTR_CLOSED_CAPTIONS_NONE = "CLOSED-CAPTIONS=NONE";
    private static final String BOOLEAN_FALSE = "NO";
    private static final String BOOLEAN_TRUE = "YES";
    private static final String FORMAT_APPLE_KEY_DELIVERY = "com.apple.streamingkeydelivery";
    private static final String KEYFORMAT_APPLE_STREAMING_KEY_DELIVERY = "com.apple.streamingkeydelivery";
    private static final String KEYFORMAT_IDENTITY = "identity";
    private static final String KEYFORMAT_PLAYREADY = "com.microsoft.playready";
    private static final String KEYFORMAT_WIDEVINE_PSSH_BINARY = "urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed";
    private static final String KEYFORMAT_WIDEVINE_PSSH_JSON = "com.widevine";
    private static final long MAX_BITRATE = 1356000;
    private static final String METHOD_AES_128 = "AES-128";
    private static final String METHOD_NONE = "NONE";
    private static final String METHOD_SAMPLE_AES = "SAMPLE-AES";
    private static final String METHOD_SAMPLE_AES_CENC = "SAMPLE-AES-CENC";
    private static final String METHOD_SAMPLE_AES_CTR = "SAMPLE-AES-CTR";
    private static final String PLAYLIST_HEADER = "#EXTM3U";
    private static final String TAG_BYTERANGE = "#EXT-X-BYTERANGE";
    private static final String TAG_DEFINE = "#EXT-X-DEFINE";
    private static final String TAG_DISCONTINUITY = "#EXT-X-DISCONTINUITY";
    private static final String TAG_DISCONTINUITY_SEQUENCE = "#EXT-X-DISCONTINUITY-SEQUENCE";
    private static final String TAG_ENDLIST = "#EXT-X-ENDLIST";
    private static final String TAG_GAP = "#EXT-X-GAP";
    private static final String TAG_INDEPENDENT_SEGMENTS = "#EXT-X-INDEPENDENT-SEGMENTS";
    private static final String TAG_INIT_SEGMENT = "#EXT-X-MAP";
    private static final String TAG_KEY = "#EXT-X-KEY";
    private static final String TAG_MEDIA = "#EXT-X-MEDIA";
    private static final String TAG_MEDIA_DURATION = "#EXTINF";
    private static final String TAG_MEDIA_SEQUENCE = "#EXT-X-MEDIA-SEQUENCE";
    private static final String TAG_PLAYLIST_TYPE = "#EXT-X-PLAYLIST-TYPE";
    private static final String TAG_PREFIX = "#EXT";
    private static final String TAG_PROGRAM_DATE_TIME = "#EXT-X-PROGRAM-DATE-TIME";
    private static final String TAG_SESSION_KEY = "#EXT-X-SESSION-KEY";
    private static final String TAG_START = "#EXT-X-START";
    private static final String TAG_STREAM_INF = "#EXT-X-STREAM-INF";
    private static final String TAG_TARGET_DURATION = "#EXT-X-TARGETDURATION";
    private static final String TAG_VERSION = "#EXT-X-VERSION";
    private static final String TYPE_AUDIO = "AUDIO";
    private static final String TYPE_CLOSED_CAPTIONS = "CLOSED-CAPTIONS";
    private static final String TYPE_SUBTITLES = "SUBTITLES";
    private static final String TYPE_VIDEO = "VIDEO";
    private final HlsMasterPlaylist masterPlaylist;
    private static final Pattern REGEX_AVERAGE_BANDWIDTH = Pattern.compile("AVERAGE-BANDWIDTH=(\\d+)\\b");
    private static final Pattern REGEX_VIDEO = Pattern.compile("VIDEO=\"(.+?)\"");
    private static final Pattern REGEX_AUDIO = Pattern.compile("AUDIO=\"(.+?)\"");
    private static final Pattern REGEX_SUBTITLES = Pattern.compile("SUBTITLES=\"(.+?)\"");
    private static final Pattern REGEX_CLOSED_CAPTIONS = Pattern.compile("CLOSED-CAPTIONS=\"(.+?)\"");
    private static final Pattern REGEX_BANDWIDTH = Pattern.compile("[^-]BANDWIDTH=(\\d+)\\b");
    private static final Pattern REGEX_CHANNELS = Pattern.compile("CHANNELS=\"(.+?)\"");
    private static final Pattern REGEX_CODECS = Pattern.compile("CODECS=\"(.+?)\"");
    private static final Pattern REGEX_RESOLUTION = Pattern.compile("RESOLUTION=(\\d+x\\d+)");
    private static final Pattern REGEX_FRAME_RATE = Pattern.compile("FRAME-RATE=([\\d\\.]+)\\b");
    private static final Pattern REGEX_TARGET_DURATION = Pattern.compile("#EXT-X-TARGETDURATION:(\\d+)\\b");
    private static final Pattern REGEX_VERSION = Pattern.compile("#EXT-X-VERSION:(\\d+)\\b");
    private static final Pattern REGEX_PLAYLIST_TYPE = Pattern.compile("#EXT-X-PLAYLIST-TYPE:(.+)\\b");
    private static final Pattern REGEX_MEDIA_SEQUENCE = Pattern.compile("#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b");
    private static final Pattern REGEX_MEDIA_DURATION = Pattern.compile("#EXTINF:([\\d\\.]+)\\b");
    private static final Pattern REGEX_MEDIA_TITLE = Pattern.compile("#EXTINF:[\\d\\.]+\\b,(.+)");
    private static final Pattern REGEX_TIME_OFFSET = Pattern.compile("TIME-OFFSET=(-?[\\d\\.]+)\\b");
    private static final Pattern REGEX_BYTERANGE = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");
    private static final Pattern REGEX_ATTR_BYTERANGE = Pattern.compile("BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\"");
    private static final Pattern REGEX_URI = Pattern.compile("URI=\"(.+?)\"");
    private static final Pattern REGEX_IV = Pattern.compile("IV=([^,.*]+)");
    private static final Pattern REGEX_SAMPLERATE = Pattern.compile("SAMPLE-RATE=(\\d+)\\b");
    private static final Pattern REGEX_KEYFORMAT = Pattern.compile("KEYFORMAT=\"(.+?)\"");
    private static final Pattern REGEX_KEYFORMATVERSIONS = Pattern.compile("KEYFORMATVERSIONS=\"(.+?)\"");
    private static final Pattern REGEX_METHOD = Pattern.compile("METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(?:,|$)");
    private static final Pattern REGEX_TYPE = Pattern.compile("TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)");
    private static final Pattern REGEX_LANGUAGE = Pattern.compile("LANGUAGE=\"(.+?)\"");
    private static final Pattern REGEX_NAME = Pattern.compile("NAME=\"(.+?)\"");
    private static final Pattern REGEX_GROUP_ID = Pattern.compile("GROUP-ID=\"(.+?)\"");
    private static final Pattern REGEX_CHARACTERISTICS = Pattern.compile("CHARACTERISTICS=\"(.+?)\"");
    private static final Pattern REGEX_INSTREAM_ID = Pattern.compile("INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\"");
    private static final Pattern REGEX_AUTOSELECT = compileBooleanAttrPattern("AUTOSELECT");
    private static final Pattern REGEX_DEFAULT = compileBooleanAttrPattern("DEFAULT");
    private static final Pattern REGEX_FORCED = compileBooleanAttrPattern("FORCED");
    private static final Pattern REGEX_VALUE = Pattern.compile("VALUE=\"(.+?)\"");
    private static final Pattern REGEX_IMPORT = Pattern.compile("IMPORT=\"(.+?)\"");
    private static final Pattern REGEX_VARIABLE_REFERENCE = Pattern.compile("\\{\\$([a-zA-Z0-9\\-_]+)\\}");

    /* JADX INFO: compiled from: MusicApp */
    public static class LineIterator {
        private final Queue<String> extraLines;
        private String next;
        private final BufferedReader reader;

        public LineIterator(Queue<String> queue, BufferedReader bufferedReader) {
            this.extraLines = queue;
            this.reader = bufferedReader;
        }

        public boolean hasNext() throws IOException {
            String strTrim;
            if (this.next != null) {
                return true;
            }
            if (!this.extraLines.isEmpty()) {
                this.next = (String) Assertions.checkNotNull(this.extraLines.poll());
                return true;
            }
            do {
                String line = this.reader.readLine();
                this.next = line;
                if (line == null) {
                    return false;
                }
                strTrim = line.trim();
                this.next = strTrim;
            } while (strTrim.isEmpty());
            return true;
        }

        public String next() throws IOException {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            String str = this.next;
            this.next = null;
            return str;
        }
    }

    public HlsPlaylistParser() {
        this(HlsMasterPlaylist.EMPTY);
    }

    private static boolean checkPlaylistHeader(BufferedReader bufferedReader) throws IOException {
        int i10 = bufferedReader.read();
        if (i10 == 239) {
            if (bufferedReader.read() != 187 || bufferedReader.read() != 191) {
                return false;
            }
            i10 = bufferedReader.read();
        }
        int iSkipIgnorableWhitespace = skipIgnorableWhitespace(bufferedReader, true, i10);
        for (int i11 = 0; i11 < 7; i11++) {
            if (iSkipIgnorableWhitespace != PLAYLIST_HEADER.charAt(i11)) {
                return false;
            }
            iSkipIgnorableWhitespace = bufferedReader.read();
        }
        return Util.isLinebreak(skipIgnorableWhitespace(bufferedReader, false, iSkipIgnorableWhitespace));
    }

    private static Pattern compileBooleanAttrPattern(String str) {
        return Pattern.compile(str + "=(NO|YES)");
    }

    private static HlsMasterPlaylist.Variant getVariantWithAudioGroup(ArrayList<HlsMasterPlaylist.Variant> arrayList, String str) {
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            HlsMasterPlaylist.Variant variant = arrayList.get(i10);
            if (str.equals(variant.audioGroupId)) {
                return variant;
            }
        }
        return null;
    }

    private static HlsMasterPlaylist.Variant getVariantWithVideoGroup(ArrayList<HlsMasterPlaylist.Variant> arrayList, String str) {
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            HlsMasterPlaylist.Variant variant = arrayList.get(i10);
            if (str.equals(variant.videoGroupId)) {
                return variant;
            }
        }
        return null;
    }

    private static double parseDoubleAttr(String str, Pattern pattern) throws ParserException {
        return Double.parseDouble(parseStringAttr(str, pattern, Collections.EMPTY_MAP));
    }

    private static DrmInitData.SchemeData parseDrmSchemeData(String str, String str2, Map<String, String> map) throws ParserException {
        String optionalStringAttr = parseOptionalStringAttr(str, REGEX_KEYFORMATVERSIONS, "1", map);
        if (KEYFORMAT_WIDEVINE_PSSH_BINARY.equals(str2)) {
            String stringAttr = parseStringAttr(str, REGEX_URI, map);
            return new DrmInitData.SchemeData(C16311C.WIDEVINE_UUID, MimeTypes.VIDEO_MP4, Base64.decode(stringAttr.substring(stringAttr.indexOf(44)), 0));
        }
        if (KEYFORMAT_WIDEVINE_PSSH_JSON.equals(str2)) {
            return new DrmInitData.SchemeData(C16311C.WIDEVINE_UUID, DownloadRequest.TYPE_HLS, Util.getUtf8Bytes(str));
        }
        if (!KEYFORMAT_PLAYREADY.equals(str2) || !"1".equals(optionalStringAttr)) {
            return null;
        }
        String stringAttr2 = parseStringAttr(str, REGEX_URI, map);
        byte[] bArrDecode = Base64.decode(stringAttr2.substring(stringAttr2.indexOf(44)), 0);
        UUID uuid = C16311C.PLAYREADY_UUID;
        return new DrmInitData.SchemeData(uuid, MimeTypes.VIDEO_MP4, PsshAtomUtil.buildPsshAtom(uuid, bArrDecode));
    }

    private static String parseEncryptionScheme(String str) {
        return (METHOD_SAMPLE_AES_CENC.equals(str) || METHOD_SAMPLE_AES_CTR.equals(str)) ? C16311C.CENC_TYPE_cenc : C16311C.CENC_TYPE_cbcs;
    }

    private static int parseIntAttr(String str, Pattern pattern) throws ParserException {
        return Integer.parseInt(parseStringAttr(str, pattern, Collections.EMPTY_MAP));
    }

    private static long parseLongAttr(String str, Pattern pattern) throws ParserException {
        return Long.parseLong(parseStringAttr(str, pattern, Collections.EMPTY_MAP));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:70:0x02a7  */
    /* JADX WARN: Multi-variable type inference failed */
    private static HlsMasterPlaylist parseMasterPlaylist(LineIterator lineIterator, String str) throws IOException {
        int i10;
        String str2;
        String str3;
        int i11;
        float f10;
        int i12;
        String str4;
        int i13;
        int i14;
        int i15;
        int i16;
        String str5 = str;
        int i17 = -1;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList();
        HashMap map3 = new HashMap();
        boolean zContains = false;
        boolean z10 = false;
        while (true) {
            if (!lineIterator.hasNext()) {
                ArrayList arrayList9 = arrayList7;
                ArrayList arrayList10 = arrayList8;
                int i18 = 1;
                ArrayList arrayList11 = new ArrayList();
                HashSet hashSet = new HashSet();
                int i19 = 0;
                while (i19 < arrayList.size()) {
                    HlsMasterPlaylist.Variant variant = (HlsMasterPlaylist.Variant) arrayList.get(i19);
                    if (hashSet.add(variant.url)) {
                        Assertions.checkState(variant.format.metadata == null ? i18 : 0);
                        HlsTrackMetadataEntry hlsTrackMetadataEntry = new HlsTrackMetadataEntry(null, null, (List) Assertions.checkNotNull((ArrayList) map.get(variant.url)));
                        Format format = variant.format;
                        i14 = i18;
                        Metadata.Entry[] entryArr = new Metadata.Entry[i14];
                        entryArr[0] = hlsTrackMetadataEntry;
                        arrayList11.add(variant.copyWithFormat(format.copyWithMetadata(new Metadata(entryArr))));
                    } else {
                        i14 = i18;
                    }
                    i19 += i14;
                    i18 = i14;
                    arrayList9 = arrayList9;
                    arrayList10 = arrayList10;
                    map = map;
                    arrayList5 = arrayList5;
                }
                ArrayList arrayList12 = arrayList9;
                ArrayList arrayList13 = arrayList10;
                ArrayList arrayList14 = arrayList5;
                Uri uri = null;
                Format format2 = null;
                List arrayList15 = null;
                int i20 = 0;
                while (i20 < arrayList6.size()) {
                    String str6 = (String) arrayList6.get(i20);
                    String stringAttr = parseStringAttr(str6, REGEX_GROUP_ID, map2);
                    String stringAttr2 = parseStringAttr(str6, REGEX_NAME, map2);
                    String optionalStringAttr = parseOptionalStringAttr(str6, REGEX_URI, map2);
                    Uri uriResolveToUri = optionalStringAttr == null ? uri : UriUtil.resolveToUri(str5, optionalStringAttr);
                    String optionalStringAttr2 = parseOptionalStringAttr(str6, REGEX_LANGUAGE, map2);
                    int selectionFlags = parseSelectionFlags(str6);
                    int roleFlags = parseRoleFlags(str6, map2);
                    String strM3980a = C2495e.m3980a(stringAttr, ":", stringAttr2);
                    int i21 = i20;
                    Metadata metadata = new Metadata(new HlsTrackMetadataEntry(stringAttr, stringAttr2, Collections.EMPTY_LIST));
                    String stringAttr3 = parseStringAttr(str6, REGEX_TYPE, map2);
                    stringAttr3.getClass();
                    switch (stringAttr3) {
                        case "SUBTITLES":
                            arrayList4.add(new HlsMasterPlaylist.Rendition(uriResolveToUri, Format.createTextContainerFormat(strM3980a, stringAttr2, MimeTypes.APPLICATION_M3U8, MimeTypes.TEXT_VTT, null, -1, selectionFlags, roleFlags, optionalStringAttr2).copyWithMetadata(metadata), stringAttr, stringAttr2));
                            break;
                        case "CLOSED-CAPTIONS":
                            String stringAttr4 = parseStringAttr(str6, REGEX_INSTREAM_ID, map2);
                            if (stringAttr4.startsWith("CC")) {
                                i10 = Integer.parseInt(stringAttr4.substring(2));
                                str2 = MimeTypes.APPLICATION_CEA608;
                            } else {
                                i10 = Integer.parseInt(stringAttr4.substring(7));
                                str2 = MimeTypes.APPLICATION_CEA708;
                            }
                            int i22 = i10;
                            String str7 = str2;
                            if (arrayList15 == null) {
                                arrayList15 = new ArrayList();
                            }
                            arrayList15.add(Format.createTextContainerFormat(strM3980a, stringAttr2, null, str7, null, -1, selectionFlags, roleFlags, optionalStringAttr2, i22));
                            break;
                        case "AUDIO":
                            HlsMasterPlaylist.Variant variantWithAudioGroup = getVariantWithAudioGroup(arrayList, stringAttr);
                            String codecsOfType = variantWithAudioGroup != null ? Util.getCodecsOfType(variantWithAudioGroup.format.codecs, 1) : null;
                            String mediaMimeType = codecsOfType != null ? MimeTypes.getMediaMimeType(codecsOfType) : null;
                            String optionalStringAttr3 = parseOptionalStringAttr(str6, REGEX_CHANNELS, map2);
                            if (optionalStringAttr3 != null) {
                                i11 = Integer.parseInt(Util.splitAtFirst(optionalStringAttr3, "/")[0]);
                                if (MimeTypes.AUDIO_E_AC3.equals(mediaMimeType) && optionalStringAttr3.endsWith("/JOC")) {
                                    mediaMimeType = MimeTypes.AUDIO_E_AC3_JOC;
                                }
                                str3 = mediaMimeType;
                            } else {
                                str3 = mediaMimeType;
                                i11 = -1;
                            }
                            Format formatCreateAudioContainerFormat = Format.createAudioContainerFormat(strM3980a, r1, MimeTypes.APPLICATION_M3U8, str3, codecsOfType, null, -1, i11, -1, null, selectionFlags, roleFlags, optionalStringAttr2);
                            if (uriResolveToUri == null) {
                                format2 = formatCreateAudioContainerFormat;
                            } else {
                                arrayList3.add(new HlsMasterPlaylist.Rendition(uriResolveToUri, formatCreateAudioContainerFormat.copyWithMetadata(metadata), stringAttr, stringAttr2));
                            }
                            break;
                        case "VIDEO":
                            HlsMasterPlaylist.Variant variantWithVideoGroup = getVariantWithVideoGroup(arrayList, stringAttr);
                            if (variantWithVideoGroup != null) {
                                Format format3 = variantWithVideoGroup.format;
                                String codecsOfType2 = Util.getCodecsOfType(format3.codecs, 2);
                                i12 = format3.width;
                                int i23 = format3.height;
                                f10 = format3.frameRate;
                                i13 = i23;
                                str4 = codecsOfType2;
                            } else {
                                f10 = -1.0f;
                                i12 = -1;
                                str4 = null;
                                i13 = -1;
                            }
                            Format formatCopyWithMetadata = Format.createVideoContainerFormat(strM3980a, stringAttr2, MimeTypes.APPLICATION_M3U8, str4 != null ? MimeTypes.getMediaMimeType(str4) : null, str4, null, -1, i12, i13, f10, null, selectionFlags, roleFlags).copyWithMetadata(metadata);
                            if (uriResolveToUri != null) {
                                arrayList2.add(new HlsMasterPlaylist.Rendition(uriResolveToUri, formatCopyWithMetadata, stringAttr, stringAttr2));
                            }
                            break;
                        default:
                            break;
                    }
                    i20 = i21 + 1;
                    str5 = str;
                    uri = null;
                }
                if (zContains) {
                    arrayList15 = Collections.EMPTY_LIST;
                }
                return new HlsMasterPlaylist(str, arrayList13, arrayList11, arrayList2, arrayList3, arrayList4, arrayList14, format2, arrayList15, z10, map2, arrayList12);
            }
            String next = lineIterator.next();
            if (next.startsWith(TAG_PREFIX)) {
                arrayList8.add(next);
            }
            if (next.startsWith(TAG_DEFINE)) {
                map2.put(parseStringAttr(next, REGEX_NAME, map2), parseStringAttr(next, REGEX_VALUE, map2));
            } else if (next.equals(TAG_INDEPENDENT_SEGMENTS)) {
                z10 = true;
            } else if (next.startsWith(TAG_MEDIA)) {
                arrayList6.add(next);
                map3.put(parseStringAttr(next, REGEX_GROUP_ID, map2), Integer.valueOf(parseOptionalIntAttr(next, REGEX_SAMPLERATE, i17)));
            } else if (next.startsWith(TAG_SESSION_KEY)) {
                DrmInitData.SchemeData drmSchemeData = parseDrmSchemeData(next, parseOptionalStringAttr(next, REGEX_KEYFORMAT, KEYFORMAT_IDENTITY, map2), map2);
                if (drmSchemeData != null) {
                    arrayList7.add(new DrmInitData(parseEncryptionScheme(parseStringAttr(next, REGEX_METHOD, map2)), drmSchemeData));
                }
            } else {
                if (next.startsWith(TAG_STREAM_INF)) {
                    zContains |= next.contains(ATTR_CLOSED_CAPTIONS_NONE);
                    int intAttr = parseIntAttr(next, REGEX_BANDWIDTH);
                    parseOptionalIntAttr(next, REGEX_AVERAGE_BANDWIDTH, i17);
                    String optionalStringAttr4 = parseOptionalStringAttr(next, REGEX_CODECS, map2);
                    String optionalStringAttr5 = parseOptionalStringAttr(next, REGEX_RESOLUTION, map2);
                    if (optionalStringAttr5 != null) {
                        String[] strArrSplit = optionalStringAttr5.split("x");
                        int i24 = Integer.parseInt(strArrSplit[0]);
                        int i25 = Integer.parseInt(strArrSplit[1]);
                        if (i24 <= 0 || i25 <= 0) {
                            i25 = i17;
                            i24 = i25;
                        }
                        i16 = i25;
                        i15 = i24;
                    } else {
                        i15 = i17;
                        i16 = i15;
                    }
                    String optionalStringAttr6 = parseOptionalStringAttr(next, REGEX_FRAME_RATE, map2);
                    float f11 = optionalStringAttr6 != null ? Float.parseFloat(optionalStringAttr6) : -1.0f;
                    String optionalStringAttr7 = parseOptionalStringAttr(next, REGEX_VIDEO, map2);
                    String optionalStringAttr8 = parseOptionalStringAttr(next, REGEX_AUDIO, map2);
                    String optionalStringAttr9 = parseOptionalStringAttr(next, REGEX_SUBTITLES, map2);
                    String optionalStringAttr10 = parseOptionalStringAttr(next, REGEX_CLOSED_CAPTIONS, map2);
                    if (!lineIterator.hasNext()) {
                        throw new ParserException("#EXT-X-STREAM-INF tag must be followed by another line");
                    }
                    Uri uriResolveToUri2 = UriUtil.resolveToUri(str5, replaceVariableReferences(lineIterator.next(), map2));
                    arrayList.add(new HlsMasterPlaylist.Variant(uriResolveToUri2, Format.createVideoContainerFormat(Integer.toString(arrayList.size()), null, MimeTypes.APPLICATION_M3U8, null, optionalStringAttr4, null, intAttr, i15, i16, f11, map3.containsKey(optionalStringAttr8) ? ((Integer) map3.get(optionalStringAttr8)).intValue() : -1, null, 0, 0), optionalStringAttr7, optionalStringAttr8, optionalStringAttr9, optionalStringAttr10));
                    ArrayList arrayList16 = (ArrayList) map.get(uriResolveToUri2);
                    if (arrayList16 == null) {
                        arrayList16 = new ArrayList();
                        map.put(uriResolveToUri2, arrayList16);
                    }
                    arrayList16.add(new HlsTrackMetadataEntry.VariantInfo(intAttr, optionalStringAttr7, optionalStringAttr8, optionalStringAttr9, optionalStringAttr10));
                }
                arrayList7 = arrayList7;
                arrayList8 = arrayList8;
                i17 = -1;
            }
            arrayList7 = arrayList7;
            arrayList8 = arrayList8;
            i17 = -1;
        }
    }

    private static HlsMediaPlaylist parseMediaPlaylist(HlsMasterPlaylist hlsMasterPlaylist, LineIterator lineIterator, String str) throws IOException {
        String next;
        int i10;
        ArrayList arrayList;
        String str2;
        long j10;
        String hexString;
        DrmInitData drmInitData;
        int i11;
        long j11;
        long j12;
        long j13;
        HlsMediaPlaylist.Segment segment;
        hlsMasterPlaylist = hlsMasterPlaylist;
        boolean z10 = hlsMasterPlaylist.hasIndependentSegments;
        HashMap map = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        TreeMap treeMap = new TreeMap();
        long doubleAttr = C16311C.TIME_UNSET;
        long jMsToUs = 0;
        String optionalStringAttr = "";
        boolean z11 = z10;
        long intAttr = -9223372036854775807L;
        long j14 = 0;
        long j15 = 0;
        long j16 = 0;
        long longAttr = 0;
        long j17 = 0;
        long j18 = -1;
        int i12 = 0;
        String encryptionScheme = null;
        boolean z12 = false;
        int intAttr2 = 1;
        boolean z13 = false;
        int i13 = 0;
        DrmInitData drmInitData2 = null;
        HlsMediaPlaylist.Segment segment2 = null;
        String str3 = null;
        String stringAttr = null;
        int i14 = 0;
        DrmInitData drmInitData3 = null;
        String stringAttr2 = null;
        String stringAttr3 = null;
        loop0: while (true) {
            boolean z14 = false;
            while (true) {
                if (!lineIterator.hasNext()) {
                    break loop0;
                }
                next = lineIterator.next();
                if (next.startsWith(TAG_PREFIX)) {
                    arrayList3.add(next);
                }
                if (next.startsWith(TAG_PLAYLIST_TYPE)) {
                    String stringAttr4 = parseStringAttr(next, REGEX_PLAYLIST_TYPE, map);
                    if ("VOD".equals(stringAttr4)) {
                        i12 = 1;
                    } else if ("EVENT".equals(stringAttr4)) {
                        i12 = 2;
                    }
                } else if (next.startsWith(TAG_START)) {
                    doubleAttr = (long) (parseDoubleAttr(next, REGEX_TIME_OFFSET) * 1000000.0d);
                } else {
                    i10 = i12;
                    if (next.startsWith(TAG_INIT_SEGMENT)) {
                        String stringAttr5 = parseStringAttr(next, REGEX_URI, map);
                        ArrayList arrayList4 = arrayList3;
                        String optionalStringAttr2 = parseOptionalStringAttr(next, REGEX_ATTR_BYTERANGE, map);
                        if (optionalStringAttr2 != null) {
                            String[] strArrSplit = optionalStringAttr2.split("@");
                            j18 = Long.parseLong(strArrSplit[0]);
                            if (strArrSplit.length > 1) {
                                j15 = Long.parseLong(strArrSplit[1]);
                            }
                        }
                        String str4 = stringAttr;
                        HlsMediaPlaylist.Segment segment3 = new HlsMediaPlaylist.Segment(stringAttr5, j15, j18, str4, str3, 3, stringAttr2, stringAttr3, false);
                        stringAttr = str4;
                        j18 = -1;
                        segment2 = segment3;
                        i12 = i10;
                        arrayList3 = arrayList4;
                        j15 = 0;
                    } else {
                        arrayList = arrayList3;
                        String str5 = str3;
                        if (next.startsWith(TAG_TARGET_DURATION)) {
                            str2 = str5;
                            intAttr = 1000000 * ((long) parseIntAttr(next, REGEX_TARGET_DURATION));
                        } else {
                            str2 = str5;
                            if (next.startsWith(TAG_MEDIA_SEQUENCE)) {
                                longAttr = parseLongAttr(next, REGEX_MEDIA_SEQUENCE);
                                str3 = str2;
                                j14 = longAttr;
                                i12 = i10;
                                arrayList3 = arrayList;
                            } else if (next.startsWith(TAG_VERSION)) {
                                intAttr2 = parseIntAttr(next, REGEX_VERSION);
                            } else {
                                if (next.startsWith(TAG_DEFINE)) {
                                    String optionalStringAttr3 = parseOptionalStringAttr(next, REGEX_IMPORT, map);
                                    if (optionalStringAttr3 != null) {
                                        String str6 = hlsMasterPlaylist.variableDefinitions.get(optionalStringAttr3);
                                        if (str6 != null) {
                                            map.put(optionalStringAttr3, str6);
                                        }
                                    } else {
                                        map.put(parseStringAttr(next, REGEX_NAME, map), parseStringAttr(next, REGEX_VALUE, map));
                                    }
                                    j10 = doubleAttr;
                                } else if (next.startsWith(TAG_MEDIA_DURATION)) {
                                    long doubleAttr2 = (long) (parseDoubleAttr(next, REGEX_MEDIA_DURATION) * 1000000.0d);
                                    optionalStringAttr = parseOptionalStringAttr(next, REGEX_MEDIA_TITLE, "", map);
                                    j17 = doubleAttr2;
                                    str3 = str2;
                                    i12 = i10;
                                    arrayList3 = arrayList;
                                    hlsMasterPlaylist = hlsMasterPlaylist;
                                } else {
                                    if (next.startsWith(TAG_KEY)) {
                                        String stringAttr6 = parseStringAttr(next, REGEX_METHOD, map);
                                        Pattern pattern = REGEX_KEYFORMAT;
                                        String optionalStringAttr4 = parseOptionalStringAttr(next, pattern, KEYFORMAT_IDENTITY, map);
                                        j10 = doubleAttr;
                                        if (METHOD_NONE.equals(stringAttr6)) {
                                            treeMap.clear();
                                            str3 = null;
                                        } else {
                                            String optionalStringAttr5 = parseOptionalStringAttr(next, REGEX_IV, map);
                                            if (!KEYFORMAT_IDENTITY.equals(optionalStringAttr4) && !"com.apple.streamingkeydelivery".equals(optionalStringAttr4) && optionalStringAttr4 != null) {
                                                if (encryptionScheme == null) {
                                                    encryptionScheme = parseEncryptionScheme(stringAttr6);
                                                }
                                                DrmInitData.SchemeData drmSchemeData = parseDrmSchemeData(next, optionalStringAttr4, map);
                                                if (drmSchemeData != null) {
                                                    treeMap.put(optionalStringAttr4, drmSchemeData);
                                                    str3 = optionalStringAttr5;
                                                }
                                            } else if (METHOD_AES_128.equals(stringAttr6)) {
                                                stringAttr = parseStringAttr(next, REGEX_URI, map);
                                            } else if (METHOD_SAMPLE_AES.equals(stringAttr6)) {
                                                stringAttr2 = parseStringAttr(next, pattern, map);
                                                stringAttr = parseStringAttr(next, REGEX_URI, map);
                                                stringAttr3 = parseStringAttr(next, REGEX_KEYFORMATVERSIONS, map);
                                            }
                                            str3 = optionalStringAttr5;
                                        }
                                        drmInitData3 = null;
                                    } else {
                                        j10 = doubleAttr;
                                        if (!next.startsWith(TAG_BYTERANGE)) {
                                            if (!next.startsWith(TAG_DISCONTINUITY_SEQUENCE)) {
                                                if (!next.equals(TAG_DISCONTINUITY)) {
                                                    if (!next.startsWith(TAG_PROGRAM_DATE_TIME)) {
                                                        if (!next.equals(TAG_GAP)) {
                                                            if (!next.equals(TAG_INDEPENDENT_SEGMENTS)) {
                                                                if (!next.equals(TAG_ENDLIST)) {
                                                                    if (!next.startsWith("#")) {
                                                                        break;
                                                                    }
                                                                } else {
                                                                    str3 = str2;
                                                                    z12 = true;
                                                                }
                                                            } else {
                                                                str3 = str2;
                                                                z11 = true;
                                                            }
                                                        } else {
                                                            str3 = str2;
                                                            z14 = true;
                                                        }
                                                    } else if (jMsToUs == 0) {
                                                        jMsToUs = C16311C.msToUs(Util.parseXsDateTime(next.substring(next.indexOf(58) + 1))) - j16;
                                                    }
                                                } else {
                                                    i14++;
                                                }
                                            } else {
                                                i13 = Integer.parseInt(next.substring(next.indexOf(58) + 1));
                                                hlsMasterPlaylist = hlsMasterPlaylist;
                                                str3 = str2;
                                                i12 = i10;
                                                arrayList3 = arrayList;
                                                doubleAttr = j10;
                                                z13 = true;
                                            }
                                        } else {
                                            String[] strArrSplit2 = parseStringAttr(next, REGEX_BYTERANGE, map).split("@");
                                            j18 = Long.parseLong(strArrSplit2[0]);
                                            if (strArrSplit2.length > 1) {
                                                j15 = Long.parseLong(strArrSplit2[1]);
                                            }
                                        }
                                        str3 = str2;
                                    }
                                    i12 = i10;
                                    arrayList3 = arrayList;
                                    doubleAttr = j10;
                                }
                                hlsMasterPlaylist = hlsMasterPlaylist;
                                optionalStringAttr = optionalStringAttr;
                                j17 = j17;
                                i14 = i14;
                                z14 = z14;
                                i12 = i10;
                                arrayList3 = arrayList;
                                doubleAttr = j10;
                                j16 = j16;
                                str3 = str2;
                            }
                        }
                        str3 = str2;
                        i12 = i10;
                        arrayList3 = arrayList;
                    }
                }
            }
            if (stringAttr == null) {
                hexString = null;
            } else {
                hexString = str2 != null ? str2 : Long.toHexString(longAttr);
            }
            longAttr++;
            int i15 = (j18 > (-1L) ? 1 : (j18 == (-1L) ? 0 : -1));
            if (i15 == 0) {
                j15 = 0;
            }
            if (drmInitData3 != null || treeMap.isEmpty()) {
                i15 = i15;
                drmInitData = drmInitData3;
            } else {
                int i16 = 0;
                DrmInitData.SchemeData[] schemeDataArr = (DrmInitData.SchemeData[]) treeMap.values().toArray(new DrmInitData.SchemeData[0]);
                DrmInitData drmInitData4 = new DrmInitData(encryptionScheme, schemeDataArr);
                if (drmInitData2 == null) {
                    DrmInitData.SchemeData[] schemeDataArr2 = new DrmInitData.SchemeData[schemeDataArr.length];
                    while (i16 < schemeDataArr.length) {
                        schemeDataArr2[i16] = schemeDataArr[i16].copyWithData(null);
                        i16++;
                        schemeDataArr = schemeDataArr;
                    }
                    drmInitData2 = new DrmInitData(encryptionScheme, schemeDataArr2);
                }
                drmInitData = drmInitData4;
            }
            if (stringAttr2 != null) {
                i11 = i14;
                j13 = j15;
                j11 = j16;
                j12 = j17;
                segment = new HlsMediaPlaylist.Segment(replaceVariableReferences(next, map), segment2, optionalStringAttr, j12, i11, j11, drmInitData, stringAttr, hexString, j13, j18, z14, (next.endsWith(".mp4") || next.startsWith(DefaultHlsExtractorFactory.M4_FILE_EXTENSION_PREFIX, next.length() + (-4))) ? 3 : 2, stringAttr2, stringAttr3, false);
            } else {
                i11 = i14;
                j11 = j16;
                j12 = j17;
                j13 = j15;
                segment = new HlsMediaPlaylist.Segment(replaceVariableReferences(next, map), segment2, optionalStringAttr, j12, i11, j11, drmInitData, stringAttr, hexString, j13, j18, z14);
            }
            arrayList2.add(segment);
            j16 = j11 + j12;
            j15 = i15 != 0 ? j13 + j18 : j13;
            hlsMasterPlaylist = hlsMasterPlaylist;
            str3 = str2;
            j17 = 0;
            i14 = i11;
            drmInitData3 = drmInitData;
            i12 = i10;
            arrayList3 = arrayList;
            doubleAttr = j10;
        }
        return new HlsMediaPlaylist(i12, str, arrayList3, doubleAttr, jMsToUs, z13, i13, j14, intAttr2, intAttr, z11, z12, jMsToUs != 0, drmInitData2, arrayList2);
    }

    private static boolean parseOptionalBooleanAttribute(String str, Pattern pattern, boolean z10) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? matcher.group(1).equals(BOOLEAN_TRUE) : z10;
    }

    private static int parseOptionalIntAttr(String str, Pattern pattern, int i10) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? Integer.parseInt(matcher.group(1)) : i10;
    }

    private static String parseOptionalStringAttr(String str, Pattern pattern, Map<String, String> map) {
        return parseOptionalStringAttr(str, pattern, null, map);
    }

    private static int parseRoleFlags(String str, Map<String, String> map) {
        String optionalStringAttr = parseOptionalStringAttr(str, REGEX_CHARACTERISTICS, map);
        if (TextUtils.isEmpty(optionalStringAttr)) {
            return 0;
        }
        String[] strArrSplit = Util.split(optionalStringAttr, ",");
        int i10 = Util.contains(strArrSplit, "public.accessibility.describes-video") ? 512 : 0;
        if (Util.contains(strArrSplit, "public.accessibility.transcribes-spoken-dialog")) {
            i10 |= 4096;
        }
        if (Util.contains(strArrSplit, "public.accessibility.describes-music-and-sound")) {
            i10 |= 1024;
        }
        return Util.contains(strArrSplit, "public.easy-to-read") ? i10 | C16311C.ROLE_FLAG_EASY_TO_READ : i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    private static int parseSelectionFlags(String str) {
        boolean optionalBooleanAttribute = parseOptionalBooleanAttribute(str, REGEX_DEFAULT, false);
        ?? r10 = optionalBooleanAttribute;
        if (parseOptionalBooleanAttribute(str, REGEX_FORCED, false)) {
            r10 = (optionalBooleanAttribute ? 1 : 0) | 2;
        }
        return parseOptionalBooleanAttribute(str, REGEX_AUTOSELECT, false) ? r10 | 4 : r10;
    }

    private static String parseStringAttr(String str, Pattern pattern, Map<String, String> map) throws ParserException {
        String optionalStringAttr = parseOptionalStringAttr(str, pattern, map);
        if (optionalStringAttr != null) {
            return optionalStringAttr;
        }
        throw new ParserException("Couldn't match " + pattern.pattern() + " in " + str);
    }

    private static String replaceVariableReferences(String str, Map<String, String> map) {
        Matcher matcher = REGEX_VARIABLE_REFERENCE.matcher(str);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            String strGroup = matcher.group(1);
            if (map.containsKey(strGroup)) {
                matcher.appendReplacement(stringBuffer, Matcher.quoteReplacement(map.get(strGroup)));
            }
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    private static int skipIgnorableWhitespace(BufferedReader bufferedReader, boolean z10, int i10) throws IOException {
        while (i10 != -1 && Character.isWhitespace(i10) && (z10 || !Util.isLinebreak(i10))) {
            i10 = bufferedReader.read();
        }
        return i10;
    }

    public HlsPlaylistParser(HlsMasterPlaylist hlsMasterPlaylist) {
        this.masterPlaylist = hlsMasterPlaylist;
    }

    private static String parseOptionalStringAttr(String str, Pattern pattern, String str2, Map<String, String> map) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            str2 = matcher.group(1);
        }
        return (map.isEmpty() || str2 == null) ? str2 : replaceVariableReferences(str2, map);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.exoplayer2.upstream.ParsingLoadable.Parser
    public HlsPlaylist parse(Uri uri, InputStream inputStream) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        ArrayDeque arrayDeque = new ArrayDeque();
        try {
            if (!checkPlaylistHeader(bufferedReader)) {
                throw new UnrecognizedInputFormatException("Input does not start with the #EXTM3U header.", uri);
            }
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    Util.closeQuietly(bufferedReader);
                    throw new ParserException("Failed to parse the playlist, could not identify any tags.");
                }
                String strTrim = line.trim();
                if (!strTrim.isEmpty()) {
                    if (strTrim.startsWith(TAG_STREAM_INF)) {
                        arrayDeque.add(strTrim);
                        HlsMasterPlaylist masterPlaylist = parseMasterPlaylist(new LineIterator(arrayDeque, bufferedReader), uri.toString());
                        Util.closeQuietly(bufferedReader);
                        return masterPlaylist;
                    }
                    if (!strTrim.startsWith(TAG_TARGET_DURATION) && !strTrim.startsWith(TAG_MEDIA_SEQUENCE) && !strTrim.startsWith(TAG_MEDIA_DURATION) && !strTrim.startsWith(TAG_KEY) && !strTrim.startsWith(TAG_BYTERANGE) && !strTrim.equals(TAG_DISCONTINUITY) && !strTrim.equals(TAG_DISCONTINUITY_SEQUENCE) && !strTrim.equals(TAG_ENDLIST)) {
                        arrayDeque.add(strTrim);
                    }
                    arrayDeque.add(strTrim);
                    HlsMediaPlaylist mediaPlaylist = parseMediaPlaylist(this.masterPlaylist, new LineIterator(arrayDeque, bufferedReader), uri.toString());
                    Util.closeQuietly(bufferedReader);
                    return mediaPlaylist;
                }
            }
        } catch (Throwable th2) {
            Util.closeQuietly(bufferedReader);
            throw th2;
        }
    }
}
