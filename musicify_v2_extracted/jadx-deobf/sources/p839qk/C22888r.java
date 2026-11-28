package p839qk;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p047C3.C0496J;
import p195J3.C2446B;
import p721jk.C19599t;
import p739kk.C19958b;
import p939wk.C24735J;
import p939wk.C24738b;
import p939wk.C24742f;
import p939wk.InterfaceC24732G;
import p939wk.InterfaceC24734I;

/* JADX INFO: renamed from: qk.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C22888r {

    /* JADX INFO: renamed from: a */
    public final int f76326a;

    /* JADX INFO: renamed from: b */
    public final C22876f f76327b;

    /* JADX INFO: renamed from: c */
    public long f76328c;

    /* JADX INFO: renamed from: d */
    public long f76329d;

    /* JADX INFO: renamed from: e */
    public long f76330e;

    /* JADX INFO: renamed from: f */
    public long f76331f;

    /* JADX INFO: renamed from: g */
    public final ArrayDeque<C19599t> f76332g;

    /* JADX INFO: renamed from: h */
    public boolean f76333h;

    /* JADX INFO: renamed from: i */
    public final b f76334i;

    /* JADX INFO: renamed from: j */
    public final a f76335j;

    /* JADX INFO: renamed from: k */
    public final c f76336k;

    /* JADX INFO: renamed from: l */
    public final c f76337l;

    /* JADX INFO: renamed from: m */
    public EnumC22872b f76338m;

    /* JADX INFO: renamed from: n */
    public IOException f76339n;

    /* JADX INFO: renamed from: qk.r$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a implements InterfaceC24732G {

        /* JADX INFO: renamed from: a */
        public final boolean f76340a;

        /* JADX INFO: renamed from: b */
        public final C24742f f76341b = new C24742f();

        /* JADX INFO: renamed from: c */
        public boolean f76342c;

        public a(boolean z10) {
            this.f76340a = z10;
        }

        /* JADX INFO: renamed from: a */
        public final void m29210a(boolean z10) throws IOException {
            long jMin;
            boolean z11;
            C22888r c22888r = C22888r.this;
            synchronized (c22888r) {
                try {
                    c22888r.f76337l.m30778h();
                    while (c22888r.f76330e >= c22888r.f76331f && !this.f76340a && !this.f76342c) {
                        try {
                            synchronized (c22888r) {
                                EnumC22872b enumC22872b = c22888r.f76338m;
                                if (enumC22872b != null) {
                                    break;
                                } else {
                                    c22888r.m29209k();
                                }
                            }
                        } catch (Throwable th2) {
                            c22888r.f76337l.m29211k();
                            throw th2;
                        }
                    }
                    c22888r.f76337l.m29211k();
                    c22888r.m29200b();
                    jMin = Math.min(c22888r.f76331f - c22888r.f76330e, this.f76341b.f84259b);
                    c22888r.f76330e += jMin;
                    z11 = z10 && jMin == this.f76341b.f84259b;
                    Unit unit = Unit.f64582a;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            C22888r.this.f76337l.m30778h();
            try {
                C22888r c22888r2 = C22888r.this;
                c22888r2.f76327b.m29189k(c22888r2.f76326a, z11, this.f76341b, jMin);
            } finally {
                C22888r.this.f76337l.m29211k();
            }
        }

        @Override // p939wk.InterfaceC24732G
        /* JADX INFO: renamed from: a0 */
        public final void mo10959a0(C24742f source, long j10) throws IOException {
            C19981l.m26525g(source, "source");
            byte[] bArr = C19958b.f64575a;
            C24742f c24742f = this.f76341b;
            c24742f.mo10959a0(source, j10);
            while (c24742f.f84259b >= 16384) {
                m29210a(false);
            }
        }

        @Override // p939wk.InterfaceC24732G, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            boolean z10;
            C22888r c22888r = C22888r.this;
            byte[] bArr = C19958b.f64575a;
            synchronized (c22888r) {
                if (this.f76342c) {
                    return;
                }
                synchronized (c22888r) {
                    z10 = c22888r.f76338m == null;
                    Unit unit = Unit.f64582a;
                }
                C22888r c22888r2 = C22888r.this;
                if (!c22888r2.f76335j.f76340a) {
                    if (this.f76341b.f84259b > 0) {
                        while (this.f76341b.f84259b > 0) {
                            m29210a(true);
                        }
                    } else if (z10) {
                        c22888r2.f76327b.m29189k(c22888r2.f76326a, true, null, 0L);
                    }
                }
                synchronized (C22888r.this) {
                    this.f76342c = true;
                    Unit unit2 = Unit.f64582a;
                }
                C22888r.this.f76327b.flush();
                C22888r.this.m29199a();
            }
        }

        @Override // p939wk.InterfaceC24732G, java.io.Flushable
        public final void flush() throws IOException {
            C22888r c22888r = C22888r.this;
            byte[] bArr = C19958b.f64575a;
            synchronized (c22888r) {
                c22888r.m29200b();
                Unit unit = Unit.f64582a;
            }
            while (this.f76341b.f84259b > 0) {
                m29210a(false);
                C22888r.this.f76327b.flush();
            }
        }

        @Override // p939wk.InterfaceC24732G
        /* JADX INFO: renamed from: q */
        public final C24735J mo28326q() {
            return C22888r.this.f76337l;
        }
    }

    /* JADX INFO: renamed from: qk.r$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class b implements InterfaceC24734I {

        /* JADX INFO: renamed from: a */
        public final long f76344a;

        /* JADX INFO: renamed from: b */
        public boolean f76345b;

        /* JADX INFO: renamed from: c */
        public final C24742f f76346c = new C24742f();

        /* JADX INFO: renamed from: d */
        public final C24742f f76347d = new C24742f();

        /* JADX INFO: renamed from: e */
        public boolean f76348e;

        public b(long j10, boolean z10) {
            this.f76344a = j10;
            this.f76345b = z10;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            long j10;
            C22888r c22888r = C22888r.this;
            synchronized (c22888r) {
                this.f76348e = true;
                C24742f c24742f = this.f76347d;
                j10 = c24742f.f84259b;
                c24742f.m30790a();
                c22888r.notifyAll();
                Unit unit = Unit.f64582a;
            }
            if (j10 > 0) {
                byte[] bArr = C19958b.f64575a;
                C22888r.this.f76327b.m29188j(j10);
            }
            C22888r.this.m29199a();
        }

        /* JADX WARN: Code duplicated, block: B:45:0x008a A[LOOP:0: B:4:0x000f->B:45:0x008a, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:48:0x0091 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:49:0x0092 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:50:0x0094 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:51:0x0095  */
        /* JADX WARN: Code duplicated, block: B:72:0x008d A[SYNTHETIC] */
        @Override // p939wk.InterfaceC24734I
        /* JADX INFO: renamed from: m0 */
        public final long mo395m0(C24742f sink, long j10) throws Throwable {
            EnumC22872b enumC22872b;
            Throwable c22893w;
            boolean z10;
            long jMo395m0;
            C19981l.m26525g(sink, "sink");
            long j11 = 0;
            if (j10 < 0) {
                throw new IllegalArgumentException(C0496J.m865b(j10, "byteCount < 0: ").toString());
            }
            while (true) {
                C22888r c22888r = C22888r.this;
                synchronized (c22888r) {
                    c22888r.f76336k.m30778h();
                    try {
                        synchronized (c22888r) {
                            enumC22872b = c22888r.f76338m;
                        }
                        if (z10) {
                            if (jMo395m0 != -1) {
                                return jMo395m0;
                            }
                            if (c22893w == null) {
                                return -1L;
                            }
                            throw c22893w;
                        }
                        j11 = 0;
                    } catch (Throwable th2) {
                        c22888r.f76336k.m29211k();
                        throw th2;
                    }
                }
                if (enumC22872b == null || this.f76345b) {
                    c22893w = null;
                } else {
                    c22893w = c22888r.f76339n;
                    if (c22893w == null) {
                        synchronized (c22888r) {
                            EnumC22872b enumC22872b2 = c22888r.f76338m;
                            C19981l.m26522d(enumC22872b2);
                            c22893w = new C22893w(enumC22872b2);
                        }
                    }
                }
                if (this.f76348e) {
                    throw new IOException("stream closed");
                }
                C24742f c24742f = this.f76347d;
                long j12 = c24742f.f84259b;
                z10 = false;
                if (j12 > j11) {
                    jMo395m0 = c24742f.mo395m0(sink, Math.min(j10, j12));
                    long j13 = c22888r.f76328c + jMo395m0;
                    c22888r.f76328c = j13;
                    long j14 = j13 - c22888r.f76329d;
                    if (c22893w == null && j14 >= c22888r.f76327b.f76247M.m29220a() / 2) {
                        c22888r.f76327b.m29191m(c22888r.f76326a, j14);
                        c22888r.f76329d = c22888r.f76328c;
                    }
                } else {
                    if (!this.f76345b && c22893w == null) {
                        c22888r.m29209k();
                        z10 = true;
                    }
                    jMo395m0 = -1;
                }
                c22888r.f76336k.m29211k();
                Unit unit = Unit.f64582a;
                if (z10) {
                    if (jMo395m0 != -1) {
                        return jMo395m0;
                    }
                    if (c22893w == null) {
                        return -1L;
                    }
                    throw c22893w;
                }
                j11 = 0;
            }
        }

        @Override // p939wk.InterfaceC24734I
        /* JADX INFO: renamed from: q */
        public final C24735J mo26910q() {
            return C22888r.this.f76336k;
        }
    }

    /* JADX INFO: renamed from: qk.r$c */
    /* JADX INFO: compiled from: MusicApp */
    public final class c extends C24738b {
        public c() {
        }

        @Override // p939wk.C24738b
        /* JADX INFO: renamed from: j */
        public final void mo27484j() {
            C22888r.this.m29203e(EnumC22872b.CANCEL);
            C22876f c22876f = C22888r.this.f76327b;
            synchronized (c22876f) {
                long j10 = c22876f.f76245H;
                long j11 = c22876f.f76269y;
                if (j10 < j11) {
                    return;
                }
                c22876f.f76269y = j11 + 1;
                c22876f.f76246L = System.nanoTime() + ((long) 1000000000);
                Unit unit = Unit.f64582a;
                c22876f.f76264h.m27270c(new C22885o(C2446B.m3847a(new StringBuilder(), c22876f.f76259c, " ping"), c22876f), 0L);
            }
        }

        /* JADX INFO: renamed from: k */
        public final void m29211k() throws IOException {
            if (m30779i()) {
                throw new SocketTimeoutException("timeout");
            }
        }
    }

    public C22888r(int i10, C22876f connection, boolean z10, boolean z11, C19599t c19599t) {
        C19981l.m26525g(connection, "connection");
        this.f76326a = i10;
        this.f76327b = connection;
        this.f76331f = connection.f76248Q.m29220a();
        ArrayDeque<C19599t> arrayDeque = new ArrayDeque<>();
        this.f76332g = arrayDeque;
        this.f76334i = new b(connection.f76247M.m29220a(), z11);
        this.f76335j = new a(z10);
        this.f76336k = new c();
        this.f76337l = new c();
        if (c19599t == null) {
            if (!m29205g()) {
                throw new IllegalStateException("remotely-initiated streams should have headers");
            }
        } else {
            if (m29205g()) {
                throw new IllegalStateException("locally-initiated streams shouldn't have headers yet");
            }
            arrayDeque.add(c19599t);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x001b  */
    /* JADX INFO: renamed from: a */
    public final void m29199a() throws IOException {
        boolean z10;
        boolean zM29206h;
        byte[] bArr = C19958b.f64575a;
        synchronized (this) {
            try {
                b bVar = this.f76334i;
                if (bVar.f76345b || !bVar.f76348e) {
                    z10 = false;
                } else {
                    a aVar = this.f76335j;
                    if (aVar.f76340a || aVar.f76342c) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                }
                zM29206h = m29206h();
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z10) {
            m29201c(EnumC22872b.CANCEL, null);
        } else {
            if (zM29206h) {
                return;
            }
            this.f76327b.m29186h(this.f76326a);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m29200b() throws IOException {
        a aVar = this.f76335j;
        if (aVar.f76342c) {
            throw new IOException("stream closed");
        }
        if (aVar.f76340a) {
            throw new IOException("stream finished");
        }
        if (this.f76338m != null) {
            IOException iOException = this.f76339n;
            if (iOException != null) {
                throw iOException;
            }
            EnumC22872b enumC22872b = this.f76338m;
            C19981l.m26522d(enumC22872b);
            throw new C22893w(enumC22872b);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m29201c(EnumC22872b rstStatusCode, IOException iOException) throws IOException {
        C19981l.m26525g(rstStatusCode, "rstStatusCode");
        if (m29202d(rstStatusCode, iOException)) {
            C22876f c22876f = this.f76327b;
            c22876f.getClass();
            c22876f.f76254Y.m29218k(this.f76326a, rstStatusCode);
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m29202d(EnumC22872b enumC22872b, IOException iOException) {
        byte[] bArr = C19958b.f64575a;
        synchronized (this) {
            if (this.f76338m != null) {
                return false;
            }
            this.f76338m = enumC22872b;
            this.f76339n = iOException;
            notifyAll();
            if (this.f76334i.f76345b && this.f76335j.f76340a) {
                return false;
            }
            Unit unit = Unit.f64582a;
            this.f76327b.m29186h(this.f76326a);
            return true;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m29203e(EnumC22872b errorCode) {
        C19981l.m26525g(errorCode, "errorCode");
        if (m29202d(errorCode, null)) {
            this.f76327b.m29190l(this.f76326a, errorCode);
        }
    }

    /* JADX INFO: renamed from: f */
    public final a m29204f() {
        synchronized (this) {
            try {
                if (!this.f76333h && !m29205g()) {
                    throw new IllegalStateException("reply before requesting the sink");
                }
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return this.f76335j;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m29205g() {
        boolean z10 = (this.f76326a & 1) == 1;
        this.f76327b.getClass();
        return true == z10;
    }

    /* JADX INFO: renamed from: h */
    public final synchronized boolean m29206h() {
        if (this.f76338m != null) {
            return false;
        }
        b bVar = this.f76334i;
        if (bVar.f76345b || bVar.f76348e) {
            a aVar = this.f76335j;
            if ((aVar.f76340a || aVar.f76342c) && this.f76333h) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: i */
    public final void m29207i(C19599t headers, boolean z10) {
        boolean zM29206h;
        C19981l.m26525g(headers, "headers");
        byte[] bArr = C19958b.f64575a;
        synchronized (this) {
            try {
                if (this.f76333h && z10) {
                    this.f76334i.getClass();
                } else {
                    this.f76333h = true;
                    this.f76332g.add(headers);
                }
                if (z10) {
                    this.f76334i.f76345b = true;
                }
                zM29206h = m29206h();
                notifyAll();
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (zM29206h) {
            return;
        }
        this.f76327b.m29186h(this.f76326a);
    }

    /* JADX INFO: renamed from: j */
    public final synchronized void m29208j(EnumC22872b errorCode) {
        C19981l.m26525g(errorCode, "errorCode");
        if (this.f76338m == null) {
            this.f76338m = errorCode;
            notifyAll();
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m29209k() throws InterruptedIOException {
        try {
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }
}
