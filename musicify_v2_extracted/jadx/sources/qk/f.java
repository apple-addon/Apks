package qk;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.D;
import wk.B;
import wk.C;
import wk.C6716f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements Closeable {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final v f74528b0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public long f74529H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public long f74530L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final v f74531M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public v f74532Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public long f74533T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public long f74534U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public long f74535V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public long f74536W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final Socket f74537X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final s f74538Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final c f74539Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f74540a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final LinkedHashSet f74541a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f74542b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f74543c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f74544d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f74545e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f74546f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final mk.d f74547g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final mk.c f74548h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final mk.c f74549j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final mk.c f74550k;
    public final u l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f74551x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f74552y;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final mk.d f74553a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Socket f74554b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f74555c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public C f74556d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public B f74557e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public b f74558f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final u f74559g;

        public a(mk.d taskRunner) {
            kotlin.jvm.internal.l.g(taskRunner, "taskRunner");
            this.f74553a = taskRunner;
            this.f74558f = b.f74560a;
            this.f74559g = u.f74645a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f74560a = new a();

        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends b {
            @Override // qk.f.b
            public final void b(r rVar) throws IOException {
                rVar.c(qk.b.REFUSED_STREAM, null);
            }
        }

        public void a(f connection, v settings) {
            kotlin.jvm.internal.l.g(connection, "connection");
            kotlin.jvm.internal.l.g(settings, "settings");
        }

        public abstract void b(r rVar) throws IOException;
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class c implements p308oi.a<Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final q f74561a;

        public c(q qVar) {
            this.f74561a = qVar;
        }

        public final void a(boolean z10, int i10, C source, int i11) throws IOException {
            boolean z11;
            boolean z12;
            kotlin.jvm.internal.l.g(source, "source");
            f.this.getClass();
            if (i10 != 0 && (i10 & 1) == 0) {
                f fVar = f.this;
                fVar.getClass();
                C6716f c6716f = new C6716f();
                long j10 = i11;
                source.p(j10);
                source.m0(c6716f, j10);
                fVar.f74549j.c(new k(fVar.f74543c + '[' + i10 + "] onData", fVar, i10, c6716f, i11, z10), 0L);
                return;
            }
            r rVarC = f.this.c(i10);
            if (rVarC == null) {
                f.this.l(i10, qk.b.PROTOCOL_ERROR);
                long j11 = i11;
                f.this.j(j11);
                source.r(j11);
                return;
            }
            byte[] bArr = kk.b.f62957a;
            r.b bVar = rVarC.f74617i;
            long j12 = i11;
            bVar.getClass();
            long j13 = j12;
            while (true) {
                if (j13 <= 0) {
                    byte[] bArr2 = kk.b.f62957a;
                    r.this.f74610b.j(j12);
                    break;
                }
                synchronized (r.this) {
                    z11 = bVar.f74627b;
                    z12 = bVar.f74629d.f82414b + j13 > bVar.f74626a;
                    Unit unit = Unit.f62964a;
                }
                if (z12) {
                    source.r(j13);
                    r.this.e(qk.b.FLOW_CONTROL_ERROR);
                    break;
                }
                if (z11) {
                    source.r(j13);
                    break;
                }
                long jM0 = source.m0(bVar.f74628c, j13);
                if (jM0 == -1) {
                    throw new EOFException();
                }
                j13 -= jM0;
                r rVar = r.this;
                synchronized (rVar) {
                    try {
                        if (bVar.f74630e) {
                            bVar.f74628c.a();
                        } else {
                            C6716f c6716f2 = bVar.f74629d;
                            boolean z13 = c6716f2.f82414b == 0;
                            c6716f2.f0(bVar.f74628c);
                            if (z13) {
                                rVar.notifyAll();
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            if (z10) {
                rVarC.i(kk.b.f62958b, true);
            }
        }

        public final void b(int i10, List list, boolean z10) {
            f.this.getClass();
            if (i10 != 0 && (i10 & 1) == 0) {
                f fVar = f.this;
                fVar.getClass();
                fVar.f74549j.c(new l(fVar.f74543c + '[' + i10 + "] onHeaders", fVar, i10, list, z10), 0L);
                return;
            }
            f fVar2 = f.this;
            synchronized (fVar2) {
                r rVarC = fVar2.c(i10);
                if (rVarC != null) {
                    Unit unit = Unit.f62964a;
                    rVarC.i(kk.b.v(list), z10);
                    return;
                }
                if (fVar2.f74546f) {
                    return;
                }
                if (i10 <= fVar2.f74544d) {
                    return;
                }
                if (i10 % 2 == fVar2.f74545e % 2) {
                    return;
                }
                r rVar = new r(i10, fVar2, false, z10, kk.b.v(list));
                fVar2.f74544d = i10;
                fVar2.f74542b.put(Integer.valueOf(i10), rVar);
                fVar2.f74547g.e().c(new h(fVar2.f74543c + '[' + i10 + "] onStream", fVar2, rVar), 0L);
            }
        }

        public final void c(int i10, List list) {
            f fVar = f.this;
            fVar.getClass();
            synchronized (fVar) {
                if (fVar.f74541a0.contains(Integer.valueOf(i10))) {
                    fVar.l(i10, qk.b.PROTOCOL_ERROR);
                    return;
                }
                fVar.f74541a0.add(Integer.valueOf(i10));
                fVar.f74549j.c(new m(fVar.f74543c + '[' + i10 + "] onRequest", fVar, i10, list), 0L);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v12 */
        /* JADX WARN: Type inference failed for: r5v13 */
        /* JADX WARN: Type inference failed for: r5v8 */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // p308oi.a
        public final Unit invoke() throws Throwable {
            Throwable th2;
            f fVar = f.this;
            q qVar = this.f74561a;
            qk.b bVar = qk.b.INTERNAL_ERROR;
            IOException iOException = null;
            try {
                try {
                    try {
                        if (!qVar.a(true, this)) {
                            throw new IOException("Required SETTINGS preface not received");
                        }
                        do {
                            try {
                            } catch (Throwable th3) {
                                th2 = th3;
                            }
                        } while (qVar.a(false, this));
                        qk.b bVar2 = qk.b.NO_ERROR;
                        try {
                            bVar = qk.b.CANCEL;
                            fVar.a(bVar2, bVar, null);
                            this = bVar2;
                        } catch (IOException e10) {
                            iOException = e10;
                            qk.b bVar3 = qk.b.PROTOCOL_ERROR;
                            fVar.a(bVar3, bVar3, iOException);
                            this = bVar3;
                        }
                        kk.b.d(qVar);
                        return Unit.f62964a;
                    } catch (Throwable th4) {
                        th2 = th4;
                    }
                } catch (IOException e11) {
                    iOException = e11;
                }
            } catch (Throwable th5) {
                th2 = th5;
            }
            this = bVar;
            fVar.a(this, bVar, iOException);
            kk.b.d(qVar);
            throw th2;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends mk.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ f f74563e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ int f74564f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ qk.b f74565g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, f fVar, int i10, qk.b bVar) {
            super(str, true);
            this.f74563e = fVar;
            this.f74564f = i10;
            this.f74565g = bVar;
        }

        @Override // mk.a
        public final long a() {
            f fVar = this.f74563e;
            try {
                int i10 = this.f74564f;
                qk.b statusCode = this.f74565g;
                fVar.getClass();
                kotlin.jvm.internal.l.g(statusCode, "statusCode");
                fVar.f74538Y.k(i10, statusCode);
                return -1L;
            } catch (IOException e10) {
                fVar.b(e10);
                return -1L;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends mk.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ f f74566e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ int f74567f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ long f74568g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, f fVar, int i10, long j10) {
            super(str, true);
            this.f74566e = fVar;
            this.f74567f = i10;
            this.f74568g = j10;
        }

        @Override // mk.a
        public final long a() {
            f fVar = this.f74566e;
            try {
                fVar.f74538Y.l(this.f74567f, this.f74568g);
                return -1L;
            } catch (IOException e10) {
                fVar.b(e10);
                return -1L;
            }
        }
    }

    static {
        v vVar = new v();
        vVar.c(7, 65535);
        vVar.c(5, com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK);
        f74528b0 = vVar;
    }

    public f(a aVar) {
        this.f74540a = aVar.f74558f;
        String str = aVar.f74555c;
        if (str == null) {
            kotlin.jvm.internal.l.m("connectionName");
            throw null;
        }
        this.f74543c = str;
        this.f74545e = 3;
        mk.d dVar = aVar.f74553a;
        this.f74547g = dVar;
        this.f74548h = dVar.e();
        this.f74549j = dVar.e();
        this.f74550k = dVar.e();
        this.l = aVar.f74559g;
        v vVar = new v();
        vVar.c(7, 16777216);
        this.f74531M = vVar;
        v vVar2 = f74528b0;
        this.f74532Q = vVar2;
        this.f74536W = vVar2.a();
        Socket socket = aVar.f74554b;
        if (socket == null) {
            kotlin.jvm.internal.l.m("socket");
            throw null;
        }
        this.f74537X = socket;
        B b10 = aVar.f74557e;
        if (b10 == null) {
            kotlin.jvm.internal.l.m("sink");
            throw null;
        }
        this.f74538Y = new s(b10);
        C c10 = aVar.f74556d;
        if (c10 == null) {
            kotlin.jvm.internal.l.m("source");
            throw null;
        }
        this.f74539Z = new c(new q(c10));
        this.f74541a0 = new LinkedHashSet();
    }

    public final void a(qk.b connectionCode, qk.b streamCode, IOException iOException) {
        int i10;
        Object[] array;
        kotlin.jvm.internal.l.g(connectionCode, "connectionCode");
        kotlin.jvm.internal.l.g(streamCode, "streamCode");
        byte[] bArr = kk.b.f62957a;
        try {
            i(connectionCode);
        } catch (IOException unused) {
        }
        synchronized (this) {
            try {
                if (this.f74542b.isEmpty()) {
                    array = null;
                } else {
                    array = this.f74542b.values().toArray(new r[0]);
                    this.f74542b.clear();
                }
                Unit unit = Unit.f62964a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        r[] rVarArr = (r[]) array;
        if (rVarArr != null) {
            for (r rVar : rVarArr) {
                try {
                    rVar.c(streamCode, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.f74538Y.close();
        } catch (IOException unused3) {
        }
        try {
            this.f74537X.close();
        } catch (IOException unused4) {
        }
        this.f74548h.f();
        this.f74549j.f();
        this.f74550k.f();
    }

    public final void b(IOException iOException) {
        qk.b bVar = qk.b.PROTOCOL_ERROR;
        a(bVar, bVar, iOException);
    }

    public final synchronized r c(int i10) {
        return (r) this.f74542b.get(Integer.valueOf(i10));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        a(qk.b.NO_ERROR, qk.b.CANCEL, null);
    }

    public final void flush() throws IOException {
        this.f74538Y.flush();
    }

    public final synchronized r h(int i10) {
        r rVar;
        rVar = (r) this.f74542b.remove(Integer.valueOf(i10));
        notifyAll();
        return rVar;
    }

    public final void i(qk.b statusCode) throws IOException {
        kotlin.jvm.internal.l.g(statusCode, "statusCode");
        synchronized (this.f74538Y) {
            D d10 = new D();
            synchronized (this) {
                if (this.f74546f) {
                    return;
                }
                this.f74546f = true;
                int i10 = this.f74544d;
                d10.f62967a = i10;
                Unit unit = Unit.f62964a;
                this.f74538Y.h(i10, statusCode, kk.b.f62957a);
            }
        }
    }

    public final synchronized void j(long j10) {
        long j11 = this.f74533T + j10;
        this.f74533T = j11;
        long j12 = j11 - this.f74534U;
        if (j12 >= this.f74531M.a() / 2) {
            m(0, j12);
            this.f74534U += j12;
        }
    }

    public final void k(int i10, boolean z10, C6716f c6716f, long j10) throws IOException {
        long j11;
        long j12;
        int iMin;
        long j13;
        if (j10 == 0) {
            this.f74538Y.b(z10, i10, c6716f, 0);
            return;
        }
        while (j10 > 0) {
            synchronized (this) {
                while (true) {
                    try {
                        try {
                            j11 = this.f74535V;
                            j12 = this.f74536W;
                            if (j11 >= j12) {
                                if (!this.f74542b.containsKey(Integer.valueOf(i10))) {
                                    throw new IOException("stream closed");
                                }
                                wait();
                            }
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                iMin = Math.min((int) Math.min(j10, j12 - j11), this.f74538Y.f74636c);
                j13 = iMin;
                this.f74535V += j13;
                Unit unit = Unit.f62964a;
            }
            j10 -= j13;
            this.f74538Y.b(z10 && j10 == 0, i10, c6716f, iMin);
        }
    }

    public final void l(int i10, qk.b errorCode) {
        kotlin.jvm.internal.l.g(errorCode, "errorCode");
        this.f74548h.c(new d(this.f74543c + '[' + i10 + "] writeSynReset", this, i10, errorCode), 0L);
    }

    public final void m(int i10, long j10) {
        this.f74548h.c(new e(this.f74543c + '[' + i10 + "] windowUpdate", this, i10, j10), 0L);
    }
}
