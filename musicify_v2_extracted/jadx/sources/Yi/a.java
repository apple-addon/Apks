package Yi;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends p109ej.h implements p109ej.q {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f26987g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0298a f26988h = new C0298a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p109ej.c f26989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f26990b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f26991c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List<b> f26992d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte f26993e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f26994f;

    /* JADX INFO: renamed from: Yi.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0298a extends p109ej.b<a> {
        @Override // p109ej.r
        public final Object a(p109ej.d dVar, p109ej.f fVar) throws p109ej.j {
            return new a(dVar, fVar);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends ej.h.b<a, c> implements p109ej.q {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f27033b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f27034c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public List<b> f27035d = Collections.EMPTY_LIST;

        @Override // p109ej.a.AbstractC0676a
        /* JADX INFO: renamed from: b */
        public final /* bridge */ /* synthetic */ p109ej.a.AbstractC0676a d0(p109ej.d dVar, p109ej.f fVar) throws Throwable {
            h(dVar, fVar);
            return this;
        }

        @Override // ej.p.a
        public final p109ej.p build() {
            a aVarF = f();
            if (aVarF.isInitialized()) {
                return aVarF;
            }
            throw new p109ej.v();
        }

        @Override // ej.h.b
        /* JADX INFO: renamed from: c */
        public final ej.h.b clone() {
            c cVar = new c();
            cVar.g(f());
            return cVar;
        }

        @Override // ej.h.b
        public final Object clone() throws CloneNotSupportedException {
            c cVar = new c();
            cVar.g(f());
            return cVar;
        }

        @Override // p109ej.a.AbstractC0676a, ej.p.a
        public final /* bridge */ /* synthetic */ ej.p.a d0(p109ej.d dVar, p109ej.f fVar) throws Throwable {
            h(dVar, fVar);
            return this;
        }

        @Override // ej.h.b
        public final /* bridge */ /* synthetic */ ej.h.b e(p109ej.h hVar) {
            g((a) hVar);
            return this;
        }

        public final a f() {
            a aVar = new a(this);
            int i10 = this.f27033b;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            aVar.f26991c = this.f27034c;
            if ((i10 & 2) == 2) {
                this.f27035d = Collections.unmodifiableList(this.f27035d);
                this.f27033b &= -3;
            }
            aVar.f26992d = this.f27035d;
            aVar.f26990b = i11;
            return aVar;
        }

        public final void g(a aVar) {
            if (aVar == a.f26987g) {
                return;
            }
            if ((aVar.f26990b & 1) == 1) {
                int i10 = aVar.f26991c;
                this.f27033b = 1 | this.f27033b;
                this.f27034c = i10;
            }
            if (!aVar.f26992d.isEmpty()) {
                if (this.f27035d.isEmpty()) {
                    this.f27035d = aVar.f26992d;
                    this.f27033b &= -3;
                } else {
                    if ((this.f27033b & 2) != 2) {
                        this.f27035d = new ArrayList(this.f27035d);
                        this.f27033b |= 2;
                    }
                    this.f27035d.addAll(aVar.f26992d);
                }
            }
            this.f57381a = this.f57381a.e(aVar.f26989a);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0019  */
        public final void h(p109ej.d dVar, p109ej.f fVar) throws Throwable {
            a aVar = null;
            try {
                try {
                    g((a) a.f26988h.a(dVar, fVar));
                } catch (p109ej.j e10) {
                    a aVar2 = (a) e10.f57396a;
                    try {
                        throw e10;
                    } catch (Throwable th2) {
                        th = th2;
                        aVar = aVar2;
                        if (aVar != null) {
                            g(aVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (aVar != null) {
                    g(aVar);
                }
                throw th;
            }
        }
    }

    static {
        a aVar = new a();
        f26987g = aVar;
        aVar.f26991c = 0;
        aVar.f26992d = Collections.EMPTY_LIST;
    }

    public a(c cVar) {
        this.f26993e = (byte) -1;
        this.f26994f = -1;
        this.f26989a = cVar.f57381a;
    }

    @Override // p109ej.p
    public final void a(p109ej.e eVar) throws IOException {
        getSerializedSize();
        if ((this.f26990b & 1) == 1) {
            eVar.m(1, this.f26991c);
        }
        for (int i10 = 0; i10 < this.f26992d.size(); i10++) {
            eVar.o(2, this.f26992d.get(i10));
        }
        eVar.r(this.f26989a);
    }

    @Override // p109ej.p
    public final int getSerializedSize() {
        int i10 = this.f26994f;
        if (i10 != -1) {
            return i10;
        }
        int iB = (this.f26990b & 1) == 1 ? p109ej.e.b(1, this.f26991c) : 0;
        for (int i11 = 0; i11 < this.f26992d.size(); i11++) {
            iB += p109ej.e.d(2, this.f26992d.get(i11));
        }
        int size = this.f26989a.size() + iB;
        this.f26994f = size;
        return size;
    }

    @Override // p109ej.q
    public final boolean isInitialized() {
        byte b10 = this.f26993e;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if ((this.f26990b & 1) != 1) {
            this.f26993e = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < this.f26992d.size(); i10++) {
            if (!this.f26992d.get(i10).isInitialized()) {
                this.f26993e = (byte) 0;
                return false;
            }
        }
        this.f26993e = (byte) 1;
        return true;
    }

    @Override // p109ej.p
    public final ej.p.a newBuilderForType() {
        return new c();
    }

    @Override // p109ej.p
    public final ej.p.a toBuilder() {
        c cVar = new c();
        cVar.g(this);
        return cVar;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends p109ej.h implements p109ej.q {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final b f26995g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final C0299a f26996h = new C0299a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p109ej.c f26997a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f26998b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f26999c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public c f27000d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public byte f27001e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f27002f;

        /* JADX INFO: renamed from: Yi.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C0299a extends p109ej.b<b> {
            @Override // p109ej.r
            public final Object a(p109ej.d dVar, p109ej.f fVar) throws p109ej.j {
                return new b(dVar, fVar);
            }
        }

        /* JADX INFO: renamed from: Yi.a$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0300b extends ej.h.b<b, C0300b> implements p109ej.q {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f27003b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f27004c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public c f27005d = c.f27006M;

            @Override // p109ej.a.AbstractC0676a
            /* JADX INFO: renamed from: b */
            public final /* bridge */ /* synthetic */ p109ej.a.AbstractC0676a d0(p109ej.d dVar, p109ej.f fVar) throws Throwable {
                h(dVar, fVar);
                return this;
            }

            @Override // ej.p.a
            public final p109ej.p build() {
                b bVarF = f();
                if (bVarF.isInitialized()) {
                    return bVarF;
                }
                throw new p109ej.v();
            }

            @Override // ej.h.b
            /* JADX INFO: renamed from: c */
            public final ej.h.b clone() {
                C0300b c0300b = new C0300b();
                c0300b.g(f());
                return c0300b;
            }

            @Override // ej.h.b
            public final Object clone() throws CloneNotSupportedException {
                C0300b c0300b = new C0300b();
                c0300b.g(f());
                return c0300b;
            }

            @Override // p109ej.a.AbstractC0676a, ej.p.a
            public final /* bridge */ /* synthetic */ ej.p.a d0(p109ej.d dVar, p109ej.f fVar) throws Throwable {
                h(dVar, fVar);
                return this;
            }

            @Override // ej.h.b
            public final /* bridge */ /* synthetic */ ej.h.b e(p109ej.h hVar) {
                g((b) hVar);
                return this;
            }

            public final b f() {
                b bVar = new b(this);
                int i10 = this.f27003b;
                int i11 = (i10 & 1) != 1 ? 0 : 1;
                bVar.f26999c = this.f27004c;
                if ((i10 & 2) == 2) {
                    i11 |= 2;
                }
                bVar.f27000d = this.f27005d;
                bVar.f26998b = i11;
                return bVar;
            }

            public final void g(b bVar) {
                c cVar;
                if (bVar == b.f26995g) {
                    return;
                }
                int i10 = bVar.f26998b;
                if ((i10 & 1) == 1) {
                    int i11 = bVar.f26999c;
                    this.f27003b = 1 | this.f27003b;
                    this.f27004c = i11;
                }
                if ((i10 & 2) == 2) {
                    c cVar2 = bVar.f27000d;
                    if ((this.f27003b & 2) != 2 || (cVar = this.f27005d) == c.f27006M) {
                        this.f27005d = cVar2;
                    } else {
                        c.C0302b c0302b = new c.C0302b();
                        c0302b.g(cVar);
                        c0302b.g(cVar2);
                        this.f27005d = c0302b.f();
                    }
                    this.f27003b |= 2;
                }
                this.f57381a = this.f57381a.e(bVar.f26997a);
            }

            /* JADX WARN: Code duplicated, block: B:14:0x001b  */
            public final void h(p109ej.d dVar, p109ej.f fVar) throws Throwable {
                b bVar = null;
                try {
                    try {
                        b.f26996h.getClass();
                        g(new b(dVar, fVar));
                    } catch (p109ej.j e10) {
                        b bVar2 = (b) e10.f57396a;
                        try {
                            throw e10;
                        } catch (Throwable th2) {
                            th = th2;
                            bVar = bVar2;
                            if (bVar != null) {
                                g(bVar);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (bVar != null) {
                        g(bVar);
                    }
                    throw th;
                }
            }
        }

        static {
            b bVar = new b();
            f26995g = bVar;
            bVar.f26999c = 0;
            bVar.f27000d = c.f27006M;
        }

        public b(C0300b c0300b) {
            this.f27001e = (byte) -1;
            this.f27002f = -1;
            this.f26997a = c0300b.f57381a;
        }

        @Override // p109ej.p
        public final void a(p109ej.e eVar) throws IOException {
            getSerializedSize();
            if ((this.f26998b & 1) == 1) {
                eVar.m(1, this.f26999c);
            }
            if ((this.f26998b & 2) == 2) {
                eVar.o(2, this.f27000d);
            }
            eVar.r(this.f26997a);
        }

        @Override // p109ej.p
        public final int getSerializedSize() {
            int i10 = this.f27002f;
            if (i10 != -1) {
                return i10;
            }
            int iB = (this.f26998b & 1) == 1 ? p109ej.e.b(1, this.f26999c) : 0;
            if ((this.f26998b & 2) == 2) {
                iB += p109ej.e.d(2, this.f27000d);
            }
            int size = this.f26997a.size() + iB;
            this.f27002f = size;
            return size;
        }

        @Override // p109ej.q
        public final boolean isInitialized() {
            byte b10 = this.f27001e;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            int i10 = this.f26998b;
            if ((i10 & 1) != 1) {
                this.f27001e = (byte) 0;
                return false;
            }
            if ((i10 & 2) != 2) {
                this.f27001e = (byte) 0;
                return false;
            }
            if (this.f27000d.isInitialized()) {
                this.f27001e = (byte) 1;
                return true;
            }
            this.f27001e = (byte) 0;
            return false;
        }

        @Override // p109ej.p
        public final ej.p.a newBuilderForType() {
            return new C0300b();
        }

        @Override // p109ej.p
        public final ej.p.a toBuilder() {
            C0300b c0300b = new C0300b();
            c0300b.g(this);
            return c0300b;
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends p109ej.h implements p109ej.q {

            /* JADX INFO: renamed from: M, reason: collision with root package name */
            public static final c f27006M;

            /* JADX INFO: renamed from: Q, reason: collision with root package name */
            public static final C0301a f27007Q = new C0301a();

            /* JADX INFO: renamed from: H, reason: collision with root package name */
            public byte f27008H;

            /* JADX INFO: renamed from: L, reason: collision with root package name */
            public int f27009L;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final p109ej.c f27010a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f27011b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public EnumC0303c f27012c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public long f27013d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public float f27014e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public double f27015f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public int f27016g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public int f27017h;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public int f27018j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            public a f27019k;
            public List<c> l;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            public int f27020x;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            public int f27021y;

            /* JADX INFO: renamed from: Yi.a$b$c$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static class C0301a extends p109ej.b<c> {
                @Override // p109ej.r
                public final Object a(p109ej.d dVar, p109ej.f fVar) throws p109ej.j {
                    return new c(dVar, fVar);
                }
            }

            /* JADX INFO: renamed from: Yi.a$b$c$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C0302b extends ej.h.b<c, C0302b> implements p109ej.q {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public int f27022b;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public long f27024d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public float f27025e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public double f27026f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public int f27027g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public int f27028h;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public int f27029j;

                /* JADX INFO: renamed from: x, reason: collision with root package name */
                public int f27031x;

                /* JADX INFO: renamed from: y, reason: collision with root package name */
                public int f27032y;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public EnumC0303c f27023c = EnumC0303c.BYTE;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public a f27030k = a.f26987g;
                public List<c> l = Collections.EMPTY_LIST;

                @Override // p109ej.a.AbstractC0676a
                /* JADX INFO: renamed from: b */
                public final /* bridge */ /* synthetic */ p109ej.a.AbstractC0676a d0(p109ej.d dVar, p109ej.f fVar) throws Throwable {
                    h(dVar, fVar);
                    return this;
                }

                @Override // ej.p.a
                public final p109ej.p build() {
                    c cVarF = f();
                    if (cVarF.isInitialized()) {
                        return cVarF;
                    }
                    throw new p109ej.v();
                }

                @Override // ej.h.b
                /* JADX INFO: renamed from: c */
                public final ej.h.b clone() {
                    C0302b c0302b = new C0302b();
                    c0302b.g(f());
                    return c0302b;
                }

                @Override // ej.h.b
                public final Object clone() throws CloneNotSupportedException {
                    C0302b c0302b = new C0302b();
                    c0302b.g(f());
                    return c0302b;
                }

                @Override // p109ej.a.AbstractC0676a, ej.p.a
                public final /* bridge */ /* synthetic */ ej.p.a d0(p109ej.d dVar, p109ej.f fVar) throws Throwable {
                    h(dVar, fVar);
                    return this;
                }

                @Override // ej.h.b
                public final /* bridge */ /* synthetic */ ej.h.b e(p109ej.h hVar) {
                    g((c) hVar);
                    return this;
                }

                public final c f() {
                    c cVar = new c(this);
                    int i10 = this.f27022b;
                    int i11 = (i10 & 1) != 1 ? 0 : 1;
                    cVar.f27012c = this.f27023c;
                    if ((i10 & 2) == 2) {
                        i11 |= 2;
                    }
                    cVar.f27013d = this.f27024d;
                    if ((i10 & 4) == 4) {
                        i11 |= 4;
                    }
                    cVar.f27014e = this.f27025e;
                    if ((i10 & 8) == 8) {
                        i11 |= 8;
                    }
                    cVar.f27015f = this.f27026f;
                    if ((i10 & 16) == 16) {
                        i11 |= 16;
                    }
                    cVar.f27016g = this.f27027g;
                    if ((i10 & 32) == 32) {
                        i11 |= 32;
                    }
                    cVar.f27017h = this.f27028h;
                    if ((i10 & 64) == 64) {
                        i11 |= 64;
                    }
                    cVar.f27018j = this.f27029j;
                    if ((i10 & 128) == 128) {
                        i11 |= 128;
                    }
                    cVar.f27019k = this.f27030k;
                    if ((i10 & 256) == 256) {
                        this.l = Collections.unmodifiableList(this.l);
                        this.f27022b &= -257;
                    }
                    cVar.l = this.l;
                    if ((i10 & 512) == 512) {
                        i11 |= 256;
                    }
                    cVar.f27020x = this.f27031x;
                    if ((i10 & 1024) == 1024) {
                        i11 |= 512;
                    }
                    cVar.f27021y = this.f27032y;
                    cVar.f27011b = i11;
                    return cVar;
                }

                public final void g(c cVar) {
                    a aVar;
                    if (cVar == c.f27006M) {
                        return;
                    }
                    if ((cVar.f27011b & 1) == 1) {
                        EnumC0303c enumC0303c = cVar.f27012c;
                        enumC0303c.getClass();
                        this.f27022b = 1 | this.f27022b;
                        this.f27023c = enumC0303c;
                    }
                    int i10 = cVar.f27011b;
                    if ((i10 & 2) == 2) {
                        long j10 = cVar.f27013d;
                        this.f27022b |= 2;
                        this.f27024d = j10;
                    }
                    if ((i10 & 4) == 4) {
                        float f10 = cVar.f27014e;
                        this.f27022b = 4 | this.f27022b;
                        this.f27025e = f10;
                    }
                    if ((i10 & 8) == 8) {
                        double d10 = cVar.f27015f;
                        this.f27022b |= 8;
                        this.f27026f = d10;
                    }
                    if ((i10 & 16) == 16) {
                        int i11 = cVar.f27016g;
                        this.f27022b = 16 | this.f27022b;
                        this.f27027g = i11;
                    }
                    if ((i10 & 32) == 32) {
                        int i12 = cVar.f27017h;
                        this.f27022b = 32 | this.f27022b;
                        this.f27028h = i12;
                    }
                    if ((i10 & 64) == 64) {
                        int i13 = cVar.f27018j;
                        this.f27022b = 64 | this.f27022b;
                        this.f27029j = i13;
                    }
                    if ((i10 & 128) == 128) {
                        a aVar2 = cVar.f27019k;
                        if ((this.f27022b & 128) != 128 || (aVar = this.f27030k) == a.f26987g) {
                            this.f27030k = aVar2;
                        } else {
                            c cVar2 = new c();
                            cVar2.g(aVar);
                            cVar2.g(aVar2);
                            this.f27030k = cVar2.f();
                        }
                        this.f27022b |= 128;
                    }
                    if (!cVar.l.isEmpty()) {
                        if (this.l.isEmpty()) {
                            this.l = cVar.l;
                            this.f27022b &= -257;
                        } else {
                            if ((this.f27022b & 256) != 256) {
                                this.l = new ArrayList(this.l);
                                this.f27022b |= 256;
                            }
                            this.l.addAll(cVar.l);
                        }
                    }
                    int i14 = cVar.f27011b;
                    if ((i14 & 256) == 256) {
                        int i15 = cVar.f27020x;
                        this.f27022b |= 512;
                        this.f27031x = i15;
                    }
                    if ((i14 & 512) == 512) {
                        int i16 = cVar.f27021y;
                        this.f27022b |= 1024;
                        this.f27032y = i16;
                    }
                    this.f57381a = this.f57381a.e(cVar.f27010a);
                }

                /* JADX WARN: Code duplicated, block: B:14:0x001b  */
                public final void h(p109ej.d dVar, p109ej.f fVar) throws Throwable {
                    c cVar = null;
                    try {
                        try {
                            c.f27007Q.getClass();
                            g(new c(dVar, fVar));
                        } catch (p109ej.j e10) {
                            c cVar2 = (c) e10.f57396a;
                            try {
                                throw e10;
                            } catch (Throwable th2) {
                                th = th2;
                                cVar = cVar2;
                                if (cVar != null) {
                                    g(cVar);
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        if (cVar != null) {
                            g(cVar);
                        }
                        throw th;
                    }
                }
            }

            /* JADX INFO: renamed from: Yi.a$b$c$c, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public enum EnumC0303c implements ej.i.a {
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

                private static ej.i.b<EnumC0303c> internalValueMap = new C0304a();
                private final int value;

                /* JADX INFO: renamed from: Yi.a$b$c$c$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: MusicApp */
                public static class C0304a implements ej.i.b<EnumC0303c> {
                }

                EnumC0303c(int i10) {
                    this.value = i10;
                }

                public static EnumC0303c a(int i10) {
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

                @Override // ej.i.a
                public final int getNumber() {
                    return this.value;
                }
            }

            static {
                c cVar = new c();
                f27006M = cVar;
                cVar.d();
            }

            public c(C0302b c0302b) {
                this.f27008H = (byte) -1;
                this.f27009L = -1;
                this.f27010a = c0302b.f57381a;
            }

            @Override // p109ej.p
            public final void a(p109ej.e eVar) throws IOException {
                getSerializedSize();
                if ((this.f27011b & 1) == 1) {
                    eVar.l(1, this.f27012c.getNumber());
                }
                if ((this.f27011b & 2) == 2) {
                    long j10 = this.f27013d;
                    eVar.x(2, 0);
                    eVar.w((j10 >> 63) ^ (j10 << 1));
                }
                if ((this.f27011b & 4) == 4) {
                    float f10 = this.f27014e;
                    eVar.x(3, 5);
                    eVar.t(Float.floatToRawIntBits(f10));
                }
                if ((this.f27011b & 8) == 8) {
                    double d10 = this.f27015f;
                    eVar.x(4, 1);
                    eVar.u(Double.doubleToRawLongBits(d10));
                }
                if ((this.f27011b & 16) == 16) {
                    eVar.m(5, this.f27016g);
                }
                if ((this.f27011b & 32) == 32) {
                    eVar.m(6, this.f27017h);
                }
                if ((this.f27011b & 64) == 64) {
                    eVar.m(7, this.f27018j);
                }
                if ((this.f27011b & 128) == 128) {
                    eVar.o(8, this.f27019k);
                }
                for (int i10 = 0; i10 < this.l.size(); i10++) {
                    eVar.o(9, this.l.get(i10));
                }
                if ((this.f27011b & 512) == 512) {
                    eVar.m(10, this.f27021y);
                }
                if ((this.f27011b & 256) == 256) {
                    eVar.m(11, this.f27020x);
                }
                eVar.r(this.f27010a);
            }

            public final void d() {
                this.f27012c = EnumC0303c.BYTE;
                this.f27013d = 0L;
                this.f27014e = 0.0f;
                this.f27015f = 0.0d;
                this.f27016g = 0;
                this.f27017h = 0;
                this.f27018j = 0;
                this.f27019k = a.f26987g;
                this.l = Collections.EMPTY_LIST;
                this.f27020x = 0;
                this.f27021y = 0;
            }

            @Override // p109ej.p
            public final int getSerializedSize() {
                int i10 = this.f27009L;
                if (i10 != -1) {
                    return i10;
                }
                int iA = (this.f27011b & 1) == 1 ? p109ej.e.a(1, this.f27012c.getNumber()) : 0;
                if ((this.f27011b & 2) == 2) {
                    long j10 = this.f27013d;
                    iA += p109ej.e.g((j10 >> 63) ^ (j10 << 1)) + p109ej.e.h(2);
                }
                if ((this.f27011b & 4) == 4) {
                    iA += p109ej.e.h(3) + 4;
                }
                if ((this.f27011b & 8) == 8) {
                    iA += p109ej.e.h(4) + 8;
                }
                if ((this.f27011b & 16) == 16) {
                    iA += p109ej.e.b(5, this.f27016g);
                }
                if ((this.f27011b & 32) == 32) {
                    iA += p109ej.e.b(6, this.f27017h);
                }
                if ((this.f27011b & 64) == 64) {
                    iA += p109ej.e.b(7, this.f27018j);
                }
                if ((this.f27011b & 128) == 128) {
                    iA += p109ej.e.d(8, this.f27019k);
                }
                for (int i11 = 0; i11 < this.l.size(); i11++) {
                    iA += p109ej.e.d(9, this.l.get(i11));
                }
                if ((this.f27011b & 512) == 512) {
                    iA += p109ej.e.b(10, this.f27021y);
                }
                if ((this.f27011b & 256) == 256) {
                    iA += p109ej.e.b(11, this.f27020x);
                }
                int size = this.f27010a.size() + iA;
                this.f27009L = size;
                return size;
            }

            @Override // p109ej.q
            public final boolean isInitialized() {
                byte b10 = this.f27008H;
                if (b10 == 1) {
                    return true;
                }
                if (b10 == 0) {
                    return false;
                }
                if ((this.f27011b & 128) == 128 && !this.f27019k.isInitialized()) {
                    this.f27008H = (byte) 0;
                    return false;
                }
                for (int i10 = 0; i10 < this.l.size(); i10++) {
                    if (!this.l.get(i10).isInitialized()) {
                        this.f27008H = (byte) 0;
                        return false;
                    }
                }
                this.f27008H = (byte) 1;
                return true;
            }

            @Override // p109ej.p
            public final ej.p.a newBuilderForType() {
                return new C0302b();
            }

            @Override // p109ej.p
            public final ej.p.a toBuilder() {
                C0302b c0302b = new C0302b();
                c0302b.g(this);
                return c0302b;
            }

            public c() {
                this.f27008H = (byte) -1;
                this.f27009L = -1;
                this.f27010a = p109ej.c.f57350a;
            }

            public c(p109ej.d dVar, p109ej.f fVar) throws p109ej.j {
                c cVar;
                this.f27008H = (byte) -1;
                this.f27009L = -1;
                d();
                ej.c.b bVar = new ej.c.b();
                p109ej.e eVarJ = p109ej.e.j(bVar, 1);
                boolean z10 = false;
                char c10 = 0;
                while (!z10) {
                    try {
                        try {
                            int iN = dVar.n();
                            switch (iN) {
                                case 0:
                                    break;
                                case 8:
                                    int iK = dVar.k();
                                    EnumC0303c enumC0303cA = EnumC0303c.a(iK);
                                    if (enumC0303cA == null) {
                                        eVarJ.v(iN);
                                        eVarJ.v(iK);
                                    } else {
                                        this.f27011b |= 1;
                                        this.f27012c = enumC0303cA;
                                        continue;
                                    }
                                    break;
                                case 16:
                                    this.f27011b |= 2;
                                    long jL = dVar.l();
                                    this.f27013d = (-(jL & 1)) ^ (jL >>> 1);
                                    continue;
                                case 29:
                                    this.f27011b |= 4;
                                    this.f27014e = Float.intBitsToFloat(dVar.i());
                                    continue;
                                case 33:
                                    this.f27011b |= 8;
                                    this.f27015f = Double.longBitsToDouble(dVar.j());
                                    continue;
                                case 40:
                                    this.f27011b |= 16;
                                    this.f27016g = dVar.k();
                                    continue;
                                case 48:
                                    this.f27011b |= 32;
                                    this.f27017h = dVar.k();
                                    continue;
                                case 56:
                                    this.f27011b |= 64;
                                    this.f27018j = dVar.k();
                                    continue;
                                case 66:
                                    if ((this.f27011b & 128) == 128) {
                                        a aVar = this.f27019k;
                                        aVar.getClass();
                                        cVar = new c();
                                        cVar.g(aVar);
                                    } else {
                                        cVar = null;
                                    }
                                    a aVar2 = (a) dVar.g(a.f26988h, fVar);
                                    this.f27019k = aVar2;
                                    if (cVar != null) {
                                        cVar.g(aVar2);
                                        this.f27019k = cVar.f();
                                    }
                                    this.f27011b |= 128;
                                    continue;
                                case 74:
                                    if ((c10 & 256) != 256) {
                                        this.l = new ArrayList();
                                        c10 = 256;
                                    }
                                    this.l.add((c) dVar.g(f27007Q, fVar));
                                    continue;
                                case 80:
                                    this.f27011b |= 512;
                                    this.f27021y = dVar.k();
                                    continue;
                                case 88:
                                    this.f27011b |= 256;
                                    this.f27020x = dVar.k();
                                    continue;
                                default:
                                    if (!dVar.q(iN, eVarJ)) {
                                        break;
                                    }
                                    break;
                            }
                            z10 = true;
                        } catch (p109ej.j e10) {
                            e10.f57396a = this;
                            throw e10;
                        } catch (IOException e11) {
                            p109ej.j jVar = new p109ej.j(e11.getMessage());
                            jVar.f57396a = this;
                            throw jVar;
                        }
                    } catch (Throwable th2) {
                        if ((c10 & 256) == 256) {
                            this.l = Collections.unmodifiableList(this.l);
                        }
                        try {
                            eVarJ.i();
                        } catch (IOException unused) {
                        } finally {
                            this.f27010a = bVar.c();
                        }
                        throw th2;
                    }
                }
                if ((c10 & 256) == 256) {
                    this.l = Collections.unmodifiableList(this.l);
                }
                try {
                    eVarJ.i();
                } catch (IOException unused2) {
                } finally {
                    this.f27010a = bVar.c();
                }
            }
        }

        public b() {
            this.f27001e = (byte) -1;
            this.f27002f = -1;
            this.f26997a = p109ej.c.f57350a;
        }

        public b(p109ej.d dVar, p109ej.f fVar) throws p109ej.j {
            c.C0302b c0302b;
            this.f27001e = (byte) -1;
            this.f27002f = -1;
            boolean z10 = false;
            this.f26999c = 0;
            this.f27000d = c.f27006M;
            ej.c.b bVar = new ej.c.b();
            p109ej.e eVarJ = p109ej.e.j(bVar, 1);
            while (!z10) {
                try {
                    try {
                        int iN = dVar.n();
                        if (iN != 0) {
                            if (iN == 8) {
                                this.f26998b |= 1;
                                this.f26999c = dVar.k();
                            } else if (iN != 18) {
                                if (!dVar.q(iN, eVarJ)) {
                                }
                            } else {
                                if ((this.f26998b & 2) == 2) {
                                    c cVar = this.f27000d;
                                    cVar.getClass();
                                    c0302b = new c.C0302b();
                                    c0302b.g(cVar);
                                } else {
                                    c0302b = null;
                                }
                                c cVar2 = (c) dVar.g(c.f27007Q, fVar);
                                this.f27000d = cVar2;
                                if (c0302b != null) {
                                    c0302b.g(cVar2);
                                    this.f27000d = c0302b.f();
                                }
                                this.f26998b |= 2;
                            }
                        }
                        z10 = true;
                    } catch (Throwable th2) {
                        try {
                            eVarJ.i();
                        } catch (IOException unused) {
                        } finally {
                            this.f26997a = bVar.c();
                        }
                        throw th2;
                    }
                } catch (p109ej.j e10) {
                    e10.f57396a = this;
                    throw e10;
                } catch (IOException e11) {
                    p109ej.j jVar = new p109ej.j(e11.getMessage());
                    jVar.f57396a = this;
                    throw jVar;
                }
            }
            try {
                eVarJ.i();
            } catch (IOException unused2) {
            } finally {
                this.f26997a = bVar.c();
            }
        }
    }

    public a() {
        this.f26993e = (byte) -1;
        this.f26994f = -1;
        this.f26989a = p109ej.c.f57350a;
    }

    public a(p109ej.d dVar, p109ej.f fVar) throws p109ej.j {
        this.f26993e = (byte) -1;
        this.f26994f = -1;
        boolean z10 = false;
        this.f26991c = 0;
        this.f26992d = Collections.EMPTY_LIST;
        ej.c.b bVar = new ej.c.b();
        p109ej.e eVarJ = p109ej.e.j(bVar, 1);
        char c10 = 0;
        while (!z10) {
            try {
                try {
                    try {
                        int iN = dVar.n();
                        if (iN != 0) {
                            if (iN == 8) {
                                this.f26990b |= 1;
                                this.f26991c = dVar.k();
                            } else if (iN != 18) {
                                if (!dVar.q(iN, eVarJ)) {
                                }
                            } else {
                                if ((c10 & 2) != 2) {
                                    this.f26992d = new ArrayList();
                                    c10 = 2;
                                }
                                this.f26992d.add((b) dVar.g(b.f26996h, fVar));
                            }
                        }
                        z10 = true;
                    } catch (p109ej.j e10) {
                        e10.f57396a = this;
                        throw e10;
                    }
                } catch (IOException e11) {
                    p109ej.j jVar = new p109ej.j(e11.getMessage());
                    jVar.f57396a = this;
                    throw jVar;
                }
            } catch (Throwable th2) {
                if ((c10 & 2) == 2) {
                    this.f26992d = Collections.unmodifiableList(this.f26992d);
                }
                try {
                    eVarJ.i();
                } catch (IOException unused) {
                } finally {
                    this.f26989a = bVar.c();
                }
                throw th2;
            }
        }
        if ((c10 & 2) == 2) {
            this.f26992d = Collections.unmodifiableList(this.f26992d);
        }
        try {
            eVarJ.i();
        } catch (IOException unused2) {
        } finally {
            this.f26989a = bVar.c();
        }
    }
}
