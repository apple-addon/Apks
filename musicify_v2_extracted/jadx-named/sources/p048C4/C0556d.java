package p048C4;

import android.text.Layout;
import android.text.TextUtils;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import p000A.C0001b;
import p047C3.C0519d0;
import p047C3.C0532k;
import p047C3.C0536m;
import p047C3.C0541o0;
import p047C3.C0550x;
import p047C3.InterfaceC0540o;
import p112F3.C1255m;
import p118F9.C1364j;
import p127Fi.C1443i;
import p138G8.C1592m;
import p434Uf.AbstractC6772L;
import p434Uf.C6815o0;
import p434Uf.C6825t0;
import p434Uf.C6827u0;
import p434Uf.C6829v0;
import p434Uf.C6831w0;
import p924w4.C24297c;
import p924w4.C24300f;
import p924w4.C24304j;
import p924w4.InterfaceC24302h;
import p924w4.InterfaceC24308n;

/* JADX INFO: renamed from: C4.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0556d implements InterfaceC24308n {

    /* JADX INFO: renamed from: b */
    public static final Pattern f1855b = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");

    /* JADX INFO: renamed from: c */
    public static final Pattern f1856c = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");

    /* JADX INFO: renamed from: d */
    public static final Pattern f1857d = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");

    /* JADX INFO: renamed from: e */
    public static final Pattern f1858e = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");

    /* JADX INFO: renamed from: f */
    public static final Pattern f1859f = Pattern.compile("^([-+]?\\d+\\.?\\d*?)% ([-+]?\\d+\\.?\\d*?)%$");

    /* JADX INFO: renamed from: g */
    public static final Pattern f1860g = Pattern.compile("^([-+]?\\d+\\.?\\d*?)px ([-+]?\\d+\\.?\\d*?)px$");

    /* JADX INFO: renamed from: h */
    public static final Pattern f1861h = Pattern.compile("^(\\d+) (\\d+)$");

    /* JADX INFO: renamed from: i */
    public static final a f1862i = new a(30.0f, 1, 1);

    /* JADX INFO: renamed from: a */
    public final XmlPullParserFactory f1863a;

    /* JADX INFO: renamed from: C4.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final float f1864a;

        /* JADX INFO: renamed from: b */
        public final int f1865b;

        /* JADX INFO: renamed from: c */
        public final int f1866c;

        public a(float f10, int i10, int i11) {
            this.f1864a = f10;
            this.f1865b = i10;
            this.f1866c = i11;
        }
    }

    /* JADX INFO: renamed from: C4.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f1867a;

        /* JADX INFO: renamed from: b */
        public final int f1868b;

        public b(int i10, int i11) {
            this.f1867a = i10;
            this.f1868b = i11;
        }
    }

    public C0556d() {
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            this.f1863a = xmlPullParserFactoryNewInstance;
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e10) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e10);
        }
    }

    /* JADX INFO: renamed from: c */
    public static C0559g m1077c(C0559g c0559g) {
        return c0559g == null ? new C0559g() : c0559g;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m1078d(String str) {
        return str.equals(TtmlNode.TAG_TT) || str.equals(TtmlNode.TAG_HEAD) || str.equals(TtmlNode.TAG_BODY) || str.equals(TtmlNode.TAG_DIV) || str.equals("p") || str.equals(TtmlNode.TAG_SPAN) || str.equals(TtmlNode.TAG_BR) || str.equals(TtmlNode.TAG_STYLE) || str.equals(TtmlNode.TAG_STYLING) || str.equals(TtmlNode.TAG_LAYOUT) || str.equals(TtmlNode.TAG_REGION) || str.equals(TtmlNode.TAG_METADATA) || str.equals(TtmlNode.TAG_IMAGE) || str.equals("data") || str.equals(TtmlNode.TAG_INFORMATION);
    }

    /* JADX INFO: renamed from: e */
    public static int m1079e(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
        if (attributeValue == null) {
            return 15;
        }
        Matcher matcher = f1861h.matcher(attributeValue);
        if (!matcher.matches()) {
            C0550x.m1062g("Ignoring malformed cell resolution: ".concat(attributeValue));
            return 15;
        }
        boolean z10 = true;
        try {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            int i10 = Integer.parseInt(strGroup);
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            int i11 = Integer.parseInt(strGroup2);
            if (i10 == 0 || i11 == 0) {
                z10 = false;
            }
            C1255m.m2198l("Invalid cell resolution %s %s", i10, i11, z10);
            return i11;
        } catch (NumberFormatException unused) {
            C0550x.m1062g("Ignoring malformed cell resolution: ".concat(attributeValue));
            return 15;
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m1080f(String str, C0559g c0559g) throws C24304j {
        Matcher matcher;
        int i10 = C0519d0.f1713a;
        String[] strArrSplit = str.split("\\s+", -1);
        int length = strArrSplit.length;
        Pattern pattern = f1857d;
        if (length == 1) {
            matcher = pattern.matcher(str);
        } else {
            if (strArrSplit.length != 2) {
                throw new C24304j(C1592m.m2677b(strArrSplit.length, ".", new StringBuilder("Invalid number of entries for fontSize: ")));
            }
            matcher = pattern.matcher(strArrSplit[1]);
            C0550x.m1062g("Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        }
        if (!matcher.matches()) {
            throw new C24304j(C1364j.m2297c("Invalid expression for fontSize: '", str, "'."));
        }
        String strGroup = matcher.group(3);
        strGroup.getClass();
        switch (strGroup) {
            case "%":
                c0559g.f1889j = 3;
                break;
            case "em":
                c0559g.f1889j = 2;
                break;
            case "px":
                c0559g.f1889j = 1;
                break;
            default:
                throw new C24304j(C1364j.m2297c("Invalid unit for fontSize: '", strGroup, "'."));
        }
        String strGroup2 = matcher.group(1);
        strGroup2.getClass();
        c0559g.f1890k = Float.parseFloat(strGroup2);
    }

    /* JADX INFO: renamed from: g */
    public static a m1081g(XmlPullParser xmlPullParser) {
        float f10;
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
        int i10 = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        String attributeValue2 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if (attributeValue2 != null) {
            int i11 = C0519d0.f1713a;
            String[] strArrSplit = attributeValue2.split(" ", -1);
            C1255m.m2199m("frameRateMultiplier doesn't have 2 parts", strArrSplit.length == 2);
            f10 = Integer.parseInt(strArrSplit[0]) / Integer.parseInt(strArrSplit[1]);
        } else {
            f10 = 1.0f;
        }
        a aVar = f1862i;
        int i12 = aVar.f1865b;
        String attributeValue3 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if (attributeValue3 != null) {
            i12 = Integer.parseInt(attributeValue3);
        }
        String attributeValue4 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        return new a(i10 * f10, i12, attributeValue4 != null ? Integer.parseInt(attributeValue4) : aVar.f1866c);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:103:0x020b  */
    /* JADX WARN: Code duplicated, block: B:120:0x025c A[LOOP:0: B:3:0x000a->B:120:0x025c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:127:0x025b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:86:0x01df  */
    /* JADX INFO: renamed from: h */
    public static void m1082h(XmlPullParser xmlPullParser, HashMap map, int i10, b bVar, HashMap map2, HashMap map3) throws XmlPullParserException, IOException {
        String strM1042a;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        int i11;
        int i12;
        C0557e c0557e;
        float f15;
        float f16;
        String strM1042a2;
        C0559g c0559g;
        String strM1042a3;
        C0559g c0559g2;
        String[] strArrSplit;
        int i13 = -1;
        int i14 = 0;
        while (true) {
            xmlPullParser.next();
            if (C0541o0.m1044c(xmlPullParser, TtmlNode.TAG_STYLE)) {
                String strM1042a4 = C0541o0.m1042a(xmlPullParser, TtmlNode.TAG_STYLE);
                C0559g c0559gM1084j = m1084j(xmlPullParser, new C0559g());
                if (strM1042a4 != null) {
                    String strTrim = strM1042a4.trim();
                    if (strTrim.isEmpty()) {
                        strArrSplit = new String[i14];
                    } else {
                        int i15 = C0519d0.f1713a;
                        strArrSplit = strTrim.split("\\s+", i13);
                    }
                    int length = strArrSplit.length;
                    for (int i16 = i14; i16 < length; i16++) {
                        c0559gM1084j.m1100a((C0559g) map.get(strArrSplit[i16]));
                    }
                }
                String str = c0559gM1084j.f1891l;
                if (str != null) {
                    map.put(str, c0559gM1084j);
                }
            } else {
                if (C0541o0.m1044c(xmlPullParser, TtmlNode.TAG_REGION)) {
                    String strM1042a5 = C0541o0.m1042a(xmlPullParser, "id");
                    if (strM1042a5 != null) {
                        String strM1042a6 = C0541o0.m1042a(xmlPullParser, TtmlNode.ATTR_TTS_ORIGIN);
                        if (strM1042a6 == null && (strM1042a3 = C0541o0.m1042a(xmlPullParser, TtmlNode.TAG_STYLE)) != null && (c0559g2 = (C0559g) map.get(strM1042a3)) != null) {
                            strM1042a6 = c0559g2.f1899t;
                        }
                        Pattern pattern = f1860g;
                        Pattern pattern2 = f1859f;
                        if (strM1042a6 != null) {
                            Matcher matcher = pattern2.matcher(strM1042a6);
                            Matcher matcher2 = pattern.matcher(strM1042a6);
                            if (matcher.matches()) {
                                try {
                                    String strGroup = matcher.group(1);
                                    strGroup.getClass();
                                    f10 = Float.parseFloat(strGroup) / 100.0f;
                                    String strGroup2 = matcher.group(2);
                                    strGroup2.getClass();
                                    f11 = Float.parseFloat(strGroup2) / 100.0f;
                                } catch (NumberFormatException unused) {
                                    C0550x.m1062g("Ignoring region with malformed origin: ".concat(strM1042a6));
                                }
                            } else if (!matcher2.matches()) {
                                C0550x.m1062g("Ignoring region with unsupported origin: ".concat(strM1042a6));
                            } else if (bVar == null) {
                                C0550x.m1062g("Ignoring region with missing tts:extent: ".concat(strM1042a6));
                            } else {
                                try {
                                    String strGroup3 = matcher2.group(1);
                                    strGroup3.getClass();
                                    int i17 = Integer.parseInt(strGroup3);
                                    String strGroup4 = matcher2.group(2);
                                    strGroup4.getClass();
                                    int i18 = Integer.parseInt(strGroup4);
                                    float f17 = i17 / bVar.f1867a;
                                    f11 = i18 / bVar.f1868b;
                                    f10 = f17;
                                } catch (NumberFormatException unused2) {
                                    C0550x.m1062g("Ignoring region with malformed origin: ".concat(strM1042a6));
                                }
                            }
                            c0557e = null;
                        } else {
                            f10 = 0.0f;
                            f11 = 0.0f;
                        }
                        String strM1042a7 = C0541o0.m1042a(xmlPullParser, TtmlNode.ATTR_TTS_EXTENT);
                        if (strM1042a7 == null && (strM1042a2 = C0541o0.m1042a(xmlPullParser, TtmlNode.TAG_STYLE)) != null && (c0559g = (C0559g) map.get(strM1042a2)) != null) {
                            strM1042a7 = c0559g.f1900u;
                        }
                        if (strM1042a7 != null) {
                            Matcher matcher3 = pattern2.matcher(strM1042a7);
                            Matcher matcher4 = pattern.matcher(strM1042a7);
                            if (matcher3.matches()) {
                                try {
                                    String strGroup5 = matcher3.group(1);
                                    strGroup5.getClass();
                                    f15 = Float.parseFloat(strGroup5) / 100.0f;
                                    String strGroup6 = matcher3.group(2);
                                    strGroup6.getClass();
                                    f16 = Float.parseFloat(strGroup6) / 100.0f;
                                } catch (NumberFormatException unused3) {
                                    C0532k.m1029g("Ignoring region with malformed extent: ", strM1042a6);
                                    c0557e = null;
                                }
                            } else {
                                if (!matcher4.matches()) {
                                    C0532k.m1029g("Ignoring region with unsupported extent: ", strM1042a6);
                                } else if (bVar == null) {
                                    C0532k.m1029g("Ignoring region with missing tts:extent: ", strM1042a6);
                                } else {
                                    String strGroup7 = matcher4.group(1);
                                    strGroup7.getClass();
                                    int i19 = Integer.parseInt(strGroup7);
                                    String strGroup8 = matcher4.group(2);
                                    strGroup8.getClass();
                                    int i20 = Integer.parseInt(strGroup8);
                                    float f18 = i19 / bVar.f1867a;
                                    f16 = i20 / bVar.f1868b;
                                    f15 = f18;
                                }
                                c0557e = null;
                            }
                            f12 = f15;
                            f13 = f16;
                        } else {
                            f12 = 1.0f;
                            f13 = 1.0f;
                        }
                        String strM1042a8 = C0541o0.m1042a(xmlPullParser, TtmlNode.ATTR_TTS_DISPLAY_ALIGN);
                        if (strM1042a8 != null) {
                            String strM2492l = C1443i.m2492l(strM1042a8);
                            strM2492l.getClass();
                            if (strM2492l.equals(TtmlNode.CENTER)) {
                                f14 = f11 + (f13 / 2.0f);
                                i11 = 1;
                            } else if (strM2492l.equals("after")) {
                                i11 = 2;
                                f14 = f11 + f13;
                            } else {
                                f14 = f11;
                                i11 = 0;
                            }
                        } else {
                            f14 = f11;
                            i11 = 0;
                        }
                        float f19 = 1.0f / i10;
                        String strM1042a9 = C0541o0.m1042a(xmlPullParser, "writingMode");
                        if (strM1042a9 != null) {
                            String strM2492l2 = C1443i.m2492l(strM1042a9);
                            strM2492l2.getClass();
                            switch (strM2492l2) {
                                case "tb":
                                case "tblr":
                                    i12 = 2;
                                    break;
                                case "tbrl":
                                    i12 = 1;
                                    break;
                                default:
                                    i12 = Integer.MIN_VALUE;
                                    break;
                            }
                        } else {
                            i12 = Integer.MIN_VALUE;
                        }
                        c0557e = new C0557e(strM1042a5, f10, f14, 0, i11, f12, f13, 1, f19, i12);
                    } else {
                        c0557e = null;
                    }
                    if (c0557e != null) {
                        map2.put(c0557e.f1869a, c0557e);
                    }
                } else {
                    if (C0541o0.m1044c(xmlPullParser, TtmlNode.TAG_METADATA)) {
                        do {
                            xmlPullParser.next();
                            if (C0541o0.m1044c(xmlPullParser, TtmlNode.TAG_IMAGE) && (strM1042a = C0541o0.m1042a(xmlPullParser, "id")) != null) {
                                map3.put(strM1042a, xmlPullParser.nextText());
                            }
                        } while (!C0541o0.m1043b(xmlPullParser, TtmlNode.TAG_METADATA));
                    }
                    if (C0541o0.m1043b(xmlPullParser, TtmlNode.TAG_HEAD)) {
                        return;
                    }
                    i13 = -1;
                    i14 = 0;
                }
                if (C0541o0.m1043b(xmlPullParser, TtmlNode.TAG_HEAD)) {
                    return;
                }
                i13 = -1;
                i14 = 0;
            }
            if (C0541o0.m1043b(xmlPullParser, TtmlNode.TAG_HEAD)) {
                return;
            }
            i13 = -1;
            i14 = 0;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:6:0x0037  */
    /* JADX INFO: renamed from: i */
    public static C0555c m1083i(XmlPullParser xmlPullParser, C0555c c0555c, HashMap map, a aVar) throws C24304j {
        byte b10;
        String[] strArrSplit;
        int attributeCount = xmlPullParser.getAttributeCount();
        String strSubstring = null;
        C0559g c0559gM1084j = m1084j(xmlPullParser, null);
        long j10 = -9223372036854775807L;
        long jM1085k = -9223372036854775807L;
        long jM1085k2 = -9223372036854775807L;
        long jM1085k3 = -9223372036854775807L;
        String[] strArr = null;
        String str = "";
        int i10 = 0;
        while (i10 < attributeCount) {
            long j11 = j10;
            String attributeName = xmlPullParser.getAttributeName(i10);
            String attributeValue = xmlPullParser.getAttributeValue(i10);
            attributeName.getClass();
            switch (attributeName) {
                case "region":
                    if (!map.containsKey(attributeValue)) {
                        break;
                    } else {
                        str = attributeValue;
                        break;
                    }
                    break;
                case "dur":
                    jM1085k3 = m1085k(attributeValue, aVar);
                    break;
                case "end":
                    jM1085k2 = m1085k(attributeValue, aVar);
                    break;
                case "begin":
                    jM1085k = m1085k(attributeValue, aVar);
                    break;
                case "style":
                    String strTrim = attributeValue.trim();
                    if (strTrim.isEmpty()) {
                        strArrSplit = new String[0];
                        b10 = -1;
                    } else {
                        int i11 = C0519d0.f1713a;
                        b10 = -1;
                        strArrSplit = strTrim.split("\\s+", -1);
                    }
                    if (strArrSplit.length <= 0) {
                        break;
                    } else {
                        strArr = strArrSplit;
                        break;
                    }
                    break;
                case "backgroundImage":
                    if (attributeValue.startsWith("#")) {
                        strSubstring = attributeValue.substring(1);
                        break;
                    }
                default:
                    break;
            }
            i10++;
            j10 = j11;
        }
        long j12 = j10;
        if (c0555c != null) {
            long j13 = c0555c.f1845d;
            if (j13 != j12) {
                if (jM1085k != j12) {
                    jM1085k += j13;
                }
                if (jM1085k2 != j12) {
                    jM1085k2 += j13;
                }
            }
        }
        long j14 = jM1085k;
        if (jM1085k2 == j12) {
            if (jM1085k3 != j12) {
                jM1085k2 = j14 + jM1085k3;
            } else if (c0555c != null) {
                long j15 = c0555c.f1846e;
                if (j15 != j12) {
                    jM1085k2 = j15;
                }
            }
        }
        return new C0555c(xmlPullParser.getName(), null, j14, jM1085k2, c0559gM1084j, strArr, str, strSubstring, c0555c);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:122:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:153:0x0227  */
    /* JADX WARN: Code duplicated, block: B:194:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:195:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:198:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:200:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:206:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:208:0x0306  */
    /* JADX WARN: Code duplicated, block: B:209:0x0308  */
    /* JADX WARN: Code duplicated, block: B:211:0x030e  */
    /* JADX WARN: Code duplicated, block: B:212:0x0310  */
    /* JADX WARN: Code duplicated, block: B:214:0x0313  */
    /* JADX WARN: Code duplicated, block: B:216:0x0316  */
    /* JADX WARN: Code duplicated, block: B:217:0x0318  */
    /* JADX WARN: Code duplicated, block: B:218:0x031a  */
    /* JADX WARN: Code duplicated, block: B:248:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:287:0x0483  */
    /* JADX WARN: Code duplicated, block: B:313:0x04fd  */
    /* JADX WARN: Code duplicated, block: B:6:0x0030  */
    /* JADX WARN: Code duplicated, block: B:79:0x0120  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Switch 'out' block B:280:0x0443 for B:273:0x0416 already processed. Defaulting to fallback option. */
    /* JADX WARN: Type inference failed for: r11v63 */
    /* JADX WARN: Type inference failed for: r11v64 */
    /* JADX WARN: Type inference failed for: r11v65 */
    /* JADX WARN: Type inference failed for: r11v66 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v49 */
    /* JADX WARN: Type inference failed for: r12v51 */
    /* JADX WARN: Type inference failed for: r12v53 */
    /* JADX WARN: Type inference failed for: r12v55 */
    /* JADX WARN: Type inference failed for: r12v57 */
    /* JADX WARN: Type inference failed for: r12v58 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v60 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r13v22 */
    /* JADX WARN: Type inference failed for: r13v24 */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r13v28 */
    /* JADX WARN: Type inference failed for: r13v30 */
    /* JADX WARN: Type inference failed for: r13v32 */
    /* JADX WARN: Type inference failed for: r13v34 */
    /* JADX WARN: Type inference failed for: r13v35 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v87 */
    /* JADX INFO: renamed from: j */
    public static C0559g m1084j(XmlPullParser xmlPullParser, C0559g c0559g) {
        ?? r13;
        ?? r12;
        byte b10;
        C6825t0 c6825t0;
        Object next;
        String str;
        int iHashCode;
        byte b11;
        int i10;
        C0554b c0554b;
        ?? r14;
        XmlPullParser xmlPullParser2 = xmlPullParser;
        String str2 = "after";
        int attributeCount = xmlPullParser2.getAttributeCount();
        boolean z10 = false;
        C0559g c0559gM1077c = c0559g;
        int i11 = 0;
        while (i11 < attributeCount) {
            String attributeValue = xmlPullParser2.getAttributeValue(i11);
            String attributeName = xmlPullParser2.getAttributeName(i11);
            attributeName.getClass();
            Layout.Alignment alignment = null;
            switch (attributeName.hashCode()) {
                case -1550943582:
                    if (!attributeName.equals(TtmlNode.ATTR_TTS_FONT_STYLE)) {
                        r13 = -1;
                    } else {
                        r13 = z10 ? 1 : 0;
                    }
                    break;
                case -1289044182:
                    if (!attributeName.equals(TtmlNode.ATTR_TTS_EXTENT)) {
                        r13 = -1;
                    } else {
                        r13 = 1;
                    }
                    break;
                case -1224696685:
                    if (!attributeName.equals(TtmlNode.ATTR_TTS_FONT_FAMILY)) {
                        r13 = -1;
                    } else {
                        r13 = 2;
                    }
                    break;
                case -1065511464:
                    if (!attributeName.equals(TtmlNode.ATTR_TTS_TEXT_ALIGN)) {
                        r13 = -1;
                    } else {
                        r13 = 3;
                    }
                    break;
                case -1008619738:
                    if (!attributeName.equals(TtmlNode.ATTR_TTS_ORIGIN)) {
                        r13 = -1;
                    } else {
                        r13 = 4;
                    }
                    break;
                case -879295043:
                    if (!attributeName.equals(TtmlNode.ATTR_TTS_TEXT_DECORATION)) {
                        r13 = -1;
                    } else {
                        r13 = 5;
                    }
                    break;
                case -734428249:
                    if (!attributeName.equals(TtmlNode.ATTR_TTS_FONT_WEIGHT)) {
                        r13 = -1;
                    } else {
                        r13 = 6;
                    }
                    break;
                case 3355:
                    if (!attributeName.equals("id")) {
                        r13 = -1;
                    } else {
                        r13 = 7;
                    }
                    break;
                case 3511770:
                    if (!attributeName.equals("ruby")) {
                        r13 = -1;
                    } else {
                        r13 = 8;
                    }
                    break;
                case 94842723:
                    if (!attributeName.equals(TtmlNode.ATTR_TTS_COLOR)) {
                        r13 = -1;
                    } else {
                        r13 = 9;
                    }
                    break;
                case 109403361:
                    if (!attributeName.equals("shear")) {
                        r13 = -1;
                    } else {
                        r13 = 10;
                    }
                    break;
                case 110138194:
                    if (!attributeName.equals("textCombine")) {
                        r13 = -1;
                    } else {
                        r13 = 11;
                    }
                    break;
                case 365601008:
                    if (!attributeName.equals(TtmlNode.ATTR_TTS_FONT_SIZE)) {
                        r13 = -1;
                    } else {
                        r13 = 12;
                    }
                    break;
                case 921125321:
                    if (!attributeName.equals("textEmphasis")) {
                        r13 = -1;
                    } else {
                        r13 = 13;
                    }
                    break;
                case 1115953443:
                    if (!attributeName.equals("rubyPosition")) {
                        r13 = -1;
                    } else {
                        r13 = 14;
                    }
                    break;
                case 1287124693:
                    if (!attributeName.equals(TtmlNode.ATTR_TTS_BACKGROUND_COLOR)) {
                        r13 = -1;
                    } else {
                        r13 = 15;
                    }
                    break;
                case 1754920356:
                    if (!attributeName.equals("multiRowAlign")) {
                        r13 = -1;
                    } else {
                        r13 = 16;
                    }
                    break;
                default:
                    r13 = -1;
                    break;
            }
            switch (r13) {
                case 0:
                    str2 = str2;
                    c0559gM1077c = m1077c(c0559gM1077c);
                    c0559gM1077c.f1888i = TtmlNode.ITALIC.equalsIgnoreCase(attributeValue) ? 1 : 0;
                    break;
                case 1:
                    str2 = str2;
                    c0559gM1077c = m1077c(c0559gM1077c);
                    c0559gM1077c.f1900u = attributeValue;
                    break;
                case 2:
                    str2 = str2;
                    c0559gM1077c = m1077c(c0559gM1077c);
                    c0559gM1077c.f1880a = attributeValue;
                    break;
                case 3:
                    str2 = str2;
                    c0559gM1077c = m1077c(c0559gM1077c);
                    String strM2492l = C1443i.m2492l(attributeValue);
                    strM2492l.getClass();
                    switch (strM2492l.hashCode()) {
                        case -1364013995:
                            if (!strM2492l.equals(TtmlNode.CENTER)) {
                                r12 = -1;
                            } else {
                                r12 = z10 ? 1 : 0;
                            }
                            break;
                        case 100571:
                            if (!strM2492l.equals(TtmlNode.END)) {
                                r12 = -1;
                            } else {
                                r12 = 1;
                            }
                            break;
                        case 3317767:
                            if (!strM2492l.equals(TtmlNode.LEFT)) {
                                r12 = -1;
                            } else {
                                r12 = 2;
                            }
                            break;
                        case 108511772:
                            if (!strM2492l.equals(TtmlNode.RIGHT)) {
                                r12 = -1;
                            } else {
                                r12 = 3;
                            }
                            break;
                        case 109757538:
                            if (!strM2492l.equals(TtmlNode.START)) {
                                r12 = -1;
                            } else {
                                r12 = 4;
                            }
                            break;
                        default:
                            r12 = -1;
                            break;
                    }
                    switch (r12) {
                        case 0:
                            alignment = Layout.Alignment.ALIGN_CENTER;
                            break;
                        case 1:
                        case 3:
                            alignment = Layout.Alignment.ALIGN_OPPOSITE;
                            break;
                        case 2:
                        case 4:
                            alignment = Layout.Alignment.ALIGN_NORMAL;
                            break;
                    }
                    c0559gM1077c.f1894o = alignment;
                    break;
                case 4:
                    str2 = str2;
                    c0559gM1077c = m1077c(c0559gM1077c);
                    c0559gM1077c.f1899t = attributeValue;
                    break;
                case 5:
                    str2 = str2;
                    String strM2492l2 = C1443i.m2492l(attributeValue);
                    strM2492l2.getClass();
                    switch (strM2492l2) {
                        case "nounderline":
                            z10 = false;
                            c0559gM1077c = m1077c(c0559gM1077c);
                            c0559gM1077c.f1886g = 0;
                            break;
                        case "underline":
                            z10 = false;
                            c0559gM1077c = m1077c(c0559gM1077c);
                            c0559gM1077c.f1886g = 1;
                            break;
                        case "nolinethrough":
                            c0559gM1077c = m1077c(c0559gM1077c);
                            z10 = false;
                            c0559gM1077c.f1885f = 0;
                            break;
                        case "linethrough":
                            c0559gM1077c = m1077c(c0559gM1077c);
                            c0559gM1077c.f1885f = 1;
                        default:
                            z10 = false;
                            break;
                    }
                    break;
                case 6:
                    str2 = str2;
                    c0559gM1077c = m1077c(c0559gM1077c);
                    c0559gM1077c.f1887h = TtmlNode.BOLD.equalsIgnoreCase(attributeValue) ? 1 : 0;
                    z10 = false;
                    break;
                case 7:
                    str2 = str2;
                    if (TtmlNode.TAG_STYLE.equals(xmlPullParser.getName())) {
                        c0559gM1077c = m1077c(c0559gM1077c);
                        c0559gM1077c.f1891l = attributeValue;
                    }
                    z10 = false;
                    break;
                case 8:
                    str2 = str2;
                    String strM2492l3 = C1443i.m2492l(attributeValue);
                    strM2492l3.getClass();
                    switch (strM2492l3) {
                        case "baseContainer":
                        case "base":
                            c0559gM1077c = m1077c(c0559gM1077c);
                            c0559gM1077c.f1892m = 2;
                            break;
                        case "container":
                            c0559gM1077c = m1077c(c0559gM1077c);
                            c0559gM1077c.f1892m = 1;
                            break;
                        case "delimiter":
                            c0559gM1077c = m1077c(c0559gM1077c);
                            c0559gM1077c.f1892m = 4;
                            break;
                        case "textContainer":
                        case "text":
                            c0559gM1077c = m1077c(c0559gM1077c);
                            c0559gM1077c.f1892m = 3;
                            break;
                        default:
                            break;
                    }
                    z10 = false;
                    break;
                case 9:
                    str2 = str2;
                    c0559gM1077c = m1077c(c0559gM1077c);
                    try {
                        c0559gM1077c.f1881b = C0536m.m1034a(attributeValue, false);
                        c0559gM1077c.f1882c = true;
                    } catch (IllegalArgumentException unused) {
                        C0532k.m1029g("Failed parsing color value: ", attributeValue);
                    }
                    z10 = false;
                    break;
                case 10:
                    str2 = str2;
                    C0559g c0559gM1077c2 = m1077c(c0559gM1077c);
                    Matcher matcher = f1858e.matcher(attributeValue);
                    float fMin = Float.MAX_VALUE;
                    if (matcher.matches()) {
                        try {
                            String strGroup = matcher.group(1);
                            strGroup.getClass();
                            fMin = Math.min(100.0f, Math.max(-100.0f, Float.parseFloat(strGroup)));
                        } catch (NumberFormatException e10) {
                            C0550x.m1063h("Failed to parse shear: " + attributeValue, e10);
                        }
                    } else {
                        C0532k.m1029g("Invalid value for shear: ", attributeValue);
                    }
                    c0559gM1077c2.f1898s = fMin;
                    c0559gM1077c = c0559gM1077c2;
                    z10 = false;
                    break;
                case 11:
                    str2 = str2;
                    String strM2492l4 = C1443i.m2492l(attributeValue);
                    strM2492l4.getClass();
                    if (strM2492l4.equals("all")) {
                        c0559gM1077c = m1077c(c0559gM1077c);
                        c0559gM1077c.f1896q = 1;
                    } else if (strM2492l4.equals("none")) {
                        c0559gM1077c = m1077c(c0559gM1077c);
                        c0559gM1077c.f1896q = 0;
                    }
                    z10 = false;
                    break;
                case 12:
                    str2 = str2;
                    try {
                        c0559gM1077c = m1077c(c0559gM1077c);
                        m1080f(attributeValue, c0559gM1077c);
                    } catch (C24304j unused2) {
                        C0532k.m1029g("Failed parsing fontSize value: ", attributeValue);
                    }
                    z10 = false;
                    break;
                case 13:
                    c0559gM1077c = m1077c(c0559gM1077c);
                    Pattern pattern = C0554b.f1834d;
                    if (attributeValue == null) {
                        c0554b = null;
                    } else {
                        String strM2492l5 = C1443i.m2492l(attributeValue.trim());
                        if (strM2492l5.isEmpty()) {
                            c0554b = null;
                        } else {
                            String[] strArrSplit = TextUtils.split(strM2492l5, C0554b.f1834d);
                            int length = strArrSplit.length;
                            AbstractC6772L abstractC6772LM9152u = length != 0 ? length != 1 ? AbstractC6772L.m9152u(strArrSplit.length, (Object[]) strArrSplit.clone()) : new C6831w0(strArrSplit[z10 ? 1 : 0]) : C6815o0.f23141k;
                            C6825t0 c6825t1 = new C6825t0(C6829v0.m9235d(C0554b.f1838h, abstractC6772LM9152u));
                            String str3 = (String) (c6825t1.hasNext() ? c6825t1.next() : "outside");
                            int iHashCode2 = str3.hashCode();
                            if (iHashCode2 != -1392885889) {
                                if (iHashCode2 != -1106037339) {
                                    if (iHashCode2 == 92734940 && str3.equals(str2)) {
                                        b10 = 0;
                                    } else {
                                        b10 = -1;
                                    }
                                } else if (str3.equals("outside")) {
                                    b10 = 1;
                                } else {
                                    b10 = -1;
                                }
                            } else if (str3.equals("before")) {
                                b10 = 2;
                            } else {
                                b10 = -1;
                            }
                            int i12 = b10 != 0 ? b10 != 1 ? 1 : -2 : 2;
                            C6827u0 c6827u0M9235d = C6829v0.m9235d(C0554b.f1835e, abstractC6772LM9152u);
                            if (c6827u0M9235d.isEmpty()) {
                                C6827u0 c6827u0M9235d2 = C6829v0.m9235d(C0554b.f1837g, abstractC6772LM9152u);
                                C6827u0 c6827u0M9235d3 = C6829v0.m9235d(C0554b.f1836f, abstractC6772LM9152u);
                                if (c6827u0M9235d2.isEmpty() && c6827u0M9235d3.isEmpty()) {
                                    c0554b = new C0554b(-1, 0, i12);
                                } else {
                                    C6825t0 c6825t2 = new C6825t0(c6827u0M9235d2);
                                    String str4 = (String) (c6825t2.hasNext() ? c6825t2.next() : "filled");
                                    int iHashCode3 = str4.hashCode();
                                    if (iHashCode3 != -1274499742) {
                                        int i13 = (iHashCode3 == 3417674 && str4.equals("open")) ? 2 : 1;
                                        c6825t0 = new C6825t0(c6827u0M9235d3);
                                        if (c6825t0.hasNext()) {
                                            next = c6825t0.next();
                                        } else {
                                            next = "circle";
                                        }
                                        str = (String) next;
                                        iHashCode = str.hashCode();
                                        if (iHashCode != -1360216880) {
                                            if (iHashCode != -905816648) {
                                                if (iHashCode != 99657 && str.equals("dot")) {
                                                    b11 = 0;
                                                } else {
                                                    b11 = -1;
                                                }
                                            } else if (str.equals("sesame")) {
                                                b11 = 1;
                                            } else {
                                                b11 = -1;
                                            }
                                        } else if (str.equals("circle")) {
                                            b11 = 2;
                                        } else {
                                            b11 = -1;
                                        }
                                        if (b11 != 0) {
                                            i10 = 2;
                                        } else if (b11 != 1) {
                                            i10 = 1;
                                        } else {
                                            i10 = 3;
                                        }
                                        c0554b = new C0554b(i10, i13, i12);
                                    } else {
                                        str4.equals("filled");
                                    }
                                    c6825t0 = new C6825t0(c6827u0M9235d3);
                                    if (c6825t0.hasNext()) {
                                        next = c6825t0.next();
                                    } else {
                                        next = "circle";
                                    }
                                    str = (String) next;
                                    iHashCode = str.hashCode();
                                    if (iHashCode != -1360216880) {
                                        if (iHashCode != -905816648) {
                                            if (iHashCode != 99657) {
                                                b11 = -1;
                                            } else {
                                                b11 = 0;
                                            }
                                        } else if (str.equals("sesame")) {
                                            b11 = 1;
                                        } else {
                                            b11 = -1;
                                        }
                                    } else if (str.equals("circle")) {
                                        b11 = 2;
                                    } else {
                                        b11 = -1;
                                    }
                                    if (b11 != 0) {
                                        i10 = 2;
                                    } else if (b11 != 1) {
                                        i10 = 1;
                                    } else {
                                        i10 = 3;
                                    }
                                    c0554b = new C0554b(i10, i13, i12);
                                }
                            } else {
                                String str5 = (String) new C6825t0(c6827u0M9235d).next();
                                int iHashCode4 = str5.hashCode();
                                if (iHashCode4 != 3005871) {
                                    int i14 = (iHashCode4 == 3387192 && str5.equals("none")) ? 0 : -1;
                                    c0554b = new C0554b(i14, 0, i12);
                                } else {
                                    str5.equals("auto");
                                }
                                c0554b = new C0554b(i14, 0, i12);
                            }
                        }
                    }
                    c0559gM1077c.f1897r = c0554b;
                    z10 = false;
                    break;
                case 14:
                    String strM2492l6 = C1443i.m2492l(attributeValue);
                    strM2492l6.getClass();
                    if (strM2492l6.equals("before")) {
                        c0559gM1077c = m1077c(c0559gM1077c);
                        c0559gM1077c.f1893n = 1;
                    } else if (strM2492l6.equals(str2)) {
                        c0559gM1077c = m1077c(c0559gM1077c);
                        c0559gM1077c.f1893n = 2;
                    }
                    str2 = str2;
                    break;
                case 15:
                    c0559gM1077c = m1077c(c0559gM1077c);
                    try {
                        c0559gM1077c.f1883d = C0536m.m1034a(attributeValue, z10);
                        c0559gM1077c.f1884e = true;
                    } catch (IllegalArgumentException unused3) {
                        C0532k.m1029g("Failed parsing background value: ", attributeValue);
                    }
                    str2 = str2;
                    break;
                case 16:
                    c0559gM1077c = m1077c(c0559gM1077c);
                    String strM2492l7 = C1443i.m2492l(attributeValue);
                    strM2492l7.getClass();
                    switch (strM2492l7.hashCode()) {
                        case -1364013995:
                            if (!strM2492l7.equals(TtmlNode.CENTER)) {
                                r14 = -1;
                            } else {
                                r14 = z10 ? 1 : 0;
                            }
                            break;
                        case 100571:
                            if (!strM2492l7.equals(TtmlNode.END)) {
                                r14 = -1;
                            } else {
                                r14 = 1;
                            }
                            break;
                        case 3317767:
                            if (!strM2492l7.equals(TtmlNode.LEFT)) {
                                r14 = -1;
                            } else {
                                r14 = 2;
                            }
                            break;
                        case 108511772:
                            if (!strM2492l7.equals(TtmlNode.RIGHT)) {
                                r14 = -1;
                            } else {
                                r14 = 3;
                            }
                            break;
                        case 109757538:
                            if (!strM2492l7.equals(TtmlNode.START)) {
                                r14 = -1;
                            } else {
                                r14 = 4;
                            }
                            break;
                        default:
                            r14 = -1;
                            break;
                    }
                    switch (r14) {
                        case 0:
                            alignment = Layout.Alignment.ALIGN_CENTER;
                            break;
                        case 1:
                        case 3:
                            alignment = Layout.Alignment.ALIGN_OPPOSITE;
                            break;
                        case 2:
                        case 4:
                            alignment = Layout.Alignment.ALIGN_NORMAL;
                            break;
                    }
                    c0559gM1077c.f1895p = alignment;
                    str2 = str2;
                    break;
                default:
                    str2 = str2;
                    z10 = false;
                    break;
            }
            i11++;
            xmlPullParser2 = xmlPullParser;
            str2 = str2;
        }
        return c0559gM1077c;
    }

    /* JADX INFO: renamed from: k */
    public static long m1085k(String str, a aVar) throws C24304j {
        double d10;
        double d11;
        byte b10 = 4;
        Matcher matcher = f1855b.matcher(str);
        if (matcher.matches()) {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            double d12 = Long.parseLong(strGroup) * 3600;
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            double d13 = d12 + (Long.parseLong(strGroup2) * 60);
            String strGroup3 = matcher.group(3);
            strGroup3.getClass();
            double d14 = d13 + Long.parseLong(strGroup3);
            String strGroup4 = matcher.group(4);
            double d15 = d14 + (strGroup4 != null ? Double.parseDouble(strGroup4) : 0.0d);
            String strGroup5 = matcher.group(5);
            double d16 = d15 + (strGroup5 != null ? Long.parseLong(strGroup5) / aVar.f1864a : 0.0d);
            String strGroup6 = matcher.group(6);
            return (long) ((d16 + (strGroup6 != null ? (Long.parseLong(strGroup6) / ((double) aVar.f1865b)) / ((double) aVar.f1864a) : 0.0d)) * 1000000.0d);
        }
        Matcher matcher2 = f1856c.matcher(str);
        if (!matcher2.matches()) {
            throw new C24304j(C0001b.m5e("Malformed time expression: ", str));
        }
        String strGroup7 = matcher2.group(1);
        strGroup7.getClass();
        double d17 = Double.parseDouble(strGroup7);
        String strGroup8 = matcher2.group(2);
        strGroup8.getClass();
        switch (strGroup8.hashCode()) {
            case 102:
                b10 = !strGroup8.equals("f") ? (byte) -1 : (byte) 0;
                break;
            case 104:
                b10 = !strGroup8.equals("h") ? (byte) -1 : (byte) 1;
                break;
            case 109:
                b10 = !strGroup8.equals("m") ? (byte) -1 : (byte) 2;
                break;
            case C13449BR.displayTextTitle /* 116 */:
                b10 = !strGroup8.equals("t") ? (byte) -1 : (byte) 3;
                break;
            case 3494:
                if (!strGroup8.equals("ms")) {
                    b10 = -1;
                }
                break;
            default:
                b10 = -1;
                break;
        }
        switch (b10) {
            case 0:
                d10 = aVar.f1864a;
                d17 /= d10;
                return (long) (d17 * 1000000.0d);
            case 1:
                d11 = 3600.0d;
                break;
            case 2:
                d11 = 60.0d;
                break;
            case 3:
                d10 = aVar.f1866c;
                d17 /= d10;
                return (long) (d17 * 1000000.0d);
            case 4:
                d10 = 1000.0d;
                d17 /= d10;
                return (long) (d17 * 1000000.0d);
            default:
                return (long) (d17 * 1000000.0d);
        }
        d17 *= d11;
        return (long) (d17 * 1000000.0d);
    }

    /* JADX INFO: renamed from: l */
    public static b m1086l(XmlPullParser xmlPullParser) {
        String strM1042a = C0541o0.m1042a(xmlPullParser, TtmlNode.ATTR_TTS_EXTENT);
        if (strM1042a == null) {
            return null;
        }
        Matcher matcher = f1860g.matcher(strM1042a);
        if (!matcher.matches()) {
            C0550x.m1062g("Ignoring non-pixel tts extent: ".concat(strM1042a));
            return null;
        }
        try {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            int i10 = Integer.parseInt(strGroup);
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            return new b(i10, Integer.parseInt(strGroup2));
        } catch (NumberFormatException unused) {
            C0550x.m1062g("Ignoring malformed tts extent: ".concat(strM1042a));
            return null;
        }
    }

    @Override // p924w4.InterfaceC24308n
    /* JADX INFO: renamed from: a */
    public final InterfaceC24302h mo1087a(byte[] bArr, int i10, int i11) {
        try {
            XmlPullParser xmlPullParserNewPullParser = this.f1863a.newPullParser();
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            map2.put("", new C0557e("", -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE));
            b bVarM1086l = null;
            xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(bArr, i10, i11), null);
            ArrayDeque arrayDeque = new ArrayDeque();
            a aVarM1081g = f1862i;
            int i12 = 0;
            int iM1079e = 15;
            C0560h c0560h = null;
            for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.getEventType()) {
                C0555c c0555c = (C0555c) arrayDeque.peek();
                if (i12 == 0) {
                    String name = xmlPullParserNewPullParser.getName();
                    if (eventType == 2) {
                        if (TtmlNode.TAG_TT.equals(name)) {
                            aVarM1081g = m1081g(xmlPullParserNewPullParser);
                            iM1079e = m1079e(xmlPullParserNewPullParser);
                            bVarM1086l = m1086l(xmlPullParserNewPullParser);
                        }
                        a aVar = aVarM1081g;
                        b bVar = bVarM1086l;
                        int i13 = iM1079e;
                        if (m1078d(name)) {
                            if (TtmlNode.TAG_HEAD.equals(name)) {
                                m1082h(xmlPullParserNewPullParser, map, i13, bVar, map2, map3);
                            } else {
                                try {
                                    C0555c c0555cM1083i = m1083i(xmlPullParserNewPullParser, c0555c, map2, aVar);
                                    arrayDeque.push(c0555cM1083i);
                                    if (c0555c != null) {
                                        if (c0555c.f1854m == null) {
                                            c0555c.f1854m = new ArrayList();
                                        }
                                        c0555c.f1854m.add(c0555cM1083i);
                                    }
                                } catch (C24304j e10) {
                                    C0550x.m1063h("Suppressing parser error", e10);
                                    i12++;
                                }
                            }
                            iM1079e = i13;
                            bVarM1086l = bVar;
                            aVarM1081g = aVar;
                        } else {
                            C0550x.m1061f("Ignoring unsupported tag: " + xmlPullParserNewPullParser.getName());
                        }
                        i12++;
                        iM1079e = i13;
                        bVarM1086l = bVar;
                        aVarM1081g = aVar;
                    } else if (eventType == 4) {
                        c0555c.getClass();
                        C0555c c0555cM1068a = C0555c.m1068a(xmlPullParserNewPullParser.getText());
                        if (c0555c.f1854m == null) {
                            c0555c.f1854m = new ArrayList();
                        }
                        c0555c.f1854m.add(c0555cM1068a);
                    } else if (eventType == 3) {
                        if (xmlPullParserNewPullParser.getName().equals(TtmlNode.TAG_TT)) {
                            C0555c c0555c2 = (C0555c) arrayDeque.peek();
                            c0555c2.getClass();
                            c0560h = new C0560h(c0555c2, map, map2, map3);
                        }
                        arrayDeque.pop();
                    }
                } else if (eventType == 2) {
                    i12++;
                } else if (eventType == 3) {
                    i12--;
                }
                xmlPullParserNewPullParser.next();
            }
            c0560h.getClass();
            return c0560h;
        } catch (IOException e11) {
            throw new IllegalStateException("Unexpected error when reading input.", e11);
        } catch (XmlPullParserException e12) {
            throw new IllegalStateException("Unable to decode source", e12);
        }
    }

    @Override // p924w4.InterfaceC24308n
    /* JADX INFO: renamed from: b */
    public final void mo182b(byte[] bArr, int i10, int i11, InterfaceC24308n.b bVar, InterfaceC0540o<C24297c> interfaceC0540o) {
        C24300f.m30520b(mo1087a(bArr, i10, i11), bVar, interfaceC0540o);
    }
}
