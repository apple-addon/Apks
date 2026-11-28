package O4;

import J3.C1344j;
import android.net.Uri;
import android.os.Bundle;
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

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class E {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Gj.n f14601q = new Gj.n("^[a-zA-Z]+[+\\w\\-.]*:");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Gj.n f14602r = new Gj.n("\\{(.+?)\\}");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final Gj.n f14603s = new Gj.n("http[s]?://");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final Gj.n f14604t = new Gj.n(".*");

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final Gj.n f14605u = new Gj.n("([^/]*?|)");

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final Gj.n f14606v = new Gj.n("^[^?#]+\\?([^#]*).*");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f14608b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f14609c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f14610d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f14611e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p020ai.t f14612f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p020ai.t f14613g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f14614h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f14615i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f14616j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f14617k;
    public final Object l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final p020ai.t f14618m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f14619n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final p020ai.t f14620o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f14621p;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f14622a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList f14623b = new ArrayList();
    }

    public E(String str, String str2, String str3) {
        List listG0;
        this.f14607a = str;
        this.f14608b = str2;
        this.f14609c = str3;
        ArrayList arrayList = new ArrayList();
        this.f14610d = arrayList;
        int i10 = 1;
        this.f14612f = p020ai.l.b(new F7.n(this, i10));
        this.f14613g = p020ai.l.b(new F7.o(this, i10));
        p020ai.m mVar = p020ai.m.NONE;
        this.f14614h = p020ai.l.a(mVar, new F7.p(this, 1));
        int i11 = 0;
        this.f14616j = p020ai.l.a(mVar, new z(this, i11));
        this.f14617k = p020ai.l.a(mVar, new A(this, i11));
        this.l = p020ai.l.a(mVar, new B(this, i11));
        this.f14618m = p020ai.l.b(new C(this, 0));
        this.f14620o = p020ai.l.b(new F7.v(this, 1));
        if (str != null) {
            StringBuilder sb2 = new StringBuilder("^");
            if (!f14601q.a(str)) {
                String strPattern = f14603s.f5566a.pattern();
                kotlin.jvm.internal.l.f(strPattern, "pattern(...)");
                sb2.append(strPattern);
            }
            Pattern patternCompile = Pattern.compile("(\\?|#|$)");
            kotlin.jvm.internal.l.f(patternCompile, "compile(...)");
            Matcher matcher = patternCompile.matcher(str);
            kotlin.jvm.internal.l.f(matcher, "matcher(...)");
            Gj.k kVarD = Gj.p.d(matcher, 0, str);
            if (kVarD != null) {
                String strSubstring = str.substring(0, kVarD.a().f76976a);
                kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
                a(strSubstring, arrayList, sb2);
                this.f14621p = (f14604t.a(sb2) || f14605u.a(sb2)) ? false : true;
                sb2.append("($|(\\?(.)*)|(#(.)*))");
            }
            String string = sb2.toString();
            kotlin.jvm.internal.l.f(string, "toString(...)");
            this.f14611e = f(string);
        }
        if (str3 == null) {
            return;
        }
        Pattern patternCompile2 = Pattern.compile("^[\\s\\S]+/[\\s\\S]+$");
        kotlin.jvm.internal.l.f(patternCompile2, "compile(...)");
        if (!patternCompile2.matcher(str3).matches()) {
            throw new IllegalArgumentException(F9.j.c("The given mimeType ", str3, " does not match to required \"type/subtype\" format").toString());
        }
        List listH = new Gj.n("/").h(0, str3);
        if (listH.isEmpty()) {
            listG0 = p042bi.x.f36258a;
        } else {
            ListIterator listIterator = listH.listIterator(listH.size());
            while (listIterator.hasPrevious()) {
                if (((String) listIterator.previous()).length() != 0) {
                    listG0 = p042bi.v.G0(listH, listIterator.nextIndex() + 1);
                }
            }
            listG0 = p042bi.x.f36258a;
        }
        this.f14619n = Gj.w.B(C1344j.e("^(", (String) listG0.get(0), "|[*]+)/(", (String) listG0.get(1), "|[*]+)$"), "*|[*]", "[\\s\\S]");
    }

    public static void a(String str, ArrayList arrayList, StringBuilder sb2) {
        int i10 = 0;
        for (Gj.k kVarB = f14602r.b(str); kVarB != null; kVarB = kVarB.next()) {
            Gj.h hVarE = kVarB.f5557c.e(1);
            kotlin.jvm.internal.l.d(hVarE);
            arrayList.add(hVarE.f5553a);
            if (kVarB.a().f76976a > i10) {
                String strSubstring = str.substring(i10, kVarB.a().f76976a);
                kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
                String strQuote = Pattern.quote(strSubstring);
                kotlin.jvm.internal.l.f(strQuote, "quote(...)");
                sb2.append(strQuote);
            }
            String strPattern = f14605u.f5566a.pattern();
            kotlin.jvm.internal.l.f(strPattern, "pattern(...)");
            sb2.append(strPattern);
            i10 = kVarB.a().f76977b + 1;
        }
        if (i10 < str.length()) {
            String strSubstring2 = str.substring(i10);
            kotlin.jvm.internal.l.f(strSubstring2, "substring(...)");
            String strQuote2 = Pattern.quote(strSubstring2);
            kotlin.jvm.internal.l.f(strQuote2, "quote(...)");
            sb2.append(strQuote2);
        }
    }

    public static void e(Bundle bundle, String key, String str, r rVar) {
        if (rVar == null) {
            kotlin.jvm.internal.l.g(key, "key");
            bundle.putString(key, str);
        } else {
            N<Object> n10 = rVar.f14716a;
            kotlin.jvm.internal.l.g(key, "key");
            n10.e(bundle, key, n10.g(str));
        }
    }

    public static String f(String str) {
        if (Gj.A.F(str, "\\Q", false) && Gj.A.F(str, "\\E", false)) {
            return Gj.w.B(str, ".*", "\\E.*\\Q");
        }
        return Gj.A.F(str, "\\.\\*", false) ? Gj.w.B(str, "\\.\\*", ".*") : str;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [ai.k, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v1, types: [ai.k, java.lang.Object] */
    public final ArrayList b() {
        ArrayList arrayList = this.f14610d;
        Collection collectionValues = ((Map) this.f14614h.getValue()).values();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            p042bi.s.D(((a) it.next()).f14623b, arrayList2);
        }
        return p042bi.v.u0((List) this.f14617k.getValue(), p042bi.v.u0(arrayList2, arrayList));
    }

    public final boolean c(Gj.k kVar, Bundle bundle, LinkedHashMap linkedHashMap) {
        ArrayList arrayList = this.f14610d;
        ArrayList arrayList2 = new ArrayList(p042bi.p.A(arrayList, 10));
        int i10 = 0;
        for (Object obj : arrayList) {
            int i11 = i10 + 1;
            String strDecode = null;
            if (i10 < 0) {
                p042bi.o.z();
                throw null;
            }
            String str = (String) obj;
            Gj.h hVarE = kVar.f5557c.e(i11);
            if (hVarE != null) {
                strDecode = Uri.decode(hVarE.f5553a);
                kotlin.jvm.internal.l.f(strDecode, "decode(...)");
            }
            if (strDecode == null) {
                strDecode = "";
            }
            try {
                e(bundle, str, strDecode, (r) linkedHashMap.get(str));
                arrayList2.add(Unit.f62964a);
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
    public final boolean d(Uri uri, Bundle bundle, LinkedHashMap linkedHashMap) {
        Gj.k kVar;
        Object objValueOf;
        boolean z10;
        String query;
        for (Map.Entry entry : ((Map) this.f14614h.getValue()).entrySet()) {
            String str = (String) entry.getKey();
            a aVar = (a) entry.getValue();
            List<String> queryParameters = uri.getQueryParameters(str);
            if (this.f14615i && (query = uri.getQuery()) != null && !query.equals(uri.toString())) {
                queryParameters = Bd.c.l(query);
            }
            boolean z11 = false;
            Bundle bundleA = p352r2.c.a((Pair[]) Arrays.copyOf(new Pair[0], 0));
            Iterator it = aVar.f14623b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                String str2 = (String) it.next();
                r rVar = (r) linkedHashMap.get(str2);
                N<Object> n10 = rVar != null ? rVar.f14716a : null;
                if ((n10 instanceof AbstractC1796f) && !rVar.f14718c) {
                    AbstractC1796f abstractC1796f = (AbstractC1796f) n10;
                    abstractC1796f.e(bundleA, str2, abstractC1796f.g());
                }
            }
            for (String input : queryParameters) {
                String str3 = aVar.f14622a;
                if (str3 != null) {
                    Pattern patternCompile = Pattern.compile(str3);
                    kotlin.jvm.internal.l.f(patternCompile, "compile(...)");
                    kotlin.jvm.internal.l.g(input, "input");
                    Matcher matcher = patternCompile.matcher(input);
                    kotlin.jvm.internal.l.f(matcher, "matcher(...)");
                    if (matcher.matches()) {
                        kVar = new Gj.k(matcher, input);
                    } else {
                        kVar = null;
                    }
                } else {
                    kVar = null;
                }
                if (kVar == null) {
                    return z11;
                }
                ArrayList arrayList = aVar.f14623b;
                ArrayList arrayList2 = new ArrayList(p042bi.p.A(arrayList, 10));
                ?? r13 = z11;
                for (Object obj : arrayList) {
                    int i10 = r13 + 1;
                    if (r13 < 0) {
                        p042bi.o.z();
                        throw null;
                    }
                    String key = (String) obj;
                    Gj.h hVarE = kVar.f5557c.e(i10);
                    String str4 = hVarE != null ? hVarE.f5553a : null;
                    if (str4 == null) {
                        str4 = "";
                    }
                    r rVar2 = (r) linkedHashMap.get(key);
                    try {
                        kotlin.jvm.internal.l.g(key, "key");
                        if (bundleA.containsKey(key)) {
                            if (bundleA.containsKey(key)) {
                                if (rVar2 != null) {
                                    N<Object> n11 = rVar2.f14716a;
                                    Object objA = n11.a(key, bundleA);
                                    if (!bundleA.containsKey(key)) {
                                        throw new IllegalArgumentException("There is no previous value in this savedState.");
                                    }
                                    n11.e(bundleA, key, n11.c(objA, str4));
                                }
                                z10 = false;
                            } else {
                                z10 = true;
                            }
                            objValueOf = Boolean.valueOf(z10);
                        } else {
                            e(bundleA, key, str4, rVar2);
                            objValueOf = Unit.f62964a;
                        }
                    } catch (IllegalArgumentException unused) {
                        objValueOf = Unit.f62964a;
                    }
                    arrayList2.add(objValueOf);
                    r13 = i10;
                    z11 = false;
                }
            }
            bundle.putAll(bundleA);
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof E)) {
            E e10 = (E) obj;
            if (kotlin.jvm.internal.l.c(this.f14607a, e10.f14607a) && kotlin.jvm.internal.l.c(this.f14608b, e10.f14608b) && kotlin.jvm.internal.l.c(this.f14609c, e10.f14609c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f14607a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f14608b;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f14609c;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }
}
