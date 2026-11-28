package p515Yi;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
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

/* JADX INFO: renamed from: Yi.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8000e extends AbstractC18320h implements InterfaceC18329q {

    /* JADX INFO: renamed from: j */
    public static final C8000e f27487j;

    /* JADX INFO: renamed from: k */
    public static final a f27488k = new a();

    /* JADX INFO: renamed from: a */
    public final AbstractC18315c f27489a;

    /* JADX INFO: renamed from: b */
    public int f27490b;

    /* JADX INFO: renamed from: c */
    public c f27491c;

    /* JADX INFO: renamed from: d */
    public List<C8002g> f27492d;

    /* JADX INFO: renamed from: e */
    public C8002g f27493e;

    /* JADX INFO: renamed from: f */
    public d f27494f;

    /* JADX INFO: renamed from: g */
    public byte f27495g;

    /* JADX INFO: renamed from: h */
    public int f27496h;

    /* JADX INFO: renamed from: Yi.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends AbstractC18314b<C8000e> {
        @Override // p626ej.InterfaceC18330r
        /* JADX INFO: renamed from: a */
        public final Object mo10460a(C18316d c18316d, C18318f c18318f) throws C18322j {
            return new C8000e(c18316d, c18318f);
        }
    }

    /* JADX INFO: renamed from: Yi.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC18320h.b<C8000e, b> implements InterfaceC18329q {

        /* JADX INFO: renamed from: b */
        public int f27497b;

        /* JADX INFO: renamed from: c */
        public c f27498c = c.RETURNS_CONSTANT;

        /* JADX INFO: renamed from: d */
        public List<C8002g> f27499d = Collections.EMPTY_LIST;

        /* JADX INFO: renamed from: e */
        public C8002g f27500e = C8002g.f27511x;

        /* JADX INFO: renamed from: f */
        public d f27501f = d.AT_MOST_ONCE;

        @Override // p626ej.AbstractC18313a.a
        /* JADX INFO: renamed from: b */
        public final /* bridge */ /* synthetic */ AbstractC18313a.a mo10463d0(C18316d c18316d, C18318f c18318f) throws Throwable {
            m10488h(c18316d, c18318f);
            return this;
        }

        @Override // p626ej.InterfaceC18328p.a
        public final InterfaceC18328p build() {
            C8000e c8000eM10486f = m10486f();
            if (c8000eM10486f.isInitialized()) {
                return c8000eM10486f;
            }
            throw new C18334v();
        }

        @Override // p626ej.AbstractC18320h.b
        /* JADX INFO: renamed from: c */
        public final AbstractC18320h.b clone() {
            b bVar = new b();
            bVar.m10487g(m10486f());
            return bVar;
        }

        @Override // p626ej.AbstractC18320h.b
        public final Object clone() throws CloneNotSupportedException {
            b bVar = new b();
            bVar.m10487g(m10486f());
            return bVar;
        }

        @Override // p626ej.AbstractC18313a.a, p626ej.InterfaceC18328p.a
        /* JADX INFO: renamed from: d0 */
        public final /* bridge */ /* synthetic */ InterfaceC18328p.a mo10463d0(C18316d c18316d, C18318f c18318f) throws Throwable {
            m10488h(c18316d, c18318f);
            return this;
        }

        @Override // p626ej.AbstractC18320h.b
        /* JADX INFO: renamed from: e */
        public final /* bridge */ /* synthetic */ AbstractC18320h.b mo10464e(AbstractC18320h abstractC18320h) {
            m10487g((C8000e) abstractC18320h);
            return this;
        }

        /* JADX INFO: renamed from: f */
        public final C8000e m10486f() {
            C8000e c8000e = new C8000e(this);
            int i10 = this.f27497b;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            c8000e.f27491c = this.f27498c;
            if ((i10 & 2) == 2) {
                this.f27499d = Collections.unmodifiableList(this.f27499d);
                this.f27497b &= -3;
            }
            c8000e.f27492d = this.f27499d;
            if ((i10 & 4) == 4) {
                i11 |= 2;
            }
            c8000e.f27493e = this.f27500e;
            if ((i10 & 8) == 8) {
                i11 |= 4;
            }
            c8000e.f27494f = this.f27501f;
            c8000e.f27490b = i11;
            return c8000e;
        }

        /* JADX INFO: renamed from: g */
        public final void m10487g(C8000e c8000e) {
            C8002g c8002g;
            if (c8000e == C8000e.f27487j) {
                return;
            }
            if ((c8000e.f27490b & 1) == 1) {
                c cVar = c8000e.f27491c;
                cVar.getClass();
                this.f27497b |= 1;
                this.f27498c = cVar;
            }
            if (!c8000e.f27492d.isEmpty()) {
                if (this.f27499d.isEmpty()) {
                    this.f27499d = c8000e.f27492d;
                    this.f27497b &= -3;
                } else {
                    if ((this.f27497b & 2) != 2) {
                        this.f27499d = new ArrayList(this.f27499d);
                        this.f27497b |= 2;
                    }
                    this.f27499d.addAll(c8000e.f27492d);
                }
            }
            if ((c8000e.f27490b & 2) == 2) {
                C8002g c8002g2 = c8000e.f27493e;
                if ((this.f27497b & 4) != 4 || (c8002g = this.f27500e) == C8002g.f27511x) {
                    this.f27500e = c8002g2;
                } else {
                    C8002g.b bVar = new C8002g.b();
                    bVar.m10492g(c8002g);
                    bVar.m10492g(c8002g2);
                    this.f27500e = bVar.m10491f();
                }
                this.f27497b |= 4;
            }
            if ((c8000e.f27490b & 4) == 4) {
                d dVar = c8000e.f27494f;
                dVar.getClass();
                this.f27497b |= 8;
                this.f27501f = dVar;
            }
            this.f58902a = this.f58902a.m24345e(c8000e.f27489a);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x001b  */
        /* JADX INFO: renamed from: h */
        public final void m10488h(C18316d c18316d, C18318f c18318f) throws Throwable {
            C8000e c8000e = null;
            try {
                try {
                    C8000e.f27488k.getClass();
                    m10487g(new C8000e(c18316d, c18318f));
                } catch (C18322j e10) {
                    C8000e c8000e2 = (C8000e) e10.f58917a;
                    try {
                        throw e10;
                    } catch (Throwable th2) {
                        th = th2;
                        c8000e = c8000e2;
                        if (c8000e != null) {
                            m10487g(c8000e);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (c8000e != null) {
                    m10487g(c8000e);
                }
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: Yi.e$c */
    /* JADX INFO: compiled from: MusicApp */
    public enum c implements C18321i.a {
        RETURNS_CONSTANT(0),
        CALLS(1),
        RETURNS_NOT_NULL(2);

        private static C18321i.b<c> internalValueMap = new a();
        private final int value;

        /* JADX INFO: renamed from: Yi.e$c$a */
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

    /* JADX INFO: renamed from: Yi.e$d */
    /* JADX INFO: compiled from: MusicApp */
    public enum d implements C18321i.a {
        AT_MOST_ONCE(0),
        EXACTLY_ONCE(1),
        AT_LEAST_ONCE(2);

        private static C18321i.b<d> internalValueMap = new a();
        private final int value;

        /* JADX INFO: renamed from: Yi.e$d$a */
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
        C8000e c8000e = new C8000e();
        f27487j = c8000e;
        c8000e.f27491c = c.RETURNS_CONSTANT;
        c8000e.f27492d = Collections.EMPTY_LIST;
        c8000e.f27493e = C8002g.f27511x;
        c8000e.f27494f = d.AT_MOST_ONCE;
    }

    public C8000e(b bVar) {
        this.f27495g = (byte) -1;
        this.f27496h = -1;
        this.f27489a = bVar.f58902a;
    }

    @Override // p626ej.InterfaceC18328p
    /* JADX INFO: renamed from: a */
    public final void mo10459a(C18317e c18317e) throws IOException {
        getSerializedSize();
        if ((this.f27490b & 1) == 1) {
            c18317e.m24386l(1, this.f27491c.getNumber());
        }
        for (int i10 = 0; i10 < this.f27492d.size(); i10++) {
            c18317e.m24389o(2, this.f27492d.get(i10));
        }
        if ((this.f27490b & 2) == 2) {
            c18317e.m24389o(3, this.f27493e);
        }
        if ((this.f27490b & 4) == 4) {
            c18317e.m24386l(4, this.f27494f.getNumber());
        }
        c18317e.m24392r(this.f27489a);
    }

    @Override // p626ej.InterfaceC18328p
    public final int getSerializedSize() {
        int i10 = this.f27496h;
        if (i10 != -1) {
            return i10;
        }
        int iM24375a = (this.f27490b & 1) == 1 ? C18317e.m24375a(1, this.f27491c.getNumber()) : 0;
        for (int i11 = 0; i11 < this.f27492d.size(); i11++) {
            iM24375a += C18317e.m24378d(2, this.f27492d.get(i11));
        }
        if ((this.f27490b & 2) == 2) {
            iM24375a += C18317e.m24378d(3, this.f27493e);
        }
        if ((this.f27490b & 4) == 4) {
            iM24375a += C18317e.m24375a(4, this.f27494f.getNumber());
        }
        int size = this.f27489a.size() + iM24375a;
        this.f27496h = size;
        return size;
    }

    @Override // p626ej.InterfaceC18329q
    public final boolean isInitialized() {
        byte b10 = this.f27495g;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < this.f27492d.size(); i10++) {
            if (!this.f27492d.get(i10).isInitialized()) {
                this.f27495g = (byte) 0;
                return false;
            }
        }
        if ((this.f27490b & 2) != 2 || this.f27493e.isInitialized()) {
            this.f27495g = (byte) 1;
            return true;
        }
        this.f27495g = (byte) 0;
        return false;
    }

    @Override // p626ej.InterfaceC18328p
    public final InterfaceC18328p.a newBuilderForType() {
        return new b();
    }

    @Override // p626ej.InterfaceC18328p
    public final InterfaceC18328p.a toBuilder() {
        b bVar = new b();
        bVar.m10487g(this);
        return bVar;
    }

    public C8000e() {
        this.f27495g = (byte) -1;
        this.f27496h = -1;
        this.f27489a = AbstractC18315c.f58871a;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public C8000e(C18316d c18316d, C18318f c18318f) throws C18322j {
        this.f27495g = (byte) -1;
        this.f27496h = -1;
        this.f27491c = c.RETURNS_CONSTANT;
        this.f27492d = Collections.EMPTY_LIST;
        this.f27493e = C8002g.f27511x;
        this.f27494f = d.AT_MOST_ONCE;
        AbstractC18315c.b bVar = new AbstractC18315c.b();
        C18317e c18317eM24383j = C18317e.m24383j(bVar, 1);
        boolean z10 = false;
        char c10 = 0;
        while (!z10) {
            try {
                try {
                    try {
                        int iM24369n = c18316d.m24369n();
                        if (iM24369n != 0) {
                            d dVar = null;
                            c cVar = null;
                            C8002g.b bVar2 = null;
                            if (iM24369n == 8) {
                                int iM24366k = c18316d.m24366k();
                                if (iM24366k == 0) {
                                    cVar = c.RETURNS_CONSTANT;
                                } else if (iM24366k == 1) {
                                    cVar = c.CALLS;
                                } else if (iM24366k == 2) {
                                    cVar = c.RETURNS_NOT_NULL;
                                }
                                if (cVar == null) {
                                    c18317eM24383j.m24396v(iM24369n);
                                    c18317eM24383j.m24396v(iM24366k);
                                } else {
                                    this.f27490b |= 1;
                                    this.f27491c = cVar;
                                }
                            } else if (iM24369n == 18) {
                                int i10 = (c10 == true ? 1 : 0) & 2;
                                c10 = c10;
                                if (i10 != 2) {
                                    this.f27492d = new ArrayList();
                                    c10 = 2;
                                }
                                this.f27492d.add((C8002g) c18316d.m24362g(C8002g.f27512y, c18318f));
                            } else if (iM24369n == 26) {
                                if ((this.f27490b & 2) == 2) {
                                    C8002g c8002g = this.f27493e;
                                    c8002g.getClass();
                                    bVar2 = new C8002g.b();
                                    bVar2.m10492g(c8002g);
                                }
                                C8002g c8002g2 = (C8002g) c18316d.m24362g(C8002g.f27512y, c18318f);
                                this.f27493e = c8002g2;
                                if (bVar2 != null) {
                                    bVar2.m10492g(c8002g2);
                                    this.f27493e = bVar2.m10491f();
                                }
                                this.f27490b |= 2;
                            } else if (iM24369n != 32) {
                                if (!c18316d.m24372q(iM24369n, c18317eM24383j)) {
                                }
                            } else {
                                int iM24366k2 = c18316d.m24366k();
                                if (iM24366k2 == 0) {
                                    dVar = d.AT_MOST_ONCE;
                                } else if (iM24366k2 == 1) {
                                    dVar = d.EXACTLY_ONCE;
                                } else if (iM24366k2 == 2) {
                                    dVar = d.AT_LEAST_ONCE;
                                }
                                if (dVar == null) {
                                    c18317eM24383j.m24396v(iM24369n);
                                    c18317eM24383j.m24396v(iM24366k2);
                                } else {
                                    this.f27490b |= 4;
                                    this.f27494f = dVar;
                                }
                            }
                        }
                        z10 = true;
                    } catch (IOException e10) {
                        C18322j c18322j = new C18322j(e10.getMessage());
                        c18322j.f58917a = this;
                        throw c18322j;
                    }
                } catch (C18322j e11) {
                    e11.f58917a = this;
                    throw e11;
                }
            } catch (Throwable th2) {
                if (((c10 == true ? 1 : 0) & 2) == 2) {
                    this.f27492d = Collections.unmodifiableList(this.f27492d);
                }
                try {
                    c18317eM24383j.m24384i();
                } catch (IOException unused) {
                } finally {
                    this.f27489a = bVar.m24355c();
                }
                throw th2;
            }
        }
        if (((c10 == true ? 1 : 0) & 2) == 2) {
            this.f27492d = Collections.unmodifiableList(this.f27492d);
        }
        try {
            c18317eM24383j.m24384i();
        } catch (IOException unused2) {
        } finally {
            this.f27489a = bVar.m24355c();
        }
    }
}
