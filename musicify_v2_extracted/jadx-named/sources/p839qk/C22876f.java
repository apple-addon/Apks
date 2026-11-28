package p839qk;

import com.google.android.exoplayer2.C16311C;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19962D;
import kotlin.jvm.internal.C19981l;
import mk.AbstractC20708a;
import mk.C20710c;
import mk.C20711d;
import p739kk.C19958b;
import p803oi.InterfaceC21222a;
import p939wk.C24727B;
import p939wk.C24728C;
import p939wk.C24742f;

/* JADX INFO: renamed from: qk.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C22876f implements Closeable {

    /* JADX INFO: renamed from: b0 */
    public static final C22892v f76244b0;

    /* JADX INFO: renamed from: H */
    public long f76245H;

    /* JADX INFO: renamed from: L */
    public long f76246L;

    /* JADX INFO: renamed from: M */
    public final C22892v f76247M;

    /* JADX INFO: renamed from: Q */
    public C22892v f76248Q;

    /* JADX INFO: renamed from: T */
    public long f76249T;

    /* JADX INFO: renamed from: U */
    public long f76250U;

    /* JADX INFO: renamed from: V */
    public long f76251V;

    /* JADX INFO: renamed from: W */
    public long f76252W;

    /* JADX INFO: renamed from: X */
    public final Socket f76253X;

    /* JADX INFO: renamed from: Y */
    public final C22889s f76254Y;

    /* JADX INFO: renamed from: Z */
    public final c f76255Z;

    /* JADX INFO: renamed from: a */
    public final b f76256a;

    /* JADX INFO: renamed from: a0 */
    public final LinkedHashSet f76257a0;

    /* JADX INFO: renamed from: b */
    public final LinkedHashMap f76258b = new LinkedHashMap();

    /* JADX INFO: renamed from: c */
    public final String f76259c;

    /* JADX INFO: renamed from: d */
    public int f76260d;

    /* JADX INFO: renamed from: e */
    public int f76261e;

    /* JADX INFO: renamed from: f */
    public boolean f76262f;

    /* JADX INFO: renamed from: g */
    public final C20711d f76263g;

    /* JADX INFO: renamed from: h */
    public final C20710c f76264h;

    /* JADX INFO: renamed from: j */
    public final C20710c f76265j;

    /* JADX INFO: renamed from: k */
    public final C20710c f76266k;

    /* JADX INFO: renamed from: l */
    public final C22891u f76267l;

    /* JADX INFO: renamed from: x */
    public long f76268x;

    /* JADX INFO: renamed from: y */
    public long f76269y;

    /* JADX INFO: renamed from: qk.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final C20711d f76270a;

        /* JADX INFO: renamed from: b */
        public Socket f76271b;

        /* JADX INFO: renamed from: c */
        public String f76272c;

        /* JADX INFO: renamed from: d */
        public C24728C f76273d;

        /* JADX INFO: renamed from: e */
        public C24727B f76274e;

        /* JADX INFO: renamed from: f */
        public b f76275f;

        /* JADX INFO: renamed from: g */
        public final C22891u f76276g;

        public a(C20711d taskRunner) {
            C19981l.m26525g(taskRunner, "taskRunner");
            this.f76270a = taskRunner;
            this.f76275f = b.f76277a;
            this.f76276g = C22891u.f76363a;
        }
    }

    /* JADX INFO: renamed from: qk.f$b */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b {

        /* JADX INFO: renamed from: a */
        public static final a f76277a = new a();

        /* JADX INFO: renamed from: qk.f$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends b {
            @Override // p839qk.C22876f.b
            /* JADX INFO: renamed from: b */
            public final void mo27487b(C22888r c22888r) throws IOException {
                c22888r.m29201c(EnumC22872b.REFUSED_STREAM, null);
            }
        }

        /* JADX INFO: renamed from: a */
        public void mo27486a(C22876f connection, C22892v settings) {
            C19981l.m26525g(connection, "connection");
            C19981l.m26525g(settings, "settings");
        }

        /* JADX INFO: renamed from: b */
        public abstract void mo27487b(C22888r c22888r) throws IOException;
    }

    /* JADX INFO: renamed from: qk.f$c */
    /* JADX INFO: compiled from: MusicApp */
    public final class c implements InterfaceC21222a<Unit> {

        /* JADX INFO: renamed from: a */
        public final C22887q f76278a;

        public c(C22887q c22887q) {
            this.f76278a = c22887q;
        }

        /* JADX INFO: renamed from: a */
        public final void m29192a(boolean z10, int i10, C24728C source, int i11) throws IOException {
            boolean z11;
            boolean z12;
            C19981l.m26525g(source, "source");
            C22876f.this.getClass();
            if (i10 != 0 && (i10 & 1) == 0) {
                C22876f c22876f = C22876f.this;
                c22876f.getClass();
                C24742f c24742f = new C24742f();
                long j10 = i11;
                source.m30744p(j10);
                source.mo395m0(c24742f, j10);
                c22876f.f76265j.m27270c(new C22881k(c22876f.f76259c + '[' + i10 + "] onData", c22876f, i10, c24742f, i11, z10), 0L);
                return;
            }
            C22888r c22888rM29185c = C22876f.this.m29185c(i10);
            if (c22888rM29185c == null) {
                C22876f.this.m29190l(i10, EnumC22872b.PROTOCOL_ERROR);
                long j11 = i11;
                C22876f.this.m29188j(j11);
                source.m30745r(j11);
                return;
            }
            byte[] bArr = C19958b.f64575a;
            C22888r.b bVar = c22888rM29185c.f76334i;
            long j12 = i11;
            bVar.getClass();
            long j13 = j12;
            while (true) {
                if (j13 <= 0) {
                    byte[] bArr2 = C19958b.f64575a;
                    C22888r.this.f76327b.m29188j(j12);
                    break;
                }
                synchronized (C22888r.this) {
                    z11 = bVar.f76345b;
                    z12 = bVar.f76347d.f84259b + j13 > bVar.f76344a;
                    Unit unit = Unit.f64582a;
                }
                if (z12) {
                    source.m30745r(j13);
                    C22888r.this.m29203e(EnumC22872b.FLOW_CONTROL_ERROR);
                    break;
                }
                if (z11) {
                    source.m30745r(j13);
                    break;
                }
                long jMo395m0 = source.mo395m0(bVar.f76346c, j13);
                if (jMo395m0 == -1) {
                    throw new EOFException();
                }
                j13 -= jMo395m0;
                C22888r c22888r = C22888r.this;
                synchronized (c22888r) {
                    try {
                        if (bVar.f76348e) {
                            bVar.f76346c.m30790a();
                        } else {
                            C24742f c24742f2 = bVar.f76347d;
                            boolean z13 = c24742f2.f84259b == 0;
                            c24742f2.m30795f0(bVar.f76346c);
                            if (z13) {
                                c22888r.notifyAll();
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            if (z10) {
                c22888rM29185c.m29207i(C19958b.f64576b, true);
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m29193b(int i10, List list, boolean z10) {
            C22876f.this.getClass();
            if (i10 != 0 && (i10 & 1) == 0) {
                C22876f c22876f = C22876f.this;
                c22876f.getClass();
                c22876f.f76265j.m27270c(new C22882l(c22876f.f76259c + '[' + i10 + "] onHeaders", c22876f, i10, list, z10), 0L);
                return;
            }
            C22876f c22876f2 = C22876f.this;
            synchronized (c22876f2) {
                C22888r c22888rM29185c = c22876f2.m29185c(i10);
                if (c22888rM29185c != null) {
                    Unit unit = Unit.f64582a;
                    c22888rM29185c.m29207i(C19958b.m26480v(list), z10);
                    return;
                }
                if (c22876f2.f76262f) {
                    return;
                }
                if (i10 <= c22876f2.f76260d) {
                    return;
                }
                if (i10 % 2 == c22876f2.f76261e % 2) {
                    return;
                }
                C22888r c22888r = new C22888r(i10, c22876f2, false, z10, C19958b.m26480v(list));
                c22876f2.f76260d = i10;
                c22876f2.f76258b.put(Integer.valueOf(i10), c22888r);
                c22876f2.f76263g.m27277e().m27270c(new C22878h(c22876f2.f76259c + '[' + i10 + "] onStream", c22876f2, c22888r), 0L);
            }
        }

        /* JADX INFO: renamed from: c */
        public final void m29194c(int i10, List list) {
            C22876f c22876f = C22876f.this;
            c22876f.getClass();
            synchronized (c22876f) {
                if (c22876f.f76257a0.contains(Integer.valueOf(i10))) {
                    c22876f.m29190l(i10, EnumC22872b.PROTOCOL_ERROR);
                    return;
                }
                c22876f.f76257a0.add(Integer.valueOf(i10));
                c22876f.f76265j.m27270c(new C22883m(c22876f.f76259c + '[' + i10 + "] onRequest", c22876f, i10, list), 0L);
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
        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() throws Throwable {
            Throwable th2;
            C22876f c22876f = C22876f.this;
            C22887q c22887q = this.f76278a;
            EnumC22872b enumC22872b = EnumC22872b.INTERNAL_ERROR;
            IOException iOException = null;
            try {
                try {
                    try {
                        if (!c22887q.m29195a(true, this)) {
                            throw new IOException("Required SETTINGS preface not received");
                        }
                        do {
                            try {
                            } catch (Throwable th3) {
                                th2 = th3;
                            }
                        } while (c22887q.m29195a(false, this));
                        EnumC22872b enumC22872b2 = EnumC22872b.NO_ERROR;
                        try {
                            enumC22872b = EnumC22872b.CANCEL;
                            c22876f.m29183a(enumC22872b2, enumC22872b, null);
                            this = enumC22872b2;
                        } catch (IOException e10) {
                            iOException = e10;
                            EnumC22872b enumC22872b3 = EnumC22872b.PROTOCOL_ERROR;
                            c22876f.m29183a(enumC22872b3, enumC22872b3, iOException);
                            this = enumC22872b3;
                        }
                        C19958b.m26462d(c22887q);
                        return Unit.f64582a;
                    } catch (Throwable th4) {
                        th2 = th4;
                    }
                } catch (IOException e11) {
                    iOException = e11;
                }
            } catch (Throwable th5) {
                th2 = th5;
            }
            this = enumC22872b;
            c22876f.m29183a(this, enumC22872b, iOException);
            C19958b.m26462d(c22887q);
            throw th2;
        }
    }

    /* JADX INFO: renamed from: qk.f$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends AbstractC20708a {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C22876f f76280e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ int f76281f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ EnumC22872b f76282g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, C22876f c22876f, int i10, EnumC22872b enumC22872b) {
            super(str, true);
            this.f76280e = c22876f;
            this.f76281f = i10;
            this.f76282g = enumC22872b;
        }

        @Override // mk.AbstractC20708a
        /* JADX INFO: renamed from: a */
        public final long mo26930a() {
            C22876f c22876f = this.f76280e;
            try {
                int i10 = this.f76281f;
                EnumC22872b statusCode = this.f76282g;
                c22876f.getClass();
                C19981l.m26525g(statusCode, "statusCode");
                c22876f.f76254Y.m29218k(i10, statusCode);
                return -1L;
            } catch (IOException e10) {
                c22876f.m29184b(e10);
                return -1L;
            }
        }
    }

    /* JADX INFO: renamed from: qk.f$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends AbstractC20708a {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C22876f f76283e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ int f76284f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ long f76285g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, C22876f c22876f, int i10, long j10) {
            super(str, true);
            this.f76283e = c22876f;
            this.f76284f = i10;
            this.f76285g = j10;
        }

        @Override // mk.AbstractC20708a
        /* JADX INFO: renamed from: a */
        public final long mo26930a() {
            C22876f c22876f = this.f76283e;
            try {
                c22876f.f76254Y.m29219l(this.f76284f, this.f76285g);
                return -1L;
            } catch (IOException e10) {
                c22876f.m29184b(e10);
                return -1L;
            }
        }
    }

    static {
        C22892v c22892v = new C22892v();
        c22892v.m29222c(7, 65535);
        c22892v.m29222c(5, C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK);
        f76244b0 = c22892v;
    }

    public C22876f(a aVar) {
        this.f76256a = aVar.f76275f;
        String str = aVar.f76272c;
        if (str == null) {
            C19981l.m26531m("connectionName");
            throw null;
        }
        this.f76259c = str;
        this.f76261e = 3;
        C20711d c20711d = aVar.f76270a;
        this.f76263g = c20711d;
        this.f76264h = c20711d.m27277e();
        this.f76265j = c20711d.m27277e();
        this.f76266k = c20711d.m27277e();
        this.f76267l = aVar.f76276g;
        C22892v c22892v = new C22892v();
        c22892v.m29222c(7, 16777216);
        this.f76247M = c22892v;
        C22892v c22892v2 = f76244b0;
        this.f76248Q = c22892v2;
        this.f76252W = c22892v2.m29220a();
        Socket socket = aVar.f76271b;
        if (socket == null) {
            C19981l.m26531m("socket");
            throw null;
        }
        this.f76253X = socket;
        C24727B c24727b = aVar.f76274e;
        if (c24727b == null) {
            C19981l.m26531m("sink");
            throw null;
        }
        this.f76254Y = new C22889s(c24727b);
        C24728C c24728c = aVar.f76273d;
        if (c24728c == null) {
            C19981l.m26531m("source");
            throw null;
        }
        this.f76255Z = new c(new C22887q(c24728c));
        this.f76257a0 = new LinkedHashSet();
    }

    /* JADX INFO: renamed from: a */
    public final void m29183a(EnumC22872b connectionCode, EnumC22872b streamCode, IOException iOException) {
        int i10;
        Object[] array;
        C19981l.m26525g(connectionCode, "connectionCode");
        C19981l.m26525g(streamCode, "streamCode");
        byte[] bArr = C19958b.f64575a;
        try {
            m29187i(connectionCode);
        } catch (IOException unused) {
        }
        synchronized (this) {
            try {
                if (this.f76258b.isEmpty()) {
                    array = null;
                } else {
                    array = this.f76258b.values().toArray(new C22888r[0]);
                    this.f76258b.clear();
                }
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C22888r[] c22888rArr = (C22888r[]) array;
        if (c22888rArr != null) {
            for (C22888r c22888r : c22888rArr) {
                try {
                    c22888r.m29201c(streamCode, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.f76254Y.close();
        } catch (IOException unused3) {
        }
        try {
            this.f76253X.close();
        } catch (IOException unused4) {
        }
        this.f76264h.m27272f();
        this.f76265j.m27272f();
        this.f76266k.m27272f();
    }

    /* JADX INFO: renamed from: b */
    public final void m29184b(IOException iOException) {
        EnumC22872b enumC22872b = EnumC22872b.PROTOCOL_ERROR;
        m29183a(enumC22872b, enumC22872b, iOException);
    }

    /* JADX INFO: renamed from: c */
    public final synchronized C22888r m29185c(int i10) {
        return (C22888r) this.f76258b.get(Integer.valueOf(i10));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        m29183a(EnumC22872b.NO_ERROR, EnumC22872b.CANCEL, null);
    }

    public final void flush() throws IOException {
        this.f76254Y.flush();
    }

    /* JADX INFO: renamed from: h */
    public final synchronized C22888r m29186h(int i10) {
        C22888r c22888r;
        c22888r = (C22888r) this.f76258b.remove(Integer.valueOf(i10));
        notifyAll();
        return c22888r;
    }

    /* JADX INFO: renamed from: i */
    public final void m29187i(EnumC22872b statusCode) throws IOException {
        C19981l.m26525g(statusCode, "statusCode");
        synchronized (this.f76254Y) {
            C19962D c19962d = new C19962D();
            synchronized (this) {
                if (this.f76262f) {
                    return;
                }
                this.f76262f = true;
                int i10 = this.f76260d;
                c19962d.f64585a = i10;
                Unit unit = Unit.f64582a;
                this.f76254Y.m29215h(i10, statusCode, C19958b.f64575a);
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final synchronized void m29188j(long j10) {
        long j11 = this.f76249T + j10;
        this.f76249T = j11;
        long j12 = j11 - this.f76250U;
        if (j12 >= this.f76247M.m29220a() / 2) {
            m29191m(0, j12);
            this.f76250U += j12;
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m29189k(int i10, boolean z10, C24742f c24742f, long j10) throws IOException {
        long j11;
        long j12;
        int iMin;
        long j13;
        if (j10 == 0) {
            this.f76254Y.m29213b(z10, i10, c24742f, 0);
            return;
        }
        while (j10 > 0) {
            synchronized (this) {
                while (true) {
                    try {
                        try {
                            j11 = this.f76251V;
                            j12 = this.f76252W;
                            if (j11 >= j12) {
                                if (!this.f76258b.containsKey(Integer.valueOf(i10))) {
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
                iMin = Math.min((int) Math.min(j10, j12 - j11), this.f76254Y.f76354c);
                j13 = iMin;
                this.f76251V += j13;
                Unit unit = Unit.f64582a;
            }
            j10 -= j13;
            this.f76254Y.m29213b(z10 && j10 == 0, i10, c24742f, iMin);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m29190l(int i10, EnumC22872b errorCode) {
        C19981l.m26525g(errorCode, "errorCode");
        this.f76264h.m27270c(new d(this.f76259c + '[' + i10 + "] writeSynReset", this, i10, errorCode), 0L);
    }

    /* JADX INFO: renamed from: m */
    public final void m29191m(int i10, long j10) {
        this.f76264h.m27270c(new e(this.f76259c + '[' + i10 + "] windowUpdate", this, i10, j10), 0L);
    }
}
