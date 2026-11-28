package jk;

import java.io.Closeable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class D implements Closeable {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public C5165d f61292H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A f61293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z f61294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f61295c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f61296d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final s f61297e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final t f61298f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final F f61299g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final D f61300h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final D f61301j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final D f61302k;
    public final long l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final long f61303x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final nk.c f61304y;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public A f61305a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public z f61306b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f61308d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public s f61309e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public F f61311g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public D f61312h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public D f61313i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public D f61314j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public long f61315k;
        public long l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public nk.c f61316m;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f61307c = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public t.a f61310f = new t.a();

        public static void b(String str, D d10) {
            if (d10 != null) {
                if (d10.f61299g != null) {
                    throw new IllegalArgumentException(str.concat(".body != null").toString());
                }
                if (d10.f61300h != null) {
                    throw new IllegalArgumentException(str.concat(".networkResponse != null").toString());
                }
                if (d10.f61301j != null) {
                    throw new IllegalArgumentException(str.concat(".cacheResponse != null").toString());
                }
                if (d10.f61302k != null) {
                    throw new IllegalArgumentException(str.concat(".priorResponse != null").toString());
                }
            }
        }

        public final D a() {
            int i10 = this.f61307c;
            if (i10 < 0) {
                throw new IllegalStateException(("code < 0: " + this.f61307c).toString());
            }
            A a10 = this.f61305a;
            if (a10 == null) {
                throw new IllegalStateException("request == null");
            }
            z zVar = this.f61306b;
            if (zVar == null) {
                throw new IllegalStateException("protocol == null");
            }
            String str = this.f61308d;
            if (str != null) {
                return new D(a10, zVar, str, i10, this.f61309e, this.f61310f.e(), this.f61311g, this.f61312h, this.f61313i, this.f61314j, this.f61315k, this.l, this.f61316m);
            }
            throw new IllegalStateException("message == null");
        }

        public final void c(t headers) {
            kotlin.jvm.internal.l.g(headers, "headers");
            this.f61310f = headers.f();
        }
    }

    public D(A request, z protocol, String message, int i10, s sVar, t tVar, F f10, D d10, D d11, D d12, long j10, long j11, nk.c cVar) {
        kotlin.jvm.internal.l.g(request, "request");
        kotlin.jvm.internal.l.g(protocol, "protocol");
        kotlin.jvm.internal.l.g(message, "message");
        this.f61293a = request;
        this.f61294b = protocol;
        this.f61295c = message;
        this.f61296d = i10;
        this.f61297e = sVar;
        this.f61298f = tVar;
        this.f61299g = f10;
        this.f61300h = d10;
        this.f61301j = d11;
        this.f61302k = d12;
        this.l = j10;
        this.f61303x = j11;
        this.f61304y = cVar;
    }

    public static String b(String str, D d10) {
        d10.getClass();
        String strD = d10.f61298f.d(str);
        if (strD == null) {
            return null;
        }
        return strD;
    }

    public final C5165d a() {
        C5165d c5165d = this.f61292H;
        if (c5165d != null) {
            return c5165d;
        }
        C5165d c5165d2 = C5165d.f61359n;
        C5165d c5165dA = C5165d.b.a(this.f61298f);
        this.f61292H = c5165dA;
        return c5165dA;
    }

    public final boolean c() {
        int i10 = this.f61296d;
        return 200 <= i10 && i10 < 300;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        F f10 = this.f61299g;
        if (f10 == null) {
            throw new IllegalStateException("response is not eligible for a body and must not be closed");
        }
        f10.close();
    }

    public final a h() {
        a aVar = new a();
        aVar.f61305a = this.f61293a;
        aVar.f61306b = this.f61294b;
        aVar.f61307c = this.f61296d;
        aVar.f61308d = this.f61295c;
        aVar.f61309e = this.f61297e;
        aVar.f61310f = this.f61298f.f();
        aVar.f61311g = this.f61299g;
        aVar.f61312h = this.f61300h;
        aVar.f61313i = this.f61301j;
        aVar.f61314j = this.f61302k;
        aVar.f61315k = this.l;
        aVar.l = this.f61303x;
        aVar.f61316m = this.f61304y;
        return aVar;
    }

    public final String toString() {
        return "Response{protocol=" + this.f61294b + ", code=" + this.f61296d + ", message=" + this.f61295c + ", url=" + this.f61293a.f61278a + '}';
    }
}
