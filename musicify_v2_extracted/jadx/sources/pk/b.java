package pk;

import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.util.concurrent.TimeUnit;
import jk.A;
import jk.D;
import jk.t;
import jk.u;
import jk.y;
import jk.z;
import kotlin.jvm.internal.l;
import nk.g;
import ok.i;
import wk.B;
import wk.C;
import wk.C6716f;
import wk.G;
import wk.I;
import wk.J;
import wk.o;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements ok.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f68628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f68629b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C f68630c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final B f68631d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f68632e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final pk.a f68633f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public t f68634g;

    /* JADX INFO: compiled from: MusicApp */
    public abstract class a implements I {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final o f68635a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f68636b;

        public a() {
            this.f68635a = new o(b.this.f68630c.f82376a.q());
        }

        public final void a() {
            b bVar = b.this;
            int i10 = bVar.f68632e;
            if (i10 == 6) {
                return;
            }
            if (i10 == 5) {
                b.i(bVar, this.f68635a);
                bVar.f68632e = 6;
            } else {
                throw new IllegalStateException("state: " + bVar.f68632e);
            }
        }

        @Override // wk.I
        public long m0(C6716f sink, long j10) throws IOException {
            b bVar = b.this;
            l.g(sink, "sink");
            try {
                return bVar.f68630c.m0(sink, j10);
            } catch (IOException e10) {
                bVar.f68629b.k();
                a();
                throw e10;
            }
        }

        @Override // wk.I
        public final J q() {
            return this.f68635a;
        }
    }

    /* JADX INFO: renamed from: pk.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public final class C0806b implements G {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final o f68638a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f68639b;

        public C0806b() {
            this.f68638a = new o(b.this.f68631d.f82373a.q());
        }

        @Override // wk.G
        public final void a0(C6716f source, long j10) throws IOException {
            l.g(source, "source");
            if (this.f68639b) {
                throw new IllegalStateException("closed");
            }
            if (j10 == 0) {
                return;
            }
            b bVar = b.this;
            B b10 = bVar.f68631d;
            if (b10.f82375c) {
                throw new IllegalStateException("closed");
            }
            b10.f82374b.A0(j10);
            b10.a();
            B b11 = bVar.f68631d;
            b11.P("\r\n");
            b11.a0(source, j10);
            b11.P("\r\n");
        }

        @Override // wk.G, java.io.Closeable, java.lang.AutoCloseable
        public final synchronized void close() {
            if (this.f68639b) {
                return;
            }
            this.f68639b = true;
            b.this.f68631d.P("0\r\n\r\n");
            b.i(b.this, this.f68638a);
            b.this.f68632e = 3;
        }

        @Override // wk.G, java.io.Flushable
        public final synchronized void flush() {
            if (this.f68639b) {
                return;
            }
            b.this.f68631d.flush();
        }

        @Override // wk.G
        public final J q() {
            return this.f68638a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class c extends a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final u f68641d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f68642e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f68643f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ b f68644g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(b bVar, u url) {
            super();
            l.g(url, "url");
            this.f68644g = bVar;
            this.f68641d = url;
            this.f68642e = -1L;
            this.f68643f = true;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.f68636b) {
                return;
            }
            if (this.f68643f) {
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                if (!kk.b.h(this)) {
                    this.f68644g.f68629b.k();
                    a();
                }
            }
            this.f68636b = true;
        }

        /* JADX WARN: Code restructure failed: missing block: B:52:0x0108, code lost:
        
            if (r18.f68643f == false) goto L53;
         */
        @Override // pk.b.a, wk.I
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final long m0(wk.C6716f r19, long r20) throws java.io.IOException {
            /*
                Method dump skipped, instruction units count: 366
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: pk.b.c.m0(wk.f, long):long");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class d extends a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f68645d;

        public d(long j10) {
            super();
            this.f68645d = j10;
            if (j10 == 0) {
                a();
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.f68636b) {
                return;
            }
            if (this.f68645d != 0) {
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                if (!kk.b.h(this)) {
                    b.this.f68629b.k();
                    a();
                }
            }
            this.f68636b = true;
        }

        @Override // pk.b.a, wk.I
        public final long m0(C6716f sink, long j10) throws IOException {
            l.g(sink, "sink");
            if (j10 < 0) {
                throw new IllegalArgumentException(C3.J.b(j10, "byteCount < 0: ").toString());
            }
            if (this.f68636b) {
                throw new IllegalStateException("closed");
            }
            long j11 = this.f68645d;
            if (j11 == 0) {
                return -1L;
            }
            long jM0 = super.m0(sink, Math.min(j11, j10));
            if (jM0 == -1) {
                b.this.f68629b.k();
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                a();
                throw protocolException;
            }
            long j12 = this.f68645d - jM0;
            this.f68645d = j12;
            if (j12 == 0) {
                a();
            }
            return jM0;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class e implements G {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final o f68647a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f68648b;

        public e() {
            this.f68647a = new o(b.this.f68631d.f82373a.q());
        }

        @Override // wk.G
        public final void a0(C6716f source, long j10) throws IOException {
            l.g(source, "source");
            if (this.f68648b) {
                throw new IllegalStateException("closed");
            }
            kk.b.c(source.f82414b, 0L, j10);
            b.this.f68631d.a0(source, j10);
        }

        @Override // wk.G, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.f68648b) {
                return;
            }
            this.f68648b = true;
            b bVar = b.this;
            b.i(bVar, this.f68647a);
            bVar.f68632e = 3;
        }

        @Override // wk.G, java.io.Flushable
        public final void flush() {
            if (this.f68648b) {
                return;
            }
            b.this.f68631d.flush();
        }

        @Override // wk.G
        public final J q() {
            return this.f68647a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class f extends a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f68650d;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.f68636b) {
                return;
            }
            if (!this.f68650d) {
                a();
            }
            this.f68636b = true;
        }

        @Override // pk.b.a, wk.I
        public final long m0(C6716f sink, long j10) throws IOException {
            l.g(sink, "sink");
            if (j10 < 0) {
                throw new IllegalArgumentException(C3.J.b(j10, "byteCount < 0: ").toString());
            }
            if (this.f68636b) {
                throw new IllegalStateException("closed");
            }
            if (this.f68650d) {
                return -1L;
            }
            long jM0 = super.m0(sink, j10);
            if (jM0 != -1) {
                return jM0;
            }
            this.f68650d = true;
            a();
            return -1L;
        }
    }

    public b(y yVar, g connection, C source, B sink) {
        l.g(connection, "connection");
        l.g(source, "source");
        l.g(sink, "sink");
        this.f68628a = yVar;
        this.f68629b = connection;
        this.f68630c = source;
        this.f68631d = sink;
        this.f68633f = new pk.a(source);
    }

    public static final void i(b bVar, o oVar) {
        bVar.getClass();
        J j10 = oVar.f82437e;
        J.a delegate = J.f82393d;
        l.g(delegate, "delegate");
        oVar.f82437e = delegate;
        j10.a();
        j10.b();
    }

    @Override // ok.d
    public final void a() {
        this.f68631d.flush();
    }

    @Override // ok.d
    public final g b() {
        return this.f68629b;
    }

    @Override // ok.d
    public final I c(D d10) {
        if (!ok.e.a(d10)) {
            return j(0L);
        }
        if ("chunked".equalsIgnoreCase(D.b("Transfer-Encoding", d10))) {
            u uVar = d10.f61293a.f61278a;
            if (this.f68632e == 4) {
                this.f68632e = 5;
                return new c(this, uVar);
            }
            throw new IllegalStateException(("state: " + this.f68632e).toString());
        }
        long jK = kk.b.k(d10);
        if (jK != -1) {
            return j(jK);
        }
        if (this.f68632e == 4) {
            this.f68632e = 5;
            this.f68629b.k();
            return new f();
        }
        throw new IllegalStateException(("state: " + this.f68632e).toString());
    }

    @Override // ok.d
    public final void cancel() {
        Socket socket = this.f68629b.f66205c;
        if (socket != null) {
            kk.b.e(socket);
        }
    }

    @Override // ok.d
    public final void d(A request) {
        l.g(request, "request");
        Proxy.Type type = this.f68629b.f66204b.f61321b.type();
        l.f(type, "connection.route().proxy.type()");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(request.f61279b);
        sb2.append(' ');
        u uVar = request.f61278a;
        if (uVar.f61461j || type != Proxy.Type.HTTP) {
            String strB = uVar.b();
            String strD = uVar.d();
            if (strD != null) {
                strB = strB + '?' + strD;
            }
            sb2.append(strB);
        } else {
            sb2.append(uVar);
        }
        sb2.append(" HTTP/1.1");
        String string = sb2.toString();
        l.f(string, "StringBuilder().apply(builderAction).toString()");
        k(request.f61280c, string);
    }

    @Override // ok.d
    public final G e(A request, long j10) {
        l.g(request, "request");
        if ("chunked".equalsIgnoreCase(request.f61280c.d("Transfer-Encoding"))) {
            if (this.f68632e == 1) {
                this.f68632e = 2;
                return new C0806b();
            }
            throw new IllegalStateException(("state: " + this.f68632e).toString());
        }
        if (j10 == -1) {
            throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
        }
        if (this.f68632e == 1) {
            this.f68632e = 2;
            return new e();
        }
        throw new IllegalStateException(("state: " + this.f68632e).toString());
    }

    @Override // ok.d
    public final D.a f(boolean z10) {
        pk.a aVar = this.f68633f;
        int i10 = this.f68632e;
        if (i10 != 1 && i10 != 2 && i10 != 3) {
            throw new IllegalStateException(("state: " + this.f68632e).toString());
        }
        try {
            String strO = aVar.f68626a.o(aVar.f68627b);
            aVar.f68627b -= (long) strO.length();
            i iVarA = i.a.a(strO);
            int i11 = iVarA.f67448b;
            D.a aVar2 = new D.a();
            z protocol = iVarA.f67447a;
            l.g(protocol, "protocol");
            aVar2.f61306b = protocol;
            aVar2.f61307c = i11;
            aVar2.f61308d = iVarA.f67449c;
            t.a aVar3 = new t.a();
            while (true) {
                String strO2 = aVar.f68626a.o(aVar.f68627b);
                aVar.f68627b -= (long) strO2.length();
                if (strO2.length() == 0) {
                    break;
                }
                aVar3.b(strO2);
            }
            aVar2.c(aVar3.e());
            if (z10 && i11 == 100) {
                return null;
            }
            if (i11 == 100) {
                this.f68632e = 3;
                return aVar2;
            }
            if (102 > i11 || i11 >= 200) {
                this.f68632e = 4;
                return aVar2;
            }
            this.f68632e = 3;
            return aVar2;
        } catch (EOFException e10) {
            throw new IOException("unexpected end of stream on ".concat(this.f68629b.f66204b.f61320a.f61331i.h()), e10);
        }
    }

    @Override // ok.d
    public final void g() {
        this.f68631d.flush();
    }

    @Override // ok.d
    public final long h(D d10) {
        if (!ok.e.a(d10)) {
            return 0L;
        }
        if ("chunked".equalsIgnoreCase(D.b("Transfer-Encoding", d10))) {
            return -1L;
        }
        return kk.b.k(d10);
    }

    public final d j(long j10) {
        if (this.f68632e == 4) {
            this.f68632e = 5;
            return new d(j10);
        }
        throw new IllegalStateException(("state: " + this.f68632e).toString());
    }

    public final void k(t tVar, String requestLine) {
        l.g(requestLine, "requestLine");
        if (this.f68632e != 0) {
            throw new IllegalStateException(("state: " + this.f68632e).toString());
        }
        B b10 = this.f68631d;
        b10.P(requestLine);
        b10.P("\r\n");
        int size = tVar.size();
        for (int i10 = 0; i10 < size; i10++) {
            b10.P(tVar.e(i10));
            b10.P(": ");
            b10.P(tVar.q(i10));
            b10.P("\r\n");
        }
        b10.P("\r\n");
        this.f68632e = 1;
    }
}
