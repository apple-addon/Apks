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
import p626ej.C18334v;
import p626ej.InterfaceC18328p;

/* JADX INFO: renamed from: Yi.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8001f extends AbstractC18320h.d<C8001f> {

    /* JADX INFO: renamed from: g */
    public static final C8001f f27502g;

    /* JADX INFO: renamed from: h */
    public static final a f27503h = new a();

    /* JADX INFO: renamed from: b */
    public final AbstractC18315c f27504b;

    /* JADX INFO: renamed from: c */
    public int f27505c;

    /* JADX INFO: renamed from: d */
    public int f27506d;

    /* JADX INFO: renamed from: e */
    public byte f27507e;

    /* JADX INFO: renamed from: f */
    public int f27508f;

    /* JADX INFO: renamed from: Yi.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends AbstractC18314b<C8001f> {
        @Override // p626ej.InterfaceC18330r
        /* JADX INFO: renamed from: a */
        public final Object mo10460a(C18316d c18316d, C18318f c18318f) throws C18322j {
            return new C8001f(c18316d, c18318f);
        }
    }

    /* JADX INFO: renamed from: Yi.f$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC18320h.c<C8001f, b> {

        /* JADX INFO: renamed from: d */
        public int f27509d;

        /* JADX INFO: renamed from: e */
        public int f27510e;

        @Override // p626ej.AbstractC18313a.a
        /* JADX INFO: renamed from: b */
        public final /* bridge */ /* synthetic */ AbstractC18313a.a mo10463d0(C18316d c18316d, C18318f c18318f) throws Throwable {
            m10490h(c18316d, c18318f);
            return this;
        }

        @Override // p626ej.InterfaceC18328p.a
        public final InterfaceC18328p build() {
            C8001f c8001f = new C8001f(this);
            int i10 = (this.f27509d & 1) != 1 ? 0 : 1;
            c8001f.f27506d = this.f27510e;
            c8001f.f27505c = i10;
            if (c8001f.isInitialized()) {
                return c8001f;
            }
            throw new C18334v();
        }

        @Override // p626ej.AbstractC18320h.b
        /* JADX INFO: renamed from: c */
        public final AbstractC18320h.b clone() {
            b bVar = new b();
            C8001f c8001f = new C8001f(this);
            int i10 = (this.f27509d & 1) != 1 ? 0 : 1;
            c8001f.f27506d = this.f27510e;
            c8001f.f27505c = i10;
            bVar.m10489g(c8001f);
            return bVar;
        }

        @Override // p626ej.AbstractC18320h.b
        public final Object clone() throws CloneNotSupportedException {
            b bVar = new b();
            C8001f c8001f = new C8001f(this);
            int i10 = (this.f27509d & 1) != 1 ? 0 : 1;
            c8001f.f27506d = this.f27510e;
            c8001f.f27505c = i10;
            bVar.m10489g(c8001f);
            return bVar;
        }

        @Override // p626ej.AbstractC18313a.a, p626ej.InterfaceC18328p.a
        /* JADX INFO: renamed from: d0 */
        public final /* bridge */ /* synthetic */ InterfaceC18328p.a mo10463d0(C18316d c18316d, C18318f c18318f) throws Throwable {
            m10490h(c18316d, c18318f);
            return this;
        }

        @Override // p626ej.AbstractC18320h.b
        /* JADX INFO: renamed from: e */
        public final /* bridge */ /* synthetic */ AbstractC18320h.b mo10464e(AbstractC18320h abstractC18320h) {
            m10489g((C8001f) abstractC18320h);
            return this;
        }

        /* JADX INFO: renamed from: g */
        public final void m10489g(C8001f c8001f) {
            if (c8001f == C8001f.f27502g) {
                return;
            }
            if ((c8001f.f27505c & 1) == 1) {
                int i10 = c8001f.f27506d;
                this.f27509d = 1 | this.f27509d;
                this.f27510e = i10;
            }
            m24419f(c8001f);
            this.f58902a = this.f58902a.m24345e(c8001f.f27504b);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x001b  */
        /* JADX INFO: renamed from: h */
        public final void m10490h(C18316d c18316d, C18318f c18318f) throws Throwable {
            C8001f c8001f = null;
            try {
                try {
                    C8001f.f27503h.getClass();
                    m10489g(new C8001f(c18316d, c18318f));
                } catch (C18322j e10) {
                    C8001f c8001f2 = (C8001f) e10.f58917a;
                    try {
                        throw e10;
                    } catch (Throwable th2) {
                        th = th2;
                        c8001f = c8001f2;
                        if (c8001f != null) {
                            m10489g(c8001f);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (c8001f != null) {
                    m10489g(c8001f);
                }
                throw th;
            }
        }
    }

    static {
        C8001f c8001f = new C8001f(0);
        f27502g = c8001f;
        c8001f.f27506d = 0;
    }

    public C8001f() {
        throw null;
    }

    public C8001f(b bVar) {
        super(bVar);
        this.f27507e = (byte) -1;
        this.f27508f = -1;
        this.f27504b = bVar.f58902a;
    }

    @Override // p626ej.InterfaceC18328p
    /* JADX INFO: renamed from: a */
    public final void mo10459a(C18317e c18317e) throws IOException {
        getSerializedSize();
        AbstractC18320h.d.a aVar = new AbstractC18320h.d.a(this);
        if ((this.f27505c & 1) == 1) {
            c18317e.m24387m(1, this.f27506d);
        }
        aVar.m24427a(200, c18317e);
        c18317e.m24392r(this.f27504b);
    }

    @Override // p626ej.InterfaceC18329q
    public final InterfaceC18328p getDefaultInstanceForType() {
        return f27502g;
    }

    @Override // p626ej.InterfaceC18328p
    public final int getSerializedSize() {
        int i10 = this.f27508f;
        if (i10 != -1) {
            return i10;
        }
        int size = this.f27504b.size() + m24421e() + ((this.f27505c & 1) == 1 ? C18317e.m24376b(1, this.f27506d) : 0);
        this.f27508f = size;
        return size;
    }

    @Override // p626ej.InterfaceC18329q
    public final boolean isInitialized() {
        byte b10 = this.f27507e;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (m24420d()) {
            this.f27507e = (byte) 1;
            return true;
        }
        this.f27507e = (byte) 0;
        return false;
    }

    @Override // p626ej.InterfaceC18328p
    public final InterfaceC18328p.a newBuilderForType() {
        return new b();
    }

    @Override // p626ej.InterfaceC18328p
    public final InterfaceC18328p.a toBuilder() {
        b bVar = new b();
        bVar.m10489g(this);
        return bVar;
    }

    public C8001f(int i10) {
        this.f27507e = (byte) -1;
        this.f27508f = -1;
        this.f27504b = AbstractC18315c.f58871a;
    }

    public C8001f(C18316d c18316d, C18318f c18318f) throws C18322j {
        this.f27507e = (byte) -1;
        this.f27508f = -1;
        boolean z10 = false;
        this.f27506d = 0;
        AbstractC18315c.b bVar = new AbstractC18315c.b();
        C18317e c18317eM24383j = C18317e.m24383j(bVar, 1);
        while (!z10) {
            try {
                try {
                    try {
                        int iM24369n = c18316d.m24369n();
                        if (iM24369n != 0) {
                            if (iM24369n != 8) {
                                if (!m24425i(c18316d, c18317eM24383j, c18318f, iM24369n)) {
                                }
                            } else {
                                this.f27505c |= 1;
                                this.f27506d = c18316d.m24366k();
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
                    this.f27504b = bVar.m24355c();
                }
                m24424h();
                throw th2;
            }
        }
        try {
            c18317eM24383j.m24384i();
        } catch (IOException unused2) {
        } finally {
            this.f27504b = bVar.m24355c();
        }
        m24424h();
    }
}
