package F4;

import C3.C0995m;
import C3.C1005x;
import C3.InterfaceC0997o;
import C3.K;
import C3.d0;
import F3.m;
import android.text.TextUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p450w4.n;
import p509z3.B;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final K f3870a = new K();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f3871b = new b();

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
    @Override // p450w4.n
    public final void b(byte[] bArr, int i10, int i11, n.b bVar, InterfaceC0997o<p450w4.c> interfaceC0997o) {
        int i12;
        int i13;
        d dVarD;
        String strTrim;
        int i14;
        int i15;
        String string;
        int i16;
        Matcher matcher;
        String strGroup;
        byte b10;
        boolean z10;
        g gVar = this;
        int i17 = 2;
        int i18 = 0;
        int i19 = -1;
        int i20 = 1;
        K k10 = gVar.f3870a;
        k10.L(bArr, i10 + i11);
        k10.N(i10);
        ArrayList arrayList = new ArrayList();
        try {
            h.d(k10);
            while (!TextUtils.isEmpty(k10.n(StandardCharsets.UTF_8))) {
            }
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                int i21 = i18;
                int i22 = i19;
                while (i22 == i19) {
                    i21 = k10.f1639b;
                    String strN = k10.n(StandardCharsets.UTF_8);
                    if (strN == null) {
                        i22 = i18;
                    } else if ("STYLE".equals(strN)) {
                        i22 = i17;
                    } else {
                        i22 = strN.startsWith("NOTE") ? i20 : 3;
                    }
                }
                k10.N(i21);
                if (i22 == 0) {
                    p450w4.f.b(new j(arrayList2), bVar, interfaceC0997o);
                    return;
                }
                if (i22 == i20) {
                    while (!TextUtils.isEmpty(k10.n(StandardCharsets.UTF_8))) {
                    }
                } else {
                    if (i22 != i17) {
                        i12 = i17;
                        i13 = i20;
                        if (i22 == 3) {
                            Pattern pattern = f.f3846a;
                            Charset charset = StandardCharsets.UTF_8;
                            String strN2 = k10.n(charset);
                            if (strN2 == null) {
                                dVarD = null;
                            } else {
                                Pattern pattern2 = f.f3846a;
                                Matcher matcher2 = pattern2.matcher(strN2);
                                if (matcher2.matches()) {
                                    dVarD = f.d(null, matcher2, k10, arrayList);
                                } else {
                                    dVarD = null;
                                    String strN3 = k10.n(charset);
                                    if (strN3 != null) {
                                        Matcher matcher3 = pattern2.matcher(strN3);
                                        if (matcher3.matches()) {
                                            dVarD = f.d(strN2.trim(), matcher3, k10, arrayList);
                                        }
                                    }
                                }
                            }
                            if (dVarD != null) {
                                arrayList2.add(dVarD);
                            }
                        }
                    } else {
                        if (!arrayList2.isEmpty()) {
                            throw new IllegalArgumentException("A style block was found after the first cue.");
                        }
                        k10.n(StandardCharsets.UTF_8);
                        b bVar2 = gVar.f3871b;
                        StringBuilder sb2 = bVar2.f3826b;
                        sb2.setLength(i18);
                        int i23 = k10.f1639b;
                        while (!TextUtils.isEmpty(k10.n(StandardCharsets.UTF_8))) {
                        }
                        byte[] bArr2 = k10.f1638a;
                        int i24 = k10.f1639b;
                        K k11 = bVar2.f3825a;
                        k11.L(bArr2, i24);
                        k11.N(i23);
                        ArrayList arrayList3 = new ArrayList();
                        while (true) {
                            b.c(k11);
                            if (k11.a() >= 5 && "::cue".equals(k11.y(5, StandardCharsets.UTF_8))) {
                                int i25 = k11.f1639b;
                                String strB = b.b(k11, sb2);
                                if (strB == null) {
                                    strTrim = null;
                                } else if ("{".equals(strB)) {
                                    k11.N(i25);
                                    strTrim = "";
                                } else {
                                    if ("(".equals(strB)) {
                                        int i26 = k11.f1639b;
                                        int i27 = k11.f1640c;
                                        int i28 = i18;
                                        while (i26 < i27 && i28 == 0) {
                                            int i29 = i26 + 1;
                                            int i30 = ((char) k11.f1638a[i26]) == ')' ? i20 : i18;
                                            i26 = i29;
                                            i28 = i30;
                                        }
                                        strTrim = k11.y((i26 + i19) - k11.f1639b, StandardCharsets.UTF_8).trim();
                                    } else {
                                        strTrim = null;
                                    }
                                    if (!")".equals(b.b(k11, sb2))) {
                                        strTrim = null;
                                    }
                                }
                            } else {
                                strTrim = null;
                            }
                            if (strTrim != null && "{".equals(b.b(k11, sb2))) {
                                c cVar = new c();
                                if (!strTrim.isEmpty()) {
                                    int iIndexOf = strTrim.indexOf(91);
                                    if (iIndexOf != i19) {
                                        Matcher matcher4 = b.f3823c.matcher(strTrim.substring(iIndexOf));
                                        if (matcher4.matches()) {
                                            String strGroup2 = matcher4.group(i20);
                                            strGroup2.getClass();
                                            cVar.f3830d = strGroup2;
                                        }
                                        strTrim = strTrim.substring(i18, iIndexOf);
                                    }
                                    int i31 = d0.f1720a;
                                    String[] strArrSplit = strTrim.split("\\.", i19);
                                    String str = strArrSplit[i18];
                                    int iIndexOf2 = str.indexOf(35);
                                    if (iIndexOf2 != i19) {
                                        cVar.f3828b = str.substring(i18, iIndexOf2);
                                        cVar.f3827a = str.substring(iIndexOf2 + i20);
                                    } else {
                                        cVar.f3828b = str;
                                    }
                                    if (strArrSplit.length > i20) {
                                        int length = strArrSplit.length;
                                        m.n(length <= strArrSplit.length ? i20 : i18);
                                        cVar.f3829c = new HashSet(Arrays.asList((String[]) Arrays.copyOfRange(strArrSplit, i20, length)));
                                    }
                                }
                                int i32 = i18;
                                String strB2 = null;
                                while (i32 == 0) {
                                    int i33 = k11.f1639b;
                                    strB2 = b.b(k11, sb2);
                                    int i34 = (strB2 == null || "}".equals(strB2)) ? i20 : i18;
                                    if (i34 == 0) {
                                        k11.N(i33);
                                        b.c(k11);
                                        String strA = b.a(k11, sb2);
                                        if (!strA.isEmpty() && ":".equals(b.b(k11, sb2))) {
                                            b.c(k11);
                                            StringBuilder sb3 = new StringBuilder();
                                            boolean z11 = false;
                                            while (true) {
                                                if (z11) {
                                                    string = sb3.toString();
                                                } else {
                                                    int i35 = k11.f1639b;
                                                    String strB3 = b.b(k11, sb2);
                                                    if (strB3 == null) {
                                                        string = null;
                                                    } else if ("}".equals(strB3) || ";".equals(strB3)) {
                                                        k11.N(i35);
                                                        z11 = true;
                                                    } else {
                                                        sb3.append(strB3);
                                                    }
                                                }
                                            }
                                            if (string == null || string.isEmpty()) {
                                                i15 = 1;
                                                i14 = 2;
                                            } else {
                                                int i36 = k11.f1639b;
                                                String strB4 = b.b(k11, sb2);
                                                if (";".equals(strB4)) {
                                                    if (TtmlNode.ATTR_TTS_COLOR.equals(strA)) {
                                                        i16 = 1;
                                                        cVar.f3832f = C0995m.a(string, true);
                                                        cVar.f3833g = true;
                                                    } else {
                                                        i16 = 1;
                                                        if ("background-color".equals(strA)) {
                                                            cVar.f3834h = C0995m.a(string, true);
                                                            cVar.f3835i = true;
                                                        } else if ("ruby-position".equals(strA)) {
                                                            if ("text-combine-upright".equals(strA)) {
                                                                if ("all".equals(string)) {
                                                                    z10 = true;
                                                                } else {
                                                                    z10 = true;
                                                                }
                                                                cVar.f3842q = z10;
                                                            } else if ("text-decoration".equals(strA)) {
                                                                if (TtmlNode.UNDERLINE.equals(string)) {
                                                                    i16 = 1;
                                                                    cVar.f3837k = 1;
                                                                }
                                                                i14 = 2;
                                                            } else if ("font-family".equals(strA)) {
                                                                cVar.f3831e = Fi.i.l(string);
                                                            } else if (!"font-weight".equals(strA)) {
                                                                if (TtmlNode.BOLD.equals(string)) {
                                                                    i16 = 1;
                                                                    cVar.l = 1;
                                                                }
                                                                i14 = 2;
                                                            } else {
                                                                i16 = 1;
                                                                if ("font-style".equals(strA)) {
                                                                    if (TtmlNode.ITALIC.equals(string)) {
                                                                        cVar.f3838m = 1;
                                                                    }
                                                                } else if ("font-size".equals(strA)) {
                                                                    matcher = b.f3824d.matcher(Fi.i.l(string));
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
                                                                                        cVar.f3839n = 3;
                                                                                        break;
                                                                                    case 1:
                                                                                        i15 = 1;
                                                                                        i14 = 2;
                                                                                        cVar.f3839n = 2;
                                                                                        break;
                                                                                    case 2:
                                                                                        i15 = 1;
                                                                                        cVar.f3839n = 1;
                                                                                        i14 = 2;
                                                                                        break;
                                                                                    default:
                                                                                        throw new IllegalStateException();
                                                                                }
                                                                                String strGroup3 = matcher.group(i15);
                                                                                strGroup3.getClass();
                                                                                cVar.f3840o = Float.parseFloat(strGroup3);
                                                                                break;
                                                                            case 3240:
                                                                                if (!strGroup.equals("em")) {
                                                                                    b10 = 1;
                                                                                }
                                                                                switch (b10) {
                                                                                    case 0:
                                                                                        i15 = 1;
                                                                                        i14 = 2;
                                                                                        cVar.f3839n = 3;
                                                                                        break;
                                                                                    case 1:
                                                                                        i15 = 1;
                                                                                        i14 = 2;
                                                                                        cVar.f3839n = 2;
                                                                                        break;
                                                                                    case 2:
                                                                                        i15 = 1;
                                                                                        cVar.f3839n = 1;
                                                                                        i14 = 2;
                                                                                        break;
                                                                                    default:
                                                                                        throw new IllegalStateException();
                                                                                }
                                                                                String strGroup4 = matcher.group(i15);
                                                                                strGroup4.getClass();
                                                                                cVar.f3840o = Float.parseFloat(strGroup4);
                                                                                break;
                                                                            case 3592:
                                                                                if (!strGroup.equals("px")) {
                                                                                    b10 = 2;
                                                                                }
                                                                                switch (b10) {
                                                                                    case 0:
                                                                                        i15 = 1;
                                                                                        i14 = 2;
                                                                                        cVar.f3839n = 3;
                                                                                        break;
                                                                                    case 1:
                                                                                        i15 = 1;
                                                                                        i14 = 2;
                                                                                        cVar.f3839n = 2;
                                                                                        break;
                                                                                    case 2:
                                                                                        i15 = 1;
                                                                                        cVar.f3839n = 1;
                                                                                        i14 = 2;
                                                                                        break;
                                                                                    default:
                                                                                        throw new IllegalStateException();
                                                                                }
                                                                                String strGroup5 = matcher.group(i15);
                                                                                strGroup5.getClass();
                                                                                cVar.f3840o = Float.parseFloat(strGroup5);
                                                                                break;
                                                                        }
                                                                        b10 = -1;
                                                                        switch (b10) {
                                                                            case 0:
                                                                                i15 = 1;
                                                                                i14 = 2;
                                                                                cVar.f3839n = 3;
                                                                                break;
                                                                            case 1:
                                                                                i15 = 1;
                                                                                i14 = 2;
                                                                                cVar.f3839n = 2;
                                                                                break;
                                                                            case 2:
                                                                                i15 = 1;
                                                                                cVar.f3839n = 1;
                                                                                i14 = 2;
                                                                                break;
                                                                            default:
                                                                                throw new IllegalStateException();
                                                                        }
                                                                        String strGroup6 = matcher.group(i15);
                                                                        strGroup6.getClass();
                                                                        cVar.f3840o = Float.parseFloat(strGroup6);
                                                                    } else {
                                                                        C1005x.g("Invalid font-size: '" + string + "'.");
                                                                    }
                                                                }
                                                            }
                                                            i15 = 1;
                                                            i14 = 2;
                                                        } else if ("over".equals(string)) {
                                                            cVar.f3841p = 1;
                                                        } else if ("under".equals(string)) {
                                                            cVar.f3841p = 2;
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
                                                    if ("}".equals(strB4)) {
                                                        k11.N(i36);
                                                        if (TtmlNode.ATTR_TTS_COLOR.equals(strA)) {
                                                            i16 = 1;
                                                            cVar.f3832f = C0995m.a(string, true);
                                                            cVar.f3833g = true;
                                                        } else {
                                                            i16 = 1;
                                                            if ("background-color".equals(strA)) {
                                                                cVar.f3834h = C0995m.a(string, true);
                                                                cVar.f3835i = true;
                                                            } else if ("ruby-position".equals(strA)) {
                                                                if ("text-combine-upright".equals(strA)) {
                                                                    if ("all".equals(string) || string.startsWith("digits")) {
                                                                        z10 = true;
                                                                    } else {
                                                                        z10 = false;
                                                                    }
                                                                    cVar.f3842q = z10;
                                                                } else if ("text-decoration".equals(strA)) {
                                                                    if (TtmlNode.UNDERLINE.equals(string)) {
                                                                        i16 = 1;
                                                                        cVar.f3837k = 1;
                                                                    }
                                                                } else if ("font-family".equals(strA)) {
                                                                    cVar.f3831e = Fi.i.l(string);
                                                                } else if (!"font-weight".equals(strA)) {
                                                                    i16 = 1;
                                                                    if ("font-style".equals(strA)) {
                                                                        if (TtmlNode.ITALIC.equals(string)) {
                                                                            cVar.f3838m = 1;
                                                                        }
                                                                    } else if ("font-size".equals(strA)) {
                                                                        matcher = b.f3824d.matcher(Fi.i.l(string));
                                                                        if (matcher.matches()) {
                                                                            C1005x.g("Invalid font-size: '" + string + "'.");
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
                                                                                            cVar.f3839n = 3;
                                                                                            break;
                                                                                        case 1:
                                                                                            i15 = 1;
                                                                                            i14 = 2;
                                                                                            cVar.f3839n = 2;
                                                                                            break;
                                                                                        case 2:
                                                                                            i15 = 1;
                                                                                            cVar.f3839n = 1;
                                                                                            i14 = 2;
                                                                                            break;
                                                                                        default:
                                                                                            throw new IllegalStateException();
                                                                                    }
                                                                                    String strGroup7 = matcher.group(i15);
                                                                                    strGroup7.getClass();
                                                                                    cVar.f3840o = Float.parseFloat(strGroup7);
                                                                                    break;
                                                                                case 3240:
                                                                                    if (!strGroup.equals("em")) {
                                                                                        b10 = 1;
                                                                                    }
                                                                                    switch (b10) {
                                                                                        case 0:
                                                                                            i15 = 1;
                                                                                            i14 = 2;
                                                                                            cVar.f3839n = 3;
                                                                                            break;
                                                                                        case 1:
                                                                                            i15 = 1;
                                                                                            i14 = 2;
                                                                                            cVar.f3839n = 2;
                                                                                            break;
                                                                                        case 2:
                                                                                            i15 = 1;
                                                                                            cVar.f3839n = 1;
                                                                                            i14 = 2;
                                                                                            break;
                                                                                        default:
                                                                                            throw new IllegalStateException();
                                                                                    }
                                                                                    String strGroup8 = matcher.group(i15);
                                                                                    strGroup8.getClass();
                                                                                    cVar.f3840o = Float.parseFloat(strGroup8);
                                                                                    break;
                                                                                case 3592:
                                                                                    if (!strGroup.equals("px")) {
                                                                                        b10 = 2;
                                                                                    }
                                                                                    switch (b10) {
                                                                                        case 0:
                                                                                            i15 = 1;
                                                                                            i14 = 2;
                                                                                            cVar.f3839n = 3;
                                                                                            break;
                                                                                        case 1:
                                                                                            i15 = 1;
                                                                                            i14 = 2;
                                                                                            cVar.f3839n = 2;
                                                                                            break;
                                                                                        case 2:
                                                                                            i15 = 1;
                                                                                            cVar.f3839n = 1;
                                                                                            i14 = 2;
                                                                                            break;
                                                                                        default:
                                                                                            throw new IllegalStateException();
                                                                                    }
                                                                                    String strGroup9 = matcher.group(i15);
                                                                                    strGroup9.getClass();
                                                                                    cVar.f3840o = Float.parseFloat(strGroup9);
                                                                                    break;
                                                                            }
                                                                            b10 = -1;
                                                                            switch (b10) {
                                                                                case 0:
                                                                                    i15 = 1;
                                                                                    i14 = 2;
                                                                                    cVar.f3839n = 3;
                                                                                    break;
                                                                                case 1:
                                                                                    i15 = 1;
                                                                                    i14 = 2;
                                                                                    cVar.f3839n = 2;
                                                                                    break;
                                                                                case 2:
                                                                                    i15 = 1;
                                                                                    cVar.f3839n = 1;
                                                                                    i14 = 2;
                                                                                    break;
                                                                                default:
                                                                                    throw new IllegalStateException();
                                                                            }
                                                                            String strGroup10 = matcher.group(i15);
                                                                            strGroup10.getClass();
                                                                            cVar.f3840o = Float.parseFloat(strGroup10);
                                                                        }
                                                                    }
                                                                } else if (TtmlNode.BOLD.equals(string)) {
                                                                    i16 = 1;
                                                                    cVar.l = 1;
                                                                }
                                                                i15 = 1;
                                                            } else if ("over".equals(string)) {
                                                                cVar.f3841p = 1;
                                                            } else if ("under".equals(string)) {
                                                                cVar.f3841p = 2;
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
                                if ("}".equals(strB2)) {
                                    arrayList3.add(cVar);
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
                    gVar = this;
                }
            }
        } catch (B e10) {
            throw new IllegalArgumentException(e10);
        }
    }
}
