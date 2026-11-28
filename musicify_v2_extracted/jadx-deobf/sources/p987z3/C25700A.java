package p987z3;

import android.text.TextUtils;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.player.AudioCodec;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p047C3.C0519d0;
import p127Fi.C1443i;

/* JADX INFO: renamed from: z3.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25700A {

    /* JADX INFO: renamed from: a */
    public static final ArrayList<a> f88352a = new ArrayList<>();

    /* JADX INFO: renamed from: b */
    public static final Pattern f88353b = Pattern.compile("^mp4a\\.([a-zA-Z0-9]{2})(?:\\.([0-9]{1,2}))?$");

    /* JADX INFO: renamed from: z3.A$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: renamed from: z3.A$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f88354a;

        /* JADX INFO: renamed from: b */
        public final int f88355b;

        public b(int i10, int i11) {
            this.f88354a = i10;
            this.f88355b = i11;
        }

        /* JADX INFO: renamed from: a */
        public final int m32070a() {
            int i10 = this.f88355b;
            if (i10 == 2) {
                return 10;
            }
            if (i10 == 5) {
                return 11;
            }
            if (i10 == 29) {
                return 12;
            }
            if (i10 == 42) {
                return 16;
            }
            if (i10 != 22) {
                return i10 != 23 ? 0 : 15;
            }
            return C16311C.BUFFER_FLAG_ENCRYPTED;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m32056a(String str, String str2) {
        b bVarM32061f;
        int iM32070a;
        if (str == null) {
            return false;
        }
        switch (str) {
            case "audio/eac3-joc":
            case "application/vnd.dvb.ait":
            case "application/x-icy":
            case "application/x-camera-motion":
            case "application/id3":
            case "audio/mpeg-L1":
            case "audio/mpeg-L2":
            case "application/meta":
            case "audio/ac3":
            case "audio/raw":
            case "application/x-media3-cues":
            case "application/x-itut-t35":
            case "application/x-emsg":
            case "video/apv":
            case "audio/eac3":
            case "audio/flac":
            case "audio/mpeg":
            case "application/x-scte35":
            case "audio/g711-alaw":
            case "audio/g711-mlaw":
                return true;
            case "audio/mp4a-latm":
                return (str2 == null || (bVarM32061f = m32061f(str2)) == null || (iM32070a = bVarM32061f.m32070a()) == 0 || iM32070a == 16) ? false : true;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m32057b(String str, String str2) {
        if (str != null && str2 != null) {
            String[] strArrM981Z = C0519d0.m981Z(str);
            StringBuilder sb2 = new StringBuilder();
            for (String str3 : strArrM981Z) {
                if (str2.equals(m32059d(str3))) {
                    if (sb2.length() > 0) {
                        sb2.append(",");
                    }
                    sb2.append(str3);
                }
            }
            if (sb2.length() > 0) {
                return sb2.toString();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static int m32058c(String str, String str2) {
        b bVarM32061f;
        str.getClass();
        switch (str) {
            case "audio/eac3-joc":
                return 18;
            case "audio/vnd.dts.hd;profile=lbr":
                return 8;
            case "audio/vnd.dts":
                return 7;
            case "audio/mp4a-latm":
                if (str2 == null || (bVarM32061f = m32061f(str2)) == null) {
                    return 0;
                }
                return bVarM32061f.m32070a();
            case "audio/ac3":
                return 5;
            case "audio/ac4":
                return 17;
            case "audio/dsd":
                return 31;
            case "audio/vnd.dts.uhd;profile=p2":
                return 30;
            case "audio/eac3":
                return 6;
            case "audio/mpeg":
                return 9;
            case "audio/opus":
                return 20;
            case "audio/vnd.dts.hd":
                return 8;
            case "audio/true-hd":
                return 14;
            default:
                return 0;
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m32059d(String str) {
        b bVarM32061f;
        String strM32060e = null;
        if (str == null) {
            return null;
        }
        String strM2492l = C1443i.m2492l(str.trim());
        if (strM2492l.startsWith("avc1") || strM2492l.startsWith("avc3")) {
            return MimeTypes.VIDEO_H264;
        }
        if (strM2492l.startsWith("hev1") || strM2492l.startsWith("hvc1")) {
            return MimeTypes.VIDEO_H265;
        }
        if (strM2492l.startsWith("vvc1") || strM2492l.startsWith("vvi1")) {
            return "video/vvc";
        }
        if (strM2492l.startsWith("dvav") || strM2492l.startsWith("dva1") || strM2492l.startsWith("dvhe") || strM2492l.startsWith("dvh1") || strM2492l.startsWith("dav1")) {
            return MimeTypes.VIDEO_DOLBY_VISION;
        }
        if (strM2492l.startsWith("av01")) {
            return MimeTypes.VIDEO_AV1;
        }
        if (strM2492l.startsWith("vp9") || strM2492l.startsWith("vp09")) {
            return MimeTypes.VIDEO_VP9;
        }
        if (strM2492l.startsWith("vp8") || strM2492l.startsWith("vp08")) {
            return MimeTypes.VIDEO_VP8;
        }
        if (strM2492l.startsWith("mp4a")) {
            if (strM2492l.startsWith("mp4a.") && (bVarM32061f = m32061f(strM2492l)) != null) {
                strM32060e = m32060e(bVarM32061f.f88354a);
            }
            return strM32060e == null ? MimeTypes.AUDIO_AAC : strM32060e;
        }
        if (strM2492l.startsWith("mha1")) {
            return "audio/mha1";
        }
        if (strM2492l.startsWith("mhm1")) {
            return "audio/mhm1";
        }
        if (strM2492l.startsWith(AudioCodec.AUDIO_CODEC_AC3) || strM2492l.startsWith("dac3")) {
            return MimeTypes.AUDIO_AC3;
        }
        if (strM2492l.startsWith(AudioCodec.AUDIO_CODEC_EAC3) || strM2492l.startsWith("dec3")) {
            return MimeTypes.AUDIO_E_AC3;
        }
        if (strM2492l.startsWith(AudioCodec.AUDIO_CODEC_EAC3_JOC)) {
            return MimeTypes.AUDIO_E_AC3_JOC;
        }
        if (strM2492l.startsWith("ac-4") || strM2492l.startsWith("dac4")) {
            return MimeTypes.AUDIO_AC4;
        }
        if (strM2492l.startsWith("dtsc")) {
            return MimeTypes.AUDIO_DTS;
        }
        if (strM2492l.startsWith("dtse")) {
            return MimeTypes.AUDIO_DTS_EXPRESS;
        }
        if (strM2492l.startsWith("dtsh") || strM2492l.startsWith("dtsl")) {
            return MimeTypes.AUDIO_DTS_HD;
        }
        if (strM2492l.startsWith("dtsx")) {
            return "audio/vnd.dts.uhd;profile=p2";
        }
        if (strM2492l.startsWith("opus")) {
            return MimeTypes.AUDIO_OPUS;
        }
        if (strM2492l.startsWith("vorbis")) {
            return MimeTypes.AUDIO_VORBIS;
        }
        if (strM2492l.startsWith("flac")) {
            return MimeTypes.AUDIO_FLAC;
        }
        if (strM2492l.startsWith("stpp")) {
            return MimeTypes.APPLICATION_TTML;
        }
        if (strM2492l.startsWith("wvtt")) {
            return MimeTypes.TEXT_VTT;
        }
        if (strM2492l.contains("cea708")) {
            return MimeTypes.APPLICATION_CEA708;
        }
        if (strM2492l.contains("eia608") || strM2492l.contains("cea608")) {
            return MimeTypes.APPLICATION_CEA608;
        }
        ArrayList<a> arrayList = f88352a;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.get(i10).getClass();
            if (strM2492l.startsWith(null)) {
                break;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static String m32060e(int i10) {
        if (i10 == 32) {
            return MimeTypes.VIDEO_MP4V;
        }
        if (i10 == 33) {
            return MimeTypes.VIDEO_H264;
        }
        if (i10 == 35) {
            return MimeTypes.VIDEO_H265;
        }
        if (i10 == 64) {
            return MimeTypes.AUDIO_AAC;
        }
        if (i10 == 163) {
            return MimeTypes.VIDEO_VC1;
        }
        if (i10 == 177) {
            return MimeTypes.VIDEO_VP9;
        }
        if (i10 == 221) {
            return MimeTypes.AUDIO_VORBIS;
        }
        if (i10 == 165) {
            return MimeTypes.AUDIO_AC3;
        }
        if (i10 == 166) {
            return MimeTypes.AUDIO_E_AC3;
        }
        switch (i10) {
            case 96:
            case 97:
            case 98:
            case 99:
            case 100:
            case 101:
                return MimeTypes.VIDEO_MPEG2;
            case 102:
            case 103:
            case 104:
                return MimeTypes.AUDIO_AAC;
            case 105:
            case 107:
                return MimeTypes.AUDIO_MPEG;
            case 106:
                return MimeTypes.VIDEO_MPEG;
            case 108:
                return "image/jpeg";
            default:
                switch (i10) {
                    case C13449BR.hideDivider /* 169 */:
                    case 172:
                        return MimeTypes.AUDIO_DTS;
                    case C13449BR.hideEllipse /* 170 */:
                    case C13449BR.hideEndMargin /* 171 */:
                        return MimeTypes.AUDIO_DTS_HD;
                    case C13449BR.hideSchedule /* 173 */:
                        return MimeTypes.AUDIO_OPUS;
                    case C13449BR.hideSeparator /* 174 */:
                        return MimeTypes.AUDIO_AC4;
                    default:
                        return null;
                }
        }
    }

    /* JADX INFO: renamed from: f */
    public static b m32061f(String str) {
        Matcher matcher = f88353b.matcher(str);
        if (!matcher.matches()) {
            return null;
        }
        String strGroup = matcher.group(1);
        strGroup.getClass();
        String strGroup2 = matcher.group(2);
        try {
            return new b(Integer.parseInt(strGroup, 16), strGroup2 != null ? Integer.parseInt(strGroup2) : 0);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    public static String m32062g(String str) {
        int iIndexOf;
        if (str == null || (iIndexOf = str.indexOf(47)) == -1) {
            return null;
        }
        return str.substring(0, iIndexOf);
    }

    /* JADX INFO: renamed from: h */
    public static int m32063h(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (m32064i(str)) {
            return 1;
        }
        if (m32068m(str)) {
            return 2;
        }
        if (m32067l(str)) {
            return 3;
        }
        if (m32066k(str)) {
            return 4;
        }
        if (MimeTypes.APPLICATION_ID3.equals(str) || MimeTypes.APPLICATION_EMSG.equals(str) || MimeTypes.APPLICATION_SCTE35.equals(str) || MimeTypes.APPLICATION_ICY.equals(str) || "application/vnd.dvb.ait".equals(str) || "application/meta".equals(str) || "application/x-itut-t35".equals(str)) {
            return 5;
        }
        if (MimeTypes.APPLICATION_CAMERA_MOTION.equals(str)) {
            return 6;
        }
        ArrayList<a> arrayList = f88352a;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.get(i10).getClass();
            if (str.equals(null)) {
                return 0;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m32064i(String str) {
        return MimeTypes.BASE_TYPE_AUDIO.equals(m32062g(str));
    }

    /* JADX INFO: renamed from: j */
    public static boolean m32065j(String str, String str2) {
        if (str == null) {
            return false;
        }
        if (str.startsWith("dvhe") || str.startsWith("dvh1") || str.startsWith("dav1")) {
            return true;
        }
        if (str2 == null) {
            return false;
        }
        return (str2.startsWith("dvhe") && str.startsWith("hev1")) || (str2.startsWith("dvh1") && str.startsWith("hvc1")) || ((str2.startsWith("dvav") && str.startsWith("avc3")) || ((str2.startsWith("dva1") && str.startsWith("avc1")) || (str2.startsWith("dav1") && str.startsWith("av01"))));
    }

    /* JADX INFO: renamed from: k */
    public static boolean m32066k(String str) {
        return TtmlNode.TAG_IMAGE.equals(m32062g(str)) || "application/x-image-uri".equals(str);
    }

    /* JADX INFO: renamed from: l */
    public static boolean m32067l(String str) {
        return MimeTypes.BASE_TYPE_TEXT.equals(m32062g(str)) || "application/x-media3-cues".equals(str) || MimeTypes.APPLICATION_CEA608.equals(str) || MimeTypes.APPLICATION_CEA708.equals(str) || MimeTypes.APPLICATION_MP4CEA608.equals(str) || MimeTypes.APPLICATION_SUBRIP.equals(str) || MimeTypes.APPLICATION_TTML.equals(str) || MimeTypes.APPLICATION_TX3G.equals(str) || MimeTypes.APPLICATION_MP4VTT.equals(str) || MimeTypes.APPLICATION_RAWCC.equals(str) || MimeTypes.APPLICATION_VOBSUB.equals(str) || MimeTypes.APPLICATION_PGS.equals(str) || MimeTypes.APPLICATION_DVBSUBS.equals(str);
    }

    /* JADX INFO: renamed from: m */
    public static boolean m32068m(String str) {
        return MimeTypes.BASE_TYPE_VIDEO.equals(m32062g(str));
    }

    /* JADX INFO: renamed from: n */
    public static String m32069n(String str) {
        if (str == null) {
            return null;
        }
        String strM2492l = C1443i.m2492l(str);
        strM2492l.getClass();
        switch (strM2492l) {
            case "video/x-mvhevc":
                return "video/mv-hevc";
            case "audio/x-flac":
                return MimeTypes.AUDIO_FLAC;
            case "application/x-mpegurl":
                return MimeTypes.APPLICATION_M3U8;
            case "audio/x-wav":
                return "audio/wav";
            case "audio/mpeg-l1":
                return MimeTypes.AUDIO_MPEG_L1;
            case "audio/mpeg-l2":
                return MimeTypes.AUDIO_MPEG_L2;
            case "audio/mp3":
                return MimeTypes.AUDIO_MPEG;
            default:
                return strM2492l;
        }
    }
}
