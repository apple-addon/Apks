package p721jk;

import java.io.Closeable;
import kotlin.jvm.internal.C19981l;
import p783nk.C20911c;

/* JADX INFO: renamed from: jk.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19575D implements Closeable {

    /* JADX INFO: renamed from: H */
    public C19583d f62881H;

    /* JADX INFO: renamed from: a */
    public final C19572A f62882a;

    /* JADX INFO: renamed from: b */
    public final EnumC19605z f62883b;

    /* JADX INFO: renamed from: c */
    public final String f62884c;

    /* JADX INFO: renamed from: d */
    public final int f62885d;

    /* JADX INFO: renamed from: e */
    public final C19598s f62886e;

    /* JADX INFO: renamed from: f */
    public final C19599t f62887f;

    /* JADX INFO: renamed from: g */
    public final AbstractC19577F f62888g;

    /* JADX INFO: renamed from: h */
    public final C19575D f62889h;

    /* JADX INFO: renamed from: j */
    public final C19575D f62890j;

    /* JADX INFO: renamed from: k */
    public final C19575D f62891k;

    /* JADX INFO: renamed from: l */
    public final long f62892l;

    /* JADX INFO: renamed from: x */
    public final long f62893x;

    /* JADX INFO: renamed from: y */
    public final C20911c f62894y;

    /* JADX INFO: renamed from: jk.D$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public C19572A f62895a;

        /* JADX INFO: renamed from: b */
        public EnumC19605z f62896b;

        /* JADX INFO: renamed from: d */
        public String f62898d;

        /* JADX INFO: renamed from: e */
        public C19598s f62899e;

        /* JADX INFO: renamed from: g */
        public AbstractC19577F f62901g;

        /* JADX INFO: renamed from: h */
        public C19575D f62902h;

        /* JADX INFO: renamed from: i */
        public C19575D f62903i;

        /* JADX INFO: renamed from: j */
        public C19575D f62904j;

        /* JADX INFO: renamed from: k */
        public long f62905k;

        /* JADX INFO: renamed from: l */
        public long f62906l;

        /* JADX INFO: renamed from: m */
        public C20911c f62907m;

        /* JADX INFO: renamed from: c */
        public int f62897c = -1;

        /* JADX INFO: renamed from: f */
        public C19599t.a f62900f = new C19599t.a();

        /* JADX INFO: renamed from: b */
        public static void m25977b(String str, C19575D c19575d) {
            if (c19575d != null) {
                if (c19575d.f62888g != null) {
                    throw new IllegalArgumentException(str.concat(".body != null").toString());
                }
                if (c19575d.f62889h != null) {
                    throw new IllegalArgumentException(str.concat(".networkResponse != null").toString());
                }
                if (c19575d.f62890j != null) {
                    throw new IllegalArgumentException(str.concat(".cacheResponse != null").toString());
                }
                if (c19575d.f62891k != null) {
                    throw new IllegalArgumentException(str.concat(".priorResponse != null").toString());
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public final C19575D m25978a() {
            int i10 = this.f62897c;
            if (i10 < 0) {
                throw new IllegalStateException(("code < 0: " + this.f62897c).toString());
            }
            C19572A c19572a = this.f62895a;
            if (c19572a == null) {
                throw new IllegalStateException("request == null");
            }
            EnumC19605z enumC19605z = this.f62896b;
            if (enumC19605z == null) {
                throw new IllegalStateException("protocol == null");
            }
            String str = this.f62898d;
            if (str != null) {
                return new C19575D(c19572a, enumC19605z, str, i10, this.f62899e, this.f62900f.m26032e(), this.f62901g, this.f62902h, this.f62903i, this.f62904j, this.f62905k, this.f62906l, this.f62907m);
            }
            throw new IllegalStateException("message == null");
        }

        /* JADX INFO: renamed from: c */
        public final void m25979c(C19599t headers) {
            C19981l.m26525g(headers, "headers");
            this.f62900f = headers.m26024f();
        }
    }

    public C19575D(C19572A request, EnumC19605z protocol, String message, int i10, C19598s c19598s, C19599t c19599t, AbstractC19577F abstractC19577F, C19575D c19575d, C19575D c19575d2, C19575D c19575d3, long j10, long j11, C20911c c20911c) {
        C19981l.m26525g(request, "request");
        C19981l.m26525g(protocol, "protocol");
        C19981l.m26525g(message, "message");
        this.f62882a = request;
        this.f62883b = protocol;
        this.f62884c = message;
        this.f62885d = i10;
        this.f62886e = c19598s;
        this.f62887f = c19599t;
        this.f62888g = abstractC19577F;
        this.f62889h = c19575d;
        this.f62890j = c19575d2;
        this.f62891k = c19575d3;
        this.f62892l = j10;
        this.f62893x = j11;
        this.f62894y = c20911c;
    }

    /* JADX INFO: renamed from: b */
    public static String m25973b(String str, C19575D c19575d) {
        c19575d.getClass();
        String strM26022d = c19575d.f62887f.m26022d(str);
        if (strM26022d == null) {
            return null;
        }
        return strM26022d;
    }

    /* JADX INFO: renamed from: a */
    public final C19583d m25974a() {
        C19583d c19583d = this.f62881H;
        if (c19583d != null) {
            return c19583d;
        }
        C19583d c19583d2 = C19583d.f62951n;
        C19583d c19583dM25994a = C19583d.b.m25994a(this.f62887f);
        this.f62881H = c19583dM25994a;
        return c19583dM25994a;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m25975c() {
        int i10 = this.f62885d;
        return 200 <= i10 && i10 < 300;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        AbstractC19577F abstractC19577F = this.f62888g;
        if (abstractC19577F == null) {
            throw new IllegalStateException("response is not eligible for a body and must not be closed");
        }
        abstractC19577F.close();
    }

    /* JADX INFO: renamed from: h */
    public final a m25976h() {
        a aVar = new a();
        aVar.f62895a = this.f62882a;
        aVar.f62896b = this.f62883b;
        aVar.f62897c = this.f62885d;
        aVar.f62898d = this.f62884c;
        aVar.f62899e = this.f62886e;
        aVar.f62900f = this.f62887f.m26024f();
        aVar.f62901g = this.f62888g;
        aVar.f62902h = this.f62889h;
        aVar.f62903i = this.f62890j;
        aVar.f62904j = this.f62891k;
        aVar.f62905k = this.f62892l;
        aVar.f62906l = this.f62893x;
        aVar.f62907m = this.f62894y;
        return aVar;
    }

    public final String toString() {
        return "Response{protocol=" + this.f62883b + ", code=" + this.f62885d + ", message=" + this.f62884c + ", url=" + this.f62882a.f62867a + '}';
    }
}
