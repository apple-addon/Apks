package p721jk;

import bi.C10056H;
import bi.C10076o;
import bi.C10086y;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p134G4.C1516L;
import p149Gj.C1732w;
import p739kk.C19958b;

/* JADX INFO: renamed from: jk.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19572A {

    /* JADX INFO: renamed from: a */
    public final C19600u f62867a;

    /* JADX INFO: renamed from: b */
    public final String f62868b;

    /* JADX INFO: renamed from: c */
    public final C19599t f62869c;

    /* JADX INFO: renamed from: d */
    public final AbstractC19574C f62870d;

    /* JADX INFO: renamed from: e */
    public final Map<Class<?>, Object> f62871e;

    /* JADX INFO: renamed from: f */
    public C19583d f62872f;

    /* JADX INFO: renamed from: jk.A$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public C19600u f62873a;

        /* JADX INFO: renamed from: d */
        public AbstractC19574C f62876d;

        /* JADX INFO: renamed from: e */
        public LinkedHashMap f62877e = new LinkedHashMap();

        /* JADX INFO: renamed from: b */
        public String f62874b = "GET";

        /* JADX INFO: renamed from: c */
        public C19599t.a f62875c = new C19599t.a();

        /* JADX INFO: renamed from: a */
        public final void m25963a(String name, String value) {
            C19981l.m26525g(name, "name");
            C19981l.m26525g(value, "value");
            this.f62875c.m26028a(name, value);
        }

        /* JADX INFO: renamed from: b */
        public final C19572A m25964b() {
            Map mapUnmodifiableMap;
            C19600u c19600u = this.f62873a;
            if (c19600u == null) {
                throw new IllegalStateException("url == null");
            }
            String str = this.f62874b;
            C19599t c19599tM26032e = this.f62875c.m26032e();
            AbstractC19574C abstractC19574C = this.f62876d;
            LinkedHashMap linkedHashMap = this.f62877e;
            byte[] bArr = C19958b.f64575a;
            C19981l.m26525g(linkedHashMap, "<this>");
            if (linkedHashMap.isEmpty()) {
                mapUnmodifiableMap = C10086y.f36820a;
            } else {
                mapUnmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(linkedHashMap));
                C19981l.m26524f(mapUnmodifiableMap, "{\n    Collections.unmodi…(LinkedHashMap(this))\n  }");
            }
            return new C19572A(c19600u, str, c19599tM26032e, abstractC19574C, mapUnmodifiableMap);
        }

        /* JADX INFO: renamed from: c */
        public final void m25965c(C19583d cacheControl) {
            C19981l.m26525g(cacheControl, "cacheControl");
            String string = cacheControl.toString();
            if (string.length() == 0) {
                this.f62875c.m26034g("Cache-Control");
            } else {
                m25966d("Cache-Control", string);
            }
        }

        /* JADX INFO: renamed from: d */
        public final void m25966d(String str, String value) {
            C19981l.m26525g(value, "value");
            C19599t.a aVar = this.f62875c;
            aVar.getClass();
            C19599t.b.m26035a(str);
            C19599t.b.m26036b(value, str);
            aVar.m26034g(str);
            aVar.m26030c(str, value);
        }

        /* JADX INFO: renamed from: e */
        public final void m25967e(C19599t headers) {
            C19981l.m26525g(headers, "headers");
            this.f62875c = headers.m26024f();
        }

        /* JADX INFO: renamed from: f */
        public final void m25968f(String method, AbstractC19574C abstractC19574C) {
            C19981l.m26525g(method, "method");
            if (method.length() <= 0) {
                throw new IllegalArgumentException("method.isEmpty() == true");
            }
            if (abstractC19574C == null) {
                if (method.equals("POST") || method.equals("PUT") || method.equals("PATCH") || method.equals("PROPPATCH") || method.equals("REPORT")) {
                    throw new IllegalArgumentException(C1364j.m2297c("method ", method, " must have a request body.").toString());
                }
            } else if (!C1516L.m2615d(method)) {
                throw new IllegalArgumentException(C1364j.m2297c("method ", method, " must not have a request body.").toString());
            }
            this.f62874b = method;
            this.f62876d = abstractC19574C;
        }

        /* JADX INFO: renamed from: g */
        public final void m25969g(Class type, Object obj) {
            C19981l.m26525g(type, "type");
            if (obj == null) {
                this.f62877e.remove(type);
                return;
            }
            if (this.f62877e.isEmpty()) {
                this.f62877e = new LinkedHashMap();
            }
            LinkedHashMap linkedHashMap = this.f62877e;
            Object objCast = type.cast(obj);
            C19981l.m26522d(objCast);
            linkedHashMap.put(type, objCast);
        }

        /* JADX INFO: renamed from: h */
        public final void m25970h(String url) {
            C19981l.m26525g(url, "url");
            if (C1732w.m2973E(url, "ws:", true)) {
                String strSubstring = url.substring(3);
                C19981l.m26524f(strSubstring, "this as java.lang.String).substring(startIndex)");
                url = "http:".concat(strSubstring);
            } else if (C1732w.m2973E(url, "wss:", true)) {
                String strSubstring2 = url.substring(4);
                C19981l.m26524f(strSubstring2, "this as java.lang.String).substring(startIndex)");
                url = "https:".concat(strSubstring2);
            }
            C19981l.m26525g(url, "<this>");
            C19600u.a aVar = new C19600u.a();
            aVar.m26050d(null, url);
            this.f62873a = aVar.m26048b();
        }
    }

    public C19572A(C19600u url, String method, C19599t c19599t, AbstractC19574C abstractC19574C, Map<Class<?>, ? extends Object> map) {
        C19981l.m26525g(url, "url");
        C19981l.m26525g(method, "method");
        this.f62867a = url;
        this.f62868b = method;
        this.f62869c = c19599t;
        this.f62870d = abstractC19574C;
        this.f62871e = map;
    }

    /* JADX INFO: renamed from: a */
    public final C19583d m25961a() {
        C19583d c19583d = this.f62872f;
        if (c19583d != null) {
            return c19583d;
        }
        C19583d c19583d2 = C19583d.f62951n;
        C19583d c19583dM25994a = C19583d.b.m25994a(this.f62869c);
        this.f62872f = c19583dM25994a;
        return c19583dM25994a;
    }

    /* JADX INFO: renamed from: b */
    public final a m25962b() {
        a aVar = new a();
        aVar.f62877e = new LinkedHashMap();
        aVar.f62873a = this.f62867a;
        aVar.f62874b = this.f62868b;
        aVar.f62876d = this.f62870d;
        Map<Class<?>, Object> map = this.f62871e;
        aVar.f62877e = map.isEmpty() ? new LinkedHashMap() : C10056H.m14321B(map);
        aVar.f62875c = this.f62869c.m26024f();
        return aVar;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Request{method=");
        sb2.append(this.f62868b);
        sb2.append(", url=");
        sb2.append(this.f62867a);
        C19599t c19599t = this.f62869c;
        if (c19599t.size() != 0) {
            sb2.append(", headers=[");
            int i10 = 0;
            for (Pair<? extends String, ? extends String> pair : c19599t) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    C10076o.m14396z();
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
        Map<Class<?>, Object> map = this.f62871e;
        if (!map.isEmpty()) {
            sb2.append(", tags=");
            sb2.append(map);
        }
        sb2.append('}');
        String string = sb2.toString();
        C19981l.m26524f(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
