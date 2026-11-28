package p382sb;

import Gj.w;
import I.k1;
import J4.R2;
import Nj.C1709l;
import Oc.c;
import Vi.E;
import android.content.Context;
import com.apple.android.music.library3.W;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.InputStream;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import jk.A;
import jk.B;
import jk.C;
import jk.C5164c;
import jk.D;
import jk.k;
import jk.p;
import jk.t;
import jk.u;
import jk.y;
import kk.b;
import kotlin.Pair;
import kotlin.jvm.internal.F;
import kotlin.jvm.internal.l;
import nk.e;
import p020ai.n;
import p020ai.r;
import p042bi.o;
import p042bi.v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class g implements c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f75576c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f75577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y f75578b;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f75579a;

        static {
            int[] iArr = new int[Request.Method.values().length];
            try {
                iArr[Request.Method.POST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Request.Method.Put.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Request.Method.Patch.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Request.Method.GET.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Request.Method.Connect.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Request.Method.Delete.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Request.Method.Head.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[Request.Method.Options.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[Request.Method.Trace.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            f75579a = iArr;
        }
    }

    public g() {
        y.a aVar = new y.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        aVar.f61524b = new k1(20, timeUnit);
        if (c.h().m()) {
            c.h().n();
        }
        if (!l.c(null, aVar.f61534m)) {
            aVar.f61522C = null;
        }
        aVar.f61534m = null;
        aVar.f61532j = new k();
        aVar.f61533k = null;
        aVar.a(60L, timeUnit);
        aVar.b(60L, timeUnit);
        aVar.c(60L, timeUnit);
        ArrayList arrayListP = o.p(k.f61402e);
        if (!arrayListP.equals(aVar.f61540s)) {
            aVar.f61522C = null;
        }
        aVar.f61540s = b.x(arrayListP);
        aVar.f61525c.add(new l());
        aVar.f61526d.add(new p382sb.a());
        y yVar = new y(aVar);
        this.f75577a = yVar;
        y.a aVarB = yVar.b();
        aVarB.f61533k = new C5164c(new File(((Context) c.h().a().f2301a).getCacheDir(), "OkHttpCache"), 52428800L);
        this.f75578b = new y(aVarB);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v7, types: [T, jk.y] */
    /* JADX WARN: Type inference failed for: r11v3, types: [T, java.io.ByteArrayInputStream] */
    /* JADX WARN: Type inference failed for: r13v1, types: [T, jk.y] */
    /* JADX WARN: Type inference failed for: r13v7, types: [T, jk.y] */
    /* JADX WARN: Type inference failed for: r9v8, types: [T, byte[]] */
    @Override // p382sb.c
    public final Object a(Request request, p150gi.c cVar) throws Throwable {
        h hVar;
        String str;
        B bA;
        y yVar;
        F f10;
        Object obj;
        F f11;
        A a10;
        Request request2;
        String strConcat;
        A a11;
        A a12;
        g gVar = this;
        int i10 = 2;
        if (cVar instanceof h) {
            hVar = (h) cVar;
            int i11 = hVar.f75587h;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                hVar.f75587h = i11 - Integer.MIN_VALUE;
            } else {
                hVar = new h(gVar, cVar);
            }
        } else {
            hVar = new h(gVar, cVar);
        }
        Object obj2 = hVar.f75585f;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i12 = hVar.f75587h;
        if (i12 == 0) {
            r.b(obj2);
            t.a aVar2 = new t.a();
            for (Pair<? extends String, ? extends Object> pair : request.getHeaders()) {
                String string = pair.getSecond().toString();
                if (string.length() > 0) {
                    aVar2.a(pair.getFirst(), string);
                }
            }
            List<Pair<String, Object>> headers$StoreApi_musicRelease = request.getHeaders().getHeaders$StoreApi_musicRelease();
            if (!(headers$StoreApi_musicRelease instanceof Collection) || !headers$StoreApi_musicRelease.isEmpty()) {
                Iterator<T> it = headers$StoreApi_musicRelease.iterator();
                do {
                    if (!it.hasNext()) {
                        c.h();
                        aVar2.a(AppleHeaderName.UserAgent, p243lb.a.j());
                        break;
                    }
                } while (!w.y((String) ((Pair) it.next()).getFirst(), AppleHeaderName.UserAgent, true));
            } else {
                c.h();
                aVar2.a(AppleHeaderName.UserAgent, p243lb.a.j());
                break;
            }
            Map<String, String> params = request.getParams();
            ArrayList arrayList = new ArrayList(params.size());
            for (Map.Entry<String, String> entry : params.entrySet()) {
                arrayList.add(((Object) entry.getKey()) + "=" + ((Object) entry.getValue()));
            }
            String strJ0 = v.j0(arrayList, "&", null, null, null, 62);
            l.g(strJ0, "<this>");
            String str2 = strJ0.length() > 0 ? strJ0 : null;
            if (str2 != null && (strConcat = "?".concat(str2)) != null) {
                strJ0 = strConcat;
            }
            A.a aVar3 = new A.a();
            aVar3.h(request.getUri() + strJ0);
            aVar3.e(aVar2.e());
            aVar3.g(Object.class, request);
            Request.Method method = request.getMethod();
            l.g(method, "<this>");
            int[] iArr = a.f75579a;
            switch (iArr[method.ordinal()]) {
                case 1:
                    str = "POST";
                    break;
                case 2:
                    str = "PUT";
                    break;
                case 3:
                    str = "PATCH";
                    break;
                case 4:
                    str = "GET";
                    break;
                case 5:
                    str = "CONNECT";
                    break;
                case 6:
                    str = "DELETE";
                    break;
                case 7:
                    str = "HEAD";
                    break;
                case 8:
                    str = "OPTIONS";
                    break;
                case 9:
                    str = "TRACE";
                    break;
                default:
                    throw new n();
            }
            Request.Method method2 = request.getMethod();
            l.g(method2, "<this>");
            int i13 = iArr[method2.ordinal()];
            if (i13 == 1 || i13 == 2 || i13 == 3) {
                byte[] content = request.getBody();
                l.g(content, "content");
                bA = C.a.a(content.length, null, content);
            } else {
                bA = null;
            }
            aVar3.f(str, bA);
            A aB = aVar3.b();
            F f12 = new F();
            f12.f62969a = new byte[0];
            F f13 = new F();
            f13.f62969a = new ByteArrayInputStream(new byte[0]);
            Object obj3 = request.getTagger().get("okhttp3_listener");
            p bVar = obj3 instanceof p ? (p) obj3 : null;
            if (bVar == null) {
                bVar = c.h().f64291c != null ? new b() : null;
            }
            F f14 = new F();
            f14.f62969a = gVar.f75577a;
            if (request.getShouldCache()) {
                f14.f62969a = gVar.f75578b;
            }
            if (request.getEnforceIdmsOidPinning()) {
                y.a aVarB = ((y) f14.f62969a).b();
                final HostnameVerifier defaultHostnameVerifier = HttpsURLConnection.getDefaultHostnameVerifier();
                HostnameVerifier hostnameVerifier = new HostnameVerifier() { // from class: sb.j
                    @Override // javax.net.ssl.HostnameVerifier
                    public final boolean verify(String str3, SSLSession sSLSession) {
                        if (defaultHostnameVerifier.verify(str3, sSLSession)) {
                            if (l.c(str3, "gsd.apple.com")) {
                                try {
                                    Certificate[] peerCertificates = sSLSession.getPeerCertificates();
                                    if (peerCertificates.length >= 2) {
                                        Certificate certificate = peerCertificates[0];
                                        l.f(certificate, "get(...)");
                                        if (!(certificate instanceof X509Certificate) ? false : ((X509Certificate) certificate).getNonCriticalExtensionOIDs().contains("1.2.840.113635.100.6.27.2")) {
                                            Certificate certificate2 = peerCertificates[1];
                                            l.f(certificate2, "get(...)");
                                            if (!(!(certificate2 instanceof X509Certificate) ? false : ((X509Certificate) certificate2).getNonCriticalExtensionOIDs().contains("1.2.840.113635.100.6.2.12"))) {
                                            }
                                        }
                                    }
                                } catch (SSLException unused) {
                                }
                            }
                            return true;
                        }
                        return false;
                    }
                };
                if (!hostnameVerifier.equals(aVarB.f61542u)) {
                    aVarB.f61522C = null;
                }
                aVarB.f61542u = hostnameVerifier;
                f14.f62969a = new y(aVarB);
            }
            if (bVar != null) {
                y.a aVarB2 = ((y) f14.f62969a).b();
                byte[] bArr = b.f62957a;
                aVarB2.f61527e = new R2(bVar);
                yVar = new y(aVarB2);
            } else {
                yVar = (y) f14.f62969a;
            }
            hVar.f75580a = gVar;
            hVar.f75581b = request;
            hVar.f75582c = aB;
            hVar.f75583d = f12;
            hVar.f75584e = f13;
            hVar.f75587h = 1;
            C1709l c1709l = new C1709l(1, W.c(hVar));
            c1709l.s();
            if (!request.getFollowRedirects()) {
                y.a aVarB3 = yVar.b();
                aVarB3.f61530h = false;
                yVar = new y(aVarB3);
            }
            e eVarA = yVar.a(aB);
            Throwable th2 = new Throwable("sendRequest called here");
            c1709l.u(new E(eVarA, i10));
            f10 = f12;
            eVarA.z0(new i(c1709l, th2, request, f13, f10));
            Object objR = c1709l.r();
            p129fi.a aVar4 = p129fi.a.COROUTINE_SUSPENDED;
            if (objR == aVar) {
                return aVar;
            }
            obj = objR;
            f11 = f13;
            a10 = aB;
            request2 = request;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            F f15 = hVar.f75584e;
            F f16 = hVar.f75583d;
            a10 = hVar.f75582c;
            request2 = hVar.f75581b;
            g gVar2 = hVar.f75580a;
            r.b(obj2);
            f10 = f16;
            obj = obj2;
            f11 = f15;
            gVar = gVar2;
        }
        D d10 = (D) obj;
        Response response = new Response();
        response.setBody((byte[]) f10.f62969a);
        response.setBodyStream((InputStream) f11.f62969a);
        response.setStatusCode(d10.f61296d);
        t tVar = d10.f61298f;
        response.getHeaders().putAll(new TreeMap((Map) tVar.g()));
        int statusCode = response.getStatusCode();
        D d11 = d10.f61300h;
        if (statusCode != 302 && d11 != null && (a12 = d11.f61293a) != null) {
            TreeMap treeMapG = a12.f61280c.g();
            request2.getHeaders().clear();
            request2.getHeaders().putAll(treeMapG);
        }
        l.d(a10);
        gVar.getClass();
        u uVar = a10.f61278a;
        uVar.i().toString();
        if (d11 != null && (a11 = d11.f61293a) != null) {
            for (Map.Entry entry2 : new TreeMap((Map) a11.f61280c.g()).entrySet()) {
                Object key = entry2.getKey();
                Object value = entry2.getValue();
                Objects.toString(key);
                Objects.toString(value);
            }
        }
        uVar.i().toString();
        for (Map.Entry entry3 : new TreeMap((Map) tVar.g()).entrySet()) {
            Object key2 = entry3.getKey();
            Object value2 = entry3.getValue();
            Objects.toString(key2);
            Objects.toString(value2);
        }
        return response;
    }
}
