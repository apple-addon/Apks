package Yi;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends p109ej.h implements p109ej.q {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final g f27140x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final a f27141y = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p109ej.c f27142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f27143b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f27144c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f27145d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f27146e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p f27147f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f27148g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List<g> f27149h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public List<g> f27150j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public byte f27151k;
    public int l;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends p109ej.b<g> {
        @Override // p109ej.r
        public final Object a(p109ej.d dVar, p109ej.f fVar) throws p109ej.j {
            return new g(dVar, fVar);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends ej.h.b<g, b> implements p109ej.q {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f27152b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f27153c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f27154d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public c f27155e = c.TRUE;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public p f27156f = p.f27287V;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f27157g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public List<g> f27158h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public List<g> f27159j;

        public b() {
            List<g> list = Collections.EMPTY_LIST;
            this.f27158h = list;
            this.f27159j = list;
        }

        @Override // p109ej.a.AbstractC0676a
        /* JADX INFO: renamed from: b */
        public final /* bridge */ /* synthetic */ p109ej.a.AbstractC0676a d0(p109ej.d dVar, p109ej.f fVar) throws Throwable {
            h(dVar, fVar);
            return this;
        }

        @Override // ej.p.a
        public final p109ej.p build() {
            g gVarF = f();
            if (gVarF.isInitialized()) {
                return gVarF;
            }
            throw new p109ej.v();
        }

        @Override // ej.h.b
        /* JADX INFO: renamed from: c */
        public final ej.h.b clone() {
            b bVar = new b();
            bVar.g(f());
            return bVar;
        }

        @Override // ej.h.b
        public final Object clone() throws CloneNotSupportedException {
            b bVar = new b();
            bVar.g(f());
            return bVar;
        }

        @Override // p109ej.a.AbstractC0676a, ej.p.a
        public final /* bridge */ /* synthetic */ ej.p.a d0(p109ej.d dVar, p109ej.f fVar) throws Throwable {
            h(dVar, fVar);
            return this;
        }

        @Override // ej.h.b
        public final /* bridge */ /* synthetic */ ej.h.b e(p109ej.h hVar) {
            g((g) hVar);
            return this;
        }

        public final g f() {
            g gVar = new g(this);
            int i10 = this.f27152b;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            gVar.f27144c = this.f27153c;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            gVar.f27145d = this.f27154d;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            gVar.f27146e = this.f27155e;
            if ((i10 & 8) == 8) {
                i11 |= 8;
            }
            gVar.f27147f = this.f27156f;
            if ((i10 & 16) == 16) {
                i11 |= 16;
            }
            gVar.f27148g = this.f27157g;
            if ((i10 & 32) == 32) {
                this.f27158h = Collections.unmodifiableList(this.f27158h);
                this.f27152b &= -33;
            }
            gVar.f27149h = this.f27158h;
            if ((this.f27152b & 64) == 64) {
                this.f27159j = Collections.unmodifiableList(this.f27159j);
                this.f27152b &= -65;
            }
            gVar.f27150j = this.f27159j;
            gVar.f27143b = i11;
            return gVar;
        }

        public final void g(g gVar) {
            p pVar;
            if (gVar == g.f27140x) {
                return;
            }
            int i10 = gVar.f27143b;
            if ((i10 & 1) == 1) {
                int i11 = gVar.f27144c;
                this.f27152b = 1 | this.f27152b;
                this.f27153c = i11;
            }
            if ((i10 & 2) == 2) {
                int i12 = gVar.f27145d;
                this.f27152b = 2 | this.f27152b;
                this.f27154d = i12;
            }
            if ((i10 & 4) == 4) {
                c cVar = gVar.f27146e;
                cVar.getClass();
                this.f27152b = 4 | this.f27152b;
                this.f27155e = cVar;
            }
            if ((gVar.f27143b & 8) == 8) {
                p pVar2 = gVar.f27147f;
                if ((this.f27152b & 8) != 8 || (pVar = this.f27156f) == p.f27287V) {
                    this.f27156f = pVar2;
                } else {
                    p.c cVarL = p.l(pVar);
                    cVarL.h(pVar2);
                    this.f27156f = cVarL.g();
                }
                this.f27152b |= 8;
            }
            if ((gVar.f27143b & 16) == 16) {
                int i13 = gVar.f27148g;
                this.f27152b = 16 | this.f27152b;
                this.f27157g = i13;
            }
            if (!gVar.f27149h.isEmpty()) {
                if (this.f27158h.isEmpty()) {
                    this.f27158h = gVar.f27149h;
                    this.f27152b &= -33;
                } else {
                    if ((this.f27152b & 32) != 32) {
                        this.f27158h = new ArrayList(this.f27158h);
                        this.f27152b |= 32;
                    }
                    this.f27158h.addAll(gVar.f27149h);
                }
            }
            if (!gVar.f27150j.isEmpty()) {
                if (this.f27159j.isEmpty()) {
                    this.f27159j = gVar.f27150j;
                    this.f27152b &= -65;
                } else {
                    if ((this.f27152b & 64) != 64) {
                        this.f27159j = new ArrayList(this.f27159j);
                        this.f27152b |= 64;
                    }
                    this.f27159j.addAll(gVar.f27150j);
                }
            }
            this.f57381a = this.f57381a.e(gVar.f27142a);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x001b  */
        public final void h(p109ej.d dVar, p109ej.f fVar) throws Throwable {
            g gVar = null;
            try {
                try {
                    g.f27141y.getClass();
                    g(new g(dVar, fVar));
                } catch (p109ej.j e10) {
                    g gVar2 = (g) e10.f57396a;
                    try {
                        throw e10;
                    } catch (Throwable th2) {
                        th = th2;
                        gVar = gVar2;
                        if (gVar != null) {
                            g(gVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (gVar != null) {
                    g(gVar);
                }
                throw th;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public enum c implements ej.i.a {
        TRUE(0),
        FALSE(1),
        NULL(2);

        private static ej.i.b<c> internalValueMap = new a();
        private final int value;

        /* JADX INFO: compiled from: MusicApp */
        public static class a implements ej.i.b<c> {
        }

        c(int i10) {
            this.value = i10;
        }

        @Override // ej.i.a
        public final int getNumber() {
            return this.value;
        }
    }

    static {
        g gVar = new g();
        f27140x = gVar;
        gVar.f27144c = 0;
        gVar.f27145d = 0;
        gVar.f27146e = c.TRUE;
        gVar.f27147f = p.f27287V;
        gVar.f27148g = 0;
        List<g> list = Collections.EMPTY_LIST;
        gVar.f27149h = list;
        gVar.f27150j = list;
    }

    public g(b bVar) {
        this.f27151k = (byte) -1;
        this.l = -1;
        this.f27142a = bVar.f57381a;
    }

    @Override // p109ej.p
    public final void a(p109ej.e eVar) throws IOException {
        getSerializedSize();
        if ((this.f27143b & 1) == 1) {
            eVar.m(1, this.f27144c);
        }
        if ((this.f27143b & 2) == 2) {
            eVar.m(2, this.f27145d);
        }
        if ((this.f27143b & 4) == 4) {
            eVar.l(3, this.f27146e.getNumber());
        }
        if ((this.f27143b & 8) == 8) {
            eVar.o(4, this.f27147f);
        }
        if ((this.f27143b & 16) == 16) {
            eVar.m(5, this.f27148g);
        }
        for (int i10 = 0; i10 < this.f27149h.size(); i10++) {
            eVar.o(6, this.f27149h.get(i10));
        }
        for (int i11 = 0; i11 < this.f27150j.size(); i11++) {
            eVar.o(7, this.f27150j.get(i11));
        }
        eVar.r(this.f27142a);
    }

    @Override // p109ej.p
    public final int getSerializedSize() {
        int i10 = this.l;
        if (i10 != -1) {
            return i10;
        }
        int iB = (this.f27143b & 1) == 1 ? p109ej.e.b(1, this.f27144c) : 0;
        if ((this.f27143b & 2) == 2) {
            iB += p109ej.e.b(2, this.f27145d);
        }
        if ((this.f27143b & 4) == 4) {
            iB += p109ej.e.a(3, this.f27146e.getNumber());
        }
        if ((this.f27143b & 8) == 8) {
            iB += p109ej.e.d(4, this.f27147f);
        }
        if ((this.f27143b & 16) == 16) {
            iB += p109ej.e.b(5, this.f27148g);
        }
        for (int i11 = 0; i11 < this.f27149h.size(); i11++) {
            iB += p109ej.e.d(6, this.f27149h.get(i11));
        }
        for (int i12 = 0; i12 < this.f27150j.size(); i12++) {
            iB += p109ej.e.d(7, this.f27150j.get(i12));
        }
        int size = this.f27142a.size() + iB;
        this.l = size;
        return size;
    }

    @Override // p109ej.q
    public final boolean isInitialized() {
        byte b10 = this.f27151k;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if ((this.f27143b & 8) == 8 && !this.f27147f.isInitialized()) {
            this.f27151k = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < this.f27149h.size(); i10++) {
            if (!this.f27149h.get(i10).isInitialized()) {
                this.f27151k = (byte) 0;
                return false;
            }
        }
        for (int i11 = 0; i11 < this.f27150j.size(); i11++) {
            if (!this.f27150j.get(i11).isInitialized()) {
                this.f27151k = (byte) 0;
                return false;
            }
        }
        this.f27151k = (byte) 1;
        return true;
    }

    @Override // p109ej.p
    public final ej.p.a newBuilderForType() {
        return new b();
    }

    @Override // p109ej.p
    public final ej.p.a toBuilder() {
        b bVar = new b();
        bVar.g(this);
        return bVar;
    }

    public g() {
        this.f27151k = (byte) -1;
        this.l = -1;
        this.f27142a = p109ej.c.f57350a;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public g(p109ej.d dVar, p109ej.f fVar) throws p109ej.j {
        this.f27151k = (byte) -1;
        this.l = -1;
        boolean z10 = false;
        this.f27144c = 0;
        this.f27145d = 0;
        this.f27146e = c.TRUE;
        this.f27147f = p.f27287V;
        this.f27148g = 0;
        List<g> list = Collections.EMPTY_LIST;
        this.f27149h = list;
        this.f27150j = list;
        ej.c.b bVar = new ej.c.b();
        p109ej.e eVarJ = p109ej.e.j(bVar, 1);
        int i10 = 0;
        while (!z10) {
            try {
                try {
                    int iN = dVar.n();
                    if (iN != 0) {
                        if (iN == 8) {
                            this.f27143b |= 1;
                            this.f27144c = dVar.k();
                        } else if (iN != 16) {
                            p.c cVarL = null;
                            c cVar = null;
                            if (iN == 24) {
                                int iK = dVar.k();
                                if (iK == 0) {
                                    cVar = c.TRUE;
                                } else if (iK == 1) {
                                    cVar = c.FALSE;
                                } else if (iK == 2) {
                                    cVar = c.NULL;
                                }
                                if (cVar == null) {
                                    eVarJ.v(iN);
                                    eVarJ.v(iK);
                                } else {
                                    this.f27143b |= 4;
                                    this.f27146e = cVar;
                                }
                            } else if (iN == 34) {
                                if ((this.f27143b & 8) == 8) {
                                    p pVar = this.f27147f;
                                    pVar.getClass();
                                    cVarL = p.l(pVar);
                                }
                                p pVar2 = (p) dVar.g(p.f27288W, fVar);
                                this.f27147f = pVar2;
                                if (cVarL != null) {
                                    cVarL.h(pVar2);
                                    this.f27147f = cVarL.g();
                                }
                                this.f27143b |= 8;
                            } else if (iN != 40) {
                                a aVar = f27141y;
                                if (iN == 50) {
                                    int i11 = (i10 == true ? 1 : 0) & 32;
                                    i10 = i10;
                                    if (i11 != 32) {
                                        this.f27149h = new ArrayList();
                                        i10 = (i10 == true ? 1 : 0) | 32;
                                    }
                                    this.f27149h.add((g) dVar.g(aVar, fVar));
                                } else if (iN != 58) {
                                    if (!dVar.q(iN, eVarJ)) {
                                    }
                                } else {
                                    int i12 = (i10 == true ? 1 : 0) & 64;
                                    i10 = i10;
                                    if (i12 != 64) {
                                        this.f27150j = new ArrayList();
                                        i10 = (i10 == true ? 1 : 0) | 64;
                                    }
                                    this.f27150j.add((g) dVar.g(aVar, fVar));
                                }
                            } else {
                                this.f27143b |= 16;
                                this.f27148g = dVar.k();
                            }
                        } else {
                            this.f27143b |= 2;
                            this.f27145d = dVar.k();
                        }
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
                if (((i10 == true ? 1 : 0) & 32) == 32) {
                    this.f27149h = Collections.unmodifiableList(this.f27149h);
                }
                if (((i10 == true ? 1 : 0) & 64) == 64) {
                    this.f27150j = Collections.unmodifiableList(this.f27150j);
                }
                try {
                    eVarJ.i();
                } catch (IOException unused) {
                } finally {
                    this.f27142a = bVar.c();
                }
                throw th2;
            }
        }
        if (((i10 == true ? 1 : 0) & 32) == 32) {
            this.f27149h = Collections.unmodifiableList(this.f27149h);
        }
        if (((i10 == true ? 1 : 0) & 64) == 64) {
            this.f27150j = Collections.unmodifiableList(this.f27150j);
        }
        try {
            eVarJ.i();
        } catch (IOException unused2) {
        } finally {
            this.f27142a = bVar.c();
        }
    }
}
