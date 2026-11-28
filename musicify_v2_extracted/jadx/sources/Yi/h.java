package Yi;

import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends ej.h.d<h> {

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final h f27160W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public static final a f27161X = new a();

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f27162H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public List<t> f27163L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public s f27164M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public List<Integer> f27165Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public d f27166T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public byte f27167U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public int f27168V;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p109ej.c f27169b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f27170c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f27171d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f27172e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f27173f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p f27174g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f27175h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public List<r> f27176j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p f27177k;
    public int l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public List<p> f27178x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public List<Integer> f27179y;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends p109ej.b<h> {
        @Override // p109ej.r
        public final Object a(p109ej.d dVar, p109ej.f fVar) throws p109ej.j {
            return new h(dVar, fVar);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends ej.h.c<h, b> {

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public List<Integer> f27180H;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public List<t> f27181L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public s f27182M;

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        public List<Integer> f27183Q;

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        public d f27184T;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f27185d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f27186e = 6;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f27187f = 6;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f27188g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public p f27189h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f27190j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public List<r> f27191k;
        public p l;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f27192x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public List<p> f27193y;

        public b() {
            p pVar = p.f27287V;
            this.f27189h = pVar;
            List list = Collections.EMPTY_LIST;
            this.f27191k = list;
            this.l = pVar;
            this.f27193y = list;
            this.f27180H = list;
            this.f27181L = list;
            this.f27182M = s.f27375g;
            this.f27183Q = list;
            this.f27184T = d.f27108e;
        }

        @Override // p109ej.a.AbstractC0676a
        /* JADX INFO: renamed from: b */
        public final /* bridge */ /* synthetic */ p109ej.a.AbstractC0676a d0(p109ej.d dVar, p109ej.f fVar) throws Throwable {
            i(dVar, fVar);
            return this;
        }

        @Override // ej.p.a
        public final p109ej.p build() {
            h hVarG = g();
            if (hVarG.isInitialized()) {
                return hVarG;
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
            h((h) hVar);
            return this;
        }

        public final h g() {
            h hVar = new h(this);
            int i10 = this.f27185d;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            hVar.f27171d = this.f27186e;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            hVar.f27172e = this.f27187f;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            hVar.f27173f = this.f27188g;
            if ((i10 & 8) == 8) {
                i11 |= 8;
            }
            hVar.f27174g = this.f27189h;
            if ((i10 & 16) == 16) {
                i11 |= 16;
            }
            hVar.f27175h = this.f27190j;
            if ((i10 & 32) == 32) {
                this.f27191k = Collections.unmodifiableList(this.f27191k);
                this.f27185d &= -33;
            }
            hVar.f27176j = this.f27191k;
            if ((i10 & 64) == 64) {
                i11 |= 32;
            }
            hVar.f27177k = this.l;
            if ((i10 & 128) == 128) {
                i11 |= 64;
            }
            hVar.l = this.f27192x;
            if ((this.f27185d & 256) == 256) {
                this.f27193y = Collections.unmodifiableList(this.f27193y);
                this.f27185d &= -257;
            }
            hVar.f27178x = this.f27193y;
            if ((this.f27185d & 512) == 512) {
                this.f27180H = Collections.unmodifiableList(this.f27180H);
                this.f27185d &= -513;
            }
            hVar.f27179y = this.f27180H;
            if ((this.f27185d & 1024) == 1024) {
                this.f27181L = Collections.unmodifiableList(this.f27181L);
                this.f27185d &= -1025;
            }
            hVar.f27163L = this.f27181L;
            if ((i10 & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) == 2048) {
                i11 |= 128;
            }
            hVar.f27164M = this.f27182M;
            if ((this.f27185d & 4096) == 4096) {
                this.f27183Q = Collections.unmodifiableList(this.f27183Q);
                this.f27185d &= -4097;
            }
            hVar.f27165Q = this.f27183Q;
            if ((i10 & C.ROLE_FLAG_EASY_TO_READ) == 8192) {
                i11 |= 256;
            }
            hVar.f27166T = this.f27184T;
            hVar.f27170c = i11;
            return hVar;
        }

        public final void h(h hVar) {
            d dVar;
            s sVar;
            p pVar;
            p pVar2;
            if (hVar == h.f27160W) {
                return;
            }
            int i10 = hVar.f27170c;
            if ((i10 & 1) == 1) {
                int i11 = hVar.f27171d;
                this.f27185d = 1 | this.f27185d;
                this.f27186e = i11;
            }
            if ((i10 & 2) == 2) {
                int i12 = hVar.f27172e;
                this.f27185d = 2 | this.f27185d;
                this.f27187f = i12;
            }
            if ((i10 & 4) == 4) {
                int i13 = hVar.f27173f;
                this.f27185d = 4 | this.f27185d;
                this.f27188g = i13;
            }
            if ((i10 & 8) == 8) {
                p pVar3 = hVar.f27174g;
                if ((this.f27185d & 8) != 8 || (pVar2 = this.f27189h) == p.f27287V) {
                    this.f27189h = pVar3;
                } else {
                    p.c cVarL = p.l(pVar2);
                    cVarL.h(pVar3);
                    this.f27189h = cVarL.g();
                }
                this.f27185d |= 8;
            }
            if ((hVar.f27170c & 16) == 16) {
                int i14 = hVar.f27175h;
                this.f27185d = 16 | this.f27185d;
                this.f27190j = i14;
            }
            if (!hVar.f27176j.isEmpty()) {
                if (this.f27191k.isEmpty()) {
                    this.f27191k = hVar.f27176j;
                    this.f27185d &= -33;
                } else {
                    if ((this.f27185d & 32) != 32) {
                        this.f27191k = new ArrayList(this.f27191k);
                        this.f27185d |= 32;
                    }
                    this.f27191k.addAll(hVar.f27176j);
                }
            }
            if ((hVar.f27170c & 32) == 32) {
                p pVar4 = hVar.f27177k;
                if ((this.f27185d & 64) != 64 || (pVar = this.l) == p.f27287V) {
                    this.l = pVar4;
                } else {
                    p.c cVarL2 = p.l(pVar);
                    cVarL2.h(pVar4);
                    this.l = cVarL2.g();
                }
                this.f27185d |= 64;
            }
            if ((hVar.f27170c & 64) == 64) {
                int i15 = hVar.l;
                this.f27185d |= 128;
                this.f27192x = i15;
            }
            if (!hVar.f27178x.isEmpty()) {
                if (this.f27193y.isEmpty()) {
                    this.f27193y = hVar.f27178x;
                    this.f27185d &= -257;
                } else {
                    if ((this.f27185d & 256) != 256) {
                        this.f27193y = new ArrayList(this.f27193y);
                        this.f27185d |= 256;
                    }
                    this.f27193y.addAll(hVar.f27178x);
                }
            }
            if (!hVar.f27179y.isEmpty()) {
                if (this.f27180H.isEmpty()) {
                    this.f27180H = hVar.f27179y;
                    this.f27185d &= -513;
                } else {
                    if ((this.f27185d & 512) != 512) {
                        this.f27180H = new ArrayList(this.f27180H);
                        this.f27185d |= 512;
                    }
                    this.f27180H.addAll(hVar.f27179y);
                }
            }
            if (!hVar.f27163L.isEmpty()) {
                if (this.f27181L.isEmpty()) {
                    this.f27181L = hVar.f27163L;
                    this.f27185d &= -1025;
                } else {
                    if ((this.f27185d & 1024) != 1024) {
                        this.f27181L = new ArrayList(this.f27181L);
                        this.f27185d |= 1024;
                    }
                    this.f27181L.addAll(hVar.f27163L);
                }
            }
            if ((hVar.f27170c & 128) == 128) {
                s sVar2 = hVar.f27164M;
                if ((this.f27185d & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 2048 || (sVar = this.f27182M) == s.f27375g) {
                    this.f27182M = sVar2;
                } else {
                    s.b bVarD = s.d(sVar);
                    bVarD.g(sVar2);
                    this.f27182M = bVarD.f();
                }
                this.f27185d |= C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            }
            if (!hVar.f27165Q.isEmpty()) {
                if (this.f27183Q.isEmpty()) {
                    this.f27183Q = hVar.f27165Q;
                    this.f27185d &= -4097;
                } else {
                    if ((this.f27185d & 4096) != 4096) {
                        this.f27183Q = new ArrayList(this.f27183Q);
                        this.f27185d |= 4096;
                    }
                    this.f27183Q.addAll(hVar.f27165Q);
                }
            }
            if ((hVar.f27170c & 256) == 256) {
                d dVar2 = hVar.f27166T;
                if ((this.f27185d & C.ROLE_FLAG_EASY_TO_READ) != 8192 || (dVar = this.f27184T) == d.f27108e) {
                    this.f27184T = dVar2;
                } else {
                    d.b bVar = new d.b();
                    bVar.g(dVar);
                    bVar.g(dVar2);
                    this.f27184T = bVar.f();
                }
                this.f27185d |= C.ROLE_FLAG_EASY_TO_READ;
            }
            f(hVar);
            this.f57381a = this.f57381a.e(hVar.f27169b);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x001b  */
        public final void i(p109ej.d dVar, p109ej.f fVar) throws Throwable {
            h hVar = null;
            try {
                try {
                    h.f27161X.getClass();
                    h(new h(dVar, fVar));
                } catch (p109ej.j e10) {
                    h hVar2 = (h) e10.f57396a;
                    try {
                        throw e10;
                    } catch (Throwable th2) {
                        th = th2;
                        hVar = hVar2;
                        if (hVar != null) {
                            h(hVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (hVar != null) {
                    h(hVar);
                }
                throw th;
            }
        }
    }

    static {
        h hVar = new h(0);
        f27160W = hVar;
        hVar.k();
    }

    public h() {
        throw null;
    }

    public h(b bVar) {
        super(bVar);
        this.f27162H = -1;
        this.f27167U = (byte) -1;
        this.f27168V = -1;
        this.f27169b = bVar.f57381a;
    }

    @Override // p109ej.p
    public final void a(p109ej.e eVar) throws IOException {
        getSerializedSize();
        ej.h.d.a aVar = new ej.h.d.a(this);
        if ((this.f27170c & 2) == 2) {
            eVar.m(1, this.f27172e);
        }
        if ((this.f27170c & 4) == 4) {
            eVar.m(2, this.f27173f);
        }
        if ((this.f27170c & 8) == 8) {
            eVar.o(3, this.f27174g);
        }
        for (int i10 = 0; i10 < this.f27176j.size(); i10++) {
            eVar.o(4, this.f27176j.get(i10));
        }
        if ((this.f27170c & 32) == 32) {
            eVar.o(5, this.f27177k);
        }
        for (int i11 = 0; i11 < this.f27163L.size(); i11++) {
            eVar.o(6, this.f27163L.get(i11));
        }
        if ((this.f27170c & 16) == 16) {
            eVar.m(7, this.f27175h);
        }
        if ((this.f27170c & 64) == 64) {
            eVar.m(8, this.l);
        }
        if ((this.f27170c & 1) == 1) {
            eVar.m(9, this.f27171d);
        }
        for (int i12 = 0; i12 < this.f27178x.size(); i12++) {
            eVar.o(10, this.f27178x.get(i12));
        }
        if (this.f27179y.size() > 0) {
            eVar.v(90);
            eVar.v(this.f27162H);
        }
        for (int i13 = 0; i13 < this.f27179y.size(); i13++) {
            eVar.n(this.f27179y.get(i13).intValue());
        }
        if ((this.f27170c & 128) == 128) {
            eVar.o(30, this.f27164M);
        }
        for (int i14 = 0; i14 < this.f27165Q.size(); i14++) {
            eVar.m(31, this.f27165Q.get(i14).intValue());
        }
        if ((this.f27170c & 256) == 256) {
            eVar.o(32, this.f27166T);
        }
        aVar.a(19000, eVar);
        eVar.r(this.f27169b);
    }

    @Override // p109ej.q
    public final p109ej.p getDefaultInstanceForType() {
        return f27160W;
    }

    @Override // p109ej.p
    public final int getSerializedSize() {
        int i10 = this.f27168V;
        if (i10 != -1) {
            return i10;
        }
        int iB = (this.f27170c & 2) == 2 ? p109ej.e.b(1, this.f27172e) : 0;
        if ((this.f27170c & 4) == 4) {
            iB += p109ej.e.b(2, this.f27173f);
        }
        if ((this.f27170c & 8) == 8) {
            iB += p109ej.e.d(3, this.f27174g);
        }
        for (int i11 = 0; i11 < this.f27176j.size(); i11++) {
            iB += p109ej.e.d(4, this.f27176j.get(i11));
        }
        if ((this.f27170c & 32) == 32) {
            iB += p109ej.e.d(5, this.f27177k);
        }
        for (int i12 = 0; i12 < this.f27163L.size(); i12++) {
            iB += p109ej.e.d(6, this.f27163L.get(i12));
        }
        if ((this.f27170c & 16) == 16) {
            iB += p109ej.e.b(7, this.f27175h);
        }
        if ((this.f27170c & 64) == 64) {
            iB += p109ej.e.b(8, this.l);
        }
        if ((this.f27170c & 1) == 1) {
            iB += p109ej.e.b(9, this.f27171d);
        }
        for (int i13 = 0; i13 < this.f27178x.size(); i13++) {
            iB += p109ej.e.d(10, this.f27178x.get(i13));
        }
        int iC = 0;
        for (int i14 = 0; i14 < this.f27179y.size(); i14++) {
            iC += p109ej.e.c(this.f27179y.get(i14).intValue());
        }
        int iD = iB + iC;
        if (!this.f27179y.isEmpty()) {
            iD = iD + 1 + p109ej.e.c(iC);
        }
        this.f27162H = iC;
        if ((this.f27170c & 128) == 128) {
            iD += p109ej.e.d(30, this.f27164M);
        }
        int iC2 = 0;
        for (int i15 = 0; i15 < this.f27165Q.size(); i15++) {
            iC2 += p109ej.e.c(this.f27165Q.get(i15).intValue());
        }
        int size = (this.f27165Q.size() * 2) + iD + iC2;
        if ((this.f27170c & 256) == 256) {
            size += p109ej.e.d(32, this.f27166T);
        }
        int size2 = this.f27169b.size() + e() + size;
        this.f27168V = size2;
        return size2;
    }

    @Override // p109ej.q
    public final boolean isInitialized() {
        byte b10 = this.f27167U;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        int i10 = this.f27170c;
        if ((i10 & 4) != 4) {
            this.f27167U = (byte) 0;
            return false;
        }
        if ((i10 & 8) == 8 && !this.f27174g.isInitialized()) {
            this.f27167U = (byte) 0;
            return false;
        }
        for (int i11 = 0; i11 < this.f27176j.size(); i11++) {
            if (!this.f27176j.get(i11).isInitialized()) {
                this.f27167U = (byte) 0;
                return false;
            }
        }
        if ((this.f27170c & 32) == 32 && !this.f27177k.isInitialized()) {
            this.f27167U = (byte) 0;
            return false;
        }
        for (int i12 = 0; i12 < this.f27178x.size(); i12++) {
            if (!this.f27178x.get(i12).isInitialized()) {
                this.f27167U = (byte) 0;
                return false;
            }
        }
        for (int i13 = 0; i13 < this.f27163L.size(); i13++) {
            if (!this.f27163L.get(i13).isInitialized()) {
                this.f27167U = (byte) 0;
                return false;
            }
        }
        if ((this.f27170c & 128) == 128 && !this.f27164M.isInitialized()) {
            this.f27167U = (byte) 0;
            return false;
        }
        if ((this.f27170c & 256) == 256 && !this.f27166T.isInitialized()) {
            this.f27167U = (byte) 0;
            return false;
        }
        if (d()) {
            this.f27167U = (byte) 1;
            return true;
        }
        this.f27167U = (byte) 0;
        return false;
    }

    public final void k() {
        this.f27171d = 6;
        this.f27172e = 6;
        this.f27173f = 0;
        p pVar = p.f27287V;
        this.f27174g = pVar;
        this.f27175h = 0;
        List list = Collections.EMPTY_LIST;
        this.f27176j = list;
        this.f27177k = pVar;
        this.l = 0;
        this.f27178x = list;
        this.f27179y = list;
        this.f27163L = list;
        this.f27164M = s.f27375g;
        this.f27165Q = list;
        this.f27166T = d.f27108e;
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

    public h(int i10) {
        this.f27162H = -1;
        this.f27167U = (byte) -1;
        this.f27168V = -1;
        this.f27169b = p109ej.c.f57350a;
    }

    public h(p109ej.d dVar, p109ej.f fVar) throws p109ej.j {
        this.f27162H = -1;
        this.f27167U = (byte) -1;
        this.f27168V = -1;
        k();
        ej.c.b bVar = new ej.c.b();
        p109ej.e eVarJ = p109ej.e.j(bVar, 1);
        boolean z10 = false;
        int i10 = 0;
        while (!z10) {
            try {
                try {
                    int iN = dVar.n();
                    p.c cVarL = null;
                    d.b bVar2 = null;
                    s.b bVarD = null;
                    p.c cVarL2 = null;
                    switch (iN) {
                        case 0:
                            break;
                        case 8:
                            this.f27170c |= 2;
                            this.f27172e = dVar.k();
                            continue;
                        case 16:
                            this.f27170c |= 4;
                            this.f27173f = dVar.k();
                            continue;
                        case 26:
                            if ((this.f27170c & 8) == 8) {
                                p pVar = this.f27174g;
                                pVar.getClass();
                                cVarL = p.l(pVar);
                            }
                            p pVar2 = (p) dVar.g(p.f27288W, fVar);
                            this.f27174g = pVar2;
                            if (cVarL != null) {
                                cVarL.h(pVar2);
                                this.f27174g = cVarL.g();
                            }
                            this.f27170c |= 8;
                            continue;
                        case 34:
                            int i11 = (i10 == true ? 1 : 0) & 32;
                            i10 = i10;
                            if (i11 != 32) {
                                this.f27176j = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | 32;
                            }
                            this.f27176j.add((r) dVar.g(r.f27356H, fVar));
                            continue;
                        case 42:
                            if ((this.f27170c & 32) == 32) {
                                p pVar3 = this.f27177k;
                                pVar3.getClass();
                                cVarL2 = p.l(pVar3);
                            }
                            p pVar4 = (p) dVar.g(p.f27288W, fVar);
                            this.f27177k = pVar4;
                            if (cVarL2 != null) {
                                cVarL2.h(pVar4);
                                this.f27177k = cVarL2.g();
                            }
                            this.f27170c |= 32;
                            continue;
                        case 50:
                            int i12 = (i10 == true ? 1 : 0) & 1024;
                            i10 = i10;
                            if (i12 != 1024) {
                                this.f27163L = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | 1024;
                            }
                            this.f27163L.add((t) dVar.g(t.f27387y, fVar));
                            continue;
                        case 56:
                            this.f27170c |= 16;
                            this.f27175h = dVar.k();
                            continue;
                        case 64:
                            this.f27170c |= 64;
                            this.l = dVar.k();
                            continue;
                        case 72:
                            this.f27170c |= 1;
                            this.f27171d = dVar.k();
                            continue;
                        case 82:
                            int i13 = (i10 == true ? 1 : 0) & 256;
                            i10 = i10;
                            if (i13 != 256) {
                                this.f27178x = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | 256;
                            }
                            this.f27178x.add((p) dVar.g(p.f27288W, fVar));
                            continue;
                        case 88:
                            int i14 = (i10 == true ? 1 : 0) & 512;
                            i10 = i10;
                            if (i14 != 512) {
                                this.f27179y = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | 512;
                            }
                            this.f27179y.add(Integer.valueOf(dVar.k()));
                            continue;
                        case 90:
                            int iD = dVar.d(dVar.k());
                            int i15 = (i10 == true ? 1 : 0) & 512;
                            i10 = i10;
                            if (i15 != 512) {
                                i10 = i10;
                                if (dVar.b() > 0) {
                                    this.f27179y = new ArrayList();
                                    i10 = (i10 == true ? 1 : 0) | 512;
                                }
                            }
                            while (dVar.b() > 0) {
                                this.f27179y.add(Integer.valueOf(dVar.k()));
                            }
                            dVar.c(iD);
                            continue;
                        case BR.isPiP /* 242 */:
                            if ((this.f27170c & 128) == 128) {
                                s sVar = this.f27164M;
                                sVar.getClass();
                                bVarD = s.d(sVar);
                            }
                            s sVar2 = (s) dVar.g(s.f27376h, fVar);
                            this.f27164M = sVar2;
                            if (bVarD != null) {
                                bVarD.g(sVar2);
                                this.f27164M = bVarD.f();
                            }
                            this.f27170c |= 128;
                            continue;
                        case BR.isProfileEditMode /* 248 */:
                            int i16 = (i10 == true ? 1 : 0) & 4096;
                            i10 = i10;
                            if (i16 != 4096) {
                                this.f27165Q = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | 4096;
                            }
                            this.f27165Q.add(Integer.valueOf(dVar.k()));
                            continue;
                        case BR.isSeeAllInvisible /* 250 */:
                            int iD2 = dVar.d(dVar.k());
                            int i17 = (i10 == true ? 1 : 0) & 4096;
                            i10 = i10;
                            if (i17 != 4096) {
                                i10 = i10;
                                if (dVar.b() > 0) {
                                    this.f27165Q = new ArrayList();
                                    i10 = (i10 == true ? 1 : 0) | 4096;
                                }
                            }
                            while (dVar.b() > 0) {
                                this.f27165Q.add(Integer.valueOf(dVar.k()));
                            }
                            dVar.c(iD2);
                            continue;
                        case BR.isTableTopPosture /* 258 */:
                            if ((this.f27170c & 256) == 256) {
                                d dVar2 = this.f27166T;
                                dVar2.getClass();
                                bVar2 = new d.b();
                                bVar2.g(dVar2);
                            }
                            d dVar3 = (d) dVar.g(d.f27109f, fVar);
                            this.f27166T = dVar3;
                            if (bVar2 != null) {
                                bVar2.g(dVar3);
                                this.f27166T = bVar2.f();
                            }
                            this.f27170c |= 256;
                            continue;
                        default:
                            if (!i(dVar, eVarJ, fVar, iN)) {
                                break;
                            }
                            break;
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
                if (((i10 == true ? 1 : 0) & 32) == 32) {
                    this.f27176j = Collections.unmodifiableList(this.f27176j);
                }
                if (((i10 == true ? 1 : 0) & 1024) == 1024) {
                    this.f27163L = Collections.unmodifiableList(this.f27163L);
                }
                if (((i10 == true ? 1 : 0) & 256) == 256) {
                    this.f27178x = Collections.unmodifiableList(this.f27178x);
                }
                if (((i10 == true ? 1 : 0) & 512) == 512) {
                    this.f27179y = Collections.unmodifiableList(this.f27179y);
                }
                if (((i10 == true ? 1 : 0) & 4096) == 4096) {
                    this.f27165Q = Collections.unmodifiableList(this.f27165Q);
                }
                try {
                    eVarJ.i();
                } catch (IOException unused) {
                } finally {
                    this.f27169b = bVar.c();
                }
                h();
                throw th2;
            }
        }
        if (((i10 == true ? 1 : 0) & 32) == 32) {
            this.f27176j = Collections.unmodifiableList(this.f27176j);
        }
        if (((i10 == true ? 1 : 0) & 1024) == 1024) {
            this.f27163L = Collections.unmodifiableList(this.f27163L);
        }
        if (((i10 == true ? 1 : 0) & 256) == 256) {
            this.f27178x = Collections.unmodifiableList(this.f27178x);
        }
        if (((i10 == true ? 1 : 0) & 512) == 512) {
            this.f27179y = Collections.unmodifiableList(this.f27179y);
        }
        if (((i10 == true ? 1 : 0) & 4096) == 4096) {
            this.f27165Q = Collections.unmodifiableList(this.f27165Q);
        }
        try {
            eVarJ.i();
        } catch (IOException unused2) {
        } finally {
            this.f27169b = bVar.c();
        }
        h();
    }
}
