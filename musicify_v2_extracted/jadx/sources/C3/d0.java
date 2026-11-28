package C3;

import J3.C1358q;
import X3.C2715i;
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
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.model.PlaybackSource;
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

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Deprecated
    public static final int f1720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    public static final String f1721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    public static final String f1722c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Deprecated
    public static final String f1723d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f1724e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[] f1725f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final long[] f1726g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Pattern f1727h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Pattern f1728i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Pattern f1729j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static HashMap<String, String> f1730k;
    public static final String[] l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String[] f1731m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int[] f1732n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int[] f1733o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int[] f1734p;

    static {
        int i10 = Build.VERSION.SDK_INT;
        f1720a = i10;
        String str = Build.DEVICE;
        f1721b = str;
        String str2 = Build.MANUFACTURER;
        f1722c = str2;
        String str3 = Build.MODEL;
        f1723d = str3;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(", ");
        sb2.append(str3);
        sb2.append(", ");
        sb2.append(str2);
        f1724e = c0.a(i10, ", ", sb2);
        f1725f = new byte[0];
        f1726g = new long[0];
        f1727h = Pattern.compile("(\\d\\d\\d\\d)\\-(\\d\\d)\\-(\\d\\d)[Tt ](\\d\\d):(\\d\\d):(\\d\\d)([\\.,](\\d+))?([Zz]|((\\+|\\-)(\\d?\\d):?(\\d\\d)?))?");
        Pattern.compile("^(-)?P(([0-9]*)Y)?(([0-9]*)M)?(([0-9]*)D)?(T(([0-9]*)H)?(([0-9]*)M)?(([0-9.]*)S)?)?$");
        f1728i = Pattern.compile("%([A-Fa-f0-9]{2})");
        f1729j = Pattern.compile("(?:.*\\.)?isml?(?:/(manifest(.*))?)?", 2);
        l = new String[]{"alb", "sq", "arm", "hy", "baq", "eu", "bur", "my", "tib", "bo", "chi", "zh", "cze", "cs", "dut", "nl", "ger", "de", "gre", "el", "fre", "fr", "geo", "ka", "ice", "is", "mac", "mk", "mao", "mi", "may", "ms", "per", "fa", "rum", "ro", "scc", "hbs-srp", "slo", "sk", "wel", "cy", "id", "ms-ind", "iw", "he", "heb", "he", "ji", "yi", "arb", "ar-arb", "in", "ms-ind", "ind", "ms-ind", "nb", "no-nob", "nob", "no-nob", "nn", "no-nno", "nno", "no-nno", "tw", "ak-twi", "twi", "ak-twi", "bs", "hbs-bos", "bos", "hbs-bos", "hr", "hbs-hrv", "hrv", "hbs-hrv", "sr", "hbs-srp", "srp", "hbs-srp", "cmn", "zh-cmn", "hak", "zh-hak", "nan", "zh-nan", "hsn", "zh-hsn"};
        f1731m = new String[]{"i-lux", "lb", "i-hak", "zh-hak", "i-navajo", "nv", "no-bok", "no-nob", "no-nyn", "no-nno", "zh-guoyu", "zh-cmn", "zh-hakka", "zh-hak", "zh-min-nan", "zh-nan", "zh-xiang", "zh-hsn"};
        f1732n = new int[]{0, 79764919, 159529838, 222504665, 319059676, 398814059, 445009330, 507990021, 638119352, 583659535, 797628118, 726387553, 890018660, 835552979, 1015980042, 944750013, 1276238704, 1221641927, 1167319070, 1095957929, 1595256236, 1540665371, 1452775106, 1381403509, 1780037320, 1859660671, 1671105958, 1733955601, 2031960084, 2111593891, 1889500026, 1952343757, -1742489888, -1662866601, -1851683442, -1788833735, -1960329156, -1880695413, -2103051438, -2040207643, -1104454824, -1159051537, -1213636554, -1284997759, -1389417084, -1444007885, -1532160278, -1603531939, -734892656, -789352409, -575645954, -646886583, -952755380, -1007220997, -827056094, -898286187, -231047128, -151282273, -71779514, -8804623, -515967244, -436212925, -390279782, -327299027, 881225847, 809987520, 1023691545, 969234094, 662832811, 591600412, 771767749, 717299826, 311336399, 374308984, 453813921, 533576470, 25881363, 88864420, 134795389, 214552010, 2023205639, 2086057648, 1897238633, 1976864222, 1804852699, 1867694188, 1645340341, 1724971778, 1587496639, 1516133128, 1461550545, 1406951526, 1302016099, 1230646740, 1142491917, 1087903418, -1398421865, -1469785312, -1524105735, -1578704818, -1079922613, -1151291908, -1239184603, -1293773166, -1968362705, -1905510760, -2094067647, -2014441994, -1716953613, -1654112188, -1876203875, -1796572374, -525066777, -462094256, -382327159, -302564546, -206542021, -143559028, -97365931, -17609246, -960696225, -1031934488, -817968335, -872425850, -709327229, -780559564, -600130067, -654598054, 1762451694, 1842216281, 1619975040, 1682949687, 2047383090, 2127137669, 1938468188, 2001449195, 1325665622, 1271206113, 1183200824, 1111960463, 1543535498, 1489069629, 1434599652, 1363369299, 622672798, 568075817, 748617968, 677256519, 907627842, 853037301, 1067152940, 995781531, 51762726, 131386257, 177728840, 240578815, 269590778, 349224269, 429104020, 491947555, -248556018, -168932423, -122852000, -60002089, -500490030, -420856475, -341238852, -278395381, -685261898, -739858943, -559578920, -630940305, -1004286614, -1058877219, -845023740, -916395085, -1119974018, -1174433591, -1262701040, -1333941337, -1371866206, -1426332139, -1481064244, -1552294533, -1690935098, -1611170447, -1833673816, -1770699233, -2009983462, -1930228819, -2119160460, -2056179517, 1569362073, 1498123566, 1409854455, 1355396672, 1317987909, 1246755826, 1192025387, 1137557660, 2072149281, 2135122070, 1912620623, 1992383480, 1753615357, 1816598090, 1627664531, 1707420964, 295390185, 358241886, 404320391, 483945776, 43990325, 106832002, 186451547, 266083308, 932423249, 861060070, 1041341759, 986742920, 613929101, 542559546, 756411363, 701822548, -978770311, -1050133554, -869589737, -924188512, -693284699, -764654318, -550540341, -605129092, -475935807, -413084042, -366743377, -287118056, -257573603, -194731862, -114850189, -35218492, -1984365303, -1921392450, -2143631769, -2063868976, -1698919467, -1635936670, -1824608069, -1744851700, -1347415887, -1418654458, -1506661409, -1561119128, -1129027987, -1200260134, -1254728445, -1309196108};
        f1733o = new int[]{0, 4129, 8258, 12387, 16516, 20645, 24774, 28903, 33032, 37161, 41290, 45419, 49548, 53677, 57806, 61935};
        f1734p = new int[]{0, 7, 14, 9, 28, 27, 18, 21, 56, 63, 54, 49, 36, 35, 42, 45, 112, BR.duration, 126, 121, 108, 107, 98, 101, 72, 79, 70, 65, 84, 83, 90, 93, 224, BR.isInUberHeader, BR.isLyricRtl, BR.isItemSelected, BR.isSelectAllChecked, BR.isSeeAllVisible, BR.isPiP, BR.isPlaylist, BR.isDigitalMaster, BR.isExplicit, BR.isDescriptionEnabled, BR.isCloudIdUniversal, BR.includedLayoutMargins, BR.inLibrary, BR.isActionDisabled, BR.isAddMusicMode, 144, BR.fullName, BR.hasPrevious, BR.gradientColorOverride, 140, BR.extendGradientColor, 130, BR.errorMode, BR.hideDescription, BR.hideSeparatorItemAtPosition, BR.heroOverlayTitle, BR.height, BR.horizontalMargin, BR.hometown, BR.imageAspectRatio, 189, BR.invitee_first_name, 192, BR.inviter_email_id, BR.isAvailable, 219, BR.isEnabled, BR.isDarkBackground, BR.isCollaborative, 255, BR.isProfileEditMode, BR.isPageHeader, BR.isPointerOnTop, BR.isFollowButtonInactive, BR.isGreyedOut, BR.isLoading, BR.isLast, BR.horizontalPaddingOverride, BR.hideTitle, BR.iconDrawable, BR.imageUrl, BR.hideEndMargin, 172, BR.heroOverlayDesc, BR.heroArtwork, 143, BR.explanation, 129, 134, BR.forceLyricsButtonEnabled, BR.foregroundDrawable, BR.hasOwnerRequestedToFollow, BR.hasArtistLink, 39, 32, 41, 46, 59, 60, 53, 50, 31, 24, 17, 22, 3, 4, 13, 10, 87, 80, 89, 94, 75, 76, 69, 66, 111, 104, 97, 102, 115, BR.displayTextTitle, 125, 122, BR.explicit, 142, 135, 128, BR.frequencyTxt, BR.footnote, BR.hasCollab, BR.hasNext, BR.highlightScale, BR.horizontalPadding, BR.imageUrls, BR.icon, BR.hideSchedule, BR.hideEllipse, BR.heroBGColor, BR.heroImageUrl, BR.isPronunciationRtl, BR.isShowOffYourPlaylistMode, BR.isPreviewPlaying, 240, BR.isGroup, BR.isFloatingSearchBarHidden, BR.isLaunchAsLibraryItem, BR.isLive, BR.imageWidth, BR.initials, 207, 200, BR.isExpanded, BR.isDownloading, BR.isDarkArtwork, BR.isDarkBG, 105, 110, 103, 96, BR.downloaded, 114, BR.elapsedTimeFormatted, 124, 81, 86, 95, 88, 77, 74, 67, 68, 25, 30, 23, 16, 5, 2, 11, 12, 33, 38, 47, 40, 61, 58, 51, 52, 78, 73, 64, 71, 82, 85, 92, 91, BR.drawableResId, 113, 120, 127, 106, 109, 100, 99, 62, 57, 48, 55, 34, 37, 44, 43, 6, 1, 8, 15, 26, 29, 20, 19, BR.hideSeparator, BR.hideDivider, BR.hasVariation, BR.hiddenOnSocialProfile, BR.highlighted, BR.horizontalMarginOverride, 188, BR.imageHeight, BR.friendsSetting, BR.footerAction, BR.genre, BR.hasProfile, 138, 141, 132, 131, BR.isExplanationVisible, BR.isDividerVisible, BR.isButtonEnabled, BR.isDescriptionVisible, BR.impressionIds, BR.indicatorColor, BR.isActivated, BR.isActionModeActive, BR.isHidden, BR.isFirst, BR.isInitialized, BR.isMadeForYou, BR.isSeeAllInvisible, BR.isSelected, BR.isPlaying, BR.isPlayerVisible};
    }

    public static int A(int i10, ByteOrder byteOrder) {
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

    public static long B(long j10, float f10) {
        return f10 == 1.0f ? j10 : Math.round(j10 / ((double) f10));
    }

    public static ArrayList C(int i10) {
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
        if ((i10 & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
            arrayList.add("enhanced-intelligibility");
        }
        if ((i10 & 4096) != 0) {
            arrayList.add("transcribes-dialog");
        }
        if ((i10 & com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) != 0) {
            arrayList.add("easy-read");
        }
        if ((i10 & com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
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

    public static String D(int i10) {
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
                return i10 >= 10000 ? C1358q.d(i10, "custom (", ")") : "?";
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002a  */
    /* JADX WARN: Code duplicated, block: B:20:0x002e A[RETURN] */
    public static boolean E(p509z3.F f10) {
        boolean z10 = false;
        if (f10 == null) {
            return false;
        }
        int playbackState = f10.getPlaybackState();
        if (playbackState != 1 || !f10.h(2)) {
            if (playbackState == 4 && f10.h(4)) {
                f10.seekToDefaultPosition();
            }
            if (f10.h(1)) {
                return z10;
            }
            f10.play();
            return true;
        }
        f10.prepare();
        z10 = true;
        if (f10.h(1)) {
            return z10;
        }
        f10.play();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:76:0x00e1 A[RETURN] */
    public static int F(Uri uri, String str) {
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
        if (scheme == null || (!Fi.i.f("rtsp", scheme) && !Fi.i.f("rtspt", scheme))) {
            String lastPathSegment = uri.getLastPathSegment();
            if (lastPathSegment != null) {
                int iLastIndexOf = lastPathSegment.lastIndexOf(46);
                if (iLastIndexOf >= 0) {
                    String strL = Fi.i.l(lastPathSegment.substring(iLastIndexOf + 1));
                    strL.getClass();
                    switch (strL.hashCode()) {
                        case 104579:
                            if (strL.equals("ism")) {
                            }
                            break;
                        case 108321:
                            if (strL.equals("mpd")) {
                            }
                            break;
                        case 3242057:
                            if (strL.equals("isml")) {
                            }
                            break;
                        case 3299913:
                            if (strL.equals("m3u8")) {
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
                    throw new UnsupportedOperationException("Method not decompiled: C3.d0.F(android.net.Uri, java.lang.String):int");
                }

                public static boolean G(K k10, K k11, Inflater inflater) {
                    if (k10.a() == 0) {
                        return false;
                    }
                    if (k11.f1638a.length < k10.a()) {
                        k11.c(k10.a() * 2);
                    }
                    if (inflater == null) {
                        inflater = new Inflater();
                    }
                    inflater.setInput(k10.f1638a, k10.f1639b, k10.a());
                    int iInflate = 0;
                    while (true) {
                        try {
                            byte[] bArr = k11.f1638a;
                            iInflate += inflater.inflate(bArr, iInflate, bArr.length - iInflate);
                            if (inflater.finished()) {
                                k11.M(iInflate);
                                inflater.reset();
                                return true;
                            }
                            if (!inflater.needsDictionary() && !inflater.needsInput()) {
                                byte[] bArr2 = k11.f1638a;
                                if (iInflate == bArr2.length) {
                                    k11.c(bArr2.length * 2);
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

                public static boolean H(int i10) {
                    return i10 == 21 || i10 == 1342177280 || i10 == 22 || i10 == 1610612736 || i10 == 4 || i10 == 1879048192;
                }

                public static boolean I(int i10) {
                    return i10 == 3 || i10 == 2 || i10 == 268435456 || i10 == 21 || i10 == 1342177280 || i10 == 22 || i10 == 1610612736 || i10 == 4 || i10 == 1879048192;
                }

                public static boolean J(Context context) {
                    int i10 = Build.VERSION.SDK_INT;
                    if (context.getApplicationInfo().targetSdkVersion < 29) {
                        return true;
                    }
                    if (i10 == 30) {
                        String str = Build.MODEL;
                        if (Fi.i.f(str, "moto g(20)") || Fi.i.f(str, "rmx3231")) {
                            return true;
                        }
                    }
                    return i10 == 34 && Fi.i.f(Build.MODEL, "sm-x200");
                }

                public static boolean K(int i10) {
                    return i10 == 10 || i10 == 13;
                }

                public static boolean L(Context context) {
                    UiModeManager uiModeManager = (UiModeManager) context.getApplicationContext().getSystemService("uimode");
                    return uiModeManager != null && uiModeManager.getCurrentModeType() == 4;
                }

                public static void M(int i10, int i11, int i12, ArrayList arrayList) {
                    ArrayDeque arrayDeque = new ArrayDeque();
                    for (int i13 = (i11 - i10) - 1; i13 >= 0; i13--) {
                        arrayDeque.addFirst(arrayList.remove(i10 + i13));
                    }
                    arrayList.addAll(Math.min(i12, arrayList.size()), arrayDeque);
                }

                public static long N(long j10) {
                    return (j10 == com.google.android.exoplayer2.C.TIME_UNSET || j10 == Long.MIN_VALUE) ? j10 : j10 * 1000;
                }

                public static String O(String str) {
                    if (str == null) {
                        return null;
                    }
                    String strReplace = str.replace('_', '-');
                    if (!strReplace.isEmpty() && !strReplace.equals(com.google.android.exoplayer2.C.LANGUAGE_UNDETERMINED)) {
                        str = strReplace;
                    }
                    String strL = Fi.i.l(str);
                    int i10 = 0;
                    String str2 = strL.split("-", 2)[0];
                    if (f1730k == null) {
                        String[] iSOLanguages = Locale.getISOLanguages();
                        int length = iSOLanguages.length;
                        String[] strArr = l;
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
                        f1730k = map;
                    }
                    String str4 = f1730k.get(str2);
                    if (str4 != null) {
                        StringBuilder sbC = G3.f.c(str4);
                        sbC.append(strL.substring(str2.length()));
                        strL = sbC.toString();
                        str2 = str4;
                    }
                    if (!"no".equals(str2) && !"i".equals(str2) && !"zh".equals(str2)) {
                        return strL;
                    }
                    while (true) {
                        String[] strArr2 = f1731m;
                        if (i10 >= strArr2.length) {
                            return strL;
                        }
                        if (strL.startsWith(strArr2[i10])) {
                            return strArr2[i10 + 1] + strL.substring(strArr2[i10].length());
                        }
                        i10 += 2;
                    }
                }

                public static <T> T[] P(T[] tArr, int i10) {
                    F3.m.n(i10 <= tArr.length);
                    return (T[]) Arrays.copyOf(tArr, i10);
                }

                public static long Q(String str) throws p509z3.B {
                    Matcher matcher = f1727h.matcher(str);
                    if (!matcher.matches()) {
                        throw p509z3.B.a(null, "Invalid date/time format: " + str);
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

                public static int R(long j10, long j11) {
                    long jD = Wf.c.d(j10, 100L);
                    return Yf.b.m1((jD == Long.MAX_VALUE || jD == Long.MIN_VALUE) ? j10 / (j11 / 100) : jD / j11);
                }

                public static void S(Handler handler, Runnable runnable) {
                    Looper looper = handler.getLooper();
                    if (looper.getThread().isAlive()) {
                        if (looper == Looper.myLooper()) {
                            runnable.run();
                        } else {
                            handler.post(runnable);
                        }
                    }
                }

                public static long T(int i10, long j10) {
                    return V(j10, 1000000L, i10, RoundingMode.DOWN);
                }

                public static void U(long[] jArr, long j10) {
                    long j11;
                    RoundingMode roundingMode = RoundingMode.DOWN;
                    int i10 = 0;
                    if (j10 >= 1000000 && j10 % 1000000 == 0) {
                        long jB = Wf.c.b(j10, 1000000L, RoundingMode.UNNECESSARY);
                        while (i10 < jArr.length) {
                            jArr[i10] = Wf.c.b(jArr[i10], jB, roundingMode);
                            i10++;
                        }
                        return;
                    }
                    if (j10 < 1000000 && 1000000 % j10 == 0) {
                        long jB2 = Wf.c.b(1000000L, j10, RoundingMode.UNNECESSARY);
                        while (i10 < jArr.length) {
                            jArr[i10] = Wf.c.d(jArr[i10], jB2);
                            i10++;
                        }
                        return;
                    }
                    int i11 = 0;
                    while (i11 < jArr.length) {
                        long j12 = jArr[i11];
                        if (j12 != 0) {
                            if (j10 >= j12 && j10 % j12 == 0) {
                                jArr[i11] = Wf.c.b(1000000L, Wf.c.b(j10, j12, RoundingMode.UNNECESSARY), roundingMode);
                            } else if (j10 >= j12 || j12 % j10 != 0) {
                                j11 = j10;
                                jArr[i11] = W(j12, 1000000L, j11, roundingMode);
                            } else {
                                jArr[i11] = Wf.c.d(1000000L, Wf.c.b(j12, j10, RoundingMode.UNNECESSARY));
                            }
                            j11 = j10;
                        } else {
                            j11 = j10;
                        }
                        i11++;
                        j10 = j11;
                    }
                }

                public static long V(long j10, long j11, long j12, RoundingMode roundingMode) {
                    if (j10 == 0 || j11 == 0) {
                        return 0L;
                    }
                    if (j12 >= j11 && j12 % j11 == 0) {
                        return Wf.c.b(j10, Wf.c.b(j12, j11, RoundingMode.UNNECESSARY), roundingMode);
                    }
                    if (j12 < j11 && j11 % j12 == 0) {
                        return Wf.c.d(j10, Wf.c.b(j11, j12, RoundingMode.UNNECESSARY));
                    }
                    if (j12 < j10 || j12 % j10 != 0) {
                        return (j12 >= j10 || j10 % j12 != 0) ? W(j10, j11, j12, roundingMode) : Wf.c.d(j11, Wf.c.b(j10, j12, RoundingMode.UNNECESSARY));
                    }
                    return Wf.c.b(j11, Wf.c.b(j12, j10, RoundingMode.UNNECESSARY), roundingMode);
                }

                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                /* JADX WARN: Code duplicated, block: B:54:0x00de  */
                /* JADX WARN: Code duplicated, block: B:58:0x00f0  */
                /* JADX WARN: Code duplicated, block: B:59:0x00f2  */
                /* JADX WARN: Code duplicated, block: B:63:0x00f8  */
                /* JADX WARN: Code duplicated, block: B:66:0x00fd  */
                /* JADX WARN: Code duplicated, block: B:68:0x00ff  */
                public static long W(long j10, long j11, long j12, RoundingMode roundingMode) {
                    double dRint;
                    long j13;
                    boolean z10;
                    long jD = Wf.c.d(j10, j11);
                    if (jD != Long.MAX_VALUE && jD != Long.MIN_VALUE) {
                        return Wf.c.b(jD, j12, roundingMode);
                    }
                    long jC = Wf.c.c(Math.abs(j11), Math.abs(j12));
                    RoundingMode roundingMode2 = RoundingMode.UNNECESSARY;
                    long jB = Wf.c.b(j11, jC, roundingMode2);
                    long jB2 = Wf.c.b(j12, jC, roundingMode2);
                    long jC2 = Wf.c.c(Math.abs(j10), Math.abs(jB2));
                    long jB3 = Wf.c.b(j10, jC2, roundingMode2);
                    long jB4 = Wf.c.b(jB2, jC2, roundingMode2);
                    long jD2 = Wf.c.d(jB3, jB);
                    if (jD2 != Long.MAX_VALUE && jD2 != Long.MIN_VALUE) {
                        return Wf.c.b(jD2, jB4, roundingMode);
                    }
                    double d10 = jB3 * (jB / jB4);
                    if (d10 > 9.223372036854776E18d) {
                        return Long.MAX_VALUE;
                    }
                    if (d10 < -9.223372036854776E18d) {
                        return Long.MIN_VALUE;
                    }
                    int i10 = Wf.a.f25056a;
                    if (!Kf.f.i(d10)) {
                        throw new ArithmeticException("input is infinite or NaN");
                    }
                    switch (Wf.a.C0261a.f25057a[roundingMode.ordinal()]) {
                        case 1:
                            p287ni.a.c(Wf.a.a(d10));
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
                            if (d10 >= 0.0d || Wf.a.a(d10)) {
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
                            if (d10 <= 0.0d || Wf.a.a(d10)) {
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
                            if (Wf.a.a(d10)) {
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

                public static boolean X(p509z3.F f10, boolean z10) {
                    return f10 == null || !f10.getPlayWhenReady() || f10.getPlaybackState() == 1 || f10.getPlaybackState() == 4 || !(!z10 || f10.getPlaybackSuppressionReason() == 0 || f10.getPlaybackSuppressionReason() == 4);
                }

                public static String[] Y(String str) {
                    return str.split(",", -1);
                }

                public static String[] Z(String str) {
                    return TextUtils.isEmpty(str) ? new String[0] : str.trim().split("(\\s*,\\s*)", -1);
                }

                public static long a(long j10, long j11) {
                    long j12 = j10 + j11;
                    long j13 = (((j11 ^ j10) > 0L ? 1 : ((j11 ^ j10) == 0L ? 0 : -1)) < 0) | ((j10 ^ j12) >= 0) ? j12 : ((j12 >>> 63) ^ 1) + Long.MAX_VALUE;
                    if ((j13 != Long.MIN_VALUE || j12 == Long.MIN_VALUE) && (j13 != Long.MAX_VALUE || j12 == Long.MAX_VALUE)) {
                        return j13;
                    }
                    return Long.MAX_VALUE;
                }

                public static String a0(byte[] bArr) {
                    return bArr != null ? Base64.encodeToString(bArr, 2) : "null";
                }

                public static int b(long[] jArr, long j10, boolean z10) {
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

                public static String b0(int i10) {
                    return new String(new byte[]{(byte) (i10 >> 24), (byte) (i10 >> 16), (byte) (i10 >> 8), (byte) i10}, StandardCharsets.US_ASCII);
                }

                public static int c(C1006y c1006y, long j10) {
                    int i10 = c1006y.f1833a - 1;
                    int i11 = 0;
                    while (i11 <= i10) {
                        int i12 = (i11 + i10) >>> 1;
                        if (c1006y.c(i12) < j10) {
                            i11 = i12 + 1;
                        } else {
                            i10 = i12 - 1;
                        }
                    }
                    int i13 = i10 + 1;
                    if (i13 < c1006y.f1833a && c1006y.c(i13) == j10) {
                        return i13;
                    }
                    if (i10 == -1) {
                        return 0;
                    }
                    return i10;
                }

                public static String c0(byte[] bArr) {
                    Vf.a.C0252a c0252a;
                    boolean z10;
                    Vf.a.b bVar = Vf.a.f24227a;
                    Vf.a aVarC = bVar.f24238d;
                    if (aVarC == null) {
                        Vf.a.C0252a c0252a2 = bVar.f24236b;
                        char[] cArr = c0252a2.f24229b;
                        int length = cArr.length;
                        int i10 = 0;
                        while (true) {
                            if (i10 >= length) {
                                c0252a = c0252a2;
                                break;
                            }
                            if (Fi.i.j(cArr[i10])) {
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
                                F3.m.x("Cannot call lowerCase() on a mixed-case alphabet", !z10);
                                char[] cArr2 = new char[cArr.length];
                                for (int i12 = 0; i12 < cArr.length; i12++) {
                                    char c11 = cArr[i12];
                                    if (Fi.i.j(c11)) {
                                        c11 = (char) (c11 ^ ' ');
                                    }
                                    cArr2[i12] = c11;
                                }
                                c0252a = new Vf.a.C0252a(String.valueOf(c0252a2.f24228a).concat(".lowerCase()"), cArr2);
                                break;
                            }
                            i10++;
                        }
                        aVarC = c0252a == c0252a2 ? bVar : bVar.c(c0252a, bVar.f24237c);
                        bVar.f24238d = aVarC;
                    }
                    int length3 = bArr.length;
                    F3.m.w(0, length3, bArr.length);
                    Vf.a.C0252a c0252a3 = ((Vf.a.d) aVarC).f24236b;
                    int i13 = c0252a3.f24232e;
                    RoundingMode roundingMode = RoundingMode.CEILING;
                    StringBuilder sb2 = new StringBuilder(Wf.b.b(length3, c0252a3.f24233f) * i13);
                    try {
                        aVarC.a(sb2, bArr, length3);
                        return sb2.toString();
                    } catch (IOException e10) {
                        throw new AssertionError(e10);
                    }
                }

                public static int d(Uf.E e10, Long l10, boolean z10) {
                    int i10;
                    int iBinarySearch = Collections.binarySearch(e10, l10);
                    if (iBinarySearch < 0) {
                        i10 = -(iBinarySearch + 2);
                    } else {
                        while (true) {
                            int i11 = iBinarySearch - 1;
                            if (i11 < 0 || ((Comparable) e10.get(i11)).compareTo(l10) != 0) {
                                break;
                            }
                            iBinarySearch = i11;
                        }
                        i10 = iBinarySearch;
                    }
                    return z10 ? Math.max(0, i10) : i10;
                }

                public static Zf.v d0(final Zf.q qVar, final Zf.g gVar) {
                    final Zf.v vVar = new Zf.v();
                    X x10 = new X(vVar, 0, qVar);
                    Zf.h hVar = Zf.h.INSTANCE;
                    vVar.o(x10, hVar);
                    qVar.o(new Runnable() { // from class: C3.Y
                        @Override // java.lang.Runnable
                        public final void run() {
                            Zf.q qVar2 = qVar;
                            Zf.v vVar2 = vVar;
                            try {
                                try {
                                    vVar2.n(gVar.apply(Zf.m.i1(qVar2)));
                                } catch (Throwable th2) {
                                    vVar2.m(th2);
                                }
                            } catch (Error | RuntimeException e10) {
                                vVar2.m(e10);
                            } catch (CancellationException unused) {
                                vVar2.cancel(false);
                            } catch (ExecutionException e11) {
                                e = e11;
                                Throwable cause = e.getCause();
                                if (cause != null) {
                                    e = cause;
                                }
                                vVar2.m(e);
                            }
                        }
                    }, hVar);
                    return vVar;
                }

                public static int e(int[] iArr, int i10, boolean z10, boolean z11) {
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

                public static long e0(long j10) {
                    return (j10 == com.google.android.exoplayer2.C.TIME_UNSET || j10 == Long.MIN_VALUE) ? j10 : j10 / 1000;
                }

                public static int f(long[] jArr, long j10, boolean z10) {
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

                public static int g(int i10, int i11) {
                    return ((i10 + i11) - 1) / i11;
                }

                public static void h(Closeable closeable) {
                    if (closeable != null) {
                        try {
                            closeable.close();
                        } catch (IOException unused) {
                        }
                    }
                }

                public static float i(float f10, float f11, float f12) {
                    return Math.max(f11, Math.min(f10, f12));
                }

                public static int j(int i10, int i11, int i12) {
                    return Math.max(i11, Math.min(i10, i12));
                }

                public static long k(long j10, long j11, long j12) {
                    return Math.max(j11, Math.min(j10, j12));
                }

                public static <T> boolean l(SparseArray<T> sparseArray, int i10) {
                    return sparseArray.indexOfKey(i10) >= 0;
                }

                public static boolean m(Object[] objArr, Object obj) {
                    for (Object obj2 : objArr) {
                        if (Objects.equals(obj2, obj)) {
                            return true;
                        }
                    }
                    return false;
                }

                public static Bundle n(Bundle bundle) {
                    if (bundle == null) {
                        return null;
                    }
                    ClassLoader classLoader = d0.class.getClassLoader();
                    classLoader.getClass();
                    bundle.setClassLoader(classLoader);
                    try {
                        bundle.isEmpty();
                        return bundle;
                    } catch (RuntimeException e10) {
                        C1005x.e("Ignoring invalid bundle", e10);
                        return null;
                    }
                }

                public static int o(byte[] bArr, int i10, int i11, int i12) {
                    while (i10 < i11) {
                        i12 = f1732n[((i12 >>> 24) ^ (bArr[i10] & 255)) & 255] ^ (i12 << 8);
                        i10++;
                    }
                    return i12;
                }

                public static Handler p(C2715i.e eVar) {
                    Looper looperMyLooper = Looper.myLooper();
                    looperMyLooper.getClass();
                    return new Handler(looperMyLooper, eVar);
                }

                public static int q(int i10) {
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
                public static int r(int i10) {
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
                            return BR.isActivated;
                        case 5:
                            return BR.isEnabled;
                        case 6:
                            return BR.isSelectAllChecked;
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

                public static int s(int i10) {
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

                public static int t(int i10, String str) {
                    int i11 = 0;
                    for (String str2 : Z(str)) {
                        if (i10 == p509z3.A.h(p509z3.A.d(str2))) {
                            i11++;
                        }
                    }
                    return i11;
                }

                public static String u(String str, int i10) {
                    String[] strArrZ = Z(str);
                    if (strArrZ.length == 0) {
                        return null;
                    }
                    StringBuilder sb2 = new StringBuilder();
                    for (String str2 : strArrZ) {
                        if (i10 == p509z3.A.h(p509z3.A.d(str2))) {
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

                public static Point v(Context context) {
                    DisplayManager displayManager = (DisplayManager) context.getSystemService(Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION);
                    String str = null;
                    Display display = displayManager != null ? displayManager.getDisplay(0) : null;
                    if (display == null) {
                        WindowManager windowManager = (WindowManager) context.getSystemService("window");
                        windowManager.getClass();
                        display = windowManager.getDefaultDisplay();
                    }
                    if (display.getDisplayId() == 0 && L(context)) {
                        try {
                            Class<?> cls = Class.forName("android.os.SystemProperties");
                            str = (String) cls.getMethod("get", String.class).invoke(cls, "vendor.display-size");
                        } catch (Exception e10) {
                            C1005x.e("Failed to read system property vendor.display-size", e10);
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
                            C1005x.d("Invalid display size: " + str);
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

                public static int w(int i10) {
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

                public static int x(String str) {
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

                public static long y(long j10, float f10) {
                    return f10 == 1.0f ? j10 : Math.round(j10 * ((double) f10));
                }

                public static long z(long j10) {
                    return j10 == com.google.android.exoplayer2.C.TIME_UNSET ? System.currentTimeMillis() : SystemClock.elapsedRealtime() + j10;
                }
            }
