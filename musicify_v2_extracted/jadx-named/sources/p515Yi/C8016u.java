package p515Yi;

import java.io.IOException;
import p626ej.AbstractC18313a;
import p626ej.AbstractC18314b;
import p626ej.AbstractC18315c;
import p626ej.AbstractC18320h;
import p626ej.C18316d;
import p626ej.C18317e;
import p626ej.C18318f;
import p626ej.C18321i;
import p626ej.C18322j;
import p626ej.C18334v;
import p626ej.InterfaceC18328p;
import p626ej.InterfaceC18329q;

/* JADX INFO: renamed from: Yi.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8016u extends AbstractC18320h implements InterfaceC18329q {

    /* JADX INFO: renamed from: l */
    public static final C8016u f27790l;

    /* JADX INFO: renamed from: x */
    public static final a f27791x = new a();

    /* JADX INFO: renamed from: a */
    public final AbstractC18315c f27792a;

    /* JADX INFO: renamed from: b */
    public int f27793b;

    /* JADX INFO: renamed from: c */
    public int f27794c;

    /* JADX INFO: renamed from: d */
    public int f27795d;

    /* JADX INFO: renamed from: e */
    public c f27796e;

    /* JADX INFO: renamed from: f */
    public int f27797f;

    /* JADX INFO: renamed from: g */
    public int f27798g;

    /* JADX INFO: renamed from: h */
    public d f27799h;

    /* JADX INFO: renamed from: j */
    public byte f27800j;

    /* JADX INFO: renamed from: k */
    public int f27801k;

    /* JADX INFO: renamed from: Yi.u$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends AbstractC18314b<C8016u> {
        @Override // p626ej.InterfaceC18330r
        /* JADX INFO: renamed from: a */
        public final Object mo10460a(C18316d c18316d, C18318f c18318f) throws C18322j {
            return new C8016u(c18316d);
        }
    }

    /* JADX INFO: renamed from: Yi.u$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC18320h.b<C8016u, b> implements InterfaceC18329q {

        /* JADX INFO: renamed from: b */
        public int f27802b;

        /* JADX INFO: renamed from: c */
        public int f27803c;

        /* JADX INFO: renamed from: d */
        public int f27804d;

        /* JADX INFO: renamed from: f */
        public int f27806f;

        /* JADX INFO: renamed from: g */
        public int f27807g;

        /* JADX INFO: renamed from: e */
        public c f27805e = c.ERROR;

        /* JADX INFO: renamed from: h */
        public d f27808h = d.LANGUAGE_VERSION;

        @Override // p626ej.AbstractC18313a.a
        /* JADX INFO: renamed from: b */
        public final /* bridge */ /* synthetic */ AbstractC18313a.a mo10463d0(C18316d c18316d, C18318f c18318f) throws Throwable {
            m10542h(c18316d, c18318f);
            return this;
        }

        @Override // p626ej.InterfaceC18328p.a
        public final InterfaceC18328p build() {
            C8016u c8016uM10540f = m10540f();
            if (c8016uM10540f.isInitialized()) {
                return c8016uM10540f;
            }
            throw new C18334v();
        }

        @Override // p626ej.AbstractC18320h.b
        /* JADX INFO: renamed from: c */
        public final AbstractC18320h.b clone() {
            b bVar = new b();
            bVar.m10541g(m10540f());
            return bVar;
        }

        @Override // p626ej.AbstractC18320h.b
        public final Object clone() throws CloneNotSupportedException {
            b bVar = new b();
            bVar.m10541g(m10540f());
            return bVar;
        }

        @Override // p626ej.AbstractC18313a.a, p626ej.InterfaceC18328p.a
        /* JADX INFO: renamed from: d0 */
        public final /* bridge */ /* synthetic */ InterfaceC18328p.a mo10463d0(C18316d c18316d, C18318f c18318f) throws Throwable {
            m10542h(c18316d, c18318f);
            return this;
        }

        @Override // p626ej.AbstractC18320h.b
        /* JADX INFO: renamed from: e */
        public final /* bridge */ /* synthetic */ AbstractC18320h.b mo10464e(AbstractC18320h abstractC18320h) {
            m10541g((C8016u) abstractC18320h);
            return this;
        }

        /* JADX INFO: renamed from: f */
        public final C8016u m10540f() {
            C8016u c8016u = new C8016u(this);
            int i10 = this.f27802b;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            c8016u.f27794c = this.f27803c;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            c8016u.f27795d = this.f27804d;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            c8016u.f27796e = this.f27805e;
            if ((i10 & 8) == 8) {
                i11 |= 8;
            }
            c8016u.f27797f = this.f27806f;
            if ((i10 & 16) == 16) {
                i11 |= 16;
            }
            c8016u.f27798g = this.f27807g;
            if ((i10 & 32) == 32) {
                i11 |= 32;
            }
            c8016u.f27799h = this.f27808h;
            c8016u.f27793b = i11;
            return c8016u;
        }

        /* JADX INFO: renamed from: g */
        public final void m10541g(C8016u c8016u) {
            if (c8016u == C8016u.f27790l) {
                return;
            }
            int i10 = c8016u.f27793b;
            if ((i10 & 1) == 1) {
                int i11 = c8016u.f27794c;
                this.f27802b = 1 | this.f27802b;
                this.f27803c = i11;
            }
            if ((i10 & 2) == 2) {
                int i12 = c8016u.f27795d;
                this.f27802b = 2 | this.f27802b;
                this.f27804d = i12;
            }
            if ((i10 & 4) == 4) {
                c cVar = c8016u.f27796e;
                cVar.getClass();
                this.f27802b = 4 | this.f27802b;
                this.f27805e = cVar;
            }
            int i13 = c8016u.f27793b;
            if ((i13 & 8) == 8) {
                int i14 = c8016u.f27797f;
                this.f27802b = 8 | this.f27802b;
                this.f27806f = i14;
            }
            if ((i13 & 16) == 16) {
                int i15 = c8016u.f27798g;
                this.f27802b = 16 | this.f27802b;
                this.f27807g = i15;
            }
            if ((i13 & 32) == 32) {
                d dVar = c8016u.f27799h;
                dVar.getClass();
                this.f27802b = 32 | this.f27802b;
                this.f27808h = dVar;
            }
            this.f58902a = this.f58902a.m24345e(c8016u.f27792a);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x001b  */
        /* JADX INFO: renamed from: h */
        public final void m10542h(C18316d c18316d, C18318f c18318f) throws Throwable {
            C8016u c8016u = null;
            try {
                try {
                    C8016u.f27791x.getClass();
                    m10541g(new C8016u(c18316d));
                } catch (C18322j e10) {
                    C8016u c8016u2 = (C8016u) e10.f58917a;
                    try {
                        throw e10;
                    } catch (Throwable th2) {
                        th = th2;
                        c8016u = c8016u2;
                        if (c8016u != null) {
                            m10541g(c8016u);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (c8016u != null) {
                    m10541g(c8016u);
                }
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: Yi.u$c */
    /* JADX INFO: compiled from: MusicApp */
    public enum c implements C18321i.a {
        WARNING(0),
        ERROR(1),
        HIDDEN(2);

        private static C18321i.b<c> internalValueMap = new a();
        private final int value;

        /* JADX INFO: renamed from: Yi.u$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public static class a implements C18321i.b<c> {
        }

        c(int i10) {
            this.value = i10;
        }

        @Override // p626ej.C18321i.a
        public final int getNumber() {
            return this.value;
        }
    }

    /* JADX INFO: renamed from: Yi.u$d */
    /* JADX INFO: compiled from: MusicApp */
    public enum d implements C18321i.a {
        LANGUAGE_VERSION(0),
        COMPILER_VERSION(1),
        API_VERSION(2);

        private static C18321i.b<d> internalValueMap = new a();
        private final int value;

        /* JADX INFO: renamed from: Yi.u$d$a */
        /* JADX INFO: compiled from: MusicApp */
        public static class a implements C18321i.b<d> {
        }

        d(int i10) {
            this.value = i10;
        }

        @Override // p626ej.C18321i.a
        public final int getNumber() {
            return this.value;
        }
    }

    static {
        C8016u c8016u = new C8016u();
        f27790l = c8016u;
        c8016u.f27794c = 0;
        c8016u.f27795d = 0;
        c8016u.f27796e = c.ERROR;
        c8016u.f27797f = 0;
        c8016u.f27798g = 0;
        c8016u.f27799h = d.LANGUAGE_VERSION;
    }

    public C8016u(b bVar) {
        this.f27800j = (byte) -1;
        this.f27801k = -1;
        this.f27792a = bVar.f58902a;
    }

    @Override // p626ej.InterfaceC18328p
    /* JADX INFO: renamed from: a */
    public final void mo10459a(C18317e c18317e) throws IOException {
        getSerializedSize();
        if ((this.f27793b & 1) == 1) {
            c18317e.m24387m(1, this.f27794c);
        }
        if ((this.f27793b & 2) == 2) {
            c18317e.m24387m(2, this.f27795d);
        }
        if ((this.f27793b & 4) == 4) {
            c18317e.m24386l(3, this.f27796e.getNumber());
        }
        if ((this.f27793b & 8) == 8) {
            c18317e.m24387m(4, this.f27797f);
        }
        if ((this.f27793b & 16) == 16) {
            c18317e.m24387m(5, this.f27798g);
        }
        if ((this.f27793b & 32) == 32) {
            c18317e.m24386l(6, this.f27799h.getNumber());
        }
        c18317e.m24392r(this.f27792a);
    }

    @Override // p626ej.InterfaceC18328p
    public final int getSerializedSize() {
        int i10 = this.f27801k;
        if (i10 != -1) {
            return i10;
        }
        int iM24376b = (this.f27793b & 1) == 1 ? C18317e.m24376b(1, this.f27794c) : 0;
        if ((this.f27793b & 2) == 2) {
            iM24376b += C18317e.m24376b(2, this.f27795d);
        }
        if ((this.f27793b & 4) == 4) {
            iM24376b += C18317e.m24375a(3, this.f27796e.getNumber());
        }
        if ((this.f27793b & 8) == 8) {
            iM24376b += C18317e.m24376b(4, this.f27797f);
        }
        if ((this.f27793b & 16) == 16) {
            iM24376b += C18317e.m24376b(5, this.f27798g);
        }
        if ((this.f27793b & 32) == 32) {
            iM24376b += C18317e.m24375a(6, this.f27799h.getNumber());
        }
        int size = this.f27792a.size() + iM24376b;
        this.f27801k = size;
        return size;
    }

    @Override // p626ej.InterfaceC18329q
    public final boolean isInitialized() {
        byte b10 = this.f27800j;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        this.f27800j = (byte) 1;
        return true;
    }

    @Override // p626ej.InterfaceC18328p
    public final InterfaceC18328p.a newBuilderForType() {
        return new b();
    }

    @Override // p626ej.InterfaceC18328p
    public final InterfaceC18328p.a toBuilder() {
        b bVar = new b();
        bVar.m10541g(this);
        return bVar;
    }

    public C8016u() {
        this.f27800j = (byte) -1;
        this.f27801k = -1;
        this.f27792a = AbstractC18315c.f58871a;
    }

    public C8016u(C18316d c18316d) throws C18322j {
        this.f27800j = (byte) -1;
        this.f27801k = -1;
        boolean z10 = false;
        this.f27794c = 0;
        this.f27795d = 0;
        this.f27796e = c.ERROR;
        this.f27797f = 0;
        this.f27798g = 0;
        this.f27799h = d.LANGUAGE_VERSION;
        AbstractC18315c.b bVar = new AbstractC18315c.b();
        C18317e c18317eM24383j = C18317e.m24383j(bVar, 1);
        while (!z10) {
            try {
                try {
                    try {
                        int iM24369n = c18316d.m24369n();
                        if (iM24369n != 0) {
                            if (iM24369n == 8) {
                                this.f27793b |= 1;
                                this.f27794c = c18316d.m24366k();
                            } else if (iM24369n != 16) {
                                d dVar = null;
                                c cVar = null;
                                if (iM24369n == 24) {
                                    int iM24366k = c18316d.m24366k();
                                    if (iM24366k == 0) {
                                        cVar = c.WARNING;
                                    } else if (iM24366k == 1) {
                                        cVar = c.ERROR;
                                    } else if (iM24366k == 2) {
                                        cVar = c.HIDDEN;
                                    }
                                    if (cVar == null) {
                                        c18317eM24383j.m24396v(iM24369n);
                                        c18317eM24383j.m24396v(iM24366k);
                                    } else {
                                        this.f27793b |= 4;
                                        this.f27796e = cVar;
                                    }
                                } else if (iM24369n == 32) {
                                    this.f27793b |= 8;
                                    this.f27797f = c18316d.m24366k();
                                } else if (iM24369n == 40) {
                                    this.f27793b |= 16;
                                    this.f27798g = c18316d.m24366k();
                                } else if (iM24369n != 48) {
                                    if (!c18316d.m24372q(iM24369n, c18317eM24383j)) {
                                    }
                                } else {
                                    int iM24366k2 = c18316d.m24366k();
                                    if (iM24366k2 == 0) {
                                        dVar = d.LANGUAGE_VERSION;
                                    } else if (iM24366k2 == 1) {
                                        dVar = d.COMPILER_VERSION;
                                    } else if (iM24366k2 == 2) {
                                        dVar = d.API_VERSION;
                                    }
                                    if (dVar == null) {
                                        c18317eM24383j.m24396v(iM24369n);
                                        c18317eM24383j.m24396v(iM24366k2);
                                    } else {
                                        this.f27793b |= 32;
                                        this.f27799h = dVar;
                                    }
                                }
                            } else {
                                this.f27793b |= 2;
                                this.f27795d = c18316d.m24366k();
                            }
                        }
                        z10 = true;
                    } catch (C18322j e10) {
                        e10.f58917a = this;
                        throw e10;
                    }
                } catch (IOException e11) {
                    C18322j c18322j = new C18322j(e11.getMessage());
                    c18322j.f58917a = this;
                    throw c18322j;
                }
            } catch (Throwable th2) {
                try {
                    c18317eM24383j.m24384i();
                } catch (IOException unused) {
                } finally {
                    this.f27792a = bVar.m24355c();
                }
                throw th2;
            }
        }
        try {
            c18317eM24383j.m24384i();
        } catch (IOException unused2) {
        } finally {
            this.f27792a = bVar.m24355c();
        }
    }
}
