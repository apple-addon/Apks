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
import p626ej.C18322j;
import p626ej.C18334v;
import p626ej.InterfaceC18328p;

/* JADX INFO: renamed from: Yi.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8007l extends AbstractC18320h.d<C8007l> {

    /* JADX INFO: renamed from: k */
    public static final C8007l f27585k;

    /* JADX INFO: renamed from: l */
    public static final a f27586l = new a();

    /* JADX INFO: renamed from: b */
    public final AbstractC18315c f27587b;

    /* JADX INFO: renamed from: c */
    public int f27588c;

    /* JADX INFO: renamed from: d */
    public C8010o f27589d;

    /* JADX INFO: renamed from: e */
    public C8009n f27590e;

    /* JADX INFO: renamed from: f */
    public C8006k f27591f;

    /* JADX INFO: renamed from: g */
    public List<C7997b> f27592g;

    /* JADX INFO: renamed from: h */
    public byte f27593h;

    /* JADX INFO: renamed from: j */
    public int f27594j;

    /* JADX INFO: renamed from: Yi.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends AbstractC18314b<C8007l> {
        @Override // p626ej.InterfaceC18330r
        /* JADX INFO: renamed from: a */
        public final Object mo10460a(C18316d c18316d, C18318f c18318f) throws C18322j {
            return new C8007l(c18316d, c18318f);
        }
    }

    /* JADX INFO: renamed from: Yi.l$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC18320h.c<C8007l, b> {

        /* JADX INFO: renamed from: d */
        public int f27595d;

        /* JADX INFO: renamed from: e */
        public C8010o f27596e = C8010o.f27657e;

        /* JADX INFO: renamed from: f */
        public C8009n f27597f = C8009n.f27636e;

        /* JADX INFO: renamed from: g */
        public C8006k f27598g = C8006k.f27568l;

        /* JADX INFO: renamed from: h */
        public List<C7997b> f27599h = Collections.EMPTY_LIST;

        @Override // p626ej.AbstractC18313a.a
        /* JADX INFO: renamed from: b */
        public final /* bridge */ /* synthetic */ AbstractC18313a.a mo10463d0(C18316d c18316d, C18318f c18318f) throws Throwable {
            m10503i(c18316d, c18318f);
            return this;
        }

        @Override // p626ej.InterfaceC18328p.a
        public final InterfaceC18328p build() {
            C8007l c8007lM10501g = m10501g();
            if (c8007lM10501g.isInitialized()) {
                return c8007lM10501g;
            }
            throw new C18334v();
        }

        @Override // p626ej.AbstractC18320h.b
        /* JADX INFO: renamed from: c */
        public final AbstractC18320h.b clone() {
            b bVar = new b();
            bVar.m10502h(m10501g());
            return bVar;
        }

        @Override // p626ej.AbstractC18320h.b
        public final Object clone() throws CloneNotSupportedException {
            b bVar = new b();
            bVar.m10502h(m10501g());
            return bVar;
        }

        @Override // p626ej.AbstractC18313a.a, p626ej.InterfaceC18328p.a
        /* JADX INFO: renamed from: d0 */
        public final /* bridge */ /* synthetic */ InterfaceC18328p.a mo10463d0(C18316d c18316d, C18318f c18318f) throws Throwable {
            m10503i(c18316d, c18318f);
            return this;
        }

        @Override // p626ej.AbstractC18320h.b
        /* JADX INFO: renamed from: e */
        public final /* bridge */ /* synthetic */ AbstractC18320h.b mo10464e(AbstractC18320h abstractC18320h) {
            m10502h((C8007l) abstractC18320h);
            return this;
        }

        /* JADX INFO: renamed from: g */
        public final C8007l m10501g() {
            C8007l c8007l = new C8007l(this);
            int i10 = this.f27595d;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            c8007l.f27589d = this.f27596e;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            c8007l.f27590e = this.f27597f;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            c8007l.f27591f = this.f27598g;
            if ((i10 & 8) == 8) {
                this.f27599h = Collections.unmodifiableList(this.f27599h);
                this.f27595d &= -9;
            }
            c8007l.f27592g = this.f27599h;
            c8007l.f27588c = i11;
            return c8007l;
        }

        /* JADX INFO: renamed from: h */
        public final void m10502h(C8007l c8007l) {
            C8006k c8006k;
            C8009n c8009n;
            C8010o c8010o;
            if (c8007l == C8007l.f27585k) {
                return;
            }
            if ((c8007l.f27588c & 1) == 1) {
                C8010o c8010o2 = c8007l.f27589d;
                if ((this.f27595d & 1) != 1 || (c8010o = this.f27596e) == C8010o.f27657e) {
                    this.f27596e = c8010o2;
                } else {
                    C8010o.b bVar = new C8010o.b();
                    bVar.m10515g(c8010o);
                    bVar.m10515g(c8010o2);
                    this.f27596e = bVar.m10514f();
                }
                this.f27595d |= 1;
            }
            if ((c8007l.f27588c & 2) == 2) {
                C8009n c8009n2 = c8007l.f27590e;
                if ((this.f27595d & 2) != 2 || (c8009n = this.f27597f) == C8009n.f27636e) {
                    this.f27597f = c8009n2;
                } else {
                    C8009n.b bVar2 = new C8009n.b();
                    bVar2.m10509g(c8009n);
                    bVar2.m10509g(c8009n2);
                    this.f27597f = bVar2.m10508f();
                }
                this.f27595d |= 2;
            }
            if ((c8007l.f27588c & 4) == 4) {
                C8006k c8006k2 = c8007l.f27591f;
                if ((this.f27595d & 4) != 4 || (c8006k = this.f27598g) == C8006k.f27568l) {
                    this.f27598g = c8006k2;
                } else {
                    C8006k.b bVar3 = new C8006k.b();
                    bVar3.m10499h(c8006k);
                    bVar3.m10499h(c8006k2);
                    this.f27598g = bVar3.m10498g();
                }
                this.f27595d |= 4;
            }
            if (!c8007l.f27592g.isEmpty()) {
                if (this.f27599h.isEmpty()) {
                    this.f27599h = c8007l.f27592g;
                    this.f27595d &= -9;
                } else {
                    if ((this.f27595d & 8) != 8) {
                        this.f27599h = new ArrayList(this.f27599h);
                        this.f27595d |= 8;
                    }
                    this.f27599h.addAll(c8007l.f27592g);
                }
            }
            m24419f(c8007l);
            this.f58902a = this.f58902a.m24345e(c8007l.f27587b);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x001b  */
        /* JADX INFO: renamed from: i */
        public final void m10503i(C18316d c18316d, C18318f c18318f) throws Throwable {
            C8007l c8007l = null;
            try {
                try {
                    C8007l.f27586l.getClass();
                    m10502h(new C8007l(c18316d, c18318f));
                } catch (C18322j e10) {
                    C8007l c8007l2 = (C8007l) e10.f58917a;
                    try {
                        throw e10;
                    } catch (Throwable th2) {
                        th = th2;
                        c8007l = c8007l2;
                        if (c8007l != null) {
                            m10502h(c8007l);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (c8007l != null) {
                    m10502h(c8007l);
                }
                throw th;
            }
        }
    }

    static {
        C8007l c8007l = new C8007l(0);
        f27585k = c8007l;
        c8007l.f27589d = C8010o.f27657e;
        c8007l.f27590e = C8009n.f27636e;
        c8007l.f27591f = C8006k.f27568l;
        c8007l.f27592g = Collections.EMPTY_LIST;
    }

    public C8007l() {
        throw null;
    }

    public C8007l(b bVar) {
        super(bVar);
        this.f27593h = (byte) -1;
        this.f27594j = -1;
        this.f27587b = bVar.f58902a;
    }

    @Override // p626ej.InterfaceC18328p
    /* JADX INFO: renamed from: a */
    public final void mo10459a(C18317e c18317e) throws IOException {
        getSerializedSize();
        AbstractC18320h.d.a aVar = new AbstractC18320h.d.a(this);
        if ((this.f27588c & 1) == 1) {
            c18317e.m24389o(1, this.f27589d);
        }
        if ((this.f27588c & 2) == 2) {
            c18317e.m24389o(2, this.f27590e);
        }
        if ((this.f27588c & 4) == 4) {
            c18317e.m24389o(3, this.f27591f);
        }
        for (int i10 = 0; i10 < this.f27592g.size(); i10++) {
            c18317e.m24389o(4, this.f27592g.get(i10));
        }
        aVar.m24427a(200, c18317e);
        c18317e.m24392r(this.f27587b);
    }

    @Override // p626ej.InterfaceC18329q
    public final InterfaceC18328p getDefaultInstanceForType() {
        return f27585k;
    }

    @Override // p626ej.InterfaceC18328p
    public final int getSerializedSize() {
        int i10 = this.f27594j;
        if (i10 != -1) {
            return i10;
        }
        int iM24378d = (this.f27588c & 1) == 1 ? C18317e.m24378d(1, this.f27589d) : 0;
        if ((this.f27588c & 2) == 2) {
            iM24378d += C18317e.m24378d(2, this.f27590e);
        }
        if ((this.f27588c & 4) == 4) {
            iM24378d += C18317e.m24378d(3, this.f27591f);
        }
        for (int i11 = 0; i11 < this.f27592g.size(); i11++) {
            iM24378d += C18317e.m24378d(4, this.f27592g.get(i11));
        }
        int size = this.f27587b.size() + m24421e() + iM24378d;
        this.f27594j = size;
        return size;
    }

    @Override // p626ej.InterfaceC18329q
    public final boolean isInitialized() {
        byte b10 = this.f27593h;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if ((this.f27588c & 2) == 2 && !this.f27590e.isInitialized()) {
            this.f27593h = (byte) 0;
            return false;
        }
        if ((this.f27588c & 4) == 4 && !this.f27591f.isInitialized()) {
            this.f27593h = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < this.f27592g.size(); i10++) {
            if (!this.f27592g.get(i10).isInitialized()) {
                this.f27593h = (byte) 0;
                return false;
            }
        }
        if (m24420d()) {
            this.f27593h = (byte) 1;
            return true;
        }
        this.f27593h = (byte) 0;
        return false;
    }

    @Override // p626ej.InterfaceC18328p
    public final InterfaceC18328p.a newBuilderForType() {
        return new b();
    }

    @Override // p626ej.InterfaceC18328p
    public final InterfaceC18328p.a toBuilder() {
        b bVar = new b();
        bVar.m10502h(this);
        return bVar;
    }

    public C8007l(int i10) {
        this.f27593h = (byte) -1;
        this.f27594j = -1;
        this.f27587b = AbstractC18315c.f58871a;
    }

    public C8007l(C18316d c18316d, C18318f c18318f) throws C18322j {
        this.f27593h = (byte) -1;
        this.f27594j = -1;
        this.f27589d = C8010o.f27657e;
        this.f27590e = C8009n.f27636e;
        this.f27591f = C8006k.f27568l;
        this.f27592g = Collections.EMPTY_LIST;
        AbstractC18315c.b bVar = new AbstractC18315c.b();
        C18317e c18317eM24383j = C18317e.m24383j(bVar, 1);
        boolean z10 = false;
        char c10 = 0;
        while (!z10) {
            try {
                try {
                    int iM24369n = c18316d.m24369n();
                    if (iM24369n != 0) {
                        C8006k.b bVar2 = null;
                        C8010o.b bVar3 = null;
                        C8009n.b bVar4 = null;
                        if (iM24369n == 10) {
                            if ((this.f27588c & 1) == 1) {
                                C8010o c8010o = this.f27589d;
                                c8010o.getClass();
                                bVar3 = new C8010o.b();
                                bVar3.m10515g(c8010o);
                            }
                            C8010o c8010o2 = (C8010o) c18316d.m24362g(C8010o.f27658f, c18318f);
                            this.f27589d = c8010o2;
                            if (bVar3 != null) {
                                bVar3.m10515g(c8010o2);
                                this.f27589d = bVar3.m10514f();
                            }
                            this.f27588c |= 1;
                        } else if (iM24369n == 18) {
                            if ((this.f27588c & 2) == 2) {
                                C8009n c8009n = this.f27590e;
                                c8009n.getClass();
                                bVar4 = new C8009n.b();
                                bVar4.m10509g(c8009n);
                            }
                            C8009n c8009n2 = (C8009n) c18316d.m24362g(C8009n.f27637f, c18318f);
                            this.f27590e = c8009n2;
                            if (bVar4 != null) {
                                bVar4.m10509g(c8009n2);
                                this.f27590e = bVar4.m10508f();
                            }
                            this.f27588c |= 2;
                        } else if (iM24369n == 26) {
                            if ((this.f27588c & 4) == 4) {
                                C8006k c8006k = this.f27591f;
                                c8006k.getClass();
                                bVar2 = new C8006k.b();
                                bVar2.m10499h(c8006k);
                            }
                            C8006k c8006k2 = (C8006k) c18316d.m24362g(C8006k.f27569x, c18318f);
                            this.f27591f = c8006k2;
                            if (bVar2 != null) {
                                bVar2.m10499h(c8006k2);
                                this.f27591f = bVar2.m10498g();
                            }
                            this.f27588c |= 4;
                        } else if (iM24369n != 34) {
                            if (!m24425i(c18316d, c18317eM24383j, c18318f, iM24369n)) {
                            }
                        } else {
                            int i10 = (c10 == true ? 1 : 0) & '\b';
                            c10 = c10;
                            if (i10 != 8) {
                                this.f27592g = new ArrayList();
                                c10 = '\b';
                            }
                            this.f27592g.add((C7997b) c18316d.m24362g(C7997b.f27406m0, c18318f));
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
                if (((c10 == true ? 1 : 0) & '\b') == 8) {
                    this.f27592g = Collections.unmodifiableList(this.f27592g);
                }
                try {
                    c18317eM24383j.m24384i();
                } catch (IOException unused) {
                } finally {
                    this.f27587b = bVar.m24355c();
                }
                m24424h();
                throw th2;
            }
        }
        if (((c10 == true ? 1 : 0) & '\b') == 8) {
            this.f27592g = Collections.unmodifiableList(this.f27592g);
        }
        try {
            c18317eM24383j.m24384i();
        } catch (IOException unused2) {
        } finally {
            this.f27587b = bVar.m24355c();
        }
        m24424h();
    }
}
