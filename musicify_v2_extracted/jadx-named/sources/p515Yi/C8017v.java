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

/* JADX INFO: renamed from: Yi.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8017v extends AbstractC18320h implements InterfaceC18329q {

    /* JADX INFO: renamed from: e */
    public static final C8017v f27809e;

    /* JADX INFO: renamed from: f */
    public static final a f27810f = new a();

    /* JADX INFO: renamed from: a */
    public final AbstractC18315c f27811a;

    /* JADX INFO: renamed from: b */
    public List<C8016u> f27812b;

    /* JADX INFO: renamed from: c */
    public byte f27813c;

    /* JADX INFO: renamed from: d */
    public int f27814d;

    /* JADX INFO: renamed from: Yi.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends AbstractC18314b<C8017v> {
        @Override // p626ej.InterfaceC18330r
        /* JADX INFO: renamed from: a */
        public final Object mo10460a(C18316d c18316d, C18318f c18318f) throws C18322j {
            return new C8017v(c18316d, c18318f);
        }
    }

    /* JADX INFO: renamed from: Yi.v$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC18320h.b<C8017v, b> implements InterfaceC18329q {

        /* JADX INFO: renamed from: b */
        public int f27815b;

        /* JADX INFO: renamed from: c */
        public List<C8016u> f27816c = Collections.EMPTY_LIST;

        @Override // p626ej.AbstractC18313a.a
        /* JADX INFO: renamed from: b */
        public final /* bridge */ /* synthetic */ AbstractC18313a.a mo10463d0(C18316d c18316d, C18318f c18318f) throws Throwable {
            m10546h(c18316d, c18318f);
            return this;
        }

        @Override // p626ej.InterfaceC18328p.a
        public final InterfaceC18328p build() {
            C8017v c8017vM10544f = m10544f();
            if (c8017vM10544f.isInitialized()) {
                return c8017vM10544f;
            }
            throw new C18334v();
        }

        @Override // p626ej.AbstractC18320h.b
        /* JADX INFO: renamed from: c */
        public final AbstractC18320h.b clone() {
            b bVar = new b();
            bVar.m10545g(m10544f());
            return bVar;
        }

        @Override // p626ej.AbstractC18320h.b
        public final Object clone() throws CloneNotSupportedException {
            b bVar = new b();
            bVar.m10545g(m10544f());
            return bVar;
        }

        @Override // p626ej.AbstractC18313a.a, p626ej.InterfaceC18328p.a
        /* JADX INFO: renamed from: d0 */
        public final /* bridge */ /* synthetic */ InterfaceC18328p.a mo10463d0(C18316d c18316d, C18318f c18318f) throws Throwable {
            m10546h(c18316d, c18318f);
            return this;
        }

        @Override // p626ej.AbstractC18320h.b
        /* JADX INFO: renamed from: e */
        public final /* bridge */ /* synthetic */ AbstractC18320h.b mo10464e(AbstractC18320h abstractC18320h) {
            m10545g((C8017v) abstractC18320h);
            return this;
        }

        /* JADX INFO: renamed from: f */
        public final C8017v m10544f() {
            C8017v c8017v = new C8017v(this);
            if ((this.f27815b & 1) == 1) {
                this.f27816c = Collections.unmodifiableList(this.f27816c);
                this.f27815b &= -2;
            }
            c8017v.f27812b = this.f27816c;
            return c8017v;
        }

        /* JADX INFO: renamed from: g */
        public final void m10545g(C8017v c8017v) {
            if (c8017v == C8017v.f27809e) {
                return;
            }
            if (!c8017v.f27812b.isEmpty()) {
                if (this.f27816c.isEmpty()) {
                    this.f27816c = c8017v.f27812b;
                    this.f27815b &= -2;
                } else {
                    if ((this.f27815b & 1) != 1) {
                        this.f27816c = new ArrayList(this.f27816c);
                        this.f27815b |= 1;
                    }
                    this.f27816c.addAll(c8017v.f27812b);
                }
            }
            this.f58902a = this.f58902a.m24345e(c8017v.f27811a);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x001b  */
        /* JADX INFO: renamed from: h */
        public final void m10546h(C18316d c18316d, C18318f c18318f) throws Throwable {
            C8017v c8017v = null;
            try {
                try {
                    C8017v.f27810f.getClass();
                    m10545g(new C8017v(c18316d, c18318f));
                } catch (C18322j e10) {
                    C8017v c8017v2 = (C8017v) e10.f58917a;
                    try {
                        throw e10;
                    } catch (Throwable th2) {
                        th = th2;
                        c8017v = c8017v2;
                        if (c8017v != null) {
                            m10545g(c8017v);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (c8017v != null) {
                    m10545g(c8017v);
                }
                throw th;
            }
        }
    }

    static {
        C8017v c8017v = new C8017v();
        f27809e = c8017v;
        c8017v.f27812b = Collections.EMPTY_LIST;
    }

    public C8017v(b bVar) {
        this.f27813c = (byte) -1;
        this.f27814d = -1;
        this.f27811a = bVar.f58902a;
    }

    @Override // p626ej.InterfaceC18328p
    /* JADX INFO: renamed from: a */
    public final void mo10459a(C18317e c18317e) throws IOException {
        getSerializedSize();
        for (int i10 = 0; i10 < this.f27812b.size(); i10++) {
            c18317e.m24389o(1, this.f27812b.get(i10));
        }
        c18317e.m24392r(this.f27811a);
    }

    /* JADX INFO: renamed from: d */
    public final b m10543d() {
        b bVar = new b();
        bVar.m10545g(this);
        return bVar;
    }

    @Override // p626ej.InterfaceC18328p
    public final int getSerializedSize() {
        int i10 = this.f27814d;
        if (i10 != -1) {
            return i10;
        }
        int iM24378d = 0;
        for (int i11 = 0; i11 < this.f27812b.size(); i11++) {
            iM24378d += C18317e.m24378d(1, this.f27812b.get(i11));
        }
        int size = this.f27811a.size() + iM24378d;
        this.f27814d = size;
        return size;
    }

    @Override // p626ej.InterfaceC18329q
    public final boolean isInitialized() {
        byte b10 = this.f27813c;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        this.f27813c = (byte) 1;
        return true;
    }

    @Override // p626ej.InterfaceC18328p
    public final InterfaceC18328p.a newBuilderForType() {
        return new b();
    }

    @Override // p626ej.InterfaceC18328p
    public final InterfaceC18328p.a toBuilder() {
        b bVar = new b();
        bVar.m10545g(this);
        return bVar;
    }

    public C8017v() {
        this.f27813c = (byte) -1;
        this.f27814d = -1;
        this.f27811a = AbstractC18315c.f58871a;
    }

    public C8017v(C18316d c18316d, C18318f c18318f) throws C18322j {
        this.f27813c = (byte) -1;
        this.f27814d = -1;
        this.f27812b = Collections.EMPTY_LIST;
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
                            if (!z11) {
                                this.f27812b = new ArrayList();
                                z11 = true;
                            }
                            this.f27812b.add((C8016u) c18316d.m24362g(C8016u.f27791x, c18318f));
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
                    this.f27812b = Collections.unmodifiableList(this.f27812b);
                }
                try {
                    c18317eM24383j.m24384i();
                } catch (IOException unused) {
                } finally {
                    this.f27811a = bVar.m24355c();
                }
                throw th2;
            }
        }
        if (z11) {
            this.f27812b = Collections.unmodifiableList(this.f27812b);
        }
        try {
            c18317eM24383j.m24384i();
        } catch (IOException unused2) {
        } finally {
            this.f27811a = bVar.m24355c();
        }
    }
}
