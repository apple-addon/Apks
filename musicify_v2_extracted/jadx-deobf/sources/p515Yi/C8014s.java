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
import p626ej.InterfaceC18329q;

/* JADX INFO: renamed from: Yi.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8014s extends AbstractC18320h implements InterfaceC18329q {

    /* JADX INFO: renamed from: g */
    public static final C8014s f27760g;

    /* JADX INFO: renamed from: h */
    public static final a f27761h = new a();

    /* JADX INFO: renamed from: a */
    public final AbstractC18315c f27762a;

    /* JADX INFO: renamed from: b */
    public int f27763b;

    /* JADX INFO: renamed from: c */
    public List<C8011p> f27764c;

    /* JADX INFO: renamed from: d */
    public int f27765d;

    /* JADX INFO: renamed from: e */
    public byte f27766e;

    /* JADX INFO: renamed from: f */
    public int f27767f;

    /* JADX INFO: renamed from: Yi.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends AbstractC18314b<C8014s> {
        @Override // p626ej.InterfaceC18330r
        /* JADX INFO: renamed from: a */
        public final Object mo10460a(C18316d c18316d, C18318f c18318f) throws C18322j {
            return new C8014s(c18316d, c18318f);
        }
    }

    /* JADX INFO: renamed from: Yi.s$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC18320h.b<C8014s, b> implements InterfaceC18329q {

        /* JADX INFO: renamed from: b */
        public int f27768b;

        /* JADX INFO: renamed from: c */
        public List<C8011p> f27769c = Collections.EMPTY_LIST;

        /* JADX INFO: renamed from: d */
        public int f27770d = -1;

        @Override // p626ej.AbstractC18313a.a
        /* JADX INFO: renamed from: b */
        public final /* bridge */ /* synthetic */ AbstractC18313a.a mo10463d0(C18316d c18316d, C18318f c18318f) throws Throwable {
            m10536h(c18316d, c18318f);
            return this;
        }

        @Override // p626ej.InterfaceC18328p.a
        public final InterfaceC18328p build() {
            C8014s c8014sM10534f = m10534f();
            if (c8014sM10534f.isInitialized()) {
                return c8014sM10534f;
            }
            throw new C18334v();
        }

        @Override // p626ej.AbstractC18320h.b
        /* JADX INFO: renamed from: c */
        public final AbstractC18320h.b clone() {
            b bVar = new b();
            bVar.m10535g(m10534f());
            return bVar;
        }

        @Override // p626ej.AbstractC18320h.b
        public final Object clone() throws CloneNotSupportedException {
            b bVar = new b();
            bVar.m10535g(m10534f());
            return bVar;
        }

        @Override // p626ej.AbstractC18313a.a, p626ej.InterfaceC18328p.a
        /* JADX INFO: renamed from: d0 */
        public final /* bridge */ /* synthetic */ InterfaceC18328p.a mo10463d0(C18316d c18316d, C18318f c18318f) throws Throwable {
            m10536h(c18316d, c18318f);
            return this;
        }

        @Override // p626ej.AbstractC18320h.b
        /* JADX INFO: renamed from: e */
        public final /* bridge */ /* synthetic */ AbstractC18320h.b mo10464e(AbstractC18320h abstractC18320h) {
            m10535g((C8014s) abstractC18320h);
            return this;
        }

        /* JADX INFO: renamed from: f */
        public final C8014s m10534f() {
            C8014s c8014s = new C8014s(this);
            int i10 = this.f27768b;
            if ((i10 & 1) == 1) {
                this.f27769c = Collections.unmodifiableList(this.f27769c);
                this.f27768b &= -2;
            }
            c8014s.f27764c = this.f27769c;
            int i11 = (i10 & 2) != 2 ? 0 : 1;
            c8014s.f27765d = this.f27770d;
            c8014s.f27763b = i11;
            return c8014s;
        }

        /* JADX INFO: renamed from: g */
        public final void m10535g(C8014s c8014s) {
            if (c8014s == C8014s.f27760g) {
                return;
            }
            if (!c8014s.f27764c.isEmpty()) {
                if (this.f27769c.isEmpty()) {
                    this.f27769c = c8014s.f27764c;
                    this.f27768b &= -2;
                } else {
                    if ((this.f27768b & 1) != 1) {
                        this.f27769c = new ArrayList(this.f27769c);
                        this.f27768b |= 1;
                    }
                    this.f27769c.addAll(c8014s.f27764c);
                }
            }
            if ((c8014s.f27763b & 1) == 1) {
                int i10 = c8014s.f27765d;
                this.f27768b |= 2;
                this.f27770d = i10;
            }
            this.f58902a = this.f58902a.m24345e(c8014s.f27762a);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x001b  */
        /* JADX INFO: renamed from: h */
        public final void m10536h(C18316d c18316d, C18318f c18318f) throws Throwable {
            C8014s c8014s = null;
            try {
                try {
                    C8014s.f27761h.getClass();
                    m10535g(new C8014s(c18316d, c18318f));
                } catch (C18322j e10) {
                    C8014s c8014s2 = (C8014s) e10.f58917a;
                    try {
                        throw e10;
                    } catch (Throwable th2) {
                        th = th2;
                        c8014s = c8014s2;
                        if (c8014s != null) {
                            m10535g(c8014s);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (c8014s != null) {
                    m10535g(c8014s);
                }
                throw th;
            }
        }
    }

    static {
        C8014s c8014s = new C8014s();
        f27760g = c8014s;
        c8014s.f27764c = Collections.EMPTY_LIST;
        c8014s.f27765d = -1;
    }

    public C8014s(b bVar) {
        this.f27766e = (byte) -1;
        this.f27767f = -1;
        this.f27762a = bVar.f58902a;
    }

    /* JADX INFO: renamed from: d */
    public static b m10532d(C8014s c8014s) {
        b bVar = new b();
        bVar.m10535g(c8014s);
        return bVar;
    }

    @Override // p626ej.InterfaceC18328p
    /* JADX INFO: renamed from: a */
    public final void mo10459a(C18317e c18317e) throws IOException {
        getSerializedSize();
        for (int i10 = 0; i10 < this.f27764c.size(); i10++) {
            c18317e.m24389o(1, this.f27764c.get(i10));
        }
        if ((this.f27763b & 1) == 1) {
            c18317e.m24387m(2, this.f27765d);
        }
        c18317e.m24392r(this.f27762a);
    }

    /* JADX INFO: renamed from: e */
    public final b m10533e() {
        return m10532d(this);
    }

    @Override // p626ej.InterfaceC18328p
    public final int getSerializedSize() {
        int i10 = this.f27767f;
        if (i10 != -1) {
            return i10;
        }
        int iM24376b = 0;
        for (int i11 = 0; i11 < this.f27764c.size(); i11++) {
            iM24376b += C18317e.m24378d(1, this.f27764c.get(i11));
        }
        if ((this.f27763b & 1) == 1) {
            iM24376b += C18317e.m24376b(2, this.f27765d);
        }
        int size = this.f27762a.size() + iM24376b;
        this.f27767f = size;
        return size;
    }

    @Override // p626ej.InterfaceC18329q
    public final boolean isInitialized() {
        byte b10 = this.f27766e;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < this.f27764c.size(); i10++) {
            if (!this.f27764c.get(i10).isInitialized()) {
                this.f27766e = (byte) 0;
                return false;
            }
        }
        this.f27766e = (byte) 1;
        return true;
    }

    @Override // p626ej.InterfaceC18328p
    public final InterfaceC18328p.a newBuilderForType() {
        return new b();
    }

    @Override // p626ej.InterfaceC18328p
    public final InterfaceC18328p.a toBuilder() {
        return m10532d(this);
    }

    public C8014s() {
        this.f27766e = (byte) -1;
        this.f27767f = -1;
        this.f27762a = AbstractC18315c.f58871a;
    }

    public C8014s(C18316d c18316d, C18318f c18318f) throws C18322j {
        this.f27766e = (byte) -1;
        this.f27767f = -1;
        this.f27764c = Collections.EMPTY_LIST;
        this.f27765d = -1;
        AbstractC18315c.b bVar = new AbstractC18315c.b();
        C18317e c18317eM24383j = C18317e.m24383j(bVar, 1);
        boolean z10 = false;
        boolean z11 = false;
        while (!z10) {
            try {
                try {
                    int iM24369n = c18316d.m24369n();
                    if (iM24369n != 0) {
                        if (iM24369n == 10) {
                            if (!z11) {
                                this.f27764c = new ArrayList();
                                z11 = true;
                            }
                            this.f27764c.add((C8011p) c18316d.m24362g(C8011p.f27666W, c18318f));
                        } else if (iM24369n != 16) {
                            if (!c18316d.m24372q(iM24369n, c18317eM24383j)) {
                            }
                        } else {
                            this.f27763b |= 1;
                            this.f27765d = c18316d.m24366k();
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
                    this.f27764c = Collections.unmodifiableList(this.f27764c);
                }
                try {
                    c18317eM24383j.m24384i();
                } catch (IOException unused) {
                } finally {
                    this.f27762a = bVar.m24355c();
                }
                throw th2;
            }
        }
        if (z11) {
            this.f27764c = Collections.unmodifiableList(this.f27764c);
        }
        try {
            c18317eM24383j.m24384i();
        } catch (IOException unused2) {
        } finally {
            this.f27762a = bVar.m24355c();
        }
    }
}
