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

/* JADX INFO: renamed from: Yi.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8002g extends AbstractC18320h implements InterfaceC18329q {

    /* JADX INFO: renamed from: x */
    public static final C8002g f27511x;

    /* JADX INFO: renamed from: y */
    public static final a f27512y = new a();

    /* JADX INFO: renamed from: a */
    public final AbstractC18315c f27513a;

    /* JADX INFO: renamed from: b */
    public int f27514b;

    /* JADX INFO: renamed from: c */
    public int f27515c;

    /* JADX INFO: renamed from: d */
    public int f27516d;

    /* JADX INFO: renamed from: e */
    public c f27517e;

    /* JADX INFO: renamed from: f */
    public C8011p f27518f;

    /* JADX INFO: renamed from: g */
    public int f27519g;

    /* JADX INFO: renamed from: h */
    public List<C8002g> f27520h;

    /* JADX INFO: renamed from: j */
    public List<C8002g> f27521j;

    /* JADX INFO: renamed from: k */
    public byte f27522k;

    /* JADX INFO: renamed from: l */
    public int f27523l;

    /* JADX INFO: renamed from: Yi.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends AbstractC18314b<C8002g> {
        @Override // p626ej.InterfaceC18330r
        /* JADX INFO: renamed from: a */
        public final Object mo10460a(C18316d c18316d, C18318f c18318f) throws C18322j {
            return new C8002g(c18316d, c18318f);
        }
    }

    /* JADX INFO: renamed from: Yi.g$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC18320h.b<C8002g, b> implements InterfaceC18329q {

        /* JADX INFO: renamed from: b */
        public int f27524b;

        /* JADX INFO: renamed from: c */
        public int f27525c;

        /* JADX INFO: renamed from: d */
        public int f27526d;

        /* JADX INFO: renamed from: e */
        public c f27527e = c.TRUE;

        /* JADX INFO: renamed from: f */
        public C8011p f27528f = C8011p.f27665V;

        /* JADX INFO: renamed from: g */
        public int f27529g;

        /* JADX INFO: renamed from: h */
        public List<C8002g> f27530h;

        /* JADX INFO: renamed from: j */
        public List<C8002g> f27531j;

        public b() {
            List<C8002g> list = Collections.EMPTY_LIST;
            this.f27530h = list;
            this.f27531j = list;
        }

        @Override // p626ej.AbstractC18313a.a
        /* JADX INFO: renamed from: b */
        public final /* bridge */ /* synthetic */ AbstractC18313a.a mo10463d0(C18316d c18316d, C18318f c18318f) throws Throwable {
            m10493h(c18316d, c18318f);
            return this;
        }

        @Override // p626ej.InterfaceC18328p.a
        public final InterfaceC18328p build() {
            C8002g c8002gM10491f = m10491f();
            if (c8002gM10491f.isInitialized()) {
                return c8002gM10491f;
            }
            throw new C18334v();
        }

        @Override // p626ej.AbstractC18320h.b
        /* JADX INFO: renamed from: c */
        public final AbstractC18320h.b clone() {
            b bVar = new b();
            bVar.m10492g(m10491f());
            return bVar;
        }

        @Override // p626ej.AbstractC18320h.b
        public final Object clone() throws CloneNotSupportedException {
            b bVar = new b();
            bVar.m10492g(m10491f());
            return bVar;
        }

        @Override // p626ej.AbstractC18313a.a, p626ej.InterfaceC18328p.a
        /* JADX INFO: renamed from: d0 */
        public final /* bridge */ /* synthetic */ InterfaceC18328p.a mo10463d0(C18316d c18316d, C18318f c18318f) throws Throwable {
            m10493h(c18316d, c18318f);
            return this;
        }

        @Override // p626ej.AbstractC18320h.b
        /* JADX INFO: renamed from: e */
        public final /* bridge */ /* synthetic */ AbstractC18320h.b mo10464e(AbstractC18320h abstractC18320h) {
            m10492g((C8002g) abstractC18320h);
            return this;
        }

        /* JADX INFO: renamed from: f */
        public final C8002g m10491f() {
            C8002g c8002g = new C8002g(this);
            int i10 = this.f27524b;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            c8002g.f27515c = this.f27525c;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            c8002g.f27516d = this.f27526d;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            c8002g.f27517e = this.f27527e;
            if ((i10 & 8) == 8) {
                i11 |= 8;
            }
            c8002g.f27518f = this.f27528f;
            if ((i10 & 16) == 16) {
                i11 |= 16;
            }
            c8002g.f27519g = this.f27529g;
            if ((i10 & 32) == 32) {
                this.f27530h = Collections.unmodifiableList(this.f27530h);
                this.f27524b &= -33;
            }
            c8002g.f27520h = this.f27530h;
            if ((this.f27524b & 64) == 64) {
                this.f27531j = Collections.unmodifiableList(this.f27531j);
                this.f27524b &= -65;
            }
            c8002g.f27521j = this.f27531j;
            c8002g.f27514b = i11;
            return c8002g;
        }

        /* JADX INFO: renamed from: g */
        public final void m10492g(C8002g c8002g) {
            C8011p c8011p;
            if (c8002g == C8002g.f27511x) {
                return;
            }
            int i10 = c8002g.f27514b;
            if ((i10 & 1) == 1) {
                int i11 = c8002g.f27515c;
                this.f27524b = 1 | this.f27524b;
                this.f27525c = i11;
            }
            if ((i10 & 2) == 2) {
                int i12 = c8002g.f27516d;
                this.f27524b = 2 | this.f27524b;
                this.f27526d = i12;
            }
            if ((i10 & 4) == 4) {
                c cVar = c8002g.f27517e;
                cVar.getClass();
                this.f27524b = 4 | this.f27524b;
                this.f27527e = cVar;
            }
            if ((c8002g.f27514b & 8) == 8) {
                C8011p c8011p2 = c8002g.f27518f;
                if ((this.f27524b & 8) != 8 || (c8011p = this.f27528f) == C8011p.f27665V) {
                    this.f27528f = c8011p2;
                } else {
                    C8011p.c cVarM10517l = C8011p.m10517l(c8011p);
                    cVarM10517l.m10524h(c8011p2);
                    this.f27528f = cVarM10517l.m10523g();
                }
                this.f27524b |= 8;
            }
            if ((c8002g.f27514b & 16) == 16) {
                int i13 = c8002g.f27519g;
                this.f27524b = 16 | this.f27524b;
                this.f27529g = i13;
            }
            if (!c8002g.f27520h.isEmpty()) {
                if (this.f27530h.isEmpty()) {
                    this.f27530h = c8002g.f27520h;
                    this.f27524b &= -33;
                } else {
                    if ((this.f27524b & 32) != 32) {
                        this.f27530h = new ArrayList(this.f27530h);
                        this.f27524b |= 32;
                    }
                    this.f27530h.addAll(c8002g.f27520h);
                }
            }
            if (!c8002g.f27521j.isEmpty()) {
                if (this.f27531j.isEmpty()) {
                    this.f27531j = c8002g.f27521j;
                    this.f27524b &= -65;
                } else {
                    if ((this.f27524b & 64) != 64) {
                        this.f27531j = new ArrayList(this.f27531j);
                        this.f27524b |= 64;
                    }
                    this.f27531j.addAll(c8002g.f27521j);
                }
            }
            this.f58902a = this.f58902a.m24345e(c8002g.f27513a);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x001b  */
        /* JADX INFO: renamed from: h */
        public final void m10493h(C18316d c18316d, C18318f c18318f) throws Throwable {
            C8002g c8002g = null;
            try {
                try {
                    C8002g.f27512y.getClass();
                    m10492g(new C8002g(c18316d, c18318f));
                } catch (C18322j e10) {
                    C8002g c8002g2 = (C8002g) e10.f58917a;
                    try {
                        throw e10;
                    } catch (Throwable th2) {
                        th = th2;
                        c8002g = c8002g2;
                        if (c8002g != null) {
                            m10492g(c8002g);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (c8002g != null) {
                    m10492g(c8002g);
                }
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: Yi.g$c */
    /* JADX INFO: compiled from: MusicApp */
    public enum c implements C18321i.a {
        TRUE(0),
        FALSE(1),
        NULL(2);

        private static C18321i.b<c> internalValueMap = new a();
        private final int value;

        /* JADX INFO: renamed from: Yi.g$c$a */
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

    static {
        C8002g c8002g = new C8002g();
        f27511x = c8002g;
        c8002g.f27515c = 0;
        c8002g.f27516d = 0;
        c8002g.f27517e = c.TRUE;
        c8002g.f27518f = C8011p.f27665V;
        c8002g.f27519g = 0;
        List<C8002g> list = Collections.EMPTY_LIST;
        c8002g.f27520h = list;
        c8002g.f27521j = list;
    }

    public C8002g(b bVar) {
        this.f27522k = (byte) -1;
        this.f27523l = -1;
        this.f27513a = bVar.f58902a;
    }

    @Override // p626ej.InterfaceC18328p
    /* JADX INFO: renamed from: a */
    public final void mo10459a(C18317e c18317e) throws IOException {
        getSerializedSize();
        if ((this.f27514b & 1) == 1) {
            c18317e.m24387m(1, this.f27515c);
        }
        if ((this.f27514b & 2) == 2) {
            c18317e.m24387m(2, this.f27516d);
        }
        if ((this.f27514b & 4) == 4) {
            c18317e.m24386l(3, this.f27517e.getNumber());
        }
        if ((this.f27514b & 8) == 8) {
            c18317e.m24389o(4, this.f27518f);
        }
        if ((this.f27514b & 16) == 16) {
            c18317e.m24387m(5, this.f27519g);
        }
        for (int i10 = 0; i10 < this.f27520h.size(); i10++) {
            c18317e.m24389o(6, this.f27520h.get(i10));
        }
        for (int i11 = 0; i11 < this.f27521j.size(); i11++) {
            c18317e.m24389o(7, this.f27521j.get(i11));
        }
        c18317e.m24392r(this.f27513a);
    }

    @Override // p626ej.InterfaceC18328p
    public final int getSerializedSize() {
        int i10 = this.f27523l;
        if (i10 != -1) {
            return i10;
        }
        int iM24376b = (this.f27514b & 1) == 1 ? C18317e.m24376b(1, this.f27515c) : 0;
        if ((this.f27514b & 2) == 2) {
            iM24376b += C18317e.m24376b(2, this.f27516d);
        }
        if ((this.f27514b & 4) == 4) {
            iM24376b += C18317e.m24375a(3, this.f27517e.getNumber());
        }
        if ((this.f27514b & 8) == 8) {
            iM24376b += C18317e.m24378d(4, this.f27518f);
        }
        if ((this.f27514b & 16) == 16) {
            iM24376b += C18317e.m24376b(5, this.f27519g);
        }
        for (int i11 = 0; i11 < this.f27520h.size(); i11++) {
            iM24376b += C18317e.m24378d(6, this.f27520h.get(i11));
        }
        for (int i12 = 0; i12 < this.f27521j.size(); i12++) {
            iM24376b += C18317e.m24378d(7, this.f27521j.get(i12));
        }
        int size = this.f27513a.size() + iM24376b;
        this.f27523l = size;
        return size;
    }

    @Override // p626ej.InterfaceC18329q
    public final boolean isInitialized() {
        byte b10 = this.f27522k;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if ((this.f27514b & 8) == 8 && !this.f27518f.isInitialized()) {
            this.f27522k = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < this.f27520h.size(); i10++) {
            if (!this.f27520h.get(i10).isInitialized()) {
                this.f27522k = (byte) 0;
                return false;
            }
        }
        for (int i11 = 0; i11 < this.f27521j.size(); i11++) {
            if (!this.f27521j.get(i11).isInitialized()) {
                this.f27522k = (byte) 0;
                return false;
            }
        }
        this.f27522k = (byte) 1;
        return true;
    }

    @Override // p626ej.InterfaceC18328p
    public final InterfaceC18328p.a newBuilderForType() {
        return new b();
    }

    @Override // p626ej.InterfaceC18328p
    public final InterfaceC18328p.a toBuilder() {
        b bVar = new b();
        bVar.m10492g(this);
        return bVar;
    }

    public C8002g() {
        this.f27522k = (byte) -1;
        this.f27523l = -1;
        this.f27513a = AbstractC18315c.f58871a;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public C8002g(C18316d c18316d, C18318f c18318f) throws C18322j {
        this.f27522k = (byte) -1;
        this.f27523l = -1;
        boolean z10 = false;
        this.f27515c = 0;
        this.f27516d = 0;
        this.f27517e = c.TRUE;
        this.f27518f = C8011p.f27665V;
        this.f27519g = 0;
        List<C8002g> list = Collections.EMPTY_LIST;
        this.f27520h = list;
        this.f27521j = list;
        AbstractC18315c.b bVar = new AbstractC18315c.b();
        C18317e c18317eM24383j = C18317e.m24383j(bVar, 1);
        int i10 = 0;
        while (!z10) {
            try {
                try {
                    int iM24369n = c18316d.m24369n();
                    if (iM24369n != 0) {
                        if (iM24369n == 8) {
                            this.f27514b |= 1;
                            this.f27515c = c18316d.m24366k();
                        } else if (iM24369n != 16) {
                            C8011p.c cVarM10517l = null;
                            c cVar = null;
                            if (iM24369n == 24) {
                                int iM24366k = c18316d.m24366k();
                                if (iM24366k == 0) {
                                    cVar = c.TRUE;
                                } else if (iM24366k == 1) {
                                    cVar = c.FALSE;
                                } else if (iM24366k == 2) {
                                    cVar = c.NULL;
                                }
                                if (cVar == null) {
                                    c18317eM24383j.m24396v(iM24369n);
                                    c18317eM24383j.m24396v(iM24366k);
                                } else {
                                    this.f27514b |= 4;
                                    this.f27517e = cVar;
                                }
                            } else if (iM24369n == 34) {
                                if ((this.f27514b & 8) == 8) {
                                    C8011p c8011p = this.f27518f;
                                    c8011p.getClass();
                                    cVarM10517l = C8011p.m10517l(c8011p);
                                }
                                C8011p c8011p2 = (C8011p) c18316d.m24362g(C8011p.f27666W, c18318f);
                                this.f27518f = c8011p2;
                                if (cVarM10517l != null) {
                                    cVarM10517l.m10524h(c8011p2);
                                    this.f27518f = cVarM10517l.m10523g();
                                }
                                this.f27514b |= 8;
                            } else if (iM24369n != 40) {
                                a aVar = f27512y;
                                if (iM24369n == 50) {
                                    int i11 = (i10 == true ? 1 : 0) & 32;
                                    i10 = i10;
                                    if (i11 != 32) {
                                        this.f27520h = new ArrayList();
                                        i10 = (i10 == true ? 1 : 0) | 32;
                                    }
                                    this.f27520h.add((C8002g) c18316d.m24362g(aVar, c18318f));
                                } else if (iM24369n != 58) {
                                    if (!c18316d.m24372q(iM24369n, c18317eM24383j)) {
                                    }
                                } else {
                                    int i12 = (i10 == true ? 1 : 0) & 64;
                                    i10 = i10;
                                    if (i12 != 64) {
                                        this.f27521j = new ArrayList();
                                        i10 = (i10 == true ? 1 : 0) | 64;
                                    }
                                    this.f27521j.add((C8002g) c18316d.m24362g(aVar, c18318f));
                                }
                            } else {
                                this.f27514b |= 16;
                                this.f27519g = c18316d.m24366k();
                            }
                        } else {
                            this.f27514b |= 2;
                            this.f27516d = c18316d.m24366k();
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
                if (((i10 == true ? 1 : 0) & 32) == 32) {
                    this.f27520h = Collections.unmodifiableList(this.f27520h);
                }
                if (((i10 == true ? 1 : 0) & 64) == 64) {
                    this.f27521j = Collections.unmodifiableList(this.f27521j);
                }
                try {
                    c18317eM24383j.m24384i();
                } catch (IOException unused) {
                } finally {
                    this.f27513a = bVar.m24355c();
                }
                throw th2;
            }
        }
        if (((i10 == true ? 1 : 0) & 32) == 32) {
            this.f27520h = Collections.unmodifiableList(this.f27520h);
        }
        if (((i10 == true ? 1 : 0) & 64) == 64) {
            this.f27521j = Collections.unmodifiableList(this.f27521j);
        }
        try {
            c18317eM24383j.m24384i();
        } catch (IOException unused2) {
        } finally {
            this.f27513a = bVar.m24355c();
        }
    }
}
