package qk;

import J3.B;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import kotlin.Unit;
import wk.C6712b;
import wk.C6716f;
import wk.G;
import wk.I;
import wk.J;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f74609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f74610b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f74611c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f74612d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f74613e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f74614f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayDeque<jk.t> f74615g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f74616h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b f74617i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a f74618j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final c f74619k;
    public final c l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public qk.b f74620m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public IOException f74621n;

    /* JADX INFO: compiled from: MusicApp */
    public final class a implements G {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f74622a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final C6716f f74623b = new C6716f();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f74624c;

        public a(boolean z10) {
            this.f74622a = z10;
        }

        public final void a(boolean z10) throws IOException {
            long jMin;
            boolean z11;
            r rVar = r.this;
            synchronized (rVar) {
                try {
                    rVar.l.h();
                    while (rVar.f74613e >= rVar.f74614f && !this.f74622a && !this.f74624c) {
                        try {
                            synchronized (rVar) {
                                qk.b bVar = rVar.f74620m;
                                if (bVar != null) {
                                    break;
                                } else {
                                    rVar.k();
                                }
                            }
                        } catch (Throwable th2) {
                            rVar.l.k();
                            throw th2;
                        }
                    }
                    rVar.l.k();
                    rVar.b();
                    jMin = Math.min(rVar.f74614f - rVar.f74613e, this.f74623b.f82414b);
                    rVar.f74613e += jMin;
                    z11 = z10 && jMin == this.f74623b.f82414b;
                    Unit unit = Unit.f62964a;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            r.this.l.h();
            try {
                r rVar2 = r.this;
                rVar2.f74610b.k(rVar2.f74609a, z11, this.f74623b, jMin);
            } finally {
                r.this.l.k();
            }
        }

        @Override // wk.G
        public final void a0(C6716f source, long j10) throws IOException {
            kotlin.jvm.internal.l.g(source, "source");
            byte[] bArr = kk.b.f62957a;
            C6716f c6716f = this.f74623b;
            c6716f.a0(source, j10);
            while (c6716f.f82414b >= 16384) {
                a(false);
            }
        }

        @Override // wk.G, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            boolean z10;
            r rVar = r.this;
            byte[] bArr = kk.b.f62957a;
            synchronized (rVar) {
                if (this.f74624c) {
                    return;
                }
                synchronized (rVar) {
                    z10 = rVar.f74620m == null;
                    Unit unit = Unit.f62964a;
                }
                r rVar2 = r.this;
                if (!rVar2.f74618j.f74622a) {
                    if (this.f74623b.f82414b > 0) {
                        while (this.f74623b.f82414b > 0) {
                            a(true);
                        }
                    } else if (z10) {
                        rVar2.f74610b.k(rVar2.f74609a, true, null, 0L);
                    }
                }
                synchronized (r.this) {
                    this.f74624c = true;
                    Unit unit2 = Unit.f62964a;
                }
                r.this.f74610b.flush();
                r.this.a();
            }
        }

        @Override // wk.G, java.io.Flushable
        public final void flush() throws IOException {
            r rVar = r.this;
            byte[] bArr = kk.b.f62957a;
            synchronized (rVar) {
                rVar.b();
                Unit unit = Unit.f62964a;
            }
            while (this.f74623b.f82414b > 0) {
                a(false);
                r.this.f74610b.flush();
            }
        }

        @Override // wk.G
        public final J q() {
            return r.this.l;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b implements I {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f74626a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f74627b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final C6716f f74628c = new C6716f();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final C6716f f74629d = new C6716f();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f74630e;

        public b(long j10, boolean z10) {
            this.f74626a = j10;
            this.f74627b = z10;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            long j10;
            r rVar = r.this;
            synchronized (rVar) {
                this.f74630e = true;
                C6716f c6716f = this.f74629d;
                j10 = c6716f.f82414b;
                c6716f.a();
                rVar.notifyAll();
                Unit unit = Unit.f62964a;
            }
            if (j10 > 0) {
                byte[] bArr = kk.b.f62957a;
                r.this.f74610b.j(j10);
            }
            r.this.a();
        }

        /* JADX WARN: Code duplicated, block: B:45:0x008a A[LOOP:0: B:4:0x000f->B:45:0x008a, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:48:0x0091 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:49:0x0092 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:50:0x0094 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:51:0x0095  */
        /* JADX WARN: Code duplicated, block: B:72:0x008d A[SYNTHETIC] */
        @Override // wk.I
        public final long m0(C6716f sink, long j10) throws Throwable {
            qk.b bVar;
            Throwable wVar;
            boolean z10;
            long jM0;
            kotlin.jvm.internal.l.g(sink, "sink");
            long j11 = 0;
            if (j10 < 0) {
                throw new IllegalArgumentException(C3.J.b(j10, "byteCount < 0: ").toString());
            }
            while (true) {
                r rVar = r.this;
                synchronized (rVar) {
                    rVar.f74619k.h();
                    try {
                        synchronized (rVar) {
                            bVar = rVar.f74620m;
                        }
                        if (z10) {
                            if (jM0 != -1) {
                                return jM0;
                            }
                            if (wVar == null) {
                                return -1L;
                            }
                            throw wVar;
                        }
                        j11 = 0;
                    } catch (Throwable th2) {
                        rVar.f74619k.k();
                        throw th2;
                    }
                }
                if (bVar == null || this.f74627b) {
                    wVar = null;
                } else {
                    wVar = rVar.f74621n;
                    if (wVar == null) {
                        synchronized (rVar) {
                            qk.b bVar2 = rVar.f74620m;
                            kotlin.jvm.internal.l.d(bVar2);
                            wVar = new w(bVar2);
                        }
                    }
                }
                if (this.f74630e) {
                    throw new IOException("stream closed");
                }
                C6716f c6716f = this.f74629d;
                long j12 = c6716f.f82414b;
                z10 = false;
                if (j12 > j11) {
                    jM0 = c6716f.m0(sink, Math.min(j10, j12));
                    long j13 = rVar.f74611c + jM0;
                    rVar.f74611c = j13;
                    long j14 = j13 - rVar.f74612d;
                    if (wVar == null && j14 >= rVar.f74610b.f74531M.a() / 2) {
                        rVar.f74610b.m(rVar.f74609a, j14);
                        rVar.f74612d = rVar.f74611c;
                    }
                } else {
                    if (!this.f74627b && wVar == null) {
                        rVar.k();
                        z10 = true;
                    }
                    jM0 = -1;
                }
                rVar.f74619k.k();
                Unit unit = Unit.f62964a;
                if (z10) {
                    if (jM0 != -1) {
                        return jM0;
                    }
                    if (wVar == null) {
                        return -1L;
                    }
                    throw wVar;
                }
                j11 = 0;
            }
        }

        @Override // wk.I
        public final J q() {
            return r.this.f74619k;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class c extends C6712b {
        public c() {
        }

        @Override // wk.C6712b
        public final void j() {
            r.this.e(qk.b.CANCEL);
            f fVar = r.this.f74610b;
            synchronized (fVar) {
                long j10 = fVar.f74529H;
                long j11 = fVar.f74552y;
                if (j10 < j11) {
                    return;
                }
                fVar.f74552y = j11 + 1;
                fVar.f74530L = System.nanoTime() + ((long) 1000000000);
                Unit unit = Unit.f62964a;
                fVar.f74548h.c(new o(B.a(new StringBuilder(), fVar.f74543c, " ping"), fVar), 0L);
            }
        }

        public final void k() throws IOException {
            if (i()) {
                throw new SocketTimeoutException("timeout");
            }
        }
    }

    public r(int i10, f connection, boolean z10, boolean z11, jk.t tVar) {
        kotlin.jvm.internal.l.g(connection, "connection");
        this.f74609a = i10;
        this.f74610b = connection;
        this.f74614f = connection.f74532Q.a();
        ArrayDeque<jk.t> arrayDeque = new ArrayDeque<>();
        this.f74615g = arrayDeque;
        this.f74617i = new b(connection.f74531M.a(), z11);
        this.f74618j = new a(z10);
        this.f74619k = new c();
        this.l = new c();
        if (tVar == null) {
            if (!g()) {
                throw new IllegalStateException("remotely-initiated streams should have headers");
            }
        } else {
            if (g()) {
                throw new IllegalStateException("locally-initiated streams shouldn't have headers yet");
            }
            arrayDeque.add(tVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x001b  */
    public final void a() throws IOException {
        boolean z10;
        boolean zH;
        byte[] bArr = kk.b.f62957a;
        synchronized (this) {
            try {
                b bVar = this.f74617i;
                if (bVar.f74627b || !bVar.f74630e) {
                    z10 = false;
                } else {
                    a aVar = this.f74618j;
                    if (aVar.f74622a || aVar.f74624c) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                }
                zH = h();
                Unit unit = Unit.f62964a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z10) {
            c(qk.b.CANCEL, null);
        } else {
            if (zH) {
                return;
            }
            this.f74610b.h(this.f74609a);
        }
    }

    public final void b() throws IOException {
        a aVar = this.f74618j;
        if (aVar.f74624c) {
            throw new IOException("stream closed");
        }
        if (aVar.f74622a) {
            throw new IOException("stream finished");
        }
        if (this.f74620m != null) {
            IOException iOException = this.f74621n;
            if (iOException != null) {
                throw iOException;
            }
            qk.b bVar = this.f74620m;
            kotlin.jvm.internal.l.d(bVar);
            throw new w(bVar);
        }
    }

    public final void c(qk.b rstStatusCode, IOException iOException) throws IOException {
        kotlin.jvm.internal.l.g(rstStatusCode, "rstStatusCode");
        if (d(rstStatusCode, iOException)) {
            f fVar = this.f74610b;
            fVar.getClass();
            fVar.f74538Y.k(this.f74609a, rstStatusCode);
        }
    }

    public final boolean d(qk.b bVar, IOException iOException) {
        byte[] bArr = kk.b.f62957a;
        synchronized (this) {
            if (this.f74620m != null) {
                return false;
            }
            this.f74620m = bVar;
            this.f74621n = iOException;
            notifyAll();
            if (this.f74617i.f74627b && this.f74618j.f74622a) {
                return false;
            }
            Unit unit = Unit.f62964a;
            this.f74610b.h(this.f74609a);
            return true;
        }
    }

    public final void e(qk.b errorCode) {
        kotlin.jvm.internal.l.g(errorCode, "errorCode");
        if (d(errorCode, null)) {
            this.f74610b.l(this.f74609a, errorCode);
        }
    }

    public final a f() {
        synchronized (this) {
            try {
                if (!this.f74616h && !g()) {
                    throw new IllegalStateException("reply before requesting the sink");
                }
                Unit unit = Unit.f62964a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return this.f74618j;
    }

    public final boolean g() {
        boolean z10 = (this.f74609a & 1) == 1;
        this.f74610b.getClass();
        return true == z10;
    }

    public final synchronized boolean h() {
        if (this.f74620m != null) {
            return false;
        }
        b bVar = this.f74617i;
        if (bVar.f74627b || bVar.f74630e) {
            a aVar = this.f74618j;
            if ((aVar.f74622a || aVar.f74624c) && this.f74616h) {
                return false;
            }
        }
        return true;
    }

    public final void i(jk.t headers, boolean z10) {
        boolean zH;
        kotlin.jvm.internal.l.g(headers, "headers");
        byte[] bArr = kk.b.f62957a;
        synchronized (this) {
            try {
                if (this.f74616h && z10) {
                    this.f74617i.getClass();
                } else {
                    this.f74616h = true;
                    this.f74615g.add(headers);
                }
                if (z10) {
                    this.f74617i.f74627b = true;
                }
                zH = h();
                notifyAll();
                Unit unit = Unit.f62964a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (zH) {
            return;
        }
        this.f74610b.h(this.f74609a);
    }

    public final synchronized void j(qk.b errorCode) {
        kotlin.jvm.internal.l.g(errorCode, "errorCode");
        if (this.f74620m == null) {
            this.f74620m = errorCode;
            notifyAll();
        }
    }

    public final void k() throws InterruptedIOException {
        try {
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }
}
