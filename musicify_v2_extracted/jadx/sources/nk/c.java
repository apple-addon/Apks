package nk;

import H.C1151a;
import java.io.IOException;
import java.net.ProtocolException;
import jk.D;
import jk.p;
import qk.w;
import wk.C6716f;
import wk.G;
import wk.I;
import wk.n;
import wk.v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f66157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p f66158b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f66159c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ok.d f66160d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f66161e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f66162f;

    /* JADX INFO: compiled from: MusicApp */
    public final class a extends wk.m {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f66163b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f66164c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f66165d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f66166e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ c f66167f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(c cVar, G delegate, long j10) {
            super(delegate);
            kotlin.jvm.internal.l.g(delegate, "delegate");
            this.f66167f = cVar;
            this.f66163b = j10;
        }

        public final <E extends IOException> E a(E e10) {
            if (this.f66164c) {
                return e10;
            }
            this.f66164c = true;
            return (E) this.f66167f.a(this.f66165d, false, true, e10);
        }

        @Override // wk.m, wk.G
        public final void a0(C6716f source, long j10) throws IOException {
            kotlin.jvm.internal.l.g(source, "source");
            if (this.f66166e) {
                throw new IllegalStateException("closed");
            }
            long j11 = this.f66163b;
            if (j11 != -1 && this.f66165d + j10 > j11) {
                StringBuilder sbG = C1151a.g(j11, "expected ", " bytes but received ");
                sbG.append(this.f66165d + j10);
                throw new ProtocolException(sbG.toString());
            }
            try {
                super.a0(source, j10);
                this.f66165d += j10;
            } catch (IOException e10) {
                throw a(e10);
            }
        }

        @Override // wk.m, wk.G, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            if (this.f66166e) {
                return;
            }
            this.f66166e = true;
            long j10 = this.f66163b;
            if (j10 != -1 && this.f66165d != j10) {
                throw new ProtocolException("unexpected end of stream");
            }
            try {
                super.close();
                a(null);
            } catch (IOException e10) {
                throw a(e10);
            }
        }

        @Override // wk.m, wk.G, java.io.Flushable
        public final void flush() throws IOException {
            try {
                super.flush();
            } catch (IOException e10) {
                throw a(e10);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b extends n {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f66168b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f66169c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f66170d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f66171e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f66172f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ c f66173g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(c cVar, I delegate, long j10) {
            super(delegate);
            kotlin.jvm.internal.l.g(delegate, "delegate");
            this.f66173g = cVar;
            this.f66168b = j10;
            this.f66170d = true;
            if (j10 == 0) {
                a(null);
            }
        }

        public final <E extends IOException> E a(E e10) {
            if (this.f66171e) {
                return e10;
            }
            this.f66171e = true;
            if (e10 == null && this.f66170d) {
                this.f66170d = false;
                c cVar = this.f66173g;
                cVar.f66158b.responseBodyStart(cVar.f66157a);
            }
            return (E) this.f66173g.a(this.f66169c, true, false, e10);
        }

        @Override // wk.n, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            if (this.f66172f) {
                return;
            }
            this.f66172f = true;
            try {
                super.close();
                a(null);
            } catch (IOException e10) {
                throw a(e10);
            }
        }

        @Override // wk.n, wk.I
        public final long m0(C6716f sink, long j10) throws IOException {
            kotlin.jvm.internal.l.g(sink, "sink");
            if (this.f66172f) {
                throw new IllegalStateException("closed");
            }
            try {
                long jM0 = this.f82436a.m0(sink, j10);
                if (this.f66170d) {
                    this.f66170d = false;
                    c cVar = this.f66173g;
                    cVar.f66158b.responseBodyStart(cVar.f66157a);
                }
                if (jM0 == -1) {
                    a(null);
                    return -1L;
                }
                long j11 = this.f66169c + jM0;
                long j12 = this.f66168b;
                if (j12 == -1 || j11 <= j12) {
                    this.f66169c = j11;
                    if (j11 == j12) {
                        a(null);
                    }
                    return jM0;
                }
                throw new ProtocolException("expected " + j12 + " bytes but received " + j11);
            } catch (IOException e10) {
                throw a(e10);
            }
        }
    }

    public c(e call, p eventListener, d finder, ok.d dVar) {
        kotlin.jvm.internal.l.g(call, "call");
        kotlin.jvm.internal.l.g(eventListener, "eventListener");
        kotlin.jvm.internal.l.g(finder, "finder");
        this.f66157a = call;
        this.f66158b = eventListener;
        this.f66159c = finder;
        this.f66160d = dVar;
        this.f66162f = dVar.b();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final <E extends IOException> E a(long j10, boolean z10, boolean z11, E e10) {
        if (e10 != null) {
            d(e10);
        }
        p pVar = this.f66158b;
        e eVar = this.f66157a;
        if (z11) {
            if (e10 != null) {
                pVar.requestFailed(eVar, e10);
            } else {
                pVar.requestBodyEnd(eVar, j10);
            }
        }
        if (z10) {
            if (e10 != null) {
                pVar.responseFailed(eVar, e10);
            } else {
                pVar.responseBodyEnd(eVar, j10);
            }
        }
        return (E) eVar.g(this, z11, z10, e10);
    }

    public final ok.g b(D d10) throws IOException {
        ok.d dVar = this.f66160d;
        try {
            String strB = D.b("Content-Type", d10);
            long jH = dVar.h(d10);
            return new ok.g(strB, jH, v.b(new b(this, dVar.c(d10), jH)));
        } catch (IOException e10) {
            this.f66158b.responseFailed(this.f66157a, e10);
            d(e10);
            throw e10;
        }
    }

    public final D.a c(boolean z10) throws IOException {
        try {
            D.a aVarF = this.f66160d.f(z10);
            if (aVarF != null) {
                aVarF.f61316m = this;
            }
            return aVarF;
        } catch (IOException e10) {
            this.f66158b.responseFailed(this.f66157a, e10);
            d(e10);
            throw e10;
        }
    }

    public final void d(IOException iOException) {
        this.f66161e = true;
        this.f66159c.c(iOException);
        g gVarB = this.f66160d.b();
        e call = this.f66157a;
        synchronized (gVarB) {
            try {
                kotlin.jvm.internal.l.g(call, "call");
                if (!(iOException instanceof w)) {
                    if (!(gVarB.f66209g != null) || (iOException instanceof qk.a)) {
                        gVarB.f66212j = true;
                        if (gVarB.f66214m == 0) {
                            g.d(call.f66187a, gVarB.f66204b, iOException);
                            gVarB.l++;
                        }
                    }
                } else if (((w) iOException).f74648a == qk.b.REFUSED_STREAM) {
                    int i10 = gVarB.f66215n + 1;
                    gVarB.f66215n = i10;
                    if (i10 > 1) {
                        gVarB.f66212j = true;
                        gVarB.l++;
                    }
                } else if (((w) iOException).f74648a != qk.b.CANCEL || !call.f66184H) {
                    gVarB.f66212j = true;
                    gVarB.l++;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
