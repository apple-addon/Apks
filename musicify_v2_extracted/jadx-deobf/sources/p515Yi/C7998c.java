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

/* JADX INFO: renamed from: Yi.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7998c extends AbstractC18320h.d<C7998c> {

    /* JADX INFO: renamed from: j */
    public static final C7998c f27466j;

    /* JADX INFO: renamed from: k */
    public static final a f27467k = new a();

    /* JADX INFO: renamed from: b */
    public final AbstractC18315c f27468b;

    /* JADX INFO: renamed from: c */
    public int f27469c;

    /* JADX INFO: renamed from: d */
    public int f27470d;

    /* JADX INFO: renamed from: e */
    public List<C8015t> f27471e;

    /* JADX INFO: renamed from: f */
    public List<Integer> f27472f;

    /* JADX INFO: renamed from: g */
    public byte f27473g;

    /* JADX INFO: renamed from: h */
    public int f27474h;

    /* JADX INFO: renamed from: Yi.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends AbstractC18314b<C7998c> {
        @Override // p626ej.InterfaceC18330r
        /* JADX INFO: renamed from: a */
        public final Object mo10460a(C18316d c18316d, C18318f c18318f) throws C18322j {
            return new C7998c(c18316d, c18318f);
        }
    }

    /* JADX INFO: renamed from: Yi.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC18320h.c<C7998c, b> {

        /* JADX INFO: renamed from: d */
        public int f27475d;

        /* JADX INFO: renamed from: e */
        public int f27476e = 6;

        /* JADX INFO: renamed from: f */
        public List<C8015t> f27477f;

        /* JADX INFO: renamed from: g */
        public List<Integer> f27478g;

        public b() {
            List list = Collections.EMPTY_LIST;
            this.f27477f = list;
            this.f27478g = list;
        }

        @Override // p626ej.AbstractC18313a.a
        /* JADX INFO: renamed from: b */
        public final /* bridge */ /* synthetic */ AbstractC18313a.a mo10463d0(C18316d c18316d, C18318f c18318f) throws Throwable {
            m10482i(c18316d, c18318f);
            return this;
        }

        @Override // p626ej.InterfaceC18328p.a
        public final InterfaceC18328p build() {
            C7998c c7998cM10480g = m10480g();
            if (c7998cM10480g.isInitialized()) {
                return c7998cM10480g;
            }
            throw new C18334v();
        }

        @Override // p626ej.AbstractC18320h.b
        /* JADX INFO: renamed from: c */
        public final AbstractC18320h.b clone() {
            b bVar = new b();
            bVar.m10481h(m10480g());
            return bVar;
        }

        @Override // p626ej.AbstractC18320h.b
        public final Object clone() throws CloneNotSupportedException {
            b bVar = new b();
            bVar.m10481h(m10480g());
            return bVar;
        }

        @Override // p626ej.AbstractC18313a.a, p626ej.InterfaceC18328p.a
        /* JADX INFO: renamed from: d0 */
        public final /* bridge */ /* synthetic */ InterfaceC18328p.a mo10463d0(C18316d c18316d, C18318f c18318f) throws Throwable {
            m10482i(c18316d, c18318f);
            return this;
        }

        @Override // p626ej.AbstractC18320h.b
        /* JADX INFO: renamed from: e */
        public final /* bridge */ /* synthetic */ AbstractC18320h.b mo10464e(AbstractC18320h abstractC18320h) {
            m10481h((C7998c) abstractC18320h);
            return this;
        }

        /* JADX INFO: renamed from: g */
        public final C7998c m10480g() {
            C7998c c7998c = new C7998c(this);
            int i10 = this.f27475d;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            c7998c.f27470d = this.f27476e;
            if ((i10 & 2) == 2) {
                this.f27477f = Collections.unmodifiableList(this.f27477f);
                this.f27475d &= -3;
            }
            c7998c.f27471e = this.f27477f;
            if ((this.f27475d & 4) == 4) {
                this.f27478g = Collections.unmodifiableList(this.f27478g);
                this.f27475d &= -5;
            }
            c7998c.f27472f = this.f27478g;
            c7998c.f27469c = i11;
            return c7998c;
        }

        /* JADX INFO: renamed from: h */
        public final void m10481h(C7998c c7998c) {
            if (c7998c == C7998c.f27466j) {
                return;
            }
            if ((c7998c.f27469c & 1) == 1) {
                int i10 = c7998c.f27470d;
                this.f27475d = 1 | this.f27475d;
                this.f27476e = i10;
            }
            if (!c7998c.f27471e.isEmpty()) {
                if (this.f27477f.isEmpty()) {
                    this.f27477f = c7998c.f27471e;
                    this.f27475d &= -3;
                } else {
                    if ((this.f27475d & 2) != 2) {
                        this.f27477f = new ArrayList(this.f27477f);
                        this.f27475d |= 2;
                    }
                    this.f27477f.addAll(c7998c.f27471e);
                }
            }
            if (!c7998c.f27472f.isEmpty()) {
                if (this.f27478g.isEmpty()) {
                    this.f27478g = c7998c.f27472f;
                    this.f27475d &= -5;
                } else {
                    if ((this.f27475d & 4) != 4) {
                        this.f27478g = new ArrayList(this.f27478g);
                        this.f27475d |= 4;
                    }
                    this.f27478g.addAll(c7998c.f27472f);
                }
            }
            m24419f(c7998c);
            this.f58902a = this.f58902a.m24345e(c7998c.f27468b);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x001b  */
        /* JADX INFO: renamed from: i */
        public final void m10482i(C18316d c18316d, C18318f c18318f) throws Throwable {
            C7998c c7998c = null;
            try {
                try {
                    C7998c.f27467k.getClass();
                    m10481h(new C7998c(c18316d, c18318f));
                } catch (C18322j e10) {
                    C7998c c7998c2 = (C7998c) e10.f58917a;
                    try {
                        throw e10;
                    } catch (Throwable th2) {
                        th = th2;
                        c7998c = c7998c2;
                        if (c7998c != null) {
                            m10481h(c7998c);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (c7998c != null) {
                    m10481h(c7998c);
                }
                throw th;
            }
        }
    }

    static {
        C7998c c7998c = new C7998c(0);
        f27466j = c7998c;
        c7998c.f27470d = 6;
        List list = Collections.EMPTY_LIST;
        c7998c.f27471e = list;
        c7998c.f27472f = list;
    }

    public C7998c() {
        throw null;
    }

    public C7998c(b bVar) {
        super(bVar);
        this.f27473g = (byte) -1;
        this.f27474h = -1;
        this.f27468b = bVar.f58902a;
    }

    @Override // p626ej.InterfaceC18328p
    /* JADX INFO: renamed from: a */
    public final void mo10459a(C18317e c18317e) throws IOException {
        getSerializedSize();
        AbstractC18320h.d.a aVar = new AbstractC18320h.d.a(this);
        if ((this.f27469c & 1) == 1) {
            c18317e.m24387m(1, this.f27470d);
        }
        for (int i10 = 0; i10 < this.f27471e.size(); i10++) {
            c18317e.m24389o(2, this.f27471e.get(i10));
        }
        for (int i11 = 0; i11 < this.f27472f.size(); i11++) {
            c18317e.m24387m(31, this.f27472f.get(i11).intValue());
        }
        aVar.m24427a(19000, c18317e);
        c18317e.m24392r(this.f27468b);
    }

    @Override // p626ej.InterfaceC18329q
    public final InterfaceC18328p getDefaultInstanceForType() {
        return f27466j;
    }

    @Override // p626ej.InterfaceC18328p
    public final int getSerializedSize() {
        int i10 = this.f27474h;
        if (i10 != -1) {
            return i10;
        }
        int iM24376b = (this.f27469c & 1) == 1 ? C18317e.m24376b(1, this.f27470d) : 0;
        for (int i11 = 0; i11 < this.f27471e.size(); i11++) {
            iM24376b += C18317e.m24378d(2, this.f27471e.get(i11));
        }
        int iM24377c = 0;
        for (int i12 = 0; i12 < this.f27472f.size(); i12++) {
            iM24377c += C18317e.m24377c(this.f27472f.get(i12).intValue());
        }
        int size = this.f27468b.size() + m24421e() + (this.f27472f.size() * 2) + iM24376b + iM24377c;
        this.f27474h = size;
        return size;
    }

    @Override // p626ej.InterfaceC18329q
    public final boolean isInitialized() {
        byte b10 = this.f27473g;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < this.f27471e.size(); i10++) {
            if (!this.f27471e.get(i10).isInitialized()) {
                this.f27473g = (byte) 0;
                return false;
            }
        }
        if (m24420d()) {
            this.f27473g = (byte) 1;
            return true;
        }
        this.f27473g = (byte) 0;
        return false;
    }

    @Override // p626ej.InterfaceC18328p
    public final InterfaceC18328p.a newBuilderForType() {
        return new b();
    }

    @Override // p626ej.InterfaceC18328p
    public final InterfaceC18328p.a toBuilder() {
        b bVar = new b();
        bVar.m10481h(this);
        return bVar;
    }

    public C7998c(int i10) {
        this.f27473g = (byte) -1;
        this.f27474h = -1;
        this.f27468b = AbstractC18315c.f58871a;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public C7998c(C18316d c18316d, C18318f c18318f) throws C18322j {
        this.f27473g = (byte) -1;
        this.f27474h = -1;
        this.f27470d = 6;
        List list = Collections.EMPTY_LIST;
        this.f27471e = list;
        this.f27472f = list;
        AbstractC18315c.b bVar = new AbstractC18315c.b();
        C18317e c18317eM24383j = C18317e.m24383j(bVar, 1);
        boolean z10 = false;
        int i10 = 0;
        while (!z10) {
            try {
                try {
                    int iM24369n = c18316d.m24369n();
                    if (iM24369n != 0) {
                        if (iM24369n == 8) {
                            this.f27469c |= 1;
                            this.f27470d = c18316d.m24366k();
                        } else if (iM24369n == 18) {
                            if ((i10 & 2) != 2) {
                                this.f27471e = new ArrayList();
                                i10 |= 2;
                            }
                            this.f27471e.add((C8015t) c18316d.m24362g(C8015t.f27772y, c18318f));
                        } else if (iM24369n == 248) {
                            if ((i10 & 4) != 4) {
                                this.f27472f = new ArrayList();
                                i10 |= 4;
                            }
                            this.f27472f.add(Integer.valueOf(c18316d.m24366k()));
                        } else if (iM24369n != 250) {
                            if (!m24425i(c18316d, c18317eM24383j, c18318f, iM24369n)) {
                            }
                        } else {
                            int iM24359d = c18316d.m24359d(c18316d.m24366k());
                            if ((i10 & 4) != 4 && c18316d.m24357b() > 0) {
                                this.f27472f = new ArrayList();
                                i10 |= 4;
                            }
                            while (c18316d.m24357b() > 0) {
                                this.f27472f.add(Integer.valueOf(c18316d.m24366k()));
                            }
                            c18316d.m24358c(iM24359d);
                        }
                    }
                    z10 = true;
                } catch (Throwable th2) {
                    if ((i10 & 2) == 2) {
                        this.f27471e = Collections.unmodifiableList(this.f27471e);
                    }
                    if ((i10 & 4) == 4) {
                        this.f27472f = Collections.unmodifiableList(this.f27472f);
                    }
                    try {
                        c18317eM24383j.m24384i();
                    } catch (IOException unused) {
                    } finally {
                        this.f27468b = bVar.m24355c();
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
        if ((i10 & 2) == 2) {
            this.f27471e = Collections.unmodifiableList(this.f27471e);
        }
        if ((i10 & 4) == 4) {
            this.f27472f = Collections.unmodifiableList(this.f27472f);
        }
        try {
            c18317eM24383j.m24384i();
        } catch (IOException unused2) {
        } finally {
            this.f27468b = bVar.m24355c();
        }
        m24424h();
    }
}
