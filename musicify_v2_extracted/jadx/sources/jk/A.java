package jk;

import G4.L;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f61278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f61279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t f61280c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C f61281d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map<Class<?>, Object> f61282e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C5165d f61283f;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public u f61284a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public C f61287d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public LinkedHashMap f61288e = new LinkedHashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f61285b = "GET";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public t.a f61286c = new t.a();

        public final void a(String name, String value) {
            kotlin.jvm.internal.l.g(name, "name");
            kotlin.jvm.internal.l.g(value, "value");
            this.f61286c.a(name, value);
        }

        public final A b() {
            Map mapUnmodifiableMap;
            u uVar = this.f61284a;
            if (uVar == null) {
                throw new IllegalStateException("url == null");
            }
            String str = this.f61285b;
            t tVarE = this.f61286c.e();
            C c10 = this.f61287d;
            LinkedHashMap linkedHashMap = this.f61288e;
            byte[] bArr = kk.b.f62957a;
            kotlin.jvm.internal.l.g(linkedHashMap, "<this>");
            if (linkedHashMap.isEmpty()) {
                mapUnmodifiableMap = p042bi.y.f36259a;
            } else {
                mapUnmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(linkedHashMap));
                kotlin.jvm.internal.l.f(mapUnmodifiableMap, "{\n    Collections.unmodi…(LinkedHashMap(this))\n  }");
            }
            return new A(uVar, str, tVarE, c10, mapUnmodifiableMap);
        }

        public final void c(C5165d cacheControl) {
            kotlin.jvm.internal.l.g(cacheControl, "cacheControl");
            String string = cacheControl.toString();
            if (string.length() == 0) {
                this.f61286c.g("Cache-Control");
            } else {
                d("Cache-Control", string);
            }
        }

        public final void d(String str, String value) {
            kotlin.jvm.internal.l.g(value, "value");
            t.a aVar = this.f61286c;
            aVar.getClass();
            t.b.a(str);
            t.b.b(value, str);
            aVar.g(str);
            aVar.c(str, value);
        }

        public final void e(t headers) {
            kotlin.jvm.internal.l.g(headers, "headers");
            this.f61286c = headers.f();
        }

        public final void f(String method, C c10) {
            kotlin.jvm.internal.l.g(method, "method");
            if (method.length() <= 0) {
                throw new IllegalArgumentException("method.isEmpty() == true");
            }
            if (c10 == null) {
                if (method.equals("POST") || method.equals("PUT") || method.equals("PATCH") || method.equals("PROPPATCH") || method.equals("REPORT")) {
                    throw new IllegalArgumentException(F9.j.c("method ", method, " must have a request body.").toString());
                }
            } else if (!L.d(method)) {
                throw new IllegalArgumentException(F9.j.c("method ", method, " must not have a request body.").toString());
            }
            this.f61285b = method;
            this.f61287d = c10;
        }

        public final void g(Class type, Object obj) {
            kotlin.jvm.internal.l.g(type, "type");
            if (obj == null) {
                this.f61288e.remove(type);
                return;
            }
            if (this.f61288e.isEmpty()) {
                this.f61288e = new LinkedHashMap();
            }
            LinkedHashMap linkedHashMap = this.f61288e;
            Object objCast = type.cast(obj);
            kotlin.jvm.internal.l.d(objCast);
            linkedHashMap.put(type, objCast);
        }

        public final void h(String url) {
            kotlin.jvm.internal.l.g(url, "url");
            if (Gj.w.E(url, "ws:", true)) {
                String strSubstring = url.substring(3);
                kotlin.jvm.internal.l.f(strSubstring, "this as java.lang.String).substring(startIndex)");
                url = "http:".concat(strSubstring);
            } else if (Gj.w.E(url, "wss:", true)) {
                String strSubstring2 = url.substring(4);
                kotlin.jvm.internal.l.f(strSubstring2, "this as java.lang.String).substring(startIndex)");
                url = "https:".concat(strSubstring2);
            }
            kotlin.jvm.internal.l.g(url, "<this>");
            u.a aVar = new u.a();
            aVar.d(null, url);
            this.f61284a = aVar.b();
        }
    }

    public A(u url, String method, t tVar, C c10, Map<Class<?>, ? extends Object> map) {
        kotlin.jvm.internal.l.g(url, "url");
        kotlin.jvm.internal.l.g(method, "method");
        this.f61278a = url;
        this.f61279b = method;
        this.f61280c = tVar;
        this.f61281d = c10;
        this.f61282e = map;
    }

    public final C5165d a() {
        C5165d c5165d = this.f61283f;
        if (c5165d != null) {
            return c5165d;
        }
        C5165d c5165d2 = C5165d.f61359n;
        C5165d c5165dA = C5165d.b.a(this.f61280c);
        this.f61283f = c5165dA;
        return c5165dA;
    }

    public final a b() {
        a aVar = new a();
        aVar.f61288e = new LinkedHashMap();
        aVar.f61284a = this.f61278a;
        aVar.f61285b = this.f61279b;
        aVar.f61287d = this.f61281d;
        Map<Class<?>, Object> map = this.f61282e;
        aVar.f61288e = map.isEmpty() ? new LinkedHashMap() : p042bi.H.B(map);
        aVar.f61286c = this.f61280c.f();
        return aVar;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Request{method=");
        sb2.append(this.f61279b);
        sb2.append(", url=");
        sb2.append(this.f61278a);
        t tVar = this.f61280c;
        if (tVar.size() != 0) {
            sb2.append(", headers=[");
            int i10 = 0;
            for (Pair<? extends String, ? extends String> pair : tVar) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    p042bi.o.z();
                    throw null;
                }
                Pair<? extends String, ? extends String> pair2 = pair;
                String strComponent1 = pair2.component1();
                String strComponent2 = pair2.component2();
                if (i10 > 0) {
                    sb2.append(", ");
                }
                sb2.append(strComponent1);
                sb2.append(':');
                sb2.append(strComponent2);
                i10 = i11;
            }
            sb2.append(']');
        }
        Map<Class<?>, Object> map = this.f61282e;
        if (!map.isEmpty()) {
            sb2.append(", tags=");
            sb2.append(map);
        }
        sb2.append('}');
        String string = sb2.toString();
        kotlin.jvm.internal.l.f(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
