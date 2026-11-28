package Yi;

import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t extends ej.h.d<t> {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final t f27386x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final a f27387y = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p109ej.c f27388b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f27389c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f27390d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f27391e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p f27392f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f27393g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p f27394h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f27395j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public byte f27396k;
    public int l;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends p109ej.b<t> {
        @Override // p109ej.r
        public final Object a(p109ej.d dVar, p109ej.f fVar) throws p109ej.j {
            return new t(dVar, fVar);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends ej.h.c<t, b> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f27397d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f27398e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f27399f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public p f27400g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f27401h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public p f27402j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f27403k;

        public b() {
            p pVar = p.f27287V;
            this.f27400g = pVar;
            this.f27402j = pVar;
        }

        @Override // p109ej.a.AbstractC0676a
        /* JADX INFO: renamed from: b */
        public final /* bridge */ /* synthetic */ p109ej.a.AbstractC0676a d0(p109ej.d dVar, p109ej.f fVar) throws Throwable {
            i(dVar, fVar);
            return this;
        }

        @Override // ej.p.a
        public final p109ej.p build() {
            t tVarG = g();
            if (tVarG.isInitialized()) {
                return tVarG;
            }
            throw new p109ej.v();
        }

        @Override // ej.h.b
        /* JADX INFO: renamed from: c */
        public final ej.h.b clone() {
            b bVar = new b();
            bVar.h(g());
            return bVar;
        }

        @Override // ej.h.b
        public final Object clone() throws CloneNotSupportedException {
            b bVar = new b();
            bVar.h(g());
            return bVar;
        }

        @Override // p109ej.a.AbstractC0676a, ej.p.a
        public final /* bridge */ /* synthetic */ ej.p.a d0(p109ej.d dVar, p109ej.f fVar) throws Throwable {
            i(dVar, fVar);
            return this;
        }

        @Override // ej.h.b
        public final /* bridge */ /* synthetic */ ej.h.b e(p109ej.h hVar) {
            h((t) hVar);
            return this;
        }

        public final t g() {
            t tVar = new t(this);
            int i10 = this.f27397d;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            tVar.f27390d = this.f27398e;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            tVar.f27391e = this.f27399f;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            tVar.f27392f = this.f27400g;
            if ((i10 & 8) == 8) {
                i11 |= 8;
            }
            tVar.f27393g = this.f27401h;
            if ((i10 & 16) == 16) {
                i11 |= 16;
            }
            tVar.f27394h = this.f27402j;
            if ((i10 & 32) == 32) {
                i11 |= 32;
            }
            tVar.f27395j = this.f27403k;
            tVar.f27389c = i11;
            return tVar;
        }

        public final void h(t tVar) {
            p pVar;
            p pVar2;
            if (tVar == t.f27386x) {
                return;
            }
            int i10 = tVar.f27389c;
            if ((i10 & 1) == 1) {
                int i11 = tVar.f27390d;
                this.f27397d = 1 | this.f27397d;
                this.f27398e = i11;
            }
            if ((i10 & 2) == 2) {
                int i12 = tVar.f27391e;
                this.f27397d = 2 | this.f27397d;
                this.f27399f = i12;
            }
            if ((i10 & 4) == 4) {
                p pVar3 = tVar.f27392f;
                if ((this.f27397d & 4) != 4 || (pVar2 = this.f27400g) == p.f27287V) {
                    this.f27400g = pVar3;
                } else {
                    p.c cVarL = p.l(pVar2);
                    cVarL.h(pVar3);
                    this.f27400g = cVarL.g();
                }
                this.f27397d |= 4;
            }
            int i13 = tVar.f27389c;
            if ((i13 & 8) == 8) {
                int i14 = tVar.f27393g;
                this.f27397d = 8 | this.f27397d;
                this.f27401h = i14;
            }
            if ((i13 & 16) == 16) {
                p pVar4 = tVar.f27394h;
                if ((this.f27397d & 16) != 16 || (pVar = this.f27402j) == p.f27287V) {
                    this.f27402j = pVar4;
                } else {
                    p.c cVarL2 = p.l(pVar);
                    cVarL2.h(pVar4);
                    this.f27402j = cVarL2.g();
                }
                this.f27397d |= 16;
            }
            if ((tVar.f27389c & 32) == 32) {
                int i15 = tVar.f27395j;
                this.f27397d = 32 | this.f27397d;
                this.f27403k = i15;
            }
            f(tVar);
            this.f57381a = this.f57381a.e(tVar.f27388b);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x001b  */
        public final void i(p109ej.d dVar, p109ej.f fVar) throws Throwable {
            t tVar = null;
            try {
                try {
                    t.f27387y.getClass();
                    h(new t(dVar, fVar));
                } catch (p109ej.j e10) {
                    t tVar2 = (t) e10.f57396a;
                    try {
                        throw e10;
                    } catch (Throwable th2) {
                        th = th2;
                        tVar = tVar2;
                        if (tVar != null) {
                            h(tVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (tVar != null) {
                    h(tVar);
                }
                throw th;
            }
        }
    }

    static {
        t tVar = new t(0);
        f27386x = tVar;
        tVar.f27390d = 0;
        tVar.f27391e = 0;
        p pVar = p.f27287V;
        tVar.f27392f = pVar;
        tVar.f27393g = 0;
        tVar.f27394h = pVar;
        tVar.f27395j = 0;
    }

    public t() {
        throw null;
    }

    public t(b bVar) {
        super(bVar);
        this.f27396k = (byte) -1;
        this.l = -1;
        this.f27388b = bVar.f57381a;
    }

    @Override // p109ej.p
    public final void a(p109ej.e eVar) throws IOException {
        getSerializedSize();
        ej.h.d.a aVar = new ej.h.d.a(this);
        if ((this.f27389c & 1) == 1) {
            eVar.m(1, this.f27390d);
        }
        if ((this.f27389c & 2) == 2) {
            eVar.m(2, this.f27391e);
        }
        if ((this.f27389c & 4) == 4) {
            eVar.o(3, this.f27392f);
        }
        if ((this.f27389c & 16) == 16) {
            eVar.o(4, this.f27394h);
        }
        if ((this.f27389c & 8) == 8) {
            eVar.m(5, this.f27393g);
        }
        if ((this.f27389c & 32) == 32) {
            eVar.m(6, this.f27395j);
        }
        aVar.a(200, eVar);
        eVar.r(this.f27388b);
    }

    @Override // p109ej.q
    public final p109ej.p getDefaultInstanceForType() {
        return f27386x;
    }

    @Override // p109ej.p
    public final int getSerializedSize() {
        int i10 = this.l;
        if (i10 != -1) {
            return i10;
        }
        int iB = (this.f27389c & 1) == 1 ? p109ej.e.b(1, this.f27390d) : 0;
        if ((this.f27389c & 2) == 2) {
            iB += p109ej.e.b(2, this.f27391e);
        }
        if ((this.f27389c & 4) == 4) {
            iB += p109ej.e.d(3, this.f27392f);
        }
        if ((this.f27389c & 16) == 16) {
            iB += p109ej.e.d(4, this.f27394h);
        }
        if ((this.f27389c & 8) == 8) {
            iB += p109ej.e.b(5, this.f27393g);
        }
        if ((this.f27389c & 32) == 32) {
            iB += p109ej.e.b(6, this.f27395j);
        }
        int size = this.f27388b.size() + e() + iB;
        this.l = size;
        return size;
    }

    @Override // p109ej.q
    public final boolean isInitialized() {
        byte b10 = this.f27396k;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        int i10 = this.f27389c;
        if ((i10 & 2) != 2) {
            this.f27396k = (byte) 0;
            return false;
        }
        if ((i10 & 4) == 4 && !this.f27392f.isInitialized()) {
            this.f27396k = (byte) 0;
            return false;
        }
        if ((this.f27389c & 16) == 16 && !this.f27394h.isInitialized()) {
            this.f27396k = (byte) 0;
            return false;
        }
        if (d()) {
            this.f27396k = (byte) 1;
            return true;
        }
        this.f27396k = (byte) 0;
        return false;
    }

    @Override // p109ej.p
    public final ej.p.a newBuilderForType() {
        return new b();
    }

    @Override // p109ej.p
    public final ej.p.a toBuilder() {
        b bVar = new b();
        bVar.h(this);
        return bVar;
    }

    public t(int i10) {
        this.f27396k = (byte) -1;
        this.l = -1;
        this.f27388b = p109ej.c.f57350a;
    }

    public t(p109ej.d dVar, p109ej.f fVar) throws p109ej.j {
        this.f27396k = (byte) -1;
        this.l = -1;
        boolean z10 = false;
        this.f27390d = 0;
        this.f27391e = 0;
        p pVar = p.f27287V;
        this.f27392f = pVar;
        this.f27393g = 0;
        this.f27394h = pVar;
        this.f27395j = 0;
        ej.c.b bVar = new ej.c.b();
        p109ej.e eVarJ = p109ej.e.j(bVar, 1);
        while (!z10) {
            try {
                try {
                    int iN = dVar.n();
                    if (iN != 0) {
                        if (iN == 8) {
                            this.f27389c |= 1;
                            this.f27390d = dVar.k();
                        } else if (iN != 16) {
                            p.c cVarL = null;
                            if (iN == 26) {
                                if ((this.f27389c & 4) == 4) {
                                    p pVar2 = this.f27392f;
                                    pVar2.getClass();
                                    cVarL = p.l(pVar2);
                                }
                                p pVar3 = (p) dVar.g(p.f27288W, fVar);
                                this.f27392f = pVar3;
                                if (cVarL != null) {
                                    cVarL.h(pVar3);
                                    this.f27392f = cVarL.g();
                                }
                                this.f27389c |= 4;
                            } else if (iN == 34) {
                                if ((this.f27389c & 16) == 16) {
                                    p pVar4 = this.f27394h;
                                    pVar4.getClass();
                                    cVarL = p.l(pVar4);
                                }
                                p pVar5 = (p) dVar.g(p.f27288W, fVar);
                                this.f27394h = pVar5;
                                if (cVarL != null) {
                                    cVarL.h(pVar5);
                                    this.f27394h = cVarL.g();
                                }
                                this.f27389c |= 16;
                            } else if (iN == 40) {
                                this.f27389c |= 8;
                                this.f27393g = dVar.k();
                            } else if (iN != 48) {
                                if (!i(dVar, eVarJ, fVar, iN)) {
                                }
                            } else {
                                this.f27389c |= 32;
                                this.f27395j = dVar.k();
                            }
                        } else {
                            this.f27389c |= 2;
                            this.f27391e = dVar.k();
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
                try {
                    eVarJ.i();
                } catch (IOException unused) {
                } finally {
                    this.f27388b = bVar.c();
                }
                h();
                throw th2;
            }
        }
        try {
            eVarJ.i();
        } catch (IOException unused2) {
        } finally {
            this.f27388b = bVar.c();
        }
        h();
    }
}
