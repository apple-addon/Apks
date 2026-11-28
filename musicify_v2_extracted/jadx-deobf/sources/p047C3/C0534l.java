package p047C3;

import android.annotation.SuppressLint;
import android.util.Pair;
import com.apple.android.mediaservices.javanative.common.CFTypes;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p003A3.C0051f;
import p987z3.C25700A;
import p987z3.C25733l;
import p987z3.C25739r;

/* JADX INFO: renamed from: C3.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"InlinedApi"})
public final class C0534l {

    /* JADX INFO: renamed from: a */
    public static final byte[] f1769a = {0, 0, 0, 1};

    /* JADX INFO: renamed from: b */
    public static final String[] f1770b = {"", "A", "B", "C"};

    /* JADX INFO: renamed from: c */
    public static final Pattern f1771c = Pattern.compile("^\\D?(\\d+)$");

    /* JADX INFO: renamed from: a */
    public static String m1031a(int i10, boolean z10, int i11, int i12, int[] iArr, int i13) {
        Object[] objArr = {f1770b[i10], Integer.valueOf(i11), Integer.valueOf(i12), Character.valueOf(z10 ? 'H' : 'L'), Integer.valueOf(i13)};
        int i14 = C0519d0.f1713a;
        StringBuilder sb2 = new StringBuilder(String.format(Locale.US, "hvc1.%s%d.%X.%c%d", objArr));
        int length = iArr.length;
        while (length > 0 && iArr[length - 1] == 0) {
            length--;
        }
        for (int i15 = 0; i15 < length; i15++) {
            sb2.append(String.format(".%02X", Integer.valueOf(iArr[i15])));
        }
        return sb2.toString();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x0068  */
    /* JADX WARN: Code duplicated, block: B:20:0x0073  */
    /* JADX WARN: Code duplicated, block: B:212:0x0300 A[PHI: r34
      0x0300: PHI (r34v13 int) = 
      (r34v1 int)
      (r34v2 int)
      (r34v3 int)
      (r34v4 int)
      (r34v5 int)
      (r34v6 int)
      (r34v7 int)
      (r34v8 int)
      (r34v9 int)
      (r34v10 int)
      (r34v11 int)
      (r34v12 int)
      (r34v14 int)
     binds: [B:211:0x02fe, B:207:0x02f1, B:203:0x02e3, B:199:0x02d6, B:195:0x02c8, B:191:0x02bb, B:187:0x02ae, B:183:0x029f, B:179:0x0290, B:175:0x0280, B:171:0x0270, B:167:0x0260, B:163:0x0250] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:236:0x0338  */
    /* JADX WARN: Code duplicated, block: B:239:0x0343  */
    /* JADX WARN: Code duplicated, block: B:419:0x059b  */
    /* JADX WARN: Code duplicated, block: B:421:0x05a1  */
    /* JADX WARN: Code duplicated, block: B:457:0x0636 A[PHI: r2
      0x0636: PHI (r2v49 int) = (r2v1 int), (r2v50 int), (r2v51 int), (r2v52 int), (r2v53 int) binds: [B:440:0x060f, B:442:0x0613, B:444:0x0617, B:446:0x061b, B:448:0x061f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:460:0x063c A[Catch: NumberFormatException -> 0x064a, TRY_LEAVE, TryCatch #7 {NumberFormatException -> 0x064a, blocks: (B:436:0x05ef, B:438:0x0603, B:449:0x0621, B:460:0x063c), top: B:694:0x05ef }] */
    /* JADX WARN: Code duplicated, block: B:470:0x0672  */
    /* JADX WARN: Code duplicated, block: B:655:0x0920  */
    /* JADX WARN: Code duplicated, block: B:674:0x095e  */
    /* JADX WARN: Code duplicated, block: B:676:0x0964  */
    /* JADX WARN: Code duplicated, block: B:83:0x012e  */
    /* JADX WARN: Code duplicated, block: B:86:0x0139  */
    /* JADX INFO: renamed from: b */
    public static Pair<Integer, Integer> m1032b(C25739r c25739r) {
        int i10;
        byte b10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        Integer numValueOf;
        Integer num;
        Integer numValueOf2;
        int i30 = 6;
        String str = c25739r.f88843k;
        if (str != null) {
            String[] strArrSplit = str.split("\\.");
            boolean zEquals = MimeTypes.VIDEO_DOLBY_VISION.equals(c25739r.f88847o);
            String str2 = c25739r.f88843k;
            if (zEquals) {
                if (strArrSplit.length < 3) {
                    C0532k.m1029g("Ignoring malformed Dolby Vision codec string: ", str2);
                    return null;
                }
                Matcher matcher = f1771c.matcher(strArrSplit[1]);
                if (!matcher.matches()) {
                    C0532k.m1029g("Ignoring malformed Dolby Vision codec string: ", str2);
                    return null;
                }
                String strGroup = matcher.group(1);
                if (strGroup != null) {
                    switch (strGroup) {
                        case "00":
                            num = 1;
                            break;
                        case "01":
                            num = 2;
                            break;
                        case "02":
                            num = 4;
                            break;
                        case "03":
                            num = 8;
                            break;
                        case "04":
                            num = 16;
                            break;
                        case "05":
                            num = 32;
                            break;
                        case "06":
                            num = 64;
                            break;
                        case "07":
                            num = 128;
                            break;
                        case "08":
                            num = 256;
                            break;
                        case "09":
                            num = 512;
                            break;
                        case "10":
                            num = 1024;
                            break;
                        default:
                            num = null;
                            break;
                    }
                } else {
                    num = null;
                }
                if (num == null) {
                    C0532k.m1029g("Unknown Dolby Vision profile string: ", strGroup);
                    return null;
                }
                String str3 = strArrSplit[2];
                if (str3 != null) {
                    switch (str3) {
                        case "01":
                            numValueOf2 = 1;
                            break;
                        case "02":
                            numValueOf2 = 2;
                            break;
                        case "03":
                            numValueOf2 = 4;
                            break;
                        case "04":
                            numValueOf2 = 8;
                            break;
                        case "05":
                            numValueOf2 = 16;
                            break;
                        case "06":
                            numValueOf2 = 32;
                            break;
                        case "07":
                            numValueOf2 = 64;
                            break;
                        case "08":
                            numValueOf2 = 128;
                            break;
                        case "09":
                            numValueOf2 = 256;
                            break;
                        case "10":
                            numValueOf2 = 512;
                            break;
                        case "11":
                            numValueOf2 = 1024;
                            break;
                        case "12":
                            numValueOf2 = Integer.valueOf(C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY);
                            break;
                        case "13":
                            numValueOf2 = 4096;
                            break;
                        default:
                            numValueOf2 = null;
                            break;
                    }
                } else {
                    numValueOf2 = null;
                }
                if (numValueOf2 != null) {
                    return new Pair<>(num, numValueOf2);
                }
                C0532k.m1029g("Unknown Dolby Vision level string: ", str3);
                return null;
            }
            String str4 = strArrSplit[0];
            str4.getClass();
            int i31 = 20;
            int i32 = 2097152;
            C25733l c25733l = c25739r.f88814E;
            switch (str4.hashCode()) {
                case 2986313:
                    i10 = 262144;
                    if (!str4.equals("ac-4")) {
                        b10 = -1;
                    } else {
                        b10 = 0;
                    }
                    break;
                case 3001066:
                    i10 = 262144;
                    if (!str4.equals("apv1")) {
                        b10 = -1;
                    } else {
                        b10 = 1;
                    }
                    break;
                case 3004662:
                    i10 = 262144;
                    if (!str4.equals("av01")) {
                        b10 = -1;
                    } else {
                        b10 = 2;
                    }
                    break;
                case 3006243:
                    i10 = 262144;
                    if (!str4.equals("avc1")) {
                        b10 = -1;
                    } else {
                        b10 = 3;
                    }
                    break;
                case 3006244:
                    i10 = 262144;
                    if (!str4.equals("avc2")) {
                        b10 = -1;
                    } else {
                        b10 = 4;
                    }
                    break;
                case 3199032:
                    i10 = 262144;
                    if (!str4.equals("hev1")) {
                        b10 = -1;
                    } else {
                        b10 = 5;
                    }
                    break;
                case 3214780:
                    i10 = 262144;
                    if (!str4.equals("hvc1")) {
                        b10 = -1;
                    } else {
                        b10 = 6;
                    }
                    break;
                case 3224753:
                    i10 = 262144;
                    if (!str4.equals("iamf")) {
                        b10 = -1;
                    } else {
                        b10 = 7;
                    }
                    break;
                case 3356560:
                    i10 = 262144;
                    if (!str4.equals("mp4a")) {
                        b10 = -1;
                    } else {
                        b10 = 8;
                    }
                    break;
                case 3475740:
                    i10 = 262144;
                    if (!str4.equals("s263")) {
                        b10 = -1;
                    } else {
                        b10 = 9;
                    }
                    break;
                case 3624515:
                    i10 = 262144;
                    if (!str4.equals("vp09")) {
                        b10 = -1;
                    } else {
                        b10 = 10;
                    }
                    break;
                case 3631854:
                    i10 = 262144;
                    if (!str4.equals("vvc1")) {
                        b10 = -1;
                    } else {
                        b10 = 11;
                    }
                    break;
                case 3632040:
                    i10 = 262144;
                    if (!str4.equals("vvi1")) {
                        b10 = -1;
                    } else {
                        b10 = 12;
                    }
                    break;
                default:
                    b10 = -1;
                    i10 = 262144;
                    break;
            }
            switch (b10) {
                case 0:
                    if (strArrSplit.length != 4) {
                        C0532k.m1029g("Ignoring malformed AC-4 codec string: ", str2);
                        return null;
                    }
                    try {
                        int i33 = Integer.parseInt(strArrSplit[1]);
                        int i34 = Integer.parseInt(strArrSplit[2]);
                        int i35 = Integer.parseInt(strArrSplit[3]);
                        if (i33 != 0) {
                            if (i33 != 1) {
                                if (i33 == 2) {
                                    if (i34 == 1) {
                                        i13 = 1026;
                                    } else if (i34 == 2) {
                                        i11 = 1028;
                                        i13 = i11;
                                    }
                                    i12 = -1;
                                }
                                i12 = -1;
                                i13 = -1;
                            } else {
                                if (i34 == 0) {
                                    i11 = CFTypes.kCFStringEncodingISOLatin1;
                                } else if (i34 == 1) {
                                    i11 = 514;
                                } else {
                                    i12 = -1;
                                    i13 = -1;
                                }
                                i13 = i11;
                                i12 = -1;
                            }
                        } else if (i34 == 0) {
                            i11 = C13449BR.isSwipingActionSupported;
                            i13 = i11;
                            i12 = -1;
                        } else {
                            i12 = -1;
                            i13 = -1;
                        }
                        if (i13 == i12) {
                            C0550x.m1062g("Unknown AC-4 profile: " + i33 + "." + i34);
                            return null;
                        }
                        if (i35 == 0) {
                            i14 = 1;
                        } else if (i35 == 1) {
                            i14 = 2;
                        } else {
                            if (i35 != 2) {
                                if (i35 == 3) {
                                    i14 = 8;
                                } else if (i35 != 4) {
                                    i15 = -1;
                                    i14 = -1;
                                } else {
                                    i15 = -1;
                                    i14 = 16;
                                }
                                if (i14 == i15) {
                                    return new Pair<>(Integer.valueOf(i13), Integer.valueOf(i14));
                                }
                                C0051f.m134f(i35, "Unknown AC-4 level: ");
                                return null;
                            }
                            i14 = 4;
                        }
                        i15 = -1;
                        if (i14 == i15) {
                            return new Pair<>(Integer.valueOf(i13), Integer.valueOf(i14));
                        }
                        C0051f.m134f(i35, "Unknown AC-4 level: ");
                        return null;
                    } catch (NumberFormatException unused) {
                        C0532k.m1029g("Ignoring malformed AC-4 codec string: ", str2);
                    }
                    break;
                case 1:
                    if (strArrSplit.length < 4) {
                        C0532k.m1029g("Ignoring malformed APV codec string: ", str2);
                        return null;
                    }
                    try {
                        Integer.parseInt(strArrSplit[1].substring(4));
                        int i36 = Integer.parseInt(strArrSplit[2].substring(4));
                        int i37 = Integer.parseInt(strArrSplit[3].substring(4));
                        int i38 = (i36 / 30) * 2;
                        if (i36 % 30 == 0) {
                            i38--;
                        }
                        return new Pair<>(0, Integer.valueOf((256 << (i38 - 1)) | (1 << i37)));
                    } catch (NumberFormatException e10) {
                        C0550x.m1063h("Ignoring malformed APV codec string: " + str2, e10);
                    }
                    break;
                case 2:
                    if (strArrSplit.length < 4) {
                        C0532k.m1029g("Ignoring malformed AV1 codec string: ", str2);
                        return null;
                    }
                    try {
                        int i39 = Integer.parseInt(strArrSplit[1]);
                        int i40 = Integer.parseInt(strArrSplit[2].substring(0, 2));
                        int i41 = Integer.parseInt(strArrSplit[3]);
                        if (i39 != 0) {
                            C0051f.m134f(i39, "Unknown AV1 profile: ");
                            return null;
                        }
                        if (i41 != 8 && i41 != 10) {
                            C0051f.m134f(i41, "Unknown AV1 bit depth: ");
                            return null;
                        }
                        int i42 = i41 == 8 ? 1 : (c25733l == null || !(c25733l.f88710d != null || (i16 = c25733l.f88709c) == 7 || i16 == 6)) ? 2 : 4096;
                        switch (i40) {
                            case 0:
                                i32 = 1;
                                i17 = -1;
                                break;
                            case 1:
                                i17 = -1;
                                i32 = 2;
                                break;
                            case 2:
                                i17 = -1;
                                i32 = 4;
                                break;
                            case 3:
                                i32 = 8;
                                i17 = -1;
                                break;
                            case 4:
                                i17 = -1;
                                i32 = 16;
                                break;
                            case 5:
                                i32 = 32;
                                i17 = -1;
                                break;
                            case 6:
                                i32 = 64;
                                i17 = -1;
                                break;
                            case 7:
                                i32 = 128;
                                i17 = -1;
                                break;
                            case 8:
                                i32 = 256;
                                i17 = -1;
                                break;
                            case 9:
                                i32 = 512;
                                i17 = -1;
                                break;
                            case 10:
                                i32 = 1024;
                                i17 = -1;
                                break;
                            case 11:
                                i32 = 2048;
                                i17 = -1;
                                break;
                            case 12:
                                i32 = 4096;
                                i17 = -1;
                                break;
                            case 13:
                                i32 = 8192;
                                i17 = -1;
                                break;
                            case 14:
                                i32 = 16384;
                                i17 = -1;
                                break;
                            case 15:
                                i32 = 32768;
                                i17 = -1;
                                break;
                            case 16:
                                i32 = 65536;
                                i17 = -1;
                                break;
                            case 17:
                                i32 = 131072;
                                i17 = -1;
                                break;
                            case 18:
                                i32 = i10;
                                i17 = -1;
                                break;
                            case 19:
                                i32 = 524288;
                                i17 = -1;
                                break;
                            case 20:
                                i17 = -1;
                                i32 = 1048576;
                                break;
                            case 21:
                                i17 = -1;
                                break;
                            case 22:
                                i32 = 4194304;
                                i17 = -1;
                                break;
                            case 23:
                                i32 = 8388608;
                                i17 = -1;
                                break;
                            default:
                                i17 = -1;
                                i32 = -1;
                                break;
                        }
                        if (i32 != i17) {
                            return new Pair<>(Integer.valueOf(i42), Integer.valueOf(i32));
                        }
                        C0051f.m134f(i40, "Unknown AV1 level: ");
                        return null;
                    } catch (NumberFormatException unused2) {
                        C0532k.m1029g("Ignoring malformed AV1 codec string: ", str2);
                    }
                    break;
                case 3:
                case 4:
                    if (strArrSplit.length < 2) {
                        C0532k.m1029g("Ignoring malformed AVC codec string: ", str2);
                        return null;
                    }
                    try {
                        if (strArrSplit[1].length() == 6) {
                            i18 = 16;
                            i19 = Integer.parseInt(strArrSplit[1].substring(0, 2), 16);
                            i20 = Integer.parseInt(strArrSplit[1].substring(4), 16);
                        } else {
                            i18 = 16;
                            if (strArrSplit.length < 3) {
                                C0550x.m1062g("Ignoring malformed AVC codec string: " + str2);
                                return null;
                            }
                            i19 = Integer.parseInt(strArrSplit[1]);
                            i20 = Integer.parseInt(strArrSplit[2]);
                        }
                        if (i19 == 66) {
                            i21 = 1;
                        } else if (i19 == 77) {
                            i21 = 2;
                        } else if (i19 == 88) {
                            i21 = 4;
                        } else if (i19 == 100) {
                            i21 = 8;
                        } else if (i19 == 110) {
                            i21 = i18;
                        } else if (i19 != 122) {
                            i21 = i19 != 244 ? -1 : 64;
                        } else {
                            i21 = 32;
                        }
                        if (i21 == -1) {
                            C0051f.m134f(i19, "Unknown AVC profile: ");
                            return null;
                        }
                        switch (i20) {
                            case 10:
                                i22 = 1;
                                i23 = -1;
                                break;
                            case 11:
                                i23 = -1;
                                i22 = 4;
                                break;
                            case 12:
                                i22 = 8;
                                i23 = -1;
                                break;
                            case 13:
                                i22 = i18;
                                i23 = -1;
                                break;
                            default:
                                switch (i20) {
                                    case 20:
                                        i22 = 32;
                                        i23 = -1;
                                        break;
                                    case 21:
                                        i22 = 64;
                                        i23 = -1;
                                        break;
                                    case 22:
                                        i22 = 128;
                                        i23 = -1;
                                        break;
                                    default:
                                        switch (i20) {
                                            case 30:
                                                i22 = 256;
                                                i23 = -1;
                                                break;
                                            case 31:
                                                i22 = 512;
                                                i23 = -1;
                                                break;
                                            case 32:
                                                i22 = 1024;
                                                i23 = -1;
                                                break;
                                            default:
                                                switch (i20) {
                                                    case 40:
                                                        i22 = 2048;
                                                        i23 = -1;
                                                        break;
                                                    case 41:
                                                        i22 = 4096;
                                                        i23 = -1;
                                                        break;
                                                    case 42:
                                                        i22 = 8192;
                                                        i23 = -1;
                                                        break;
                                                    default:
                                                        switch (i20) {
                                                            case 50:
                                                                i22 = 16384;
                                                                i23 = -1;
                                                                break;
                                                            case 51:
                                                                i22 = 32768;
                                                                i23 = -1;
                                                                break;
                                                            case 52:
                                                                i22 = 65536;
                                                                i23 = -1;
                                                                break;
                                                            default:
                                                                i23 = -1;
                                                                i22 = -1;
                                                                break;
                                                        }
                                                        break;
                                                }
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                        if (i22 != i23) {
                            return new Pair<>(Integer.valueOf(i21), Integer.valueOf(i22));
                        }
                        C0051f.m134f(i20, "Unknown AVC level: ");
                        return null;
                    } catch (NumberFormatException unused3) {
                        C0532k.m1029g("Ignoring malformed AVC codec string: ", str2);
                    }
                    break;
                case 5:
                case 6:
                    return m1033c(str2, strArrSplit, c25733l);
                case 7:
                    if (strArrSplit.length < 4) {
                        C0532k.m1029g("Ignoring malformed IAMF codec string: ", str2);
                        return null;
                    }
                    try {
                        int i43 = 1 << (Integer.parseInt(strArrSplit[1]) + 16);
                        String str5 = strArrSplit[3];
                        str5.getClass();
                        switch (str5) {
                            case "Opus":
                                i24 = 1;
                                break;
                            case "fLaC":
                                i24 = 4;
                                break;
                            case "ipcm":
                                i24 = 8;
                                break;
                            case "mp4a":
                                i24 = 2;
                                break;
                            default:
                                C0550x.m1062g("Ignoring unknown codec identifier for IAMF auxiliary profile: " + strArrSplit[3]);
                                return null;
                        }
                        return new Pair<>(Integer.valueOf(i43 | 16777216 | i24), 0);
                    } catch (NumberFormatException e11) {
                        C0550x.m1063h("Ignoring malformed primary profile in IAMF codec string: " + strArrSplit[1], e11);
                    }
                    break;
                case 8:
                    if (strArrSplit.length != 3) {
                        C0532k.m1029g("Ignoring malformed MP4A codec string: ", str2);
                        return null;
                    }
                    try {
                        if (MimeTypes.AUDIO_AAC.equals(C25700A.m32060e(Integer.parseInt(strArrSplit[1], 16)))) {
                            int i44 = Integer.parseInt(strArrSplit[2]);
                            if (i44 != 17) {
                                if (i44 != 20) {
                                    i31 = 23;
                                    if (i44 != 23) {
                                        i31 = 29;
                                        if (i44 != 29) {
                                            i31 = 39;
                                            if (i44 != 39) {
                                                i31 = 42;
                                                if (i44 != 42) {
                                                    switch (i44) {
                                                        case 1:
                                                            i30 = 1;
                                                            break;
                                                        case 2:
                                                            i25 = -1;
                                                            i30 = 2;
                                                            break;
                                                        case 3:
                                                            i30 = 3;
                                                            break;
                                                        case 4:
                                                            i30 = 4;
                                                            break;
                                                        case 5:
                                                            i25 = -1;
                                                            i30 = 5;
                                                            break;
                                                        case 6:
                                                            break;
                                                        default:
                                                            i25 = -1;
                                                            i30 = -1;
                                                            break;
                                                    }
                                                } else {
                                                    i30 = i31;
                                                }
                                            } else {
                                                i30 = i31;
                                            }
                                        } else {
                                            i30 = i31;
                                        }
                                    } else {
                                        i30 = i31;
                                    }
                                } else {
                                    i30 = i31;
                                }
                                if (i30 != i25) {
                                    return new Pair<>(Integer.valueOf(i30), 0);
                                }
                            } else {
                                i30 = 17;
                            }
                            i25 = -1;
                            if (i30 != i25) {
                                return new Pair<>(Integer.valueOf(i30), 0);
                            }
                        }
                    } catch (NumberFormatException unused4) {
                        C0532k.m1029g("Ignoring malformed MP4A codec string: ", str2);
                    }
                    break;
                case 9:
                    Pair<Integer, Integer> pair = new Pair<>(1, 1);
                    if (strArrSplit.length < 3) {
                        C0532k.m1029g("Ignoring malformed H263 codec string: ", str2);
                        return pair;
                    }
                    try {
                        return new Pair<>(Integer.valueOf(Integer.parseInt(strArrSplit[1])), Integer.valueOf(Integer.parseInt(strArrSplit[2])));
                    } catch (NumberFormatException unused5) {
                        C0532k.m1029g("Ignoring malformed H263 codec string: ", str2);
                        return pair;
                    }
                case 10:
                    if (strArrSplit.length < 3) {
                        C0532k.m1029g("Ignoring malformed VP9 codec string: ", str2);
                        return null;
                    }
                    try {
                        int i45 = Integer.parseInt(strArrSplit[1]);
                        int i46 = Integer.parseInt(strArrSplit[2]);
                        if (i45 == 0) {
                            i26 = 1;
                        } else if (i45 == 1) {
                            i26 = 2;
                        } else if (i45 != 2) {
                            i26 = i45 != 3 ? -1 : 8;
                        } else {
                            i26 = 4;
                        }
                        if (i26 == -1) {
                            C0051f.m134f(i45, "Unknown VP9 profile: ");
                            return null;
                        }
                        if (i46 != 10) {
                            if (i46 == 11) {
                                i28 = -1;
                                i27 = 2;
                            } else if (i46 == 20) {
                                i27 = 4;
                            } else if (i46 == 21) {
                                i27 = 8;
                            } else if (i46 == 30) {
                                i27 = 16;
                            } else if (i46 == 31) {
                                i27 = 32;
                            } else if (i46 == 40) {
                                i27 = 64;
                            } else if (i46 == 41) {
                                i27 = 128;
                            } else if (i46 == 50) {
                                i27 = 256;
                            } else if (i46 != 51) {
                                switch (i46) {
                                    case 60:
                                        i27 = 2048;
                                        break;
                                    case 61:
                                        i27 = 4096;
                                        break;
                                    case 62:
                                        i27 = 8192;
                                        break;
                                    default:
                                        i28 = -1;
                                        i27 = -1;
                                        break;
                                }
                            } else {
                                i27 = 512;
                            }
                            if (i27 == i28) {
                                return new Pair<>(Integer.valueOf(i26), Integer.valueOf(i27));
                            }
                            C0051f.m134f(i46, "Unknown VP9 level: ");
                            return null;
                        }
                        i27 = 1;
                        i28 = -1;
                        if (i27 == i28) {
                            return new Pair<>(Integer.valueOf(i26), Integer.valueOf(i27));
                        }
                        C0051f.m134f(i46, "Unknown VP9 level: ");
                        return null;
                    } catch (NumberFormatException unused6) {
                        C0532k.m1029g("Ignoring malformed VP9 codec string: ", str2);
                    }
                    break;
                case 11:
                case 12:
                    if (strArrSplit.length < 3) {
                        C0532k.m1029g("Ignoring malformed VVC codec string: ", str2);
                        return null;
                    }
                    try {
                        int i47 = Integer.parseInt(strArrSplit[1]);
                        if (i47 == 1) {
                            i29 = (c25733l == null || c25733l.f88709c != 6) ? (c25733l == null || c25733l.f88711e != 8) ? 2 : 1 : 4096;
                        } else {
                            if (i47 != 65) {
                                C0550x.m1062g("Unknown VVC profile IDC: " + strArrSplit[1]);
                                return null;
                            }
                            i29 = 4;
                        }
                        String str6 = strArrSplit[2];
                        if (str6 != null) {
                            switch (str6) {
                                case "H64":
                                    numValueOf = 64;
                                    break;
                                case "H67":
                                    numValueOf = 256;
                                    break;
                                case "H80":
                                    numValueOf = 1024;
                                    break;
                                case "H83":
                                    numValueOf = 4096;
                                    break;
                                case "H86":
                                    numValueOf = Integer.valueOf(C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK);
                                    break;
                                case "H96":
                                    numValueOf = Integer.valueOf(C16311C.DEFAULT_BUFFER_SEGMENT_SIZE);
                                    break;
                                case "L16":
                                    numValueOf = 1;
                                    break;
                                case "L32":
                                    numValueOf = 2;
                                    break;
                                case "L35":
                                    numValueOf = 4;
                                    break;
                                case "L48":
                                    numValueOf = 8;
                                    break;
                                case "L51":
                                    numValueOf = 16;
                                    break;
                                case "L64":
                                    numValueOf = 32;
                                    break;
                                case "L67":
                                    numValueOf = 128;
                                    break;
                                case "L80":
                                    numValueOf = 512;
                                    break;
                                case "L83":
                                    numValueOf = Integer.valueOf(C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY);
                                    break;
                                case "L86":
                                    numValueOf = Integer.valueOf(C16311C.ROLE_FLAG_EASY_TO_READ);
                                    break;
                                case "L96":
                                    numValueOf = 32768;
                                    break;
                                case "H112":
                                    numValueOf = Integer.valueOf(i10);
                                    break;
                                case "H128":
                                    numValueOf = 1048576;
                                    break;
                                case "H144":
                                    numValueOf = 4194304;
                                    break;
                                case "L112":
                                    numValueOf = 131072;
                                    break;
                                case "L128":
                                    numValueOf = 524288;
                                    break;
                                case "L144":
                                    numValueOf = 2097152;
                                    break;
                                default:
                                    numValueOf = null;
                                    break;
                            }
                        } else {
                            numValueOf = null;
                        }
                        if (numValueOf != null) {
                            return new Pair<>(Integer.valueOf(i29), numValueOf);
                        }
                        C0532k.m1029g("Unknown VVC level string: ", str6);
                        return null;
                    } catch (NumberFormatException unused7) {
                        C0532k.m1029g("Ignoring malformed VVC codec string: ", str2);
                    }
                    break;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0054  */
    /* JADX INFO: renamed from: c */
    public static Pair<Integer, Integer> m1033c(String str, String[] strArr, C25733l c25733l) {
        int i10;
        Integer numValueOf;
        if (strArr.length < 4) {
            C0532k.m1029g("Ignoring malformed HEVC codec string: ", str);
            return null;
        }
        Matcher matcher = f1771c.matcher(strArr[1]);
        if (!matcher.matches()) {
            C0532k.m1029g("Ignoring malformed HEVC codec string: ", str);
            return null;
        }
        String strGroup = matcher.group(1);
        if ("1".equals(strGroup)) {
            i10 = 1;
        } else if ("2".equals(strGroup)) {
            i10 = (c25733l == null || c25733l.f88709c != 6) ? 2 : 4096;
        } else {
            if (!"6".equals(strGroup)) {
                C0532k.m1029g("Unknown HEVC profile string: ", strGroup);
                return null;
            }
            i10 = 6;
        }
        String str2 = strArr[3];
        if (str2 != null) {
            switch (str2) {
                case "H30":
                    numValueOf = 2;
                    break;
                case "H60":
                    numValueOf = 8;
                    break;
                case "H63":
                    numValueOf = 32;
                    break;
                case "H90":
                    numValueOf = 128;
                    break;
                case "H93":
                    numValueOf = 512;
                    break;
                case "L30":
                    numValueOf = 1;
                    break;
                case "L60":
                    numValueOf = 4;
                    break;
                case "L63":
                    numValueOf = 16;
                    break;
                case "L90":
                    numValueOf = 64;
                    break;
                case "L93":
                    numValueOf = 256;
                    break;
                case "H120":
                    numValueOf = Integer.valueOf(C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY);
                    break;
                case "H123":
                    numValueOf = Integer.valueOf(C16311C.ROLE_FLAG_EASY_TO_READ);
                    break;
                case "H150":
                    numValueOf = 32768;
                    break;
                case "H153":
                    numValueOf = 131072;
                    break;
                case "H156":
                    numValueOf = 524288;
                    break;
                case "H180":
                    numValueOf = 2097152;
                    break;
                case "H183":
                    numValueOf = 8388608;
                    break;
                case "H186":
                    numValueOf = 33554432;
                    break;
                case "L120":
                    numValueOf = 1024;
                    break;
                case "L123":
                    numValueOf = 4096;
                    break;
                case "L150":
                    numValueOf = Integer.valueOf(C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK);
                    break;
                case "L153":
                    numValueOf = Integer.valueOf(C16311C.DEFAULT_BUFFER_SEGMENT_SIZE);
                    break;
                case "L156":
                    numValueOf = 262144;
                    break;
                case "L180":
                    numValueOf = 1048576;
                    break;
                case "L183":
                    numValueOf = 4194304;
                    break;
                case "L186":
                    numValueOf = 16777216;
                    break;
                default:
                    numValueOf = null;
                    break;
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return new Pair<>(Integer.valueOf(i10), numValueOf);
        }
        C0532k.m1029g("Unknown HEVC level string: ", str2);
        return null;
    }
}
