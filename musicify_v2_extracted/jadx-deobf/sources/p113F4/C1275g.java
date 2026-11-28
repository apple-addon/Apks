package p113F4;

import android.text.TextUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p047C3.C0497K;
import p047C3.C0519d0;
import p047C3.C0536m;
import p047C3.C0550x;
import p047C3.InterfaceC0540o;
import p112F3.C1255m;
import p127Fi.C1443i;
import p924w4.C24297c;
import p924w4.C24300f;
import p924w4.InterfaceC24308n;
import p987z3.C25701B;

/* JADX INFO: renamed from: F4.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1275g implements InterfaceC24308n {

    /* JADX INFO: renamed from: a */
    public final C0497K f3883a = new C0497K();

    /* JADX INFO: renamed from: b */
    public final C1270b f3884b = new C1270b();

    /* JADX WARN: Code duplicated, block: B:119:0x0208  */
    /* JADX WARN: Code duplicated, block: B:129:0x022a  */
    /* JADX WARN: Code duplicated, block: B:130:0x0235  */
    /* JADX WARN: Code duplicated, block: B:132:0x023e  */
    /* JADX WARN: Code duplicated, block: B:133:0x0248  */
    /* JADX WARN: Code duplicated, block: B:135:0x0250  */
    /* JADX WARN: Code duplicated, block: B:137:0x0258  */
    /* JADX WARN: Code duplicated, block: B:138:0x025c  */
    /* JADX WARN: Code duplicated, block: B:140:0x0264  */
    /* JADX WARN: Code duplicated, block: B:141:0x026b  */
    /* JADX WARN: Code duplicated, block: B:143:0x0273  */
    /* JADX WARN: Code duplicated, block: B:149:0x0286  */
    /* JADX WARN: Code duplicated, block: B:151:0x028b  */
    /* JADX WARN: Code duplicated, block: B:153:0x0293  */
    /* JADX WARN: Code duplicated, block: B:155:0x029b  */
    /* JADX WARN: Code duplicated, block: B:156:0x029f  */
    /* JADX WARN: Code duplicated, block: B:158:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:159:0x02af  */
    /* JADX WARN: Code duplicated, block: B:161:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:163:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:164:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:166:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:168:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:170:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:172:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:174:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:175:0x0309  */
    /* JADX WARN: Code duplicated, block: B:178:0x031a  */
    /* JADX WARN: Code duplicated, block: B:181:0x0323  */
    /* JADX WARN: Code duplicated, block: B:182:0x0325  */
    /* JADX WARN: Code duplicated, block: B:185:0x032e  */
    /* JADX WARN: Code duplicated, block: B:186:0x0330  */
    /* JADX WARN: Code duplicated, block: B:189:0x0339  */
    /* JADX WARN: Code duplicated, block: B:193:0x0343  */
    /* JADX WARN: Code duplicated, block: B:194:0x0348  */
    /* JADX WARN: Code duplicated, block: B:195:0x034d  */
    /* JADX WARN: Code duplicated, block: B:197:0x0360  */
    /* JADX WARN: Code duplicated, block: B:237:0x033d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x00a7  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Instruction removed from duplicated block: B:174:0x02f1, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p924w4.InterfaceC24308n
    /* JADX INFO: renamed from: b */
    public final void mo182b(byte[] bArr, int i10, int i11, InterfaceC24308n.b bVar, InterfaceC0540o<C24297c> interfaceC0540o) {
        int i12;
        int i13;
        C1272d c1272dM2230d;
        String strTrim;
        int i14;
        int i15;
        String string;
        int i16;
        Matcher matcher;
        String strGroup;
        byte b10;
        boolean z10;
        C1275g c1275g = this;
        int i17 = 2;
        int i18 = 0;
        int i19 = -1;
        int i20 = 1;
        C0497K c0497k = c1275g.f3883a;
        c0497k.m881L(bArr, i10 + i11);
        c0497k.m883N(i10);
        ArrayList arrayList = new ArrayList();
        try {
            C1276h.m2238d(c0497k);
            while (!TextUtils.isEmpty(c0497k.m895n(StandardCharsets.UTF_8))) {
            }
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                int i21 = i18;
                int i22 = i19;
                while (i22 == i19) {
                    i21 = c0497k.f1632b;
                    String strM895n = c0497k.m895n(StandardCharsets.UTF_8);
                    if (strM895n == null) {
                        i22 = i18;
                    } else if ("STYLE".equals(strM895n)) {
                        i22 = i17;
                    } else {
                        i22 = strM895n.startsWith("NOTE") ? i20 : 3;
                    }
                }
                c0497k.m883N(i21);
                if (i22 == 0) {
                    C24300f.m30520b(new C1278j(arrayList2), bVar, interfaceC0540o);
                    return;
                }
                if (i22 == i20) {
                    while (!TextUtils.isEmpty(c0497k.m895n(StandardCharsets.UTF_8))) {
                    }
                } else {
                    if (i22 != i17) {
                        i12 = i17;
                        i13 = i20;
                        if (i22 == 3) {
                            Pattern pattern = C1274f.f3859a;
                            Charset charset = StandardCharsets.UTF_8;
                            String strM895n2 = c0497k.m895n(charset);
                            if (strM895n2 == null) {
                                c1272dM2230d = null;
                            } else {
                                Pattern pattern2 = C1274f.f3859a;
                                Matcher matcher2 = pattern2.matcher(strM895n2);
                                if (matcher2.matches()) {
                                    c1272dM2230d = C1274f.m2230d(null, matcher2, c0497k, arrayList);
                                } else {
                                    c1272dM2230d = null;
                                    String strM895n3 = c0497k.m895n(charset);
                                    if (strM895n3 != null) {
                                        Matcher matcher3 = pattern2.matcher(strM895n3);
                                        if (matcher3.matches()) {
                                            c1272dM2230d = C1274f.m2230d(strM895n2.trim(), matcher3, c0497k, arrayList);
                                        }
                                    }
                                }
                            }
                            if (c1272dM2230d != null) {
                                arrayList2.add(c1272dM2230d);
                            }
                        }
                    } else {
                        if (!arrayList2.isEmpty()) {
                            throw new IllegalArgumentException("A style block was found after the first cue.");
                        }
                        c0497k.m895n(StandardCharsets.UTF_8);
                        C1270b c1270b = c1275g.f3884b;
                        StringBuilder sb2 = c1270b.f3838b;
                        sb2.setLength(i18);
                        int i23 = c0497k.f1632b;
                        while (!TextUtils.isEmpty(c0497k.m895n(StandardCharsets.UTF_8))) {
                        }
                        byte[] bArr2 = c0497k.f1631a;
                        int i24 = c0497k.f1632b;
                        C0497K c0497k2 = c1270b.f3837a;
                        c0497k2.m881L(bArr2, i24);
                        c0497k2.m883N(i23);
                        ArrayList arrayList3 = new ArrayList();
                        while (true) {
                            C1270b.m2225c(c0497k2);
                            if (c0497k2.m885a() >= 5 && "::cue".equals(c0497k2.m906y(5, StandardCharsets.UTF_8))) {
                                int i25 = c0497k2.f1632b;
                                String strM2224b = C1270b.m2224b(c0497k2, sb2);
                                if (strM2224b == null) {
                                    strTrim = null;
                                } else if ("{".equals(strM2224b)) {
                                    c0497k2.m883N(i25);
                                    strTrim = "";
                                } else {
                                    if ("(".equals(strM2224b)) {
                                        int i26 = c0497k2.f1632b;
                                        int i27 = c0497k2.f1633c;
                                        int i28 = i18;
                                        while (i26 < i27 && i28 == 0) {
                                            int i29 = i26 + 1;
                                            int i30 = ((char) c0497k2.f1631a[i26]) == ')' ? i20 : i18;
                                            i26 = i29;
                                            i28 = i30;
                                        }
                                        strTrim = c0497k2.m906y((i26 + i19) - c0497k2.f1632b, StandardCharsets.UTF_8).trim();
                                    } else {
                                        strTrim = null;
                                    }
                                    if (!")".equals(C1270b.m2224b(c0497k2, sb2))) {
                                        strTrim = null;
                                    }
                                }
                            } else {
                                strTrim = null;
                            }
                            if (strTrim != null && "{".equals(C1270b.m2224b(c0497k2, sb2))) {
                                C1271c c1271c = new C1271c();
                                if (!strTrim.isEmpty()) {
                                    int iIndexOf = strTrim.indexOf(91);
                                    if (iIndexOf != i19) {
                                        Matcher matcher4 = C1270b.f3835c.matcher(strTrim.substring(iIndexOf));
                                        if (matcher4.matches()) {
                                            String strGroup2 = matcher4.group(i20);
                                            strGroup2.getClass();
                                            c1271c.f3842d = strGroup2;
                                        }
                                        strTrim = strTrim.substring(i18, iIndexOf);
                                    }
                                    int i31 = C0519d0.f1713a;
                                    String[] strArrSplit = strTrim.split("\\.", i19);
                                    String str = strArrSplit[i18];
                                    int iIndexOf2 = str.indexOf(35);
                                    if (iIndexOf2 != i19) {
                                        c1271c.f3840b = str.substring(i18, iIndexOf2);
                                        c1271c.f3839a = str.substring(iIndexOf2 + i20);
                                    } else {
                                        c1271c.f3840b = str;
                                    }
                                    if (strArrSplit.length > i20) {
                                        int length = strArrSplit.length;
                                        C1255m.m2200n(length <= strArrSplit.length ? i20 : i18);
                                        c1271c.f3841c = new HashSet(Arrays.asList((String[]) Arrays.copyOfRange(strArrSplit, i20, length)));
                                    }
                                }
                                int i32 = i18;
                                String strM2224b2 = null;
                                while (i32 == 0) {
                                    int i33 = c0497k2.f1632b;
                                    strM2224b2 = C1270b.m2224b(c0497k2, sb2);
                                    int i34 = (strM2224b2 == null || "}".equals(strM2224b2)) ? i20 : i18;
                                    if (i34 == 0) {
                                        c0497k2.m883N(i33);
                                        C1270b.m2225c(c0497k2);
                                        String strM2223a = C1270b.m2223a(c0497k2, sb2);
                                        if (!strM2223a.isEmpty() && ":".equals(C1270b.m2224b(c0497k2, sb2))) {
                                            C1270b.m2225c(c0497k2);
                                            StringBuilder sb3 = new StringBuilder();
                                            boolean z11 = false;
                                            while (true) {
                                                if (z11) {
                                                    string = sb3.toString();
                                                } else {
                                                    int i35 = c0497k2.f1632b;
                                                    String strM2224b3 = C1270b.m2224b(c0497k2, sb2);
                                                    if (strM2224b3 == null) {
                                                        string = null;
                                                    } else if ("}".equals(strM2224b3) || ";".equals(strM2224b3)) {
                                                        c0497k2.m883N(i35);
                                                        z11 = true;
                                                    } else {
                                                        sb3.append(strM2224b3);
                                                    }
                                                }
                                            }
                                            if (string == null || string.isEmpty()) {
                                                i15 = 1;
                                                i14 = 2;
                                            } else {
                                                int i36 = c0497k2.f1632b;
                                                String strM2224b4 = C1270b.m2224b(c0497k2, sb2);
                                                if (";".equals(strM2224b4)) {
                                                    if (TtmlNode.ATTR_TTS_COLOR.equals(strM2223a)) {
                                                        i16 = 1;
                                                        c1271c.f3844f = C0536m.m1034a(string, true);
                                                        c1271c.f3845g = true;
                                                    } else {
                                                        i16 = 1;
                                                        if ("background-color".equals(strM2223a)) {
                                                            c1271c.f3846h = C0536m.m1034a(string, true);
                                                            c1271c.f3847i = true;
                                                        } else if ("ruby-position".equals(strM2223a)) {
                                                            if ("text-combine-upright".equals(strM2223a)) {
                                                                if ("all".equals(string)) {
                                                                    z10 = true;
                                                                } else {
                                                                    z10 = true;
                                                                }
                                                                c1271c.f3855q = z10;
                                                            } else if ("text-decoration".equals(strM2223a)) {
                                                                if (TtmlNode.UNDERLINE.equals(string)) {
                                                                    i16 = 1;
                                                                    c1271c.f3849k = 1;
                                                                }
                                                                i14 = 2;
                                                            } else if ("font-family".equals(strM2223a)) {
                                                                c1271c.f3843e = C1443i.m2492l(string);
                                                            } else if (!"font-weight".equals(strM2223a)) {
                                                                if (TtmlNode.BOLD.equals(string)) {
                                                                    i16 = 1;
                                                                    c1271c.f3850l = 1;
                                                                }
                                                                i14 = 2;
                                                            } else {
                                                                i16 = 1;
                                                                if ("font-style".equals(strM2223a)) {
                                                                    if (TtmlNode.ITALIC.equals(string)) {
                                                                        c1271c.f3851m = 1;
                                                                    }
                                                                } else if ("font-size".equals(strM2223a)) {
                                                                    matcher = C1270b.f3836d.matcher(C1443i.m2492l(string));
                                                                    if (matcher.matches()) {
                                                                        strGroup = matcher.group(2);
                                                                        strGroup.getClass();
                                                                        switch (strGroup.hashCode()) {
                                                                            case 37:
                                                                                if (!strGroup.equals("%")) {
                                                                                    b10 = 0;
                                                                                }
                                                                                switch (b10) {
                                                                                    case 0:
                                                                                        i15 = 1;
                                                                                        i14 = 2;
                                                                                        c1271c.f3852n = 3;
                                                                                        break;
                                                                                    case 1:
                                                                                        i15 = 1;
                                                                                        i14 = 2;
                                                                                        c1271c.f3852n = 2;
                                                                                        break;
                                                                                    case 2:
                                                                                        i15 = 1;
                                                                                        c1271c.f3852n = 1;
                                                                                        i14 = 2;
                                                                                        break;
                                                                                    default:
                                                                                        throw new IllegalStateException();
                                                                                }
                                                                                String strGroup3 = matcher.group(i15);
                                                                                strGroup3.getClass();
                                                                                c1271c.f3853o = Float.parseFloat(strGroup3);
                                                                                break;
                                                                            case 3240:
                                                                                if (!strGroup.equals("em")) {
                                                                                    b10 = 1;
                                                                                }
                                                                                switch (b10) {
                                                                                    case 0:
                                                                                        i15 = 1;
                                                                                        i14 = 2;
                                                                                        c1271c.f3852n = 3;
                                                                                        break;
                                                                                    case 1:
                                                                                        i15 = 1;
                                                                                        i14 = 2;
                                                                                        c1271c.f3852n = 2;
                                                                                        break;
                                                                                    case 2:
                                                                                        i15 = 1;
                                                                                        c1271c.f3852n = 1;
                                                                                        i14 = 2;
                                                                                        break;
                                                                                    default:
                                                                                        throw new IllegalStateException();
                                                                                }
                                                                                String strGroup4 = matcher.group(i15);
                                                                                strGroup4.getClass();
                                                                                c1271c.f3853o = Float.parseFloat(strGroup4);
                                                                                break;
                                                                            case 3592:
                                                                                if (!strGroup.equals("px")) {
                                                                                    b10 = 2;
                                                                                }
                                                                                switch (b10) {
                                                                                    case 0:
                                                                                        i15 = 1;
                                                                                        i14 = 2;
                                                                                        c1271c.f3852n = 3;
                                                                                        break;
                                                                                    case 1:
                                                                                        i15 = 1;
                                                                                        i14 = 2;
                                                                                        c1271c.f3852n = 2;
                                                                                        break;
                                                                                    case 2:
                                                                                        i15 = 1;
                                                                                        c1271c.f3852n = 1;
                                                                                        i14 = 2;
                                                                                        break;
                                                                                    default:
                                                                                        throw new IllegalStateException();
                                                                                }
                                                                                String strGroup5 = matcher.group(i15);
                                                                                strGroup5.getClass();
                                                                                c1271c.f3853o = Float.parseFloat(strGroup5);
                                                                                break;
                                                                        }
                                                                        b10 = -1;
                                                                        switch (b10) {
                                                                            case 0:
                                                                                i15 = 1;
                                                                                i14 = 2;
                                                                                c1271c.f3852n = 3;
                                                                                break;
                                                                            case 1:
                                                                                i15 = 1;
                                                                                i14 = 2;
                                                                                c1271c.f3852n = 2;
                                                                                break;
                                                                            case 2:
                                                                                i15 = 1;
                                                                                c1271c.f3852n = 1;
                                                                                i14 = 2;
                                                                                break;
                                                                            default:
                                                                                throw new IllegalStateException();
                                                                        }
                                                                        String strGroup6 = matcher.group(i15);
                                                                        strGroup6.getClass();
                                                                        c1271c.f3853o = Float.parseFloat(strGroup6);
                                                                    } else {
                                                                        C0550x.m1062g("Invalid font-size: '" + string + "'.");
                                                                    }
                                                                }
                                                            }
                                                            i15 = 1;
                                                            i14 = 2;
                                                        } else if ("over".equals(string)) {
                                                            c1271c.f3854p = 1;
                                                        } else if ("under".equals(string)) {
                                                            c1271c.f3854p = 2;
                                                            i14 = 2;
                                                            i15 = 1;
                                                        } else {
                                                            i15 = 1;
                                                            i14 = 2;
                                                        }
                                                    }
                                                    i15 = i16;
                                                    i14 = 2;
                                                } else {
                                                    if ("}".equals(strM2224b4)) {
                                                        c0497k2.m883N(i36);
                                                        if (TtmlNode.ATTR_TTS_COLOR.equals(strM2223a)) {
                                                            i16 = 1;
                                                            c1271c.f3844f = C0536m.m1034a(string, true);
                                                            c1271c.f3845g = true;
                                                        } else {
                                                            i16 = 1;
                                                            if ("background-color".equals(strM2223a)) {
                                                                c1271c.f3846h = C0536m.m1034a(string, true);
                                                                c1271c.f3847i = true;
                                                            } else if ("ruby-position".equals(strM2223a)) {
                                                                if ("text-combine-upright".equals(strM2223a)) {
                                                                    if ("all".equals(string) || string.startsWith("digits")) {
                                                                        z10 = true;
                                                                    } else {
                                                                        z10 = false;
                                                                    }
                                                                    c1271c.f3855q = z10;
                                                                } else if ("text-decoration".equals(strM2223a)) {
                                                                    if (TtmlNode.UNDERLINE.equals(string)) {
                                                                        i16 = 1;
                                                                        c1271c.f3849k = 1;
                                                                    }
                                                                } else if ("font-family".equals(strM2223a)) {
                                                                    c1271c.f3843e = C1443i.m2492l(string);
                                                                } else if (!"font-weight".equals(strM2223a)) {
                                                                    i16 = 1;
                                                                    if ("font-style".equals(strM2223a)) {
                                                                        if (TtmlNode.ITALIC.equals(string)) {
                                                                            c1271c.f3851m = 1;
                                                                        }
                                                                    } else if ("font-size".equals(strM2223a)) {
                                                                        matcher = C1270b.f3836d.matcher(C1443i.m2492l(string));
                                                                        if (matcher.matches()) {
                                                                            C0550x.m1062g("Invalid font-size: '" + string + "'.");
                                                                        } else {
                                                                            strGroup = matcher.group(2);
                                                                            strGroup.getClass();
                                                                            switch (strGroup.hashCode()) {
                                                                                case 37:
                                                                                    if (!strGroup.equals("%")) {
                                                                                        b10 = 0;
                                                                                    }
                                                                                    switch (b10) {
                                                                                        case 0:
                                                                                            i15 = 1;
                                                                                            i14 = 2;
                                                                                            c1271c.f3852n = 3;
                                                                                            break;
                                                                                        case 1:
                                                                                            i15 = 1;
                                                                                            i14 = 2;
                                                                                            c1271c.f3852n = 2;
                                                                                            break;
                                                                                        case 2:
                                                                                            i15 = 1;
                                                                                            c1271c.f3852n = 1;
                                                                                            i14 = 2;
                                                                                            break;
                                                                                        default:
                                                                                            throw new IllegalStateException();
                                                                                    }
                                                                                    String strGroup7 = matcher.group(i15);
                                                                                    strGroup7.getClass();
                                                                                    c1271c.f3853o = Float.parseFloat(strGroup7);
                                                                                    break;
                                                                                case 3240:
                                                                                    if (!strGroup.equals("em")) {
                                                                                        b10 = 1;
                                                                                    }
                                                                                    switch (b10) {
                                                                                        case 0:
                                                                                            i15 = 1;
                                                                                            i14 = 2;
                                                                                            c1271c.f3852n = 3;
                                                                                            break;
                                                                                        case 1:
                                                                                            i15 = 1;
                                                                                            i14 = 2;
                                                                                            c1271c.f3852n = 2;
                                                                                            break;
                                                                                        case 2:
                                                                                            i15 = 1;
                                                                                            c1271c.f3852n = 1;
                                                                                            i14 = 2;
                                                                                            break;
                                                                                        default:
                                                                                            throw new IllegalStateException();
                                                                                    }
                                                                                    String strGroup8 = matcher.group(i15);
                                                                                    strGroup8.getClass();
                                                                                    c1271c.f3853o = Float.parseFloat(strGroup8);
                                                                                    break;
                                                                                case 3592:
                                                                                    if (!strGroup.equals("px")) {
                                                                                        b10 = 2;
                                                                                    }
                                                                                    switch (b10) {
                                                                                        case 0:
                                                                                            i15 = 1;
                                                                                            i14 = 2;
                                                                                            c1271c.f3852n = 3;
                                                                                            break;
                                                                                        case 1:
                                                                                            i15 = 1;
                                                                                            i14 = 2;
                                                                                            c1271c.f3852n = 2;
                                                                                            break;
                                                                                        case 2:
                                                                                            i15 = 1;
                                                                                            c1271c.f3852n = 1;
                                                                                            i14 = 2;
                                                                                            break;
                                                                                        default:
                                                                                            throw new IllegalStateException();
                                                                                    }
                                                                                    String strGroup9 = matcher.group(i15);
                                                                                    strGroup9.getClass();
                                                                                    c1271c.f3853o = Float.parseFloat(strGroup9);
                                                                                    break;
                                                                            }
                                                                            b10 = -1;
                                                                            switch (b10) {
                                                                                case 0:
                                                                                    i15 = 1;
                                                                                    i14 = 2;
                                                                                    c1271c.f3852n = 3;
                                                                                    break;
                                                                                case 1:
                                                                                    i15 = 1;
                                                                                    i14 = 2;
                                                                                    c1271c.f3852n = 2;
                                                                                    break;
                                                                                case 2:
                                                                                    i15 = 1;
                                                                                    c1271c.f3852n = 1;
                                                                                    i14 = 2;
                                                                                    break;
                                                                                default:
                                                                                    throw new IllegalStateException();
                                                                            }
                                                                            String strGroup10 = matcher.group(i15);
                                                                            strGroup10.getClass();
                                                                            c1271c.f3853o = Float.parseFloat(strGroup10);
                                                                        }
                                                                    }
                                                                } else if (TtmlNode.BOLD.equals(string)) {
                                                                    i16 = 1;
                                                                    c1271c.f3850l = 1;
                                                                }
                                                                i15 = 1;
                                                            } else if ("over".equals(string)) {
                                                                c1271c.f3854p = 1;
                                                            } else if ("under".equals(string)) {
                                                                c1271c.f3854p = 2;
                                                                i14 = 2;
                                                                i15 = 1;
                                                            } else {
                                                                i15 = 1;
                                                            }
                                                        }
                                                        i15 = i16;
                                                    } else {
                                                        i15 = 1;
                                                    }
                                                    i14 = 2;
                                                }
                                            }
                                        } else {
                                            i14 = i17;
                                            i15 = i20;
                                        }
                                    } else {
                                        i14 = i17;
                                        i15 = i20;
                                    }
                                    i20 = i15;
                                    i17 = i14;
                                    i32 = i34;
                                    i18 = 0;
                                }
                                int i37 = i17;
                                int i38 = i20;
                                if ("}".equals(strM2224b2)) {
                                    arrayList3.add(c1271c);
                                }
                                i20 = i38;
                                i17 = i37;
                                i18 = 0;
                                i19 = -1;
                            }
                        }
                        i12 = i17;
                        i13 = i20;
                        arrayList.addAll(arrayList3);
                    }
                    i20 = i13;
                    i17 = i12;
                    i18 = 0;
                    i19 = -1;
                    c1275g = this;
                }
            }
        } catch (C25701B e10) {
            throw new IllegalArgumentException(e10);
        }
    }
}
