package p839qk;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p721jk.C19572A;
import p721jk.C19575D;
import p721jk.C19599t;
import p721jk.C19600u;
import p721jk.C19604y;
import p721jk.EnumC19605z;
import p739kk.C19958b;
import p783nk.C20915g;
import p805ok.C21258e;
import p805ok.C21259f;
import p805ok.C21262i;
import p805ok.InterfaceC21257d;
import p939wk.C24745i;
import p939wk.InterfaceC24732G;
import p939wk.InterfaceC24734I;

/* JADX INFO: renamed from: qk.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C22886p implements InterfaceC21257d {

    /* JADX INFO: renamed from: g */
    public static final List<String> f76308g = C19958b.m26470l("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");

    /* JADX INFO: renamed from: h */
    public static final List<String> f76309h = C19958b.m26470l("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");

    /* JADX INFO: renamed from: a */
    public final C20915g f76310a;

    /* JADX INFO: renamed from: b */
    public final C21259f f76311b;

    /* JADX INFO: renamed from: c */
    public final C22876f f76312c;

    /* JADX INFO: renamed from: d */
    public volatile C22888r f76313d;

    /* JADX INFO: renamed from: e */
    public final EnumC19605z f76314e;

    /* JADX INFO: renamed from: f */
    public volatile boolean f76315f;

    public C22886p(C19604y client, C20915g connection, C21259f c21259f, C22876f http2Connection) {
        C19981l.m26525g(client, "client");
        C19981l.m26525g(connection, "connection");
        C19981l.m26525g(http2Connection, "http2Connection");
        this.f76310a = connection;
        this.f76311b = c21259f;
        this.f76312c = http2Connection;
        EnumC19605z enumC19605z = EnumC19605z.H2_PRIOR_KNOWLEDGE;
        this.f76314e = client.f63093V.contains(enumC19605z) ? enumC19605z : EnumC19605z.HTTP_2;
    }

    @Override // p805ok.InterfaceC21257d
    /* JADX INFO: renamed from: a */
    public final void mo28026a() throws IOException {
        C22888r c22888r = this.f76313d;
        C19981l.m26522d(c22888r);
        c22888r.m29204f().close();
    }

    @Override // p805ok.InterfaceC21257d
    /* JADX INFO: renamed from: b */
    public final C20915g mo28027b() {
        return this.f76310a;
    }

    @Override // p805ok.InterfaceC21257d
    /* JADX INFO: renamed from: c */
    public final InterfaceC24734I mo28028c(C19575D c19575d) {
        C22888r c22888r = this.f76313d;
        C19981l.m26522d(c22888r);
        return c22888r.f76334i;
    }

    @Override // p805ok.InterfaceC21257d
    public final void cancel() {
        this.f76315f = true;
        C22888r c22888r = this.f76313d;
        if (c22888r != null) {
            c22888r.m29203e(EnumC22872b.CANCEL);
        }
    }

    @Override // p805ok.InterfaceC21257d
    /* JADX INFO: renamed from: d */
    public final void mo28029d(C19572A request) throws IOException {
        int i10;
        C22888r c22888r;
        boolean z10 = true;
        C19981l.m26525g(request, "request");
        if (this.f76313d != null) {
            return;
        }
        boolean z11 = request.f62870d != null;
        C19599t c19599t = request.f62869c;
        ArrayList arrayList = new ArrayList(c19599t.size() + 4);
        arrayList.add(new C22873c(C22873c.f76215f, request.f62868b));
        C24745i c24745i = C22873c.f76216g;
        C19600u url = request.f62867a;
        C19981l.m26525g(url, "url");
        String strM26039b = url.m26039b();
        String strM26041d = url.m26041d();
        if (strM26041d != null) {
            strM26039b = strM26039b + '?' + strM26041d;
        }
        arrayList.add(new C22873c(c24745i, strM26039b));
        String strM26022d = request.f62869c.m26022d("Host");
        if (strM26022d != null) {
            arrayList.add(new C22873c(C22873c.f76218i, strM26022d));
        }
        arrayList.add(new C22873c(C22873c.f76217h, url.f63047a));
        int size = c19599t.size();
        for (int i11 = 0; i11 < size; i11++) {
            String strM26023e = c19599t.m26023e(i11);
            Locale US = Locale.US;
            C19981l.m26524f(US, "US");
            String lowerCase = strM26023e.toLowerCase(US);
            C19981l.m26524f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            if (!f76308g.contains(lowerCase) || (lowerCase.equals("te") && C19981l.m26521c(c19599t.m26026q(i11), "trailers"))) {
                arrayList.add(new C22873c(lowerCase, c19599t.m26026q(i11)));
            }
        }
        C22876f c22876f = this.f76312c;
        c22876f.getClass();
        boolean z12 = !z11;
        synchronized (c22876f.f76254Y) {
            synchronized (c22876f) {
                try {
                    if (c22876f.f76261e > 1073741823) {
                        c22876f.m29187i(EnumC22872b.REFUSED_STREAM);
                    }
                    if (c22876f.f76262f) {
                        throw new C22871a();
                    }
                    i10 = c22876f.f76261e;
                    c22876f.f76261e = i10 + 2;
                    c22888r = new C22888r(i10, c22876f, z12, false, null);
                    if (z11 && c22876f.f76251V < c22876f.f76252W && c22888r.f76330e < c22888r.f76331f) {
                        z10 = false;
                    }
                    if (c22888r.m29206h()) {
                        c22876f.f76258b.put(Integer.valueOf(i10), c22888r);
                    }
                    Unit unit = Unit.f64582a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            c22876f.f76254Y.m29216i(z12, i10, arrayList);
        }
        if (z10) {
            c22876f.f76254Y.flush();
        }
        this.f76313d = c22888r;
        if (this.f76315f) {
            C22888r c22888r2 = this.f76313d;
            C19981l.m26522d(c22888r2);
            c22888r2.m29203e(EnumC22872b.CANCEL);
            throw new IOException("Canceled");
        }
        C22888r c22888r3 = this.f76313d;
        C19981l.m26522d(c22888r3);
        C22888r.c cVar = c22888r3.f76336k;
        long j10 = this.f76311b.f69118g;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        cVar.mo30777g(j10);
        C22888r c22888r4 = this.f76313d;
        C19981l.m26522d(c22888r4);
        c22888r4.f76337l.mo30777g(this.f76311b.f69119h);
    }

    @Override // p805ok.InterfaceC21257d
    /* JADX INFO: renamed from: e */
    public final InterfaceC24732G mo28030e(C19572A request, long j10) {
        C19981l.m26525g(request, "request");
        C22888r c22888r = this.f76313d;
        C19981l.m26522d(c22888r);
        return c22888r.m29204f();
    }

    @Override // p805ok.InterfaceC21257d
    /* JADX INFO: renamed from: f */
    public final C19575D.a mo28031f(boolean z10) throws IOException {
        C19599t c19599t;
        C22888r c22888r = this.f76313d;
        if (c22888r == null) {
            throw new IOException("stream wasn't created");
        }
        synchronized (c22888r) {
            c22888r.f76336k.m30778h();
            while (c22888r.f76332g.isEmpty() && c22888r.f76338m == null) {
                try {
                    c22888r.m29209k();
                } catch (Throwable th2) {
                    c22888r.f76336k.m29211k();
                    throw th2;
                }
            }
            c22888r.f76336k.m29211k();
            if (c22888r.f76332g.isEmpty()) {
                IOException iOException = c22888r.f76339n;
                if (iOException != null) {
                    throw iOException;
                }
                EnumC22872b enumC22872b = c22888r.f76338m;
                C19981l.m26522d(enumC22872b);
                throw new C22893w(enumC22872b);
            }
            C19599t c19599tRemoveFirst = c22888r.f76332g.removeFirst();
            C19981l.m26524f(c19599tRemoveFirst, "headersQueue.removeFirst()");
            c19599t = c19599tRemoveFirst;
        }
        EnumC19605z protocol = this.f76314e;
        C19981l.m26525g(protocol, "protocol");
        C19599t.a aVar = new C19599t.a();
        int size = c19599t.size();
        C21262i c21262iM28040a = null;
        for (int i10 = 0; i10 < size; i10++) {
            String strM26023e = c19599t.m26023e(i10);
            String strM26026q = c19599t.m26026q(i10);
            if (C19981l.m26521c(strM26023e, ":status")) {
                c21262iM28040a = C21262i.a.m28040a("HTTP/1.1 " + strM26026q);
            } else if (!f76309h.contains(strM26023e)) {
                aVar.m26030c(strM26023e, strM26026q);
            }
        }
        if (c21262iM28040a == null) {
            throw new ProtocolException("Expected ':status' header not present");
        }
        C19575D.a aVar2 = new C19575D.a();
        aVar2.f62896b = protocol;
        aVar2.f62897c = c21262iM28040a.f69126b;
        aVar2.f62898d = c21262iM28040a.f69127c;
        aVar2.m25979c(aVar.m26032e());
        if (z10 && aVar2.f62897c == 100) {
            return null;
        }
        return aVar2;
    }

    @Override // p805ok.InterfaceC21257d
    /* JADX INFO: renamed from: g */
    public final void mo28032g() throws IOException {
        this.f76312c.flush();
    }

    @Override // p805ok.InterfaceC21257d
    /* JADX INFO: renamed from: h */
    public final long mo28033h(C19575D c19575d) {
        if (C21258e.m28034a(c19575d)) {
            return C19958b.m26469k(c19575d);
        }
        return 0L;
    }
}
