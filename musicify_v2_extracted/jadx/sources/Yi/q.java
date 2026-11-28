package Yi;

import com.apple.android.music.playback.BR;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q extends ej.h.d<q> {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final q f27333L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final a f27334M = new a();

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f27335H;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p109ej.c f27336b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f27337c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f27338d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f27339e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List<r> f27340f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p f27341g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f27342h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public p f27343j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f27344k;
    public List<Yi.a> l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public List<Integer> f27345x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public byte f27346y;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends p109ej.b<q> {
        @Override // p109ej.r
        public final Object a(p109ej.d dVar, p109ej.f fVar) throws p109ej.j {
            return new q(dVar, fVar);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends ej.h.c<q, b> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f27347d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f27348e = 6;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f27349f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public List<r> f27350g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public p f27351h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f27352j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public p f27353k;
        public int l;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public List<Yi.a> f27354x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public List<Integer> f27355y;

        public b() {
            List list = Collections.EMPTY_LIST;
            this.f27350g = list;
            p pVar = p.f27287V;
            this.f27351h = pVar;
            this.f27353k = pVar;
            this.f27354x = list;
            this.f27355y = list;
        }

        @Override // p109ej.a.AbstractC0676a
        /* JADX INFO: renamed from: b */
        public final /* bridge */ /* synthetic */ p109ej.a.AbstractC0676a d0(p109ej.d dVar, p109ej.f fVar) throws Throwable {
            i(dVar, fVar);
            return this;
        }

        @Override // ej.p.a
        public final p109ej.p build() {
            q qVarG = g();
            if (qVarG.isInitialized()) {
                return qVarG;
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
            h((q) hVar);
            return this;
        }

        public final q g() {
            q qVar = new q(this);
            int i10 = this.f27347d;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            qVar.f27338d = this.f27348e;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            qVar.f27339e = this.f27349f;
            if ((i10 & 4) == 4) {
                this.f27350g = Collections.unmodifiableList(this.f27350g);
                this.f27347d &= -5;
            }
            qVar.f27340f = this.f27350g;
            if ((i10 & 8) == 8) {
                i11 |= 4;
            }
            qVar.f27341g = this.f27351h;
            if ((i10 & 16) == 16) {
                i11 |= 8;
            }
            qVar.f27342h = this.f27352j;
            if ((i10 & 32) == 32) {
                i11 |= 16;
            }
            qVar.f27343j = this.f27353k;
            if ((i10 & 64) == 64) {
                i11 |= 32;
            }
            qVar.f27344k = this.l;
            if ((this.f27347d & 128) == 128) {
                this.f27354x = Collections.unmodifiableList(this.f27354x);
                this.f27347d &= -129;
            }
            qVar.l = this.f27354x;
            if ((this.f27347d & 256) == 256) {
                this.f27355y = Collections.unmodifiableList(this.f27355y);
                this.f27347d &= -257;
            }
            qVar.f27345x = this.f27355y;
            qVar.f27337c = i11;
            return qVar;
        }

        public final void h(q qVar) {
            p pVar;
            p pVar2;
            if (qVar == q.f27333L) {
                return;
            }
            int i10 = qVar.f27337c;
            if ((i10 & 1) == 1) {
                int i11 = qVar.f27338d;
                this.f27347d = 1 | this.f27347d;
                this.f27348e = i11;
            }
            if ((i10 & 2) == 2) {
                int i12 = qVar.f27339e;
                this.f27347d = 2 | this.f27347d;
                this.f27349f = i12;
            }
            if (!qVar.f27340f.isEmpty()) {
                if (this.f27350g.isEmpty()) {
                    this.f27350g = qVar.f27340f;
                    this.f27347d &= -5;
                } else {
                    if ((this.f27347d & 4) != 4) {
                        this.f27350g = new ArrayList(this.f27350g);
                        this.f27347d |= 4;
                    }
                    this.f27350g.addAll(qVar.f27340f);
                }
            }
            if ((qVar.f27337c & 4) == 4) {
                p pVar3 = qVar.f27341g;
                if ((this.f27347d & 8) != 8 || (pVar2 = this.f27351h) == p.f27287V) {
                    this.f27351h = pVar3;
                } else {
                    p.c cVarL = p.l(pVar2);
                    cVarL.h(pVar3);
                    this.f27351h = cVarL.g();
                }
                this.f27347d |= 8;
            }
            int i13 = qVar.f27337c;
            if ((i13 & 8) == 8) {
                int i14 = qVar.f27342h;
                this.f27347d |= 16;
                this.f27352j = i14;
            }
            if ((i13 & 16) == 16) {
                p pVar4 = qVar.f27343j;
                if ((this.f27347d & 32) != 32 || (pVar = this.f27353k) == p.f27287V) {
                    this.f27353k = pVar4;
                } else {
                    p.c cVarL2 = p.l(pVar);
                    cVarL2.h(pVar4);
                    this.f27353k = cVarL2.g();
                }
                this.f27347d |= 32;
            }
            if ((qVar.f27337c & 32) == 32) {
                int i15 = qVar.f27344k;
                this.f27347d |= 64;
                this.l = i15;
            }
            if (!qVar.l.isEmpty()) {
                if (this.f27354x.isEmpty()) {
                    this.f27354x = qVar.l;
                    this.f27347d &= -129;
                } else {
                    if ((this.f27347d & 128) != 128) {
                        this.f27354x = new ArrayList(this.f27354x);
                        this.f27347d |= 128;
                    }
                    this.f27354x.addAll(qVar.l);
                }
            }
            if (!qVar.f27345x.isEmpty()) {
                if (this.f27355y.isEmpty()) {
                    this.f27355y = qVar.f27345x;
                    this.f27347d &= -257;
                } else {
                    if ((this.f27347d & 256) != 256) {
                        this.f27355y = new ArrayList(this.f27355y);
                        this.f27347d |= 256;
                    }
                    this.f27355y.addAll(qVar.f27345x);
                }
            }
            f(qVar);
            this.f57381a = this.f57381a.e(qVar.f27336b);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x001b  */
        public final void i(p109ej.d dVar, p109ej.f fVar) throws Throwable {
            q qVar = null;
            try {
                try {
                    q.f27334M.getClass();
                    h(new q(dVar, fVar));
                } catch (p109ej.j e10) {
                    q qVar2 = (q) e10.f57396a;
                    try {
                        throw e10;
                    } catch (Throwable th2) {
                        th = th2;
                        qVar = qVar2;
                        if (qVar != null) {
                            h(qVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (qVar != null) {
                    h(qVar);
                }
                throw th;
            }
        }
    }

    static {
        q qVar = new q(0);
        f27333L = qVar;
        qVar.f27338d = 6;
        qVar.f27339e = 0;
        List list = Collections.EMPTY_LIST;
        qVar.f27340f = list;
        p pVar = p.f27287V;
        qVar.f27341g = pVar;
        qVar.f27342h = 0;
        qVar.f27343j = pVar;
        qVar.f27344k = 0;
        qVar.l = list;
        qVar.f27345x = list;
    }

    public q() {
        throw null;
    }

    public q(b bVar) {
        super(bVar);
        this.f27346y = (byte) -1;
        this.f27335H = -1;
        this.f27336b = bVar.f57381a;
    }

    @Override // p109ej.p
    public final void a(p109ej.e eVar) throws IOException {
        getSerializedSize();
        ej.h.d.a aVar = new ej.h.d.a(this);
        if ((this.f27337c & 1) == 1) {
            eVar.m(1, this.f27338d);
        }
        if ((this.f27337c & 2) == 2) {
            eVar.m(2, this.f27339e);
        }
        for (int i10 = 0; i10 < this.f27340f.size(); i10++) {
            eVar.o(3, this.f27340f.get(i10));
        }
        if ((this.f27337c & 4) == 4) {
            eVar.o(4, this.f27341g);
        }
        if ((this.f27337c & 8) == 8) {
            eVar.m(5, this.f27342h);
        }
        if ((this.f27337c & 16) == 16) {
            eVar.o(6, this.f27343j);
        }
        if ((this.f27337c & 32) == 32) {
            eVar.m(7, this.f27344k);
        }
        for (int i11 = 0; i11 < this.l.size(); i11++) {
            eVar.o(8, this.l.get(i11));
        }
        for (int i12 = 0; i12 < this.f27345x.size(); i12++) {
            eVar.m(31, this.f27345x.get(i12).intValue());
        }
        aVar.a(200, eVar);
        eVar.r(this.f27336b);
    }

    @Override // p109ej.q
    public final p109ej.p getDefaultInstanceForType() {
        return f27333L;
    }

    @Override // p109ej.p
    public final int getSerializedSize() {
        int i10 = this.f27335H;
        if (i10 != -1) {
            return i10;
        }
        int iB = (this.f27337c & 1) == 1 ? p109ej.e.b(1, this.f27338d) : 0;
        if ((this.f27337c & 2) == 2) {
            iB += p109ej.e.b(2, this.f27339e);
        }
        for (int i11 = 0; i11 < this.f27340f.size(); i11++) {
            iB += p109ej.e.d(3, this.f27340f.get(i11));
        }
        if ((this.f27337c & 4) == 4) {
            iB += p109ej.e.d(4, this.f27341g);
        }
        if ((this.f27337c & 8) == 8) {
            iB += p109ej.e.b(5, this.f27342h);
        }
        if ((this.f27337c & 16) == 16) {
            iB += p109ej.e.d(6, this.f27343j);
        }
        if ((this.f27337c & 32) == 32) {
            iB += p109ej.e.b(7, this.f27344k);
        }
        for (int i12 = 0; i12 < this.l.size(); i12++) {
            iB += p109ej.e.d(8, this.l.get(i12));
        }
        int iC = 0;
        for (int i13 = 0; i13 < this.f27345x.size(); i13++) {
            iC += p109ej.e.c(this.f27345x.get(i13).intValue());
        }
        int size = this.f27336b.size() + e() + (this.f27345x.size() * 2) + iB + iC;
        this.f27335H = size;
        return size;
    }

    @Override // p109ej.q
    public final boolean isInitialized() {
        byte b10 = this.f27346y;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if ((this.f27337c & 2) != 2) {
            this.f27346y = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < this.f27340f.size(); i10++) {
            if (!this.f27340f.get(i10).isInitialized()) {
                this.f27346y = (byte) 0;
                return false;
            }
        }
        if ((this.f27337c & 4) == 4 && !this.f27341g.isInitialized()) {
            this.f27346y = (byte) 0;
            return false;
        }
        if ((this.f27337c & 16) == 16 && !this.f27343j.isInitialized()) {
            this.f27346y = (byte) 0;
            return false;
        }
        for (int i11 = 0; i11 < this.l.size(); i11++) {
            if (!this.l.get(i11).isInitialized()) {
                this.f27346y = (byte) 0;
                return false;
            }
        }
        if (d()) {
            this.f27346y = (byte) 1;
            return true;
        }
        this.f27346y = (byte) 0;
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

    public q(int i10) {
        this.f27346y = (byte) -1;
        this.f27335H = -1;
        this.f27336b = p109ej.c.f57350a;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public q(p109ej.d dVar, p109ej.f fVar) throws p109ej.j {
        this.f27346y = (byte) -1;
        this.f27335H = -1;
        this.f27338d = 6;
        boolean z10 = false;
        this.f27339e = 0;
        List list = Collections.EMPTY_LIST;
        this.f27340f = list;
        p pVar = p.f27287V;
        this.f27341g = pVar;
        this.f27342h = 0;
        this.f27343j = pVar;
        this.f27344k = 0;
        this.l = list;
        this.f27345x = list;
        ej.c.b bVar = new ej.c.b();
        p109ej.e eVarJ = p109ej.e.j(bVar, 1);
        int i10 = 0;
        while (!z10) {
            try {
                try {
                    try {
                        int iN = dVar.n();
                        p.c cVarL = null;
                        switch (iN) {
                            case 0:
                                break;
                            case 8:
                                this.f27337c |= 1;
                                this.f27338d = dVar.k();
                                continue;
                            case 16:
                                this.f27337c |= 2;
                                this.f27339e = dVar.k();
                                continue;
                            case 26:
                                if ((i10 & 4) != 4) {
                                    this.f27340f = new ArrayList();
                                    i10 |= 4;
                                }
                                this.f27340f.add((r) dVar.g(r.f27356H, fVar));
                                continue;
                            case 34:
                                if ((this.f27337c & 4) == 4) {
                                    p pVar2 = this.f27341g;
                                    pVar2.getClass();
                                    cVarL = p.l(pVar2);
                                }
                                p pVar3 = (p) dVar.g(p.f27288W, fVar);
                                this.f27341g = pVar3;
                                if (cVarL != null) {
                                    cVarL.h(pVar3);
                                    this.f27341g = cVarL.g();
                                }
                                this.f27337c |= 4;
                                continue;
                            case 40:
                                this.f27337c |= 8;
                                this.f27342h = dVar.k();
                                continue;
                            case 50:
                                if ((this.f27337c & 16) == 16) {
                                    p pVar4 = this.f27343j;
                                    pVar4.getClass();
                                    cVarL = p.l(pVar4);
                                }
                                p pVar5 = (p) dVar.g(p.f27288W, fVar);
                                this.f27343j = pVar5;
                                if (cVarL != null) {
                                    cVarL.h(pVar5);
                                    this.f27343j = cVarL.g();
                                }
                                this.f27337c |= 16;
                                continue;
                            case 56:
                                this.f27337c |= 32;
                                this.f27344k = dVar.k();
                                continue;
                            case 66:
                                if ((i10 & 128) != 128) {
                                    this.l = new ArrayList();
                                    i10 |= 128;
                                }
                                this.l.add((Yi.a) dVar.g(Yi.a.f26988h, fVar));
                                continue;
                            case BR.isProfileEditMode /* 248 */:
                                if ((i10 & 256) != 256) {
                                    this.f27345x = new ArrayList();
                                    i10 |= 256;
                                }
                                this.f27345x.add(Integer.valueOf(dVar.k()));
                                continue;
                            case BR.isSeeAllInvisible /* 250 */:
                                int iD = dVar.d(dVar.k());
                                if ((i10 & 256) != 256 && dVar.b() > 0) {
                                    this.f27345x = new ArrayList();
                                    i10 |= 256;
                                }
                                while (dVar.b() > 0) {
                                    this.f27345x.add(Integer.valueOf(dVar.k()));
                                }
                                dVar.c(iD);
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
                if ((i10 & 4) == 4) {
                    this.f27340f = Collections.unmodifiableList(this.f27340f);
                }
                if ((i10 & 128) == 128) {
                    this.l = Collections.unmodifiableList(this.l);
                }
                if ((i10 & 256) == 256) {
                    this.f27345x = Collections.unmodifiableList(this.f27345x);
                }
                try {
                    eVarJ.i();
                } catch (IOException unused) {
                } finally {
                    this.f27336b = bVar.c();
                }
                h();
                throw th2;
            }
        }
        if ((i10 & 4) == 4) {
            this.f27340f = Collections.unmodifiableList(this.f27340f);
        }
        if ((i10 & 128) == 128) {
            this.l = Collections.unmodifiableList(this.l);
        }
        if ((i10 & 256) == 256) {
            this.f27345x = Collections.unmodifiableList(this.f27345x);
        }
        try {
            eVarJ.i();
        } catch (IOException unused2) {
        } finally {
            this.f27336b = bVar.c();
        }
        h();
    }
}
