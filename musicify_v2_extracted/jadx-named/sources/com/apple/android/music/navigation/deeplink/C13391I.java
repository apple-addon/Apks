package com.apple.android.music.navigation.deeplink;

import android.net.Uri;
import android.os.Bundle;
import bi.C10075n;
import bi.C10083v;
import bi.C10086y;
import com.apple.android.music.common.EnumC12179z;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p149Gj.C1708A;
import p149Gj.C1709B;
import p149Gj.C1732w;
import p170I.C2084W;
import p283N9.C3948a;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.navigation.deeplink.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13391I {

    /* JADX INFO: renamed from: a */
    public static final C13391I f46834a = new C13391I();

    /* JADX INFO: renamed from: b */
    public static final List<C13402j> f46835b;

    /* JADX INFO: renamed from: c */
    public static final Set<String> f46836c;

    /* JADX INFO: renamed from: d */
    public static final Set<String> f46837d;

    /* JADX INFO: renamed from: com.apple.android.music.navigation.deeplink.I$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final EnumC13417y f46838a;

        /* JADX INFO: renamed from: b */
        public final int f46839b;

        /* JADX INFO: renamed from: c */
        public final EnumC12179z f46840c;

        /* JADX INFO: renamed from: d */
        public final String f46841d;

        /* JADX INFO: renamed from: e */
        public final Set<EnumC13395c> f46842e;

        /* JADX INFO: renamed from: f */
        public final C3948a f46843f;

        /* JADX INFO: renamed from: g */
        public final EnumC13393a f46844g;

        /* JADX INFO: renamed from: h */
        public final Class<?> f46845h;

        /* JADX WARN: Multi-variable type inference failed */
        public a(EnumC13417y type, int i10, EnumC12179z enumC12179z, String str, Set<? extends EnumC13395c> gates, C3948a c3948a, EnumC13393a enumC13393a, Class<?> cls) {
            C19981l.m26525g(type, "type");
            C19981l.m26525g(gates, "gates");
            this.f46838a = type;
            this.f46839b = i10;
            this.f46840c = enumC12179z;
            this.f46841d = str;
            this.f46842e = gates;
            this.f46843f = c3948a;
            this.f46844g = enumC13393a;
            this.f46845h = cls;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f46838a == aVar.f46838a && this.f46839b == aVar.f46839b && this.f46840c == aVar.f46840c && C19981l.m26521c(this.f46841d, aVar.f46841d) && C19981l.m26521c(this.f46842e, aVar.f46842e) && C19981l.m26521c(this.f46843f, aVar.f46843f) && this.f46844g == aVar.f46844g && C19981l.m26521c(this.f46845h, aVar.f46845h);
        }

        public final int hashCode() {
            int iM3470a = C2084W.m3470a(this.f46839b, this.f46838a.hashCode() * 31, 31);
            EnumC12179z enumC12179z = this.f46840c;
            int iHashCode = (iM3470a + (enumC12179z == null ? 0 : enumC12179z.hashCode())) * 31;
            String str = this.f46841d;
            int iHashCode2 = (this.f46842e.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31;
            C3948a c3948a = this.f46843f;
            int iHashCode3 = (iHashCode2 + (c3948a == null ? 0 : c3948a.hashCode())) * 31;
            EnumC13393a enumC13393a = this.f46844g;
            int iHashCode4 = (iHashCode3 + (enumC13393a == null ? 0 : enumC13393a.hashCode())) * 31;
            Class<?> cls = this.f46845h;
            return iHashCode4 + (cls != null ? cls.hashCode() : 0);
        }

        public final String toString() {
            return "RouteMatch(type=" + this.f46838a + ", navId=" + this.f46839b + ", bottomTab=" + this.f46840c + ", urlKey=" + this.f46841d + ", gates=" + this.f46842e + ", handlerOverride=" + this.f46843f + ", commerceAction=" + this.f46844g + ", activityClass=" + this.f46845h + ")";
        }
    }

    static {
        C19965G.f64588a.mo26494b(C13391I.class).mo26515i();
        f46835b = C13416x.f46889c;
        f46836c = C10075n.m14383q0(new String[]{"applemusic.com", "itun.es"});
        f46837d = C10075n.m14383q0(new String[]{"apple.com", "icloud.com"});
    }

    /* JADX INFO: renamed from: a */
    public static boolean m16985a(Uri uri) {
        C19981l.m26525g(uri, "uri");
        List<String> pathSegments = uri.getPathSegments();
        C19981l.m26522d(pathSegments);
        if (!C19981l.m26521c(C10083v.m14448d0(pathSegments), "deeplink")) {
            if (pathSegments.size() >= 2) {
                String str = pathSegments.get(0);
                C19981l.m26524f(str, "get(...)");
                String str2 = str;
                if (str2.length() == 2) {
                    for (int i10 = 0; i10 < str2.length(); i10++) {
                        if (Character.isLetter(str2.charAt(i10))) {
                        }
                    }
                    if (C19981l.m26521c(pathSegments.get(1), "deeplink")) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0162 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:101:0x016e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x0097 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x00d6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x00c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x0100 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:0x00ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:0x0159 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:0x010e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x011d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0066  */
    /* JADX WARN: Code duplicated, block: B:32:0x0070  */
    /* JADX WARN: Code duplicated, block: B:34:0x007c  */
    /* JADX WARN: Code duplicated, block: B:39:0x009d  */
    /* JADX WARN: Code duplicated, block: B:41:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:55:0x010e A[EDGE_INSN: B:55:0x010e->B:70:0x0160 BREAK  A[LOOP:6: B:57:0x011d->B:131:0x011d]] */
    /* JADX WARN: Code duplicated, block: B:56:0x0110  */
    /* JADX WARN: Code duplicated, block: B:59:0x0123  */
    /* JADX WARN: Code duplicated, block: B:61:0x013d  */
    /* JADX WARN: Code duplicated, block: B:73:0x0168 A[LOOP:3: B:40:0x00a8->B:73:0x0168, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:90:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:93:0x0090 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x0090 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:? A[LOOP:0: B:30:0x006a->B:96:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:34:0x007c, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:39:0x009d, please report this as an issue */
    /* JADX INFO: renamed from: b */
    public static Pair m16986b(Uri uri) {
        String strM16988d;
        C13402j c13402j;
        int i10;
        Set<String> set;
        ArrayList arrayList;
        ArrayList arrayList2;
        LinkedHashMap linkedHashMap;
        String str;
        String str2;
        Set<String> set2;
        String queryParameter = uri.getQueryParameter("app");
        if ((queryParameter == null || !queryParameter.equalsIgnoreCase("itunes")) && (strM16988d = m16988d(uri)) != null) {
            String host = uri.getHost();
            if (strM16988d.length() == 0 && host != null) {
                Set<String> set3 = f46836c;
                if (!(set3 instanceof Collection) || !set3.isEmpty()) {
                    Iterator<T> it = set3.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            set2 = f46837d;
                            if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                                for (String str3 : set2) {
                                    if (!host.equalsIgnoreCase(str3)) {
                                        if (C1732w.m2979x(host, "." + str3, true)) {
                                        }
                                    }
                                }
                            }
                        } else if (C1732w.m2980y((String) it.next(), host, true)) {
                        }
                        c13402j = null;
                        while (r4.hasNext()) {
                            for (String str4 : c13402j.f46874a) {
                                List listM2870a0 = C1708A.m2870a0(str4, new String[]{"/"}, 6);
                                arrayList = new ArrayList();
                                for (Object obj : listM2870a0) {
                                    if (((String) obj).length() > 0) {
                                        arrayList.add(obj);
                                    }
                                }
                                List listM2870a1 = C1708A.m2870a0(strM16988d, new String[]{"/"}, 6);
                                arrayList2 = new ArrayList();
                                for (Object obj2 : listM2870a1) {
                                    if (((String) obj2).length() > 0) {
                                        arrayList2.add(obj2);
                                    }
                                }
                                if (arrayList.size() != arrayList2.size()) {
                                    linkedHashMap = null;
                                    break;
                                }
                                linkedHashMap = new LinkedHashMap();
                                for (Pair pair : C10083v.m14439U0(arrayList, arrayList2)) {
                                    str = (String) pair.component1();
                                    str2 = (String) pair.component2();
                                    if (C1732w.m2973E(str, "{", false)) {
                                    }
                                    if (!str.equalsIgnoreCase(str2)) {
                                        linkedHashMap = null;
                                        break;
                                    }
                                }
                                if (linkedHashMap != null) {
                                    return new Pair(c13402j, linkedHashMap);
                                }
                            }
                            if (c13402j != null) {
                            }
                        }
                        if (c13402j == null) {
                            break;
                        }
                        return new Pair(c13402j, C10086y.f36820a);
                    }
                }
                set2 = f46837d;
                if (!(set2 instanceof Collection)) {
                    while (r4.hasNext()) {
                        if (!host.equalsIgnoreCase(str3)) {
                            if (C1732w.m2979x(host, "." + str3, true)) {
                            }
                        }
                        c13402j = null;
                        while (r4.hasNext()) {
                            while (i10 < r8) {
                                List listM2870a2 = C1708A.m2870a0(str4, new String[]{"/"}, 6);
                                arrayList = new ArrayList();
                                while (r11.hasNext()) {
                                    if (((String) obj).length() > 0) {
                                        arrayList.add(obj);
                                    }
                                }
                                List listM2870a3 = C1708A.m2870a0(strM16988d, new String[]{"/"}, 6);
                                arrayList2 = new ArrayList();
                                while (r11.hasNext()) {
                                    if (((String) obj2).length() > 0) {
                                        arrayList2.add(obj2);
                                    }
                                }
                                if (arrayList.size() != arrayList2.size()) {
                                    linkedHashMap = null;
                                    break;
                                }
                                linkedHashMap = new LinkedHashMap();
                                while (r12.hasNext()) {
                                    str = (String) pair.component1();
                                    str2 = (String) pair.component2();
                                    if (C1732w.m2973E(str, "{", false)) {
                                    }
                                    if (!str.equalsIgnoreCase(str2)) {
                                        linkedHashMap = null;
                                        break;
                                    }
                                }
                                if (linkedHashMap != null) {
                                    return new Pair(c13402j, linkedHashMap);
                                }
                            }
                            if (c13402j != null) {
                            }
                        }
                        if (c13402j == null) {
                            break;
                        }
                        return new Pair(c13402j, C10086y.f36820a);
                    }
                }
                while (r4.hasNext()) {
                    if (!host.equalsIgnoreCase(str3)) {
                        if (C1732w.m2979x(host, "." + str3, true)) {
                        }
                    }
                    c13402j = null;
                    while (r4.hasNext()) {
                        while (i10 < r8) {
                            List listM2870a4 = C1708A.m2870a0(str4, new String[]{"/"}, 6);
                            arrayList = new ArrayList();
                            while (r11.hasNext()) {
                                if (((String) obj).length() > 0) {
                                    arrayList.add(obj);
                                }
                            }
                            List listM2870a5 = C1708A.m2870a0(strM16988d, new String[]{"/"}, 6);
                            arrayList2 = new ArrayList();
                            while (r11.hasNext()) {
                                if (((String) obj2).length() > 0) {
                                    arrayList2.add(obj2);
                                }
                            }
                            if (arrayList.size() != arrayList2.size()) {
                                linkedHashMap = null;
                                break;
                            }
                            linkedHashMap = new LinkedHashMap();
                            while (r12.hasNext()) {
                                str = (String) pair.component1();
                                str2 = (String) pair.component2();
                                if (C1732w.m2973E(str, "{", false)) {
                                }
                                if (!str.equalsIgnoreCase(str2)) {
                                    linkedHashMap = null;
                                    break;
                                }
                            }
                            if (linkedHashMap != null) {
                                return new Pair(c13402j, linkedHashMap);
                            }
                        }
                        if (c13402j != null) {
                        }
                    }
                    if (c13402j == null) {
                        break;
                    }
                    return new Pair(c13402j, C10086y.f36820a);
                }
            }
            c13402j = null;
            for (C13402j c13402j2 : f46835b) {
                while (i10 < r8) {
                    List listM2870a6 = C1708A.m2870a0(str4, new String[]{"/"}, 6);
                    arrayList = new ArrayList();
                    while (r11.hasNext()) {
                        if (((String) obj).length() > 0) {
                            arrayList.add(obj);
                        }
                    }
                    List listM2870a7 = C1708A.m2870a0(strM16988d, new String[]{"/"}, 6);
                    arrayList2 = new ArrayList();
                    while (r11.hasNext()) {
                        if (((String) obj2).length() > 0) {
                            arrayList2.add(obj2);
                        }
                    }
                    if (arrayList.size() != arrayList2.size()) {
                        linkedHashMap = null;
                        break;
                    }
                    linkedHashMap = new LinkedHashMap();
                    while (r12.hasNext()) {
                        str = (String) pair.component1();
                        str2 = (String) pair.component2();
                        if (C1732w.m2973E(str, "{", false) || !C1732w.m2979x(str, "}", false)) {
                            if (!str.equalsIgnoreCase(str2)) {
                                linkedHashMap = null;
                                break;
                            }
                        } else {
                            String strM2882m0 = C1709B.m2882m0(1, str);
                            int length = strM2882m0.length() - 1;
                            if (length < 0) {
                                length = 0;
                            }
                            linkedHashMap.put(C1709B.m2886q0(length, strM2882m0), str2);
                        }
                    }
                    if (linkedHashMap != null) {
                        return new Pair(c13402j2, linkedHashMap);
                    }
                }
                if (c13402j != null && host != null && (set = c13402j2.f46881h) != null) {
                    Set<String> set4 = set;
                    if (!(set4 instanceof Collection) || !set4.isEmpty()) {
                        Iterator<T> it2 = set4.iterator();
                        while (it2.hasNext()) {
                            if (C1732w.m2980y((String) it2.next(), host, true)) {
                                c13402j = c13402j2;
                                break;
                            }
                        }
                    }
                }
            }
            if (c13402j == null) {
                return new Pair(c13402j, C10086y.f36820a);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static void m16987c(Uri uri, Bundle bundle) {
        C19981l.m26525g(uri, "uri");
        Pair pairM16986b = m16986b(uri);
        if (pairM16986b == null) {
            uri.toString();
            return;
        }
        C13402j c13402j = (C13402j) pairM16986b.component1();
        Map<String, String> map = (Map) pairM16986b.component2();
        InterfaceC21237p<Uri, Bundle, Unit> interfaceC21237p = c13402j.f46885l;
        if (interfaceC21237p != null) {
            interfaceC21237p.invoke(uri, bundle);
            return;
        }
        bundle.putString("content_uri", uri.toString());
        String str = c13402j.f46878e;
        if (str != null) {
            bundle.putString(str, uri.toString());
        }
        if (C1732w.m2980y(uri.getQueryParameter("autoplay"), "true", true) || C1732w.m2980y(uri.getQueryParameter("playnow"), "true", true)) {
            bundle.putBoolean("intent_key_automatic_play", true);
        }
        String queryParameter = map.get("id");
        String str2 = null;
        if (queryParameter == null && (queryParameter = uri.getQueryParameter("i")) == null && (queryParameter = uri.getQueryParameter("id")) == null && (queryParameter = uri.getQueryParameter("fcId")) == null) {
            String[] strArr = c13402j.f46874a;
            if (C10075n.m14354N(strArr, "/song/{id}") || C10075n.m14354N(strArr, "/apple-curator/{id}") || C10075n.m14354N(strArr, "/concerts/artist/{id}")) {
                queryParameter = uri.getLastPathSegment();
            } else if ((!C10075n.m14354N(strArr, "/concerts/{id}") && !C10075n.m14354N(strArr, "/concerts")) || (queryParameter = uri.getLastPathSegment()) == null || queryParameter.equals("concerts")) {
                queryParameter = null;
            }
        }
        if (queryParameter != null) {
            if (C1732w.m2973E(queryParameter, "id", false) && queryParameter.length() > 2 && Character.isDigit(queryParameter.charAt(2))) {
                String strSubstring = queryParameter.substring(2);
                C19981l.m26524f(strSubstring, "substring(...)");
                str2 = strSubstring;
            } else {
                str2 = queryParameter;
            }
        }
        if (str2 != null) {
            bundle.putString("item_id", str2);
        }
        c13402j.f46884k.invoke(uri, map, str2, bundle);
    }

    /* JADX INFO: renamed from: d */
    public static String m16988d(Uri uri) {
        String strM2881l0;
        String queryParameter;
        String strConcat;
        C19981l.m26525g(uri, "uri");
        String path = uri.getPath();
        if (path == null || (strM2881l0 = C1708A.m2881l0(path, '/')) == null) {
            return null;
        }
        if (m16985a(uri) && (queryParameter = uri.getQueryParameter("p")) != null && (strConcat = "/".concat(C1708A.m2865V(C1708A.m2877h0(queryParameter, '?'), "/"))) != null) {
            strM2881l0 = strConcat;
        }
        List listM2870a0 = C1708A.m2870a0(C1708A.m2865V(strM2881l0, "/"), new String[]{"/"}, 6);
        if (listM2870a0.size() >= 2 && ((String) listM2870a0.get(0)).length() == 2) {
            CharSequence charSequence = (CharSequence) listM2870a0.get(0);
            for (int i10 = 0; i10 < charSequence.length(); i10++) {
                if (Character.isLetter(charSequence.charAt(i10))) {
                }
            }
            return C0001b.m5e("/", C10083v.m14454j0(C10083v.m14440V(listM2870a0, 1), "/", null, null, null, 62));
        }
        return strM2881l0;
    }
}
