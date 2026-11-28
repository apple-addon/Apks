package Yi;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends p109ej.h implements p109ej.q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d f27108e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f27109f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p109ej.c f27110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List<e> f27111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte f27112c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f27113d;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends p109ej.b<d> {
        @Override // p109ej.r
        public final Object a(p109ej.d dVar, p109ej.f fVar) throws p109ej.j {
            return new d(dVar, fVar);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends ej.h.b<d, b> implements p109ej.q {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f27114b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public List<e> f27115c = Collections.EMPTY_LIST;

        @Override // p109ej.a.AbstractC0676a
        /* JADX INFO: renamed from: b */
        public final /* bridge */ /* synthetic */ p109ej.a.AbstractC0676a d0(p109ej.d dVar, p109ej.f fVar) throws Throwable {
            h(dVar, fVar);
            return this;
        }

        @Override // ej.p.a
        public final p109ej.p build() {
            d dVarF = f();
            if (dVarF.isInitialized()) {
                return dVarF;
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
            g((d) hVar);
            return this;
        }

        public final d f() {
            d dVar = new d(this);
            if ((this.f27114b & 1) == 1) {
                this.f27115c = Collections.unmodifiableList(this.f27115c);
                this.f27114b &= -2;
            }
            dVar.f27111b = this.f27115c;
            return dVar;
        }

        public final void g(d dVar) {
            if (dVar == d.f27108e) {
                return;
            }
            if (!dVar.f27111b.isEmpty()) {
                if (this.f27115c.isEmpty()) {
                    this.f27115c = dVar.f27111b;
                    this.f27114b &= -2;
                } else {
                    if ((this.f27114b & 1) != 1) {
                        this.f27115c = new ArrayList(this.f27115c);
                        this.f27114b |= 1;
                    }
                    this.f27115c.addAll(dVar.f27111b);
                }
            }
            this.f57381a = this.f57381a.e(dVar.f27110a);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x001b  */
        public final void h(p109ej.d dVar, p109ej.f fVar) throws Throwable {
            d dVar2 = null;
            try {
                try {
                    d.f27109f.getClass();
                    g(new d(dVar, fVar));
                } catch (p109ej.j e10) {
                    d dVar3 = (d) e10.f57396a;
                    try {
                        throw e10;
                    } catch (Throwable th2) {
                        th = th2;
                        dVar2 = dVar3;
                        if (dVar2 != null) {
                            g(dVar2);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (dVar2 != null) {
                    g(dVar2);
                }
                throw th;
            }
        }
    }

    static {
        d dVar = new d();
        f27108e = dVar;
        dVar.f27111b = Collections.EMPTY_LIST;
    }

    public d(b bVar) {
        this.f27112c = (byte) -1;
        this.f27113d = -1;
        this.f27110a = bVar.f57381a;
    }

    @Override // p109ej.p
    public final void a(p109ej.e eVar) throws IOException {
        getSerializedSize();
        for (int i10 = 0; i10 < this.f27111b.size(); i10++) {
            eVar.o(1, this.f27111b.get(i10));
        }
        eVar.r(this.f27110a);
    }

    @Override // p109ej.p
    public final int getSerializedSize() {
        int i10 = this.f27113d;
        if (i10 != -1) {
            return i10;
        }
        int iD = 0;
        for (int i11 = 0; i11 < this.f27111b.size(); i11++) {
            iD += p109ej.e.d(1, this.f27111b.get(i11));
        }
        int size = this.f27110a.size() + iD;
        this.f27113d = size;
        return size;
    }

    @Override // p109ej.q
    public final boolean isInitialized() {
        byte b10 = this.f27112c;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < this.f27111b.size(); i10++) {
            if (!this.f27111b.get(i10).isInitialized()) {
                this.f27112c = (byte) 0;
                return false;
            }
        }
        this.f27112c = (byte) 1;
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

    public d() {
        this.f27112c = (byte) -1;
        this.f27113d = -1;
        this.f27110a = p109ej.c.f57350a;
    }

    public d(p109ej.d dVar, p109ej.f fVar) throws p109ej.j {
        this.f27112c = (byte) -1;
        this.f27113d = -1;
        this.f27111b = Collections.EMPTY_LIST;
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
                                this.f27111b = new ArrayList();
                                z11 = true;
                            }
                            this.f27111b.add((e) dVar.g(e.f27117k, fVar));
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
                    this.f27111b = Collections.unmodifiableList(this.f27111b);
                }
                try {
                    eVarJ.i();
                } catch (IOException unused) {
                } finally {
                    this.f27110a = bVar.c();
                }
                throw th2;
            }
        }
        if (z11) {
            this.f27111b = Collections.unmodifiableList(this.f27111b);
        }
        try {
            eVarJ.i();
        } catch (IOException unused2) {
        } finally {
            this.f27110a = bVar.c();
        }
    }
}
