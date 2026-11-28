package p509z3;

import C3.d0;
import Fi.i;
import android.text.TextUtils;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.player.AudioCodec;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ArrayList<a> f86434a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Pattern f86435b = Pattern.compile("^mp4a\\.([a-zA-Z0-9]{2})(?:\\.([0-9]{1,2}))?$");

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f86436a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f86437b;

        public b(int i10, int i11) {
            this.f86436a = i10;
            this.f86437b = i11;
        }

        public final int a() {
            int i10 = this.f86437b;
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
            return C.BUFFER_FLAG_ENCRYPTED;
        }
    }

    public static boolean a(String str, String str2) {
        b bVarF;
        int iA;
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
                return (str2 == null || (bVarF = f(str2)) == null || (iA = bVarF.a()) == 0 || iA == 16) ? false : true;
            default:
                return false;
        }
    }

    public static String b(String str, String str2) {
        if (str != null && str2 != null) {
            String[] strArrZ = d0.Z(str);
            StringBuilder sb2 = new StringBuilder();
            for (String str3 : strArrZ) {
                if (str2.equals(d(str3))) {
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

    public static int c(String str, String str2) {
        b bVarF;
        str.getClass();
        switch (str) {
            case "audio/eac3-joc":
                return 18;
            case "audio/vnd.dts.hd;profile=lbr":
                return 8;
            case "audio/vnd.dts":
                return 7;
            case "audio/mp4a-latm":
                if (str2 == null || (bVarF = f(str2)) == null) {
                    return 0;
                }
                return bVarF.a();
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

    public static String d(String str) {
        b bVarF;
        String strE = null;
        if (str == null) {
            return null;
        }
        String strL = i.l(str.trim());
        if (strL.startsWith("avc1") || strL.startsWith("avc3")) {
            return MimeTypes.VIDEO_H264;
        }
        if (strL.startsWith("hev1") || strL.startsWith("hvc1")) {
            return MimeTypes.VIDEO_H265;
        }
        if (strL.startsWith("vvc1") || strL.startsWith("vvi1")) {
            return "video/vvc";
        }
        if (strL.startsWith("dvav") || strL.startsWith("dva1") || strL.startsWith("dvhe") || strL.startsWith("dvh1") || strL.startsWith("dav1")) {
            return MimeTypes.VIDEO_DOLBY_VISION;
        }
        if (strL.startsWith("av01")) {
            return MimeTypes.VIDEO_AV1;
        }
        if (strL.startsWith("vp9") || strL.startsWith("vp09")) {
            return MimeTypes.VIDEO_VP9;
        }
        if (strL.startsWith("vp8") || strL.startsWith("vp08")) {
            return MimeTypes.VIDEO_VP8;
        }
        if (strL.startsWith("mp4a")) {
            if (strL.startsWith("mp4a.") && (bVarF = f(strL)) != null) {
                strE = e(bVarF.f86436a);
            }
            return strE == null ? MimeTypes.AUDIO_AAC : strE;
        }
        if (strL.startsWith("mha1")) {
            return "audio/mha1";
        }
        if (strL.startsWith("mhm1")) {
            return "audio/mhm1";
        }
        if (strL.startsWith(AudioCodec.AUDIO_CODEC_AC3) || strL.startsWith("dac3")) {
            return MimeTypes.AUDIO_AC3;
        }
        if (strL.startsWith(AudioCodec.AUDIO_CODEC_EAC3) || strL.startsWith("dec3")) {
            return MimeTypes.AUDIO_E_AC3;
        }
        if (strL.startsWith(AudioCodec.AUDIO_CODEC_EAC3_JOC)) {
            return MimeTypes.AUDIO_E_AC3_JOC;
        }
        if (strL.startsWith("ac-4") || strL.startsWith("dac4")) {
            return MimeTypes.AUDIO_AC4;
        }
        if (strL.startsWith("dtsc")) {
            return MimeTypes.AUDIO_DTS;
        }
        if (strL.startsWith("dtse")) {
            return MimeTypes.AUDIO_DTS_EXPRESS;
        }
        if (strL.startsWith("dtsh") || strL.startsWith("dtsl")) {
            return MimeTypes.AUDIO_DTS_HD;
        }
        if (strL.startsWith("dtsx")) {
            return "audio/vnd.dts.uhd;profile=p2";
        }
        if (strL.startsWith("opus")) {
            return MimeTypes.AUDIO_OPUS;
        }
        if (strL.startsWith("vorbis")) {
            return MimeTypes.AUDIO_VORBIS;
        }
        if (strL.startsWith("flac")) {
            return MimeTypes.AUDIO_FLAC;
        }
        if (strL.startsWith("stpp")) {
            return MimeTypes.APPLICATION_TTML;
        }
        if (strL.startsWith("wvtt")) {
            return MimeTypes.TEXT_VTT;
        }
        if (strL.contains("cea708")) {
            return MimeTypes.APPLICATION_CEA708;
        }
        if (strL.contains("eia608") || strL.contains("cea608")) {
            return MimeTypes.APPLICATION_CEA608;
        }
        ArrayList<a> arrayList = f86434a;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.get(i10).getClass();
            if (strL.startsWith(null)) {
                break;
            }
        }
        return null;
    }

    public static String e(int i10) {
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
                    case BR.hideDivider /* 169 */:
                    case 172:
                        return MimeTypes.AUDIO_DTS;
                    case BR.hideEllipse /* 170 */:
                    case BR.hideEndMargin /* 171 */:
                        return MimeTypes.AUDIO_DTS_HD;
                    case BR.hideSchedule /* 173 */:
                        return MimeTypes.AUDIO_OPUS;
                    case BR.hideSeparator /* 174 */:
                        return MimeTypes.AUDIO_AC4;
                    default:
                        return null;
                }
        }
    }

    public static b f(String str) {
        Matcher matcher = f86435b.matcher(str);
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

    public static String g(String str) {
        int iIndexOf;
        if (str == null || (iIndexOf = str.indexOf(47)) == -1) {
            return null;
        }
        return str.substring(0, iIndexOf);
    }

    public static int h(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (i(str)) {
            return 1;
        }
        if (m(str)) {
            return 2;
        }
        if (l(str)) {
            return 3;
        }
        if (k(str)) {
            return 4;
        }
        if (MimeTypes.APPLICATION_ID3.equals(str) || MimeTypes.APPLICATION_EMSG.equals(str) || MimeTypes.APPLICATION_SCTE35.equals(str) || MimeTypes.APPLICATION_ICY.equals(str) || "application/vnd.dvb.ait".equals(str) || "application/meta".equals(str) || "application/x-itut-t35".equals(str)) {
            return 5;
        }
        if (MimeTypes.APPLICATION_CAMERA_MOTION.equals(str)) {
            return 6;
        }
        ArrayList<a> arrayList = f86434a;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.get(i10).getClass();
            if (str.equals(null)) {
                return 0;
            }
        }
        return -1;
    }

    public static boolean i(String str) {
        return MimeTypes.BASE_TYPE_AUDIO.equals(g(str));
    }

    public static boolean j(String str, String str2) {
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

    public static boolean k(String str) {
        return TtmlNode.TAG_IMAGE.equals(g(str)) || "application/x-image-uri".equals(str);
    }

    public static boolean l(String str) {
        return MimeTypes.BASE_TYPE_TEXT.equals(g(str)) || "application/x-media3-cues".equals(str) || MimeTypes.APPLICATION_CEA608.equals(str) || MimeTypes.APPLICATION_CEA708.equals(str) || MimeTypes.APPLICATION_MP4CEA608.equals(str) || MimeTypes.APPLICATION_SUBRIP.equals(str) || MimeTypes.APPLICATION_TTML.equals(str) || MimeTypes.APPLICATION_TX3G.equals(str) || MimeTypes.APPLICATION_MP4VTT.equals(str) || MimeTypes.APPLICATION_RAWCC.equals(str) || MimeTypes.APPLICATION_VOBSUB.equals(str) || MimeTypes.APPLICATION_PGS.equals(str) || MimeTypes.APPLICATION_DVBSUBS.equals(str);
    }

    public static boolean m(String str) {
        return MimeTypes.BASE_TYPE_VIDEO.equals(g(str));
    }

    public static String n(String str) {
        if (str == null) {
            return null;
        }
        String strL = i.l(str);
        strL.getClass();
        switch (strL) {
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
                return strL;
        }
    }
}
