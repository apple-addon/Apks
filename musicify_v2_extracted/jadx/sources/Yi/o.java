package Yi;

import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o extends p109ej.h implements p109ej.q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final o f27279e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f27280f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p109ej.c f27281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p109ej.n f27282b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte f27283c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f27284d;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends p109ej.b<o> {
        @Override // p109ej.r
        public final Object a(p109ej.d dVar, p109ej.f fVar) throws p109ej.j {
            return new o(dVar);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends ej.h.b<o, b> implements p109ej.q {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f27285b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public p109ej.n f27286c = p109ej.m.f57400b;

        @Override // p109ej.a.AbstractC0676a
        /* JADX INFO: renamed from: b */
        public final /* bridge */ /* synthetic */ p109ej.a.AbstractC0676a d0(p109ej.d dVar, p109ej.f fVar) throws Throwable {
            h(dVar, fVar);
            return this;
        }

        @Override // ej.p.a
        public final p109ej.p build() {
            o oVarF = f();
            if (oVarF.isInitialized()) {
                return oVarF;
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
            g((o) hVar);
            return this;
        }

        public final o f() {
            o oVar = new o(this);
            if ((this.f27285b & 1) == 1) {
                this.f27286c = this.f27286c.o();
                this.f27285b &= -2;
            }
            oVar.f27282b = this.f27286c;
            return oVar;
        }

        public final void g(o oVar) {
            if (oVar == o.f27279e) {
                return;
            }
            if (!oVar.f27282b.isEmpty()) {
                if (this.f27286c.isEmpty()) {
                    this.f27286c = oVar.f27282b;
                    this.f27285b &= -2;
                } else {
                    if ((this.f27285b & 1) != 1) {
                        this.f27286c = new p109ej.m(this.f27286c);
                        this.f27285b |= 1;
                    }
                    this.f27286c.addAll(oVar.f27282b);
                }
            }
            this.f57381a = this.f57381a.e(oVar.f27281a);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x001b  */
        public final void h(p109ej.d dVar, p109ej.f fVar) throws Throwable {
            o oVar = null;
            try {
                try {
                    o.f27280f.getClass();
                    g(new o(dVar));
                } catch (p109ej.j e10) {
                    o oVar2 = (o) e10.f57396a;
                    try {
                        throw e10;
                    } catch (Throwable th2) {
                        th = th2;
                        oVar = oVar2;
                        if (oVar != null) {
                            g(oVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (oVar != null) {
                    g(oVar);
                }
                throw th;
            }
        }
    }

    static {
        o oVar = new o();
        f27279e = oVar;
        oVar.f27282b = p109ej.m.f57400b;
    }

    public o(b bVar) {
        this.f27283c = (byte) -1;
        this.f27284d = -1;
        this.f27281a = bVar.f57381a;
    }

    @Override // p109ej.p
    public final void a(p109ej.e eVar) throws IOException {
        getSerializedSize();
        for (int i10 = 0; i10 < this.f27282b.size(); i10++) {
            p109ej.c cVarT = this.f27282b.t(i10);
            eVar.x(1, 2);
            eVar.v(cVarT.size());
            eVar.r(cVarT);
        }
        eVar.r(this.f27281a);
    }

    @Override // p109ej.p
    public final int getSerializedSize() {
        int i10 = this.f27284d;
        if (i10 != -1) {
            return i10;
        }
        int size = 0;
        for (int i11 = 0; i11 < this.f27282b.size(); i11++) {
            p109ej.c cVarT = this.f27282b.t(i11);
            size += cVarT.size() + p109ej.e.f(cVarT.size());
        }
        int size2 = this.f27281a.size() + this.f27282b.size() + size;
        this.f27284d = size2;
        return size2;
    }

    @Override // p109ej.q
    public final boolean isInitialized() {
        byte b10 = this.f27283c;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        this.f27283c = (byte) 1;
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

    public o() {
        this.f27283c = (byte) -1;
        this.f27284d = -1;
        this.f27281a = p109ej.c.f57350a;
    }

    public o(p109ej.d dVar) throws p109ej.j {
        this.f27283c = (byte) -1;
        this.f27284d = -1;
        this.f27282b = p109ej.m.f57400b;
        ej.c.b bVar = new ej.c.b();
        p109ej.e eVarJ = p109ej.e.j(bVar, 1);
        boolean z10 = false;
        boolean z11 = false;
        while (!z10) {
            try {
                try {
                    int iN = dVar.n();
                    if (iN != 0) {
                        if (iN != 10) {
                            if (!dVar.q(iN, eVarJ)) {
                            }
                        } else {
                            p109ej.o oVarE = dVar.e();
                            if (!z11) {
                                this.f27282b = new p109ej.m();
                                z11 = true;
                            }
                            this.f27282b.A0(oVarE);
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
                if (z11) {
                    this.f27282b = this.f27282b.o();
                }
                try {
                    eVarJ.i();
                } catch (IOException unused) {
                } finally {
                    this.f27281a = bVar.c();
                }
                throw th2;
            }
        }
        if (z11) {
            this.f27282b = this.f27282b.o();
        }
        try {
            eVarJ.i();
        } catch (IOException unused2) {
        } finally {
            this.f27281a = bVar.c();
        }
    }
}
