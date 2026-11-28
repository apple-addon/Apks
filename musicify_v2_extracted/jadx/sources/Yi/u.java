package Yi;

import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u extends p109ej.h implements p109ej.q {
    public static final u l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final a f27404x = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p109ej.c f27405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f27406b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f27407c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f27408d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f27409e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f27410f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f27411g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public d f27412h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public byte f27413j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f27414k;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends p109ej.b<u> {
        @Override // p109ej.r
        public final Object a(p109ej.d dVar, p109ej.f fVar) throws p109ej.j {
            return new u(dVar);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends ej.h.b<u, b> implements p109ej.q {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f27415b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f27416c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f27417d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f27419f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f27420g;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public c f27418e = c.ERROR;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public d f27421h = d.LANGUAGE_VERSION;

        @Override // p109ej.a.AbstractC0676a
        /* JADX INFO: renamed from: b */
        public final /* bridge */ /* synthetic */ p109ej.a.AbstractC0676a d0(p109ej.d dVar, p109ej.f fVar) throws Throwable {
            h(dVar, fVar);
            return this;
        }

        @Override // ej.p.a
        public final p109ej.p build() {
            u uVarF = f();
            if (uVarF.isInitialized()) {
                return uVarF;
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
            g((u) hVar);
            return this;
        }

        public final u f() {
            u uVar = new u(this);
            int i10 = this.f27415b;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            uVar.f27407c = this.f27416c;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            uVar.f27408d = this.f27417d;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            uVar.f27409e = this.f27418e;
            if ((i10 & 8) == 8) {
                i11 |= 8;
            }
            uVar.f27410f = this.f27419f;
            if ((i10 & 16) == 16) {
                i11 |= 16;
            }
            uVar.f27411g = this.f27420g;
            if ((i10 & 32) == 32) {
                i11 |= 32;
            }
            uVar.f27412h = this.f27421h;
            uVar.f27406b = i11;
            return uVar;
        }

        public final void g(u uVar) {
            if (uVar == u.l) {
                return;
            }
            int i10 = uVar.f27406b;
            if ((i10 & 1) == 1) {
                int i11 = uVar.f27407c;
                this.f27415b = 1 | this.f27415b;
                this.f27416c = i11;
            }
            if ((i10 & 2) == 2) {
                int i12 = uVar.f27408d;
                this.f27415b = 2 | this.f27415b;
                this.f27417d = i12;
            }
            if ((i10 & 4) == 4) {
                c cVar = uVar.f27409e;
                cVar.getClass();
                this.f27415b = 4 | this.f27415b;
                this.f27418e = cVar;
            }
            int i13 = uVar.f27406b;
            if ((i13 & 8) == 8) {
                int i14 = uVar.f27410f;
                this.f27415b = 8 | this.f27415b;
                this.f27419f = i14;
            }
            if ((i13 & 16) == 16) {
                int i15 = uVar.f27411g;
                this.f27415b = 16 | this.f27415b;
                this.f27420g = i15;
            }
            if ((i13 & 32) == 32) {
                d dVar = uVar.f27412h;
                dVar.getClass();
                this.f27415b = 32 | this.f27415b;
                this.f27421h = dVar;
            }
            this.f57381a = this.f57381a.e(uVar.f27405a);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x001b  */
        public final void h(p109ej.d dVar, p109ej.f fVar) throws Throwable {
            u uVar = null;
            try {
                try {
                    u.f27404x.getClass();
                    g(new u(dVar));
                } catch (p109ej.j e10) {
                    u uVar2 = (u) e10.f57396a;
                    try {
                        throw e10;
                    } catch (Throwable th2) {
                        th = th2;
                        uVar = uVar2;
                        if (uVar != null) {
                            g(uVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (uVar != null) {
                    g(uVar);
                }
                throw th;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public enum c implements ej.i.a {
        WARNING(0),
        ERROR(1),
        HIDDEN(2);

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

    /* JADX INFO: compiled from: MusicApp */
    public enum d implements ej.i.a {
        LANGUAGE_VERSION(0),
        COMPILER_VERSION(1),
        API_VERSION(2);

        private static ej.i.b<d> internalValueMap = new a();
        private final int value;

        /* JADX INFO: compiled from: MusicApp */
        public static class a implements ej.i.b<d> {
        }

        d(int i10) {
            this.value = i10;
        }

        @Override // ej.i.a
        public final int getNumber() {
            return this.value;
        }
    }

    static {
        u uVar = new u();
        l = uVar;
        uVar.f27407c = 0;
        uVar.f27408d = 0;
        uVar.f27409e = c.ERROR;
        uVar.f27410f = 0;
        uVar.f27411g = 0;
        uVar.f27412h = d.LANGUAGE_VERSION;
    }

    public u(b bVar) {
        this.f27413j = (byte) -1;
        this.f27414k = -1;
        this.f27405a = bVar.f57381a;
    }

    @Override // p109ej.p
    public final void a(p109ej.e eVar) throws IOException {
        getSerializedSize();
        if ((this.f27406b & 1) == 1) {
            eVar.m(1, this.f27407c);
        }
        if ((this.f27406b & 2) == 2) {
            eVar.m(2, this.f27408d);
        }
        if ((this.f27406b & 4) == 4) {
            eVar.l(3, this.f27409e.getNumber());
        }
        if ((this.f27406b & 8) == 8) {
            eVar.m(4, this.f27410f);
        }
        if ((this.f27406b & 16) == 16) {
            eVar.m(5, this.f27411g);
        }
        if ((this.f27406b & 32) == 32) {
            eVar.l(6, this.f27412h.getNumber());
        }
        eVar.r(this.f27405a);
    }

    @Override // p109ej.p
    public final int getSerializedSize() {
        int i10 = this.f27414k;
        if (i10 != -1) {
            return i10;
        }
        int iB = (this.f27406b & 1) == 1 ? p109ej.e.b(1, this.f27407c) : 0;
        if ((this.f27406b & 2) == 2) {
            iB += p109ej.e.b(2, this.f27408d);
        }
        if ((this.f27406b & 4) == 4) {
            iB += p109ej.e.a(3, this.f27409e.getNumber());
        }
        if ((this.f27406b & 8) == 8) {
            iB += p109ej.e.b(4, this.f27410f);
        }
        if ((this.f27406b & 16) == 16) {
            iB += p109ej.e.b(5, this.f27411g);
        }
        if ((this.f27406b & 32) == 32) {
            iB += p109ej.e.a(6, this.f27412h.getNumber());
        }
        int size = this.f27405a.size() + iB;
        this.f27414k = size;
        return size;
    }

    @Override // p109ej.q
    public final boolean isInitialized() {
        byte b10 = this.f27413j;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        this.f27413j = (byte) 1;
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

    public u() {
        this.f27413j = (byte) -1;
        this.f27414k = -1;
        this.f27405a = p109ej.c.f57350a;
    }

    public u(p109ej.d dVar) throws p109ej.j {
        this.f27413j = (byte) -1;
        this.f27414k = -1;
        boolean z10 = false;
        this.f27407c = 0;
        this.f27408d = 0;
        this.f27409e = c.ERROR;
        this.f27410f = 0;
        this.f27411g = 0;
        this.f27412h = d.LANGUAGE_VERSION;
        ej.c.b bVar = new ej.c.b();
        p109ej.e eVarJ = p109ej.e.j(bVar, 1);
        while (!z10) {
            try {
                try {
                    try {
                        int iN = dVar.n();
                        if (iN != 0) {
                            if (iN == 8) {
                                this.f27406b |= 1;
                                this.f27407c = dVar.k();
                            } else if (iN != 16) {
                                d dVar2 = null;
                                c cVar = null;
                                if (iN == 24) {
                                    int iK = dVar.k();
                                    if (iK == 0) {
                                        cVar = c.WARNING;
                                    } else if (iK == 1) {
                                        cVar = c.ERROR;
                                    } else if (iK == 2) {
                                        cVar = c.HIDDEN;
                                    }
                                    if (cVar == null) {
                                        eVarJ.v(iN);
                                        eVarJ.v(iK);
                                    } else {
                                        this.f27406b |= 4;
                                        this.f27409e = cVar;
                                    }
                                } else if (iN == 32) {
                                    this.f27406b |= 8;
                                    this.f27410f = dVar.k();
                                } else if (iN == 40) {
                                    this.f27406b |= 16;
                                    this.f27411g = dVar.k();
                                } else if (iN != 48) {
                                    if (!dVar.q(iN, eVarJ)) {
                                    }
                                } else {
                                    int iK2 = dVar.k();
                                    if (iK2 == 0) {
                                        dVar2 = d.LANGUAGE_VERSION;
                                    } else if (iK2 == 1) {
                                        dVar2 = d.COMPILER_VERSION;
                                    } else if (iK2 == 2) {
                                        dVar2 = d.API_VERSION;
                                    }
                                    if (dVar2 == null) {
                                        eVarJ.v(iN);
                                        eVarJ.v(iK2);
                                    } else {
                                        this.f27406b |= 32;
                                        this.f27412h = dVar2;
                                    }
                                }
                            } else {
                                this.f27406b |= 2;
                                this.f27408d = dVar.k();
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
                try {
                    eVarJ.i();
                } catch (IOException unused) {
                } finally {
                    this.f27405a = bVar.c();
                }
                throw th2;
            }
        }
        try {
            eVarJ.i();
        } catch (IOException unused2) {
        } finally {
            this.f27405a = bVar.c();
        }
    }
}
