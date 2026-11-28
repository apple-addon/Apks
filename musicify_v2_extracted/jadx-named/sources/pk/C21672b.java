package pk;

import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.C19981l;
import p047C3.C0496J;
import p149Gj.C1708A;
import p149Gj.C1710a;
import p149Gj.C1732w;
import p721jk.C19572A;
import p721jk.C19575D;
import p721jk.C19599t;
import p721jk.C19600u;
import p721jk.C19604y;
import p721jk.EnumC19605z;
import p739kk.C19958b;
import p783nk.C20915g;
import p805ok.C21258e;
import p805ok.C21262i;
import p805ok.InterfaceC21257d;
import p939wk.C24727B;
import p939wk.C24728C;
import p939wk.C24735J;
import p939wk.C24742f;
import p939wk.C24751o;
import p939wk.InterfaceC24732G;
import p939wk.InterfaceC24734I;

/* JADX INFO: renamed from: pk.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C21672b implements InterfaceC21257d {

    /* JADX INFO: renamed from: a */
    public final C19604y f70320a;

    /* JADX INFO: renamed from: b */
    public final C20915g f70321b;

    /* JADX INFO: renamed from: c */
    public final C24728C f70322c;

    /* JADX INFO: renamed from: d */
    public final C24727B f70323d;

    /* JADX INFO: renamed from: e */
    public int f70324e;

    /* JADX INFO: renamed from: f */
    public final C21671a f70325f;

    /* JADX INFO: renamed from: g */
    public C19599t f70326g;

    /* JADX INFO: renamed from: pk.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public abstract class a implements InterfaceC24734I {

        /* JADX INFO: renamed from: a */
        public final C24751o f70327a;

        /* JADX INFO: renamed from: b */
        public boolean f70328b;

        public a() {
            this.f70327a = new C24751o(C21672b.this.f70322c.f84220a.mo26910q());
        }

        /* JADX INFO: renamed from: a */
        public final void m28325a() {
            C21672b c21672b = C21672b.this;
            int i10 = c21672b.f70324e;
            if (i10 == 6) {
                return;
            }
            if (i10 == 5) {
                C21672b.m28322i(c21672b, this.f70327a);
                c21672b.f70324e = 6;
            } else {
                throw new IllegalStateException("state: " + c21672b.f70324e);
            }
        }

        @Override // p939wk.InterfaceC24734I
        /* JADX INFO: renamed from: m0 */
        public long mo395m0(C24742f sink, long j10) throws IOException {
            C21672b c21672b = C21672b.this;
            C19981l.m26525g(sink, "sink");
            try {
                return c21672b.f70322c.mo395m0(sink, j10);
            } catch (IOException e10) {
                c21672b.f70321b.m27495k();
                m28325a();
                throw e10;
            }
        }

        @Override // p939wk.InterfaceC24734I
        /* JADX INFO: renamed from: q */
        public final C24735J mo26910q() {
            return this.f70327a;
        }
    }

    /* JADX INFO: renamed from: pk.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class b implements InterfaceC24732G {

        /* JADX INFO: renamed from: a */
        public final C24751o f70330a;

        /* JADX INFO: renamed from: b */
        public boolean f70331b;

        public b() {
            this.f70330a = new C24751o(C21672b.this.f70323d.f84217a.mo28326q());
        }

        @Override // p939wk.InterfaceC24732G
        /* JADX INFO: renamed from: a0 */
        public final void mo10959a0(C24742f source, long j10) throws IOException {
            C19981l.m26525g(source, "source");
            if (this.f70331b) {
                throw new IllegalStateException("closed");
            }
            if (j10 == 0) {
                return;
            }
            C21672b c21672b = C21672b.this;
            C24727B c24727b = c21672b.f70323d;
            if (c24727b.f84219c) {
                throw new IllegalStateException("closed");
            }
            c24727b.f84218b.m30782A0(j10);
            c24727b.m30724a();
            C24727B c24727b2 = c21672b.f70323d;
            c24727b2.mo30720P("\r\n");
            c24727b2.mo10959a0(source, j10);
            c24727b2.mo30720P("\r\n");
        }

        @Override // p939wk.InterfaceC24732G, java.io.Closeable, java.lang.AutoCloseable
        public final synchronized void close() {
            if (this.f70331b) {
                return;
            }
            this.f70331b = true;
            C21672b.this.f70323d.mo30720P("0\r\n\r\n");
            C21672b.m28322i(C21672b.this, this.f70330a);
            C21672b.this.f70324e = 3;
        }

        @Override // p939wk.InterfaceC24732G, java.io.Flushable
        public final synchronized void flush() {
            if (this.f70331b) {
                return;
            }
            C21672b.this.f70323d.flush();
        }

        @Override // p939wk.InterfaceC24732G
        /* JADX INFO: renamed from: q */
        public final C24735J mo28326q() {
            return this.f70330a;
        }
    }

    /* JADX INFO: renamed from: pk.b$c */
    /* JADX INFO: compiled from: MusicApp */
    public final class c extends a {

        /* JADX INFO: renamed from: d */
        public final C19600u f70333d;

        /* JADX INFO: renamed from: e */
        public long f70334e;

        /* JADX INFO: renamed from: f */
        public boolean f70335f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ C21672b f70336g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C21672b c21672b, C19600u url) {
            super();
            C19981l.m26525g(url, "url");
            this.f70336g = c21672b;
            this.f70333d = url;
            this.f70334e = -1L;
            this.f70335f = true;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.f70328b) {
                return;
            }
            if (this.f70335f) {
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                if (!C19958b.m26466h(this)) {
                    this.f70336g.f70321b.m27495k();
                    m28325a();
                }
            }
            this.f70328b = true;
        }

        /* JADX WARN: Code restructure failed: missing block: B:52:0x0108, code lost:
        
            if (r18.f70335f == false) goto L53;
         */
        @Override // pk.C21672b.a, p939wk.InterfaceC24734I
        /* JADX INFO: renamed from: m0 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final long mo395m0(C24742f sink, long j10) throws IOException {
            C24742f c24742f;
            long j11;
            C19981l.m26525g(sink, "sink");
            long j12 = 0;
            if (j10 < 0) {
                throw new IllegalArgumentException(C0496J.m865b(j10, "byteCount < 0: ").toString());
            }
            if (this.f70328b) {
                throw new IllegalStateException("closed");
            }
            if (this.f70335f) {
                long j13 = this.f70334e;
                C21672b c21672b = this.f70336g;
                if (j13 == 0 || j13 == -1) {
                    if (j13 != -1) {
                        c21672b.f70322c.m30743o(Long.MAX_VALUE);
                    }
                    try {
                        C24728C c24728c = c21672b.f70322c;
                        c24728c.m30744p(1L);
                        int i10 = 0;
                        while (true) {
                            int i11 = i10 + 1;
                            boolean zMo30746s = c24728c.mo30746s(i11);
                            c24742f = c24728c.f84221b;
                            if (!zMo30746s) {
                                j11 = j12;
                                break;
                            }
                            j11 = j12;
                            byte bM30797i = c24742f.m30797i(i10);
                            if ((bM30797i >= 48 && bM30797i <= 57) || ((bM30797i >= 97 && bM30797i <= 102) || (bM30797i >= 65 && bM30797i <= 70))) {
                                i10 = i11;
                                j12 = j11;
                            }
                            if (i10 != 0) {
                                break;
                            }
                            C1710a.m2894h(16);
                            String string = Integer.toString(bM30797i, 16);
                            C19981l.m26524f(string, "toString(...)");
                            throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(string));
                        }
                        this.f70334e = c24742f.m30806r();
                        String string2 = C1708A.m2880k0(c21672b.f70322c.m30743o(Long.MAX_VALUE)).toString();
                        if (this.f70334e < j11 || (string2.length() > 0 && !C1732w.m2973E(string2, ";", false))) {
                            throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.f70334e + string2 + '\"');
                        }
                        if (this.f70334e == j11) {
                            this.f70335f = false;
                            C21671a c21671a = c21672b.f70325f;
                            c21671a.getClass();
                            C19599t.a aVar = new C19599t.a();
                            while (true) {
                                String strM30743o = c21671a.f70318a.m30743o(c21671a.f70319b);
                                c21671a.f70319b -= (long) strM30743o.length();
                                if (strM30743o.length() == 0) {
                                    break;
                                }
                                aVar.m26029b(strM30743o);
                            }
                            c21672b.f70326g = aVar.m26032e();
                            C19604y c19604y = c21672b.f70320a;
                            C19981l.m26522d(c19604y);
                            C19599t c19599t = c21672b.f70326g;
                            C19981l.m26522d(c19599t);
                            C21258e.m28035b(c19604y.f63112k, this.f70333d, c19599t);
                            m28325a();
                        }
                    } catch (NumberFormatException e10) {
                        throw new ProtocolException(e10.getMessage());
                    }
                }
                long jMo395m0 = super.mo395m0(sink, Math.min(j10, this.f70334e));
                if (jMo395m0 != -1) {
                    this.f70334e -= jMo395m0;
                    return jMo395m0;
                }
                c21672b.f70321b.m27495k();
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                m28325a();
                throw protocolException;
            }
            return -1L;
        }
    }

    /* JADX INFO: renamed from: pk.b$d */
    /* JADX INFO: compiled from: MusicApp */
    public final class d extends a {

        /* JADX INFO: renamed from: d */
        public long f70337d;

        public d(long j10) {
            super();
            this.f70337d = j10;
            if (j10 == 0) {
                m28325a();
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.f70328b) {
                return;
            }
            if (this.f70337d != 0) {
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                if (!C19958b.m26466h(this)) {
                    C21672b.this.f70321b.m27495k();
                    m28325a();
                }
            }
            this.f70328b = true;
        }

        @Override // pk.C21672b.a, p939wk.InterfaceC24734I
        /* JADX INFO: renamed from: m0 */
        public final long mo395m0(C24742f sink, long j10) throws IOException {
            C19981l.m26525g(sink, "sink");
            if (j10 < 0) {
                throw new IllegalArgumentException(C0496J.m865b(j10, "byteCount < 0: ").toString());
            }
            if (this.f70328b) {
                throw new IllegalStateException("closed");
            }
            long j11 = this.f70337d;
            if (j11 == 0) {
                return -1L;
            }
            long jMo395m0 = super.mo395m0(sink, Math.min(j11, j10));
            if (jMo395m0 == -1) {
                C21672b.this.f70321b.m27495k();
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                m28325a();
                throw protocolException;
            }
            long j12 = this.f70337d - jMo395m0;
            this.f70337d = j12;
            if (j12 == 0) {
                m28325a();
            }
            return jMo395m0;
        }
    }

    /* JADX INFO: renamed from: pk.b$e */
    /* JADX INFO: compiled from: MusicApp */
    public final class e implements InterfaceC24732G {

        /* JADX INFO: renamed from: a */
        public final C24751o f70339a;

        /* JADX INFO: renamed from: b */
        public boolean f70340b;

        public e() {
            this.f70339a = new C24751o(C21672b.this.f70323d.f84217a.mo28326q());
        }

        @Override // p939wk.InterfaceC24732G
        /* JADX INFO: renamed from: a0 */
        public final void mo10959a0(C24742f source, long j10) throws IOException {
            C19981l.m26525g(source, "source");
            if (this.f70340b) {
                throw new IllegalStateException("closed");
            }
            C19958b.m26461c(source.f84259b, 0L, j10);
            C21672b.this.f70323d.mo10959a0(source, j10);
        }

        @Override // p939wk.InterfaceC24732G, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.f70340b) {
                return;
            }
            this.f70340b = true;
            C21672b c21672b = C21672b.this;
            C21672b.m28322i(c21672b, this.f70339a);
            c21672b.f70324e = 3;
        }

        @Override // p939wk.InterfaceC24732G, java.io.Flushable
        public final void flush() {
            if (this.f70340b) {
                return;
            }
            C21672b.this.f70323d.flush();
        }

        @Override // p939wk.InterfaceC24732G
        /* JADX INFO: renamed from: q */
        public final C24735J mo28326q() {
            return this.f70339a;
        }
    }

    /* JADX INFO: renamed from: pk.b$f */
    /* JADX INFO: compiled from: MusicApp */
    public final class f extends a {

        /* JADX INFO: renamed from: d */
        public boolean f70342d;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.f70328b) {
                return;
            }
            if (!this.f70342d) {
                m28325a();
            }
            this.f70328b = true;
        }

        @Override // pk.C21672b.a, p939wk.InterfaceC24734I
        /* JADX INFO: renamed from: m0 */
        public final long mo395m0(C24742f sink, long j10) throws IOException {
            C19981l.m26525g(sink, "sink");
            if (j10 < 0) {
                throw new IllegalArgumentException(C0496J.m865b(j10, "byteCount < 0: ").toString());
            }
            if (this.f70328b) {
                throw new IllegalStateException("closed");
            }
            if (this.f70342d) {
                return -1L;
            }
            long jMo395m0 = super.mo395m0(sink, j10);
            if (jMo395m0 != -1) {
                return jMo395m0;
            }
            this.f70342d = true;
            m28325a();
            return -1L;
        }
    }

    public C21672b(C19604y c19604y, C20915g connection, C24728C source, C24727B sink) {
        C19981l.m26525g(connection, "connection");
        C19981l.m26525g(source, "source");
        C19981l.m26525g(sink, "sink");
        this.f70320a = c19604y;
        this.f70321b = connection;
        this.f70322c = source;
        this.f70323d = sink;
        this.f70325f = new C21671a(source);
    }

    /* JADX INFO: renamed from: i */
    public static final void m28322i(C21672b c21672b, C24751o c24751o) {
        c21672b.getClass();
        C24735J c24735j = c24751o.f84282e;
        C24735J.a delegate = C24735J.f84237d;
        C19981l.m26525g(delegate, "delegate");
        c24751o.f84282e = delegate;
        c24735j.mo30771a();
        c24735j.mo30772b();
    }

    @Override // p805ok.InterfaceC21257d
    /* JADX INFO: renamed from: a */
    public final void mo28026a() {
        this.f70323d.flush();
    }

    @Override // p805ok.InterfaceC21257d
    /* JADX INFO: renamed from: b */
    public final C20915g mo28027b() {
        return this.f70321b;
    }

    @Override // p805ok.InterfaceC21257d
    /* JADX INFO: renamed from: c */
    public final InterfaceC24734I mo28028c(C19575D c19575d) {
        if (!C21258e.m28034a(c19575d)) {
            return m28323j(0L);
        }
        if ("chunked".equalsIgnoreCase(C19575D.m25973b("Transfer-Encoding", c19575d))) {
            C19600u c19600u = c19575d.f62882a.f62867a;
            if (this.f70324e == 4) {
                this.f70324e = 5;
                return new c(this, c19600u);
            }
            throw new IllegalStateException(("state: " + this.f70324e).toString());
        }
        long jM26469k = C19958b.m26469k(c19575d);
        if (jM26469k != -1) {
            return m28323j(jM26469k);
        }
        if (this.f70324e == 4) {
            this.f70324e = 5;
            this.f70321b.m27495k();
            return new f();
        }
        throw new IllegalStateException(("state: " + this.f70324e).toString());
    }

    @Override // p805ok.InterfaceC21257d
    public final void cancel() {
        Socket socket = this.f70321b.f67867c;
        if (socket != null) {
            C19958b.m26463e(socket);
        }
    }

    @Override // p805ok.InterfaceC21257d
    /* JADX INFO: renamed from: d */
    public final void mo28029d(C19572A request) {
        C19981l.m26525g(request, "request");
        Proxy.Type type = this.f70321b.f67866b.f62912b.type();
        C19981l.m26524f(type, "connection.route().proxy.type()");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(request.f62868b);
        sb2.append(' ');
        C19600u c19600u = request.f62867a;
        if (c19600u.f63056j || type != Proxy.Type.HTTP) {
            String strM26039b = c19600u.m26039b();
            String strM26041d = c19600u.m26041d();
            if (strM26041d != null) {
                strM26039b = strM26039b + '?' + strM26041d;
            }
            sb2.append(strM26039b);
        } else {
            sb2.append(c19600u);
        }
        sb2.append(" HTTP/1.1");
        String string = sb2.toString();
        C19981l.m26524f(string, "StringBuilder().apply(builderAction).toString()");
        m28324k(request.f62869c, string);
    }

    @Override // p805ok.InterfaceC21257d
    /* JADX INFO: renamed from: e */
    public final InterfaceC24732G mo28030e(C19572A request, long j10) {
        C19981l.m26525g(request, "request");
        if ("chunked".equalsIgnoreCase(request.f62869c.m26022d("Transfer-Encoding"))) {
            if (this.f70324e == 1) {
                this.f70324e = 2;
                return new b();
            }
            throw new IllegalStateException(("state: " + this.f70324e).toString());
        }
        if (j10 == -1) {
            throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
        }
        if (this.f70324e == 1) {
            this.f70324e = 2;
            return new e();
        }
        throw new IllegalStateException(("state: " + this.f70324e).toString());
    }

    @Override // p805ok.InterfaceC21257d
    /* JADX INFO: renamed from: f */
    public final C19575D.a mo28031f(boolean z10) {
        C21671a c21671a = this.f70325f;
        int i10 = this.f70324e;
        if (i10 != 1 && i10 != 2 && i10 != 3) {
            throw new IllegalStateException(("state: " + this.f70324e).toString());
        }
        try {
            String strM30743o = c21671a.f70318a.m30743o(c21671a.f70319b);
            c21671a.f70319b -= (long) strM30743o.length();
            C21262i c21262iM28040a = C21262i.a.m28040a(strM30743o);
            int i11 = c21262iM28040a.f69126b;
            C19575D.a aVar = new C19575D.a();
            EnumC19605z protocol = c21262iM28040a.f69125a;
            C19981l.m26525g(protocol, "protocol");
            aVar.f62896b = protocol;
            aVar.f62897c = i11;
            aVar.f62898d = c21262iM28040a.f69127c;
            C19599t.a aVar2 = new C19599t.a();
            while (true) {
                String strM30743o2 = c21671a.f70318a.m30743o(c21671a.f70319b);
                c21671a.f70319b -= (long) strM30743o2.length();
                if (strM30743o2.length() == 0) {
                    break;
                }
                aVar2.m26029b(strM30743o2);
            }
            aVar.m25979c(aVar2.m26032e());
            if (z10 && i11 == 100) {
                return null;
            }
            if (i11 == 100) {
                this.f70324e = 3;
                return aVar;
            }
            if (102 > i11 || i11 >= 200) {
                this.f70324e = 4;
                return aVar;
            }
            this.f70324e = 3;
            return aVar;
        } catch (EOFException e10) {
            throw new IOException("unexpected end of stream on ".concat(this.f70321b.f67866b.f62911a.f62922i.m26045h()), e10);
        }
    }

    @Override // p805ok.InterfaceC21257d
    /* JADX INFO: renamed from: g */
    public final void mo28032g() {
        this.f70323d.flush();
    }

    @Override // p805ok.InterfaceC21257d
    /* JADX INFO: renamed from: h */
    public final long mo28033h(C19575D c19575d) {
        if (!C21258e.m28034a(c19575d)) {
            return 0L;
        }
        if ("chunked".equalsIgnoreCase(C19575D.m25973b("Transfer-Encoding", c19575d))) {
            return -1L;
        }
        return C19958b.m26469k(c19575d);
    }

    /* JADX INFO: renamed from: j */
    public final d m28323j(long j10) {
        if (this.f70324e == 4) {
            this.f70324e = 5;
            return new d(j10);
        }
        throw new IllegalStateException(("state: " + this.f70324e).toString());
    }

    /* JADX INFO: renamed from: k */
    public final void m28324k(C19599t c19599t, String requestLine) {
        C19981l.m26525g(requestLine, "requestLine");
        if (this.f70324e != 0) {
            throw new IllegalStateException(("state: " + this.f70324e).toString());
        }
        C24727B c24727b = this.f70323d;
        c24727b.mo30720P(requestLine);
        c24727b.mo30720P("\r\n");
        int size = c19599t.size();
        for (int i10 = 0; i10 < size; i10++) {
            c24727b.mo30720P(c19599t.m26023e(i10));
            c24727b.mo30720P(": ");
            c24727b.mo30720P(c19599t.m26026q(i10));
            c24727b.mo30720P("\r\n");
        }
        c24727b.mo30720P("\r\n");
        this.f70324e = 1;
    }
}
