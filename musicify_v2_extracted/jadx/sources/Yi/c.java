package Yi;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends ej.h.d<c> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final c f27095j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f27096k = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p109ej.c f27097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f27098c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f27099d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List<t> f27100e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List<Integer> f27101f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte f27102g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f27103h;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends p109ej.b<c> {
        @Override // p109ej.r
        public final Object a(p109ej.d dVar, p109ej.f fVar) throws p109ej.j {
            return new c(dVar, fVar);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends ej.h.c<c, b> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f27104d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f27105e = 6;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public List<t> f27106f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public List<Integer> f27107g;

        public b() {
            List list = Collections.EMPTY_LIST;
            this.f27106f = list;
            this.f27107g = list;
        }

        @Override // p109ej.a.AbstractC0676a
        /* JADX INFO: renamed from: b */
        public final /* bridge */ /* synthetic */ p109ej.a.AbstractC0676a d0(p109ej.d dVar, p109ej.f fVar) throws Throwable {
            i(dVar, fVar);
            return this;
        }

        @Override // ej.p.a
        public final p109ej.p build() {
            c cVarG = g();
            if (cVarG.isInitialized()) {
                return cVarG;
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
            h((c) hVar);
            return this;
        }

        public final c g() {
            c cVar = new c(this);
            int i10 = this.f27104d;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            cVar.f27099d = this.f27105e;
            if ((i10 & 2) == 2) {
                this.f27106f = Collections.unmodifiableList(this.f27106f);
                this.f27104d &= -3;
            }
            cVar.f27100e = this.f27106f;
            if ((this.f27104d & 4) == 4) {
                this.f27107g = Collections.unmodifiableList(this.f27107g);
                this.f27104d &= -5;
            }
            cVar.f27101f = this.f27107g;
            cVar.f27098c = i11;
            return cVar;
        }

        public final void h(c cVar) {
            if (cVar == c.f27095j) {
                return;
            }
            if ((cVar.f27098c & 1) == 1) {
                int i10 = cVar.f27099d;
                this.f27104d = 1 | this.f27104d;
                this.f27105e = i10;
            }
            if (!cVar.f27100e.isEmpty()) {
                if (this.f27106f.isEmpty()) {
                    this.f27106f = cVar.f27100e;
                    this.f27104d &= -3;
                } else {
                    if ((this.f27104d & 2) != 2) {
                        this.f27106f = new ArrayList(this.f27106f);
                        this.f27104d |= 2;
                    }
                    this.f27106f.addAll(cVar.f27100e);
                }
            }
            if (!cVar.f27101f.isEmpty()) {
                if (this.f27107g.isEmpty()) {
                    this.f27107g = cVar.f27101f;
                    this.f27104d &= -5;
                } else {
                    if ((this.f27104d & 4) != 4) {
                        this.f27107g = new ArrayList(this.f27107g);
                        this.f27104d |= 4;
                    }
                    this.f27107g.addAll(cVar.f27101f);
                }
            }
            f(cVar);
            this.f57381a = this.f57381a.e(cVar.f27097b);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x001b  */
        public final void i(p109ej.d dVar, p109ej.f fVar) throws Throwable {
            c cVar = null;
            try {
                try {
                    c.f27096k.getClass();
                    h(new c(dVar, fVar));
                } catch (p109ej.j e10) {
                    c cVar2 = (c) e10.f57396a;
                    try {
                        throw e10;
                    } catch (Throwable th2) {
                        th = th2;
                        cVar = cVar2;
                        if (cVar != null) {
                            h(cVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (cVar != null) {
                    h(cVar);
                }
                throw th;
            }
        }
    }

    static {
        c cVar = new c(0);
        f27095j = cVar;
        cVar.f27099d = 6;
        List list = Collections.EMPTY_LIST;
        cVar.f27100e = list;
        cVar.f27101f = list;
    }

    public c() {
        throw null;
    }

    public c(b bVar) {
        super(bVar);
        this.f27102g = (byte) -1;
        this.f27103h = -1;
        this.f27097b = bVar.f57381a;
    }

    @Override // p109ej.p
    public final void a(p109ej.e eVar) throws IOException {
        getSerializedSize();
        ej.h.d.a aVar = new ej.h.d.a(this);
        if ((this.f27098c & 1) == 1) {
            eVar.m(1, this.f27099d);
        }
        for (int i10 = 0; i10 < this.f27100e.size(); i10++) {
            eVar.o(2, this.f27100e.get(i10));
        }
        for (int i11 = 0; i11 < this.f27101f.size(); i11++) {
            eVar.m(31, this.f27101f.get(i11).intValue());
        }
        aVar.a(19000, eVar);
        eVar.r(this.f27097b);
    }

    @Override // p109ej.q
    public final p109ej.p getDefaultInstanceForType() {
        return f27095j;
    }

    @Override // p109ej.p
    public final int getSerializedSize() {
        int i10 = this.f27103h;
        if (i10 != -1) {
            return i10;
        }
        int iB = (this.f27098c & 1) == 1 ? p109ej.e.b(1, this.f27099d) : 0;
        for (int i11 = 0; i11 < this.f27100e.size(); i11++) {
            iB += p109ej.e.d(2, this.f27100e.get(i11));
        }
        int iC = 0;
        for (int i12 = 0; i12 < this.f27101f.size(); i12++) {
            iC += p109ej.e.c(this.f27101f.get(i12).intValue());
        }
        int size = this.f27097b.size() + e() + (this.f27101f.size() * 2) + iB + iC;
        this.f27103h = size;
        return size;
    }

    @Override // p109ej.q
    public final boolean isInitialized() {
        byte b10 = this.f27102g;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < this.f27100e.size(); i10++) {
            if (!this.f27100e.get(i10).isInitialized()) {
                this.f27102g = (byte) 0;
                return false;
            }
        }
        if (d()) {
            this.f27102g = (byte) 1;
            return true;
        }
        this.f27102g = (byte) 0;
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

    public c(int i10) {
        this.f27102g = (byte) -1;
        this.f27103h = -1;
        this.f27097b = p109ej.c.f57350a;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public c(p109ej.d dVar, p109ej.f fVar) throws p109ej.j {
        this.f27102g = (byte) -1;
        this.f27103h = -1;
        this.f27099d = 6;
        List list = Collections.EMPTY_LIST;
        this.f27100e = list;
        this.f27101f = list;
        ej.c.b bVar = new ej.c.b();
        p109ej.e eVarJ = p109ej.e.j(bVar, 1);
        boolean z10 = false;
        int i10 = 0;
        while (!z10) {
            try {
                try {
                    int iN = dVar.n();
                    if (iN != 0) {
                        if (iN == 8) {
                            this.f27098c |= 1;
                            this.f27099d = dVar.k();
                        } else if (iN == 18) {
                            if ((i10 & 2) != 2) {
                                this.f27100e = new ArrayList();
                                i10 |= 2;
                            }
                            this.f27100e.add((t) dVar.g(t.f27387y, fVar));
                        } else if (iN == 248) {
                            if ((i10 & 4) != 4) {
                                this.f27101f = new ArrayList();
                                i10 |= 4;
                            }
                            this.f27101f.add(Integer.valueOf(dVar.k()));
                        } else if (iN != 250) {
                            if (!i(dVar, eVarJ, fVar, iN)) {
                            }
                        } else {
                            int iD = dVar.d(dVar.k());
                            if ((i10 & 4) != 4 && dVar.b() > 0) {
                                this.f27101f = new ArrayList();
                                i10 |= 4;
                            }
                            while (dVar.b() > 0) {
                                this.f27101f.add(Integer.valueOf(dVar.k()));
                            }
                            dVar.c(iD);
                        }
                    }
                    z10 = true;
                } catch (Throwable th2) {
                    if ((i10 & 2) == 2) {
                        this.f27100e = Collections.unmodifiableList(this.f27100e);
                    }
                    if ((i10 & 4) == 4) {
                        this.f27101f = Collections.unmodifiableList(this.f27101f);
                    }
                    try {
                        eVarJ.i();
                    } catch (IOException unused) {
                    } finally {
                        this.f27097b = bVar.c();
                    }
                    h();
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
        if ((i10 & 2) == 2) {
            this.f27100e = Collections.unmodifiableList(this.f27100e);
        }
        if ((i10 & 4) == 4) {
            this.f27101f = Collections.unmodifiableList(this.f27101f);
        }
        try {
            eVarJ.i();
        } catch (IOException unused2) {
        } finally {
            this.f27097b = bVar.c();
        }
        h();
    }
}
