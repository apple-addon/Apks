package Yi;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class v extends p109ej.h implements p109ej.q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final v f27422e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f27423f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p109ej.c f27424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List<u> f27425b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte f27426c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f27427d;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends p109ej.b<v> {
        @Override // p109ej.r
        public final Object a(p109ej.d dVar, p109ej.f fVar) throws p109ej.j {
            return new v(dVar, fVar);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends ej.h.b<v, b> implements p109ej.q {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f27428b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public List<u> f27429c = Collections.EMPTY_LIST;

        @Override // p109ej.a.AbstractC0676a
        /* JADX INFO: renamed from: b */
        public final /* bridge */ /* synthetic */ p109ej.a.AbstractC0676a d0(p109ej.d dVar, p109ej.f fVar) throws Throwable {
            h(dVar, fVar);
            return this;
        }

        @Override // ej.p.a
        public final p109ej.p build() {
            v vVarF = f();
            if (vVarF.isInitialized()) {
                return vVarF;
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
            g((v) hVar);
            return this;
        }

        public final v f() {
            v vVar = new v(this);
            if ((this.f27428b & 1) == 1) {
                this.f27429c = Collections.unmodifiableList(this.f27429c);
                this.f27428b &= -2;
            }
            vVar.f27425b = this.f27429c;
            return vVar;
        }

        public final void g(v vVar) {
            if (vVar == v.f27422e) {
                return;
            }
            if (!vVar.f27425b.isEmpty()) {
                if (this.f27429c.isEmpty()) {
                    this.f27429c = vVar.f27425b;
                    this.f27428b &= -2;
                } else {
                    if ((this.f27428b & 1) != 1) {
                        this.f27429c = new ArrayList(this.f27429c);
                        this.f27428b |= 1;
                    }
                    this.f27429c.addAll(vVar.f27425b);
                }
            }
            this.f57381a = this.f57381a.e(vVar.f27424a);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x001b  */
        public final void h(p109ej.d dVar, p109ej.f fVar) throws Throwable {
            v vVar = null;
            try {
                try {
                    v.f27423f.getClass();
                    g(new v(dVar, fVar));
                } catch (p109ej.j e10) {
                    v vVar2 = (v) e10.f57396a;
                    try {
                        throw e10;
                    } catch (Throwable th2) {
                        th = th2;
                        vVar = vVar2;
                        if (vVar != null) {
                            g(vVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (vVar != null) {
                    g(vVar);
                }
                throw th;
            }
        }
    }

    static {
        v vVar = new v();
        f27422e = vVar;
        vVar.f27425b = Collections.EMPTY_LIST;
    }

    public v(b bVar) {
        this.f27426c = (byte) -1;
        this.f27427d = -1;
        this.f27424a = bVar.f57381a;
    }

    @Override // p109ej.p
    public final void a(p109ej.e eVar) throws IOException {
        getSerializedSize();
        for (int i10 = 0; i10 < this.f27425b.size(); i10++) {
            eVar.o(1, this.f27425b.get(i10));
        }
        eVar.r(this.f27424a);
    }

    public final b d() {
        b bVar = new b();
        bVar.g(this);
        return bVar;
    }

    @Override // p109ej.p
    public final int getSerializedSize() {
        int i10 = this.f27427d;
        if (i10 != -1) {
            return i10;
        }
        int iD = 0;
        for (int i11 = 0; i11 < this.f27425b.size(); i11++) {
            iD += p109ej.e.d(1, this.f27425b.get(i11));
        }
        int size = this.f27424a.size() + iD;
        this.f27427d = size;
        return size;
    }

    @Override // p109ej.q
    public final boolean isInitialized() {
        byte b10 = this.f27426c;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        this.f27426c = (byte) 1;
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

    public v() {
        this.f27426c = (byte) -1;
        this.f27427d = -1;
        this.f27424a = p109ej.c.f57350a;
    }

    public v(p109ej.d dVar, p109ej.f fVar) throws p109ej.j {
        this.f27426c = (byte) -1;
        this.f27427d = -1;
        this.f27425b = Collections.EMPTY_LIST;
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
                            if (!z11) {
                                this.f27425b = new ArrayList();
                                z11 = true;
                            }
                            this.f27425b.add((u) dVar.g(u.f27404x, fVar));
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
                    this.f27425b = Collections.unmodifiableList(this.f27425b);
                }
                try {
                    eVarJ.i();
                } catch (IOException unused) {
                } finally {
                    this.f27424a = bVar.c();
                }
                throw th2;
            }
        }
        if (z11) {
            this.f27425b = Collections.unmodifiableList(this.f27425b);
        }
        try {
            eVarJ.i();
        } catch (IOException unused2) {
        } finally {
            this.f27424a = bVar.c();
        }
    }
}
