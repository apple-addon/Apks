package p515Yi;

import java.io.IOException;
import p626ej.AbstractC18313a;
import p626ej.AbstractC18314b;
import p626ej.AbstractC18315c;
import p626ej.AbstractC18320h;
import p626ej.C18316d;
import p626ej.C18317e;
import p626ej.C18318f;
import p626ej.C18322j;
import p626ej.C18325m;
import p626ej.C18327o;
import p626ej.C18334v;
import p626ej.InterfaceC18326n;
import p626ej.InterfaceC18328p;
import p626ej.InterfaceC18329q;

/* JADX INFO: renamed from: Yi.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8010o extends AbstractC18320h implements InterfaceC18329q {

    /* JADX INFO: renamed from: e */
    public static final C8010o f27657e;

    /* JADX INFO: renamed from: f */
    public static final a f27658f = new a();

    /* JADX INFO: renamed from: a */
    public final AbstractC18315c f27659a;

    /* JADX INFO: renamed from: b */
    public InterfaceC18326n f27660b;

    /* JADX INFO: renamed from: c */
    public byte f27661c;

    /* JADX INFO: renamed from: d */
    public int f27662d;

    /* JADX INFO: renamed from: Yi.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends AbstractC18314b<C8010o> {
        @Override // p626ej.InterfaceC18330r
        /* JADX INFO: renamed from: a */
        public final Object mo10460a(C18316d c18316d, C18318f c18318f) throws C18322j {
            return new C8010o(c18316d);
        }
    }

    /* JADX INFO: renamed from: Yi.o$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC18320h.b<C8010o, b> implements InterfaceC18329q {

        /* JADX INFO: renamed from: b */
        public int f27663b;

        /* JADX INFO: renamed from: c */
        public InterfaceC18326n f27664c = C18325m.f58921b;

        @Override // p626ej.AbstractC18313a.a
        /* JADX INFO: renamed from: b */
        public final /* bridge */ /* synthetic */ AbstractC18313a.a mo10463d0(C18316d c18316d, C18318f c18318f) throws Throwable {
            m10516h(c18316d, c18318f);
            return this;
        }

        @Override // p626ej.InterfaceC18328p.a
        public final InterfaceC18328p build() {
            C8010o c8010oM10514f = m10514f();
            if (c8010oM10514f.isInitialized()) {
                return c8010oM10514f;
            }
            throw new C18334v();
        }

        @Override // p626ej.AbstractC18320h.b
        /* JADX INFO: renamed from: c */
        public final AbstractC18320h.b clone() {
            b bVar = new b();
            bVar.m10515g(m10514f());
            return bVar;
        }

        @Override // p626ej.AbstractC18320h.b
        public final Object clone() throws CloneNotSupportedException {
            b bVar = new b();
            bVar.m10515g(m10514f());
            return bVar;
        }

        @Override // p626ej.AbstractC18313a.a, p626ej.InterfaceC18328p.a
        /* JADX INFO: renamed from: d0 */
        public final /* bridge */ /* synthetic */ InterfaceC18328p.a mo10463d0(C18316d c18316d, C18318f c18318f) throws Throwable {
            m10516h(c18316d, c18318f);
            return this;
        }

        @Override // p626ej.AbstractC18320h.b
        /* JADX INFO: renamed from: e */
        public final /* bridge */ /* synthetic */ AbstractC18320h.b mo10464e(AbstractC18320h abstractC18320h) {
            m10515g((C8010o) abstractC18320h);
            return this;
        }

        /* JADX INFO: renamed from: f */
        public final C8010o m10514f() {
            C8010o c8010o = new C8010o(this);
            if ((this.f27663b & 1) == 1) {
                this.f27664c = this.f27664c.mo24434o();
                this.f27663b &= -2;
            }
            c8010o.f27660b = this.f27664c;
            return c8010o;
        }

        /* JADX INFO: renamed from: g */
        public final void m10515g(C8010o c8010o) {
            if (c8010o == C8010o.f27657e) {
                return;
            }
            if (!c8010o.f27660b.isEmpty()) {
                if (this.f27664c.isEmpty()) {
                    this.f27664c = c8010o.f27660b;
                    this.f27663b &= -2;
                } else {
                    if ((this.f27663b & 1) != 1) {
                        this.f27664c = new C18325m(this.f27664c);
                        this.f27663b |= 1;
                    }
                    this.f27664c.addAll(c8010o.f27660b);
                }
            }
            this.f58902a = this.f58902a.m24345e(c8010o.f27659a);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x001b  */
        /* JADX INFO: renamed from: h */
        public final void m10516h(C18316d c18316d, C18318f c18318f) throws Throwable {
            C8010o c8010o = null;
            try {
                try {
                    C8010o.f27658f.getClass();
                    m10515g(new C8010o(c18316d));
                } catch (C18322j e10) {
                    C8010o c8010o2 = (C8010o) e10.f58917a;
                    try {
                        throw e10;
                    } catch (Throwable th2) {
                        th = th2;
                        c8010o = c8010o2;
                        if (c8010o != null) {
                            m10515g(c8010o);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (c8010o != null) {
                    m10515g(c8010o);
                }
                throw th;
            }
        }
    }

    static {
        C8010o c8010o = new C8010o();
        f27657e = c8010o;
        c8010o.f27660b = C18325m.f58921b;
    }

    public C8010o(b bVar) {
        this.f27661c = (byte) -1;
        this.f27662d = -1;
        this.f27659a = bVar.f58902a;
    }

    @Override // p626ej.InterfaceC18328p
    /* JADX INFO: renamed from: a */
    public final void mo10459a(C18317e c18317e) throws IOException {
        getSerializedSize();
        for (int i10 = 0; i10 < this.f27660b.size(); i10++) {
            AbstractC18315c abstractC18315cMo24435t = this.f27660b.mo24435t(i10);
            c18317e.m24398x(1, 2);
            c18317e.m24396v(abstractC18315cMo24435t.size());
            c18317e.m24392r(abstractC18315cMo24435t);
        }
        c18317e.m24392r(this.f27659a);
    }

    @Override // p626ej.InterfaceC18328p
    public final int getSerializedSize() {
        int i10 = this.f27662d;
        if (i10 != -1) {
            return i10;
        }
        int size = 0;
        for (int i11 = 0; i11 < this.f27660b.size(); i11++) {
            AbstractC18315c abstractC18315cMo24435t = this.f27660b.mo24435t(i11);
            size += abstractC18315cMo24435t.size() + C18317e.m24380f(abstractC18315cMo24435t.size());
        }
        int size2 = this.f27659a.size() + this.f27660b.size() + size;
        this.f27662d = size2;
        return size2;
    }

    @Override // p626ej.InterfaceC18329q
    public final boolean isInitialized() {
        byte b10 = this.f27661c;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        this.f27661c = (byte) 1;
        return true;
    }

    @Override // p626ej.InterfaceC18328p
    public final InterfaceC18328p.a newBuilderForType() {
        return new b();
    }

    @Override // p626ej.InterfaceC18328p
    public final InterfaceC18328p.a toBuilder() {
        b bVar = new b();
        bVar.m10515g(this);
        return bVar;
    }

    public C8010o() {
        this.f27661c = (byte) -1;
        this.f27662d = -1;
        this.f27659a = AbstractC18315c.f58871a;
    }

    public C8010o(C18316d c18316d) throws C18322j {
        this.f27661c = (byte) -1;
        this.f27662d = -1;
        this.f27660b = C18325m.f58921b;
        AbstractC18315c.b bVar = new AbstractC18315c.b();
        C18317e c18317eM24383j = C18317e.m24383j(bVar, 1);
        boolean z10 = false;
        boolean z11 = false;
        while (!z10) {
            try {
                try {
                    int iM24369n = c18316d.m24369n();
                    if (iM24369n != 0) {
                        if (iM24369n != 10) {
                            if (!c18316d.m24372q(iM24369n, c18317eM24383j)) {
                            }
                        } else {
                            C18327o c18327oM24360e = c18316d.m24360e();
                            if (!z11) {
                                this.f27660b = new C18325m();
                                z11 = true;
                            }
                            this.f27660b.mo24432A0(c18327oM24360e);
                        }
                    }
                    z10 = true;
                } catch (C18322j e10) {
                    e10.f58917a = this;
                    throw e10;
                } catch (IOException e11) {
                    C18322j c18322j = new C18322j(e11.getMessage());
                    c18322j.f58917a = this;
                    throw c18322j;
                }
            } catch (Throwable th2) {
                if (z11) {
                    this.f27660b = this.f27660b.mo24434o();
                }
                try {
                    c18317eM24383j.m24384i();
                } catch (IOException unused) {
                } finally {
                    this.f27659a = bVar.m24355c();
                }
                throw th2;
            }
        }
        if (z11) {
            this.f27660b = this.f27660b.mo24434o();
        }
        try {
            c18317eM24383j.m24384i();
        } catch (IOException unused2) {
        } finally {
            this.f27659a = bVar.m24355c();
        }
    }
}
