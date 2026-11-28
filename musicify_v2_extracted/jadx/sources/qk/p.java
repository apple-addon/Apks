package qk;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import jk.A;
import jk.D;
import jk.y;
import jk.z;
import kotlin.Unit;
import wk.C6719i;
import wk.G;
import wk.I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p implements ok.d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final List<String> f74591g = kk.b.l("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final List<String> f74592h = kk.b.l("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final nk.g f74593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ok.f f74594b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f74595c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile r f74596d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final z f74597e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile boolean f74598f;

    public p(y client, nk.g connection, ok.f fVar, f http2Connection) {
        kotlin.jvm.internal.l.g(client, "client");
        kotlin.jvm.internal.l.g(connection, "connection");
        kotlin.jvm.internal.l.g(http2Connection, "http2Connection");
        this.f74593a = connection;
        this.f74594b = fVar;
        this.f74595c = http2Connection;
        z zVar = z.H2_PRIOR_KNOWLEDGE;
        this.f74597e = client.f61498V.contains(zVar) ? zVar : z.HTTP_2;
    }

    @Override // ok.d
    public final void a() throws IOException {
        r rVar = this.f74596d;
        kotlin.jvm.internal.l.d(rVar);
        rVar.f().close();
    }

    @Override // ok.d
    public final nk.g b() {
        return this.f74593a;
    }

    @Override // ok.d
    public final I c(D d10) {
        r rVar = this.f74596d;
        kotlin.jvm.internal.l.d(rVar);
        return rVar.f74617i;
    }

    @Override // ok.d
    public final void cancel() {
        this.f74598f = true;
        r rVar = this.f74596d;
        if (rVar != null) {
            rVar.e(b.CANCEL);
        }
    }

    @Override // ok.d
    public final void d(A request) throws IOException {
        int i10;
        r rVar;
        boolean z10 = true;
        kotlin.jvm.internal.l.g(request, "request");
        if (this.f74596d != null) {
            return;
        }
        boolean z11 = request.f61281d != null;
        jk.t tVar = request.f61280c;
        ArrayList arrayList = new ArrayList(tVar.size() + 4);
        arrayList.add(new c(c.f74499f, request.f61279b));
        C6719i c6719i = c.f74500g;
        jk.u url = request.f61278a;
        kotlin.jvm.internal.l.g(url, "url");
        String strB = url.b();
        String strD = url.d();
        if (strD != null) {
            strB = strB + '?' + strD;
        }
        arrayList.add(new c(c6719i, strB));
        String strD2 = request.f61280c.d("Host");
        if (strD2 != null) {
            arrayList.add(new c(c.f74502i, strD2));
        }
        arrayList.add(new c(c.f74501h, url.f61452a));
        int size = tVar.size();
        for (int i11 = 0; i11 < size; i11++) {
            String strE = tVar.e(i11);
            Locale US = Locale.US;
            kotlin.jvm.internal.l.f(US, "US");
            String lowerCase = strE.toLowerCase(US);
            kotlin.jvm.internal.l.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            if (!f74591g.contains(lowerCase) || (lowerCase.equals("te") && kotlin.jvm.internal.l.c(tVar.q(i11), "trailers"))) {
                arrayList.add(new c(lowerCase, tVar.q(i11)));
            }
        }
        f fVar = this.f74595c;
        fVar.getClass();
        boolean z12 = !z11;
        synchronized (fVar.f74538Y) {
            synchronized (fVar) {
                try {
                    if (fVar.f74545e > 1073741823) {
                        fVar.i(b.REFUSED_STREAM);
                    }
                    if (fVar.f74546f) {
                        throw new a();
                    }
                    i10 = fVar.f74545e;
                    fVar.f74545e = i10 + 2;
                    rVar = new r(i10, fVar, z12, false, null);
                    if (z11 && fVar.f74535V < fVar.f74536W && rVar.f74613e < rVar.f74614f) {
                        z10 = false;
                    }
                    if (rVar.h()) {
                        fVar.f74542b.put(Integer.valueOf(i10), rVar);
                    }
                    Unit unit = Unit.f62964a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            fVar.f74538Y.i(z12, i10, arrayList);
        }
        if (z10) {
            fVar.f74538Y.flush();
        }
        this.f74596d = rVar;
        if (this.f74598f) {
            r rVar2 = this.f74596d;
            kotlin.jvm.internal.l.d(rVar2);
            rVar2.e(b.CANCEL);
            throw new IOException("Canceled");
        }
        r rVar3 = this.f74596d;
        kotlin.jvm.internal.l.d(rVar3);
        r.c cVar = rVar3.f74619k;
        long j10 = this.f74594b.f67440g;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        cVar.g(j10);
        r rVar4 = this.f74596d;
        kotlin.jvm.internal.l.d(rVar4);
        rVar4.l.g(this.f74594b.f67441h);
    }

    @Override // ok.d
    public final G e(A request, long j10) {
        kotlin.jvm.internal.l.g(request, "request");
        r rVar = this.f74596d;
        kotlin.jvm.internal.l.d(rVar);
        return rVar.f();
    }

    @Override // ok.d
    public final D.a f(boolean z10) throws IOException {
        jk.t tVar;
        r rVar = this.f74596d;
        if (rVar == null) {
            throw new IOException("stream wasn't created");
        }
        synchronized (rVar) {
            rVar.f74619k.h();
            while (rVar.f74615g.isEmpty() && rVar.f74620m == null) {
                try {
                    rVar.k();
                } catch (Throwable th2) {
                    rVar.f74619k.k();
                    throw th2;
                }
            }
            rVar.f74619k.k();
            if (rVar.f74615g.isEmpty()) {
                IOException iOException = rVar.f74621n;
                if (iOException != null) {
                    throw iOException;
                }
                b bVar = rVar.f74620m;
                kotlin.jvm.internal.l.d(bVar);
                throw new w(bVar);
            }
            jk.t tVarRemoveFirst = rVar.f74615g.removeFirst();
            kotlin.jvm.internal.l.f(tVarRemoveFirst, "headersQueue.removeFirst()");
            tVar = tVarRemoveFirst;
        }
        z protocol = this.f74597e;
        kotlin.jvm.internal.l.g(protocol, "protocol");
        jk.t.a aVar = new jk.t.a();
        int size = tVar.size();
        ok.i iVarA = null;
        for (int i10 = 0; i10 < size; i10++) {
            String strE = tVar.e(i10);
            String strQ = tVar.q(i10);
            if (kotlin.jvm.internal.l.c(strE, ":status")) {
                iVarA = ok.i.a.a("HTTP/1.1 " + strQ);
            } else if (!f74592h.contains(strE)) {
                aVar.c(strE, strQ);
            }
        }
        if (iVarA == null) {
            throw new ProtocolException("Expected ':status' header not present");
        }
        D.a aVar2 = new D.a();
        aVar2.f61306b = protocol;
        aVar2.f61307c = iVarA.f67448b;
        aVar2.f61308d = iVarA.f67449c;
        aVar2.c(aVar.e());
        if (z10 && aVar2.f61307c == 100) {
            return null;
        }
        return aVar2;
    }

    @Override // ok.d
    public final void g() throws IOException {
        this.f74595c.flush();
    }

    @Override // ok.d
    public final long h(D d10) {
        if (ok.e.a(d10)) {
            return kk.b.k(d10);
        }
        return 0L;
    }
}
