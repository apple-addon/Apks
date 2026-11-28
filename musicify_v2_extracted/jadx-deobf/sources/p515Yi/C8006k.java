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

/* JADX INFO: renamed from: Yi.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8006k extends AbstractC18320h.d<C8006k> {

    /* JADX INFO: renamed from: l */
    public static final C8006k f27568l;

    /* JADX INFO: renamed from: x */
    public static final a f27569x = new a();

    /* JADX INFO: renamed from: b */
    public final AbstractC18315c f27570b;

    /* JADX INFO: renamed from: c */
    public int f27571c;

    /* JADX INFO: renamed from: d */
    public List<C8003h> f27572d;

    /* JADX INFO: renamed from: e */
    public List<C8008m> f27573e;

    /* JADX INFO: renamed from: f */
    public List<C8012q> f27574f;

    /* JADX INFO: renamed from: g */
    public C8014s f27575g;

    /* JADX INFO: renamed from: h */
    public C8017v f27576h;

    /* JADX INFO: renamed from: j */
    public byte f27577j;

    /* JADX INFO: renamed from: k */
    public int f27578k;

    /* JADX INFO: renamed from: Yi.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends AbstractC18314b<C8006k> {
        @Override // p626ej.InterfaceC18330r
        /* JADX INFO: renamed from: a */
        public final Object mo10460a(C18316d c18316d, C18318f c18318f) throws C18322j {
            return new C8006k(c18316d, c18318f);
        }
    }

    /* JADX INFO: renamed from: Yi.k$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC18320h.c<C8006k, b> {

        /* JADX INFO: renamed from: d */
        public int f27579d;

        /* JADX INFO: renamed from: e */
        public List<C8003h> f27580e;

        /* JADX INFO: renamed from: f */
        public List<C8008m> f27581f;

        /* JADX INFO: renamed from: g */
        public List<C8012q> f27582g;

        /* JADX INFO: renamed from: h */
        public C8014s f27583h;

        /* JADX INFO: renamed from: j */
        public C8017v f27584j;

        public b() {
            List list = Collections.EMPTY_LIST;
            this.f27580e = list;
            this.f27581f = list;
            this.f27582g = list;
            this.f27583h = C8014s.f27760g;
            this.f27584j = C8017v.f27809e;
        }

        @Override // p626ej.AbstractC18313a.a
        /* JADX INFO: renamed from: b */
        public final /* bridge */ /* synthetic */ AbstractC18313a.a mo10463d0(C18316d c18316d, C18318f c18318f) throws Throwable {
            m10500i(c18316d, c18318f);
            return this;
        }

        @Override // p626ej.InterfaceC18328p.a
        public final InterfaceC18328p build() {
            C8006k c8006kM10498g = m10498g();
            if (c8006kM10498g.isInitialized()) {
                return c8006kM10498g;
            }
            throw new C18334v();
        }

        @Override // p626ej.AbstractC18320h.b
        /* JADX INFO: renamed from: c */
        public final AbstractC18320h.b clone() {
            b bVar = new b();
            bVar.m10499h(m10498g());
            return bVar;
        }

        @Override // p626ej.AbstractC18320h.b
        public final Object clone() throws CloneNotSupportedException {
            b bVar = new b();
            bVar.m10499h(m10498g());
            return bVar;
        }

        @Override // p626ej.AbstractC18313a.a, p626ej.InterfaceC18328p.a
        /* JADX INFO: renamed from: d0 */
        public final /* bridge */ /* synthetic */ InterfaceC18328p.a mo10463d0(C18316d c18316d, C18318f c18318f) throws Throwable {
            m10500i(c18316d, c18318f);
            return this;
        }

        @Override // p626ej.AbstractC18320h.b
        /* JADX INFO: renamed from: e */
        public final /* bridge */ /* synthetic */ AbstractC18320h.b mo10464e(AbstractC18320h abstractC18320h) {
            m10499h((C8006k) abstractC18320h);
            return this;
        }

        /* JADX INFO: renamed from: g */
        public final C8006k m10498g() {
            C8006k c8006k = new C8006k(this);
            int i10 = this.f27579d;
            if ((i10 & 1) == 1) {
                this.f27580e = Collections.unmodifiableList(this.f27580e);
                this.f27579d &= -2;
            }
            c8006k.f27572d = this.f27580e;
            if ((this.f27579d & 2) == 2) {
                this.f27581f = Collections.unmodifiableList(this.f27581f);
                this.f27579d &= -3;
            }
            c8006k.f27573e = this.f27581f;
            if ((this.f27579d & 4) == 4) {
                this.f27582g = Collections.unmodifiableList(this.f27582g);
                this.f27579d &= -5;
            }
            c8006k.f27574f = this.f27582g;
            int i11 = (i10 & 8) != 8 ? 0 : 1;
            c8006k.f27575g = this.f27583h;
            if ((i10 & 16) == 16) {
                i11 |= 2;
            }
            c8006k.f27576h = this.f27584j;
            c8006k.f27571c = i11;
            return c8006k;
        }

        /* JADX INFO: renamed from: h */
        public final void m10499h(C8006k c8006k) {
            C8017v c8017v;
            C8014s c8014s;
            if (c8006k == C8006k.f27568l) {
                return;
            }
            if (!c8006k.f27572d.isEmpty()) {
                if (this.f27580e.isEmpty()) {
                    this.f27580e = c8006k.f27572d;
                    this.f27579d &= -2;
                } else {
                    if ((this.f27579d & 1) != 1) {
                        this.f27580e = new ArrayList(this.f27580e);
                        this.f27579d |= 1;
                    }
                    this.f27580e.addAll(c8006k.f27572d);
                }
            }
            if (!c8006k.f27573e.isEmpty()) {
                if (this.f27581f.isEmpty()) {
                    this.f27581f = c8006k.f27573e;
                    this.f27579d &= -3;
                } else {
                    if ((this.f27579d & 2) != 2) {
                        this.f27581f = new ArrayList(this.f27581f);
                        this.f27579d |= 2;
                    }
                    this.f27581f.addAll(c8006k.f27573e);
                }
            }
            if (!c8006k.f27574f.isEmpty()) {
                if (this.f27582g.isEmpty()) {
                    this.f27582g = c8006k.f27574f;
                    this.f27579d &= -5;
                } else {
                    if ((this.f27579d & 4) != 4) {
                        this.f27582g = new ArrayList(this.f27582g);
                        this.f27579d |= 4;
                    }
                    this.f27582g.addAll(c8006k.f27574f);
                }
            }
            if ((c8006k.f27571c & 1) == 1) {
                C8014s c8014s2 = c8006k.f27575g;
                if ((this.f27579d & 8) != 8 || (c8014s = this.f27583h) == C8014s.f27760g) {
                    this.f27583h = c8014s2;
                } else {
                    C8014s.b bVarM10532d = C8014s.m10532d(c8014s);
                    bVarM10532d.m10535g(c8014s2);
                    this.f27583h = bVarM10532d.m10534f();
                }
                this.f27579d |= 8;
            }
            if ((c8006k.f27571c & 2) == 2) {
                C8017v c8017v2 = c8006k.f27576h;
                if ((this.f27579d & 16) != 16 || (c8017v = this.f27584j) == C8017v.f27809e) {
                    this.f27584j = c8017v2;
                } else {
                    C8017v.b bVar = new C8017v.b();
                    bVar.m10545g(c8017v);
                    bVar.m10545g(c8017v2);
                    this.f27584j = bVar.m10544f();
                }
                this.f27579d |= 16;
            }
            m24419f(c8006k);
            this.f58902a = this.f58902a.m24345e(c8006k.f27570b);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x001b  */
        /* JADX INFO: renamed from: i */
        public final void m10500i(C18316d c18316d, C18318f c18318f) throws Throwable {
            C8006k c8006k = null;
            try {
                try {
                    C8006k.f27569x.getClass();
                    m10499h(new C8006k(c18316d, c18318f));
                } catch (C18322j e10) {
                    C8006k c8006k2 = (C8006k) e10.f58917a;
                    try {
                        throw e10;
                    } catch (Throwable th2) {
                        th = th2;
                        c8006k = c8006k2;
                        if (c8006k != null) {
                            m10499h(c8006k);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (c8006k != null) {
                    m10499h(c8006k);
                }
                throw th;
            }
        }
    }

    static {
        C8006k c8006k = new C8006k(0);
        f27568l = c8006k;
        List list = Collections.EMPTY_LIST;
        c8006k.f27572d = list;
        c8006k.f27573e = list;
        c8006k.f27574f = list;
        c8006k.f27575g = C8014s.f27760g;
        c8006k.f27576h = C8017v.f27809e;
    }

    public C8006k() {
        throw null;
    }

    public C8006k(b bVar) {
        super(bVar);
        this.f27577j = (byte) -1;
        this.f27578k = -1;
        this.f27570b = bVar.f58902a;
    }

    @Override // p626ej.InterfaceC18328p
    /* JADX INFO: renamed from: a */
    public final void mo10459a(C18317e c18317e) throws IOException {
        getSerializedSize();
        AbstractC18320h.d.a aVar = new AbstractC18320h.d.a(this);
        for (int i10 = 0; i10 < this.f27572d.size(); i10++) {
            c18317e.m24389o(3, this.f27572d.get(i10));
        }
        for (int i11 = 0; i11 < this.f27573e.size(); i11++) {
            c18317e.m24389o(4, this.f27573e.get(i11));
        }
        for (int i12 = 0; i12 < this.f27574f.size(); i12++) {
            c18317e.m24389o(5, this.f27574f.get(i12));
        }
        if ((this.f27571c & 1) == 1) {
            c18317e.m24389o(30, this.f27575g);
        }
        if ((this.f27571c & 2) == 2) {
            c18317e.m24389o(32, this.f27576h);
        }
        aVar.m24427a(200, c18317e);
        c18317e.m24392r(this.f27570b);
    }

    @Override // p626ej.InterfaceC18329q
    public final InterfaceC18328p getDefaultInstanceForType() {
        return f27568l;
    }

    @Override // p626ej.InterfaceC18328p
    public final int getSerializedSize() {
        int i10 = this.f27578k;
        if (i10 != -1) {
            return i10;
        }
        int iM24378d = 0;
        for (int i11 = 0; i11 < this.f27572d.size(); i11++) {
            iM24378d += C18317e.m24378d(3, this.f27572d.get(i11));
        }
        for (int i12 = 0; i12 < this.f27573e.size(); i12++) {
            iM24378d += C18317e.m24378d(4, this.f27573e.get(i12));
        }
        for (int i13 = 0; i13 < this.f27574f.size(); i13++) {
            iM24378d += C18317e.m24378d(5, this.f27574f.get(i13));
        }
        if ((this.f27571c & 1) == 1) {
            iM24378d += C18317e.m24378d(30, this.f27575g);
        }
        if ((this.f27571c & 2) == 2) {
            iM24378d += C18317e.m24378d(32, this.f27576h);
        }
        int size = this.f27570b.size() + m24421e() + iM24378d;
        this.f27578k = size;
        return size;
    }

    @Override // p626ej.InterfaceC18329q
    public final boolean isInitialized() {
        byte b10 = this.f27577j;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < this.f27572d.size(); i10++) {
            if (!this.f27572d.get(i10).isInitialized()) {
                this.f27577j = (byte) 0;
                return false;
            }
        }
        for (int i11 = 0; i11 < this.f27573e.size(); i11++) {
            if (!this.f27573e.get(i11).isInitialized()) {
                this.f27577j = (byte) 0;
                return false;
            }
        }
        for (int i12 = 0; i12 < this.f27574f.size(); i12++) {
            if (!this.f27574f.get(i12).isInitialized()) {
                this.f27577j = (byte) 0;
                return false;
            }
        }
        if ((this.f27571c & 1) == 1 && !this.f27575g.isInitialized()) {
            this.f27577j = (byte) 0;
            return false;
        }
        if (m24420d()) {
            this.f27577j = (byte) 1;
            return true;
        }
        this.f27577j = (byte) 0;
        return false;
    }

    @Override // p626ej.InterfaceC18328p
    public final InterfaceC18328p.a newBuilderForType() {
        return new b();
    }

    @Override // p626ej.InterfaceC18328p
    public final InterfaceC18328p.a toBuilder() {
        b bVar = new b();
        bVar.m10499h(this);
        return bVar;
    }

    public C8006k(int i10) {
        this.f27577j = (byte) -1;
        this.f27578k = -1;
        this.f27570b = AbstractC18315c.f58871a;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public C8006k(C18316d c18316d, C18318f c18318f) throws C18322j {
        this.f27577j = (byte) -1;
        this.f27578k = -1;
        List list = Collections.EMPTY_LIST;
        this.f27572d = list;
        this.f27573e = list;
        this.f27574f = list;
        this.f27575g = C8014s.f27760g;
        this.f27576h = C8017v.f27809e;
        AbstractC18315c.b bVar = new AbstractC18315c.b();
        C18317e c18317eM24383j = C18317e.m24383j(bVar, 1);
        boolean z10 = false;
        int i10 = 0;
        while (!z10) {
            try {
                try {
                    int iM24369n = c18316d.m24369n();
                    if (iM24369n != 0) {
                        if (iM24369n == 26) {
                            int i11 = (i10 == true ? 1 : 0) & 1;
                            i10 = i10;
                            if (i11 != 1) {
                                this.f27572d = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | 1;
                            }
                            this.f27572d.add((C8003h) c18316d.m24362g(C8003h.f27533X, c18318f));
                        } else if (iM24369n == 34) {
                            int i12 = (i10 == true ? 1 : 0) & 2;
                            i10 = i10;
                            if (i12 != 2) {
                                this.f27573e = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | 2;
                            }
                            this.f27573e.add((C8008m) c18316d.m24362g(C8008m.f27601X, c18318f));
                        } else if (iM24369n != 42) {
                            C8017v.b bVar2 = null;
                            C8014s.b bVarM10532d = null;
                            if (iM24369n == 242) {
                                if ((this.f27571c & 1) == 1) {
                                    C8014s c8014s = this.f27575g;
                                    c8014s.getClass();
                                    bVarM10532d = C8014s.m10532d(c8014s);
                                }
                                C8014s c8014s2 = (C8014s) c18316d.m24362g(C8014s.f27761h, c18318f);
                                this.f27575g = c8014s2;
                                if (bVarM10532d != null) {
                                    bVarM10532d.m10535g(c8014s2);
                                    this.f27575g = bVarM10532d.m10534f();
                                }
                                this.f27571c |= 1;
                            } else if (iM24369n != 258) {
                                if (!m24425i(c18316d, c18317eM24383j, c18318f, iM24369n)) {
                                }
                            } else {
                                if ((this.f27571c & 2) == 2) {
                                    C8017v c8017v = this.f27576h;
                                    c8017v.getClass();
                                    bVar2 = new C8017v.b();
                                    bVar2.m10545g(c8017v);
                                }
                                C8017v c8017v2 = (C8017v) c18316d.m24362g(C8017v.f27810f, c18318f);
                                this.f27576h = c8017v2;
                                if (bVar2 != null) {
                                    bVar2.m10545g(c8017v2);
                                    this.f27576h = bVar2.m10544f();
                                }
                                this.f27571c |= 2;
                            }
                        } else {
                            int i13 = (i10 == true ? 1 : 0) & 4;
                            i10 = i10;
                            if (i13 != 4) {
                                this.f27574f = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | 4;
                            }
                            this.f27574f.add((C8012q) c18316d.m24362g(C8012q.f27715M, c18318f));
                        }
                    }
                    z10 = true;
                } catch (Throwable th2) {
                    if (((i10 == true ? 1 : 0) & 1) == 1) {
                        this.f27572d = Collections.unmodifiableList(this.f27572d);
                    }
                    if (((i10 == true ? 1 : 0) & 2) == 2) {
                        this.f27573e = Collections.unmodifiableList(this.f27573e);
                    }
                    if (((i10 == true ? 1 : 0) & 4) == 4) {
                        this.f27574f = Collections.unmodifiableList(this.f27574f);
                    }
                    try {
                        c18317eM24383j.m24384i();
                    } catch (IOException unused) {
                    } finally {
                        this.f27570b = bVar.m24355c();
                    }
                    m24424h();
                    throw th2;
                }
            } catch (C18322j e10) {
                e10.f58917a = this;
                throw e10;
            } catch (IOException e11) {
                C18322j c18322j = new C18322j(e11.getMessage());
                c18322j.f58917a = this;
                throw c18322j;
            }
        }
        if (((i10 == true ? 1 : 0) & 1) == 1) {
            this.f27572d = Collections.unmodifiableList(this.f27572d);
        }
        if (((i10 == true ? 1 : 0) & 2) == 2) {
            this.f27573e = Collections.unmodifiableList(this.f27573e);
        }
        if (((i10 == true ? 1 : 0) & 4) == 4) {
            this.f27574f = Collections.unmodifiableList(this.f27574f);
        }
        try {
            c18317eM24383j.m24384i();
        } catch (IOException unused2) {
        } finally {
            this.f27570b = bVar.m24355c();
        }
        m24424h();
    }
}
