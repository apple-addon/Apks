package p298O4;

import ai.C8535l;
import ai.C8543t;
import ai.EnumC8536m;
import android.net.Uri;
import android.os.Bundle;
import bi.C10076o;
import bi.C10077p;
import bi.C10080s;
import bi.C10083v;
import bi.C10085x;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p116F7.C1331n;
import p116F7.C1332o;
import p116F7.C1333p;
import p116F7.C1339v;
import p118F9.C1364j;
import p149Gj.C1708A;
import p149Gj.C1717h;
import p149Gj.C1720k;
import p149Gj.C1723n;
import p149Gj.C1725p;
import p149Gj.C1732w;
import p195J3.C2505j;
import p843r2.C22902c;

/* JADX INFO: renamed from: O4.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4348E {

    /* JADX INFO: renamed from: q */
    public static final C1723n f14787q = new C1723n("^[a-zA-Z]+[+\\w\\-.]*:");

    /* JADX INFO: renamed from: r */
    public static final C1723n f14788r = new C1723n("\\{(.+?)\\}");

    /* JADX INFO: renamed from: s */
    public static final C1723n f14789s = new C1723n("http[s]?://");

    /* JADX INFO: renamed from: t */
    public static final C1723n f14790t = new C1723n(".*");

    /* JADX INFO: renamed from: u */
    public static final C1723n f14791u = new C1723n("([^/]*?|)");

    /* JADX INFO: renamed from: v */
    public static final C1723n f14792v = new C1723n("^[^?#]+\\?([^#]*).*");

    /* JADX INFO: renamed from: a */
    public final String f14793a;

    /* JADX INFO: renamed from: b */
    public final String f14794b;

    /* JADX INFO: renamed from: c */
    public final String f14795c;

    /* JADX INFO: renamed from: d */
    public final ArrayList f14796d;

    /* JADX INFO: renamed from: e */
    public final String f14797e;

    /* JADX INFO: renamed from: f */
    public final C8543t f14798f;

    /* JADX INFO: renamed from: g */
    public final C8543t f14799g;

    /* JADX INFO: renamed from: h */
    public final Object f14800h;

    /* JADX INFO: renamed from: i */
    public boolean f14801i;

    /* JADX INFO: renamed from: j */
    public final Object f14802j;

    /* JADX INFO: renamed from: k */
    public final Object f14803k;

    /* JADX INFO: renamed from: l */
    public final Object f14804l;

    /* JADX INFO: renamed from: m */
    public final C8543t f14805m;

    /* JADX INFO: renamed from: n */
    public final String f14806n;

    /* JADX INFO: renamed from: o */
    public final C8543t f14807o;

    /* JADX INFO: renamed from: p */
    public final boolean f14808p;

    /* JADX INFO: renamed from: O4.E$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public String f14809a;

        /* JADX INFO: renamed from: b */
        public final ArrayList f14810b = new ArrayList();
    }

    public C4348E(String str, String str2, String str3) {
        List listM14420G0;
        this.f14793a = str;
        this.f14794b = str2;
        this.f14795c = str3;
        ArrayList arrayList = new ArrayList();
        this.f14796d = arrayList;
        int i10 = 1;
        this.f14798f = C8535l.m11031b(new C1331n(this, i10));
        this.f14799g = C8535l.m11031b(new C1332o(this, i10));
        EnumC8536m enumC8536m = EnumC8536m.NONE;
        this.f14800h = C8535l.m11030a(enumC8536m, new C1333p(this, 1));
        int i11 = 0;
        this.f14802j = C8535l.m11030a(enumC8536m, new C4393z(this, i11));
        this.f14803k = C8535l.m11030a(enumC8536m, new C4344A(this, i11));
        this.f14804l = C8535l.m11030a(enumC8536m, new C4345B(this, i11));
        this.f14805m = C8535l.m11031b(new C4346C(this, 0));
        this.f14807o = C8535l.m11031b(new C1339v(this, 1));
        if (str != null) {
            StringBuilder sb2 = new StringBuilder("^");
            if (!f14787q.m2935a(str)) {
                String strPattern = f14789s.f5612a.pattern();
                C19981l.m26524f(strPattern, "pattern(...)");
                sb2.append(strPattern);
            }
            Pattern patternCompile = Pattern.compile("(\\?|#|$)");
            C19981l.m26524f(patternCompile, "compile(...)");
            Matcher matcher = patternCompile.matcher(str);
            C19981l.m26524f(matcher, "matcher(...)");
            C1720k c1720kM2944d = C1725p.m2944d(matcher, 0, str);
            if (c1720kM2944d != null) {
                String strSubstring = str.substring(0, c1720kM2944d.mo2931a().f78732a);
                C19981l.m26524f(strSubstring, "substring(...)");
                m6653a(strSubstring, arrayList, sb2);
                this.f14808p = (f14790t.m2935a(sb2) || f14791u.m2935a(sb2)) ? false : true;
                sb2.append("($|(\\?(.)*)|(#(.)*))");
            }
            String string = sb2.toString();
            C19981l.m26524f(string, "toString(...)");
            this.f14797e = m6655f(string);
        }
        if (str3 == null) {
            return;
        }
        Pattern patternCompile2 = Pattern.compile("^[\\s\\S]+/[\\s\\S]+$");
        C19981l.m26524f(patternCompile2, "compile(...)");
        if (!patternCompile2.matcher(str3).matches()) {
            throw new IllegalArgumentException(C1364j.m2297c("The given mimeType ", str3, " does not match to required \"type/subtype\" format").toString());
        }
        List listM2941h = new C1723n("/").m2941h(0, str3);
        if (listM2941h.isEmpty()) {
            listM14420G0 = C10085x.f36819a;
        } else {
            ListIterator listIterator = listM2941h.listIterator(listM2941h.size());
            while (listIterator.hasPrevious()) {
                if (((String) listIterator.previous()).length() != 0) {
                    listM14420G0 = C10083v.m14420G0(listM2941h, listIterator.nextIndex() + 1);
                }
            }
            listM14420G0 = C10085x.f36819a;
        }
        this.f14806n = C1732w.m2970B(C2505j.m3999e("^(", (String) listM14420G0.get(0), "|[*]+)/(", (String) listM14420G0.get(1), "|[*]+)$"), "*|[*]", "[\\s\\S]");
    }

    /* JADX INFO: renamed from: a */
    public static void m6653a(String str, ArrayList arrayList, StringBuilder sb2) {
        int i10 = 0;
        for (C1720k c1720kM2936b = f14788r.m2936b(str); c1720kM2936b != null; c1720kM2936b = c1720kM2936b.next()) {
            C1717h c1717hM2933e = c1720kM2936b.f5603c.m2933e(1);
            C19981l.m26522d(c1717hM2933e);
            arrayList.add(c1717hM2933e.f5599a);
            if (c1720kM2936b.mo2931a().f78732a > i10) {
                String strSubstring = str.substring(i10, c1720kM2936b.mo2931a().f78732a);
                C19981l.m26524f(strSubstring, "substring(...)");
                String strQuote = Pattern.quote(strSubstring);
                C19981l.m26524f(strQuote, "quote(...)");
                sb2.append(strQuote);
            }
            String strPattern = f14791u.f5612a.pattern();
            C19981l.m26524f(strPattern, "pattern(...)");
            sb2.append(strPattern);
            i10 = c1720kM2936b.mo2931a().f78733b + 1;
        }
        if (i10 < str.length()) {
            String strSubstring2 = str.substring(i10);
            C19981l.m26524f(strSubstring2, "substring(...)");
            String strQuote2 = Pattern.quote(strSubstring2);
            C19981l.m26524f(strQuote2, "quote(...)");
            sb2.append(strQuote2);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m6654e(Bundle bundle, String key, String str, C4385r c4385r) {
        if (c4385r == null) {
            C19981l.m26525g(key, "key");
            bundle.putString(key, str);
        } else {
            AbstractC4357N<Object> abstractC4357N = c4385r.f14904a;
            C19981l.m26525g(key, "key");
            abstractC4357N.mo6684e(bundle, key, abstractC4357N.mo6688g(str));
        }
    }

    /* JADX INFO: renamed from: f */
    public static String m6655f(String str) {
        if (C1708A.m2849F(str, "\\Q", false) && C1708A.m2849F(str, "\\E", false)) {
            return C1732w.m2970B(str, ".*", "\\E.*\\Q");
        }
        return C1708A.m2849F(str, "\\.\\*", false) ? C1732w.m2970B(str, "\\.\\*", ".*") : str;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [ai.k, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v1, types: [ai.k, java.lang.Object] */
    /* JADX INFO: renamed from: b */
    public final ArrayList m6656b() {
        ArrayList arrayList = this.f14796d;
        Collection collectionValues = ((Map) this.f14800h.getValue()).values();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            C10080s.m14400D(((a) it.next()).f14810b, arrayList2);
        }
        return C10083v.m14465u0((List) this.f14803k.getValue(), C10083v.m14465u0(arrayList2, arrayList));
    }

    /* JADX INFO: renamed from: c */
    public final boolean m6657c(C1720k c1720k, Bundle bundle, LinkedHashMap linkedHashMap) {
        ArrayList arrayList = this.f14796d;
        ArrayList arrayList2 = new ArrayList(C10077p.m14397A(arrayList, 10));
        int i10 = 0;
        for (Object obj : arrayList) {
            int i11 = i10 + 1;
            String strDecode = null;
            if (i10 < 0) {
                C10076o.m14396z();
                throw null;
            }
            String str = (String) obj;
            C1717h c1717hM2933e = c1720k.f5603c.m2933e(i11);
            if (c1717hM2933e != null) {
                strDecode = Uri.decode(c1717hM2933e.f5599a);
                C19981l.m26524f(strDecode, "decode(...)");
            }
            if (strDecode == null) {
                strDecode = "";
            }
            try {
                m6654e(bundle, str, strDecode, (C4385r) linkedHashMap.get(str));
                arrayList2.add(Unit.f64582a);
                i10 = i11;
            } catch (IllegalArgumentException unused) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00c0  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [int] */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r22v0, types: [java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r2v0, types: [ai.k, java.lang.Object] */
    /* JADX INFO: renamed from: d */
    public final boolean m6658d(Uri uri, Bundle bundle, LinkedHashMap linkedHashMap) {
        C1720k c1720k;
        Object objValueOf;
        boolean z10;
        String query;
        for (Map.Entry entry : ((Map) this.f14800h.getValue()).entrySet()) {
            String str = (String) entry.getKey();
            a aVar = (a) entry.getValue();
            List<String> queryParameters = uri.getQueryParameters(str);
            if (this.f14801i && (query = uri.getQuery()) != null && !query.equals(uri.toString())) {
                queryParameters = C0354c.m568l(query);
            }
            boolean z11 = false;
            Bundle bundleM29230a = C22902c.m29230a((Pair[]) Arrays.copyOf(new Pair[0], 0));
            Iterator it = aVar.f14810b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                String str2 = (String) it.next();
                C4385r c4385r = (C4385r) linkedHashMap.get(str2);
                AbstractC4357N<Object> abstractC4357N = c4385r != null ? c4385r.f14904a : null;
                if ((abstractC4357N instanceof AbstractC4373f) && !c4385r.f14906c) {
                    AbstractC4373f abstractC4373f = (AbstractC4373f) abstractC4357N;
                    abstractC4373f.mo6684e(bundleM29230a, str2, abstractC4373f.mo6708g());
                }
            }
            for (String input : queryParameters) {
                String str3 = aVar.f14809a;
                if (str3 != null) {
                    Pattern patternCompile = Pattern.compile(str3);
                    C19981l.m26524f(patternCompile, "compile(...)");
                    C19981l.m26525g(input, "input");
                    Matcher matcher = patternCompile.matcher(input);
                    C19981l.m26524f(matcher, "matcher(...)");
                    if (matcher.matches()) {
                        c1720k = new C1720k(matcher, input);
                    } else {
                        c1720k = null;
                    }
                } else {
                    c1720k = null;
                }
                if (c1720k == null) {
                    return z11;
                }
                ArrayList arrayList = aVar.f14810b;
                ArrayList arrayList2 = new ArrayList(C10077p.m14397A(arrayList, 10));
                ?? r13 = z11;
                for (Object obj : arrayList) {
                    int i10 = r13 + 1;
                    if (r13 < 0) {
                        C10076o.m14396z();
                        throw null;
                    }
                    String key = (String) obj;
                    C1717h c1717hM2933e = c1720k.f5603c.m2933e(i10);
                    String str4 = c1717hM2933e != null ? c1717hM2933e.f5599a : null;
                    if (str4 == null) {
                        str4 = "";
                    }
                    C4385r c4385r2 = (C4385r) linkedHashMap.get(key);
                    try {
                        C19981l.m26525g(key, "key");
                        if (bundleM29230a.containsKey(key)) {
                            if (bundleM29230a.containsKey(key)) {
                                if (c4385r2 != null) {
                                    AbstractC4357N<Object> abstractC4357N2 = c4385r2.f14904a;
                                    Object objMo6680a = abstractC4357N2.mo6680a(key, bundleM29230a);
                                    if (!bundleM29230a.containsKey(key)) {
                                        throw new IllegalArgumentException("There is no previous value in this savedState.");
                                    }
                                    abstractC4357N2.mo6684e(bundleM29230a, key, abstractC4357N2.mo6682c(objMo6680a, str4));
                                }
                                z10 = false;
                            } else {
                                z10 = true;
                            }
                            objValueOf = Boolean.valueOf(z10);
                        } else {
                            m6654e(bundleM29230a, key, str4, c4385r2);
                            objValueOf = Unit.f64582a;
                        }
                    } catch (IllegalArgumentException unused) {
                        objValueOf = Unit.f64582a;
                    }
                    arrayList2.add(objValueOf);
                    r13 = i10;
                    z11 = false;
                }
            }
            bundle.putAll(bundleM29230a);
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof C4348E)) {
            C4348E c4348e = (C4348E) obj;
            if (C19981l.m26521c(this.f14793a, c4348e.f14793a) && C19981l.m26521c(this.f14794b, c4348e.f14794b) && C19981l.m26521c(this.f14795c, c4348e.f14795c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f14793a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f14794b;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f14795c;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }
}
