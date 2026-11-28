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

/* JADX INFO: renamed from: Yi.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7999d extends AbstractC18320h implements InterfaceC18329q {

    /* JADX INFO: renamed from: e */
    public static final C7999d f27479e;

    /* JADX INFO: renamed from: f */
    public static final a f27480f = new a();

    /* JADX INFO: renamed from: a */
    public final AbstractC18315c f27481a;

    /* JADX INFO: renamed from: b */
    public List<C8000e> f27482b;

    /* JADX INFO: renamed from: c */
    public byte f27483c;

    /* JADX INFO: renamed from: d */
    public int f27484d;

    /* JADX INFO: renamed from: Yi.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends AbstractC18314b<C7999d> {
        @Override // p626ej.InterfaceC18330r
        /* JADX INFO: renamed from: a */
        public final Object mo10460a(C18316d c18316d, C18318f c18318f) throws C18322j {
            return new C7999d(c18316d, c18318f);
        }
    }

    /* JADX INFO: renamed from: Yi.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC18320h.b<C7999d, b> implements InterfaceC18329q {

        /* JADX INFO: renamed from: b */
        public int f27485b;

        /* JADX INFO: renamed from: c */
        public List<C8000e> f27486c = Collections.EMPTY_LIST;

        @Override // p626ej.AbstractC18313a.a
        /* JADX INFO: renamed from: b */
        public final /* bridge */ /* synthetic */ AbstractC18313a.a mo10463d0(C18316d c18316d, C18318f c18318f) throws Throwable {
            m10485h(c18316d, c18318f);
            return this;
        }

        @Override // p626ej.InterfaceC18328p.a
        public final InterfaceC18328p build() {
            C7999d c7999dM10483f = m10483f();
            if (c7999dM10483f.isInitialized()) {
                return c7999dM10483f;
            }
            throw new C18334v();
        }

        @Override // p626ej.AbstractC18320h.b
        /* JADX INFO: renamed from: c */
        public final AbstractC18320h.b clone() {
            b bVar = new b();
            bVar.m10484g(m10483f());
            return bVar;
        }

        @Override // p626ej.AbstractC18320h.b
        public final Object clone() throws CloneNotSupportedException {
            b bVar = new b();
            bVar.m10484g(m10483f());
            return bVar;
        }

        @Override // p626ej.AbstractC18313a.a, p626ej.InterfaceC18328p.a
        /* JADX INFO: renamed from: d0 */
        public final /* bridge */ /* synthetic */ InterfaceC18328p.a mo10463d0(C18316d c18316d, C18318f c18318f) throws Throwable {
            m10485h(c18316d, c18318f);
            return this;
        }

        @Override // p626ej.AbstractC18320h.b
        /* JADX INFO: renamed from: e */
        public final /* bridge */ /* synthetic */ AbstractC18320h.b mo10464e(AbstractC18320h abstractC18320h) {
            m10484g((C7999d) abstractC18320h);
            return this;
        }

        /* JADX INFO: renamed from: f */
        public final C7999d m10483f() {
            C7999d c7999d = new C7999d(this);
            if ((this.f27485b & 1) == 1) {
                this.f27486c = Collections.unmodifiableList(this.f27486c);
                this.f27485b &= -2;
            }
            c7999d.f27482b = this.f27486c;
            return c7999d;
        }

        /* JADX INFO: renamed from: g */
        public final void m10484g(C7999d c7999d) {
            if (c7999d == C7999d.f27479e) {
                return;
            }
            if (!c7999d.f27482b.isEmpty()) {
                if (this.f27486c.isEmpty()) {
                    this.f27486c = c7999d.f27482b;
                    this.f27485b &= -2;
                } else {
                    if ((this.f27485b & 1) != 1) {
                        this.f27486c = new ArrayList(this.f27486c);
                        this.f27485b |= 1;
                    }
                    this.f27486c.addAll(c7999d.f27482b);
                }
            }
            this.f58902a = this.f58902a.m24345e(c7999d.f27481a);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x001b  */
        /* JADX INFO: renamed from: h */
        public final void m10485h(C18316d c18316d, C18318f c18318f) throws Throwable {
            C7999d c7999d = null;
            try {
                try {
                    C7999d.f27480f.getClass();
                    m10484g(new C7999d(c18316d, c18318f));
                } catch (C18322j e10) {
                    C7999d c7999d2 = (C7999d) e10.f58917a;
                    try {
                        throw e10;
                    } catch (Throwable th2) {
                        th = th2;
                        c7999d = c7999d2;
                        if (c7999d != null) {
                            m10484g(c7999d);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (c7999d != null) {
                    m10484g(c7999d);
                }
                throw th;
            }
        }
    }

    static {
        C7999d c7999d = new C7999d();
        f27479e = c7999d;
        c7999d.f27482b = Collections.EMPTY_LIST;
    }

    public C7999d(b bVar) {
        this.f27483c = (byte) -1;
        this.f27484d = -1;
        this.f27481a = bVar.f58902a;
    }

    @Override // p626ej.InterfaceC18328p
    /* JADX INFO: renamed from: a */
    public final void mo10459a(C18317e c18317e) throws IOException {
        getSerializedSize();
        for (int i10 = 0; i10 < this.f27482b.size(); i10++) {
            c18317e.m24389o(1, this.f27482b.get(i10));
        }
        c18317e.m24392r(this.f27481a);
    }

    @Override // p626ej.InterfaceC18328p
    public final int getSerializedSize() {
        int i10 = this.f27484d;
        if (i10 != -1) {
            return i10;
        }
        int iM24378d = 0;
        for (int i11 = 0; i11 < this.f27482b.size(); i11++) {
            iM24378d += C18317e.m24378d(1, this.f27482b.get(i11));
        }
        int size = this.f27481a.size() + iM24378d;
        this.f27484d = size;
        return size;
    }

    @Override // p626ej.InterfaceC18329q
    public final boolean isInitialized() {
        byte b10 = this.f27483c;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < this.f27482b.size(); i10++) {
            if (!this.f27482b.get(i10).isInitialized()) {
                this.f27483c = (byte) 0;
                return false;
            }
        }
        this.f27483c = (byte) 1;
        return true;
    }

    @Override // p626ej.InterfaceC18328p
    public final InterfaceC18328p.a newBuilderForType() {
        return new b();
    }

    @Override // p626ej.InterfaceC18328p
    public final InterfaceC18328p.a toBuilder() {
        b bVar = new b();
        bVar.m10484g(this);
        return bVar;
    }

    public C7999d() {
        this.f27483c = (byte) -1;
        this.f27484d = -1;
        this.f27481a = AbstractC18315c.f58871a;
    }

    public C7999d(C18316d c18316d, C18318f c18318f) throws C18322j {
        this.f27483c = (byte) -1;
        this.f27484d = -1;
        this.f27482b = Collections.EMPTY_LIST;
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
                                this.f27482b = new ArrayList();
                                z11 = true;
                            }
                            this.f27482b.add((C8000e) c18316d.m24362g(C8000e.f27488k, c18318f));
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
                    this.f27482b = Collections.unmodifiableList(this.f27482b);
                }
                try {
                    c18317eM24383j.m24384i();
                } catch (IOException unused) {
                } finally {
                    this.f27481a = bVar.m24355c();
                }
                throw th2;
            }
        }
        if (z11) {
            this.f27482b = Collections.unmodifiableList(this.f27482b);
        }
        try {
            c18317eM24383j.m24384i();
        } catch (IOException unused2) {
        } finally {
            this.f27481a = bVar.m24355c();
        }
    }
}
