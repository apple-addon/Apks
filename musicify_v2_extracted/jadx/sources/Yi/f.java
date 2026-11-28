package Yi;

import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends ej.h.d<f> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final f f27131g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f27132h = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p109ej.c f27133b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f27134c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f27135d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte f27136e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f27137f;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends p109ej.b<f> {
        @Override // p109ej.r
        public final Object a(p109ej.d dVar, p109ej.f fVar) throws p109ej.j {
            return new f(dVar, fVar);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends ej.h.c<f, b> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f27138d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f27139e;

        @Override // p109ej.a.AbstractC0676a
        /* JADX INFO: renamed from: b */
        public final /* bridge */ /* synthetic */ p109ej.a.AbstractC0676a d0(p109ej.d dVar, p109ej.f fVar) throws Throwable {
            h(dVar, fVar);
            return this;
        }

        @Override // ej.p.a
        public final p109ej.p build() {
            f fVar = new f(this);
            int i10 = (this.f27138d & 1) != 1 ? 0 : 1;
            fVar.f27135d = this.f27139e;
            fVar.f27134c = i10;
            if (fVar.isInitialized()) {
                return fVar;
            }
            throw new p109ej.v();
        }

        @Override // ej.h.b
        /* JADX INFO: renamed from: c */
        public final ej.h.b clone() {
            b bVar = new b();
            f fVar = new f(this);
            int i10 = (this.f27138d & 1) != 1 ? 0 : 1;
            fVar.f27135d = this.f27139e;
            fVar.f27134c = i10;
            bVar.g(fVar);
            return bVar;
        }

        @Override // ej.h.b
        public final Object clone() throws CloneNotSupportedException {
            b bVar = new b();
            f fVar = new f(this);
            int i10 = (this.f27138d & 1) != 1 ? 0 : 1;
            fVar.f27135d = this.f27139e;
            fVar.f27134c = i10;
            bVar.g(fVar);
            return bVar;
        }

        @Override // p109ej.a.AbstractC0676a, ej.p.a
        public final /* bridge */ /* synthetic */ ej.p.a d0(p109ej.d dVar, p109ej.f fVar) throws Throwable {
            h(dVar, fVar);
            return this;
        }

        @Override // ej.h.b
        public final /* bridge */ /* synthetic */ ej.h.b e(p109ej.h hVar) {
            g((f) hVar);
            return this;
        }

        public final void g(f fVar) {
            if (fVar == f.f27131g) {
                return;
            }
            if ((fVar.f27134c & 1) == 1) {
                int i10 = fVar.f27135d;
                this.f27138d = 1 | this.f27138d;
                this.f27139e = i10;
            }
            f(fVar);
            this.f57381a = this.f57381a.e(fVar.f27133b);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x001b  */
        public final void h(p109ej.d dVar, p109ej.f fVar) throws Throwable {
            f fVar2 = null;
            try {
                try {
                    f.f27132h.getClass();
                    g(new f(dVar, fVar));
                } catch (p109ej.j e10) {
                    f fVar3 = (f) e10.f57396a;
                    try {
                        throw e10;
                    } catch (Throwable th2) {
                        th = th2;
                        fVar2 = fVar3;
                        if (fVar2 != null) {
                            g(fVar2);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (fVar2 != null) {
                    g(fVar2);
                }
                throw th;
            }
        }
    }

    static {
        f fVar = new f(0);
        f27131g = fVar;
        fVar.f27135d = 0;
    }

    public f() {
        throw null;
    }

    public f(b bVar) {
        super(bVar);
        this.f27136e = (byte) -1;
        this.f27137f = -1;
        this.f27133b = bVar.f57381a;
    }

    @Override // p109ej.p
    public final void a(p109ej.e eVar) throws IOException {
        getSerializedSize();
        ej.h.d.a aVar = new ej.h.d.a(this);
        if ((this.f27134c & 1) == 1) {
            eVar.m(1, this.f27135d);
        }
        aVar.a(200, eVar);
        eVar.r(this.f27133b);
    }

    @Override // p109ej.q
    public final p109ej.p getDefaultInstanceForType() {
        return f27131g;
    }

    @Override // p109ej.p
    public final int getSerializedSize() {
        int i10 = this.f27137f;
        if (i10 != -1) {
            return i10;
        }
        int size = this.f27133b.size() + e() + ((this.f27134c & 1) == 1 ? p109ej.e.b(1, this.f27135d) : 0);
        this.f27137f = size;
        return size;
    }

    @Override // p109ej.q
    public final boolean isInitialized() {
        byte b10 = this.f27136e;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (d()) {
            this.f27136e = (byte) 1;
            return true;
        }
        this.f27136e = (byte) 0;
        return false;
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

    public f(int i10) {
        this.f27136e = (byte) -1;
        this.f27137f = -1;
        this.f27133b = p109ej.c.f57350a;
    }

    public f(p109ej.d dVar, p109ej.f fVar) throws p109ej.j {
        this.f27136e = (byte) -1;
        this.f27137f = -1;
        boolean z10 = false;
        this.f27135d = 0;
        ej.c.b bVar = new ej.c.b();
        p109ej.e eVarJ = p109ej.e.j(bVar, 1);
        while (!z10) {
            try {
                try {
                    try {
                        int iN = dVar.n();
                        if (iN != 0) {
                            if (iN != 8) {
                                if (!i(dVar, eVarJ, fVar, iN)) {
                                }
                            } else {
                                this.f27134c |= 1;
                                this.f27135d = dVar.k();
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
                    this.f27133b = bVar.c();
                }
                h();
                throw th2;
            }
        }
        try {
            eVarJ.i();
        } catch (IOException unused2) {
        } finally {
            this.f27133b = bVar.c();
        }
        h();
    }
}
