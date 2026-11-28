package Yi;

import com.google.android.exoplayer2.C;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p extends ej.h.d<p> {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final p f27287V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final a f27288W = new a();

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f27289H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public p f27290L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f27291M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f27292Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public byte f27293T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f27294U;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p109ej.c f27295b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f27296c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List<b> f27297d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f27298e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f27299f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p f27300g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f27301h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f27302j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f27303k;
    public int l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f27304x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public p f27305y;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends p109ej.b<p> {
        @Override // p109ej.r
        public final Object a(p109ej.d dVar, p109ej.f fVar) throws p109ej.j {
            return new p(dVar, fVar);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends ej.h.c<p, c> {

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public p f27319H;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public int f27320L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public p f27321M;

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        public int f27322Q;

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        public int f27323T;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f27324d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public List<b> f27325e = Collections.EMPTY_LIST;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f27326f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f27327g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public p f27328h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f27329j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f27330k;
        public int l;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f27331x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f27332y;

        public c() {
            p pVar = p.f27287V;
            this.f27328h = pVar;
            this.f27319H = pVar;
            this.f27321M = pVar;
        }

        @Override // p109ej.a.AbstractC0676a
        /* JADX INFO: renamed from: b */
        public final /* bridge */ /* synthetic */ p109ej.a.AbstractC0676a d0(p109ej.d dVar, p109ej.f fVar) throws Throwable {
            i(dVar, fVar);
            return this;
        }

        @Override // ej.p.a
        public final p109ej.p build() {
            p pVarG = g();
            if (pVarG.isInitialized()) {
                return pVarG;
            }
            throw new p109ej.v();
        }

        @Override // ej.h.b
        /* JADX INFO: renamed from: c */
        public final ej.h.b clone() {
            c cVar = new c();
            cVar.h(g());
            return cVar;
        }

        @Override // ej.h.b
        public final Object clone() throws CloneNotSupportedException {
            c cVar = new c();
            cVar.h(g());
            return cVar;
        }

        @Override // p109ej.a.AbstractC0676a, ej.p.a
        public final /* bridge */ /* synthetic */ ej.p.a d0(p109ej.d dVar, p109ej.f fVar) throws Throwable {
            i(dVar, fVar);
            return this;
        }

        @Override // ej.h.b
        public final /* bridge */ /* synthetic */ ej.h.b e(p109ej.h hVar) {
            h((p) hVar);
            return this;
        }

        public final p g() {
            p pVar = new p(this);
            int i10 = this.f27324d;
            if ((i10 & 1) == 1) {
                this.f27325e = Collections.unmodifiableList(this.f27325e);
                this.f27324d &= -2;
            }
            pVar.f27297d = this.f27325e;
            int i11 = (i10 & 2) != 2 ? 0 : 1;
            pVar.f27298e = this.f27326f;
            if ((i10 & 4) == 4) {
                i11 |= 2;
            }
            pVar.f27299f = this.f27327g;
            if ((i10 & 8) == 8) {
                i11 |= 4;
            }
            pVar.f27300g = this.f27328h;
            if ((i10 & 16) == 16) {
                i11 |= 8;
            }
            pVar.f27301h = this.f27329j;
            if ((i10 & 32) == 32) {
                i11 |= 16;
            }
            pVar.f27302j = this.f27330k;
            if ((i10 & 64) == 64) {
                i11 |= 32;
            }
            pVar.f27303k = this.l;
            if ((i10 & 128) == 128) {
                i11 |= 64;
            }
            pVar.l = this.f27331x;
            if ((i10 & 256) == 256) {
                i11 |= 128;
            }
            pVar.f27304x = this.f27332y;
            if ((i10 & 512) == 512) {
                i11 |= 256;
            }
            pVar.f27305y = this.f27319H;
            if ((i10 & 1024) == 1024) {
                i11 |= 512;
            }
            pVar.f27289H = this.f27320L;
            if ((i10 & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) == 2048) {
                i11 |= 1024;
            }
            pVar.f27290L = this.f27321M;
            if ((i10 & 4096) == 4096) {
                i11 |= C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            }
            pVar.f27291M = this.f27322Q;
            if ((i10 & C.ROLE_FLAG_EASY_TO_READ) == 8192) {
                i11 |= 4096;
            }
            pVar.f27292Q = this.f27323T;
            pVar.f27296c = i11;
            return pVar;
        }

        public final c h(p pVar) {
            p pVar2;
            p pVar3;
            p pVar4;
            p pVar5 = p.f27287V;
            if (pVar == pVar5) {
                return this;
            }
            if (!pVar.f27297d.isEmpty()) {
                if (this.f27325e.isEmpty()) {
                    this.f27325e = pVar.f27297d;
                    this.f27324d &= -2;
                } else {
                    if ((this.f27324d & 1) != 1) {
                        this.f27325e = new ArrayList(this.f27325e);
                        this.f27324d |= 1;
                    }
                    this.f27325e.addAll(pVar.f27297d);
                }
            }
            int i10 = pVar.f27296c;
            if ((i10 & 1) == 1) {
                boolean z10 = pVar.f27298e;
                this.f27324d |= 2;
                this.f27326f = z10;
            }
            if ((i10 & 2) == 2) {
                int i11 = pVar.f27299f;
                this.f27324d |= 4;
                this.f27327g = i11;
            }
            if ((i10 & 4) == 4) {
                p pVar6 = pVar.f27300g;
                if ((this.f27324d & 8) != 8 || (pVar4 = this.f27328h) == pVar5) {
                    this.f27328h = pVar6;
                } else {
                    c cVarL = p.l(pVar4);
                    cVarL.h(pVar6);
                    this.f27328h = cVarL.g();
                }
                this.f27324d |= 8;
            }
            int i12 = pVar.f27296c;
            if ((i12 & 8) == 8) {
                int i13 = pVar.f27301h;
                this.f27324d |= 16;
                this.f27329j = i13;
            }
            if ((i12 & 16) == 16) {
                int i14 = pVar.f27302j;
                this.f27324d |= 32;
                this.f27330k = i14;
            }
            if ((i12 & 32) == 32) {
                int i15 = pVar.f27303k;
                this.f27324d |= 64;
                this.l = i15;
            }
            if ((i12 & 64) == 64) {
                int i16 = pVar.l;
                this.f27324d |= 128;
                this.f27331x = i16;
            }
            if ((i12 & 128) == 128) {
                int i17 = pVar.f27304x;
                this.f27324d |= 256;
                this.f27332y = i17;
            }
            if ((i12 & 256) == 256) {
                p pVar7 = pVar.f27305y;
                if ((this.f27324d & 512) != 512 || (pVar3 = this.f27319H) == pVar5) {
                    this.f27319H = pVar7;
                } else {
                    c cVarL2 = p.l(pVar3);
                    cVarL2.h(pVar7);
                    this.f27319H = cVarL2.g();
                }
                this.f27324d |= 512;
            }
            int i18 = pVar.f27296c;
            if ((i18 & 512) == 512) {
                int i19 = pVar.f27289H;
                this.f27324d |= 1024;
                this.f27320L = i19;
            }
            if ((i18 & 1024) == 1024) {
                p pVar8 = pVar.f27290L;
                if ((this.f27324d & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 2048 || (pVar2 = this.f27321M) == pVar5) {
                    this.f27321M = pVar8;
                } else {
                    c cVarL3 = p.l(pVar2);
                    cVarL3.h(pVar8);
                    this.f27321M = cVarL3.g();
                }
                this.f27324d |= C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            }
            int i20 = pVar.f27296c;
            if ((i20 & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) == 2048) {
                int i21 = pVar.f27291M;
                this.f27324d |= 4096;
                this.f27322Q = i21;
            }
            if ((i20 & 4096) == 4096) {
                int i22 = pVar.f27292Q;
                this.f27324d |= C.ROLE_FLAG_EASY_TO_READ;
                this.f27323T = i22;
            }
            f(pVar);
            this.f57381a = this.f57381a.e(pVar.f27295b);
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:14:0x001b  */
        public final void i(p109ej.d dVar, p109ej.f fVar) throws Throwable {
            p pVar = null;
            try {
                try {
                    p.f27288W.getClass();
                    h(new p(dVar, fVar));
                } catch (p109ej.j e10) {
                    p pVar2 = (p) e10.f57396a;
                    try {
                        throw e10;
                    } catch (Throwable th2) {
                        th = th2;
                        pVar = pVar2;
                        if (pVar != null) {
                            h(pVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (pVar != null) {
                    h(pVar);
                }
                throw th;
            }
        }
    }

    static {
        p pVar = new p(0);
        f27287V = pVar;
        pVar.k();
    }

    public p() {
        throw null;
    }

    public p(c cVar) {
        super(cVar);
        this.f27293T = (byte) -1;
        this.f27294U = -1;
        this.f27295b = cVar.f57381a;
    }

    public static c l(p pVar) {
        c cVar = new c();
        cVar.h(pVar);
        return cVar;
    }

    @Override // p109ej.p
    public final void a(p109ej.e eVar) throws IOException {
        getSerializedSize();
        ej.h.d.a aVar = new ej.h.d.a(this);
        if ((this.f27296c & 4096) == 4096) {
            eVar.m(1, this.f27292Q);
        }
        for (int i10 = 0; i10 < this.f27297d.size(); i10++) {
            eVar.o(2, this.f27297d.get(i10));
        }
        if ((this.f27296c & 1) == 1) {
            boolean z10 = this.f27298e;
            eVar.x(3, 0);
            eVar.q(z10 ? 1 : 0);
        }
        if ((this.f27296c & 2) == 2) {
            eVar.m(4, this.f27299f);
        }
        if ((this.f27296c & 4) == 4) {
            eVar.o(5, this.f27300g);
        }
        if ((this.f27296c & 16) == 16) {
            eVar.m(6, this.f27302j);
        }
        if ((this.f27296c & 32) == 32) {
            eVar.m(7, this.f27303k);
        }
        if ((this.f27296c & 8) == 8) {
            eVar.m(8, this.f27301h);
        }
        if ((this.f27296c & 64) == 64) {
            eVar.m(9, this.l);
        }
        if ((this.f27296c & 256) == 256) {
            eVar.o(10, this.f27305y);
        }
        if ((this.f27296c & 512) == 512) {
            eVar.m(11, this.f27289H);
        }
        if ((this.f27296c & 128) == 128) {
            eVar.m(12, this.f27304x);
        }
        if ((this.f27296c & 1024) == 1024) {
            eVar.o(13, this.f27290L);
        }
        if ((this.f27296c & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) == 2048) {
            eVar.m(14, this.f27291M);
        }
        aVar.a(200, eVar);
        eVar.r(this.f27295b);
    }

    @Override // p109ej.q
    public final p109ej.p getDefaultInstanceForType() {
        return f27287V;
    }

    @Override // p109ej.p
    public final int getSerializedSize() {
        int i10 = this.f27294U;
        if (i10 != -1) {
            return i10;
        }
        int iB = (this.f27296c & 4096) == 4096 ? p109ej.e.b(1, this.f27292Q) : 0;
        for (int i11 = 0; i11 < this.f27297d.size(); i11++) {
            iB += p109ej.e.d(2, this.f27297d.get(i11));
        }
        if ((this.f27296c & 1) == 1) {
            iB += p109ej.e.h(3) + 1;
        }
        if ((this.f27296c & 2) == 2) {
            iB += p109ej.e.b(4, this.f27299f);
        }
        if ((this.f27296c & 4) == 4) {
            iB += p109ej.e.d(5, this.f27300g);
        }
        if ((this.f27296c & 16) == 16) {
            iB += p109ej.e.b(6, this.f27302j);
        }
        if ((this.f27296c & 32) == 32) {
            iB += p109ej.e.b(7, this.f27303k);
        }
        if ((this.f27296c & 8) == 8) {
            iB += p109ej.e.b(8, this.f27301h);
        }
        if ((this.f27296c & 64) == 64) {
            iB += p109ej.e.b(9, this.l);
        }
        if ((this.f27296c & 256) == 256) {
            iB += p109ej.e.d(10, this.f27305y);
        }
        if ((this.f27296c & 512) == 512) {
            iB += p109ej.e.b(11, this.f27289H);
        }
        if ((this.f27296c & 128) == 128) {
            iB += p109ej.e.b(12, this.f27304x);
        }
        if ((this.f27296c & 1024) == 1024) {
            iB += p109ej.e.d(13, this.f27290L);
        }
        if ((this.f27296c & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) == 2048) {
            iB += p109ej.e.b(14, this.f27291M);
        }
        int size = this.f27295b.size() + e() + iB;
        this.f27294U = size;
        return size;
    }

    @Override // p109ej.q
    public final boolean isInitialized() {
        byte b10 = this.f27293T;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < this.f27297d.size(); i10++) {
            if (!this.f27297d.get(i10).isInitialized()) {
                this.f27293T = (byte) 0;
                return false;
            }
        }
        if ((this.f27296c & 4) == 4 && !this.f27300g.isInitialized()) {
            this.f27293T = (byte) 0;
            return false;
        }
        if ((this.f27296c & 256) == 256 && !this.f27305y.isInitialized()) {
            this.f27293T = (byte) 0;
            return false;
        }
        if ((this.f27296c & 1024) == 1024 && !this.f27290L.isInitialized()) {
            this.f27293T = (byte) 0;
            return false;
        }
        if (d()) {
            this.f27293T = (byte) 1;
            return true;
        }
        this.f27293T = (byte) 0;
        return false;
    }

    public final void k() {
        this.f27297d = Collections.EMPTY_LIST;
        this.f27298e = false;
        this.f27299f = 0;
        p pVar = f27287V;
        this.f27300g = pVar;
        this.f27301h = 0;
        this.f27302j = 0;
        this.f27303k = 0;
        this.l = 0;
        this.f27304x = 0;
        this.f27305y = pVar;
        this.f27289H = 0;
        this.f27290L = pVar;
        this.f27291M = 0;
        this.f27292Q = 0;
    }

    @Override // p109ej.p
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public final c toBuilder() {
        return l(this);
    }

    @Override // p109ej.p
    public final ej.p.a newBuilderForType() {
        return new c();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends p109ej.h implements p109ej.q {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final b f27306h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final a f27307j = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p109ej.c f27308a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f27309b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public c f27310c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public p f27311d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f27312e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public byte f27313f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f27314g;

        /* JADX INFO: compiled from: MusicApp */
        public static class a extends p109ej.b<b> {
            @Override // p109ej.r
            public final Object a(p109ej.d dVar, p109ej.f fVar) throws p109ej.j {
                return new b(dVar, fVar);
            }
        }

        /* JADX INFO: renamed from: Yi.p$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0307b extends ej.h.b<b, C0307b> implements p109ej.q {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f27315b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public c f27316c = c.INV;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public p f27317d = p.f27287V;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public int f27318e;

            @Override // p109ej.a.AbstractC0676a
            /* JADX INFO: renamed from: b */
            public final /* bridge */ /* synthetic */ p109ej.a.AbstractC0676a d0(p109ej.d dVar, p109ej.f fVar) throws Throwable {
                h(dVar, fVar);
                return this;
            }

            @Override // ej.p.a
            public final p109ej.p build() {
                b bVarF = f();
                if (bVarF.isInitialized()) {
                    return bVarF;
                }
                throw new p109ej.v();
            }

            @Override // ej.h.b
            /* JADX INFO: renamed from: c */
            public final ej.h.b clone() {
                C0307b c0307b = new C0307b();
                c0307b.g(f());
                return c0307b;
            }

            @Override // ej.h.b
            public final Object clone() throws CloneNotSupportedException {
                C0307b c0307b = new C0307b();
                c0307b.g(f());
                return c0307b;
            }

            @Override // p109ej.a.AbstractC0676a, ej.p.a
            public final /* bridge */ /* synthetic */ ej.p.a d0(p109ej.d dVar, p109ej.f fVar) throws Throwable {
                h(dVar, fVar);
                return this;
            }

            @Override // ej.h.b
            public final /* bridge */ /* synthetic */ ej.h.b e(p109ej.h hVar) {
                g((b) hVar);
                return this;
            }

            public final b f() {
                b bVar = new b(this);
                int i10 = this.f27315b;
                int i11 = (i10 & 1) != 1 ? 0 : 1;
                bVar.f27310c = this.f27316c;
                if ((i10 & 2) == 2) {
                    i11 |= 2;
                }
                bVar.f27311d = this.f27317d;
                if ((i10 & 4) == 4) {
                    i11 |= 4;
                }
                bVar.f27312e = this.f27318e;
                bVar.f27309b = i11;
                return bVar;
            }

            public final void g(b bVar) {
                p pVar;
                if (bVar == b.f27306h) {
                    return;
                }
                if ((bVar.f27309b & 1) == 1) {
                    c cVar = bVar.f27310c;
                    cVar.getClass();
                    this.f27315b = 1 | this.f27315b;
                    this.f27316c = cVar;
                }
                if ((bVar.f27309b & 2) == 2) {
                    p pVar2 = bVar.f27311d;
                    if ((this.f27315b & 2) != 2 || (pVar = this.f27317d) == p.f27287V) {
                        this.f27317d = pVar2;
                    } else {
                        c cVarL = p.l(pVar);
                        cVarL.h(pVar2);
                        this.f27317d = cVarL.g();
                    }
                    this.f27315b |= 2;
                }
                if ((bVar.f27309b & 4) == 4) {
                    int i10 = bVar.f27312e;
                    this.f27315b = 4 | this.f27315b;
                    this.f27318e = i10;
                }
                this.f57381a = this.f57381a.e(bVar.f27308a);
            }

            /* JADX WARN: Code duplicated, block: B:14:0x001b  */
            public final void h(p109ej.d dVar, p109ej.f fVar) throws Throwable {
                b bVar = null;
                try {
                    try {
                        b.f27307j.getClass();
                        g(new b(dVar, fVar));
                    } catch (p109ej.j e10) {
                        b bVar2 = (b) e10.f57396a;
                        try {
                            throw e10;
                        } catch (Throwable th2) {
                            th = th2;
                            bVar = bVar2;
                            if (bVar != null) {
                                g(bVar);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (bVar != null) {
                        g(bVar);
                    }
                    throw th;
                }
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public enum c implements ej.i.a {
            IN(0),
            OUT(1),
            INV(2),
            STAR(3);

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

        static {
            b bVar = new b();
            f27306h = bVar;
            bVar.f27310c = c.INV;
            bVar.f27311d = p.f27287V;
            bVar.f27312e = 0;
        }

        public b(C0307b c0307b) {
            this.f27313f = (byte) -1;
            this.f27314g = -1;
            this.f27308a = c0307b.f57381a;
        }

        @Override // p109ej.p
        public final void a(p109ej.e eVar) throws IOException {
            getSerializedSize();
            if ((this.f27309b & 1) == 1) {
                eVar.l(1, this.f27310c.getNumber());
            }
            if ((this.f27309b & 2) == 2) {
                eVar.o(2, this.f27311d);
            }
            if ((this.f27309b & 4) == 4) {
                eVar.m(3, this.f27312e);
            }
            eVar.r(this.f27308a);
        }

        @Override // p109ej.p
        public final int getSerializedSize() {
            int i10 = this.f27314g;
            if (i10 != -1) {
                return i10;
            }
            int iA = (this.f27309b & 1) == 1 ? p109ej.e.a(1, this.f27310c.getNumber()) : 0;
            if ((this.f27309b & 2) == 2) {
                iA += p109ej.e.d(2, this.f27311d);
            }
            if ((this.f27309b & 4) == 4) {
                iA += p109ej.e.b(3, this.f27312e);
            }
            int size = this.f27308a.size() + iA;
            this.f27314g = size;
            return size;
        }

        @Override // p109ej.q
        public final boolean isInitialized() {
            byte b10 = this.f27313f;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            if ((this.f27309b & 2) != 2 || this.f27311d.isInitialized()) {
                this.f27313f = (byte) 1;
                return true;
            }
            this.f27313f = (byte) 0;
            return false;
        }

        @Override // p109ej.p
        public final ej.p.a newBuilderForType() {
            return new C0307b();
        }

        @Override // p109ej.p
        public final ej.p.a toBuilder() {
            C0307b c0307b = new C0307b();
            c0307b.g(this);
            return c0307b;
        }

        public b() {
            this.f27313f = (byte) -1;
            this.f27314g = -1;
            this.f27308a = p109ej.c.f57350a;
        }

        public b(p109ej.d dVar, p109ej.f fVar) throws p109ej.j {
            this.f27313f = (byte) -1;
            this.f27314g = -1;
            this.f27310c = c.INV;
            this.f27311d = p.f27287V;
            boolean z10 = false;
            this.f27312e = 0;
            ej.c.b bVar = new ej.c.b();
            p109ej.e eVarJ = p109ej.e.j(bVar, 1);
            while (!z10) {
                try {
                    try {
                        try {
                            int iN = dVar.n();
                            if (iN != 0) {
                                c cVarL = null;
                                c cVar = null;
                                if (iN == 8) {
                                    int iK = dVar.k();
                                    if (iK == 0) {
                                        cVar = c.IN;
                                    } else if (iK == 1) {
                                        cVar = c.OUT;
                                    } else if (iK == 2) {
                                        cVar = c.INV;
                                    } else if (iK == 3) {
                                        cVar = c.STAR;
                                    }
                                    if (cVar == null) {
                                        eVarJ.v(iN);
                                        eVarJ.v(iK);
                                    } else {
                                        this.f27309b |= 1;
                                        this.f27310c = cVar;
                                    }
                                } else if (iN == 18) {
                                    if ((this.f27309b & 2) == 2) {
                                        p pVar = this.f27311d;
                                        pVar.getClass();
                                        cVarL = p.l(pVar);
                                    }
                                    p pVar2 = (p) dVar.g(p.f27288W, fVar);
                                    this.f27311d = pVar2;
                                    if (cVarL != null) {
                                        cVarL.h(pVar2);
                                        this.f27311d = cVarL.g();
                                    }
                                    this.f27309b |= 2;
                                } else if (iN != 24) {
                                    if (!dVar.q(iN, eVarJ)) {
                                    }
                                } else {
                                    this.f27309b |= 4;
                                    this.f27312e = dVar.k();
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
                        this.f27308a = bVar.c();
                    }
                    throw th2;
                }
            }
            try {
                eVarJ.i();
            } catch (IOException unused2) {
            } finally {
                this.f27308a = bVar.c();
            }
        }
    }

    public p(int i10) {
        this.f27293T = (byte) -1;
        this.f27294U = -1;
        this.f27295b = p109ej.c.f57350a;
    }

    public p(p109ej.d dVar, p109ej.f fVar) throws p109ej.j {
        this.f27293T = (byte) -1;
        this.f27294U = -1;
        k();
        ej.c.b bVar = new ej.c.b();
        p109ej.e eVarJ = p109ej.e.j(bVar, 1);
        boolean z10 = false;
        boolean z11 = false;
        while (!z10) {
            try {
                try {
                    int iN = dVar.n();
                    a aVar = f27288W;
                    c cVarL = null;
                    switch (iN) {
                        case 0:
                            break;
                        case 8:
                            this.f27296c |= 4096;
                            this.f27292Q = dVar.k();
                            continue;
                        case 18:
                            if (!z11) {
                                this.f27297d = new ArrayList();
                                z11 = true;
                            }
                            this.f27297d.add((b) dVar.g(b.f27307j, fVar));
                            continue;
                        case 24:
                            this.f27296c |= 1;
                            this.f27298e = dVar.l() != 0;
                            continue;
                        case 32:
                            this.f27296c |= 2;
                            this.f27299f = dVar.k();
                            continue;
                        case 42:
                            if ((this.f27296c & 4) == 4) {
                                p pVar = this.f27300g;
                                pVar.getClass();
                                cVarL = l(pVar);
                            }
                            p pVar2 = (p) dVar.g(aVar, fVar);
                            this.f27300g = pVar2;
                            if (cVarL != null) {
                                cVarL.h(pVar2);
                                this.f27300g = cVarL.g();
                            }
                            this.f27296c |= 4;
                            continue;
                        case 48:
                            this.f27296c |= 16;
                            this.f27302j = dVar.k();
                            continue;
                        case 56:
                            this.f27296c |= 32;
                            this.f27303k = dVar.k();
                            continue;
                        case 64:
                            this.f27296c |= 8;
                            this.f27301h = dVar.k();
                            continue;
                        case 72:
                            this.f27296c |= 64;
                            this.l = dVar.k();
                            continue;
                        case 82:
                            if ((this.f27296c & 256) == 256) {
                                p pVar3 = this.f27305y;
                                pVar3.getClass();
                                cVarL = l(pVar3);
                            }
                            p pVar4 = (p) dVar.g(aVar, fVar);
                            this.f27305y = pVar4;
                            if (cVarL != null) {
                                cVarL.h(pVar4);
                                this.f27305y = cVarL.g();
                            }
                            this.f27296c |= 256;
                            continue;
                        case 88:
                            this.f27296c |= 512;
                            this.f27289H = dVar.k();
                            continue;
                        case 96:
                            this.f27296c |= 128;
                            this.f27304x = dVar.k();
                            continue;
                        case 106:
                            if ((this.f27296c & 1024) == 1024) {
                                p pVar5 = this.f27290L;
                                pVar5.getClass();
                                cVarL = l(pVar5);
                            }
                            p pVar6 = (p) dVar.g(aVar, fVar);
                            this.f27290L = pVar6;
                            if (cVarL != null) {
                                cVarL.h(pVar6);
                                this.f27290L = cVarL.g();
                            }
                            this.f27296c |= 1024;
                            continue;
                        case 112:
                            this.f27296c |= C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                            this.f27291M = dVar.k();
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
                if (z11) {
                    this.f27297d = Collections.unmodifiableList(this.f27297d);
                }
                try {
                    eVarJ.i();
                } catch (IOException unused) {
                } finally {
                    this.f27295b = bVar.c();
                }
                h();
                throw th2;
            }
        }
        if (z11) {
            this.f27297d = Collections.unmodifiableList(this.f27297d);
        }
        try {
            eVarJ.i();
        } catch (IOException unused2) {
        } finally {
            this.f27295b = bVar.c();
        }
        h();
    }
}
