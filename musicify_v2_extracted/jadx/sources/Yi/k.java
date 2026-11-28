package Yi;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends ej.h.d<k> {
    public static final k l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final a f27194x = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p109ej.c f27195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f27196c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List<h> f27197d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List<m> f27198e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List<q> f27199f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public s f27200g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public v f27201h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public byte f27202j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f27203k;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends p109ej.b<k> {
        @Override // p109ej.r
        public final Object a(p109ej.d dVar, p109ej.f fVar) throws p109ej.j {
            return new k(dVar, fVar);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends ej.h.c<k, b> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f27204d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public List<h> f27205e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public List<m> f27206f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public List<q> f27207g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public s f27208h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public v f27209j;

        public b() {
            List list = Collections.EMPTY_LIST;
            this.f27205e = list;
            this.f27206f = list;
            this.f27207g = list;
            this.f27208h = s.f27375g;
            this.f27209j = v.f27422e;
        }

        @Override // p109ej.a.AbstractC0676a
        /* JADX INFO: renamed from: b */
        public final /* bridge */ /* synthetic */ p109ej.a.AbstractC0676a d0(p109ej.d dVar, p109ej.f fVar) throws Throwable {
            i(dVar, fVar);
            return this;
        }

        @Override // ej.p.a
        public final p109ej.p build() {
            k kVarG = g();
            if (kVarG.isInitialized()) {
                return kVarG;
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
            h((k) hVar);
            return this;
        }

        public final k g() {
            k kVar = new k(this);
            int i10 = this.f27204d;
            if ((i10 & 1) == 1) {
                this.f27205e = Collections.unmodifiableList(this.f27205e);
                this.f27204d &= -2;
            }
            kVar.f27197d = this.f27205e;
            if ((this.f27204d & 2) == 2) {
                this.f27206f = Collections.unmodifiableList(this.f27206f);
                this.f27204d &= -3;
            }
            kVar.f27198e = this.f27206f;
            if ((this.f27204d & 4) == 4) {
                this.f27207g = Collections.unmodifiableList(this.f27207g);
                this.f27204d &= -5;
            }
            kVar.f27199f = this.f27207g;
            int i11 = (i10 & 8) != 8 ? 0 : 1;
            kVar.f27200g = this.f27208h;
            if ((i10 & 16) == 16) {
                i11 |= 2;
            }
            kVar.f27201h = this.f27209j;
            kVar.f27196c = i11;
            return kVar;
        }

        public final void h(k kVar) {
            v vVar;
            s sVar;
            if (kVar == k.l) {
                return;
            }
            if (!kVar.f27197d.isEmpty()) {
                if (this.f27205e.isEmpty()) {
                    this.f27205e = kVar.f27197d;
                    this.f27204d &= -2;
                } else {
                    if ((this.f27204d & 1) != 1) {
                        this.f27205e = new ArrayList(this.f27205e);
                        this.f27204d |= 1;
                    }
                    this.f27205e.addAll(kVar.f27197d);
                }
            }
            if (!kVar.f27198e.isEmpty()) {
                if (this.f27206f.isEmpty()) {
                    this.f27206f = kVar.f27198e;
                    this.f27204d &= -3;
                } else {
                    if ((this.f27204d & 2) != 2) {
                        this.f27206f = new ArrayList(this.f27206f);
                        this.f27204d |= 2;
                    }
                    this.f27206f.addAll(kVar.f27198e);
                }
            }
            if (!kVar.f27199f.isEmpty()) {
                if (this.f27207g.isEmpty()) {
                    this.f27207g = kVar.f27199f;
                    this.f27204d &= -5;
                } else {
                    if ((this.f27204d & 4) != 4) {
                        this.f27207g = new ArrayList(this.f27207g);
                        this.f27204d |= 4;
                    }
                    this.f27207g.addAll(kVar.f27199f);
                }
            }
            if ((kVar.f27196c & 1) == 1) {
                s sVar2 = kVar.f27200g;
                if ((this.f27204d & 8) != 8 || (sVar = this.f27208h) == s.f27375g) {
                    this.f27208h = sVar2;
                } else {
                    s.b bVarD = s.d(sVar);
                    bVarD.g(sVar2);
                    this.f27208h = bVarD.f();
                }
                this.f27204d |= 8;
            }
            if ((kVar.f27196c & 2) == 2) {
                v vVar2 = kVar.f27201h;
                if ((this.f27204d & 16) != 16 || (vVar = this.f27209j) == v.f27422e) {
                    this.f27209j = vVar2;
                } else {
                    v.b bVar = new v.b();
                    bVar.g(vVar);
                    bVar.g(vVar2);
                    this.f27209j = bVar.f();
                }
                this.f27204d |= 16;
            }
            f(kVar);
            this.f57381a = this.f57381a.e(kVar.f27195b);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x001b  */
        public final void i(p109ej.d dVar, p109ej.f fVar) throws Throwable {
            k kVar = null;
            try {
                try {
                    k.f27194x.getClass();
                    h(new k(dVar, fVar));
                } catch (p109ej.j e10) {
                    k kVar2 = (k) e10.f57396a;
                    try {
                        throw e10;
                    } catch (Throwable th2) {
                        th = th2;
                        kVar = kVar2;
                        if (kVar != null) {
                            h(kVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (kVar != null) {
                    h(kVar);
                }
                throw th;
            }
        }
    }

    static {
        k kVar = new k(0);
        l = kVar;
        List list = Collections.EMPTY_LIST;
        kVar.f27197d = list;
        kVar.f27198e = list;
        kVar.f27199f = list;
        kVar.f27200g = s.f27375g;
        kVar.f27201h = v.f27422e;
    }

    public k() {
        throw null;
    }

    public k(b bVar) {
        super(bVar);
        this.f27202j = (byte) -1;
        this.f27203k = -1;
        this.f27195b = bVar.f57381a;
    }

    @Override // p109ej.p
    public final void a(p109ej.e eVar) throws IOException {
        getSerializedSize();
        ej.h.d.a aVar = new ej.h.d.a(this);
        for (int i10 = 0; i10 < this.f27197d.size(); i10++) {
            eVar.o(3, this.f27197d.get(i10));
        }
        for (int i11 = 0; i11 < this.f27198e.size(); i11++) {
            eVar.o(4, this.f27198e.get(i11));
        }
        for (int i12 = 0; i12 < this.f27199f.size(); i12++) {
            eVar.o(5, this.f27199f.get(i12));
        }
        if ((this.f27196c & 1) == 1) {
            eVar.o(30, this.f27200g);
        }
        if ((this.f27196c & 2) == 2) {
            eVar.o(32, this.f27201h);
        }
        aVar.a(200, eVar);
        eVar.r(this.f27195b);
    }

    @Override // p109ej.q
    public final p109ej.p getDefaultInstanceForType() {
        return l;
    }

    @Override // p109ej.p
    public final int getSerializedSize() {
        int i10 = this.f27203k;
        if (i10 != -1) {
            return i10;
        }
        int iD = 0;
        for (int i11 = 0; i11 < this.f27197d.size(); i11++) {
            iD += p109ej.e.d(3, this.f27197d.get(i11));
        }
        for (int i12 = 0; i12 < this.f27198e.size(); i12++) {
            iD += p109ej.e.d(4, this.f27198e.get(i12));
        }
        for (int i13 = 0; i13 < this.f27199f.size(); i13++) {
            iD += p109ej.e.d(5, this.f27199f.get(i13));
        }
        if ((this.f27196c & 1) == 1) {
            iD += p109ej.e.d(30, this.f27200g);
        }
        if ((this.f27196c & 2) == 2) {
            iD += p109ej.e.d(32, this.f27201h);
        }
        int size = this.f27195b.size() + e() + iD;
        this.f27203k = size;
        return size;
    }

    @Override // p109ej.q
    public final boolean isInitialized() {
        byte b10 = this.f27202j;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < this.f27197d.size(); i10++) {
            if (!this.f27197d.get(i10).isInitialized()) {
                this.f27202j = (byte) 0;
                return false;
            }
        }
        for (int i11 = 0; i11 < this.f27198e.size(); i11++) {
            if (!this.f27198e.get(i11).isInitialized()) {
                this.f27202j = (byte) 0;
                return false;
            }
        }
        for (int i12 = 0; i12 < this.f27199f.size(); i12++) {
            if (!this.f27199f.get(i12).isInitialized()) {
                this.f27202j = (byte) 0;
                return false;
            }
        }
        if ((this.f27196c & 1) == 1 && !this.f27200g.isInitialized()) {
            this.f27202j = (byte) 0;
            return false;
        }
        if (d()) {
            this.f27202j = (byte) 1;
            return true;
        }
        this.f27202j = (byte) 0;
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

    public k(int i10) {
        this.f27202j = (byte) -1;
        this.f27203k = -1;
        this.f27195b = p109ej.c.f57350a;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public k(p109ej.d dVar, p109ej.f fVar) throws p109ej.j {
        this.f27202j = (byte) -1;
        this.f27203k = -1;
        List list = Collections.EMPTY_LIST;
        this.f27197d = list;
        this.f27198e = list;
        this.f27199f = list;
        this.f27200g = s.f27375g;
        this.f27201h = v.f27422e;
        ej.c.b bVar = new ej.c.b();
        p109ej.e eVarJ = p109ej.e.j(bVar, 1);
        boolean z10 = false;
        int i10 = 0;
        while (!z10) {
            try {
                try {
                    int iN = dVar.n();
                    if (iN != 0) {
                        if (iN == 26) {
                            int i11 = (i10 == true ? 1 : 0) & 1;
                            i10 = i10;
                            if (i11 != 1) {
                                this.f27197d = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | 1;
                            }
                            this.f27197d.add((h) dVar.g(h.f27161X, fVar));
                        } else if (iN == 34) {
                            int i12 = (i10 == true ? 1 : 0) & 2;
                            i10 = i10;
                            if (i12 != 2) {
                                this.f27198e = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | 2;
                            }
                            this.f27198e.add((m) dVar.g(m.f27225X, fVar));
                        } else if (iN != 42) {
                            v.b bVar2 = null;
                            s.b bVarD = null;
                            if (iN == 242) {
                                if ((this.f27196c & 1) == 1) {
                                    s sVar = this.f27200g;
                                    sVar.getClass();
                                    bVarD = s.d(sVar);
                                }
                                s sVar2 = (s) dVar.g(s.f27376h, fVar);
                                this.f27200g = sVar2;
                                if (bVarD != null) {
                                    bVarD.g(sVar2);
                                    this.f27200g = bVarD.f();
                                }
                                this.f27196c |= 1;
                            } else if (iN != 258) {
                                if (!i(dVar, eVarJ, fVar, iN)) {
                                }
                            } else {
                                if ((this.f27196c & 2) == 2) {
                                    v vVar = this.f27201h;
                                    vVar.getClass();
                                    bVar2 = new v.b();
                                    bVar2.g(vVar);
                                }
                                v vVar2 = (v) dVar.g(v.f27423f, fVar);
                                this.f27201h = vVar2;
                                if (bVar2 != null) {
                                    bVar2.g(vVar2);
                                    this.f27201h = bVar2.f();
                                }
                                this.f27196c |= 2;
                            }
                        } else {
                            int i13 = (i10 == true ? 1 : 0) & 4;
                            i10 = i10;
                            if (i13 != 4) {
                                this.f27199f = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | 4;
                            }
                            this.f27199f.add((q) dVar.g(q.f27334M, fVar));
                        }
                    }
                    z10 = true;
                } catch (Throwable th2) {
                    if (((i10 == true ? 1 : 0) & 1) == 1) {
                        this.f27197d = Collections.unmodifiableList(this.f27197d);
                    }
                    if (((i10 == true ? 1 : 0) & 2) == 2) {
                        this.f27198e = Collections.unmodifiableList(this.f27198e);
                    }
                    if (((i10 == true ? 1 : 0) & 4) == 4) {
                        this.f27199f = Collections.unmodifiableList(this.f27199f);
                    }
                    try {
                        eVarJ.i();
                    } catch (IOException unused) {
                    } finally {
                        this.f27195b = bVar.c();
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
        if (((i10 == true ? 1 : 0) & 1) == 1) {
            this.f27197d = Collections.unmodifiableList(this.f27197d);
        }
        if (((i10 == true ? 1 : 0) & 2) == 2) {
            this.f27198e = Collections.unmodifiableList(this.f27198e);
        }
        if (((i10 == true ? 1 : 0) & 4) == 4) {
            this.f27199f = Collections.unmodifiableList(this.f27199f);
        }
        try {
            eVarJ.i();
        } catch (IOException unused2) {
        } finally {
            this.f27195b = bVar.c();
        }
        h();
    }
}
