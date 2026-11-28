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

/* JADX INFO: renamed from: Yi.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8015t extends AbstractC18320h.d<C8015t> {

    /* JADX INFO: renamed from: x */
    public static final C8015t f27771x;

    /* JADX INFO: renamed from: y */
    public static final a f27772y = new a();

    /* JADX INFO: renamed from: b */
    public final AbstractC18315c f27773b;

    /* JADX INFO: renamed from: c */
    public int f27774c;

    /* JADX INFO: renamed from: d */
    public int f27775d;

    /* JADX INFO: renamed from: e */
    public int f27776e;

    /* JADX INFO: renamed from: f */
    public C8011p f27777f;

    /* JADX INFO: renamed from: g */
    public int f27778g;

    /* JADX INFO: renamed from: h */
    public C8011p f27779h;

    /* JADX INFO: renamed from: j */
    public int f27780j;

    /* JADX INFO: renamed from: k */
    public byte f27781k;

    /* JADX INFO: renamed from: l */
    public int f27782l;

    /* JADX INFO: renamed from: Yi.t$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends AbstractC18314b<C8015t> {
        @Override // p626ej.InterfaceC18330r
        /* JADX INFO: renamed from: a */
        public final Object mo10460a(C18316d c18316d, C18318f c18318f) throws C18322j {
            return new C8015t(c18316d, c18318f);
        }
    }

    /* JADX INFO: renamed from: Yi.t$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC18320h.c<C8015t, b> {

        /* JADX INFO: renamed from: d */
        public int f27783d;

        /* JADX INFO: renamed from: e */
        public int f27784e;

        /* JADX INFO: renamed from: f */
        public int f27785f;

        /* JADX INFO: renamed from: g */
        public C8011p f27786g;

        /* JADX INFO: renamed from: h */
        public int f27787h;

        /* JADX INFO: renamed from: j */
        public C8011p f27788j;

        /* JADX INFO: renamed from: k */
        public int f27789k;

        public b() {
            C8011p c8011p = C8011p.f27665V;
            this.f27786g = c8011p;
            this.f27788j = c8011p;
        }

        @Override // p626ej.AbstractC18313a.a
        /* JADX INFO: renamed from: b */
        public final /* bridge */ /* synthetic */ AbstractC18313a.a mo10463d0(C18316d c18316d, C18318f c18318f) throws Throwable {
            m10539i(c18316d, c18318f);
            return this;
        }

        @Override // p626ej.InterfaceC18328p.a
        public final InterfaceC18328p build() {
            C8015t c8015tM10537g = m10537g();
            if (c8015tM10537g.isInitialized()) {
                return c8015tM10537g;
            }
            throw new C18334v();
        }

        @Override // p626ej.AbstractC18320h.b
        /* JADX INFO: renamed from: c */
        public final AbstractC18320h.b clone() {
            b bVar = new b();
            bVar.m10538h(m10537g());
            return bVar;
        }

        @Override // p626ej.AbstractC18320h.b
        public final Object clone() throws CloneNotSupportedException {
            b bVar = new b();
            bVar.m10538h(m10537g());
            return bVar;
        }

        @Override // p626ej.AbstractC18313a.a, p626ej.InterfaceC18328p.a
        /* JADX INFO: renamed from: d0 */
        public final /* bridge */ /* synthetic */ InterfaceC18328p.a mo10463d0(C18316d c18316d, C18318f c18318f) throws Throwable {
            m10539i(c18316d, c18318f);
            return this;
        }

        @Override // p626ej.AbstractC18320h.b
        /* JADX INFO: renamed from: e */
        public final /* bridge */ /* synthetic */ AbstractC18320h.b mo10464e(AbstractC18320h abstractC18320h) {
            m10538h((C8015t) abstractC18320h);
            return this;
        }

        /* JADX INFO: renamed from: g */
        public final C8015t m10537g() {
            C8015t c8015t = new C8015t(this);
            int i10 = this.f27783d;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            c8015t.f27775d = this.f27784e;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            c8015t.f27776e = this.f27785f;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            c8015t.f27777f = this.f27786g;
            if ((i10 & 8) == 8) {
                i11 |= 8;
            }
            c8015t.f27778g = this.f27787h;
            if ((i10 & 16) == 16) {
                i11 |= 16;
            }
            c8015t.f27779h = this.f27788j;
            if ((i10 & 32) == 32) {
                i11 |= 32;
            }
            c8015t.f27780j = this.f27789k;
            c8015t.f27774c = i11;
            return c8015t;
        }

        /* JADX INFO: renamed from: h */
        public final void m10538h(C8015t c8015t) {
            C8011p c8011p;
            C8011p c8011p2;
            if (c8015t == C8015t.f27771x) {
                return;
            }
            int i10 = c8015t.f27774c;
            if ((i10 & 1) == 1) {
                int i11 = c8015t.f27775d;
                this.f27783d = 1 | this.f27783d;
                this.f27784e = i11;
            }
            if ((i10 & 2) == 2) {
                int i12 = c8015t.f27776e;
                this.f27783d = 2 | this.f27783d;
                this.f27785f = i12;
            }
            if ((i10 & 4) == 4) {
                C8011p c8011p3 = c8015t.f27777f;
                if ((this.f27783d & 4) != 4 || (c8011p2 = this.f27786g) == C8011p.f27665V) {
                    this.f27786g = c8011p3;
                } else {
                    C8011p.c cVarM10517l = C8011p.m10517l(c8011p2);
                    cVarM10517l.m10524h(c8011p3);
                    this.f27786g = cVarM10517l.m10523g();
                }
                this.f27783d |= 4;
            }
            int i13 = c8015t.f27774c;
            if ((i13 & 8) == 8) {
                int i14 = c8015t.f27778g;
                this.f27783d = 8 | this.f27783d;
                this.f27787h = i14;
            }
            if ((i13 & 16) == 16) {
                C8011p c8011p4 = c8015t.f27779h;
                if ((this.f27783d & 16) != 16 || (c8011p = this.f27788j) == C8011p.f27665V) {
                    this.f27788j = c8011p4;
                } else {
                    C8011p.c cVarM10517l2 = C8011p.m10517l(c8011p);
                    cVarM10517l2.m10524h(c8011p4);
                    this.f27788j = cVarM10517l2.m10523g();
                }
                this.f27783d |= 16;
            }
            if ((c8015t.f27774c & 32) == 32) {
                int i15 = c8015t.f27780j;
                this.f27783d = 32 | this.f27783d;
                this.f27789k = i15;
            }
            m24419f(c8015t);
            this.f58902a = this.f58902a.m24345e(c8015t.f27773b);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x001b  */
        /* JADX INFO: renamed from: i */
        public final void m10539i(C18316d c18316d, C18318f c18318f) throws Throwable {
            C8015t c8015t = null;
            try {
                try {
                    C8015t.f27772y.getClass();
                    m10538h(new C8015t(c18316d, c18318f));
                } catch (C18322j e10) {
                    C8015t c8015t2 = (C8015t) e10.f58917a;
                    try {
                        throw e10;
                    } catch (Throwable th2) {
                        th = th2;
                        c8015t = c8015t2;
                        if (c8015t != null) {
                            m10538h(c8015t);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (c8015t != null) {
                    m10538h(c8015t);
                }
                throw th;
            }
        }
    }

    static {
        C8015t c8015t = new C8015t(0);
        f27771x = c8015t;
        c8015t.f27775d = 0;
        c8015t.f27776e = 0;
        C8011p c8011p = C8011p.f27665V;
        c8015t.f27777f = c8011p;
        c8015t.f27778g = 0;
        c8015t.f27779h = c8011p;
        c8015t.f27780j = 0;
    }

    public C8015t() {
        throw null;
    }

    public C8015t(b bVar) {
        super(bVar);
        this.f27781k = (byte) -1;
        this.f27782l = -1;
        this.f27773b = bVar.f58902a;
    }

    @Override // p626ej.InterfaceC18328p
    /* JADX INFO: renamed from: a */
    public final void mo10459a(C18317e c18317e) throws IOException {
        getSerializedSize();
        AbstractC18320h.d.a aVar = new AbstractC18320h.d.a(this);
        if ((this.f27774c & 1) == 1) {
            c18317e.m24387m(1, this.f27775d);
        }
        if ((this.f27774c & 2) == 2) {
            c18317e.m24387m(2, this.f27776e);
        }
        if ((this.f27774c & 4) == 4) {
            c18317e.m24389o(3, this.f27777f);
        }
        if ((this.f27774c & 16) == 16) {
            c18317e.m24389o(4, this.f27779h);
        }
        if ((this.f27774c & 8) == 8) {
            c18317e.m24387m(5, this.f27778g);
        }
        if ((this.f27774c & 32) == 32) {
            c18317e.m24387m(6, this.f27780j);
        }
        aVar.m24427a(200, c18317e);
        c18317e.m24392r(this.f27773b);
    }

    @Override // p626ej.InterfaceC18329q
    public final InterfaceC18328p getDefaultInstanceForType() {
        return f27771x;
    }

    @Override // p626ej.InterfaceC18328p
    public final int getSerializedSize() {
        int i10 = this.f27782l;
        if (i10 != -1) {
            return i10;
        }
        int iM24376b = (this.f27774c & 1) == 1 ? C18317e.m24376b(1, this.f27775d) : 0;
        if ((this.f27774c & 2) == 2) {
            iM24376b += C18317e.m24376b(2, this.f27776e);
        }
        if ((this.f27774c & 4) == 4) {
            iM24376b += C18317e.m24378d(3, this.f27777f);
        }
        if ((this.f27774c & 16) == 16) {
            iM24376b += C18317e.m24378d(4, this.f27779h);
        }
        if ((this.f27774c & 8) == 8) {
            iM24376b += C18317e.m24376b(5, this.f27778g);
        }
        if ((this.f27774c & 32) == 32) {
            iM24376b += C18317e.m24376b(6, this.f27780j);
        }
        int size = this.f27773b.size() + m24421e() + iM24376b;
        this.f27782l = size;
        return size;
    }

    @Override // p626ej.InterfaceC18329q
    public final boolean isInitialized() {
        byte b10 = this.f27781k;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        int i10 = this.f27774c;
        if ((i10 & 2) != 2) {
            this.f27781k = (byte) 0;
            return false;
        }
        if ((i10 & 4) == 4 && !this.f27777f.isInitialized()) {
            this.f27781k = (byte) 0;
            return false;
        }
        if ((this.f27774c & 16) == 16 && !this.f27779h.isInitialized()) {
            this.f27781k = (byte) 0;
            return false;
        }
        if (m24420d()) {
            this.f27781k = (byte) 1;
            return true;
        }
        this.f27781k = (byte) 0;
        return false;
    }

    @Override // p626ej.InterfaceC18328p
    public final InterfaceC18328p.a newBuilderForType() {
        return new b();
    }

    @Override // p626ej.InterfaceC18328p
    public final InterfaceC18328p.a toBuilder() {
        b bVar = new b();
        bVar.m10538h(this);
        return bVar;
    }

    public C8015t(int i10) {
        this.f27781k = (byte) -1;
        this.f27782l = -1;
        this.f27773b = AbstractC18315c.f58871a;
    }

    public C8015t(C18316d c18316d, C18318f c18318f) throws C18322j {
        this.f27781k = (byte) -1;
        this.f27782l = -1;
        boolean z10 = false;
        this.f27775d = 0;
        this.f27776e = 0;
        C8011p c8011p = C8011p.f27665V;
        this.f27777f = c8011p;
        this.f27778g = 0;
        this.f27779h = c8011p;
        this.f27780j = 0;
        AbstractC18315c.b bVar = new AbstractC18315c.b();
        C18317e c18317eM24383j = C18317e.m24383j(bVar, 1);
        while (!z10) {
            try {
                try {
                    int iM24369n = c18316d.m24369n();
                    if (iM24369n != 0) {
                        if (iM24369n == 8) {
                            this.f27774c |= 1;
                            this.f27775d = c18316d.m24366k();
                        } else if (iM24369n != 16) {
                            C8011p.c cVarM10517l = null;
                            if (iM24369n == 26) {
                                if ((this.f27774c & 4) == 4) {
                                    C8011p c8011p2 = this.f27777f;
                                    c8011p2.getClass();
                                    cVarM10517l = C8011p.m10517l(c8011p2);
                                }
                                C8011p c8011p3 = (C8011p) c18316d.m24362g(C8011p.f27666W, c18318f);
                                this.f27777f = c8011p3;
                                if (cVarM10517l != null) {
                                    cVarM10517l.m10524h(c8011p3);
                                    this.f27777f = cVarM10517l.m10523g();
                                }
                                this.f27774c |= 4;
                            } else if (iM24369n == 34) {
                                if ((this.f27774c & 16) == 16) {
                                    C8011p c8011p4 = this.f27779h;
                                    c8011p4.getClass();
                                    cVarM10517l = C8011p.m10517l(c8011p4);
                                }
                                C8011p c8011p5 = (C8011p) c18316d.m24362g(C8011p.f27666W, c18318f);
                                this.f27779h = c8011p5;
                                if (cVarM10517l != null) {
                                    cVarM10517l.m10524h(c8011p5);
                                    this.f27779h = cVarM10517l.m10523g();
                                }
                                this.f27774c |= 16;
                            } else if (iM24369n == 40) {
                                this.f27774c |= 8;
                                this.f27778g = c18316d.m24366k();
                            } else if (iM24369n != 48) {
                                if (!m24425i(c18316d, c18317eM24383j, c18318f, iM24369n)) {
                                }
                            } else {
                                this.f27774c |= 32;
                                this.f27780j = c18316d.m24366k();
                            }
                        } else {
                            this.f27774c |= 2;
                            this.f27776e = c18316d.m24366k();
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
                try {
                    c18317eM24383j.m24384i();
                } catch (IOException unused) {
                } finally {
                    this.f27773b = bVar.m24355c();
                }
                m24424h();
                throw th2;
            }
        }
        try {
            c18317eM24383j.m24384i();
        } catch (IOException unused2) {
        } finally {
            this.f27773b = bVar.m24355c();
        }
        m24424h();
    }
}
