package p783nk;

import java.io.IOException;
import java.net.ProtocolException;
import kotlin.jvm.internal.C19981l;
import p150H.C1787a;
import p721jk.AbstractC19595p;
import p721jk.C19575D;
import p805ok.C21260g;
import p805ok.InterfaceC21257d;
import p839qk.C22871a;
import p839qk.C22893w;
import p839qk.EnumC22872b;
import p939wk.AbstractC24749m;
import p939wk.AbstractC24750n;
import p939wk.C24742f;
import p939wk.C24758v;
import p939wk.InterfaceC24732G;
import p939wk.InterfaceC24734I;

/* JADX INFO: renamed from: nk.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20911c {

    /* JADX INFO: renamed from: a */
    public final C20913e f67818a;

    /* JADX INFO: renamed from: b */
    public final AbstractC19595p f67819b;

    /* JADX INFO: renamed from: c */
    public final C20912d f67820c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC21257d f67821d;

    /* JADX INFO: renamed from: e */
    public boolean f67822e;

    /* JADX INFO: renamed from: f */
    public final C20915g f67823f;

    /* JADX INFO: renamed from: nk.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a extends AbstractC24749m {

        /* JADX INFO: renamed from: b */
        public final long f67824b;

        /* JADX INFO: renamed from: c */
        public boolean f67825c;

        /* JADX INFO: renamed from: d */
        public long f67826d;

        /* JADX INFO: renamed from: e */
        public boolean f67827e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ C20911c f67828f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C20911c c20911c, InterfaceC24732G delegate, long j10) {
            super(delegate);
            C19981l.m26525g(delegate, "delegate");
            this.f67828f = c20911c;
            this.f67824b = j10;
        }

        /* JADX INFO: renamed from: a */
        public final <E extends IOException> E m27471a(E e10) {
            if (this.f67825c) {
                return e10;
            }
            this.f67825c = true;
            return (E) this.f67828f.m27467a(this.f67826d, false, true, e10);
        }

        @Override // p939wk.AbstractC24749m, p939wk.InterfaceC24732G
        /* JADX INFO: renamed from: a0 */
        public final void mo10959a0(C24742f source, long j10) throws IOException {
            C19981l.m26525g(source, "source");
            if (this.f67827e) {
                throw new IllegalStateException("closed");
            }
            long j11 = this.f67824b;
            if (j11 != -1 && this.f67826d + j10 > j11) {
                StringBuilder sbM3021g = C1787a.m3021g(j11, "expected ", " bytes but received ");
                sbM3021g.append(this.f67826d + j10);
                throw new ProtocolException(sbM3021g.toString());
            }
            try {
                super.mo10959a0(source, j10);
                this.f67826d += j10;
            } catch (IOException e10) {
                throw m27471a(e10);
            }
        }

        @Override // p939wk.AbstractC24749m, p939wk.InterfaceC24732G, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            if (this.f67827e) {
                return;
            }
            this.f67827e = true;
            long j10 = this.f67824b;
            if (j10 != -1 && this.f67826d != j10) {
                throw new ProtocolException("unexpected end of stream");
            }
            try {
                super.close();
                m27471a(null);
            } catch (IOException e10) {
                throw m27471a(e10);
            }
        }

        @Override // p939wk.AbstractC24749m, p939wk.InterfaceC24732G, java.io.Flushable
        public final void flush() throws IOException {
            try {
                super.flush();
            } catch (IOException e10) {
                throw m27471a(e10);
            }
        }
    }

    /* JADX INFO: renamed from: nk.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class b extends AbstractC24750n {

        /* JADX INFO: renamed from: b */
        public final long f67829b;

        /* JADX INFO: renamed from: c */
        public long f67830c;

        /* JADX INFO: renamed from: d */
        public boolean f67831d;

        /* JADX INFO: renamed from: e */
        public boolean f67832e;

        /* JADX INFO: renamed from: f */
        public boolean f67833f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ C20911c f67834g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C20911c c20911c, InterfaceC24734I delegate, long j10) {
            super(delegate);
            C19981l.m26525g(delegate, "delegate");
            this.f67834g = c20911c;
            this.f67829b = j10;
            this.f67831d = true;
            if (j10 == 0) {
                m27472a(null);
            }
        }

        /* JADX INFO: renamed from: a */
        public final <E extends IOException> E m27472a(E e10) {
            if (this.f67832e) {
                return e10;
            }
            this.f67832e = true;
            if (e10 == null && this.f67831d) {
                this.f67831d = false;
                C20911c c20911c = this.f67834g;
                c20911c.f67819b.responseBodyStart(c20911c.f67818a);
            }
            return (E) this.f67834g.m27467a(this.f67830c, true, false, e10);
        }

        @Override // p939wk.AbstractC24750n, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            if (this.f67833f) {
                return;
            }
            this.f67833f = true;
            try {
                super.close();
                m27472a(null);
            } catch (IOException e10) {
                throw m27472a(e10);
            }
        }

        @Override // p939wk.AbstractC24750n, p939wk.InterfaceC24734I
        /* JADX INFO: renamed from: m0 */
        public final long mo395m0(C24742f sink, long j10) throws IOException {
            C19981l.m26525g(sink, "sink");
            if (this.f67833f) {
                throw new IllegalStateException("closed");
            }
            try {
                long jMo395m0 = this.f84281a.mo395m0(sink, j10);
                if (this.f67831d) {
                    this.f67831d = false;
                    C20911c c20911c = this.f67834g;
                    c20911c.f67819b.responseBodyStart(c20911c.f67818a);
                }
                if (jMo395m0 == -1) {
                    m27472a(null);
                    return -1L;
                }
                long j11 = this.f67830c + jMo395m0;
                long j12 = this.f67829b;
                if (j12 == -1 || j11 <= j12) {
                    this.f67830c = j11;
                    if (j11 == j12) {
                        m27472a(null);
                    }
                    return jMo395m0;
                }
                throw new ProtocolException("expected " + j12 + " bytes but received " + j11);
            } catch (IOException e10) {
                throw m27472a(e10);
            }
        }
    }

    public C20911c(C20913e call, AbstractC19595p eventListener, C20912d finder, InterfaceC21257d interfaceC21257d) {
        C19981l.m26525g(call, "call");
        C19981l.m26525g(eventListener, "eventListener");
        C19981l.m26525g(finder, "finder");
        this.f67818a = call;
        this.f67819b = eventListener;
        this.f67820c = finder;
        this.f67821d = interfaceC21257d;
        this.f67823f = interfaceC21257d.mo28027b();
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
    /* JADX INFO: renamed from: a */
    public final <E extends IOException> E m27467a(long j10, boolean z10, boolean z11, E e10) {
        if (e10 != null) {
            m27470d(e10);
        }
        AbstractC19595p abstractC19595p = this.f67819b;
        C20913e c20913e = this.f67818a;
        if (z11) {
            if (e10 != null) {
                abstractC19595p.requestFailed(c20913e, e10);
            } else {
                abstractC19595p.requestBodyEnd(c20913e, j10);
            }
        }
        if (z10) {
            if (e10 != null) {
                abstractC19595p.responseFailed(c20913e, e10);
            } else {
                abstractC19595p.responseBodyEnd(c20913e, j10);
            }
        }
        return (E) c20913e.m27481g(this, z11, z10, e10);
    }

    /* JADX INFO: renamed from: b */
    public final C21260g m27468b(C19575D c19575d) throws IOException {
        InterfaceC21257d interfaceC21257d = this.f67821d;
        try {
            String strM25973b = C19575D.m25973b("Content-Type", c19575d);
            long jMo28033h = interfaceC21257d.mo28033h(c19575d);
            return new C21260g(strM25973b, jMo28033h, C24758v.m30835b(new b(this, interfaceC21257d.mo28028c(c19575d), jMo28033h)));
        } catch (IOException e10) {
            this.f67819b.responseFailed(this.f67818a, e10);
            m27470d(e10);
            throw e10;
        }
    }

    /* JADX INFO: renamed from: c */
    public final C19575D.a m27469c(boolean z10) throws IOException {
        try {
            C19575D.a aVarMo28031f = this.f67821d.mo28031f(z10);
            if (aVarMo28031f != null) {
                aVarMo28031f.f62907m = this;
            }
            return aVarMo28031f;
        } catch (IOException e10) {
            this.f67819b.responseFailed(this.f67818a, e10);
            m27470d(e10);
            throw e10;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m27470d(IOException iOException) {
        this.f67822e = true;
        this.f67820c.m27475c(iOException);
        C20915g c20915gMo28027b = this.f67821d.mo28027b();
        C20913e call = this.f67818a;
        synchronized (c20915gMo28027b) {
            try {
                C19981l.m26525g(call, "call");
                if (!(iOException instanceof C22893w)) {
                    if (!(c20915gMo28027b.f67871g != null) || (iOException instanceof C22871a)) {
                        c20915gMo28027b.f67874j = true;
                        if (c20915gMo28027b.f67877m == 0) {
                            C20915g.m27485d(call.f67848a, c20915gMo28027b.f67866b, iOException);
                            c20915gMo28027b.f67876l++;
                        }
                    }
                } else if (((C22893w) iOException).f76366a == EnumC22872b.REFUSED_STREAM) {
                    int i10 = c20915gMo28027b.f67878n + 1;
                    c20915gMo28027b.f67878n = i10;
                    if (i10 > 1) {
                        c20915gMo28027b.f67874j = true;
                        c20915gMo28027b.f67876l++;
                    }
                } else if (((C22893w) iOException).f76366a != EnumC22872b.CANCEL || !call.f67845H) {
                    c20915gMo28027b.f67874j = true;
                    c20915gMo28027b.f67876l++;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
