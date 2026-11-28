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

/* JADX INFO: renamed from: Yi.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7996a extends AbstractC18320h implements InterfaceC18329q {

    /* JADX INFO: renamed from: g */
    public static final C7996a f27354g;

    /* JADX INFO: renamed from: h */
    public static final a f27355h = new a();

    /* JADX INFO: renamed from: a */
    public final AbstractC18315c f27356a;

    /* JADX INFO: renamed from: b */
    public int f27357b;

    /* JADX INFO: renamed from: c */
    public int f27358c;

    /* JADX INFO: renamed from: d */
    public List<b> f27359d;

    /* JADX INFO: renamed from: e */
    public byte f27360e;

    /* JADX INFO: renamed from: f */
    public int f27361f;

    /* JADX INFO: renamed from: Yi.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends AbstractC18314b<C7996a> {
        @Override // p626ej.InterfaceC18330r
        /* JADX INFO: renamed from: a */
        public final Object mo10460a(C18316d c18316d, C18318f c18318f) throws C18322j {
            return new C7996a(c18316d, c18318f);
        }
    }

    /* JADX INFO: renamed from: Yi.a$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC18320h.b<C7996a, c> implements InterfaceC18329q {

        /* JADX INFO: renamed from: b */
        public int f27402b;

        /* JADX INFO: renamed from: c */
        public int f27403c;

        /* JADX INFO: renamed from: d */
        public List<b> f27404d = Collections.EMPTY_LIST;

        @Override // p626ej.AbstractC18313a.a
        /* JADX INFO: renamed from: b */
        public final /* bridge */ /* synthetic */ AbstractC18313a.a mo10463d0(C18316d c18316d, C18318f c18318f) throws Throwable {
            m10475h(c18316d, c18318f);
            return this;
        }

        @Override // p626ej.InterfaceC18328p.a
        public final InterfaceC18328p build() {
            C7996a c7996aM10473f = m10473f();
            if (c7996aM10473f.isInitialized()) {
                return c7996aM10473f;
            }
            throw new C18334v();
        }

        @Override // p626ej.AbstractC18320h.b
        /* JADX INFO: renamed from: c */
        public final AbstractC18320h.b clone() {
            c cVar = new c();
            cVar.m10474g(m10473f());
            return cVar;
        }

        @Override // p626ej.AbstractC18320h.b
        public final Object clone() throws CloneNotSupportedException {
            c cVar = new c();
            cVar.m10474g(m10473f());
            return cVar;
        }

        @Override // p626ej.AbstractC18313a.a, p626ej.InterfaceC18328p.a
        /* JADX INFO: renamed from: d0 */
        public final /* bridge */ /* synthetic */ InterfaceC18328p.a mo10463d0(C18316d c18316d, C18318f c18318f) throws Throwable {
            m10475h(c18316d, c18318f);
            return this;
        }

        @Override // p626ej.AbstractC18320h.b
        /* JADX INFO: renamed from: e */
        public final /* bridge */ /* synthetic */ AbstractC18320h.b mo10464e(AbstractC18320h abstractC18320h) {
            m10474g((C7996a) abstractC18320h);
            return this;
        }

        /* JADX INFO: renamed from: f */
        public final C7996a m10473f() {
            C7996a c7996a = new C7996a(this);
            int i10 = this.f27402b;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            c7996a.f27358c = this.f27403c;
            if ((i10 & 2) == 2) {
                this.f27404d = Collections.unmodifiableList(this.f27404d);
                this.f27402b &= -3;
            }
            c7996a.f27359d = this.f27404d;
            c7996a.f27357b = i11;
            return c7996a;
        }

        /* JADX INFO: renamed from: g */
        public final void m10474g(C7996a c7996a) {
            if (c7996a == C7996a.f27354g) {
                return;
            }
            if ((c7996a.f27357b & 1) == 1) {
                int i10 = c7996a.f27358c;
                this.f27402b = 1 | this.f27402b;
                this.f27403c = i10;
            }
            if (!c7996a.f27359d.isEmpty()) {
                if (this.f27404d.isEmpty()) {
                    this.f27404d = c7996a.f27359d;
                    this.f27402b &= -3;
                } else {
                    if ((this.f27402b & 2) != 2) {
                        this.f27404d = new ArrayList(this.f27404d);
                        this.f27402b |= 2;
                    }
                    this.f27404d.addAll(c7996a.f27359d);
                }
            }
            this.f58902a = this.f58902a.m24345e(c7996a.f27356a);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0019  */
        /* JADX INFO: renamed from: h */
        public final void m10475h(C18316d c18316d, C18318f c18318f) throws Throwable {
            C7996a c7996a = null;
            try {
                try {
                    m10474g((C7996a) C7996a.f27355h.mo10460a(c18316d, c18318f));
                } catch (C18322j e10) {
                    C7996a c7996a2 = (C7996a) e10.f58917a;
                    try {
                        throw e10;
                    } catch (Throwable th2) {
                        th = th2;
                        c7996a = c7996a2;
                        if (c7996a != null) {
                            m10474g(c7996a);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (c7996a != null) {
                    m10474g(c7996a);
                }
                throw th;
            }
        }
    }

    static {
        C7996a c7996a = new C7996a();
        f27354g = c7996a;
        c7996a.f27358c = 0;
        c7996a.f27359d = Collections.EMPTY_LIST;
    }

    public C7996a(c cVar) {
        this.f27360e = (byte) -1;
        this.f27361f = -1;
        this.f27356a = cVar.f58902a;
    }

    @Override // p626ej.InterfaceC18328p
    /* JADX INFO: renamed from: a */
    public final void mo10459a(C18317e c18317e) throws IOException {
        getSerializedSize();
        if ((this.f27357b & 1) == 1) {
            c18317e.m24387m(1, this.f27358c);
        }
        for (int i10 = 0; i10 < this.f27359d.size(); i10++) {
            c18317e.m24389o(2, this.f27359d.get(i10));
        }
        c18317e.m24392r(this.f27356a);
    }

    @Override // p626ej.InterfaceC18328p
    public final int getSerializedSize() {
        int i10 = this.f27361f;
        if (i10 != -1) {
            return i10;
        }
        int iM24376b = (this.f27357b & 1) == 1 ? C18317e.m24376b(1, this.f27358c) : 0;
        for (int i11 = 0; i11 < this.f27359d.size(); i11++) {
            iM24376b += C18317e.m24378d(2, this.f27359d.get(i11));
        }
        int size = this.f27356a.size() + iM24376b;
        this.f27361f = size;
        return size;
    }

    @Override // p626ej.InterfaceC18329q
    public final boolean isInitialized() {
        byte b10 = this.f27360e;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if ((this.f27357b & 1) != 1) {
            this.f27360e = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < this.f27359d.size(); i10++) {
            if (!this.f27359d.get(i10).isInitialized()) {
                this.f27360e = (byte) 0;
                return false;
            }
        }
        this.f27360e = (byte) 1;
        return true;
    }

    @Override // p626ej.InterfaceC18328p
    public final InterfaceC18328p.a newBuilderForType() {
        return new c();
    }

    @Override // p626ej.InterfaceC18328p
    public final InterfaceC18328p.a toBuilder() {
        c cVar = new c();
        cVar.m10474g(this);
        return cVar;
    }

    /* JADX INFO: renamed from: Yi.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC18320h implements InterfaceC18329q {

        /* JADX INFO: renamed from: g */
        public static final b f27362g;

        /* JADX INFO: renamed from: h */
        public static final a f27363h = new a();

        /* JADX INFO: renamed from: a */
        public final AbstractC18315c f27364a;

        /* JADX INFO: renamed from: b */
        public int f27365b;

        /* JADX INFO: renamed from: c */
        public int f27366c;

        /* JADX INFO: renamed from: d */
        public c f27367d;

        /* JADX INFO: renamed from: e */
        public byte f27368e;

        /* JADX INFO: renamed from: f */
        public int f27369f;

        /* JADX INFO: renamed from: Yi.a$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static class a extends AbstractC18314b<b> {
            @Override // p626ej.InterfaceC18330r
            /* JADX INFO: renamed from: a */
            public final Object mo10460a(C18316d c18316d, C18318f c18318f) throws C18322j {
                return new b(c18316d, c18318f);
            }
        }

        /* JADX INFO: renamed from: Yi.a$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26073b extends AbstractC18320h.b<b, C26073b> implements InterfaceC18329q {

            /* JADX INFO: renamed from: b */
            public int f27370b;

            /* JADX INFO: renamed from: c */
            public int f27371c;

            /* JADX INFO: renamed from: d */
            public c f27372d = c.f27373M;

            @Override // p626ej.AbstractC18313a.a
            /* JADX INFO: renamed from: b */
            public final /* bridge */ /* synthetic */ AbstractC18313a.a mo10463d0(C18316d c18316d, C18318f c18318f) throws Throwable {
                m10467h(c18316d, c18318f);
                return this;
            }

            @Override // p626ej.InterfaceC18328p.a
            public final InterfaceC18328p build() {
                b bVarM10465f = m10465f();
                if (bVarM10465f.isInitialized()) {
                    return bVarM10465f;
                }
                throw new C18334v();
            }

            @Override // p626ej.AbstractC18320h.b
            /* JADX INFO: renamed from: c */
            public final AbstractC18320h.b clone() {
                C26073b c26073b = new C26073b();
                c26073b.m10466g(m10465f());
                return c26073b;
            }

            @Override // p626ej.AbstractC18320h.b
            public final Object clone() throws CloneNotSupportedException {
                C26073b c26073b = new C26073b();
                c26073b.m10466g(m10465f());
                return c26073b;
            }

            @Override // p626ej.AbstractC18313a.a, p626ej.InterfaceC18328p.a
            /* JADX INFO: renamed from: d0 */
            public final /* bridge */ /* synthetic */ InterfaceC18328p.a mo10463d0(C18316d c18316d, C18318f c18318f) throws Throwable {
                m10467h(c18316d, c18318f);
                return this;
            }

            @Override // p626ej.AbstractC18320h.b
            /* JADX INFO: renamed from: e */
            public final /* bridge */ /* synthetic */ AbstractC18320h.b mo10464e(AbstractC18320h abstractC18320h) {
                m10466g((b) abstractC18320h);
                return this;
            }

            /* JADX INFO: renamed from: f */
            public final b m10465f() {
                b bVar = new b(this);
                int i10 = this.f27370b;
                int i11 = (i10 & 1) != 1 ? 0 : 1;
                bVar.f27366c = this.f27371c;
                if ((i10 & 2) == 2) {
                    i11 |= 2;
                }
                bVar.f27367d = this.f27372d;
                bVar.f27365b = i11;
                return bVar;
            }

            /* JADX INFO: renamed from: g */
            public final void m10466g(b bVar) {
                c cVar;
                if (bVar == b.f27362g) {
                    return;
                }
                int i10 = bVar.f27365b;
                if ((i10 & 1) == 1) {
                    int i11 = bVar.f27366c;
                    this.f27370b = 1 | this.f27370b;
                    this.f27371c = i11;
                }
                if ((i10 & 2) == 2) {
                    c cVar2 = bVar.f27367d;
                    if ((this.f27370b & 2) != 2 || (cVar = this.f27372d) == c.f27373M) {
                        this.f27372d = cVar2;
                    } else {
                        c.C26074b c26074b = new c.C26074b();
                        c26074b.m10470g(cVar);
                        c26074b.m10470g(cVar2);
                        this.f27372d = c26074b.m10469f();
                    }
                    this.f27370b |= 2;
                }
                this.f58902a = this.f58902a.m24345e(bVar.f27364a);
            }

            /* JADX WARN: Code duplicated, block: B:14:0x001b  */
            /* JADX INFO: renamed from: h */
            public final void m10467h(C18316d c18316d, C18318f c18318f) throws Throwable {
                b bVar = null;
                try {
                    try {
                        b.f27363h.getClass();
                        m10466g(new b(c18316d, c18318f));
                    } catch (C18322j e10) {
                        b bVar2 = (b) e10.f58917a;
                        try {
                            throw e10;
                        } catch (Throwable th2) {
                            th = th2;
                            bVar = bVar2;
                            if (bVar != null) {
                                m10466g(bVar);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (bVar != null) {
                        m10466g(bVar);
                    }
                    throw th;
                }
            }
        }

        static {
            b bVar = new b();
            f27362g = bVar;
            bVar.f27366c = 0;
            bVar.f27367d = c.f27373M;
        }

        public b(C26073b c26073b) {
            this.f27368e = (byte) -1;
            this.f27369f = -1;
            this.f27364a = c26073b.f58902a;
        }

        @Override // p626ej.InterfaceC18328p
        /* JADX INFO: renamed from: a */
        public final void mo10459a(C18317e c18317e) throws IOException {
            getSerializedSize();
            if ((this.f27365b & 1) == 1) {
                c18317e.m24387m(1, this.f27366c);
            }
            if ((this.f27365b & 2) == 2) {
                c18317e.m24389o(2, this.f27367d);
            }
            c18317e.m24392r(this.f27364a);
        }

        @Override // p626ej.InterfaceC18328p
        public final int getSerializedSize() {
            int i10 = this.f27369f;
            if (i10 != -1) {
                return i10;
            }
            int iM24376b = (this.f27365b & 1) == 1 ? C18317e.m24376b(1, this.f27366c) : 0;
            if ((this.f27365b & 2) == 2) {
                iM24376b += C18317e.m24378d(2, this.f27367d);
            }
            int size = this.f27364a.size() + iM24376b;
            this.f27369f = size;
            return size;
        }

        @Override // p626ej.InterfaceC18329q
        public final boolean isInitialized() {
            byte b10 = this.f27368e;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            int i10 = this.f27365b;
            if ((i10 & 1) != 1) {
                this.f27368e = (byte) 0;
                return false;
            }
            if ((i10 & 2) != 2) {
                this.f27368e = (byte) 0;
                return false;
            }
            if (this.f27367d.isInitialized()) {
                this.f27368e = (byte) 1;
                return true;
            }
            this.f27368e = (byte) 0;
            return false;
        }

        @Override // p626ej.InterfaceC18328p
        public final InterfaceC18328p.a newBuilderForType() {
            return new C26073b();
        }

        @Override // p626ej.InterfaceC18328p
        public final InterfaceC18328p.a toBuilder() {
            C26073b c26073b = new C26073b();
            c26073b.m10466g(this);
            return c26073b;
        }

        /* JADX INFO: renamed from: Yi.a$b$c */
        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends AbstractC18320h implements InterfaceC18329q {

            /* JADX INFO: renamed from: M */
            public static final c f27373M;

            /* JADX INFO: renamed from: Q */
            public static final a f27374Q = new a();

            /* JADX INFO: renamed from: H */
            public byte f27375H;

            /* JADX INFO: renamed from: L */
            public int f27376L;

            /* JADX INFO: renamed from: a */
            public final AbstractC18315c f27377a;

            /* JADX INFO: renamed from: b */
            public int f27378b;

            /* JADX INFO: renamed from: c */
            public EnumC26075c f27379c;

            /* JADX INFO: renamed from: d */
            public long f27380d;

            /* JADX INFO: renamed from: e */
            public float f27381e;

            /* JADX INFO: renamed from: f */
            public double f27382f;

            /* JADX INFO: renamed from: g */
            public int f27383g;

            /* JADX INFO: renamed from: h */
            public int f27384h;

            /* JADX INFO: renamed from: j */
            public int f27385j;

            /* JADX INFO: renamed from: k */
            public C7996a f27386k;

            /* JADX INFO: renamed from: l */
            public List<c> f27387l;

            /* JADX INFO: renamed from: x */
            public int f27388x;

            /* JADX INFO: renamed from: y */
            public int f27389y;

            /* JADX INFO: renamed from: Yi.a$b$c$a */
            /* JADX INFO: compiled from: MusicApp */
            public static class a extends AbstractC18314b<c> {
                @Override // p626ej.InterfaceC18330r
                /* JADX INFO: renamed from: a */
                public final Object mo10460a(C18316d c18316d, C18318f c18318f) throws C18322j {
                    return new c(c18316d, c18318f);
                }
            }

            /* JADX INFO: renamed from: Yi.a$b$c$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C26074b extends AbstractC18320h.b<c, C26074b> implements InterfaceC18329q {

                /* JADX INFO: renamed from: b */
                public int f27390b;

                /* JADX INFO: renamed from: d */
                public long f27392d;

                /* JADX INFO: renamed from: e */
                public float f27393e;

                /* JADX INFO: renamed from: f */
                public double f27394f;

                /* JADX INFO: renamed from: g */
                public int f27395g;

                /* JADX INFO: renamed from: h */
                public int f27396h;

                /* JADX INFO: renamed from: j */
                public int f27397j;

                /* JADX INFO: renamed from: x */
                public int f27400x;

                /* JADX INFO: renamed from: y */
                public int f27401y;

                /* JADX INFO: renamed from: c */
                public EnumC26075c f27391c = EnumC26075c.BYTE;

                /* JADX INFO: renamed from: k */
                public C7996a f27398k = C7996a.f27354g;

                /* JADX INFO: renamed from: l */
                public List<c> f27399l = Collections.EMPTY_LIST;

                @Override // p626ej.AbstractC18313a.a
                /* JADX INFO: renamed from: b */
                public final /* bridge */ /* synthetic */ AbstractC18313a.a mo10463d0(C18316d c18316d, C18318f c18318f) throws Throwable {
                    m10471h(c18316d, c18318f);
                    return this;
                }

                @Override // p626ej.InterfaceC18328p.a
                public final InterfaceC18328p build() {
                    c cVarM10469f = m10469f();
                    if (cVarM10469f.isInitialized()) {
                        return cVarM10469f;
                    }
                    throw new C18334v();
                }

                @Override // p626ej.AbstractC18320h.b
                /* JADX INFO: renamed from: c */
                public final AbstractC18320h.b clone() {
                    C26074b c26074b = new C26074b();
                    c26074b.m10470g(m10469f());
                    return c26074b;
                }

                @Override // p626ej.AbstractC18320h.b
                public final Object clone() throws CloneNotSupportedException {
                    C26074b c26074b = new C26074b();
                    c26074b.m10470g(m10469f());
                    return c26074b;
                }

                @Override // p626ej.AbstractC18313a.a, p626ej.InterfaceC18328p.a
                /* JADX INFO: renamed from: d0 */
                public final /* bridge */ /* synthetic */ InterfaceC18328p.a mo10463d0(C18316d c18316d, C18318f c18318f) throws Throwable {
                    m10471h(c18316d, c18318f);
                    return this;
                }

                @Override // p626ej.AbstractC18320h.b
                /* JADX INFO: renamed from: e */
                public final /* bridge */ /* synthetic */ AbstractC18320h.b mo10464e(AbstractC18320h abstractC18320h) {
                    m10470g((c) abstractC18320h);
                    return this;
                }

                /* JADX INFO: renamed from: f */
                public final c m10469f() {
                    c cVar = new c(this);
                    int i10 = this.f27390b;
                    int i11 = (i10 & 1) != 1 ? 0 : 1;
                    cVar.f27379c = this.f27391c;
                    if ((i10 & 2) == 2) {
                        i11 |= 2;
                    }
                    cVar.f27380d = this.f27392d;
                    if ((i10 & 4) == 4) {
                        i11 |= 4;
                    }
                    cVar.f27381e = this.f27393e;
                    if ((i10 & 8) == 8) {
                        i11 |= 8;
                    }
                    cVar.f27382f = this.f27394f;
                    if ((i10 & 16) == 16) {
                        i11 |= 16;
                    }
                    cVar.f27383g = this.f27395g;
                    if ((i10 & 32) == 32) {
                        i11 |= 32;
                    }
                    cVar.f27384h = this.f27396h;
                    if ((i10 & 64) == 64) {
                        i11 |= 64;
                    }
                    cVar.f27385j = this.f27397j;
                    if ((i10 & 128) == 128) {
                        i11 |= 128;
                    }
                    cVar.f27386k = this.f27398k;
                    if ((i10 & 256) == 256) {
                        this.f27399l = Collections.unmodifiableList(this.f27399l);
                        this.f27390b &= -257;
                    }
                    cVar.f27387l = this.f27399l;
                    if ((i10 & 512) == 512) {
                        i11 |= 256;
                    }
                    cVar.f27388x = this.f27400x;
                    if ((i10 & 1024) == 1024) {
                        i11 |= 512;
                    }
                    cVar.f27389y = this.f27401y;
                    cVar.f27378b = i11;
                    return cVar;
                }

                /* JADX INFO: renamed from: g */
                public final void m10470g(c cVar) {
                    C7996a c7996a;
                    if (cVar == c.f27373M) {
                        return;
                    }
                    if ((cVar.f27378b & 1) == 1) {
                        EnumC26075c enumC26075c = cVar.f27379c;
                        enumC26075c.getClass();
                        this.f27390b = 1 | this.f27390b;
                        this.f27391c = enumC26075c;
                    }
                    int i10 = cVar.f27378b;
                    if ((i10 & 2) == 2) {
                        long j10 = cVar.f27380d;
                        this.f27390b |= 2;
                        this.f27392d = j10;
                    }
                    if ((i10 & 4) == 4) {
                        float f10 = cVar.f27381e;
                        this.f27390b = 4 | this.f27390b;
                        this.f27393e = f10;
                    }
                    if ((i10 & 8) == 8) {
                        double d10 = cVar.f27382f;
                        this.f27390b |= 8;
                        this.f27394f = d10;
                    }
                    if ((i10 & 16) == 16) {
                        int i11 = cVar.f27383g;
                        this.f27390b = 16 | this.f27390b;
                        this.f27395g = i11;
                    }
                    if ((i10 & 32) == 32) {
                        int i12 = cVar.f27384h;
                        this.f27390b = 32 | this.f27390b;
                        this.f27396h = i12;
                    }
                    if ((i10 & 64) == 64) {
                        int i13 = cVar.f27385j;
                        this.f27390b = 64 | this.f27390b;
                        this.f27397j = i13;
                    }
                    if ((i10 & 128) == 128) {
                        C7996a c7996a2 = cVar.f27386k;
                        if ((this.f27390b & 128) != 128 || (c7996a = this.f27398k) == C7996a.f27354g) {
                            this.f27398k = c7996a2;
                        } else {
                            c cVar2 = new c();
                            cVar2.m10474g(c7996a);
                            cVar2.m10474g(c7996a2);
                            this.f27398k = cVar2.m10473f();
                        }
                        this.f27390b |= 128;
                    }
                    if (!cVar.f27387l.isEmpty()) {
                        if (this.f27399l.isEmpty()) {
                            this.f27399l = cVar.f27387l;
                            this.f27390b &= -257;
                        } else {
                            if ((this.f27390b & 256) != 256) {
                                this.f27399l = new ArrayList(this.f27399l);
                                this.f27390b |= 256;
                            }
                            this.f27399l.addAll(cVar.f27387l);
                        }
                    }
                    int i14 = cVar.f27378b;
                    if ((i14 & 256) == 256) {
                        int i15 = cVar.f27388x;
                        this.f27390b |= 512;
                        this.f27400x = i15;
                    }
                    if ((i14 & 512) == 512) {
                        int i16 = cVar.f27389y;
                        this.f27390b |= 1024;
                        this.f27401y = i16;
                    }
                    this.f58902a = this.f58902a.m24345e(cVar.f27377a);
                }

                /* JADX WARN: Code duplicated, block: B:14:0x001b  */
                /* JADX INFO: renamed from: h */
                public final void m10471h(C18316d c18316d, C18318f c18318f) throws Throwable {
                    c cVar = null;
                    try {
                        try {
                            c.f27374Q.getClass();
                            m10470g(new c(c18316d, c18318f));
                        } catch (C18322j e10) {
                            c cVar2 = (c) e10.f58917a;
                            try {
                                throw e10;
                            } catch (Throwable th2) {
                                th = th2;
                                cVar = cVar2;
                                if (cVar != null) {
                                    m10470g(cVar);
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        if (cVar != null) {
                            m10470g(cVar);
                        }
                        throw th;
                    }
                }
            }

            /* JADX INFO: renamed from: Yi.a$b$c$c, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public enum EnumC26075c implements C18321i.a {
                BYTE(0),
                CHAR(1),
                SHORT(2),
                INT(3),
                LONG(4),
                FLOAT(5),
                DOUBLE(6),
                BOOLEAN(7),
                STRING(8),
                CLASS(9),
                ENUM(10),
                ANNOTATION(11),
                ARRAY(12);

                private static C18321i.b<EnumC26075c> internalValueMap = new a();
                private final int value;

                /* JADX INFO: renamed from: Yi.a$b$c$c$a */
                /* JADX INFO: compiled from: MusicApp */
                public static class a implements C18321i.b<EnumC26075c> {
                }

                EnumC26075c(int i10) {
                    this.value = i10;
                }

                /* JADX INFO: renamed from: a */
                public static EnumC26075c m10472a(int i10) {
                    switch (i10) {
                        case 0:
                            return BYTE;
                        case 1:
                            return CHAR;
                        case 2:
                            return SHORT;
                        case 3:
                            return INT;
                        case 4:
                            return LONG;
                        case 5:
                            return FLOAT;
                        case 6:
                            return DOUBLE;
                        case 7:
                            return BOOLEAN;
                        case 8:
                            return STRING;
                        case 9:
                            return CLASS;
                        case 10:
                            return ENUM;
                        case 11:
                            return ANNOTATION;
                        case 12:
                            return ARRAY;
                        default:
                            return null;
                    }
                }

                @Override // p626ej.C18321i.a
                public final int getNumber() {
                    return this.value;
                }
            }

            static {
                c cVar = new c();
                f27373M = cVar;
                cVar.m10468d();
            }

            public c(C26074b c26074b) {
                this.f27375H = (byte) -1;
                this.f27376L = -1;
                this.f27377a = c26074b.f58902a;
            }

            @Override // p626ej.InterfaceC18328p
            /* JADX INFO: renamed from: a */
            public final void mo10459a(C18317e c18317e) throws IOException {
                getSerializedSize();
                if ((this.f27378b & 1) == 1) {
                    c18317e.m24386l(1, this.f27379c.getNumber());
                }
                if ((this.f27378b & 2) == 2) {
                    long j10 = this.f27380d;
                    c18317e.m24398x(2, 0);
                    c18317e.m24397w((j10 >> 63) ^ (j10 << 1));
                }
                if ((this.f27378b & 4) == 4) {
                    float f10 = this.f27381e;
                    c18317e.m24398x(3, 5);
                    c18317e.m24394t(Float.floatToRawIntBits(f10));
                }
                if ((this.f27378b & 8) == 8) {
                    double d10 = this.f27382f;
                    c18317e.m24398x(4, 1);
                    c18317e.m24395u(Double.doubleToRawLongBits(d10));
                }
                if ((this.f27378b & 16) == 16) {
                    c18317e.m24387m(5, this.f27383g);
                }
                if ((this.f27378b & 32) == 32) {
                    c18317e.m24387m(6, this.f27384h);
                }
                if ((this.f27378b & 64) == 64) {
                    c18317e.m24387m(7, this.f27385j);
                }
                if ((this.f27378b & 128) == 128) {
                    c18317e.m24389o(8, this.f27386k);
                }
                for (int i10 = 0; i10 < this.f27387l.size(); i10++) {
                    c18317e.m24389o(9, this.f27387l.get(i10));
                }
                if ((this.f27378b & 512) == 512) {
                    c18317e.m24387m(10, this.f27389y);
                }
                if ((this.f27378b & 256) == 256) {
                    c18317e.m24387m(11, this.f27388x);
                }
                c18317e.m24392r(this.f27377a);
            }

            /* JADX INFO: renamed from: d */
            public final void m10468d() {
                this.f27379c = EnumC26075c.BYTE;
                this.f27380d = 0L;
                this.f27381e = 0.0f;
                this.f27382f = 0.0d;
                this.f27383g = 0;
                this.f27384h = 0;
                this.f27385j = 0;
                this.f27386k = C7996a.f27354g;
                this.f27387l = Collections.EMPTY_LIST;
                this.f27388x = 0;
                this.f27389y = 0;
            }

            @Override // p626ej.InterfaceC18328p
            public final int getSerializedSize() {
                int i10 = this.f27376L;
                if (i10 != -1) {
                    return i10;
                }
                int iM24375a = (this.f27378b & 1) == 1 ? C18317e.m24375a(1, this.f27379c.getNumber()) : 0;
                if ((this.f27378b & 2) == 2) {
                    long j10 = this.f27380d;
                    iM24375a += C18317e.m24381g((j10 >> 63) ^ (j10 << 1)) + C18317e.m24382h(2);
                }
                if ((this.f27378b & 4) == 4) {
                    iM24375a += C18317e.m24382h(3) + 4;
                }
                if ((this.f27378b & 8) == 8) {
                    iM24375a += C18317e.m24382h(4) + 8;
                }
                if ((this.f27378b & 16) == 16) {
                    iM24375a += C18317e.m24376b(5, this.f27383g);
                }
                if ((this.f27378b & 32) == 32) {
                    iM24375a += C18317e.m24376b(6, this.f27384h);
                }
                if ((this.f27378b & 64) == 64) {
                    iM24375a += C18317e.m24376b(7, this.f27385j);
                }
                if ((this.f27378b & 128) == 128) {
                    iM24375a += C18317e.m24378d(8, this.f27386k);
                }
                for (int i11 = 0; i11 < this.f27387l.size(); i11++) {
                    iM24375a += C18317e.m24378d(9, this.f27387l.get(i11));
                }
                if ((this.f27378b & 512) == 512) {
                    iM24375a += C18317e.m24376b(10, this.f27389y);
                }
                if ((this.f27378b & 256) == 256) {
                    iM24375a += C18317e.m24376b(11, this.f27388x);
                }
                int size = this.f27377a.size() + iM24375a;
                this.f27376L = size;
                return size;
            }

            @Override // p626ej.InterfaceC18329q
            public final boolean isInitialized() {
                byte b10 = this.f27375H;
                if (b10 == 1) {
                    return true;
                }
                if (b10 == 0) {
                    return false;
                }
                if ((this.f27378b & 128) == 128 && !this.f27386k.isInitialized()) {
                    this.f27375H = (byte) 0;
                    return false;
                }
                for (int i10 = 0; i10 < this.f27387l.size(); i10++) {
                    if (!this.f27387l.get(i10).isInitialized()) {
                        this.f27375H = (byte) 0;
                        return false;
                    }
                }
                this.f27375H = (byte) 1;
                return true;
            }

            @Override // p626ej.InterfaceC18328p
            public final InterfaceC18328p.a newBuilderForType() {
                return new C26074b();
            }

            @Override // p626ej.InterfaceC18328p
            public final InterfaceC18328p.a toBuilder() {
                C26074b c26074b = new C26074b();
                c26074b.m10470g(this);
                return c26074b;
            }

            public c() {
                this.f27375H = (byte) -1;
                this.f27376L = -1;
                this.f27377a = AbstractC18315c.f58871a;
            }

            public c(C18316d c18316d, C18318f c18318f) throws C18322j {
                c cVar;
                this.f27375H = (byte) -1;
                this.f27376L = -1;
                m10468d();
                AbstractC18315c.b bVar = new AbstractC18315c.b();
                C18317e c18317eM24383j = C18317e.m24383j(bVar, 1);
                boolean z10 = false;
                char c10 = 0;
                while (!z10) {
                    try {
                        try {
                            int iM24369n = c18316d.m24369n();
                            switch (iM24369n) {
                                case 0:
                                    break;
                                case 8:
                                    int iM24366k = c18316d.m24366k();
                                    EnumC26075c enumC26075cM10472a = EnumC26075c.m10472a(iM24366k);
                                    if (enumC26075cM10472a == null) {
                                        c18317eM24383j.m24396v(iM24369n);
                                        c18317eM24383j.m24396v(iM24366k);
                                    } else {
                                        this.f27378b |= 1;
                                        this.f27379c = enumC26075cM10472a;
                                        continue;
                                    }
                                    break;
                                case 16:
                                    this.f27378b |= 2;
                                    long jM24367l = c18316d.m24367l();
                                    this.f27380d = (-(jM24367l & 1)) ^ (jM24367l >>> 1);
                                    continue;
                                case 29:
                                    this.f27378b |= 4;
                                    this.f27381e = Float.intBitsToFloat(c18316d.m24364i());
                                    continue;
                                case 33:
                                    this.f27378b |= 8;
                                    this.f27382f = Double.longBitsToDouble(c18316d.m24365j());
                                    continue;
                                case 40:
                                    this.f27378b |= 16;
                                    this.f27383g = c18316d.m24366k();
                                    continue;
                                case 48:
                                    this.f27378b |= 32;
                                    this.f27384h = c18316d.m24366k();
                                    continue;
                                case 56:
                                    this.f27378b |= 64;
                                    this.f27385j = c18316d.m24366k();
                                    continue;
                                case 66:
                                    if ((this.f27378b & 128) == 128) {
                                        C7996a c7996a = this.f27386k;
                                        c7996a.getClass();
                                        cVar = new c();
                                        cVar.m10474g(c7996a);
                                    } else {
                                        cVar = null;
                                    }
                                    C7996a c7996a2 = (C7996a) c18316d.m24362g(C7996a.f27355h, c18318f);
                                    this.f27386k = c7996a2;
                                    if (cVar != null) {
                                        cVar.m10474g(c7996a2);
                                        this.f27386k = cVar.m10473f();
                                    }
                                    this.f27378b |= 128;
                                    continue;
                                case 74:
                                    if ((c10 & 256) != 256) {
                                        this.f27387l = new ArrayList();
                                        c10 = 256;
                                    }
                                    this.f27387l.add((c) c18316d.m24362g(f27374Q, c18318f));
                                    continue;
                                case 80:
                                    this.f27378b |= 512;
                                    this.f27389y = c18316d.m24366k();
                                    continue;
                                case 88:
                                    this.f27378b |= 256;
                                    this.f27388x = c18316d.m24366k();
                                    continue;
                                default:
                                    if (!c18316d.m24372q(iM24369n, c18317eM24383j)) {
                                        break;
                                    }
                                    break;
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
                        if ((c10 & 256) == 256) {
                            this.f27387l = Collections.unmodifiableList(this.f27387l);
                        }
                        try {
                            c18317eM24383j.m24384i();
                        } catch (IOException unused) {
                        } finally {
                            this.f27377a = bVar.m24355c();
                        }
                        throw th2;
                    }
                }
                if ((c10 & 256) == 256) {
                    this.f27387l = Collections.unmodifiableList(this.f27387l);
                }
                try {
                    c18317eM24383j.m24384i();
                } catch (IOException unused2) {
                } finally {
                    this.f27377a = bVar.m24355c();
                }
            }
        }

        public b() {
            this.f27368e = (byte) -1;
            this.f27369f = -1;
            this.f27364a = AbstractC18315c.f58871a;
        }

        public b(C18316d c18316d, C18318f c18318f) throws C18322j {
            c.C26074b c26074b;
            this.f27368e = (byte) -1;
            this.f27369f = -1;
            boolean z10 = false;
            this.f27366c = 0;
            this.f27367d = c.f27373M;
            AbstractC18315c.b bVar = new AbstractC18315c.b();
            C18317e c18317eM24383j = C18317e.m24383j(bVar, 1);
            while (!z10) {
                try {
                    try {
                        int iM24369n = c18316d.m24369n();
                        if (iM24369n != 0) {
                            if (iM24369n == 8) {
                                this.f27365b |= 1;
                                this.f27366c = c18316d.m24366k();
                            } else if (iM24369n != 18) {
                                if (!c18316d.m24372q(iM24369n, c18317eM24383j)) {
                                }
                            } else {
                                if ((this.f27365b & 2) == 2) {
                                    c cVar = this.f27367d;
                                    cVar.getClass();
                                    c26074b = new c.C26074b();
                                    c26074b.m10470g(cVar);
                                } else {
                                    c26074b = null;
                                }
                                c cVar2 = (c) c18316d.m24362g(c.f27374Q, c18318f);
                                this.f27367d = cVar2;
                                if (c26074b != null) {
                                    c26074b.m10470g(cVar2);
                                    this.f27367d = c26074b.m10469f();
                                }
                                this.f27365b |= 2;
                            }
                        }
                        z10 = true;
                    } catch (Throwable th2) {
                        try {
                            c18317eM24383j.m24384i();
                        } catch (IOException unused) {
                        } finally {
                            this.f27364a = bVar.m24355c();
                        }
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
            try {
                c18317eM24383j.m24384i();
            } catch (IOException unused2) {
            } finally {
                this.f27364a = bVar.m24355c();
            }
        }
    }

    public C7996a() {
        this.f27360e = (byte) -1;
        this.f27361f = -1;
        this.f27356a = AbstractC18315c.f58871a;
    }

    public C7996a(C18316d c18316d, C18318f c18318f) throws C18322j {
        this.f27360e = (byte) -1;
        this.f27361f = -1;
        boolean z10 = false;
        this.f27358c = 0;
        this.f27359d = Collections.EMPTY_LIST;
        AbstractC18315c.b bVar = new AbstractC18315c.b();
        C18317e c18317eM24383j = C18317e.m24383j(bVar, 1);
        char c10 = 0;
        while (!z10) {
            try {
                try {
                    try {
                        int iM24369n = c18316d.m24369n();
                        if (iM24369n != 0) {
                            if (iM24369n == 8) {
                                this.f27357b |= 1;
                                this.f27358c = c18316d.m24366k();
                            } else if (iM24369n != 18) {
                                if (!c18316d.m24372q(iM24369n, c18317eM24383j)) {
                                }
                            } else {
                                if ((c10 & 2) != 2) {
                                    this.f27359d = new ArrayList();
                                    c10 = 2;
                                }
                                this.f27359d.add((b) c18316d.m24362g(b.f27363h, c18318f));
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
                if ((c10 & 2) == 2) {
                    this.f27359d = Collections.unmodifiableList(this.f27359d);
                }
                try {
                    c18317eM24383j.m24384i();
                } catch (IOException unused) {
                } finally {
                    this.f27356a = bVar.m24355c();
                }
                throw th2;
            }
        }
        if ((c10 & 2) == 2) {
            this.f27359d = Collections.unmodifiableList(this.f27359d);
        }
        try {
            c18317eM24383j.m24384i();
        } catch (IOException unused2) {
        } finally {
            this.f27356a = bVar.m24355c();
        }
    }
}
