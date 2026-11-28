package Yi;

import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m extends ej.h.d<m> {

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final m f27224W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public static final a f27225X = new a();

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f27226H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public t f27227L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f27228M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f27229Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public List<Integer> f27230T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public byte f27231U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public int f27232V;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p109ej.c f27233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f27234c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f27235d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f27236e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f27237f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p f27238g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f27239h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public List<r> f27240j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p f27241k;
    public int l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public List<p> f27242x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public List<Integer> f27243y;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends p109ej.b<m> {
        @Override // p109ej.r
        public final Object a(p109ej.d dVar, p109ej.f fVar) throws p109ej.j {
            return new m(dVar, fVar);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends ej.h.c<m, b> {

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public List<Integer> f27244H;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public t f27245L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public int f27246M;

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        public int f27247Q;

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        public List<Integer> f27248T;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f27249d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f27250e = 518;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f27251f = 2054;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f27252g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public p f27253h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f27254j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public List<r> f27255k;
        public p l;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f27256x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public List<p> f27257y;

        public b() {
            p pVar = p.f27287V;
            this.f27253h = pVar;
            List list = Collections.EMPTY_LIST;
            this.f27255k = list;
            this.l = pVar;
            this.f27257y = list;
            this.f27244H = list;
            this.f27245L = t.f27386x;
            this.f27248T = list;
        }

        @Override // p109ej.a.AbstractC0676a
        /* JADX INFO: renamed from: b */
        public final /* bridge */ /* synthetic */ p109ej.a.AbstractC0676a d0(p109ej.d dVar, p109ej.f fVar) throws Throwable {
            i(dVar, fVar);
            return this;
        }

        @Override // ej.p.a
        public final p109ej.p build() {
            m mVarG = g();
            if (mVarG.isInitialized()) {
                return mVarG;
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
            h((m) hVar);
            return this;
        }

        public final m g() {
            m mVar = new m(this);
            int i10 = this.f27249d;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            mVar.f27235d = this.f27250e;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            mVar.f27236e = this.f27251f;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            mVar.f27237f = this.f27252g;
            if ((i10 & 8) == 8) {
                i11 |= 8;
            }
            mVar.f27238g = this.f27253h;
            if ((i10 & 16) == 16) {
                i11 |= 16;
            }
            mVar.f27239h = this.f27254j;
            if ((i10 & 32) == 32) {
                this.f27255k = Collections.unmodifiableList(this.f27255k);
                this.f27249d &= -33;
            }
            mVar.f27240j = this.f27255k;
            if ((i10 & 64) == 64) {
                i11 |= 32;
            }
            mVar.f27241k = this.l;
            if ((i10 & 128) == 128) {
                i11 |= 64;
            }
            mVar.l = this.f27256x;
            if ((this.f27249d & 256) == 256) {
                this.f27257y = Collections.unmodifiableList(this.f27257y);
                this.f27249d &= -257;
            }
            mVar.f27242x = this.f27257y;
            if ((this.f27249d & 512) == 512) {
                this.f27244H = Collections.unmodifiableList(this.f27244H);
                this.f27249d &= -513;
            }
            mVar.f27243y = this.f27244H;
            if ((i10 & 1024) == 1024) {
                i11 |= 128;
            }
            mVar.f27227L = this.f27245L;
            if ((i10 & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) == 2048) {
                i11 |= 256;
            }
            mVar.f27228M = this.f27246M;
            if ((i10 & 4096) == 4096) {
                i11 |= 512;
            }
            mVar.f27229Q = this.f27247Q;
            if ((this.f27249d & C.ROLE_FLAG_EASY_TO_READ) == 8192) {
                this.f27248T = Collections.unmodifiableList(this.f27248T);
                this.f27249d &= -8193;
            }
            mVar.f27230T = this.f27248T;
            mVar.f27234c = i11;
            return mVar;
        }

        public final void h(m mVar) {
            t tVar;
            p pVar;
            p pVar2;
            if (mVar == m.f27224W) {
                return;
            }
            int i10 = mVar.f27234c;
            if ((i10 & 1) == 1) {
                int i11 = mVar.f27235d;
                this.f27249d = 1 | this.f27249d;
                this.f27250e = i11;
            }
            if ((i10 & 2) == 2) {
                int i12 = mVar.f27236e;
                this.f27249d = 2 | this.f27249d;
                this.f27251f = i12;
            }
            if ((i10 & 4) == 4) {
                int i13 = mVar.f27237f;
                this.f27249d = 4 | this.f27249d;
                this.f27252g = i13;
            }
            if ((i10 & 8) == 8) {
                p pVar3 = mVar.f27238g;
                if ((this.f27249d & 8) != 8 || (pVar2 = this.f27253h) == p.f27287V) {
                    this.f27253h = pVar3;
                } else {
                    p.c cVarL = p.l(pVar2);
                    cVarL.h(pVar3);
                    this.f27253h = cVarL.g();
                }
                this.f27249d |= 8;
            }
            if ((mVar.f27234c & 16) == 16) {
                int i14 = mVar.f27239h;
                this.f27249d = 16 | this.f27249d;
                this.f27254j = i14;
            }
            if (!mVar.f27240j.isEmpty()) {
                if (this.f27255k.isEmpty()) {
                    this.f27255k = mVar.f27240j;
                    this.f27249d &= -33;
                } else {
                    if ((this.f27249d & 32) != 32) {
                        this.f27255k = new ArrayList(this.f27255k);
                        this.f27249d |= 32;
                    }
                    this.f27255k.addAll(mVar.f27240j);
                }
            }
            if ((mVar.f27234c & 32) == 32) {
                p pVar4 = mVar.f27241k;
                if ((this.f27249d & 64) != 64 || (pVar = this.l) == p.f27287V) {
                    this.l = pVar4;
                } else {
                    p.c cVarL2 = p.l(pVar);
                    cVarL2.h(pVar4);
                    this.l = cVarL2.g();
                }
                this.f27249d |= 64;
            }
            if ((mVar.f27234c & 64) == 64) {
                int i15 = mVar.l;
                this.f27249d |= 128;
                this.f27256x = i15;
            }
            if (!mVar.f27242x.isEmpty()) {
                if (this.f27257y.isEmpty()) {
                    this.f27257y = mVar.f27242x;
                    this.f27249d &= -257;
                } else {
                    if ((this.f27249d & 256) != 256) {
                        this.f27257y = new ArrayList(this.f27257y);
                        this.f27249d |= 256;
                    }
                    this.f27257y.addAll(mVar.f27242x);
                }
            }
            if (!mVar.f27243y.isEmpty()) {
                if (this.f27244H.isEmpty()) {
                    this.f27244H = mVar.f27243y;
                    this.f27249d &= -513;
                } else {
                    if ((this.f27249d & 512) != 512) {
                        this.f27244H = new ArrayList(this.f27244H);
                        this.f27249d |= 512;
                    }
                    this.f27244H.addAll(mVar.f27243y);
                }
            }
            if ((mVar.f27234c & 128) == 128) {
                t tVar2 = mVar.f27227L;
                if ((this.f27249d & 1024) != 1024 || (tVar = this.f27245L) == t.f27386x) {
                    this.f27245L = tVar2;
                } else {
                    t.b bVar = new t.b();
                    bVar.h(tVar);
                    bVar.h(tVar2);
                    this.f27245L = bVar.g();
                }
                this.f27249d |= 1024;
            }
            int i16 = mVar.f27234c;
            if ((i16 & 256) == 256) {
                int i17 = mVar.f27228M;
                this.f27249d |= C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                this.f27246M = i17;
            }
            if ((i16 & 512) == 512) {
                int i18 = mVar.f27229Q;
                this.f27249d |= 4096;
                this.f27247Q = i18;
            }
            if (!mVar.f27230T.isEmpty()) {
                if (this.f27248T.isEmpty()) {
                    this.f27248T = mVar.f27230T;
                    this.f27249d &= -8193;
                } else {
                    if ((this.f27249d & C.ROLE_FLAG_EASY_TO_READ) != 8192) {
                        this.f27248T = new ArrayList(this.f27248T);
                        this.f27249d |= C.ROLE_FLAG_EASY_TO_READ;
                    }
                    this.f27248T.addAll(mVar.f27230T);
                }
            }
            f(mVar);
            this.f57381a = this.f57381a.e(mVar.f27233b);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x001b  */
        public final void i(p109ej.d dVar, p109ej.f fVar) throws Throwable {
            m mVar = null;
            try {
                try {
                    m.f27225X.getClass();
                    h(new m(dVar, fVar));
                } catch (p109ej.j e10) {
                    m mVar2 = (m) e10.f57396a;
                    try {
                        throw e10;
                    } catch (Throwable th2) {
                        th = th2;
                        mVar = mVar2;
                        if (mVar != null) {
                            h(mVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (mVar != null) {
                    h(mVar);
                }
                throw th;
            }
        }
    }

    static {
        m mVar = new m(0);
        f27224W = mVar;
        mVar.k();
    }

    public m() {
        throw null;
    }

    public m(b bVar) {
        super(bVar);
        this.f27226H = -1;
        this.f27231U = (byte) -1;
        this.f27232V = -1;
        this.f27233b = bVar.f57381a;
    }

    @Override // p109ej.p
    public final void a(p109ej.e eVar) throws IOException {
        getSerializedSize();
        ej.h.d.a aVar = new ej.h.d.a(this);
        if ((this.f27234c & 2) == 2) {
            eVar.m(1, this.f27236e);
        }
        if ((this.f27234c & 4) == 4) {
            eVar.m(2, this.f27237f);
        }
        if ((this.f27234c & 8) == 8) {
            eVar.o(3, this.f27238g);
        }
        for (int i10 = 0; i10 < this.f27240j.size(); i10++) {
            eVar.o(4, this.f27240j.get(i10));
        }
        if ((this.f27234c & 32) == 32) {
            eVar.o(5, this.f27241k);
        }
        if ((this.f27234c & 128) == 128) {
            eVar.o(6, this.f27227L);
        }
        if ((this.f27234c & 256) == 256) {
            eVar.m(7, this.f27228M);
        }
        if ((this.f27234c & 512) == 512) {
            eVar.m(8, this.f27229Q);
        }
        if ((this.f27234c & 16) == 16) {
            eVar.m(9, this.f27239h);
        }
        if ((this.f27234c & 64) == 64) {
            eVar.m(10, this.l);
        }
        if ((this.f27234c & 1) == 1) {
            eVar.m(11, this.f27235d);
        }
        for (int i11 = 0; i11 < this.f27242x.size(); i11++) {
            eVar.o(12, this.f27242x.get(i11));
        }
        if (this.f27243y.size() > 0) {
            eVar.v(106);
            eVar.v(this.f27226H);
        }
        for (int i12 = 0; i12 < this.f27243y.size(); i12++) {
            eVar.n(this.f27243y.get(i12).intValue());
        }
        for (int i13 = 0; i13 < this.f27230T.size(); i13++) {
            eVar.m(31, this.f27230T.get(i13).intValue());
        }
        aVar.a(19000, eVar);
        eVar.r(this.f27233b);
    }

    @Override // p109ej.q
    public final p109ej.p getDefaultInstanceForType() {
        return f27224W;
    }

    @Override // p109ej.p
    public final int getSerializedSize() {
        int i10 = this.f27232V;
        if (i10 != -1) {
            return i10;
        }
        int iB = (this.f27234c & 2) == 2 ? p109ej.e.b(1, this.f27236e) : 0;
        if ((this.f27234c & 4) == 4) {
            iB += p109ej.e.b(2, this.f27237f);
        }
        if ((this.f27234c & 8) == 8) {
            iB += p109ej.e.d(3, this.f27238g);
        }
        for (int i11 = 0; i11 < this.f27240j.size(); i11++) {
            iB += p109ej.e.d(4, this.f27240j.get(i11));
        }
        if ((this.f27234c & 32) == 32) {
            iB += p109ej.e.d(5, this.f27241k);
        }
        if ((this.f27234c & 128) == 128) {
            iB += p109ej.e.d(6, this.f27227L);
        }
        if ((this.f27234c & 256) == 256) {
            iB += p109ej.e.b(7, this.f27228M);
        }
        if ((this.f27234c & 512) == 512) {
            iB += p109ej.e.b(8, this.f27229Q);
        }
        if ((this.f27234c & 16) == 16) {
            iB += p109ej.e.b(9, this.f27239h);
        }
        if ((this.f27234c & 64) == 64) {
            iB += p109ej.e.b(10, this.l);
        }
        if ((this.f27234c & 1) == 1) {
            iB += p109ej.e.b(11, this.f27235d);
        }
        for (int i12 = 0; i12 < this.f27242x.size(); i12++) {
            iB += p109ej.e.d(12, this.f27242x.get(i12));
        }
        int iC = 0;
        for (int i13 = 0; i13 < this.f27243y.size(); i13++) {
            iC += p109ej.e.c(this.f27243y.get(i13).intValue());
        }
        int iC2 = iB + iC;
        if (!this.f27243y.isEmpty()) {
            iC2 = iC2 + 1 + p109ej.e.c(iC);
        }
        this.f27226H = iC;
        int iC3 = 0;
        for (int i14 = 0; i14 < this.f27230T.size(); i14++) {
            iC3 += p109ej.e.c(this.f27230T.get(i14).intValue());
        }
        int size = this.f27233b.size() + e() + (this.f27230T.size() * 2) + iC2 + iC3;
        this.f27232V = size;
        return size;
    }

    @Override // p109ej.q
    public final boolean isInitialized() {
        byte b10 = this.f27231U;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        int i10 = this.f27234c;
        if ((i10 & 4) != 4) {
            this.f27231U = (byte) 0;
            return false;
        }
        if ((i10 & 8) == 8 && !this.f27238g.isInitialized()) {
            this.f27231U = (byte) 0;
            return false;
        }
        for (int i11 = 0; i11 < this.f27240j.size(); i11++) {
            if (!this.f27240j.get(i11).isInitialized()) {
                this.f27231U = (byte) 0;
                return false;
            }
        }
        if ((this.f27234c & 32) == 32 && !this.f27241k.isInitialized()) {
            this.f27231U = (byte) 0;
            return false;
        }
        for (int i12 = 0; i12 < this.f27242x.size(); i12++) {
            if (!this.f27242x.get(i12).isInitialized()) {
                this.f27231U = (byte) 0;
                return false;
            }
        }
        if ((this.f27234c & 128) == 128 && !this.f27227L.isInitialized()) {
            this.f27231U = (byte) 0;
            return false;
        }
        if (d()) {
            this.f27231U = (byte) 1;
            return true;
        }
        this.f27231U = (byte) 0;
        return false;
    }

    public final void k() {
        this.f27235d = 518;
        this.f27236e = 2054;
        this.f27237f = 0;
        p pVar = p.f27287V;
        this.f27238g = pVar;
        this.f27239h = 0;
        List list = Collections.EMPTY_LIST;
        this.f27240j = list;
        this.f27241k = pVar;
        this.l = 0;
        this.f27242x = list;
        this.f27243y = list;
        this.f27227L = t.f27386x;
        this.f27228M = 0;
        this.f27229Q = 0;
        this.f27230T = list;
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

    public m(int i10) {
        this.f27226H = -1;
        this.f27231U = (byte) -1;
        this.f27232V = -1;
        this.f27233b = p109ej.c.f57350a;
    }

    public m(p109ej.d dVar, p109ej.f fVar) throws p109ej.j {
        this.f27226H = -1;
        this.f27231U = (byte) -1;
        this.f27232V = -1;
        k();
        ej.c.b bVar = new ej.c.b();
        p109ej.e eVarJ = p109ej.e.j(bVar, 1);
        boolean z10 = false;
        int i10 = 0;
        while (!z10) {
            try {
                try {
                    try {
                        int iN = dVar.n();
                        p.c cVarL = null;
                        t.b bVar2 = null;
                        p.c cVarL2 = null;
                        switch (iN) {
                            case 0:
                                break;
                            case 8:
                                this.f27234c |= 2;
                                this.f27236e = dVar.k();
                                continue;
                            case 16:
                                this.f27234c |= 4;
                                this.f27237f = dVar.k();
                                continue;
                            case 26:
                                if ((this.f27234c & 8) == 8) {
                                    p pVar = this.f27238g;
                                    pVar.getClass();
                                    cVarL = p.l(pVar);
                                }
                                p pVar2 = (p) dVar.g(p.f27288W, fVar);
                                this.f27238g = pVar2;
                                if (cVarL != null) {
                                    cVarL.h(pVar2);
                                    this.f27238g = cVarL.g();
                                }
                                this.f27234c |= 8;
                                continue;
                            case 34:
                                int i11 = (i10 == true ? 1 : 0) & 32;
                                i10 = i10;
                                if (i11 != 32) {
                                    this.f27240j = new ArrayList();
                                    i10 = (i10 == true ? 1 : 0) | 32;
                                }
                                this.f27240j.add((r) dVar.g(r.f27356H, fVar));
                                continue;
                            case 42:
                                if ((this.f27234c & 32) == 32) {
                                    p pVar3 = this.f27241k;
                                    pVar3.getClass();
                                    cVarL2 = p.l(pVar3);
                                }
                                p pVar4 = (p) dVar.g(p.f27288W, fVar);
                                this.f27241k = pVar4;
                                if (cVarL2 != null) {
                                    cVarL2.h(pVar4);
                                    this.f27241k = cVarL2.g();
                                }
                                this.f27234c |= 32;
                                continue;
                            case 50:
                                if ((this.f27234c & 128) == 128) {
                                    t tVar = this.f27227L;
                                    tVar.getClass();
                                    bVar2 = new t.b();
                                    bVar2.h(tVar);
                                }
                                t tVar2 = (t) dVar.g(t.f27387y, fVar);
                                this.f27227L = tVar2;
                                if (bVar2 != null) {
                                    bVar2.h(tVar2);
                                    this.f27227L = bVar2.g();
                                }
                                this.f27234c |= 128;
                                continue;
                            case 56:
                                this.f27234c |= 256;
                                this.f27228M = dVar.k();
                                continue;
                            case 64:
                                this.f27234c |= 512;
                                this.f27229Q = dVar.k();
                                continue;
                            case 72:
                                this.f27234c |= 16;
                                this.f27239h = dVar.k();
                                continue;
                            case 80:
                                this.f27234c |= 64;
                                this.l = dVar.k();
                                continue;
                            case 88:
                                this.f27234c |= 1;
                                this.f27235d = dVar.k();
                                continue;
                            case 98:
                                int i12 = (i10 == true ? 1 : 0) & 256;
                                i10 = i10;
                                if (i12 != 256) {
                                    this.f27242x = new ArrayList();
                                    i10 = (i10 == true ? 1 : 0) | 256;
                                }
                                this.f27242x.add((p) dVar.g(p.f27288W, fVar));
                                continue;
                            case 104:
                                int i13 = (i10 == true ? 1 : 0) & 512;
                                i10 = i10;
                                if (i13 != 512) {
                                    this.f27243y = new ArrayList();
                                    i10 = (i10 == true ? 1 : 0) | 512;
                                }
                                this.f27243y.add(Integer.valueOf(dVar.k()));
                                continue;
                            case 106:
                                int iD = dVar.d(dVar.k());
                                int i14 = (i10 == true ? 1 : 0) & 512;
                                i10 = i10;
                                if (i14 != 512) {
                                    i10 = i10;
                                    if (dVar.b() > 0) {
                                        this.f27243y = new ArrayList();
                                        i10 = (i10 == true ? 1 : 0) | 512;
                                    }
                                }
                                while (dVar.b() > 0) {
                                    this.f27243y.add(Integer.valueOf(dVar.k()));
                                }
                                dVar.c(iD);
                                continue;
                            case BR.isProfileEditMode /* 248 */:
                                int i15 = (i10 == true ? 1 : 0) & C.ROLE_FLAG_EASY_TO_READ;
                                i10 = i10;
                                if (i15 != 8192) {
                                    this.f27230T = new ArrayList();
                                    i10 = (i10 == true ? 1 : 0) | C.ROLE_FLAG_EASY_TO_READ;
                                }
                                this.f27230T.add(Integer.valueOf(dVar.k()));
                                continue;
                            case BR.isSeeAllInvisible /* 250 */:
                                int iD2 = dVar.d(dVar.k());
                                int i16 = (i10 == true ? 1 : 0) & C.ROLE_FLAG_EASY_TO_READ;
                                i10 = i10;
                                if (i16 != 8192) {
                                    i10 = i10;
                                    if (dVar.b() > 0) {
                                        this.f27230T = new ArrayList();
                                        i10 = (i10 == true ? 1 : 0) | C.ROLE_FLAG_EASY_TO_READ;
                                    }
                                }
                                while (dVar.b() > 0) {
                                    this.f27230T.add(Integer.valueOf(dVar.k()));
                                }
                                dVar.c(iD2);
                                continue;
                            default:
                                if (!i(dVar, eVarJ, fVar, iN)) {
                                    break;
                                }
                                break;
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
                if (((i10 == true ? 1 : 0) & 32) == 32) {
                    this.f27240j = Collections.unmodifiableList(this.f27240j);
                }
                if (((i10 == true ? 1 : 0) & 256) == 256) {
                    this.f27242x = Collections.unmodifiableList(this.f27242x);
                }
                if (((i10 == true ? 1 : 0) & 512) == 512) {
                    this.f27243y = Collections.unmodifiableList(this.f27243y);
                }
                if (((i10 == true ? 1 : 0) & C.ROLE_FLAG_EASY_TO_READ) == 8192) {
                    this.f27230T = Collections.unmodifiableList(this.f27230T);
                }
                try {
                    eVarJ.i();
                } catch (IOException unused) {
                } finally {
                    this.f27233b = bVar.c();
                }
                h();
                throw th2;
            }
        }
        if (((i10 == true ? 1 : 0) & 32) == 32) {
            this.f27240j = Collections.unmodifiableList(this.f27240j);
        }
        if (((i10 == true ? 1 : 0) & 256) == 256) {
            this.f27242x = Collections.unmodifiableList(this.f27242x);
        }
        if (((i10 == true ? 1 : 0) & 512) == 512) {
            this.f27243y = Collections.unmodifiableList(this.f27243y);
        }
        if (((i10 == true ? 1 : 0) & C.ROLE_FLAG_EASY_TO_READ) == 8192) {
            this.f27230T = Collections.unmodifiableList(this.f27230T);
        }
        try {
            eVarJ.i();
        } catch (IOException unused2) {
        } finally {
            this.f27233b = bVar.c();
        }
        h();
    }
}
