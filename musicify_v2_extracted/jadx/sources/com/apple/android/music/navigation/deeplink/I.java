package com.apple.android.music.navigation.deeplink;

import I.W;
import android.net.Uri;
import android.os.Bundle;
import com.apple.android.music.common.EnumC3570z;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final I f45586a = new I();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final List<j> f45587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Set<String> f45588c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Set<String> f45589d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final y f45590a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f45591b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final EnumC3570z f45592c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f45593d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Set<EnumC3834c> f45594e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final N9.a f45595f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final EnumC3832a f45596g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final Class<?> f45597h;

        /* JADX WARN: Multi-variable type inference failed */
        public a(y type, int i10, EnumC3570z enumC3570z, String str, Set<? extends EnumC3834c> gates, N9.a aVar, EnumC3832a enumC3832a, Class<?> cls) {
            kotlin.jvm.internal.l.g(type, "type");
            kotlin.jvm.internal.l.g(gates, "gates");
            this.f45590a = type;
            this.f45591b = i10;
            this.f45592c = enumC3570z;
            this.f45593d = str;
            this.f45594e = gates;
            this.f45595f = aVar;
            this.f45596g = enumC3832a;
            this.f45597h = cls;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f45590a == aVar.f45590a && this.f45591b == aVar.f45591b && this.f45592c == aVar.f45592c && kotlin.jvm.internal.l.c(this.f45593d, aVar.f45593d) && kotlin.jvm.internal.l.c(this.f45594e, aVar.f45594e) && kotlin.jvm.internal.l.c(this.f45595f, aVar.f45595f) && this.f45596g == aVar.f45596g && kotlin.jvm.internal.l.c(this.f45597h, aVar.f45597h);
        }

        public final int hashCode() {
            int iA = W.a(this.f45591b, this.f45590a.hashCode() * 31, 31);
            EnumC3570z enumC3570z = this.f45592c;
            int iHashCode = (iA + (enumC3570z == null ? 0 : enumC3570z.hashCode())) * 31;
            String str = this.f45593d;
            int iHashCode2 = (this.f45594e.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31;
            N9.a aVar = this.f45595f;
            int iHashCode3 = (iHashCode2 + (aVar == null ? 0 : aVar.hashCode())) * 31;
            EnumC3832a enumC3832a = this.f45596g;
            int iHashCode4 = (iHashCode3 + (enumC3832a == null ? 0 : enumC3832a.hashCode())) * 31;
            Class<?> cls = this.f45597h;
            return iHashCode4 + (cls != null ? cls.hashCode() : 0);
        }

        public final String toString() {
            return "RouteMatch(type=" + this.f45590a + ", navId=" + this.f45591b + ", bottomTab=" + this.f45592c + ", urlKey=" + this.f45593d + ", gates=" + this.f45594e + ", handlerOverride=" + this.f45595f + ", commerceAction=" + this.f45596g + ", activityClass=" + this.f45597h + ")";
        }
    }

    static {
        kotlin.jvm.internal.G.f62970a.b(I.class).i();
        f45587b = x.f45640c;
        f45588c = p042bi.n.q0(new String[]{"applemusic.com", "itun.es"});
        f45589d = p042bi.n.q0(new String[]{"apple.com", "icloud.com"});
    }

    public static boolean a(Uri uri) {
        kotlin.jvm.internal.l.g(uri, "uri");
        List<String> pathSegments = uri.getPathSegments();
        kotlin.jvm.internal.l.d(pathSegments);
        if (!kotlin.jvm.internal.l.c(p042bi.v.d0(pathSegments), "deeplink")) {
            if (pathSegments.size() >= 2) {
                String str = pathSegments.get(0);
                kotlin.jvm.internal.l.f(str, "get(...)");
                String str2 = str;
                if (str2.length() == 2) {
                    for (int i10 = 0; i10 < str2.length(); i10++) {
                        if (Character.isLetter(str2.charAt(i10))) {
                        }
                    }
                    if (kotlin.jvm.internal.l.c(pathSegments.get(1), "deeplink")) {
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
    public static Pair b(Uri uri) {
        String strD;
        j jVar;
        int i10;
        Set<String> set;
        ArrayList arrayList;
        ArrayList arrayList2;
        LinkedHashMap linkedHashMap;
        String str;
        String str2;
        Set<String> set2;
        String queryParameter = uri.getQueryParameter("app");
        if ((queryParameter == null || !queryParameter.equalsIgnoreCase("itunes")) && (strD = d(uri)) != null) {
            String host = uri.getHost();
            if (strD.length() == 0 && host != null) {
                Set<String> set3 = f45588c;
                if (!(set3 instanceof Collection) || !set3.isEmpty()) {
                    Iterator<T> it = set3.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            set2 = f45589d;
                            if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                                for (String str3 : set2) {
                                    if (!host.equalsIgnoreCase(str3)) {
                                        if (Gj.w.x(host, "." + str3, true)) {
                                        }
                                    }
                                }
                            }
                        } else if (Gj.w.y((String) it.next(), host, true)) {
                        }
                        jVar = null;
                        while (r4.hasNext()) {
                            for (String str4 : jVar.f45626a) {
                                List listA0 = Gj.A.a0(str4, new String[]{"/"}, 6);
                                arrayList = new ArrayList();
                                for (Object obj : listA0) {
                                    if (((String) obj).length() > 0) {
                                        arrayList.add(obj);
                                    }
                                }
                                List listA1 = Gj.A.a0(strD, new String[]{"/"}, 6);
                                arrayList2 = new ArrayList();
                                for (Object obj2 : listA1) {
                                    if (((String) obj2).length() > 0) {
                                        arrayList2.add(obj2);
                                    }
                                }
                                if (arrayList.size() != arrayList2.size()) {
                                    linkedHashMap = null;
                                    break;
                                }
                                linkedHashMap = new LinkedHashMap();
                                for (Pair pair : p042bi.v.U0(arrayList, arrayList2)) {
                                    str = (String) pair.component1();
                                    str2 = (String) pair.component2();
                                    if (Gj.w.E(str, "{", false)) {
                                    }
                                    if (!str.equalsIgnoreCase(str2)) {
                                        linkedHashMap = null;
                                        break;
                                    }
                                }
                                if (linkedHashMap != null) {
                                    return new Pair(jVar, linkedHashMap);
                                }
                            }
                            if (jVar != null) {
                            }
                        }
                        if (jVar == null) {
                            break;
                        }
                        return new Pair(jVar, p042bi.y.f36259a);
                    }
                }
                set2 = f45589d;
                if (!(set2 instanceof Collection)) {
                    while (r4.hasNext()) {
                        if (!host.equalsIgnoreCase(str3)) {
                            if (Gj.w.x(host, "." + str3, true)) {
                            }
                        }
                        jVar = null;
                        while (r4.hasNext()) {
                            while (i10 < r8) {
                                List listA2 = Gj.A.a0(str4, new String[]{"/"}, 6);
                                arrayList = new ArrayList();
                                while (r11.hasNext()) {
                                    if (((String) obj).length() > 0) {
                                        arrayList.add(obj);
                                    }
                                }
                                List listA3 = Gj.A.a0(strD, new String[]{"/"}, 6);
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
                                    if (Gj.w.E(str, "{", false)) {
                                    }
                                    if (!str.equalsIgnoreCase(str2)) {
                                        linkedHashMap = null;
                                        break;
                                    }
                                }
                                if (linkedHashMap != null) {
                                    return new Pair(jVar, linkedHashMap);
                                }
                            }
                            if (jVar != null) {
                            }
                        }
                        if (jVar == null) {
                            break;
                        }
                        return new Pair(jVar, p042bi.y.f36259a);
                    }
                }
                while (r4.hasNext()) {
                    if (!host.equalsIgnoreCase(str3)) {
                        if (Gj.w.x(host, "." + str3, true)) {
                        }
                    }
                    jVar = null;
                    while (r4.hasNext()) {
                        while (i10 < r8) {
                            List listA4 = Gj.A.a0(str4, new String[]{"/"}, 6);
                            arrayList = new ArrayList();
                            while (r11.hasNext()) {
                                if (((String) obj).length() > 0) {
                                    arrayList.add(obj);
                                }
                            }
                            List listA5 = Gj.A.a0(strD, new String[]{"/"}, 6);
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
                                if (Gj.w.E(str, "{", false)) {
                                }
                                if (!str.equalsIgnoreCase(str2)) {
                                    linkedHashMap = null;
                                    break;
                                }
                            }
                            if (linkedHashMap != null) {
                                return new Pair(jVar, linkedHashMap);
                            }
                        }
                        if (jVar != null) {
                        }
                    }
                    if (jVar == null) {
                        break;
                    }
                    return new Pair(jVar, p042bi.y.f36259a);
                }
            }
            jVar = null;
            for (j jVar2 : f45587b) {
                while (i10 < r8) {
                    List listA6 = Gj.A.a0(str4, new String[]{"/"}, 6);
                    arrayList = new ArrayList();
                    while (r11.hasNext()) {
                        if (((String) obj).length() > 0) {
                            arrayList.add(obj);
                        }
                    }
                    List listA7 = Gj.A.a0(strD, new String[]{"/"}, 6);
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
                        if (Gj.w.E(str, "{", false) || !Gj.w.x(str, "}", false)) {
                            if (!str.equalsIgnoreCase(str2)) {
                                linkedHashMap = null;
                                break;
                            }
                        } else {
                            String strM0 = Gj.B.m0(1, str);
                            int length = strM0.length() - 1;
                            if (length < 0) {
                                length = 0;
                            }
                            linkedHashMap.put(Gj.B.q0(length, strM0), str2);
                        }
                    }
                    if (linkedHashMap != null) {
                        return new Pair(jVar2, linkedHashMap);
                    }
                }
                if (jVar != null && host != null && (set = jVar2.f45633h) != null) {
                    Set<String> set4 = set;
                    if (!(set4 instanceof Collection) || !set4.isEmpty()) {
                        Iterator<T> it2 = set4.iterator();
                        while (it2.hasNext()) {
                            if (Gj.w.y((String) it2.next(), host, true)) {
                                jVar = jVar2;
                                break;
                            }
                        }
                    }
                }
            }
            if (jVar == null) {
                return new Pair(jVar, p042bi.y.f36259a);
            }
        }
        return null;
    }

    public static void c(Uri uri, Bundle bundle) {
        kotlin.jvm.internal.l.g(uri, "uri");
        Pair pairB = b(uri);
        if (pairB == null) {
            uri.toString();
            return;
        }
        j jVar = (j) pairB.component1();
        Map<String, String> map = (Map) pairB.component2();
        p308oi.p<Uri, Bundle, Unit> pVar = jVar.l;
        if (pVar != null) {
            pVar.invoke(uri, bundle);
            return;
        }
        bundle.putString("content_uri", uri.toString());
        String str = jVar.f45630e;
        if (str != null) {
            bundle.putString(str, uri.toString());
        }
        if (Gj.w.y(uri.getQueryParameter("autoplay"), "true", true) || Gj.w.y(uri.getQueryParameter("playnow"), "true", true)) {
            bundle.putBoolean("intent_key_automatic_play", true);
        }
        String queryParameter = map.get("id");
        String str2 = null;
        if (queryParameter == null && (queryParameter = uri.getQueryParameter("i")) == null && (queryParameter = uri.getQueryParameter("id")) == null && (queryParameter = uri.getQueryParameter("fcId")) == null) {
            String[] strArr = jVar.f45626a;
            if (p042bi.n.N(strArr, "/song/{id}") || p042bi.n.N(strArr, "/apple-curator/{id}") || p042bi.n.N(strArr, "/concerts/artist/{id}")) {
                queryParameter = uri.getLastPathSegment();
            } else if ((!p042bi.n.N(strArr, "/concerts/{id}") && !p042bi.n.N(strArr, "/concerts")) || (queryParameter = uri.getLastPathSegment()) == null || queryParameter.equals("concerts")) {
                queryParameter = null;
            }
        }
        if (queryParameter != null) {
            if (Gj.w.E(queryParameter, "id", false) && queryParameter.length() > 2 && Character.isDigit(queryParameter.charAt(2))) {
                String strSubstring = queryParameter.substring(2);
                kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
                str2 = strSubstring;
            } else {
                str2 = queryParameter;
            }
        }
        if (str2 != null) {
            bundle.putString("item_id", str2);
        }
        jVar.f45636k.invoke(uri, map, str2, bundle);
    }

    public static String d(Uri uri) {
        String strL0;
        String queryParameter;
        String strConcat;
        kotlin.jvm.internal.l.g(uri, "uri");
        String path = uri.getPath();
        if (path == null || (strL0 = Gj.A.l0(path, '/')) == null) {
            return null;
        }
        if (a(uri) && (queryParameter = uri.getQueryParameter("p")) != null && (strConcat = "/".concat(Gj.A.V(Gj.A.h0(queryParameter, '?'), "/"))) != null) {
            strL0 = strConcat;
        }
        List listA0 = Gj.A.a0(Gj.A.V(strL0, "/"), new String[]{"/"}, 6);
        if (listA0.size() >= 2 && ((String) listA0.get(0)).length() == 2) {
            CharSequence charSequence = (CharSequence) listA0.get(0);
            for (int i10 = 0; i10 < charSequence.length(); i10++) {
                if (Character.isLetter(charSequence.charAt(i10))) {
                }
            }
            return A.b.e("/", p042bi.v.j0(p042bi.v.V(listA0, 1), "/", null, null, null, 62));
        }
        return strL0;
    }
}
