package Yi;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends p109ej.h implements p109ej.q {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final e f27116j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f27117k = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p109ej.c f27118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f27119b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f27120c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List<g> f27121d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public g f27122e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d f27123f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte f27124g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f27125h;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends p109ej.b<e> {
        @Override // p109ej.r
        public final Object a(p109ej.d dVar, p109ej.f fVar) throws p109ej.j {
            return new e(dVar, fVar);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends ej.h.b<e, b> implements p109ej.q {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f27126b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public c f27127c = c.RETURNS_CONSTANT;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public List<g> f27128d = Collections.EMPTY_LIST;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public g f27129e = g.f27140x;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public d f27130f = d.AT_MOST_ONCE;

        @Override // p109ej.a.AbstractC0676a
        /* JADX INFO: renamed from: b */
        public final /* bridge */ /* synthetic */ p109ej.a.AbstractC0676a d0(p109ej.d dVar, p109ej.f fVar) throws Throwable {
            h(dVar, fVar);
            return this;
        }

        @Override // ej.p.a
        public final p109ej.p build() {
            e eVarF = f();
            if (eVarF.isInitialized()) {
                return eVarF;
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
            g((e) hVar);
            return this;
        }

        public final e f() {
            e eVar = new e(this);
            int i10 = this.f27126b;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            eVar.f27120c = this.f27127c;
            if ((i10 & 2) == 2) {
                this.f27128d = Collections.unmodifiableList(this.f27128d);
                this.f27126b &= -3;
            }
            eVar.f27121d = this.f27128d;
            if ((i10 & 4) == 4) {
                i11 |= 2;
            }
            eVar.f27122e = this.f27129e;
            if ((i10 & 8) == 8) {
                i11 |= 4;
            }
            eVar.f27123f = this.f27130f;
            eVar.f27119b = i11;
            return eVar;
        }

        public final void g(e eVar) {
            g gVar;
            if (eVar == e.f27116j) {
                return;
            }
            if ((eVar.f27119b & 1) == 1) {
                c cVar = eVar.f27120c;
                cVar.getClass();
                this.f27126b |= 1;
                this.f27127c = cVar;
            }
            if (!eVar.f27121d.isEmpty()) {
                if (this.f27128d.isEmpty()) {
                    this.f27128d = eVar.f27121d;
                    this.f27126b &= -3;
                } else {
                    if ((this.f27126b & 2) != 2) {
                        this.f27128d = new ArrayList(this.f27128d);
                        this.f27126b |= 2;
                    }
                    this.f27128d.addAll(eVar.f27121d);
                }
            }
            if ((eVar.f27119b & 2) == 2) {
                g gVar2 = eVar.f27122e;
                if ((this.f27126b & 4) != 4 || (gVar = this.f27129e) == g.f27140x) {
                    this.f27129e = gVar2;
                } else {
                    g.b bVar = new g.b();
                    bVar.g(gVar);
                    bVar.g(gVar2);
                    this.f27129e = bVar.f();
                }
                this.f27126b |= 4;
            }
            if ((eVar.f27119b & 4) == 4) {
                d dVar = eVar.f27123f;
                dVar.getClass();
                this.f27126b |= 8;
                this.f27130f = dVar;
            }
            this.f57381a = this.f57381a.e(eVar.f27118a);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x001b  */
        public final void h(p109ej.d dVar, p109ej.f fVar) throws Throwable {
            e eVar = null;
            try {
                try {
                    e.f27117k.getClass();
                    g(new e(dVar, fVar));
                } catch (p109ej.j e10) {
                    e eVar2 = (e) e10.f57396a;
                    try {
                        throw e10;
                    } catch (Throwable th2) {
                        th = th2;
                        eVar = eVar2;
                        if (eVar != null) {
                            g(eVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (eVar != null) {
                    g(eVar);
                }
                throw th;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public enum c implements ej.i.a {
        RETURNS_CONSTANT(0),
        CALLS(1),
        RETURNS_NOT_NULL(2);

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
        AT_MOST_ONCE(0),
        EXACTLY_ONCE(1),
        AT_LEAST_ONCE(2);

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
        e eVar = new e();
        f27116j = eVar;
        eVar.f27120c = c.RETURNS_CONSTANT;
        eVar.f27121d = Collections.EMPTY_LIST;
        eVar.f27122e = g.f27140x;
        eVar.f27123f = d.AT_MOST_ONCE;
    }

    public e(b bVar) {
        this.f27124g = (byte) -1;
        this.f27125h = -1;
        this.f27118a = bVar.f57381a;
    }

    @Override // p109ej.p
    public final void a(p109ej.e eVar) throws IOException {
        getSerializedSize();
        if ((this.f27119b & 1) == 1) {
            eVar.l(1, this.f27120c.getNumber());
        }
        for (int i10 = 0; i10 < this.f27121d.size(); i10++) {
            eVar.o(2, this.f27121d.get(i10));
        }
        if ((this.f27119b & 2) == 2) {
            eVar.o(3, this.f27122e);
        }
        if ((this.f27119b & 4) == 4) {
            eVar.l(4, this.f27123f.getNumber());
        }
        eVar.r(this.f27118a);
    }

    @Override // p109ej.p
    public final int getSerializedSize() {
        int i10 = this.f27125h;
        if (i10 != -1) {
            return i10;
        }
        int iA = (this.f27119b & 1) == 1 ? p109ej.e.a(1, this.f27120c.getNumber()) : 0;
        for (int i11 = 0; i11 < this.f27121d.size(); i11++) {
            iA += p109ej.e.d(2, this.f27121d.get(i11));
        }
        if ((this.f27119b & 2) == 2) {
            iA += p109ej.e.d(3, this.f27122e);
        }
        if ((this.f27119b & 4) == 4) {
            iA += p109ej.e.a(4, this.f27123f.getNumber());
        }
        int size = this.f27118a.size() + iA;
        this.f27125h = size;
        return size;
    }

    @Override // p109ej.q
    public final boolean isInitialized() {
        byte b10 = this.f27124g;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < this.f27121d.size(); i10++) {
            if (!this.f27121d.get(i10).isInitialized()) {
                this.f27124g = (byte) 0;
                return false;
            }
        }
        if ((this.f27119b & 2) != 2 || this.f27122e.isInitialized()) {
            this.f27124g = (byte) 1;
            return true;
        }
        this.f27124g = (byte) 0;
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

    public e() {
        this.f27124g = (byte) -1;
        this.f27125h = -1;
        this.f27118a = p109ej.c.f57350a;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public e(p109ej.d dVar, p109ej.f fVar) throws p109ej.j {
        this.f27124g = (byte) -1;
        this.f27125h = -1;
        this.f27120c = c.RETURNS_CONSTANT;
        this.f27121d = Collections.EMPTY_LIST;
        this.f27122e = g.f27140x;
        this.f27123f = d.AT_MOST_ONCE;
        ej.c.b bVar = new ej.c.b();
        p109ej.e eVarJ = p109ej.e.j(bVar, 1);
        boolean z10 = false;
        char c10 = 0;
        while (!z10) {
            try {
                try {
                    try {
                        int iN = dVar.n();
                        if (iN != 0) {
                            d dVar2 = null;
                            c cVar = null;
                            g.b bVar2 = null;
                            if (iN == 8) {
                                int iK = dVar.k();
                                if (iK == 0) {
                                    cVar = c.RETURNS_CONSTANT;
                                } else if (iK == 1) {
                                    cVar = c.CALLS;
                                } else if (iK == 2) {
                                    cVar = c.RETURNS_NOT_NULL;
                                }
                                if (cVar == null) {
                                    eVarJ.v(iN);
                                    eVarJ.v(iK);
                                } else {
                                    this.f27119b |= 1;
                                    this.f27120c = cVar;
                                }
                            } else if (iN == 18) {
                                int i10 = (c10 == true ? 1 : 0) & 2;
                                c10 = c10;
                                if (i10 != 2) {
                                    this.f27121d = new ArrayList();
                                    c10 = 2;
                                }
                                this.f27121d.add((g) dVar.g(g.f27141y, fVar));
                            } else if (iN == 26) {
                                if ((this.f27119b & 2) == 2) {
                                    g gVar = this.f27122e;
                                    gVar.getClass();
                                    bVar2 = new g.b();
                                    bVar2.g(gVar);
                                }
                                g gVar2 = (g) dVar.g(g.f27141y, fVar);
                                this.f27122e = gVar2;
                                if (bVar2 != null) {
                                    bVar2.g(gVar2);
                                    this.f27122e = bVar2.f();
                                }
                                this.f27119b |= 2;
                            } else if (iN != 32) {
                                if (!dVar.q(iN, eVarJ)) {
                                }
                            } else {
                                int iK2 = dVar.k();
                                if (iK2 == 0) {
                                    dVar2 = d.AT_MOST_ONCE;
                                } else if (iK2 == 1) {
                                    dVar2 = d.EXACTLY_ONCE;
                                } else if (iK2 == 2) {
                                    dVar2 = d.AT_LEAST_ONCE;
                                }
                                if (dVar2 == null) {
                                    eVarJ.v(iN);
                                    eVarJ.v(iK2);
                                } else {
                                    this.f27119b |= 4;
                                    this.f27123f = dVar2;
                                }
                            }
                        }
                        z10 = true;
                    } catch (IOException e10) {
                        p109ej.j jVar = new p109ej.j(e10.getMessage());
                        jVar.f57396a = this;
                        throw jVar;
                    }
                } catch (p109ej.j e11) {
                    e11.f57396a = this;
                    throw e11;
                }
            } catch (Throwable th2) {
                if (((c10 == true ? 1 : 0) & 2) == 2) {
                    this.f27121d = Collections.unmodifiableList(this.f27121d);
                }
                try {
                    eVarJ.i();
                } catch (IOException unused) {
                } finally {
                    this.f27118a = bVar.c();
                }
                throw th2;
            }
        }
        if (((c10 == true ? 1 : 0) & 2) == 2) {
            this.f27121d = Collections.unmodifiableList(this.f27121d);
        }
        try {
            eVarJ.i();
        } catch (IOException unused2) {
        } finally {
            this.f27118a = bVar.c();
        }
    }
}
