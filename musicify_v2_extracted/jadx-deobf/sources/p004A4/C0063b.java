package p004A4;

import android.graphics.PointF;
import android.text.Layout;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import com.google.android.exoplayer2.C16311C;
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
import p000A.C0004e;
import p003A3.C0051f;
import p025B3.C0229a;
import p047C3.C0497K;
import p047C3.C0519d0;
import p047C3.C0550x;
import p047C3.InterfaceC0540o;
import p112F3.C1255m;
import p127Fi.C1443i;
import p512Yf.C7992b;
import p924w4.C24297c;
import p924w4.InterfaceC24308n;

/* JADX INFO: renamed from: A4.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0063b implements InterfaceC24308n {

    /* JADX INFO: renamed from: g */
    public static final Pattern f230g = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");

    /* JADX INFO: renamed from: a */
    public final boolean f231a;

    /* JADX INFO: renamed from: b */
    public final C0062a f232b;

    /* JADX INFO: renamed from: d */
    public LinkedHashMap f234d;

    /* JADX INFO: renamed from: e */
    public float f235e = -3.4028235E38f;

    /* JADX INFO: renamed from: f */
    public float f236f = -3.4028235E38f;

    /* JADX INFO: renamed from: c */
    public final C0497K f233c = new C0497K();

    public C0063b(List<byte[]> list) {
        if (list == null || list.isEmpty()) {
            this.f231a = false;
            this.f232b = null;
            return;
        }
        this.f231a = true;
        byte[] bArr = list.get(0);
        int i10 = C0519d0.f1713a;
        Charset charset = StandardCharsets.UTF_8;
        String str = new String(bArr, charset);
        C1255m.m2200n(str.startsWith("Format:"));
        C0062a c0062aM179a = C0062a.m179a(str);
        c0062aM179a.getClass();
        this.f232b = c0062aM179a;
        m183d(new C0497K(list.get(1)), charset);
    }

    /* JADX INFO: renamed from: c */
    public static int m180c(long j10, ArrayList arrayList, ArrayList arrayList2) {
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

    /* JADX INFO: renamed from: e */
    public static long m181e(String str) {
        Matcher matcher = f230g.matcher(str.trim());
        if (!matcher.matches()) {
            return C16311C.TIME_UNSET;
        }
        String strGroup = matcher.group(1);
        int i10 = C0519d0.f1713a;
        return (Long.parseLong(matcher.group(4)) * 10000) + (Long.parseLong(matcher.group(3)) * 1000000) + (Long.parseLong(matcher.group(2)) * 60000000) + (Long.parseLong(strGroup) * 3600000000L);
    }

    @Override // p924w4.InterfaceC24308n
    /* JADX INFO: renamed from: b */
    public final void mo182b(byte[] bArr, int i10, int i11, InterfaceC24308n.b bVar, InterfaceC0540o<C24297c> interfaceC0540o) {
        C0497K c0497k;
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
        int iM184a;
        int i19;
        C0063b c0063b = this;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        C0497K c0497k2 = c0063b.f233c;
        c0497k2.m881L(bArr, i10 + i11);
        c0497k2.m883N(i10);
        Charset charsetM879J = c0497k2.m879J();
        if (charsetM879J == null) {
            charsetM879J = StandardCharsets.UTF_8;
        }
        boolean z10 = c0063b.f231a;
        if (!z10) {
            c0063b.m183d(c0497k2, charsetM879J);
        }
        C0062a c0062aM179a = z10 ? c0063b.f232b : null;
        while (true) {
            String strM895n = c0497k2.m895n(charsetM879J);
            if (strM895n == null) {
                long j10 = bVar.f82062a;
                ArrayList arrayList3 = (j10 == C16311C.TIME_UNSET || !bVar.f82063b) ? null : new ArrayList();
                for (int i20 = 0; i20 < arrayList.size(); i20++) {
                    List list = (List) arrayList.get(i20);
                    if (!list.isEmpty() || i20 == 0) {
                        if (i20 == arrayList.size() - 1) {
                            throw new IllegalStateException();
                        }
                        long jLongValue = ((Long) arrayList2.get(i20)).longValue();
                        long jLongValue2 = ((Long) arrayList2.get(i20 + 1)).longValue();
                        C24297c c24297c = new C24297c(list, jLongValue, jLongValue2 - jLongValue);
                        if (j10 == C16311C.TIME_UNSET || jLongValue2 >= j10) {
                            interfaceC0540o.accept(c24297c);
                        } else if (arrayList3 != null) {
                            arrayList3.add(c24297c);
                        }
                    }
                }
                if (arrayList3 != null) {
                    Iterator it = arrayList3.iterator();
                    while (it.hasNext()) {
                        interfaceC0540o.accept((C24297c) it.next());
                    }
                    return;
                }
                return;
            }
            if (strM895n.startsWith("Format:")) {
                c0062aM179a = C0062a.m179a(strM895n);
            } else {
                if (strM895n.startsWith("Dialogue:")) {
                    if (c0062aM179a == null) {
                        C0550x.m1062g("Skipping dialogue line before complete format: ".concat(strM895n));
                    } else {
                        C1255m.m2200n(strM895n.startsWith("Dialogue:"));
                        String strSubstring = strM895n.substring(9);
                        int i21 = c0062aM179a.f229f;
                        String[] strArrSplit = strSubstring.split(",", i21);
                        if (strArrSplit.length != i21) {
                            C0550x.m1062g("Skipping dialogue line with fewer columns than format: ".concat(strM895n));
                        } else {
                            int i22 = c0062aM179a.f224a;
                            if (i22 != -1) {
                                try {
                                    i12 = Integer.parseInt(strArrSplit[i22].trim());
                                } catch (RuntimeException unused) {
                                    C0550x.m1062g("Fail to parse layer: " + strArrSplit[i22]);
                                    i12 = 0;
                                }
                            } else {
                                i12 = 0;
                            }
                            long jM181e = m181e(strArrSplit[c0062aM179a.f225b]);
                            if (jM181e == C16311C.TIME_UNSET) {
                                C0550x.m1062g("Skipping invalid timing: ".concat(strM895n));
                            } else {
                                long jM181e2 = m181e(strArrSplit[c0062aM179a.f226c]);
                                if (jM181e2 == C16311C.TIME_UNSET || jM181e2 <= jM181e) {
                                    c0497k = c0497k2;
                                    C0550x.m1062g("Skipping invalid timing: ".concat(strM895n));
                                } else {
                                    LinkedHashMap linkedHashMap = c0063b.f234d;
                                    C0064c c0064c = (linkedHashMap == null || (i19 = c0062aM179a.f227d) == -1) ? null : (C0064c) linkedHashMap.get(strArrSplit[i19].trim());
                                    String str = strArrSplit[c0062aM179a.f228e];
                                    Matcher matcher = C0064c.b.f258a.matcher(str);
                                    int i23 = -1;
                                    PointF pointF = null;
                                    while (matcher.find()) {
                                        C0497K c0497k3 = c0497k2;
                                        String strGroup = matcher.group(1);
                                        Matcher matcher2 = matcher;
                                        strGroup.getClass();
                                        try {
                                            PointF pointFM187a = C0064c.b.m187a(strGroup);
                                            if (pointFM187a != null) {
                                                pointF = pointFM187a;
                                            }
                                        } catch (RuntimeException unused2) {
                                        }
                                        try {
                                            Matcher matcher3 = C0064c.b.f261d.matcher(strGroup);
                                            if (matcher3.find()) {
                                                String strGroup2 = matcher3.group(1);
                                                strGroup2.getClass();
                                                iM184a = C0064c.m184a(strGroup2);
                                            } else {
                                                iM184a = -1;
                                            }
                                            if (iM184a != -1) {
                                                i23 = iM184a;
                                            }
                                        } catch (RuntimeException unused3) {
                                        }
                                        matcher = matcher2;
                                        c0497k2 = c0497k3;
                                    }
                                    c0497k = c0497k2;
                                    String strReplace = C0064c.b.f258a.matcher(str).replaceAll("").replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " ");
                                    float f13 = c0063b.f235e;
                                    float f14 = c0063b.f236f;
                                    SpannableString spannableString = new SpannableString(strReplace);
                                    C0229a.a aVar = new C0229a.a();
                                    aVar.f831a = spannableString;
                                    aVar.f832b = null;
                                    aVar.f848r = i12;
                                    if (c0064c != null) {
                                        f10 = -3.4028235E38f;
                                        Integer num2 = c0064c.f239c;
                                        if (num2 != null) {
                                            spannableString.setSpan(new ForegroundColorSpan(num2.intValue()), 0, spannableString.length(), 33);
                                        }
                                        if (c0064c.f246j == 3 && (num = c0064c.f240d) != null) {
                                            spannableString.setSpan(new BackgroundColorSpan(num.intValue()), 0, spannableString.length(), 33);
                                        }
                                        float f15 = c0064c.f241e;
                                        if (f15 != -3.4028235E38f && f14 != -3.4028235E38f) {
                                            aVar.f841k = f15 / f14;
                                            aVar.f840j = 1;
                                        }
                                        boolean z11 = c0064c.f243g;
                                        boolean z12 = c0064c.f242f;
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
                                        if (c0064c.f244h) {
                                            spannableString.setSpan(new UnderlineSpan(), i17, spannableString.length(), i18);
                                        }
                                        if (c0064c.f245i) {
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
                                    } else if (c0064c != null) {
                                        i24 = c0064c.f238b;
                                    }
                                    switch (i24) {
                                        case 0:
                                        default:
                                            C0051f.m134f(i24, "Unknown alignment: ");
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
                                    aVar.f833c = alignment;
                                    switch (i24) {
                                        case 0:
                                        default:
                                            C0051f.m134f(i24, "Unknown alignment: ");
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
                                    aVar.f839i = i13;
                                    switch (i24) {
                                        case 0:
                                        default:
                                            C0051f.m134f(i24, "Unknown alignment: ");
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
                                    aVar.f837g = i14;
                                    if (pointF == null || f14 == f10 || f13 == f10) {
                                        int i25 = aVar.f839i;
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
                                        aVar.f838h = f11;
                                        if (i14 == 0) {
                                            f12 = 0.05f;
                                        } else if (i14 != i16) {
                                            f12 = i14 != i15 ? f10 : 0.95f;
                                        } else {
                                            f12 = 0.5f;
                                        }
                                        aVar.f835e = f12;
                                        aVar.f836f = 0;
                                    } else {
                                        aVar.f838h = pointF.x / f13;
                                        aVar.f835e = pointF.y / f14;
                                        aVar.f836f = 0;
                                    }
                                    C0229a c0229aM477a = aVar.m477a();
                                    int iM180c = m180c(jM181e2, arrayList2, arrayList);
                                    for (int iM180c2 = m180c(jM181e, arrayList2, arrayList); iM180c2 < iM180c; iM180c2++) {
                                        ((List) arrayList.get(iM180c2)).add(c0229aM477a);
                                    }
                                }
                            }
                        }
                    }
                    c0497k = c0497k2;
                } else {
                    c0497k = c0497k2;
                }
                c0063b = this;
                charsetM879J = charsetM879J;
                c0062aM179a = c0062aM179a;
                c0497k2 = c0497k;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:172:0x02e9  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: d */
    public final void m183d(C0497K c0497k, Charset charset) {
        int i10;
        float f10;
        int i11;
        C0064c c0064c;
        int i12;
        float f11;
        int i13 = 6;
        int i14 = 7;
        int i15 = 2;
        char c10 = 0;
        int i16 = 8;
        while (true) {
            String strM895n = c0497k.m895n(charset);
            if (strM895n == null) {
                return;
            }
            if ("[Script Info]".equalsIgnoreCase(strM895n)) {
                while (true) {
                    String strM895n2 = c0497k.m895n(charset);
                    if (strM895n2 == null) {
                        break;
                    }
                    if (c0497k.m885a() != 0) {
                        int iM889h = c0497k.m889h(charset);
                        if ((iM889h != 0 ? C7992b.m10449i1(iM889h >>> i16) : 1114112) == 91) {
                            break;
                        }
                    }
                    String[] strArrSplit = strM895n2.split(":");
                    if (strArrSplit.length == i15) {
                        String strM2492l = C1443i.m2492l(strArrSplit[c10].trim());
                        strM2492l.getClass();
                        if (strM2492l.equals("playresx")) {
                            this.f235e = Float.parseFloat(strArrSplit[1].trim());
                        } else if (strM2492l.equals("playresy")) {
                            try {
                                this.f236f = Float.parseFloat(strArrSplit[1].trim());
                            } catch (NumberFormatException unused) {
                            }
                        }
                    }
                }
            } else {
                if ("[V4+ Styles]".equalsIgnoreCase(strM895n)) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    C0064c.a aVar = null;
                    while (true) {
                        String strM895n3 = c0497k.m895n(charset);
                        if (strM895n3 != null) {
                            if (c0497k.m885a() != 0) {
                                int iM889h2 = c0497k.m889h(charset);
                                if ((iM889h2 != 0 ? C7992b.m10449i1(iM889h2 >>> i16) : 1114112) == 91) {
                                }
                            }
                            if (strM895n3.startsWith("Format:")) {
                                String[] strArrSplit2 = TextUtils.split(strM895n3.substring(i14), ",");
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
                                    String strM2492l2 = C1443i.m2492l(strArrSplit2[i27].trim());
                                    strM2492l2.getClass();
                                    switch (strM2492l2.hashCode()) {
                                        case -1178781136:
                                            i10 = strM2492l2.equals(TtmlNode.ITALIC) ? 0 : -1;
                                            break;
                                        case -1026963764:
                                            i10 = strM2492l2.equals(TtmlNode.UNDERLINE) ? 1 : -1;
                                            break;
                                        case -192095652:
                                            i10 = strM2492l2.equals("strikeout") ? 2 : -1;
                                            break;
                                        case -70925746:
                                            i10 = strM2492l2.equals("primarycolour") ? 3 : -1;
                                            break;
                                        case 3029637:
                                            i10 = strM2492l2.equals(TtmlNode.BOLD) ? 4 : -1;
                                            break;
                                        case 3373707:
                                            i10 = strM2492l2.equals("name") ? 5 : -1;
                                            break;
                                        case 366554320:
                                            i10 = strM2492l2.equals("fontsize") ? i13 : -1;
                                            break;
                                        case 767321349:
                                            i10 = strM2492l2.equals("borderstyle") ? i14 : -1;
                                            break;
                                        case 1767875043:
                                            i10 = strM2492l2.equals("alignment") ? i16 : -1;
                                            break;
                                        case 1988365454:
                                            i10 = strM2492l2.equals("outlinecolour") ? 9 : -1;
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
                                aVar = i17 != -1 ? new C0064c.a(i17, i18, i19, i20, i21, i22, i23, i24, i25, i26, strArrSplit2.length) : null;
                            } else {
                                if (strM895n3.startsWith("Style:")) {
                                    if (aVar == null) {
                                        C0550x.m1062g("Skipping 'Style:' line before 'Format:' line: ".concat(strM895n3));
                                    } else {
                                        C1255m.m2200n(strM895n3.startsWith("Style:"));
                                        String[] strArrSplit3 = TextUtils.split(strM895n3.substring(i13), ",");
                                        int length = strArrSplit3.length;
                                        int i28 = aVar.f257k;
                                        if (length != i28) {
                                            int length2 = strArrSplit3.length;
                                            int i29 = C0519d0.f1713a;
                                            Locale locale = Locale.US;
                                            StringBuilder sbM31d = C0004e.m31d("Skipping malformed 'Style:' line (expected ", i28, " values, found ", length2, "): '");
                                            sbM31d.append(strM895n3);
                                            sbM31d.append("'");
                                            C0550x.m1062g(sbM31d.toString());
                                        } else {
                                            try {
                                                String strTrim = strArrSplit3[aVar.f247a].trim();
                                                int i30 = aVar.f248b;
                                                int iM184a = i30 != -1 ? C0064c.m184a(strArrSplit3[i30].trim()) : -1;
                                                int i31 = aVar.f249c;
                                                Integer numM186c = i31 != -1 ? C0064c.m186c(strArrSplit3[i31].trim()) : null;
                                                int i32 = aVar.f250d;
                                                Integer numM186c2 = i32 != -1 ? C0064c.m186c(strArrSplit3[i32].trim()) : null;
                                                int i33 = aVar.f251e;
                                                if (i33 != -1) {
                                                    String strTrim2 = strArrSplit3[i33].trim();
                                                    try {
                                                        f11 = Float.parseFloat(strTrim2);
                                                    } catch (NumberFormatException e10) {
                                                        C0550x.m1063h("Failed to parse font size: '" + strTrim2 + "'", e10);
                                                        f11 = -3.4028235E38f;
                                                    }
                                                    f10 = f11;
                                                } else {
                                                    f10 = -3.4028235E38f;
                                                }
                                                int i34 = aVar.f252f;
                                                boolean z10 = i34 != -1 && C0064c.m185b(strArrSplit3[i34].trim());
                                                int i35 = aVar.f253g;
                                                boolean z11 = i35 != -1 && C0064c.m185b(strArrSplit3[i35].trim());
                                                int i36 = aVar.f254h;
                                                boolean z12 = i36 != -1 && C0064c.m185b(strArrSplit3[i36].trim());
                                                int i37 = aVar.f255i;
                                                boolean z13 = i37 != -1 && C0064c.m185b(strArrSplit3[i37].trim());
                                                int i38 = aVar.f256j;
                                                if (i38 != -1) {
                                                    String strTrim3 = strArrSplit3[i38].trim();
                                                    try {
                                                        i12 = Integer.parseInt(strTrim3.trim());
                                                        if (i12 != 1 && i12 != 3) {
                                                            C0550x.m1062g("Ignoring unknown BorderStyle: " + strTrim3);
                                                            i12 = -1;
                                                        }
                                                    } catch (NumberFormatException unused2) {
                                                    }
                                                    i11 = i12;
                                                } else {
                                                    i11 = -1;
                                                }
                                                c0064c = new C0064c(strTrim, iM184a, numM186c, numM186c2, f10, z10, z11, z12, z13, i11);
                                            } catch (RuntimeException e11) {
                                                C0550x.m1063h("Skipping malformed 'Style:' line: '" + strM895n3 + "'", e11);
                                                c0064c = null;
                                            }
                                            if (c0064c != null) {
                                                linkedHashMap.put(c0064c.f237a, c0064c);
                                            }
                                        }
                                        c0064c = null;
                                        if (c0064c != null) {
                                            linkedHashMap.put(c0064c.f237a, c0064c);
                                        }
                                    }
                                }
                                i13 = 6;
                                i14 = 7;
                                i16 = 8;
                            }
                        }
                    }
                    this.f234d = linkedHashMap;
                } else if ("[V4 Styles]".equalsIgnoreCase(strM895n)) {
                    C0550x.m1061f("[V4 Styles] are not supported");
                } else if ("[Events]".equalsIgnoreCase(strM895n)) {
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
