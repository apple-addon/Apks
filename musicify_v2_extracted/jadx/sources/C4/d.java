package C4;

import C3.C0993k;
import C3.C0995m;
import C3.C1005x;
import C3.InterfaceC0997o;
import C3.d0;
import C3.o0;
import F3.m;
import Fi.i;
import Uf.L;
import Uf.t0;
import Uf.u0;
import Uf.v0;
import Uf.w0;
import android.text.Layout;
import android.text.TextUtils;
import com.apple.android.music.playback.BR;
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
import p450w4.j;
import p450w4.n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d implements n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Pattern f1860b = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f1861c = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Pattern f1862d = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Pattern f1863e = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Pattern f1864f = Pattern.compile("^([-+]?\\d+\\.?\\d*?)% ([-+]?\\d+\\.?\\d*?)%$");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Pattern f1865g = Pattern.compile("^([-+]?\\d+\\.?\\d*?)px ([-+]?\\d+\\.?\\d*?)px$");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Pattern f1866h = Pattern.compile("^(\\d+) (\\d+)$");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f1867i = new a(30.0f, 1, 1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final XmlPullParserFactory f1868a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f1869a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f1870b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f1871c;

        public a(float f10, int i10, int i11) {
            this.f1869a = f10;
            this.f1870b = i10;
            this.f1871c = i11;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f1872a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f1873b;

        public b(int i10, int i11) {
            this.f1872a = i10;
            this.f1873b = i11;
        }
    }

    public d() {
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            this.f1868a = xmlPullParserFactoryNewInstance;
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e10) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e10);
        }
    }

    public static g c(g gVar) {
        return gVar == null ? new g() : gVar;
    }

    public static boolean d(String str) {
        return str.equals(TtmlNode.TAG_TT) || str.equals(TtmlNode.TAG_HEAD) || str.equals(TtmlNode.TAG_BODY) || str.equals(TtmlNode.TAG_DIV) || str.equals("p") || str.equals(TtmlNode.TAG_SPAN) || str.equals(TtmlNode.TAG_BR) || str.equals(TtmlNode.TAG_STYLE) || str.equals(TtmlNode.TAG_STYLING) || str.equals(TtmlNode.TAG_LAYOUT) || str.equals(TtmlNode.TAG_REGION) || str.equals(TtmlNode.TAG_METADATA) || str.equals(TtmlNode.TAG_IMAGE) || str.equals("data") || str.equals(TtmlNode.TAG_INFORMATION);
    }

    public static int e(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
        if (attributeValue == null) {
            return 15;
        }
        Matcher matcher = f1866h.matcher(attributeValue);
        if (!matcher.matches()) {
            C1005x.g("Ignoring malformed cell resolution: ".concat(attributeValue));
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
            m.l("Invalid cell resolution %s %s", i10, i11, z10);
            return i11;
        } catch (NumberFormatException unused) {
            C1005x.g("Ignoring malformed cell resolution: ".concat(attributeValue));
            return 15;
        }
    }

    public static void f(String str, g gVar) throws j {
        Matcher matcher;
        int i10 = d0.f1720a;
        String[] strArrSplit = str.split("\\s+", -1);
        int length = strArrSplit.length;
        Pattern pattern = f1862d;
        if (length == 1) {
            matcher = pattern.matcher(str);
        } else {
            if (strArrSplit.length != 2) {
                throw new j(G8.m.b(strArrSplit.length, ".", new StringBuilder("Invalid number of entries for fontSize: ")));
            }
            matcher = pattern.matcher(strArrSplit[1]);
            C1005x.g("Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        }
        if (!matcher.matches()) {
            throw new j(F9.j.c("Invalid expression for fontSize: '", str, "'."));
        }
        String strGroup = matcher.group(3);
        strGroup.getClass();
        switch (strGroup) {
            case "%":
                gVar.f1894j = 3;
                break;
            case "em":
                gVar.f1894j = 2;
                break;
            case "px":
                gVar.f1894j = 1;
                break;
            default:
                throw new j(F9.j.c("Invalid unit for fontSize: '", strGroup, "'."));
        }
        String strGroup2 = matcher.group(1);
        strGroup2.getClass();
        gVar.f1895k = Float.parseFloat(strGroup2);
    }

    public static a g(XmlPullParser xmlPullParser) {
        float f10;
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
        int i10 = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        String attributeValue2 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if (attributeValue2 != null) {
            int i11 = d0.f1720a;
            String[] strArrSplit = attributeValue2.split(" ", -1);
            m.m("frameRateMultiplier doesn't have 2 parts", strArrSplit.length == 2);
            f10 = Integer.parseInt(strArrSplit[0]) / Integer.parseInt(strArrSplit[1]);
        } else {
            f10 = 1.0f;
        }
        a aVar = f1867i;
        int i12 = aVar.f1870b;
        String attributeValue3 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if (attributeValue3 != null) {
            i12 = Integer.parseInt(attributeValue3);
        }
        String attributeValue4 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        return new a(i10 * f10, i12, attributeValue4 != null ? Integer.parseInt(attributeValue4) : aVar.f1871c);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:103:0x020b  */
    /* JADX WARN: Code duplicated, block: B:120:0x025c A[LOOP:0: B:3:0x000a->B:120:0x025c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:127:0x025b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:86:0x01df  */
    public static void h(XmlPullParser xmlPullParser, HashMap map, int i10, b bVar, HashMap map2, HashMap map3) throws XmlPullParserException, IOException {
        String strA;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        int i11;
        int i12;
        e eVar;
        float f15;
        float f16;
        String strA2;
        g gVar;
        String strA3;
        g gVar2;
        String[] strArrSplit;
        int i13 = -1;
        int i14 = 0;
        while (true) {
            xmlPullParser.next();
            if (o0.c(xmlPullParser, TtmlNode.TAG_STYLE)) {
                String strA4 = o0.a(xmlPullParser, TtmlNode.TAG_STYLE);
                g gVarJ = j(xmlPullParser, new g());
                if (strA4 != null) {
                    String strTrim = strA4.trim();
                    if (strTrim.isEmpty()) {
                        strArrSplit = new String[i14];
                    } else {
                        int i15 = d0.f1720a;
                        strArrSplit = strTrim.split("\\s+", i13);
                    }
                    int length = strArrSplit.length;
                    for (int i16 = i14; i16 < length; i16++) {
                        gVarJ.a((g) map.get(strArrSplit[i16]));
                    }
                }
                String str = gVarJ.l;
                if (str != null) {
                    map.put(str, gVarJ);
                }
            } else {
                if (o0.c(xmlPullParser, TtmlNode.TAG_REGION)) {
                    String strA5 = o0.a(xmlPullParser, "id");
                    if (strA5 != null) {
                        String strA6 = o0.a(xmlPullParser, TtmlNode.ATTR_TTS_ORIGIN);
                        if (strA6 == null && (strA3 = o0.a(xmlPullParser, TtmlNode.TAG_STYLE)) != null && (gVar2 = (g) map.get(strA3)) != null) {
                            strA6 = gVar2.f1903t;
                        }
                        Pattern pattern = f1865g;
                        Pattern pattern2 = f1864f;
                        if (strA6 != null) {
                            Matcher matcher = pattern2.matcher(strA6);
                            Matcher matcher2 = pattern.matcher(strA6);
                            if (matcher.matches()) {
                                try {
                                    String strGroup = matcher.group(1);
                                    strGroup.getClass();
                                    f10 = Float.parseFloat(strGroup) / 100.0f;
                                    String strGroup2 = matcher.group(2);
                                    strGroup2.getClass();
                                    f11 = Float.parseFloat(strGroup2) / 100.0f;
                                } catch (NumberFormatException unused) {
                                    C1005x.g("Ignoring region with malformed origin: ".concat(strA6));
                                }
                            } else if (!matcher2.matches()) {
                                C1005x.g("Ignoring region with unsupported origin: ".concat(strA6));
                            } else if (bVar == null) {
                                C1005x.g("Ignoring region with missing tts:extent: ".concat(strA6));
                            } else {
                                try {
                                    String strGroup3 = matcher2.group(1);
                                    strGroup3.getClass();
                                    int i17 = Integer.parseInt(strGroup3);
                                    String strGroup4 = matcher2.group(2);
                                    strGroup4.getClass();
                                    int i18 = Integer.parseInt(strGroup4);
                                    float f17 = i17 / bVar.f1872a;
                                    f11 = i18 / bVar.f1873b;
                                    f10 = f17;
                                } catch (NumberFormatException unused2) {
                                    C1005x.g("Ignoring region with malformed origin: ".concat(strA6));
                                }
                            }
                            eVar = null;
                        } else {
                            f10 = 0.0f;
                            f11 = 0.0f;
                        }
                        String strA7 = o0.a(xmlPullParser, TtmlNode.ATTR_TTS_EXTENT);
                        if (strA7 == null && (strA2 = o0.a(xmlPullParser, TtmlNode.TAG_STYLE)) != null && (gVar = (g) map.get(strA2)) != null) {
                            strA7 = gVar.f1904u;
                        }
                        if (strA7 != null) {
                            Matcher matcher3 = pattern2.matcher(strA7);
                            Matcher matcher4 = pattern.matcher(strA7);
                            if (matcher3.matches()) {
                                try {
                                    String strGroup5 = matcher3.group(1);
                                    strGroup5.getClass();
                                    f15 = Float.parseFloat(strGroup5) / 100.0f;
                                    String strGroup6 = matcher3.group(2);
                                    strGroup6.getClass();
                                    f16 = Float.parseFloat(strGroup6) / 100.0f;
                                } catch (NumberFormatException unused3) {
                                    C0993k.g("Ignoring region with malformed extent: ", strA6);
                                    eVar = null;
                                }
                            } else {
                                if (!matcher4.matches()) {
                                    C0993k.g("Ignoring region with unsupported extent: ", strA6);
                                } else if (bVar == null) {
                                    C0993k.g("Ignoring region with missing tts:extent: ", strA6);
                                } else {
                                    String strGroup7 = matcher4.group(1);
                                    strGroup7.getClass();
                                    int i19 = Integer.parseInt(strGroup7);
                                    String strGroup8 = matcher4.group(2);
                                    strGroup8.getClass();
                                    int i20 = Integer.parseInt(strGroup8);
                                    float f18 = i19 / bVar.f1872a;
                                    f16 = i20 / bVar.f1873b;
                                    f15 = f18;
                                }
                                eVar = null;
                            }
                            f12 = f15;
                            f13 = f16;
                        } else {
                            f12 = 1.0f;
                            f13 = 1.0f;
                        }
                        String strA8 = o0.a(xmlPullParser, TtmlNode.ATTR_TTS_DISPLAY_ALIGN);
                        if (strA8 != null) {
                            String strL = i.l(strA8);
                            strL.getClass();
                            if (strL.equals(TtmlNode.CENTER)) {
                                f14 = f11 + (f13 / 2.0f);
                                i11 = 1;
                            } else if (strL.equals("after")) {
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
                        String strA9 = o0.a(xmlPullParser, "writingMode");
                        if (strA9 != null) {
                            String strL2 = i.l(strA9);
                            strL2.getClass();
                            switch (strL2) {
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
                        eVar = new e(strA5, f10, f14, 0, i11, f12, f13, 1, f19, i12);
                    } else {
                        eVar = null;
                    }
                    if (eVar != null) {
                        map2.put(eVar.f1874a, eVar);
                    }
                } else {
                    if (o0.c(xmlPullParser, TtmlNode.TAG_METADATA)) {
                        do {
                            xmlPullParser.next();
                            if (o0.c(xmlPullParser, TtmlNode.TAG_IMAGE) && (strA = o0.a(xmlPullParser, "id")) != null) {
                                map3.put(strA, xmlPullParser.nextText());
                            }
                        } while (!o0.b(xmlPullParser, TtmlNode.TAG_METADATA));
                    }
                    if (o0.b(xmlPullParser, TtmlNode.TAG_HEAD)) {
                        return;
                    }
                    i13 = -1;
                    i14 = 0;
                }
                if (o0.b(xmlPullParser, TtmlNode.TAG_HEAD)) {
                    return;
                }
                i13 = -1;
                i14 = 0;
            }
            if (o0.b(xmlPullParser, TtmlNode.TAG_HEAD)) {
                return;
            }
            i13 = -1;
            i14 = 0;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:6:0x0037  */
    public static c i(XmlPullParser xmlPullParser, c cVar, HashMap map, a aVar) throws j {
        byte b10;
        String[] strArrSplit;
        int attributeCount = xmlPullParser.getAttributeCount();
        String strSubstring = null;
        g gVarJ = j(xmlPullParser, null);
        long j10 = -9223372036854775807L;
        long jK = -9223372036854775807L;
        long jK2 = -9223372036854775807L;
        long jK3 = -9223372036854775807L;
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
                    jK3 = k(attributeValue, aVar);
                    break;
                case "end":
                    jK2 = k(attributeValue, aVar);
                    break;
                case "begin":
                    jK = k(attributeValue, aVar);
                    break;
                case "style":
                    String strTrim = attributeValue.trim();
                    if (strTrim.isEmpty()) {
                        strArrSplit = new String[0];
                        b10 = -1;
                    } else {
                        int i11 = d0.f1720a;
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
        if (cVar != null) {
            long j13 = cVar.f1851d;
            if (j13 != j12) {
                if (jK != j12) {
                    jK += j13;
                }
                if (jK2 != j12) {
                    jK2 += j13;
                }
            }
        }
        long j14 = jK;
        if (jK2 == j12) {
            if (jK3 != j12) {
                jK2 = j14 + jK3;
            } else if (cVar != null) {
                long j15 = cVar.f1852e;
                if (j15 != j12) {
                    jK2 = j15;
                }
            }
        }
        return new c(xmlPullParser.getName(), null, j14, jK2, gVarJ, strArr, str, strSubstring, cVar);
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
    public static g j(XmlPullParser xmlPullParser, g gVar) {
        ?? r13;
        ?? r12;
        byte b10;
        t0 t0Var;
        Object next;
        String str;
        int iHashCode;
        byte b11;
        int i10;
        C4.b bVar;
        ?? r14;
        XmlPullParser xmlPullParser2 = xmlPullParser;
        String str2 = "after";
        int attributeCount = xmlPullParser2.getAttributeCount();
        boolean z10 = false;
        g gVarC = gVar;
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
                    gVarC = c(gVarC);
                    gVarC.f1893i = TtmlNode.ITALIC.equalsIgnoreCase(attributeValue) ? 1 : 0;
                    break;
                case 1:
                    str2 = str2;
                    gVarC = c(gVarC);
                    gVarC.f1904u = attributeValue;
                    break;
                case 2:
                    str2 = str2;
                    gVarC = c(gVarC);
                    gVarC.f1885a = attributeValue;
                    break;
                case 3:
                    str2 = str2;
                    gVarC = c(gVarC);
                    String strL = i.l(attributeValue);
                    strL.getClass();
                    switch (strL.hashCode()) {
                        case -1364013995:
                            if (!strL.equals(TtmlNode.CENTER)) {
                                r12 = -1;
                            } else {
                                r12 = z10 ? 1 : 0;
                            }
                            break;
                        case 100571:
                            if (!strL.equals(TtmlNode.END)) {
                                r12 = -1;
                            } else {
                                r12 = 1;
                            }
                            break;
                        case 3317767:
                            if (!strL.equals(TtmlNode.LEFT)) {
                                r12 = -1;
                            } else {
                                r12 = 2;
                            }
                            break;
                        case 108511772:
                            if (!strL.equals(TtmlNode.RIGHT)) {
                                r12 = -1;
                            } else {
                                r12 = 3;
                            }
                            break;
                        case 109757538:
                            if (!strL.equals(TtmlNode.START)) {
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
                    gVarC.f1898o = alignment;
                    break;
                case 4:
                    str2 = str2;
                    gVarC = c(gVarC);
                    gVarC.f1903t = attributeValue;
                    break;
                case 5:
                    str2 = str2;
                    String strL2 = i.l(attributeValue);
                    strL2.getClass();
                    switch (strL2) {
                        case "nounderline":
                            z10 = false;
                            gVarC = c(gVarC);
                            gVarC.f1891g = 0;
                            break;
                        case "underline":
                            z10 = false;
                            gVarC = c(gVarC);
                            gVarC.f1891g = 1;
                            break;
                        case "nolinethrough":
                            gVarC = c(gVarC);
                            z10 = false;
                            gVarC.f1890f = 0;
                            break;
                        case "linethrough":
                            gVarC = c(gVarC);
                            gVarC.f1890f = 1;
                        default:
                            z10 = false;
                            break;
                    }
                    break;
                case 6:
                    str2 = str2;
                    gVarC = c(gVarC);
                    gVarC.f1892h = TtmlNode.BOLD.equalsIgnoreCase(attributeValue) ? 1 : 0;
                    z10 = false;
                    break;
                case 7:
                    str2 = str2;
                    if (TtmlNode.TAG_STYLE.equals(xmlPullParser.getName())) {
                        gVarC = c(gVarC);
                        gVarC.l = attributeValue;
                    }
                    z10 = false;
                    break;
                case 8:
                    str2 = str2;
                    String strL3 = i.l(attributeValue);
                    strL3.getClass();
                    switch (strL3) {
                        case "baseContainer":
                        case "base":
                            gVarC = c(gVarC);
                            gVarC.f1896m = 2;
                            break;
                        case "container":
                            gVarC = c(gVarC);
                            gVarC.f1896m = 1;
                            break;
                        case "delimiter":
                            gVarC = c(gVarC);
                            gVarC.f1896m = 4;
                            break;
                        case "textContainer":
                        case "text":
                            gVarC = c(gVarC);
                            gVarC.f1896m = 3;
                            break;
                        default:
                            break;
                    }
                    z10 = false;
                    break;
                case 9:
                    str2 = str2;
                    gVarC = c(gVarC);
                    try {
                        gVarC.f1886b = C0995m.a(attributeValue, false);
                        gVarC.f1887c = true;
                    } catch (IllegalArgumentException unused) {
                        C0993k.g("Failed parsing color value: ", attributeValue);
                    }
                    z10 = false;
                    break;
                case 10:
                    str2 = str2;
                    g gVarC2 = c(gVarC);
                    Matcher matcher = f1863e.matcher(attributeValue);
                    float fMin = Float.MAX_VALUE;
                    if (matcher.matches()) {
                        try {
                            String strGroup = matcher.group(1);
                            strGroup.getClass();
                            fMin = Math.min(100.0f, Math.max(-100.0f, Float.parseFloat(strGroup)));
                        } catch (NumberFormatException e10) {
                            C1005x.h("Failed to parse shear: " + attributeValue, e10);
                        }
                    } else {
                        C0993k.g("Invalid value for shear: ", attributeValue);
                    }
                    gVarC2.f1902s = fMin;
                    gVarC = gVarC2;
                    z10 = false;
                    break;
                case 11:
                    str2 = str2;
                    String strL4 = i.l(attributeValue);
                    strL4.getClass();
                    if (strL4.equals("all")) {
                        gVarC = c(gVarC);
                        gVarC.f1900q = 1;
                    } else if (strL4.equals("none")) {
                        gVarC = c(gVarC);
                        gVarC.f1900q = 0;
                    }
                    z10 = false;
                    break;
                case 12:
                    str2 = str2;
                    try {
                        gVarC = c(gVarC);
                        f(attributeValue, gVarC);
                    } catch (j unused2) {
                        C0993k.g("Failed parsing fontSize value: ", attributeValue);
                    }
                    z10 = false;
                    break;
                case 13:
                    gVarC = c(gVarC);
                    Pattern pattern = C4.b.f1840d;
                    if (attributeValue == null) {
                        bVar = null;
                    } else {
                        String strL5 = i.l(attributeValue.trim());
                        if (strL5.isEmpty()) {
                            bVar = null;
                        } else {
                            String[] strArrSplit = TextUtils.split(strL5, C4.b.f1840d);
                            int length = strArrSplit.length;
                            L lU = length != 0 ? length != 1 ? L.u(strArrSplit.length, (Object[]) strArrSplit.clone()) : new w0(strArrSplit[z10 ? 1 : 0]) : Uf.o0.f22849k;
                            t0 t0Var2 = new t0(v0.d(C4.b.f1844h, lU));
                            String str3 = (String) (t0Var2.hasNext() ? t0Var2.next() : "outside");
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
                            u0 u0VarD = v0.d(C4.b.f1841e, lU);
                            if (u0VarD.isEmpty()) {
                                u0 u0VarD2 = v0.d(C4.b.f1843g, lU);
                                u0 u0VarD3 = v0.d(C4.b.f1842f, lU);
                                if (u0VarD2.isEmpty() && u0VarD3.isEmpty()) {
                                    bVar = new C4.b(-1, 0, i12);
                                } else {
                                    t0 t0Var3 = new t0(u0VarD2);
                                    String str4 = (String) (t0Var3.hasNext() ? t0Var3.next() : "filled");
                                    int iHashCode3 = str4.hashCode();
                                    if (iHashCode3 != -1274499742) {
                                        int i13 = (iHashCode3 == 3417674 && str4.equals("open")) ? 2 : 1;
                                        t0Var = new t0(u0VarD3);
                                        if (t0Var.hasNext()) {
                                            next = t0Var.next();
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
                                        bVar = new C4.b(i10, i13, i12);
                                    } else {
                                        str4.equals("filled");
                                    }
                                    t0Var = new t0(u0VarD3);
                                    if (t0Var.hasNext()) {
                                        next = t0Var.next();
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
                                    bVar = new C4.b(i10, i13, i12);
                                }
                            } else {
                                String str5 = (String) new t0(u0VarD).next();
                                int iHashCode4 = str5.hashCode();
                                if (iHashCode4 != 3005871) {
                                    int i14 = (iHashCode4 == 3387192 && str5.equals("none")) ? 0 : -1;
                                    bVar = new C4.b(i14, 0, i12);
                                } else {
                                    str5.equals("auto");
                                }
                                bVar = new C4.b(i14, 0, i12);
                            }
                        }
                    }
                    gVarC.f1901r = bVar;
                    z10 = false;
                    break;
                case 14:
                    String strL6 = i.l(attributeValue);
                    strL6.getClass();
                    if (strL6.equals("before")) {
                        gVarC = c(gVarC);
                        gVarC.f1897n = 1;
                    } else if (strL6.equals(str2)) {
                        gVarC = c(gVarC);
                        gVarC.f1897n = 2;
                    }
                    str2 = str2;
                    break;
                case 15:
                    gVarC = c(gVarC);
                    try {
                        gVarC.f1888d = C0995m.a(attributeValue, z10);
                        gVarC.f1889e = true;
                    } catch (IllegalArgumentException unused3) {
                        C0993k.g("Failed parsing background value: ", attributeValue);
                    }
                    str2 = str2;
                    break;
                case 16:
                    gVarC = c(gVarC);
                    String strL7 = i.l(attributeValue);
                    strL7.getClass();
                    switch (strL7.hashCode()) {
                        case -1364013995:
                            if (!strL7.equals(TtmlNode.CENTER)) {
                                r14 = -1;
                            } else {
                                r14 = z10 ? 1 : 0;
                            }
                            break;
                        case 100571:
                            if (!strL7.equals(TtmlNode.END)) {
                                r14 = -1;
                            } else {
                                r14 = 1;
                            }
                            break;
                        case 3317767:
                            if (!strL7.equals(TtmlNode.LEFT)) {
                                r14 = -1;
                            } else {
                                r14 = 2;
                            }
                            break;
                        case 108511772:
                            if (!strL7.equals(TtmlNode.RIGHT)) {
                                r14 = -1;
                            } else {
                                r14 = 3;
                            }
                            break;
                        case 109757538:
                            if (!strL7.equals(TtmlNode.START)) {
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
                    gVarC.f1899p = alignment;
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
        return gVarC;
    }

    public static long k(String str, a aVar) throws j {
        double d10;
        double d11;
        byte b10 = 4;
        Matcher matcher = f1860b.matcher(str);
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
            double d16 = d15 + (strGroup5 != null ? Long.parseLong(strGroup5) / aVar.f1869a : 0.0d);
            String strGroup6 = matcher.group(6);
            return (long) ((d16 + (strGroup6 != null ? (Long.parseLong(strGroup6) / ((double) aVar.f1870b)) / ((double) aVar.f1869a) : 0.0d)) * 1000000.0d);
        }
        Matcher matcher2 = f1861c.matcher(str);
        if (!matcher2.matches()) {
            throw new j(A.b.e("Malformed time expression: ", str));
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
            case BR.displayTextTitle /* 116 */:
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
                d10 = aVar.f1869a;
                d17 /= d10;
                return (long) (d17 * 1000000.0d);
            case 1:
                d11 = 3600.0d;
                break;
            case 2:
                d11 = 60.0d;
                break;
            case 3:
                d10 = aVar.f1871c;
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

    public static b l(XmlPullParser xmlPullParser) {
        String strA = o0.a(xmlPullParser, TtmlNode.ATTR_TTS_EXTENT);
        if (strA == null) {
            return null;
        }
        Matcher matcher = f1865g.matcher(strA);
        if (!matcher.matches()) {
            C1005x.g("Ignoring non-pixel tts extent: ".concat(strA));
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
            C1005x.g("Ignoring malformed tts extent: ".concat(strA));
            return null;
        }
    }

    @Override // p450w4.n
    public final p450w4.h a(byte[] bArr, int i10, int i11) {
        try {
            XmlPullParser xmlPullParserNewPullParser = this.f1868a.newPullParser();
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            map2.put("", new e("", -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE));
            b bVarL = null;
            xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(bArr, i10, i11), null);
            ArrayDeque arrayDeque = new ArrayDeque();
            a aVarG = f1867i;
            int i12 = 0;
            int iE = 15;
            h hVar = null;
            for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.getEventType()) {
                c cVar = (c) arrayDeque.peek();
                if (i12 == 0) {
                    String name = xmlPullParserNewPullParser.getName();
                    if (eventType == 2) {
                        if (TtmlNode.TAG_TT.equals(name)) {
                            aVarG = g(xmlPullParserNewPullParser);
                            iE = e(xmlPullParserNewPullParser);
                            bVarL = l(xmlPullParserNewPullParser);
                        }
                        a aVar = aVarG;
                        b bVar = bVarL;
                        int i13 = iE;
                        if (d(name)) {
                            if (TtmlNode.TAG_HEAD.equals(name)) {
                                h(xmlPullParserNewPullParser, map, i13, bVar, map2, map3);
                            } else {
                                try {
                                    c cVarI = i(xmlPullParserNewPullParser, cVar, map2, aVar);
                                    arrayDeque.push(cVarI);
                                    if (cVar != null) {
                                        if (cVar.f1859m == null) {
                                            cVar.f1859m = new ArrayList();
                                        }
                                        cVar.f1859m.add(cVarI);
                                    }
                                } catch (j e10) {
                                    C1005x.h("Suppressing parser error", e10);
                                    i12++;
                                }
                            }
                            iE = i13;
                            bVarL = bVar;
                            aVarG = aVar;
                        } else {
                            C1005x.f("Ignoring unsupported tag: " + xmlPullParserNewPullParser.getName());
                        }
                        i12++;
                        iE = i13;
                        bVarL = bVar;
                        aVarG = aVar;
                    } else if (eventType == 4) {
                        cVar.getClass();
                        c cVarA = c.a(xmlPullParserNewPullParser.getText());
                        if (cVar.f1859m == null) {
                            cVar.f1859m = new ArrayList();
                        }
                        cVar.f1859m.add(cVarA);
                    } else if (eventType == 3) {
                        if (xmlPullParserNewPullParser.getName().equals(TtmlNode.TAG_TT)) {
                            c cVar2 = (c) arrayDeque.peek();
                            cVar2.getClass();
                            hVar = new h(cVar2, map, map2, map3);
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
            hVar.getClass();
            return hVar;
        } catch (IOException e11) {
            throw new IllegalStateException("Unexpected error when reading input.", e11);
        } catch (XmlPullParserException e12) {
            throw new IllegalStateException("Unable to decode source", e12);
        }
    }

    @Override // p450w4.n
    public final void b(byte[] bArr, int i10, int i11, n.b bVar, InterfaceC0997o<p450w4.c> interfaceC0997o) {
        p450w4.f.b(a(bArr, i10, i11), bVar, interfaceC0997o);
    }
}
