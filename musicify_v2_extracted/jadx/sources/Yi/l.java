package Yi;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l extends ej.h.d<l> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final l f27210k;
    public static final a l = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p109ej.c f27211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f27212c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public o f27213d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public n f27214e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public k f27215f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public List<Yi.b> f27216g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte f27217h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f27218j;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends p109ej.b<l> {
        @Override // p109ej.r
        public final Object a(p109ej.d dVar, p109ej.f fVar) throws p109ej.j {
            return new l(dVar, fVar);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends ej.h.c<l, b> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f27219d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public o f27220e = o.f27279e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public n f27221f = n.f27258e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public k f27222g = k.l;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public List<Yi.b> f27223h = Collections.EMPTY_LIST;

        @Override // p109ej.a.AbstractC0676a
        /* JADX INFO: renamed from: b */
        public final /* bridge */ /* synthetic */ p109ej.a.AbstractC0676a d0(p109ej.d dVar, p109ej.f fVar) throws Throwable {
            i(dVar, fVar);
            return this;
        }

        @Override // ej.p.a
        public final p109ej.p build() {
            l lVarG = g();
            if (lVarG.isInitialized()) {
                return lVarG;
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
            h((l) hVar);
            return this;
        }

        public final l g() {
            l lVar = new l(this);
            int i10 = this.f27219d;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            lVar.f27213d = this.f27220e;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            lVar.f27214e = this.f27221f;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            lVar.f27215f = this.f27222g;
            if ((i10 & 8) == 8) {
                this.f27223h = Collections.unmodifiableList(this.f27223h);
                this.f27219d &= -9;
            }
            lVar.f27216g = this.f27223h;
            lVar.f27212c = i11;
            return lVar;
        }

        public final void h(l lVar) {
            k kVar;
            n nVar;
            o oVar;
            if (lVar == l.f27210k) {
                return;
            }
            if ((lVar.f27212c & 1) == 1) {
                o oVar2 = lVar.f27213d;
                if ((this.f27219d & 1) != 1 || (oVar = this.f27220e) == o.f27279e) {
                    this.f27220e = oVar2;
                } else {
                    o.b bVar = new o.b();
                    bVar.g(oVar);
                    bVar.g(oVar2);
                    this.f27220e = bVar.f();
                }
                this.f27219d |= 1;
            }
            if ((lVar.f27212c & 2) == 2) {
                n nVar2 = lVar.f27214e;
                if ((this.f27219d & 2) != 2 || (nVar = this.f27221f) == n.f27258e) {
                    this.f27221f = nVar2;
                } else {
                    n.b bVar2 = new n.b();
                    bVar2.g(nVar);
                    bVar2.g(nVar2);
                    this.f27221f = bVar2.f();
                }
                this.f27219d |= 2;
            }
            if ((lVar.f27212c & 4) == 4) {
                k kVar2 = lVar.f27215f;
                if ((this.f27219d & 4) != 4 || (kVar = this.f27222g) == k.l) {
                    this.f27222g = kVar2;
                } else {
                    k.b bVar3 = new k.b();
                    bVar3.h(kVar);
                    bVar3.h(kVar2);
                    this.f27222g = bVar3.g();
                }
                this.f27219d |= 4;
            }
            if (!lVar.f27216g.isEmpty()) {
                if (this.f27223h.isEmpty()) {
                    this.f27223h = lVar.f27216g;
                    this.f27219d &= -9;
                } else {
                    if ((this.f27219d & 8) != 8) {
                        this.f27223h = new ArrayList(this.f27223h);
                        this.f27219d |= 8;
                    }
                    this.f27223h.addAll(lVar.f27216g);
                }
            }
            f(lVar);
            this.f57381a = this.f57381a.e(lVar.f27211b);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x001b  */
        public final void i(p109ej.d dVar, p109ej.f fVar) throws Throwable {
            l lVar = null;
            try {
                try {
                    l.l.getClass();
                    h(new l(dVar, fVar));
                } catch (p109ej.j e10) {
                    l lVar2 = (l) e10.f57396a;
                    try {
                        throw e10;
                    } catch (Throwable th2) {
                        th = th2;
                        lVar = lVar2;
                        if (lVar != null) {
                            h(lVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (lVar != null) {
                    h(lVar);
                }
                throw th;
            }
        }
    }

    static {
        l lVar = new l(0);
        f27210k = lVar;
        lVar.f27213d = o.f27279e;
        lVar.f27214e = n.f27258e;
        lVar.f27215f = k.l;
        lVar.f27216g = Collections.EMPTY_LIST;
    }

    public l() {
        throw null;
    }

    public l(b bVar) {
        super(bVar);
        this.f27217h = (byte) -1;
        this.f27218j = -1;
        this.f27211b = bVar.f57381a;
    }

    @Override // p109ej.p
    public final void a(p109ej.e eVar) throws IOException {
        getSerializedSize();
        ej.h.d.a aVar = new ej.h.d.a(this);
        if ((this.f27212c & 1) == 1) {
            eVar.o(1, this.f27213d);
        }
        if ((this.f27212c & 2) == 2) {
            eVar.o(2, this.f27214e);
        }
        if ((this.f27212c & 4) == 4) {
            eVar.o(3, this.f27215f);
        }
        for (int i10 = 0; i10 < this.f27216g.size(); i10++) {
            eVar.o(4, this.f27216g.get(i10));
        }
        aVar.a(200, eVar);
        eVar.r(this.f27211b);
    }

    @Override // p109ej.q
    public final p109ej.p getDefaultInstanceForType() {
        return f27210k;
    }

    @Override // p109ej.p
    public final int getSerializedSize() {
        int i10 = this.f27218j;
        if (i10 != -1) {
            return i10;
        }
        int iD = (this.f27212c & 1) == 1 ? p109ej.e.d(1, this.f27213d) : 0;
        if ((this.f27212c & 2) == 2) {
            iD += p109ej.e.d(2, this.f27214e);
        }
        if ((this.f27212c & 4) == 4) {
            iD += p109ej.e.d(3, this.f27215f);
        }
        for (int i11 = 0; i11 < this.f27216g.size(); i11++) {
            iD += p109ej.e.d(4, this.f27216g.get(i11));
        }
        int size = this.f27211b.size() + e() + iD;
        this.f27218j = size;
        return size;
    }

    @Override // p109ej.q
    public final boolean isInitialized() {
        byte b10 = this.f27217h;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if ((this.f27212c & 2) == 2 && !this.f27214e.isInitialized()) {
            this.f27217h = (byte) 0;
            return false;
        }
        if ((this.f27212c & 4) == 4 && !this.f27215f.isInitialized()) {
            this.f27217h = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < this.f27216g.size(); i10++) {
            if (!this.f27216g.get(i10).isInitialized()) {
                this.f27217h = (byte) 0;
                return false;
            }
        }
        if (d()) {
            this.f27217h = (byte) 1;
            return true;
        }
        this.f27217h = (byte) 0;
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

    public l(int i10) {
        this.f27217h = (byte) -1;
        this.f27218j = -1;
        this.f27211b = p109ej.c.f57350a;
    }

    public l(p109ej.d dVar, p109ej.f fVar) throws p109ej.j {
        this.f27217h = (byte) -1;
        this.f27218j = -1;
        this.f27213d = o.f27279e;
        this.f27214e = n.f27258e;
        this.f27215f = k.l;
        this.f27216g = Collections.EMPTY_LIST;
        ej.c.b bVar = new ej.c.b();
        p109ej.e eVarJ = p109ej.e.j(bVar, 1);
        boolean z10 = false;
        char c10 = 0;
        while (!z10) {
            try {
                try {
                    int iN = dVar.n();
                    if (iN != 0) {
                        k.b bVar2 = null;
                        o.b bVar3 = null;
                        n.b bVar4 = null;
                        if (iN == 10) {
                            if ((this.f27212c & 1) == 1) {
                                o oVar = this.f27213d;
                                oVar.getClass();
                                bVar3 = new o.b();
                                bVar3.g(oVar);
                            }
                            o oVar2 = (o) dVar.g(o.f27280f, fVar);
                            this.f27213d = oVar2;
                            if (bVar3 != null) {
                                bVar3.g(oVar2);
                                this.f27213d = bVar3.f();
                            }
                            this.f27212c |= 1;
                        } else if (iN == 18) {
                            if ((this.f27212c & 2) == 2) {
                                n nVar = this.f27214e;
                                nVar.getClass();
                                bVar4 = new n.b();
                                bVar4.g(nVar);
                            }
                            n nVar2 = (n) dVar.g(n.f27259f, fVar);
                            this.f27214e = nVar2;
                            if (bVar4 != null) {
                                bVar4.g(nVar2);
                                this.f27214e = bVar4.f();
                            }
                            this.f27212c |= 2;
                        } else if (iN == 26) {
                            if ((this.f27212c & 4) == 4) {
                                k kVar = this.f27215f;
                                kVar.getClass();
                                bVar2 = new k.b();
                                bVar2.h(kVar);
                            }
                            k kVar2 = (k) dVar.g(k.f27194x, fVar);
                            this.f27215f = kVar2;
                            if (bVar2 != null) {
                                bVar2.h(kVar2);
                                this.f27215f = bVar2.g();
                            }
                            this.f27212c |= 4;
                        } else if (iN != 34) {
                            if (!i(dVar, eVarJ, fVar, iN)) {
                            }
                        } else {
                            int i10 = (c10 == true ? 1 : 0) & '\b';
                            c10 = c10;
                            if (i10 != 8) {
                                this.f27216g = new ArrayList();
                                c10 = '\b';
                            }
                            this.f27216g.add((Yi.b) dVar.g(Yi.b.f27037m0, fVar));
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
                if (((c10 == true ? 1 : 0) & '\b') == 8) {
                    this.f27216g = Collections.unmodifiableList(this.f27216g);
                }
                try {
                    eVarJ.i();
                } catch (IOException unused) {
                } finally {
                    this.f27211b = bVar.c();
                }
                h();
                throw th2;
            }
        }
        if (((c10 == true ? 1 : 0) & '\b') == 8) {
            this.f27216g = Collections.unmodifiableList(this.f27216g);
        }
        try {
            eVarJ.i();
        } catch (IOException unused2) {
        } finally {
            this.f27211b = bVar.c();
        }
        h();
    }
}
