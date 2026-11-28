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

/* JADX INFO: renamed from: Yi.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8009n extends AbstractC18320h implements InterfaceC18329q {

    /* JADX INFO: renamed from: e */
    public static final C8009n f27636e;

    /* JADX INFO: renamed from: f */
    public static final a f27637f = new a();

    /* JADX INFO: renamed from: a */
    public final AbstractC18315c f27638a;

    /* JADX INFO: renamed from: b */
    public List<c> f27639b;

    /* JADX INFO: renamed from: c */
    public byte f27640c;

    /* JADX INFO: renamed from: d */
    public int f27641d;

    /* JADX INFO: renamed from: Yi.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends AbstractC18314b<C8009n> {
        @Override // p626ej.InterfaceC18330r
        /* JADX INFO: renamed from: a */
        public final Object mo10460a(C18316d c18316d, C18318f c18318f) throws C18322j {
            return new C8009n(c18316d, c18318f);
        }
    }

    /* JADX INFO: renamed from: Yi.n$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC18320h.b<C8009n, b> implements InterfaceC18329q {

        /* JADX INFO: renamed from: b */
        public int f27642b;

        /* JADX INFO: renamed from: c */
        public List<c> f27643c = Collections.EMPTY_LIST;

        @Override // p626ej.AbstractC18313a.a
        /* JADX INFO: renamed from: b */
        public final /* bridge */ /* synthetic */ AbstractC18313a.a mo10463d0(C18316d c18316d, C18318f c18318f) throws Throwable {
            m10510h(c18316d, c18318f);
            return this;
        }

        @Override // p626ej.InterfaceC18328p.a
        public final InterfaceC18328p build() {
            C8009n c8009nM10508f = m10508f();
            if (c8009nM10508f.isInitialized()) {
                return c8009nM10508f;
            }
            throw new C18334v();
        }

        @Override // p626ej.AbstractC18320h.b
        /* JADX INFO: renamed from: c */
        public final AbstractC18320h.b clone() {
            b bVar = new b();
            bVar.m10509g(m10508f());
            return bVar;
        }

        @Override // p626ej.AbstractC18320h.b
        public final Object clone() throws CloneNotSupportedException {
            b bVar = new b();
            bVar.m10509g(m10508f());
            return bVar;
        }

        @Override // p626ej.AbstractC18313a.a, p626ej.InterfaceC18328p.a
        /* JADX INFO: renamed from: d0 */
        public final /* bridge */ /* synthetic */ InterfaceC18328p.a mo10463d0(C18316d c18316d, C18318f c18318f) throws Throwable {
            m10510h(c18316d, c18318f);
            return this;
        }

        @Override // p626ej.AbstractC18320h.b
        /* JADX INFO: renamed from: e */
        public final /* bridge */ /* synthetic */ AbstractC18320h.b mo10464e(AbstractC18320h abstractC18320h) {
            m10509g((C8009n) abstractC18320h);
            return this;
        }

        /* JADX INFO: renamed from: f */
        public final C8009n m10508f() {
            C8009n c8009n = new C8009n(this);
            if ((this.f27642b & 1) == 1) {
                this.f27643c = Collections.unmodifiableList(this.f27643c);
                this.f27642b &= -2;
            }
            c8009n.f27639b = this.f27643c;
            return c8009n;
        }

        /* JADX INFO: renamed from: g */
        public final void m10509g(C8009n c8009n) {
            if (c8009n == C8009n.f27636e) {
                return;
            }
            if (!c8009n.f27639b.isEmpty()) {
                if (this.f27643c.isEmpty()) {
                    this.f27643c = c8009n.f27639b;
                    this.f27642b &= -2;
                } else {
                    if ((this.f27642b & 1) != 1) {
                        this.f27643c = new ArrayList(this.f27643c);
                        this.f27642b |= 1;
                    }
                    this.f27643c.addAll(c8009n.f27639b);
                }
            }
            this.f58902a = this.f58902a.m24345e(c8009n.f27638a);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x001b  */
        /* JADX INFO: renamed from: h */
        public final void m10510h(C18316d c18316d, C18318f c18318f) throws Throwable {
            C8009n c8009n = null;
            try {
                try {
                    C8009n.f27637f.getClass();
                    m10509g(new C8009n(c18316d, c18318f));
                } catch (C18322j e10) {
                    C8009n c8009n2 = (C8009n) e10.f58917a;
                    try {
                        throw e10;
                    } catch (Throwable th2) {
                        th = th2;
                        c8009n = c8009n2;
                        if (c8009n != null) {
                            m10509g(c8009n);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (c8009n != null) {
                    m10509g(c8009n);
                }
                throw th;
            }
        }
    }

    static {
        C8009n c8009n = new C8009n();
        f27636e = c8009n;
        c8009n.f27639b = Collections.EMPTY_LIST;
    }

    public C8009n(b bVar) {
        this.f27640c = (byte) -1;
        this.f27641d = -1;
        this.f27638a = bVar.f58902a;
    }

    @Override // p626ej.InterfaceC18328p
    /* JADX INFO: renamed from: a */
    public final void mo10459a(C18317e c18317e) throws IOException {
        getSerializedSize();
        for (int i10 = 0; i10 < this.f27639b.size(); i10++) {
            c18317e.m24389o(1, this.f27639b.get(i10));
        }
        c18317e.m24392r(this.f27638a);
    }

    @Override // p626ej.InterfaceC18328p
    public final int getSerializedSize() {
        int i10 = this.f27641d;
        if (i10 != -1) {
            return i10;
        }
        int iM24378d = 0;
        for (int i11 = 0; i11 < this.f27639b.size(); i11++) {
            iM24378d += C18317e.m24378d(1, this.f27639b.get(i11));
        }
        int size = this.f27638a.size() + iM24378d;
        this.f27641d = size;
        return size;
    }

    @Override // p626ej.InterfaceC18329q
    public final boolean isInitialized() {
        byte b10 = this.f27640c;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < this.f27639b.size(); i10++) {
            if (!this.f27639b.get(i10).isInitialized()) {
                this.f27640c = (byte) 0;
                return false;
            }
        }
        this.f27640c = (byte) 1;
        return true;
    }

    @Override // p626ej.InterfaceC18328p
    public final InterfaceC18328p.a newBuilderForType() {
        return new b();
    }

    @Override // p626ej.InterfaceC18328p
    public final InterfaceC18328p.a toBuilder() {
        b bVar = new b();
        bVar.m10509g(this);
        return bVar;
    }

    /* JADX INFO: renamed from: Yi.n$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC18320h implements InterfaceC18329q {

        /* JADX INFO: renamed from: h */
        public static final c f27644h;

        /* JADX INFO: renamed from: j */
        public static final a f27645j = new a();

        /* JADX INFO: renamed from: a */
        public final AbstractC18315c f27646a;

        /* JADX INFO: renamed from: b */
        public int f27647b;

        /* JADX INFO: renamed from: c */
        public int f27648c;

        /* JADX INFO: renamed from: d */
        public int f27649d;

        /* JADX INFO: renamed from: e */
        public EnumC26076c f27650e;

        /* JADX INFO: renamed from: f */
        public byte f27651f;

        /* JADX INFO: renamed from: g */
        public int f27652g;

        /* JADX INFO: renamed from: Yi.n$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public static class a extends AbstractC18314b<c> {
            @Override // p626ej.InterfaceC18330r
            /* JADX INFO: renamed from: a */
            public final Object mo10460a(C18316d c18316d, C18318f c18318f) throws C18322j {
                return new c(c18316d);
            }
        }

        /* JADX INFO: renamed from: Yi.n$c$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends AbstractC18320h.b<c, b> implements InterfaceC18329q {

            /* JADX INFO: renamed from: b */
            public int f27653b;

            /* JADX INFO: renamed from: d */
            public int f27655d;

            /* JADX INFO: renamed from: c */
            public int f27654c = -1;

            /* JADX INFO: renamed from: e */
            public EnumC26076c f27656e = EnumC26076c.PACKAGE;

            @Override // p626ej.AbstractC18313a.a
            /* JADX INFO: renamed from: b */
            public final /* bridge */ /* synthetic */ AbstractC18313a.a mo10463d0(C18316d c18316d, C18318f c18318f) throws Throwable {
                m10513h(c18316d, c18318f);
                return this;
            }

            @Override // p626ej.InterfaceC18328p.a
            public final InterfaceC18328p build() {
                c cVarM10511f = m10511f();
                if (cVarM10511f.isInitialized()) {
                    return cVarM10511f;
                }
                throw new C18334v();
            }

            @Override // p626ej.AbstractC18320h.b
            /* JADX INFO: renamed from: c */
            public final AbstractC18320h.b clone() {
                b bVar = new b();
                bVar.m10512g(m10511f());
                return bVar;
            }

            @Override // p626ej.AbstractC18320h.b
            public final Object clone() throws CloneNotSupportedException {
                b bVar = new b();
                bVar.m10512g(m10511f());
                return bVar;
            }

            @Override // p626ej.AbstractC18313a.a, p626ej.InterfaceC18328p.a
            /* JADX INFO: renamed from: d0 */
            public final /* bridge */ /* synthetic */ InterfaceC18328p.a mo10463d0(C18316d c18316d, C18318f c18318f) throws Throwable {
                m10513h(c18316d, c18318f);
                return this;
            }

            @Override // p626ej.AbstractC18320h.b
            /* JADX INFO: renamed from: e */
            public final /* bridge */ /* synthetic */ AbstractC18320h.b mo10464e(AbstractC18320h abstractC18320h) {
                m10512g((c) abstractC18320h);
                return this;
            }

            /* JADX INFO: renamed from: f */
            public final c m10511f() {
                c cVar = new c(this);
                int i10 = this.f27653b;
                int i11 = (i10 & 1) != 1 ? 0 : 1;
                cVar.f27648c = this.f27654c;
                if ((i10 & 2) == 2) {
                    i11 |= 2;
                }
                cVar.f27649d = this.f27655d;
                if ((i10 & 4) == 4) {
                    i11 |= 4;
                }
                cVar.f27650e = this.f27656e;
                cVar.f27647b = i11;
                return cVar;
            }

            /* JADX INFO: renamed from: g */
            public final void m10512g(c cVar) {
                if (cVar == c.f27644h) {
                    return;
                }
                int i10 = cVar.f27647b;
                if ((i10 & 1) == 1) {
                    int i11 = cVar.f27648c;
                    this.f27653b = 1 | this.f27653b;
                    this.f27654c = i11;
                }
                if ((i10 & 2) == 2) {
                    int i12 = cVar.f27649d;
                    this.f27653b = 2 | this.f27653b;
                    this.f27655d = i12;
                }
                if ((i10 & 4) == 4) {
                    EnumC26076c enumC26076c = cVar.f27650e;
                    enumC26076c.getClass();
                    this.f27653b = 4 | this.f27653b;
                    this.f27656e = enumC26076c;
                }
                this.f58902a = this.f58902a.m24345e(cVar.f27646a);
            }

            /* JADX WARN: Code duplicated, block: B:14:0x001b  */
            /* JADX INFO: renamed from: h */
            public final void m10513h(C18316d c18316d, C18318f c18318f) throws Throwable {
                c cVar = null;
                try {
                    try {
                        c.f27645j.getClass();
                        m10512g(new c(c18316d));
                    } catch (C18322j e10) {
                        c cVar2 = (c) e10.f58917a;
                        try {
                            throw e10;
                        } catch (Throwable th2) {
                            th = th2;
                            cVar = cVar2;
                            if (cVar != null) {
                                m10512g(cVar);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (cVar != null) {
                        m10512g(cVar);
                    }
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: Yi.n$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public enum EnumC26076c implements C18321i.a {
            CLASS(0),
            PACKAGE(1),
            LOCAL(2);

            private static C18321i.b<EnumC26076c> internalValueMap = new a();
            private final int value;

            /* JADX INFO: renamed from: Yi.n$c$c$a */
            /* JADX INFO: compiled from: MusicApp */
            public static class a implements C18321i.b<EnumC26076c> {
            }

            EnumC26076c(int i10) {
                this.value = i10;
            }

            @Override // p626ej.C18321i.a
            public final int getNumber() {
                return this.value;
            }
        }

        static {
            c cVar = new c();
            f27644h = cVar;
            cVar.f27648c = -1;
            cVar.f27649d = 0;
            cVar.f27650e = EnumC26076c.PACKAGE;
        }

        public c(b bVar) {
            this.f27651f = (byte) -1;
            this.f27652g = -1;
            this.f27646a = bVar.f58902a;
        }

        @Override // p626ej.InterfaceC18328p
        /* JADX INFO: renamed from: a */
        public final void mo10459a(C18317e c18317e) throws IOException {
            getSerializedSize();
            if ((this.f27647b & 1) == 1) {
                c18317e.m24387m(1, this.f27648c);
            }
            if ((this.f27647b & 2) == 2) {
                c18317e.m24387m(2, this.f27649d);
            }
            if ((this.f27647b & 4) == 4) {
                c18317e.m24386l(3, this.f27650e.getNumber());
            }
            c18317e.m24392r(this.f27646a);
        }

        @Override // p626ej.InterfaceC18328p
        public final int getSerializedSize() {
            int i10 = this.f27652g;
            if (i10 != -1) {
                return i10;
            }
            int iM24376b = (this.f27647b & 1) == 1 ? C18317e.m24376b(1, this.f27648c) : 0;
            if ((this.f27647b & 2) == 2) {
                iM24376b += C18317e.m24376b(2, this.f27649d);
            }
            if ((this.f27647b & 4) == 4) {
                iM24376b += C18317e.m24375a(3, this.f27650e.getNumber());
            }
            int size = this.f27646a.size() + iM24376b;
            this.f27652g = size;
            return size;
        }

        @Override // p626ej.InterfaceC18329q
        public final boolean isInitialized() {
            byte b10 = this.f27651f;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            if ((this.f27647b & 2) == 2) {
                this.f27651f = (byte) 1;
                return true;
            }
            this.f27651f = (byte) 0;
            return false;
        }

        @Override // p626ej.InterfaceC18328p
        public final InterfaceC18328p.a newBuilderForType() {
            return new b();
        }

        @Override // p626ej.InterfaceC18328p
        public final InterfaceC18328p.a toBuilder() {
            b bVar = new b();
            bVar.m10512g(this);
            return bVar;
        }

        public c() {
            this.f27651f = (byte) -1;
            this.f27652g = -1;
            this.f27646a = AbstractC18315c.f58871a;
        }

        public c(C18316d c18316d) throws C18322j {
            EnumC26076c enumC26076c;
            this.f27651f = (byte) -1;
            this.f27652g = -1;
            this.f27648c = -1;
            boolean z10 = false;
            this.f27649d = 0;
            this.f27650e = EnumC26076c.PACKAGE;
            AbstractC18315c.b bVar = new AbstractC18315c.b();
            C18317e c18317eM24383j = C18317e.m24383j(bVar, 1);
            while (!z10) {
                try {
                    try {
                        int iM24369n = c18316d.m24369n();
                        if (iM24369n != 0) {
                            if (iM24369n == 8) {
                                this.f27647b |= 1;
                                this.f27648c = c18316d.m24366k();
                            } else if (iM24369n == 16) {
                                this.f27647b |= 2;
                                this.f27649d = c18316d.m24366k();
                            } else if (iM24369n != 24) {
                                if (!c18316d.m24372q(iM24369n, c18317eM24383j)) {
                                }
                            } else {
                                int iM24366k = c18316d.m24366k();
                                if (iM24366k == 0) {
                                    enumC26076c = EnumC26076c.CLASS;
                                } else if (iM24366k != 1) {
                                    enumC26076c = iM24366k != 2 ? null : EnumC26076c.LOCAL;
                                } else {
                                    enumC26076c = EnumC26076c.PACKAGE;
                                }
                                if (enumC26076c == null) {
                                    c18317eM24383j.m24396v(iM24369n);
                                    c18317eM24383j.m24396v(iM24366k);
                                } else {
                                    this.f27647b |= 4;
                                    this.f27650e = enumC26076c;
                                }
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
                        this.f27646a = bVar.m24355c();
                    }
                    throw th2;
                }
            }
            try {
                c18317eM24383j.m24384i();
            } catch (IOException unused2) {
            } finally {
                this.f27646a = bVar.m24355c();
            }
        }
    }

    public C8009n() {
        this.f27640c = (byte) -1;
        this.f27641d = -1;
        this.f27638a = AbstractC18315c.f58871a;
    }

    public C8009n(C18316d c18316d, C18318f c18318f) throws C18322j {
        this.f27640c = (byte) -1;
        this.f27641d = -1;
        this.f27639b = Collections.EMPTY_LIST;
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
                                this.f27639b = new ArrayList();
                                z11 = true;
                            }
                            this.f27639b.add((c) c18316d.m24362g(c.f27645j, c18318f));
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
                    this.f27639b = Collections.unmodifiableList(this.f27639b);
                }
                try {
                    c18317eM24383j.m24384i();
                } catch (IOException unused) {
                } finally {
                    this.f27638a = bVar.m24355c();
                }
                throw th2;
            }
        }
        if (z11) {
            this.f27639b = Collections.unmodifiableList(this.f27639b);
        }
        try {
            c18317eM24383j.m24384i();
        } catch (IOException unused2) {
        } finally {
            this.f27638a = bVar.m24355c();
        }
    }
}
