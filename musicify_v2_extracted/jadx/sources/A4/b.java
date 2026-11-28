package A4;

import A.e;
import A3.f;
import C3.C1005x;
import C3.InterfaceC0997o;
import C3.K;
import C3.d0;
import F3.m;
import Fi.i;
import android.graphics.PointF;
import android.text.Layout;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p450w4.n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements n {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Pattern f267g = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f269b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public LinkedHashMap f271d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f272e = -3.4028235E38f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f273f = -3.4028235E38f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final K f270c = new K();

    public b(List<byte[]> list) {
        if (list == null || list.isEmpty()) {
            this.f268a = false;
            this.f269b = null;
            return;
        }
        this.f268a = true;
        byte[] bArr = list.get(0);
        int i10 = d0.f1720a;
        Charset charset = StandardCharsets.UTF_8;
        String str = new String(bArr, charset);
        m.n(str.startsWith("Format:"));
        a aVarA = a.a(str);
        aVarA.getClass();
        this.f269b = aVarA;
        d(new K(list.get(1)), charset);
    }

    public static int c(long j10, ArrayList arrayList, ArrayList arrayList2) {
        int i10;
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                i10 = 0;
                break;
            }
            if (((Long) arrayList.get(size)).longValue() == j10) {
                return size;
            }
            if (((Long) arrayList.get(size)).longValue() < j10) {
                i10 = size + 1;
                break;
            }
            size--;
        }
        arrayList.add(i10, Long.valueOf(j10));
        arrayList2.add(i10, i10 == 0 ? new ArrayList() : new ArrayList((Collection) arrayList2.get(i10 - 1)));
        return i10;
    }

    public static long e(String str) {
        Matcher matcher = f267g.matcher(str.trim());
        if (!matcher.matches()) {
            return C.TIME_UNSET;
        }
        String strGroup = matcher.group(1);
        int i10 = d0.f1720a;
        return (Long.parseLong(matcher.group(4)) * 10000) + (Long.parseLong(matcher.group(3)) * 1000000) + (Long.parseLong(matcher.group(2)) * 60000000) + (Long.parseLong(strGroup) * 3600000000L);
    }

    @Override // p450w4.n
    public final void b(byte[] bArr, int i10, int i11, n.b bVar, InterfaceC0997o<p450w4.c> interfaceC0997o) {
        K k10;
        int i12;
        float f10;
        Layout.Alignment alignment;
        int i13;
        int i14;
        int i15;
        int i16;
        float f11;
        float f12;
        int i17;
        int i18;
        Integer num;
        int iA;
        int i19;
        b bVar2 = this;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        K k11 = bVar2.f270c;
        k11.L(bArr, i10 + i11);
        k11.N(i10);
        Charset charsetJ = k11.J();
        if (charsetJ == null) {
            charsetJ = StandardCharsets.UTF_8;
        }
        boolean z10 = bVar2.f268a;
        if (!z10) {
            bVar2.d(k11, charsetJ);
        }
        a aVarA = z10 ? bVar2.f269b : null;
        while (true) {
            String strN = k11.n(charsetJ);
            if (strN == null) {
                long j10 = bVar.f80235a;
                ArrayList arrayList3 = (j10 == C.TIME_UNSET || !bVar.f80236b) ? null : new ArrayList();
                for (int i20 = 0; i20 < arrayList.size(); i20++) {
                    List list = (List) arrayList.get(i20);
                    if (!list.isEmpty() || i20 == 0) {
                        if (i20 == arrayList.size() - 1) {
                            throw new IllegalStateException();
                        }
                        long jLongValue = ((Long) arrayList2.get(i20)).longValue();
                        long jLongValue2 = ((Long) arrayList2.get(i20 + 1)).longValue();
                        p450w4.c cVar = new p450w4.c(list, jLongValue, jLongValue2 - jLongValue);
                        if (j10 == C.TIME_UNSET || jLongValue2 >= j10) {
                            interfaceC0997o.accept(cVar);
                        } else if (arrayList3 != null) {
                            arrayList3.add(cVar);
                        }
                    }
                }
                if (arrayList3 != null) {
                    Iterator it = arrayList3.iterator();
                    while (it.hasNext()) {
                        interfaceC0997o.accept((p450w4.c) it.next());
                    }
                    return;
                }
                return;
            }
            if (strN.startsWith("Format:")) {
                aVarA = a.a(strN);
            } else {
                if (strN.startsWith("Dialogue:")) {
                    if (aVarA == null) {
                        C1005x.g("Skipping dialogue line before complete format: ".concat(strN));
                    } else {
                        m.n(strN.startsWith("Dialogue:"));
                        String strSubstring = strN.substring(9);
                        int i21 = aVarA.f266f;
                        String[] strArrSplit = strSubstring.split(",", i21);
                        if (strArrSplit.length != i21) {
                            C1005x.g("Skipping dialogue line with fewer columns than format: ".concat(strN));
                        } else {
                            int i22 = aVarA.f261a;
                            if (i22 != -1) {
                                try {
                                    i12 = Integer.parseInt(strArrSplit[i22].trim());
                                } catch (RuntimeException unused) {
                                    C1005x.g("Fail to parse layer: " + strArrSplit[i22]);
                                    i12 = 0;
                                }
                            } else {
                                i12 = 0;
                            }
                            long jE = e(strArrSplit[aVarA.f262b]);
                            if (jE == C.TIME_UNSET) {
                                C1005x.g("Skipping invalid timing: ".concat(strN));
                            } else {
                                long jE2 = e(strArrSplit[aVarA.f263c]);
                                if (jE2 == C.TIME_UNSET || jE2 <= jE) {
                                    k10 = k11;
                                    C1005x.g("Skipping invalid timing: ".concat(strN));
                                } else {
                                    LinkedHashMap linkedHashMap = bVar2.f271d;
                                    c cVar2 = (linkedHashMap == null || (i19 = aVarA.f264d) == -1) ? null : (c) linkedHashMap.get(strArrSplit[i19].trim());
                                    String str = strArrSplit[aVarA.f265e];
                                    Matcher matcher = c.b.f295a.matcher(str);
                                    int i23 = -1;
                                    PointF pointF = null;
                                    while (matcher.find()) {
                                        K k12 = k11;
                                        String strGroup = matcher.group(1);
                                        Matcher matcher2 = matcher;
                                        strGroup.getClass();
                                        try {
                                            PointF pointFA = c.b.a(strGroup);
                                            if (pointFA != null) {
                                                pointF = pointFA;
                                            }
                                        } catch (RuntimeException unused2) {
                                        }
                                        try {
                                            Matcher matcher3 = c.b.f298d.matcher(strGroup);
                                            if (matcher3.find()) {
                                                String strGroup2 = matcher3.group(1);
                                                strGroup2.getClass();
                                                iA = c.a(strGroup2);
                                            } else {
                                                iA = -1;
                                            }
                                            if (iA != -1) {
                                                i23 = iA;
                                            }
                                        } catch (RuntimeException unused3) {
                                        }
                                        matcher = matcher2;
                                        k11 = k12;
                                    }
                                    k10 = k11;
                                    String strReplace = c.b.f295a.matcher(str).replaceAll("").replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " ");
                                    float f13 = bVar2.f272e;
                                    float f14 = bVar2.f273f;
                                    SpannableString spannableString = new SpannableString(strReplace);
                                    B3.a.C0012a c0012a = new B3.a.C0012a();
                                    c0012a.f851a = spannableString;
                                    c0012a.f852b = null;
                                    c0012a.f867r = i12;
                                    if (cVar2 != null) {
                                        f10 = -3.4028235E38f;
                                        Integer num2 = cVar2.f276c;
                                        if (num2 != null) {
                                            spannableString.setSpan(new ForegroundColorSpan(num2.intValue()), 0, spannableString.length(), 33);
                                        }
                                        if (cVar2.f283j == 3 && (num = cVar2.f277d) != null) {
                                            spannableString.setSpan(new BackgroundColorSpan(num.intValue()), 0, spannableString.length(), 33);
                                        }
                                        float f15 = cVar2.f278e;
                                        if (f15 != -3.4028235E38f && f14 != -3.4028235E38f) {
                                            c0012a.f861k = f15 / f14;
                                            c0012a.f860j = 1;
                                        }
                                        boolean z11 = cVar2.f280g;
                                        boolean z12 = cVar2.f279f;
                                        if (z12 && z11) {
                                            StyleSpan styleSpan = new StyleSpan(3);
                                            int length = spannableString.length();
                                            i17 = 0;
                                            i18 = 33;
                                            spannableString.setSpan(styleSpan, 0, length, 33);
                                        } else {
                                            i17 = 0;
                                            i18 = 33;
                                            if (z12) {
                                                spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
                                            } else if (z11) {
                                                spannableString.setSpan(new StyleSpan(2), 0, spannableString.length(), 33);
                                            }
                                        }
                                        if (cVar2.f281h) {
                                            spannableString.setSpan(new UnderlineSpan(), i17, spannableString.length(), i18);
                                        }
                                        if (cVar2.f282i) {
                                            spannableString.setSpan(new StrikethroughSpan(), i17, spannableString.length(), i18);
                                        }
                                    } else {
                                        f13 = f13;
                                        f14 = f14;
                                        f10 = -3.4028235E38f;
                                    }
                                    int i24 = -1;
                                    if (i23 != -1) {
                                        i24 = i23;
                                    } else if (cVar2 != null) {
                                        i24 = cVar2.f275b;
                                    }
                                    switch (i24) {
                                        case 0:
                                        default:
                                            f.f(i24, "Unknown alignment: ");
                                        case -1:
                                            alignment = null;
                                            break;
                                        case 1:
                                        case 4:
                                        case 7:
                                            alignment = Layout.Alignment.ALIGN_NORMAL;
                                            break;
                                        case 2:
                                        case 5:
                                        case 8:
                                            alignment = Layout.Alignment.ALIGN_CENTER;
                                            break;
                                        case 3:
                                        case 6:
                                        case 9:
                                            alignment = Layout.Alignment.ALIGN_OPPOSITE;
                                            break;
                                    }
                                    c0012a.f853c = alignment;
                                    switch (i24) {
                                        case 0:
                                        default:
                                            f.f(i24, "Unknown alignment: ");
                                        case -1:
                                            i13 = Integer.MIN_VALUE;
                                            break;
                                        case 1:
                                        case 4:
                                        case 7:
                                            i13 = 0;
                                            break;
                                        case 2:
                                        case 5:
                                        case 8:
                                            i13 = 1;
                                            break;
                                        case 3:
                                        case 6:
                                        case 9:
                                            i13 = 2;
                                            break;
                                    }
                                    c0012a.f859i = i13;
                                    switch (i24) {
                                        case 0:
                                        default:
                                            f.f(i24, "Unknown alignment: ");
                                        case -1:
                                            i14 = Integer.MIN_VALUE;
                                            break;
                                        case 1:
                                        case 2:
                                        case 3:
                                            i14 = 2;
                                            break;
                                        case 4:
                                        case 5:
                                        case 6:
                                            i14 = 1;
                                            break;
                                        case 7:
                                        case 8:
                                        case 9:
                                            i14 = 0;
                                            break;
                                    }
                                    c0012a.f857g = i14;
                                    if (pointF == null || f14 == f10 || f13 == f10) {
                                        int i25 = c0012a.f859i;
                                        if (i25 != 0) {
                                            i16 = 1;
                                            if (i25 != 1) {
                                                i15 = 2;
                                                f11 = i25 != 2 ? f10 : 0.95f;
                                            } else {
                                                i15 = 2;
                                                f11 = 0.5f;
                                            }
                                        } else {
                                            i15 = 2;
                                            i16 = 1;
                                            f11 = 0.05f;
                                        }
                                        c0012a.f858h = f11;
                                        if (i14 == 0) {
                                            f12 = 0.05f;
                                        } else if (i14 != i16) {
                                            f12 = i14 != i15 ? f10 : 0.95f;
                                        } else {
                                            f12 = 0.5f;
                                        }
                                        c0012a.f855e = f12;
                                        c0012a.f856f = 0;
                                    } else {
                                        c0012a.f858h = pointF.x / f13;
                                        c0012a.f855e = pointF.y / f14;
                                        c0012a.f856f = 0;
                                    }
                                    B3.a aVarA2 = c0012a.a();
                                    int iC = c(jE2, arrayList2, arrayList);
                                    for (int iC2 = c(jE, arrayList2, arrayList); iC2 < iC; iC2++) {
                                        ((List) arrayList.get(iC2)).add(aVarA2);
                                    }
                                }
                            }
                        }
                    }
                    k10 = k11;
                } else {
                    k10 = k11;
                }
                bVar2 = this;
                charsetJ = charsetJ;
                aVarA = aVarA;
                k11 = k10;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:172:0x02e9  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void d(K k10, Charset charset) {
        int i10;
        float f10;
        int i11;
        c cVar;
        int i12;
        float f11;
        int i13 = 6;
        int i14 = 7;
        int i15 = 2;
        char c10 = 0;
        int i16 = 8;
        while (true) {
            String strN = k10.n(charset);
            if (strN == null) {
                return;
            }
            if ("[Script Info]".equalsIgnoreCase(strN)) {
                while (true) {
                    String strN2 = k10.n(charset);
                    if (strN2 == null) {
                        break;
                    }
                    if (k10.a() != 0) {
                        int iH = k10.h(charset);
                        if ((iH != 0 ? Yf.b.i1(iH >>> i16) : 1114112) == 91) {
                            break;
                        }
                    }
                    String[] strArrSplit = strN2.split(":");
                    if (strArrSplit.length == i15) {
                        String strL = i.l(strArrSplit[c10].trim());
                        strL.getClass();
                        if (strL.equals("playresx")) {
                            this.f272e = Float.parseFloat(strArrSplit[1].trim());
                        } else if (strL.equals("playresy")) {
                            try {
                                this.f273f = Float.parseFloat(strArrSplit[1].trim());
                            } catch (NumberFormatException unused) {
                            }
                        }
                    }
                }
            } else {
                if ("[V4+ Styles]".equalsIgnoreCase(strN)) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    c.a aVar = null;
                    while (true) {
                        String strN3 = k10.n(charset);
                        if (strN3 != null) {
                            if (k10.a() != 0) {
                                int iH2 = k10.h(charset);
                                if ((iH2 != 0 ? Yf.b.i1(iH2 >>> i16) : 1114112) == 91) {
                                }
                            }
                            if (strN3.startsWith("Format:")) {
                                String[] strArrSplit2 = TextUtils.split(strN3.substring(i14), ",");
                                int i17 = -1;
                                int i18 = -1;
                                int i19 = -1;
                                int i20 = -1;
                                int i21 = -1;
                                int i22 = -1;
                                int i23 = -1;
                                int i24 = -1;
                                int i25 = -1;
                                int i26 = -1;
                                for (int i27 = 0; i27 < strArrSplit2.length; i27++) {
                                    String strL2 = i.l(strArrSplit2[i27].trim());
                                    strL2.getClass();
                                    switch (strL2.hashCode()) {
                                        case -1178781136:
                                            i10 = strL2.equals(TtmlNode.ITALIC) ? 0 : -1;
                                            break;
                                        case -1026963764:
                                            i10 = strL2.equals(TtmlNode.UNDERLINE) ? 1 : -1;
                                            break;
                                        case -192095652:
                                            i10 = strL2.equals("strikeout") ? 2 : -1;
                                            break;
                                        case -70925746:
                                            i10 = strL2.equals("primarycolour") ? 3 : -1;
                                            break;
                                        case 3029637:
                                            i10 = strL2.equals(TtmlNode.BOLD) ? 4 : -1;
                                            break;
                                        case 3373707:
                                            i10 = strL2.equals("name") ? 5 : -1;
                                            break;
                                        case 366554320:
                                            i10 = strL2.equals("fontsize") ? i13 : -1;
                                            break;
                                        case 767321349:
                                            i10 = strL2.equals("borderstyle") ? i14 : -1;
                                            break;
                                        case 1767875043:
                                            i10 = strL2.equals("alignment") ? i16 : -1;
                                            break;
                                        case 1988365454:
                                            i10 = strL2.equals("outlinecolour") ? 9 : -1;
                                            break;
                                        default:
                                            i10 = -1;
                                            break;
                                    }
                                    switch (i10) {
                                        case 0:
                                            i23 = i27;
                                            break;
                                        case 1:
                                            i24 = i27;
                                            break;
                                        case 2:
                                            i25 = i27;
                                            break;
                                        case 3:
                                            i19 = i27;
                                            break;
                                        case 4:
                                            i22 = i27;
                                            break;
                                        case 5:
                                            i17 = i27;
                                            break;
                                        case 6:
                                            i21 = i27;
                                            break;
                                        case 7:
                                            i26 = i27;
                                            break;
                                        case 8:
                                            i18 = i27;
                                            break;
                                        case 9:
                                            i20 = i27;
                                            break;
                                    }
                                }
                                aVar = i17 != -1 ? new c.a(i17, i18, i19, i20, i21, i22, i23, i24, i25, i26, strArrSplit2.length) : null;
                            } else {
                                if (strN3.startsWith("Style:")) {
                                    if (aVar == null) {
                                        C1005x.g("Skipping 'Style:' line before 'Format:' line: ".concat(strN3));
                                    } else {
                                        m.n(strN3.startsWith("Style:"));
                                        String[] strArrSplit3 = TextUtils.split(strN3.substring(i13), ",");
                                        int length = strArrSplit3.length;
                                        int i28 = aVar.f294k;
                                        if (length != i28) {
                                            int length2 = strArrSplit3.length;
                                            int i29 = d0.f1720a;
                                            Locale locale = Locale.US;
                                            StringBuilder sbD = e.d("Skipping malformed 'Style:' line (expected ", i28, " values, found ", length2, "): '");
                                            sbD.append(strN3);
                                            sbD.append("'");
                                            C1005x.g(sbD.toString());
                                        } else {
                                            try {
                                                String strTrim = strArrSplit3[aVar.f284a].trim();
                                                int i30 = aVar.f285b;
                                                int iA = i30 != -1 ? c.a(strArrSplit3[i30].trim()) : -1;
                                                int i31 = aVar.f286c;
                                                Integer numC = i31 != -1 ? c.c(strArrSplit3[i31].trim()) : null;
                                                int i32 = aVar.f287d;
                                                Integer numC2 = i32 != -1 ? c.c(strArrSplit3[i32].trim()) : null;
                                                int i33 = aVar.f288e;
                                                if (i33 != -1) {
                                                    String strTrim2 = strArrSplit3[i33].trim();
                                                    try {
                                                        f11 = Float.parseFloat(strTrim2);
                                                    } catch (NumberFormatException e10) {
                                                        C1005x.h("Failed to parse font size: '" + strTrim2 + "'", e10);
                                                        f11 = -3.4028235E38f;
                                                    }
                                                    f10 = f11;
                                                } else {
                                                    f10 = -3.4028235E38f;
                                                }
                                                int i34 = aVar.f289f;
                                                boolean z10 = i34 != -1 && c.b(strArrSplit3[i34].trim());
                                                int i35 = aVar.f290g;
                                                boolean z11 = i35 != -1 && c.b(strArrSplit3[i35].trim());
                                                int i36 = aVar.f291h;
                                                boolean z12 = i36 != -1 && c.b(strArrSplit3[i36].trim());
                                                int i37 = aVar.f292i;
                                                boolean z13 = i37 != -1 && c.b(strArrSplit3[i37].trim());
                                                int i38 = aVar.f293j;
                                                if (i38 != -1) {
                                                    String strTrim3 = strArrSplit3[i38].trim();
                                                    try {
                                                        i12 = Integer.parseInt(strTrim3.trim());
                                                        if (i12 != 1 && i12 != 3) {
                                                            C1005x.g("Ignoring unknown BorderStyle: " + strTrim3);
                                                            i12 = -1;
                                                        }
                                                    } catch (NumberFormatException unused2) {
                                                    }
                                                    i11 = i12;
                                                } else {
                                                    i11 = -1;
                                                }
                                                cVar = new c(strTrim, iA, numC, numC2, f10, z10, z11, z12, z13, i11);
                                            } catch (RuntimeException e11) {
                                                C1005x.h("Skipping malformed 'Style:' line: '" + strN3 + "'", e11);
                                                cVar = null;
                                            }
                                            if (cVar != null) {
                                                linkedHashMap.put(cVar.f274a, cVar);
                                            }
                                        }
                                        cVar = null;
                                        if (cVar != null) {
                                            linkedHashMap.put(cVar.f274a, cVar);
                                        }
                                    }
                                }
                                i13 = 6;
                                i14 = 7;
                                i16 = 8;
                            }
                        }
                    }
                    this.f271d = linkedHashMap;
                } else if ("[V4 Styles]".equalsIgnoreCase(strN)) {
                    C1005x.f("[V4 Styles] are not supported");
                } else if ("[Events]".equalsIgnoreCase(strN)) {
                    return;
                }
                i13 = 6;
                i14 = 7;
                i15 = 2;
                c10 = 0;
                i16 = 8;
            }
        }
    }
}
