package sb;

import ai.C8537n;
import ai.C8541r;
import android.content.Context;
import bi.C10076o;
import bi.C10083v;
import com.apple.android.music.library3.C12957W;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import fi.EnumC18475a;
import gi.AbstractC18775c;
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
import kotlin.Pair;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import lb.C20306a;
import p149Gj.C1732w;
import p170I.C2124k1;
import p196J4.C2626R2;
import p292Nj.C4111l;
import p306Oc.C4446c;
import p456Vi.C7225E;
import p721jk.AbstractC19574C;
import p721jk.AbstractC19595p;
import p721jk.C19572A;
import p721jk.C19573B;
import p721jk.C19575D;
import p721jk.C19582c;
import p721jk.C19590k;
import p721jk.C19599t;
import p721jk.C19600u;
import p721jk.C19604y;
import p739kk.C19958b;
import p783nk.C20913e;

/* JADX INFO: renamed from: sb.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23153g implements InterfaceC23149c {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f77310c = 0;

    /* JADX INFO: renamed from: a */
    public final C19604y f77311a;

    /* JADX INFO: renamed from: b */
    public final C19604y f77312b;

    /* JADX INFO: renamed from: sb.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f77313a;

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
            f77313a = iArr;
        }
    }

    public C23153g() {
        C19604y.a aVar = new C19604y.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        aVar.f63120b = new C2124k1(20, timeUnit);
        if (C4446c.m6770h().m26787m()) {
            C4446c.m6770h().m26788n();
        }
        if (!C19981l.m26521c(null, aVar.f63131m)) {
            aVar.f63118C = null;
        }
        aVar.f63131m = null;
        aVar.f63128j = new C23157k();
        aVar.f63129k = null;
        aVar.m26066a(60L, timeUnit);
        aVar.m26067b(60L, timeUnit);
        aVar.m26068c(60L, timeUnit);
        ArrayList arrayListM14386p = C10076o.m14386p(C19590k.f62996e);
        if (!arrayListM14386p.equals(aVar.f63137s)) {
            aVar.f63118C = null;
        }
        aVar.f63137s = C19958b.m26482x(arrayListM14386p);
        aVar.f63121c.add(new C23158l());
        aVar.f63122d.add(new C23147a());
        C19604y c19604y = new C19604y(aVar);
        this.f77311a = c19604y;
        C19604y.a aVarM26065b = c19604y.m26065b();
        aVarM26065b.f63129k = new C19582c(new File(((Context) C4446c.m6770h().m26776a().f2300a).getCacheDir(), "OkHttpCache"), 52428800L);
        this.f77312b = new C19604y(aVarM26065b);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v7, types: [T, jk.y] */
    /* JADX WARN: Type inference failed for: r11v3, types: [T, java.io.ByteArrayInputStream] */
    /* JADX WARN: Type inference failed for: r13v1, types: [T, jk.y] */
    /* JADX WARN: Type inference failed for: r13v7, types: [T, jk.y] */
    /* JADX WARN: Type inference failed for: r9v8, types: [T, byte[]] */
    @Override // sb.InterfaceC23149c
    /* JADX INFO: renamed from: a */
    public final Object mo29469a(Request request, AbstractC18775c abstractC18775c) throws Throwable {
        C23154h c23154h;
        String str;
        C19573B c19573bM25971a;
        C19604y c19604y;
        C19964F c19964f;
        Object obj;
        C19964F c19964f2;
        C19572A c19572a;
        Request request2;
        String strConcat;
        C19572A c19572a2;
        C19572A c19572a3;
        C23153g c23153g = this;
        int i10 = 2;
        if (abstractC18775c instanceof C23154h) {
            c23154h = (C23154h) abstractC18775c;
            int i11 = c23154h.f77321h;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c23154h.f77321h = i11 - Integer.MIN_VALUE;
            } else {
                c23154h = new C23154h(c23153g, abstractC18775c);
            }
        } else {
            c23154h = new C23154h(c23153g, abstractC18775c);
        }
        Object obj2 = c23154h.f77319f;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c23154h.f77321h;
        if (i12 == 0) {
            C8541r.m11034b(obj2);
            C19599t.a aVar = new C19599t.a();
            for (Pair<? extends String, ? extends Object> pair : request.getHeaders()) {
                String string = pair.getSecond().toString();
                if (string.length() > 0) {
                    aVar.m26028a(pair.getFirst(), string);
                }
            }
            List<Pair<String, Object>> headers$StoreApi_musicRelease = request.getHeaders().getHeaders$StoreApi_musicRelease();
            if (!(headers$StoreApi_musicRelease instanceof Collection) || !headers$StoreApi_musicRelease.isEmpty()) {
                Iterator<T> it = headers$StoreApi_musicRelease.iterator();
                do {
                    if (!it.hasNext()) {
                        C4446c.m6770h();
                        aVar.m26028a(AppleHeaderName.UserAgent, C20306a.m26775j());
                        break;
                    }
                } while (!C1732w.m2980y((String) ((Pair) it.next()).getFirst(), AppleHeaderName.UserAgent, true));
            } else {
                C4446c.m6770h();
                aVar.m26028a(AppleHeaderName.UserAgent, C20306a.m26775j());
                break;
            }
            Map<String, String> params = request.getParams();
            ArrayList arrayList = new ArrayList(params.size());
            for (Map.Entry<String, String> entry : params.entrySet()) {
                arrayList.add(((Object) entry.getKey()) + "=" + ((Object) entry.getValue()));
            }
            String strM14454j0 = C10083v.m14454j0(arrayList, "&", null, null, null, 62);
            C19981l.m26525g(strM14454j0, "<this>");
            String str2 = strM14454j0.length() > 0 ? strM14454j0 : null;
            if (str2 != null && (strConcat = "?".concat(str2)) != null) {
                strM14454j0 = strConcat;
            }
            C19572A.a aVar2 = new C19572A.a();
            aVar2.m25970h(request.getUri() + strM14454j0);
            aVar2.m25967e(aVar.m26032e());
            aVar2.m25969g(Object.class, request);
            Request.Method method = request.getMethod();
            C19981l.m26525g(method, "<this>");
            int[] iArr = a.f77313a;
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
                    throw new C8537n();
            }
            Request.Method method2 = request.getMethod();
            C19981l.m26525g(method2, "<this>");
            int i13 = iArr[method2.ordinal()];
            if (i13 == 1 || i13 == 2 || i13 == 3) {
                byte[] content = request.getBody();
                C19981l.m26525g(content, "content");
                c19573bM25971a = AbstractC19574C.a.m25971a(content.length, null, content);
            } else {
                c19573bM25971a = null;
            }
            aVar2.m25968f(str, c19573bM25971a);
            C19572A c19572aM25964b = aVar2.m25964b();
            C19964F c19964f3 = new C19964F();
            c19964f3.f64587a = new byte[0];
            C19964F c19964f4 = new C19964F();
            c19964f4.f64587a = new ByteArrayInputStream(new byte[0]);
            Object obj3 = request.getTagger().get("okhttp3_listener");
            AbstractC19595p c23148b = obj3 instanceof AbstractC19595p ? (AbstractC19595p) obj3 : null;
            if (c23148b == null) {
                c23148b = C4446c.m6770h().f65932c != null ? new C23148b() : null;
            }
            C19964F c19964f5 = new C19964F();
            c19964f5.f64587a = c23153g.f77311a;
            if (request.getShouldCache()) {
                c19964f5.f64587a = c23153g.f77312b;
            }
            if (request.getEnforceIdmsOidPinning()) {
                C19604y.a aVarM26065b = ((C19604y) c19964f5.f64587a).m26065b();
                final HostnameVerifier defaultHostnameVerifier = HttpsURLConnection.getDefaultHostnameVerifier();
                HostnameVerifier hostnameVerifier = new HostnameVerifier() { // from class: sb.j
                    @Override // javax.net.ssl.HostnameVerifier
                    public final boolean verify(String str3, SSLSession sSLSession) {
                        if (defaultHostnameVerifier.verify(str3, sSLSession)) {
                            if (C19981l.m26521c(str3, "gsd.apple.com")) {
                                try {
                                    Certificate[] peerCertificates = sSLSession.getPeerCertificates();
                                    if (peerCertificates.length >= 2) {
                                        Certificate certificate = peerCertificates[0];
                                        C19981l.m26524f(certificate, "get(...)");
                                        if (!(certificate instanceof X509Certificate) ? false : ((X509Certificate) certificate).getNonCriticalExtensionOIDs().contains("1.2.840.113635.100.6.27.2")) {
                                            Certificate certificate2 = peerCertificates[1];
                                            C19981l.m26524f(certificate2, "get(...)");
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
                if (!hostnameVerifier.equals(aVarM26065b.f63139u)) {
                    aVarM26065b.f63118C = null;
                }
                aVarM26065b.f63139u = hostnameVerifier;
                c19964f5.f64587a = new C19604y(aVarM26065b);
            }
            if (c23148b != null) {
                C19604y.a aVarM26065b2 = ((C19604y) c19964f5.f64587a).m26065b();
                byte[] bArr = C19958b.f64575a;
                aVarM26065b2.f63123e = new C2626R2(c23148b);
                c19604y = new C19604y(aVarM26065b2);
            } else {
                c19604y = (C19604y) c19964f5.f64587a;
            }
            c23154h.f77314a = c23153g;
            c23154h.f77315b = request;
            c23154h.f77316c = c19572aM25964b;
            c23154h.f77317d = c19964f3;
            c23154h.f77318e = c19964f4;
            c23154h.f77321h = 1;
            C4111l c4111l = new C4111l(1, C12957W.m16698c(c23154h));
            c4111l.m6245s();
            if (!request.getFollowRedirects()) {
                C19604y.a aVarM26065b3 = c19604y.m26065b();
                aVarM26065b3.f63126h = false;
                c19604y = new C19604y(aVarM26065b3);
            }
            C20913e c20913eMo25998a = c19604y.mo25998a(c19572aM25964b);
            Throwable th2 = new Throwable("sendRequest called here");
            c4111l.m6247u(new C7225E(c20913eMo25998a, i10));
            c19964f = c19964f3;
            c20913eMo25998a.mo25997z0(new C23155i(c4111l, th2, request, c19964f4, c19964f));
            Object objM6244r = c4111l.m6244r();
            EnumC18475a enumC18475a2 = EnumC18475a.COROUTINE_SUSPENDED;
            if (objM6244r == enumC18475a) {
                return enumC18475a;
            }
            obj = objM6244r;
            c19964f2 = c19964f4;
            c19572a = c19572aM25964b;
            request2 = request;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C19964F c19964f6 = c23154h.f77318e;
            C19964F c19964f7 = c23154h.f77317d;
            c19572a = c23154h.f77316c;
            request2 = c23154h.f77315b;
            C23153g c23153g2 = c23154h.f77314a;
            C8541r.m11034b(obj2);
            c19964f = c19964f7;
            obj = obj2;
            c19964f2 = c19964f6;
            c23153g = c23153g2;
        }
        C19575D c19575d = (C19575D) obj;
        Response response = new Response();
        response.setBody((byte[]) c19964f.f64587a);
        response.setBodyStream((InputStream) c19964f2.f64587a);
        response.setStatusCode(c19575d.f62885d);
        C19599t c19599t = c19575d.f62887f;
        response.getHeaders().putAll(new TreeMap((Map) c19599t.m26025g()));
        int statusCode = response.getStatusCode();
        C19575D c19575d2 = c19575d.f62889h;
        if (statusCode != 302 && c19575d2 != null && (c19572a3 = c19575d2.f62882a) != null) {
            TreeMap treeMapM26025g = c19572a3.f62869c.m26025g();
            request2.getHeaders().clear();
            request2.getHeaders().putAll(treeMapM26025g);
        }
        C19981l.m26522d(c19572a);
        c23153g.getClass();
        C19600u c19600u = c19572a.f62867a;
        c19600u.m26046i().toString();
        if (c19575d2 != null && (c19572a2 = c19575d2.f62882a) != null) {
            for (Map.Entry entry2 : new TreeMap((Map) c19572a2.f62869c.m26025g()).entrySet()) {
                Object key = entry2.getKey();
                Object value = entry2.getValue();
                Objects.toString(key);
                Objects.toString(value);
            }
        }
        c19600u.m26046i().toString();
        for (Map.Entry entry3 : new TreeMap((Map) c19599t.m26025g()).entrySet()) {
            Object key2 = entry3.getKey();
            Object value2 = entry3.getValue();
            Objects.toString(key2);
            Objects.toString(value2);
        }
        return response;
    }
}
