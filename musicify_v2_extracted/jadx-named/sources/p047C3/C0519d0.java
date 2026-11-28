package p047C3;

import android.annotation.SuppressLint;
import android.app.UiModeManager;
import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.util.SparseArray;
import android.view.Display;
import android.view.WindowManager;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.model.PlaybackSource;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.firebase.messaging.Constants;
import java.io.Closeable;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.Objects;
import java.util.TimeZone;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import ni.C20883a;
import p112F3.C1255m;
import p127Fi.C1443i;
import p133G3.C1491f;
import p195J3.C2519q;
import p228Kf.C3300f;
import p434Uf.AbstractC6765E;
import p453Vf.AbstractC7217a;
import p473Wf.C7478a;
import p473Wf.C7479b;
import p473Wf.C7480c;
import p481X3.C7642i;
import p512Yf.C7992b;
import p533Zf.C8293m;
import p533Zf.C8302v;
import p533Zf.EnumC8288h;
import p533Zf.InterfaceC8287g;
import p533Zf.InterfaceFutureC8297q;
import p987z3.C25700A;
import p987z3.C25701B;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: C3.d0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0519d0 {

    /* JADX INFO: renamed from: a */
    @Deprecated
    public static final int f1713a;

    /* JADX INFO: renamed from: b */
    @Deprecated
    public static final String f1714b;

    /* JADX INFO: renamed from: c */
    @Deprecated
    public static final String f1715c;

    /* JADX INFO: renamed from: d */
    @Deprecated
    public static final String f1716d;

    /* JADX INFO: renamed from: e */
    public static final String f1717e;

    /* JADX INFO: renamed from: f */
    public static final byte[] f1718f;

    /* JADX INFO: renamed from: g */
    public static final long[] f1719g;

    /* JADX INFO: renamed from: h */
    public static final Pattern f1720h;

    /* JADX INFO: renamed from: i */
    public static final Pattern f1721i;

    /* JADX INFO: renamed from: j */
    public static final Pattern f1722j;

    /* JADX INFO: renamed from: k */
    public static HashMap<String, String> f1723k;

    /* JADX INFO: renamed from: l */
    public static final String[] f1724l;

    /* JADX INFO: renamed from: m */
    public static final String[] f1725m;

    /* JADX INFO: renamed from: n */
    public static final int[] f1726n;

    /* JADX INFO: renamed from: o */
    public static final int[] f1727o;

    /* JADX INFO: renamed from: p */
    public static final int[] f1728p;

    static {
        int i10 = Build.VERSION.SDK_INT;
        f1713a = i10;
        String str = Build.DEVICE;
        f1714b = str;
        String str2 = Build.MANUFACTURER;
        f1715c = str2;
        String str3 = Build.MODEL;
        f1716d = str3;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(", ");
        sb2.append(str3);
        sb2.append(", ");
        sb2.append(str2);
        f1717e = C0517c0.m955a(i10, ", ", sb2);
        f1718f = new byte[0];
        f1719g = new long[0];
        f1720h = Pattern.compile("(\\d\\d\\d\\d)\\-(\\d\\d)\\-(\\d\\d)[Tt ](\\d\\d):(\\d\\d):(\\d\\d)([\\.,](\\d+))?([Zz]|((\\+|\\-)(\\d?\\d):?(\\d\\d)?))?");
        Pattern.compile("^(-)?P(([0-9]*)Y)?(([0-9]*)M)?(([0-9]*)D)?(T(([0-9]*)H)?(([0-9]*)M)?(([0-9.]*)S)?)?$");
        f1721i = Pattern.compile("%([A-Fa-f0-9]{2})");
        f1722j = Pattern.compile("(?:.*\\.)?isml?(?:/(manifest(.*))?)?", 2);
        f1724l = new String[]{"alb", "sq", "arm", "hy", "baq", "eu", "bur", "my", "tib", "bo", "chi", "zh", "cze", "cs", "dut", "nl", "ger", "de", "gre", "el", "fre", "fr", "geo", "ka", "ice", "is", "mac", "mk", "mao", "mi", "may", "ms", "per", "fa", "rum", "ro", "scc", "hbs-srp", "slo", "sk", "wel", "cy", "id", "ms-ind", "iw", "he", "heb", "he", "ji", "yi", "arb", "ar-arb", "in", "ms-ind", "ind", "ms-ind", "nb", "no-nob", "nob", "no-nob", "nn", "no-nno", "nno", "no-nno", "tw", "ak-twi", "twi", "ak-twi", "bs", "hbs-bos", "bos", "hbs-bos", "hr", "hbs-hrv", "hrv", "hbs-hrv", "sr", "hbs-srp", "srp", "hbs-srp", "cmn", "zh-cmn", "hak", "zh-hak", "nan", "zh-nan", "hsn", "zh-hsn"};
        f1725m = new String[]{"i-lux", "lb", "i-hak", "zh-hak", "i-navajo", "nv", "no-bok", "no-nob", "no-nyn", "no-nno", "zh-guoyu", "zh-cmn", "zh-hakka", "zh-hak", "zh-min-nan", "zh-nan", "zh-xiang", "zh-hsn"};
        f1726n = new int[]{0, 79764919, 159529838, 222504665, 319059676, 398814059, 445009330, 507990021, 638119352, 583659535, 797628118, 726387553, 890018660, 835552979, 1015980042, 944750013, 1276238704, 1221641927, 1167319070, 1095957929, 1595256236, 1540665371, 1452775106, 1381403509, 1780037320, 1859660671, 1671105958, 1733955601, 2031960084, 2111593891, 1889500026, 1952343757, -1742489888, -1662866601, -1851683442, -1788833735, -1960329156, -1880695413, -2103051438, -2040207643, -1104454824, -1159051537, -1213636554, -1284997759, -1389417084, -1444007885, -1532160278, -1603531939, -734892656, -789352409, -575645954, -646886583, -952755380, -1007220997, -827056094, -898286187, -231047128, -151282273, -71779514, -8804623, -515967244, -436212925, -390279782, -327299027, 881225847, 809987520, 1023691545, 969234094, 662832811, 591600412, 771767749, 717299826, 311336399, 374308984, 453813921, 533576470, 25881363, 88864420, 134795389, 214552010, 2023205639, 2086057648, 1897238633, 1976864222, 1804852699, 1867694188, 1645340341, 1724971778, 1587496639, 1516133128, 1461550545, 1406951526, 1302016099, 1230646740, 1142491917, 1087903418, -1398421865, -1469785312, -1524105735, -1578704818, -1079922613, -1151291908, -1239184603, -1293773166, -1968362705, -1905510760, -2094067647, -2014441994, -1716953613, -1654112188, -1876203875, -1796572374, -525066777, -462094256, -382327159, -302564546, -206542021, -143559028, -97365931, -17609246, -960696225, -1031934488, -817968335, -872425850, -709327229, -780559564, -600130067, -654598054, 1762451694, 1842216281, 1619975040, 1682949687, 2047383090, 2127137669, 1938468188, 2001449195, 1325665622, 1271206113, 1183200824, 1111960463, 1543535498, 1489069629, 1434599652, 1363369299, 622672798, 568075817, 748617968, 677256519, 907627842, 853037301, 1067152940, 995781531, 51762726, 131386257, 177728840, 240578815, 269590778, 349224269, 429104020, 491947555, -248556018, -168932423, -122852000, -60002089, -500490030, -420856475, -341238852, -278395381, -685261898, -739858943, -559578920, -630940305, -1004286614, -1058877219, -845023740, -916395085, -1119974018, -1174433591, -1262701040, -1333941337, -1371866206, -1426332139, -1481064244, -1552294533, -1690935098, -1611170447, -1833673816, -1770699233, -2009983462, -1930228819, -2119160460, -2056179517, 1569362073, 1498123566, 1409854455, 1355396672, 1317987909, 1246755826, 1192025387, 1137557660, 2072149281, 2135122070, 1912620623, 1992383480, 1753615357, 1816598090, 1627664531, 1707420964, 295390185, 358241886, 404320391, 483945776, 43990325, 106832002, 186451547, 266083308, 932423249, 861060070, 1041341759, 986742920, 613929101, 542559546, 756411363, 701822548, -978770311, -1050133554, -869589737, -924188512, -693284699, -764654318, -550540341, -605129092, -475935807, -413084042, -366743377, -287118056, -257573603, -194731862, -114850189, -35218492, -1984365303, -1921392450, -2143631769, -2063868976, -1698919467, -1635936670, -1824608069, -1744851700, -1347415887, -1418654458, -1506661409, -1561119128, -1129027987, -1200260134, -1254728445, -1309196108};
        f1727o = new int[]{0, 4129, 8258, 12387, 16516, 20645, 24774, 28903, 33032, 37161, 41290, 45419, 49548, 53677, 57806, 61935};
        f1728p = new int[]{0, 7, 14, 9, 28, 27, 18, 21, 56, 63, 54, 49, 36, 35, 42, 45, 112, C13449BR.duration, 126, 121, 108, 107, 98, 101, 72, 79, 70, 65, 84, 83, 90, 93, 224, C13449BR.isInUberHeader, C13449BR.isLyricRtl, C13449BR.isItemSelected, C13449BR.isSelectAllChecked, C13449BR.isSeeAllVisible, C13449BR.isPiP, C13449BR.isPlaylist, C13449BR.isDigitalMaster, C13449BR.isExplicit, C13449BR.isDescriptionEnabled, C13449BR.isCloudIdUniversal, C13449BR.includedLayoutMargins, C13449BR.inLibrary, C13449BR.isActionDisabled, C13449BR.isAddMusicMode, 144, C13449BR.fullName, C13449BR.hasPrevious, C13449BR.gradientColorOverride, 140, C13449BR.extendGradientColor, 130, C13449BR.errorMode, C13449BR.hideDescription, C13449BR.hideSeparatorItemAtPosition, C13449BR.heroOverlayTitle, C13449BR.height, C13449BR.horizontalMargin, C13449BR.hometown, C13449BR.imageAspectRatio, 189, C13449BR.invitee_first_name, 192, C13449BR.inviter_email_id, C13449BR.isAvailable, 219, C13449BR.isEnabled, C13449BR.isDarkBackground, C13449BR.isCollaborative, 255, C13449BR.isProfileEditMode, C13449BR.isPageHeader, C13449BR.isPointerOnTop, C13449BR.isFollowButtonInactive, C13449BR.isGreyedOut, C13449BR.isLoading, C13449BR.isLast, C13449BR.horizontalPaddingOverride, C13449BR.hideTitle, C13449BR.iconDrawable, C13449BR.imageUrl, C13449BR.hideEndMargin, 172, C13449BR.heroOverlayDesc, C13449BR.heroArtwork, 143, C13449BR.explanation, 129, 134, C13449BR.forceLyricsButtonEnabled, C13449BR.foregroundDrawable, C13449BR.hasOwnerRequestedToFollow, C13449BR.hasArtistLink, 39, 32, 41, 46, 59, 60, 53, 50, 31, 24, 17, 22, 3, 4, 13, 10, 87, 80, 89, 94, 75, 76, 69, 66, 111, 104, 97, 102, 115, C13449BR.displayTextTitle, 125, 122, C13449BR.explicit, 142, 135, 128, C13449BR.frequencyTxt, C13449BR.footnote, C13449BR.hasCollab, C13449BR.hasNext, C13449BR.highlightScale, C13449BR.horizontalPadding, C13449BR.imageUrls, C13449BR.icon, C13449BR.hideSchedule, C13449BR.hideEllipse, C13449BR.heroBGColor, C13449BR.heroImageUrl, C13449BR.isPronunciationRtl, C13449BR.isShowOffYourPlaylistMode, C13449BR.isPreviewPlaying, 240, C13449BR.isGroup, C13449BR.isFloatingSearchBarHidden, C13449BR.isLaunchAsLibraryItem, C13449BR.isLive, C13449BR.imageWidth, C13449BR.initials, 207, 200, C13449BR.isExpanded, C13449BR.isDownloading, C13449BR.isDarkArtwork, C13449BR.isDarkBG, 105, 110, 103, 96, C13449BR.downloaded, 114, C13449BR.elapsedTimeFormatted, 124, 81, 86, 95, 88, 77, 74, 67, 68, 25, 30, 23, 16, 5, 2, 11, 12, 33, 38, 47, 40, 61, 58, 51, 52, 78, 73, 64, 71, 82, 85, 92, 91, C13449BR.drawableResId, 113, 120, 127, 106, 109, 100, 99, 62, 57, 48, 55, 34, 37, 44, 43, 6, 1, 8, 15, 26, 29, 20, 19, C13449BR.hideSeparator, C13449BR.hideDivider, C13449BR.hasVariation, C13449BR.hiddenOnSocialProfile, C13449BR.highlighted, C13449BR.horizontalMarginOverride, 188, C13449BR.imageHeight, C13449BR.friendsSetting, C13449BR.footerAction, C13449BR.genre, C13449BR.hasProfile, 138, 141, 132, 131, C13449BR.isExplanationVisible, C13449BR.isDividerVisible, C13449BR.isButtonEnabled, C13449BR.isDescriptionVisible, C13449BR.impressionIds, C13449BR.indicatorColor, C13449BR.isActivated, C13449BR.isActionModeActive, C13449BR.isHidden, C13449BR.isFirst, C13449BR.isInitialized, C13449BR.isMadeForYou, C13449BR.isSeeAllInvisible, C13449BR.isSelected, C13449BR.isPlaying, C13449BR.isPlayerVisible};
    }

    /* JADX INFO: renamed from: A */
    public static int m956A(int i10, ByteOrder byteOrder) {
        if (i10 == 8) {
            return 3;
        }
        if (i10 == 16) {
            return byteOrder.equals(ByteOrder.LITTLE_ENDIAN) ? 2 : 268435456;
        }
        if (i10 == 24) {
            return byteOrder.equals(ByteOrder.LITTLE_ENDIAN) ? 21 : 1342177280;
        }
        if (i10 != 32) {
            return 0;
        }
        return byteOrder.equals(ByteOrder.LITTLE_ENDIAN) ? 22 : 1610612736;
    }

    /* JADX INFO: renamed from: B */
    public static long m957B(long j10, float f10) {
        return f10 == 1.0f ? j10 : Math.round(j10 / ((double) f10));
    }

    /* JADX INFO: renamed from: C */
    public static ArrayList m958C(int i10) {
        ArrayList arrayList = new ArrayList();
        if ((i10 & 1) != 0) {
            arrayList.add("main");
        }
        if ((i10 & 2) != 0) {
            arrayList.add("alt");
        }
        if ((i10 & 4) != 0) {
            arrayList.add("supplementary");
        }
        if ((i10 & 8) != 0) {
            arrayList.add("commentary");
        }
        if ((i10 & 16) != 0) {
            arrayList.add("dub");
        }
        if ((i10 & 32) != 0) {
            arrayList.add("emergency");
        }
        if ((i10 & 64) != 0) {
            arrayList.add("caption");
        }
        if ((i10 & 128) != 0) {
            arrayList.add("subtitle");
        }
        if ((i10 & 256) != 0) {
            arrayList.add("sign");
        }
        if ((i10 & 512) != 0) {
            arrayList.add("describes-video");
        }
        if ((i10 & 1024) != 0) {
            arrayList.add("describes-music");
        }
        if ((i10 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
            arrayList.add("enhanced-intelligibility");
        }
        if ((i10 & 4096) != 0) {
            arrayList.add("transcribes-dialog");
        }
        if ((i10 & C16311C.ROLE_FLAG_EASY_TO_READ) != 0) {
            arrayList.add("easy-read");
        }
        if ((i10 & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
            arrayList.add("trick-play");
        }
        if ((32768 & i10) != 0) {
            arrayList.add("auxiliary");
        }
        if ((65536 & i10) != 0) {
            arrayList.add("original-content");
        }
        if ((131072 & i10) != 0) {
            arrayList.add("home-team-radio");
        }
        if ((i10 & 262144) != 0) {
            arrayList.add("away-team-radio");
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: D */
    public static String m959D(int i10) {
        switch (i10) {
            case -2:
                return "none";
            case -1:
                return PlaybackSource.UNKNOWN;
            case 0:
                return "default";
            case 1:
                return MimeTypes.BASE_TYPE_AUDIO;
            case 2:
                return MimeTypes.BASE_TYPE_VIDEO;
            case 3:
                return MimeTypes.BASE_TYPE_TEXT;
            case 4:
                return TtmlNode.TAG_IMAGE;
            case 5:
                return TtmlNode.TAG_METADATA;
            case 6:
                return "camera motion";
            default:
                return i10 >= 10000 ? C2519q.m4021d(i10, "custom (", ")") : "?";
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002a  */
    /* JADX WARN: Code duplicated, block: B:20:0x002e A[RETURN] */
    /* JADX INFO: renamed from: E */
    public static boolean m960E(InterfaceC25705F interfaceC25705F) {
        boolean z10 = false;
        if (interfaceC25705F == null) {
            return false;
        }
        int playbackState = interfaceC25705F.getPlaybackState();
        if (playbackState != 1 || !interfaceC25705F.mo4110h(2)) {
            if (playbackState == 4 && interfaceC25705F.mo4110h(4)) {
                interfaceC25705F.seekToDefaultPosition();
            }
            if (interfaceC25705F.mo4110h(1)) {
                return z10;
            }
            interfaceC25705F.play();
            return true;
        }
        interfaceC25705F.prepare();
        z10 = true;
        if (interfaceC25705F.mo4110h(1)) {
            return z10;
        }
        interfaceC25705F.play();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:76:0x00e1 A[RETURN] */
    /* JADX INFO: renamed from: F */
    public static int m961F(Uri uri, String str) {
        int i10;
        if (str != null) {
            switch (str) {
                case "application/x-mpegURL":
                    return 2;
                case "application/vnd.ms-sstr+xml":
                    return 1;
                case "application/dash+xml":
                    return 0;
                case "application/x-rtsp":
                    return 3;
                default:
                    return 4;
            }
        }
        String scheme = uri.getScheme();
        if (scheme == null || (!C1443i.m2486f("rtsp", scheme) && !C1443i.m2486f("rtspt", scheme))) {
            String lastPathSegment = uri.getLastPathSegment();
            if (lastPathSegment != null) {
                int iLastIndexOf = lastPathSegment.lastIndexOf(46);
                if (iLastIndexOf >= 0) {
                    String strM2492l = C1443i.m2492l(lastPathSegment.substring(iLastIndexOf + 1));
                    strM2492l.getClass();
                    switch (strM2492l.hashCode()) {
                        case 104579:
                            if (strM2492l.equals("ism")) {
                            }
                            break;
                        case 108321:
                            if (strM2492l.equals("mpd")) {
                            }
                            break;
                        case 3242057:
                            if (strM2492l.equals("isml")) {
                            }
                            break;
                        case 3299913:
                            if (strM2492l.equals("m3u8")) {
                            }
                            break;
                    }
                    /*  JADX ERROR: Method code generation error
                        java.lang.NullPointerException: Switch insn not found in header
                        	at java.base/java.util.Objects.requireNonNull(Objects.java:259)
                        	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:246)
                        	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                        */
                    /*
                        Method dump skipped, instruction units count: 286
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: p047C3.C0519d0.m961F(android.net.Uri, java.lang.String):int");
                }

                /* JADX INFO: renamed from: G */
                public static boolean m962G(C0497K c0497k, C0497K c0497k2, Inflater inflater) {
                    if (c0497k.m885a() == 0) {
                        return false;
                    }
                    if (c0497k2.f1631a.length < c0497k.m885a()) {
                        c0497k2.m886c(c0497k.m885a() * 2);
                    }
                    if (inflater == null) {
                        inflater = new Inflater();
                    }
                    inflater.setInput(c0497k.f1631a, c0497k.f1632b, c0497k.m885a());
                    int iInflate = 0;
                    while (true) {
                        try {
                            byte[] bArr = c0497k2.f1631a;
                            iInflate += inflater.inflate(bArr, iInflate, bArr.length - iInflate);
                            if (inflater.finished()) {
                                c0497k2.m882M(iInflate);
                                inflater.reset();
                                return true;
                            }
                            if (!inflater.needsDictionary() && !inflater.needsInput()) {
                                byte[] bArr2 = c0497k2.f1631a;
                                if (iInflate == bArr2.length) {
                                    c0497k2.m886c(bArr2.length * 2);
                                }
                            }
                            inflater.reset();
                            return false;
                        } catch (DataFormatException unused) {
                            inflater.reset();
                            return false;
                        } catch (Throwable th2) {
                            inflater.reset();
                            throw th2;
                        }
                    }
                }

                /* JADX INFO: renamed from: H */
                public static boolean m963H(int i10) {
                    return i10 == 21 || i10 == 1342177280 || i10 == 22 || i10 == 1610612736 || i10 == 4 || i10 == 1879048192;
                }

                /* JADX INFO: renamed from: I */
                public static boolean m964I(int i10) {
                    return i10 == 3 || i10 == 2 || i10 == 268435456 || i10 == 21 || i10 == 1342177280 || i10 == 22 || i10 == 1610612736 || i10 == 4 || i10 == 1879048192;
                }

                /* JADX INFO: renamed from: J */
                public static boolean m965J(Context context) {
                    int i10 = Build.VERSION.SDK_INT;
                    if (context.getApplicationInfo().targetSdkVersion < 29) {
                        return true;
                    }
                    if (i10 == 30) {
                        String str = Build.MODEL;
                        if (C1443i.m2486f(str, "moto g(20)") || C1443i.m2486f(str, "rmx3231")) {
                            return true;
                        }
                    }
                    return i10 == 34 && C1443i.m2486f(Build.MODEL, "sm-x200");
                }

                /* JADX INFO: renamed from: K */
                public static boolean m966K(int i10) {
                    return i10 == 10 || i10 == 13;
                }

                /* JADX INFO: renamed from: L */
                public static boolean m967L(Context context) {
                    UiModeManager uiModeManager = (UiModeManager) context.getApplicationContext().getSystemService("uimode");
                    return uiModeManager != null && uiModeManager.getCurrentModeType() == 4;
                }

                /* JADX INFO: renamed from: M */
                public static void m968M(int i10, int i11, int i12, ArrayList arrayList) {
                    ArrayDeque arrayDeque = new ArrayDeque();
                    for (int i13 = (i11 - i10) - 1; i13 >= 0; i13--) {
                        arrayDeque.addFirst(arrayList.remove(i10 + i13));
                    }
                    arrayList.addAll(Math.min(i12, arrayList.size()), arrayDeque);
                }

                /* JADX INFO: renamed from: N */
                public static long m969N(long j10) {
                    return (j10 == C16311C.TIME_UNSET || j10 == Long.MIN_VALUE) ? j10 : j10 * 1000;
                }

                /* JADX INFO: renamed from: O */
                public static String m970O(String str) {
                    if (str == null) {
                        return null;
                    }
                    String strReplace = str.replace('_', '-');
                    if (!strReplace.isEmpty() && !strReplace.equals(C16311C.LANGUAGE_UNDETERMINED)) {
                        str = strReplace;
                    }
                    String strM2492l = C1443i.m2492l(str);
                    int i10 = 0;
                    String str2 = strM2492l.split("-", 2)[0];
                    if (f1723k == null) {
                        String[] iSOLanguages = Locale.getISOLanguages();
                        int length = iSOLanguages.length;
                        String[] strArr = f1724l;
                        HashMap<String, String> map = new HashMap<>(length + strArr.length);
                        for (String str3 : iSOLanguages) {
                            try {
                                String iSO3Language = new Locale(str3).getISO3Language();
                                if (!TextUtils.isEmpty(iSO3Language)) {
                                    map.put(iSO3Language, str3);
                                }
                            } catch (MissingResourceException unused) {
                            }
                        }
                        for (int i11 = 0; i11 < strArr.length; i11 += 2) {
                            map.put(strArr[i11], strArr[i11 + 1]);
                        }
                        f1723k = map;
                    }
                    String str4 = f1723k.get(str2);
                    if (str4 != null) {
                        StringBuilder sbM2562c = C1491f.m2562c(str4);
                        sbM2562c.append(strM2492l.substring(str2.length()));
                        strM2492l = sbM2562c.toString();
                        str2 = str4;
                    }
                    if (!"no".equals(str2) && !"i".equals(str2) && !"zh".equals(str2)) {
                        return strM2492l;
                    }
                    while (true) {
                        String[] strArr2 = f1725m;
                        if (i10 >= strArr2.length) {
                            return strM2492l;
                        }
                        if (strM2492l.startsWith(strArr2[i10])) {
                            return strArr2[i10 + 1] + strM2492l.substring(strArr2[i10].length());
                        }
                        i10 += 2;
                    }
                }

                /* JADX INFO: renamed from: P */
                public static <T> T[] m971P(T[] tArr, int i10) {
                    C1255m.m2200n(i10 <= tArr.length);
                    return (T[]) Arrays.copyOf(tArr, i10);
                }

                /* JADX INFO: renamed from: Q */
                public static long m972Q(String str) throws C25701B {
                    Matcher matcher = f1720h.matcher(str);
                    if (!matcher.matches()) {
                        throw C25701B.m32071a(null, "Invalid date/time format: " + str);
                    }
                    int i10 = 0;
                    if (matcher.group(9) != null && !matcher.group(9).equalsIgnoreCase("Z")) {
                        int i11 = Integer.parseInt(matcher.group(12)) * 60;
                        String strGroup = matcher.group(13);
                        i10 = strGroup != null ? Integer.parseInt(strGroup) + i11 : i11;
                        if ("-".equals(matcher.group(11))) {
                            i10 *= -1;
                        }
                    }
                    GregorianCalendar gregorianCalendar = new GregorianCalendar(TimeZone.getTimeZone("GMT"));
                    gregorianCalendar.clear();
                    gregorianCalendar.set(Integer.parseInt(matcher.group(1)), Integer.parseInt(matcher.group(2)) - 1, Integer.parseInt(matcher.group(3)), Integer.parseInt(matcher.group(4)), Integer.parseInt(matcher.group(5)), Integer.parseInt(matcher.group(6)));
                    if (!TextUtils.isEmpty(matcher.group(8))) {
                        gregorianCalendar.set(14, new BigDecimal("0." + matcher.group(8)).movePointRight(3).intValue());
                    }
                    long timeInMillis = gregorianCalendar.getTimeInMillis();
                    return i10 != 0 ? timeInMillis - (((long) i10) * DefaultLoadErrorHandlingPolicy.DEFAULT_TRACK_BLACKLIST_MS) : timeInMillis;
                }

                /* JADX INFO: renamed from: R */
                public static int m973R(long j10, long j11) {
                    long jM9904d = C7480c.m9904d(j10, 100L);
                    return C7992b.m10453m1((jM9904d == Long.MAX_VALUE || jM9904d == Long.MIN_VALUE) ? j10 / (j11 / 100) : jM9904d / j11);
                }

                /* JADX INFO: renamed from: S */
                public static void m974S(Handler handler, Runnable runnable) {
                    Looper looper = handler.getLooper();
                    if (looper.getThread().isAlive()) {
                        if (looper == Looper.myLooper()) {
                            runnable.run();
                        } else {
                            handler.post(runnable);
                        }
                    }
                }

                /* JADX INFO: renamed from: T */
                public static long m975T(int i10, long j10) {
                    return m977V(j10, 1000000L, i10, RoundingMode.DOWN);
                }

                /* JADX INFO: renamed from: U */
                public static void m976U(long[] jArr, long j10) {
                    long j11;
                    RoundingMode roundingMode = RoundingMode.DOWN;
                    int i10 = 0;
                    if (j10 >= 1000000 && j10 % 1000000 == 0) {
                        long jM9902b = C7480c.m9902b(j10, 1000000L, RoundingMode.UNNECESSARY);
                        while (i10 < jArr.length) {
                            jArr[i10] = C7480c.m9902b(jArr[i10], jM9902b, roundingMode);
                            i10++;
                        }
                        return;
                    }
                    if (j10 < 1000000 && 1000000 % j10 == 0) {
                        long jM9902b2 = C7480c.m9902b(1000000L, j10, RoundingMode.UNNECESSARY);
                        while (i10 < jArr.length) {
                            jArr[i10] = C7480c.m9904d(jArr[i10], jM9902b2);
                            i10++;
                        }
                        return;
                    }
                    int i11 = 0;
                    while (i11 < jArr.length) {
                        long j12 = jArr[i11];
                        if (j12 != 0) {
                            if (j10 >= j12 && j10 % j12 == 0) {
                                jArr[i11] = C7480c.m9902b(1000000L, C7480c.m9902b(j10, j12, RoundingMode.UNNECESSARY), roundingMode);
                            } else if (j10 >= j12 || j12 % j10 != 0) {
                                j11 = j10;
                                jArr[i11] = m978W(j12, 1000000L, j11, roundingMode);
                            } else {
                                jArr[i11] = C7480c.m9904d(1000000L, C7480c.m9902b(j12, j10, RoundingMode.UNNECESSARY));
                            }
                            j11 = j10;
                        } else {
                            j11 = j10;
                        }
                        i11++;
                        j10 = j11;
                    }
                }

                /* JADX INFO: renamed from: V */
                public static long m977V(long j10, long j11, long j12, RoundingMode roundingMode) {
                    if (j10 == 0 || j11 == 0) {
                        return 0L;
                    }
                    if (j12 >= j11 && j12 % j11 == 0) {
                        return C7480c.m9902b(j10, C7480c.m9902b(j12, j11, RoundingMode.UNNECESSARY), roundingMode);
                    }
                    if (j12 < j11 && j11 % j12 == 0) {
                        return C7480c.m9904d(j10, C7480c.m9902b(j11, j12, RoundingMode.UNNECESSARY));
                    }
                    if (j12 < j10 || j12 % j10 != 0) {
                        return (j12 >= j10 || j10 % j12 != 0) ? m978W(j10, j11, j12, roundingMode) : C7480c.m9904d(j11, C7480c.m9902b(j10, j12, RoundingMode.UNNECESSARY));
                    }
                    return C7480c.m9902b(j11, C7480c.m9902b(j12, j10, RoundingMode.UNNECESSARY), roundingMode);
                }

                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                /* JADX WARN: Code duplicated, block: B:54:0x00de  */
                /* JADX WARN: Code duplicated, block: B:58:0x00f0  */
                /* JADX WARN: Code duplicated, block: B:59:0x00f2  */
                /* JADX WARN: Code duplicated, block: B:63:0x00f8  */
                /* JADX WARN: Code duplicated, block: B:66:0x00fd  */
                /* JADX WARN: Code duplicated, block: B:68:0x00ff  */
                /* JADX INFO: renamed from: W */
                public static long m978W(long j10, long j11, long j12, RoundingMode roundingMode) {
                    double dRint;
                    long j13;
                    boolean z10;
                    long jM9904d = C7480c.m9904d(j10, j11);
                    if (jM9904d != Long.MAX_VALUE && jM9904d != Long.MIN_VALUE) {
                        return C7480c.m9902b(jM9904d, j12, roundingMode);
                    }
                    long jM9903c = C7480c.m9903c(Math.abs(j11), Math.abs(j12));
                    RoundingMode roundingMode2 = RoundingMode.UNNECESSARY;
                    long jM9902b = C7480c.m9902b(j11, jM9903c, roundingMode2);
                    long jM9902b2 = C7480c.m9902b(j12, jM9903c, roundingMode2);
                    long jM9903c2 = C7480c.m9903c(Math.abs(j10), Math.abs(jM9902b2));
                    long jM9902b3 = C7480c.m9902b(j10, jM9903c2, roundingMode2);
                    long jM9902b4 = C7480c.m9902b(jM9902b2, jM9903c2, roundingMode2);
                    long jM9904d2 = C7480c.m9904d(jM9902b3, jM9902b);
                    if (jM9904d2 != Long.MAX_VALUE && jM9904d2 != Long.MIN_VALUE) {
                        return C7480c.m9902b(jM9904d2, jM9902b4, roundingMode);
                    }
                    double d10 = jM9902b3 * (jM9902b / jM9902b4);
                    if (d10 > 9.223372036854776E18d) {
                        return Long.MAX_VALUE;
                    }
                    if (d10 < -9.223372036854776E18d) {
                        return Long.MIN_VALUE;
                    }
                    int i10 = C7478a.f25393a;
                    if (!C3300f.m5182i(d10)) {
                        throw new ArithmeticException("input is infinite or NaN");
                    }
                    switch (C7478a.a.f25394a[roundingMode.ordinal()]) {
                        case 1:
                            C20883a.m27446c(C7478a.m9895a(d10));
                            dRint = d10;
                            if ((-9.223372036854776E18d) - dRint < 1.0d) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (z10 && (dRint < 9.223372036854776E18d)) {
                                return (long) dRint;
                            }
                            String strValueOf = String.valueOf(roundingMode);
                            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 83);
                            sb2.append("rounded value is out of range for input ");
                            sb2.append(d10);
                            sb2.append(" and rounding mode ");
                            sb2.append(strValueOf);
                            throw new ArithmeticException(sb2.toString());
                        case 2:
                            if (d10 >= 0.0d || C7478a.m9895a(d10)) {
                                dRint = d10;
                            } else {
                                j13 = ((long) d10) - 1;
                                dRint = j13;
                            }
                            if ((-9.223372036854776E18d) - dRint < 1.0d) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (z10 && (dRint < 9.223372036854776E18d)) {
                                return (long) dRint;
                            }
                            String strValueOf2 = String.valueOf(roundingMode);
                            StringBuilder sb3 = new StringBuilder(strValueOf2.length() + 83);
                            sb3.append("rounded value is out of range for input ");
                            sb3.append(d10);
                            sb3.append(" and rounding mode ");
                            sb3.append(strValueOf2);
                            throw new ArithmeticException(sb3.toString());
                        case 3:
                            if (d10 <= 0.0d || C7478a.m9895a(d10)) {
                                dRint = d10;
                            } else {
                                j13 = ((long) d10) + 1;
                                dRint = j13;
                            }
                            if ((-9.223372036854776E18d) - dRint < 1.0d) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (z10 && (dRint < 9.223372036854776E18d)) {
                                return (long) dRint;
                            }
                            String strValueOf3 = String.valueOf(roundingMode);
                            StringBuilder sb4 = new StringBuilder(strValueOf3.length() + 83);
                            sb4.append("rounded value is out of range for input ");
                            sb4.append(d10);
                            sb4.append(" and rounding mode ");
                            sb4.append(strValueOf3);
                            throw new ArithmeticException(sb4.toString());
                        case 4:
                            dRint = d10;
                            if ((-9.223372036854776E18d) - dRint < 1.0d) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (z10 && (dRint < 9.223372036854776E18d)) {
                                return (long) dRint;
                            }
                            String strValueOf4 = String.valueOf(roundingMode);
                            StringBuilder sb5 = new StringBuilder(strValueOf4.length() + 83);
                            sb5.append("rounded value is out of range for input ");
                            sb5.append(d10);
                            sb5.append(" and rounding mode ");
                            sb5.append(strValueOf4);
                            throw new ArithmeticException(sb5.toString());
                        case 5:
                            if (C7478a.m9895a(d10)) {
                                dRint = d10;
                            } else {
                                dRint = ((long) d10) + ((long) (d10 > 0.0d ? 1 : -1));
                            }
                            if ((-9.223372036854776E18d) - dRint < 1.0d) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (z10 && (dRint < 9.223372036854776E18d)) {
                                return (long) dRint;
                            }
                            String strValueOf5 = String.valueOf(roundingMode);
                            StringBuilder sb6 = new StringBuilder(strValueOf5.length() + 83);
                            sb6.append("rounded value is out of range for input ");
                            sb6.append(d10);
                            sb6.append(" and rounding mode ");
                            sb6.append(strValueOf5);
                            throw new ArithmeticException(sb6.toString());
                        case 6:
                            dRint = Math.rint(d10);
                            if ((-9.223372036854776E18d) - dRint < 1.0d) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (z10 && (dRint < 9.223372036854776E18d)) {
                                return (long) dRint;
                            }
                            String strValueOf6 = String.valueOf(roundingMode);
                            StringBuilder sb7 = new StringBuilder(strValueOf6.length() + 83);
                            sb7.append("rounded value is out of range for input ");
                            sb7.append(d10);
                            sb7.append(" and rounding mode ");
                            sb7.append(strValueOf6);
                            throw new ArithmeticException(sb7.toString());
                        case 7:
                            dRint = Math.rint(d10);
                            if (Math.abs(d10 - dRint) == 0.5d) {
                                dRint = Math.copySign(0.5d, d10) + d10;
                            }
                            if ((-9.223372036854776E18d) - dRint < 1.0d) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (z10 && (dRint < 9.223372036854776E18d)) {
                                return (long) dRint;
                            }
                            String strValueOf7 = String.valueOf(roundingMode);
                            StringBuilder sb8 = new StringBuilder(strValueOf7.length() + 83);
                            sb8.append("rounded value is out of range for input ");
                            sb8.append(d10);
                            sb8.append(" and rounding mode ");
                            sb8.append(strValueOf7);
                            throw new ArithmeticException(sb8.toString());
                        case 8:
                            dRint = Math.rint(d10);
                            if (Math.abs(d10 - dRint) == 0.5d) {
                                dRint = d10;
                            }
                            if ((-9.223372036854776E18d) - dRint < 1.0d) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (z10 && (dRint < 9.223372036854776E18d)) {
                                return (long) dRint;
                            }
                            String strValueOf8 = String.valueOf(roundingMode);
                            StringBuilder sb9 = new StringBuilder(strValueOf8.length() + 83);
                            sb9.append("rounded value is out of range for input ");
                            sb9.append(d10);
                            sb9.append(" and rounding mode ");
                            sb9.append(strValueOf8);
                            throw new ArithmeticException(sb9.toString());
                        default:
                            throw new AssertionError();
                    }
                }

                /* JADX INFO: renamed from: X */
                public static boolean m979X(InterfaceC25705F interfaceC25705F, boolean z10) {
                    return interfaceC25705F == null || !interfaceC25705F.getPlayWhenReady() || interfaceC25705F.getPlaybackState() == 1 || interfaceC25705F.getPlaybackState() == 4 || !(!z10 || interfaceC25705F.getPlaybackSuppressionReason() == 0 || interfaceC25705F.getPlaybackSuppressionReason() == 4);
                }

                /* JADX INFO: renamed from: Y */
                public static String[] m980Y(String str) {
                    return str.split(",", -1);
                }

                /* JADX INFO: renamed from: Z */
                public static String[] m981Z(String str) {
                    return TextUtils.isEmpty(str) ? new String[0] : str.trim().split("(\\s*,\\s*)", -1);
                }

                /* JADX INFO: renamed from: a */
                public static long m982a(long j10, long j11) {
                    long j12 = j10 + j11;
                    long j13 = (((j11 ^ j10) > 0L ? 1 : ((j11 ^ j10) == 0L ? 0 : -1)) < 0) | ((j10 ^ j12) >= 0) ? j12 : ((j12 >>> 63) ^ 1) + Long.MAX_VALUE;
                    if ((j13 != Long.MIN_VALUE || j12 == Long.MIN_VALUE) && (j13 != Long.MAX_VALUE || j12 == Long.MAX_VALUE)) {
                        return j13;
                    }
                    return Long.MAX_VALUE;
                }

                /* JADX INFO: renamed from: a0 */
                public static String m983a0(byte[] bArr) {
                    return bArr != null ? Base64.encodeToString(bArr, 2) : "null";
                }

                /* JADX INFO: renamed from: b */
                public static int m984b(long[] jArr, long j10, boolean z10) {
                    int i10;
                    int iBinarySearch = Arrays.binarySearch(jArr, j10);
                    if (iBinarySearch < 0) {
                        return ~iBinarySearch;
                    }
                    while (true) {
                        i10 = iBinarySearch + 1;
                        if (i10 >= jArr.length || jArr[i10] != j10) {
                            break;
                        }
                        iBinarySearch = i10;
                    }
                    return z10 ? iBinarySearch : i10;
                }

                /* JADX INFO: renamed from: b0 */
                public static String m985b0(int i10) {
                    return new String(new byte[]{(byte) (i10 >> 24), (byte) (i10 >> 16), (byte) (i10 >> 8), (byte) i10}, StandardCharsets.US_ASCII);
                }

                /* JADX INFO: renamed from: c */
                public static int m986c(C0551y c0551y, long j10) {
                    int i10 = c0551y.f1827a - 1;
                    int i11 = 0;
                    while (i11 <= i10) {
                        int i12 = (i11 + i10) >>> 1;
                        if (c0551y.m1066c(i12) < j10) {
                            i11 = i12 + 1;
                        } else {
                            i10 = i12 - 1;
                        }
                    }
                    int i13 = i10 + 1;
                    if (i13 < c0551y.f1827a && c0551y.m1066c(i13) == j10) {
                        return i13;
                    }
                    if (i10 == -1) {
                        return 0;
                    }
                    return i10;
                }

                /* JADX INFO: renamed from: c0 */
                public static String m987c0(byte[] bArr) {
                    AbstractC7217a.a aVar;
                    boolean z10;
                    AbstractC7217a.b bVar = AbstractC7217a.f24546a;
                    AbstractC7217a abstractC7217aMo9698c = bVar.f24557d;
                    if (abstractC7217aMo9698c == null) {
                        AbstractC7217a.a aVar2 = bVar.f24555b;
                        char[] cArr = aVar2.f24548b;
                        int length = cArr.length;
                        int i10 = 0;
                        while (true) {
                            if (i10 >= length) {
                                aVar = aVar2;
                                break;
                            }
                            if (C1443i.m2490j(cArr[i10])) {
                                int length2 = cArr.length;
                                int i11 = 0;
                                while (true) {
                                    if (i11 >= length2) {
                                        z10 = false;
                                        break;
                                    }
                                    char c10 = cArr[i11];
                                    if (c10 >= 'a' && c10 <= 'z') {
                                        z10 = true;
                                        break;
                                    }
                                    i11++;
                                }
                                C1255m.m2210x("Cannot call lowerCase() on a mixed-case alphabet", !z10);
                                char[] cArr2 = new char[cArr.length];
                                for (int i12 = 0; i12 < cArr.length; i12++) {
                                    char c11 = cArr[i12];
                                    if (C1443i.m2490j(c11)) {
                                        c11 = (char) (c11 ^ ' ');
                                    }
                                    cArr2[i12] = c11;
                                }
                                aVar = new AbstractC7217a.a(String.valueOf(aVar2.f24547a).concat(".lowerCase()"), cArr2);
                                break;
                            }
                            i10++;
                        }
                        abstractC7217aMo9698c = aVar == aVar2 ? bVar : bVar.mo9698c(aVar, bVar.f24556c);
                        bVar.f24557d = abstractC7217aMo9698c;
                    }
                    int length3 = bArr.length;
                    C1255m.m2209w(0, length3, bArr.length);
                    AbstractC7217a.a aVar3 = ((AbstractC7217a.d) abstractC7217aMo9698c).f24555b;
                    int i13 = aVar3.f24551e;
                    RoundingMode roundingMode = RoundingMode.CEILING;
                    StringBuilder sb2 = new StringBuilder(C7479b.m9899b(length3, aVar3.f24552f) * i13);
                    try {
                        abstractC7217aMo9698c.mo9697a(sb2, bArr, length3);
                        return sb2.toString();
                    } catch (IOException e10) {
                        throw new AssertionError(e10);
                    }
                }

                /* JADX INFO: renamed from: d */
                public static int m988d(AbstractC6765E abstractC6765E, Long l, boolean z10) {
                    int i10;
                    int iBinarySearch = Collections.binarySearch(abstractC6765E, l);
                    if (iBinarySearch < 0) {
                        i10 = -(iBinarySearch + 2);
                    } else {
                        while (true) {
                            int i11 = iBinarySearch - 1;
                            if (i11 < 0 || ((Comparable) abstractC6765E.get(i11)).compareTo(l) != 0) {
                                break;
                            }
                            iBinarySearch = i11;
                        }
                        i10 = iBinarySearch;
                    }
                    return z10 ? Math.max(0, i10) : i10;
                }

                /* JADX INFO: renamed from: d0 */
                public static C8302v m989d0(final InterfaceFutureC8297q interfaceFutureC8297q, final InterfaceC8287g interfaceC8287g) {
                    final C8302v c8302v = new C8302v();
                    RunnableC0509X runnableC0509X = new RunnableC0509X(c8302v, 0, interfaceFutureC8297q);
                    EnumC8288h enumC8288h = EnumC8288h.INSTANCE;
                    c8302v.mo8594o(runnableC0509X, enumC8288h);
                    interfaceFutureC8297q.mo8594o(new Runnable() { // from class: C3.Y
                        @Override // java.lang.Runnable
                        public final void run() {
                            InterfaceFutureC8297q interfaceFutureC8297q2 = interfaceFutureC8297q;
                            C8302v c8302v2 = c8302v;
                            try {
                                try {
                                    c8302v2.m10835n(interfaceC8287g.apply(C8293m.m10848i1(interfaceFutureC8297q2)));
                                } catch (Throwable th2) {
                                    c8302v2.m10834m(th2);
                                }
                            } catch (Error | RuntimeException e10) {
                                c8302v2.m10834m(e10);
                            } catch (CancellationException unused) {
                                c8302v2.cancel(false);
                            } catch (ExecutionException e11) {
                                e = e11;
                                Throwable cause = e.getCause();
                                if (cause != null) {
                                    e = cause;
                                }
                                c8302v2.m10834m(e);
                            }
                        }
                    }, enumC8288h);
                    return c8302v;
                }

                /* JADX INFO: renamed from: e */
                public static int m990e(int[] iArr, int i10, boolean z10, boolean z11) {
                    int i11;
                    int i12;
                    int iBinarySearch = Arrays.binarySearch(iArr, i10);
                    if (iBinarySearch < 0) {
                        i12 = -(iBinarySearch + 2);
                    } else {
                        while (true) {
                            i11 = iBinarySearch - 1;
                            if (i11 < 0 || iArr[i11] != i10) {
                                break;
                            }
                            iBinarySearch = i11;
                        }
                        i12 = z10 ? iBinarySearch : i11;
                    }
                    return z11 ? Math.max(0, i12) : i12;
                }

                /* JADX INFO: renamed from: e0 */
                public static long m991e0(long j10) {
                    return (j10 == C16311C.TIME_UNSET || j10 == Long.MIN_VALUE) ? j10 : j10 / 1000;
                }

                /* JADX INFO: renamed from: f */
                public static int m992f(long[] jArr, long j10, boolean z10) {
                    int i10;
                    int iBinarySearch = Arrays.binarySearch(jArr, j10);
                    if (iBinarySearch < 0) {
                        i10 = -(iBinarySearch + 2);
                    } else {
                        while (true) {
                            int i11 = iBinarySearch - 1;
                            if (i11 < 0 || jArr[i11] != j10) {
                                break;
                            }
                            iBinarySearch = i11;
                        }
                        i10 = iBinarySearch;
                    }
                    return z10 ? Math.max(0, i10) : i10;
                }

                /* JADX INFO: renamed from: g */
                public static int m993g(int i10, int i11) {
                    return ((i10 + i11) - 1) / i11;
                }

                /* JADX INFO: renamed from: h */
                public static void m994h(Closeable closeable) {
                    if (closeable != null) {
                        try {
                            closeable.close();
                        } catch (IOException unused) {
                        }
                    }
                }

                /* JADX INFO: renamed from: i */
                public static float m995i(float f10, float f11, float f12) {
                    return Math.max(f11, Math.min(f10, f12));
                }

                /* JADX INFO: renamed from: j */
                public static int m996j(int i10, int i11, int i12) {
                    return Math.max(i11, Math.min(i10, i12));
                }

                /* JADX INFO: renamed from: k */
                public static long m997k(long j10, long j11, long j12) {
                    return Math.max(j11, Math.min(j10, j12));
                }

                /* JADX INFO: renamed from: l */
                public static <T> boolean m998l(SparseArray<T> sparseArray, int i10) {
                    return sparseArray.indexOfKey(i10) >= 0;
                }

                /* JADX INFO: renamed from: m */
                public static boolean m999m(Object[] objArr, Object obj) {
                    for (Object obj2 : objArr) {
                        if (Objects.equals(obj2, obj)) {
                            return true;
                        }
                    }
                    return false;
                }

                /* JADX INFO: renamed from: n */
                public static Bundle m1000n(Bundle bundle) {
                    if (bundle == null) {
                        return null;
                    }
                    ClassLoader classLoader = C0519d0.class.getClassLoader();
                    classLoader.getClass();
                    bundle.setClassLoader(classLoader);
                    try {
                        bundle.isEmpty();
                        return bundle;
                    } catch (RuntimeException e10) {
                        C0550x.m1060e("Ignoring invalid bundle", e10);
                        return null;
                    }
                }

                /* JADX INFO: renamed from: o */
                public static int m1001o(byte[] bArr, int i10, int i11, int i12) {
                    while (i10 < i11) {
                        i12 = f1726n[((i12 >>> 24) ^ (bArr[i10] & 255)) & 255] ^ (i12 << 8);
                        i10++;
                    }
                    return i12;
                }

                /* JADX INFO: renamed from: p */
                public static Handler m1002p(C7642i.e eVar) {
                    Looper looperMyLooper = Looper.myLooper();
                    looperMyLooper.getClass();
                    return new Handler(looperMyLooper, eVar);
                }

                /* JADX INFO: renamed from: q */
                public static int m1003q(int i10) {
                    switch (i10) {
                        case 2:
                        case 3:
                            return 3;
                        case 4:
                        case 5:
                        case 6:
                            return 21;
                        case 7:
                        case 8:
                            return 23;
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 15:
                        case 16:
                        case 17:
                        case 18:
                            return 28;
                        case 13:
                        case 19:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        default:
                            return Log.LOG_LEVEL_OFF;
                        case 14:
                            return 25;
                        case 20:
                            return 30;
                        case 21:
                        case 22:
                            return 31;
                        case 30:
                        case 31:
                            return 34;
                    }
                }

                @SuppressLint({"InlinedApi"})
                /* JADX INFO: renamed from: r */
                public static int m1004r(int i10) {
                    if (i10 == 10) {
                        return Build.VERSION.SDK_INT >= 32 ? 737532 : 6396;
                    }
                    if (i10 == 16) {
                        return Build.VERSION.SDK_INT >= 32 ? 205215996 : 0;
                    }
                    if (i10 == 24) {
                        return Build.VERSION.SDK_INT >= 32 ? 67108860 : 0;
                    }
                    switch (i10) {
                        case 1:
                            return 4;
                        case 2:
                            return 12;
                        case 3:
                            return 28;
                        case 4:
                            return C13449BR.isActivated;
                        case 5:
                            return C13449BR.isEnabled;
                        case 6:
                            return C13449BR.isSelectAllChecked;
                        case 7:
                            return 1276;
                        case 8:
                            return 6396;
                        default:
                            switch (i10) {
                                case 12:
                                    return 743676;
                                case 13:
                                    return Build.VERSION.SDK_INT >= 32 ? 30136348 : 0;
                                case 14:
                                    return Build.VERSION.SDK_INT >= 32 ? 202070268 : 0;
                                default:
                                    return 0;
                            }
                    }
                }

                /* JADX INFO: renamed from: s */
                public static int m1005s(int i10) {
                    if (i10 != 2) {
                        if (i10 == 3) {
                            return 1;
                        }
                        if (i10 != 4) {
                            if (i10 != 21) {
                                if (i10 != 22) {
                                    if (i10 != 268435456) {
                                        if (i10 != 1342177280) {
                                            if (i10 != 1610612736) {
                                                if (i10 == 1879048192) {
                                                    return 8;
                                                }
                                                throw new IllegalArgumentException();
                                            }
                                        }
                                    }
                                }
                            }
                            return 3;
                        }
                        return 4;
                    }
                    return 2;
                }

                /* JADX INFO: renamed from: t */
                public static int m1006t(int i10, String str) {
                    int i11 = 0;
                    for (String str2 : m981Z(str)) {
                        if (i10 == C25700A.m32063h(C25700A.m32059d(str2))) {
                            i11++;
                        }
                    }
                    return i11;
                }

                /* JADX INFO: renamed from: u */
                public static String m1007u(String str, int i10) {
                    String[] strArrM981Z = m981Z(str);
                    if (strArrM981Z.length == 0) {
                        return null;
                    }
                    StringBuilder sb2 = new StringBuilder();
                    for (String str2 : strArrM981Z) {
                        if (i10 == C25700A.m32063h(C25700A.m32059d(str2))) {
                            if (sb2.length() > 0) {
                                sb2.append(",");
                            }
                            sb2.append(str2);
                        }
                    }
                    if (sb2.length() > 0) {
                        return sb2.toString();
                    }
                    return null;
                }

                /* JADX INFO: renamed from: v */
                public static Point m1008v(Context context) {
                    DisplayManager displayManager = (DisplayManager) context.getSystemService(Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION);
                    String str = null;
                    Display display = displayManager != null ? displayManager.getDisplay(0) : null;
                    if (display == null) {
                        WindowManager windowManager = (WindowManager) context.getSystemService("window");
                        windowManager.getClass();
                        display = windowManager.getDefaultDisplay();
                    }
                    if (display.getDisplayId() == 0 && m967L(context)) {
                        try {
                            Class<?> cls = Class.forName("android.os.SystemProperties");
                            str = (String) cls.getMethod("get", String.class).invoke(cls, "vendor.display-size");
                        } catch (Exception e10) {
                            C0550x.m1060e("Failed to read system property vendor.display-size", e10);
                        }
                        if (!TextUtils.isEmpty(str)) {
                            try {
                                String[] strArrSplit = str.trim().split("x", -1);
                                if (strArrSplit.length == 2) {
                                    int i10 = Integer.parseInt(strArrSplit[0]);
                                    int i11 = Integer.parseInt(strArrSplit[1]);
                                    if (i10 > 0 && i11 > 0) {
                                        return new Point(i10, i11);
                                    }
                                }
                            } catch (NumberFormatException unused) {
                            }
                            C0550x.m1059d("Invalid display size: " + str);
                        }
                        if ("Sony".equals(Build.MANUFACTURER) && Build.MODEL.startsWith("BRAVIA") && context.getPackageManager().hasSystemFeature("com.sony.dtv.hardware.panel.qfhd")) {
                            return new Point(3840, 2160);
                        }
                    }
                    Point point = new Point();
                    Display.Mode mode = display.getMode();
                    point.x = mode.getPhysicalWidth();
                    point.y = mode.getPhysicalHeight();
                    return point;
                }

                /* JADX INFO: renamed from: w */
                public static int m1009w(int i10) {
                    if (i10 == 2 || i10 == 4) {
                        return 6005;
                    }
                    if (i10 == 10) {
                        return 6004;
                    }
                    if (i10 == 7) {
                        return 6005;
                    }
                    if (i10 == 8) {
                        return 6003;
                    }
                    switch (i10) {
                        case 15:
                            return 6003;
                        case 16:
                        case 18:
                            return 6005;
                        case 17:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                            return 6004;
                        default:
                            switch (i10) {
                                case 24:
                                case 25:
                                case 26:
                                case 27:
                                case 28:
                                    return 6002;
                                default:
                                    return 6006;
                            }
                    }
                }

                /* JADX INFO: renamed from: x */
                public static int m1010x(String str) {
                    String[] strArrSplit;
                    int length;
                    int i10 = 0;
                    if (str == null || (length = (strArrSplit = str.split("_", -1)).length) < 2) {
                        return 0;
                    }
                    String str2 = strArrSplit[length - 1];
                    boolean z10 = length >= 3 && "neg".equals(strArrSplit[length - 2]);
                    try {
                        str2.getClass();
                        i10 = Integer.parseInt(str2);
                        if (z10) {
                            return -i10;
                        }
                    } catch (NumberFormatException unused) {
                    }
                    return i10;
                }

                /* JADX INFO: renamed from: y */
                public static long m1011y(long j10, float f10) {
                    return f10 == 1.0f ? j10 : Math.round(j10 * ((double) f10));
                }

                /* JADX INFO: renamed from: z */
                public static long m1012z(long j10) {
                    return j10 == C16311C.TIME_UNSET ? System.currentTimeMillis() : SystemClock.elapsedRealtime() + j10;
                }
            }
