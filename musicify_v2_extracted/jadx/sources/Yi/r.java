package Yi;

import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r extends ej.h.d<r> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final a f27356H = new a();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final r f27357y;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p109ej.c f27358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f27359c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f27360d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f27361e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f27362f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f27363g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List<p> f27364h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public List<Integer> f27365j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f27366k;
    public byte l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f27367x;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends p109ej.b<r> {
        @Override // p109ej.r
        public final Object a(p109ej.d dVar, p109ej.f fVar) throws p109ej.j {
            return new r(dVar, fVar);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends ej.h.c<r, b> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f27368d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f27369e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f27370f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f27371g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public c f27372h = c.INV;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public List<p> f27373j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public List<Integer> f27374k;

        public b() {
            List list = Collections.EMPTY_LIST;
            this.f27373j = list;
            this.f27374k = list;
        }

        @Override // p109ej.a.AbstractC0676a
        /* JADX INFO: renamed from: b */
        public final /* bridge */ /* synthetic */ p109ej.a.AbstractC0676a d0(p109ej.d dVar, p109ej.f fVar) throws Throwable {
            i(dVar, fVar);
            return this;
        }

        @Override // ej.p.a
        public final p109ej.p build() {
            r rVarG = g();
            if (rVarG.isInitialized()) {
                return rVarG;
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
            h((r) hVar);
            return this;
        }

        public final r g() {
            r rVar = new r(this);
            int i10 = this.f27368d;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            rVar.f27360d = this.f27369e;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            rVar.f27361e = this.f27370f;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            rVar.f27362f = this.f27371g;
            if ((i10 & 8) == 8) {
                i11 |= 8;
            }
            rVar.f27363g = this.f27372h;
            if ((i10 & 16) == 16) {
                this.f27373j = Collections.unmodifiableList(this.f27373j);
                this.f27368d &= -17;
            }
            rVar.f27364h = this.f27373j;
            if ((this.f27368d & 32) == 32) {
                this.f27374k = Collections.unmodifiableList(this.f27374k);
                this.f27368d &= -33;
            }
            rVar.f27365j = this.f27374k;
            rVar.f27359c = i11;
            return rVar;
        }

        public final void h(r rVar) {
            if (rVar == r.f27357y) {
                return;
            }
            int i10 = rVar.f27359c;
            if ((i10 & 1) == 1) {
                int i11 = rVar.f27360d;
                this.f27368d = 1 | this.f27368d;
                this.f27369e = i11;
            }
            if ((i10 & 2) == 2) {
                int i12 = rVar.f27361e;
                this.f27368d = 2 | this.f27368d;
                this.f27370f = i12;
            }
            if ((i10 & 4) == 4) {
                boolean z10 = rVar.f27362f;
                this.f27368d = 4 | this.f27368d;
                this.f27371g = z10;
            }
            if ((i10 & 8) == 8) {
                c cVar = rVar.f27363g;
                cVar.getClass();
                this.f27368d = 8 | this.f27368d;
                this.f27372h = cVar;
            }
            if (!rVar.f27364h.isEmpty()) {
                if (this.f27373j.isEmpty()) {
                    this.f27373j = rVar.f27364h;
                    this.f27368d &= -17;
                } else {
                    if ((this.f27368d & 16) != 16) {
                        this.f27373j = new ArrayList(this.f27373j);
                        this.f27368d |= 16;
                    }
                    this.f27373j.addAll(rVar.f27364h);
                }
            }
            if (!rVar.f27365j.isEmpty()) {
                if (this.f27374k.isEmpty()) {
                    this.f27374k = rVar.f27365j;
                    this.f27368d &= -33;
                } else {
                    if ((this.f27368d & 32) != 32) {
                        this.f27374k = new ArrayList(this.f27374k);
                        this.f27368d |= 32;
                    }
                    this.f27374k.addAll(rVar.f27365j);
                }
            }
            f(rVar);
            this.f57381a = this.f57381a.e(rVar.f27358b);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x001b  */
        public final void i(p109ej.d dVar, p109ej.f fVar) throws Throwable {
            r rVar = null;
            try {
                try {
                    r.f27356H.getClass();
                    h(new r(dVar, fVar));
                } catch (p109ej.j e10) {
                    r rVar2 = (r) e10.f57396a;
                    try {
                        throw e10;
                    } catch (Throwable th2) {
                        th = th2;
                        rVar = rVar2;
                        if (rVar != null) {
                            h(rVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (rVar != null) {
                    h(rVar);
                }
                throw th;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public enum c implements ej.i.a {
        IN(0),
        OUT(1),
        INV(2);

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
        r rVar = new r(0);
        f27357y = rVar;
        rVar.f27360d = 0;
        rVar.f27361e = 0;
        rVar.f27362f = false;
        rVar.f27363g = c.INV;
        List list = Collections.EMPTY_LIST;
        rVar.f27364h = list;
        rVar.f27365j = list;
    }

    public r() {
        throw null;
    }

    public r(b bVar) {
        super(bVar);
        this.f27366k = -1;
        this.l = (byte) -1;
        this.f27367x = -1;
        this.f27358b = bVar.f57381a;
    }

    @Override // p109ej.p
    public final void a(p109ej.e eVar) throws IOException {
        getSerializedSize();
        ej.h.d.a aVar = new ej.h.d.a(this);
        if ((this.f27359c & 1) == 1) {
            eVar.m(1, this.f27360d);
        }
        if ((this.f27359c & 2) == 2) {
            eVar.m(2, this.f27361e);
        }
        if ((this.f27359c & 4) == 4) {
            boolean z10 = this.f27362f;
            eVar.x(3, 0);
            eVar.q(z10 ? 1 : 0);
        }
        if ((this.f27359c & 8) == 8) {
            eVar.l(4, this.f27363g.getNumber());
        }
        for (int i10 = 0; i10 < this.f27364h.size(); i10++) {
            eVar.o(5, this.f27364h.get(i10));
        }
        if (this.f27365j.size() > 0) {
            eVar.v(50);
            eVar.v(this.f27366k);
        }
        for (int i11 = 0; i11 < this.f27365j.size(); i11++) {
            eVar.n(this.f27365j.get(i11).intValue());
        }
        aVar.a(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, eVar);
        eVar.r(this.f27358b);
    }

    @Override // p109ej.q
    public final p109ej.p getDefaultInstanceForType() {
        return f27357y;
    }

    @Override // p109ej.p
    public final int getSerializedSize() {
        int i10 = this.f27367x;
        if (i10 != -1) {
            return i10;
        }
        int iB = (this.f27359c & 1) == 1 ? p109ej.e.b(1, this.f27360d) : 0;
        if ((this.f27359c & 2) == 2) {
            iB += p109ej.e.b(2, this.f27361e);
        }
        if ((this.f27359c & 4) == 4) {
            iB += p109ej.e.h(3) + 1;
        }
        if ((this.f27359c & 8) == 8) {
            iB += p109ej.e.a(4, this.f27363g.getNumber());
        }
        for (int i11 = 0; i11 < this.f27364h.size(); i11++) {
            iB += p109ej.e.d(5, this.f27364h.get(i11));
        }
        int iC = 0;
        for (int i12 = 0; i12 < this.f27365j.size(); i12++) {
            iC += p109ej.e.c(this.f27365j.get(i12).intValue());
        }
        int iC2 = iB + iC;
        if (!this.f27365j.isEmpty()) {
            iC2 = iC2 + 1 + p109ej.e.c(iC);
        }
        this.f27366k = iC;
        int size = this.f27358b.size() + e() + iC2;
        this.f27367x = size;
        return size;
    }

    @Override // p109ej.q
    public final boolean isInitialized() {
        byte b10 = this.l;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        int i10 = this.f27359c;
        if ((i10 & 1) != 1) {
            this.l = (byte) 0;
            return false;
        }
        if ((i10 & 2) != 2) {
            this.l = (byte) 0;
            return false;
        }
        for (int i11 = 0; i11 < this.f27364h.size(); i11++) {
            if (!this.f27364h.get(i11).isInitialized()) {
                this.l = (byte) 0;
                return false;
            }
        }
        if (d()) {
            this.l = (byte) 1;
            return true;
        }
        this.l = (byte) 0;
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

    public r(int i10) {
        this.f27366k = -1;
        this.l = (byte) -1;
        this.f27367x = -1;
        this.f27358b = p109ej.c.f57350a;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public r(p109ej.d dVar, p109ej.f fVar) throws p109ej.j {
        c cVar;
        this.f27366k = -1;
        this.l = (byte) -1;
        this.f27367x = -1;
        this.f27360d = 0;
        this.f27361e = 0;
        this.f27362f = false;
        this.f27363g = c.INV;
        List list = Collections.EMPTY_LIST;
        this.f27364h = list;
        this.f27365j = list;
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
                            this.f27359c |= 1;
                            this.f27360d = dVar.k();
                        } else if (iN == 16) {
                            this.f27359c |= 2;
                            this.f27361e = dVar.k();
                        } else if (iN == 24) {
                            this.f27359c |= 4;
                            this.f27362f = dVar.l() != 0;
                        } else if (iN == 32) {
                            int iK = dVar.k();
                            if (iK == 0) {
                                cVar = c.IN;
                            } else if (iK != 1) {
                                cVar = iK != 2 ? null : c.INV;
                            } else {
                                cVar = c.OUT;
                            }
                            if (cVar == null) {
                                eVarJ.v(iN);
                                eVarJ.v(iK);
                            } else {
                                this.f27359c |= 8;
                                this.f27363g = cVar;
                            }
                        } else if (iN == 42) {
                            if ((i10 & 16) != 16) {
                                this.f27364h = new ArrayList();
                                i10 |= 16;
                            }
                            this.f27364h.add((p) dVar.g(p.f27288W, fVar));
                        } else if (iN == 48) {
                            if ((i10 & 32) != 32) {
                                this.f27365j = new ArrayList();
                                i10 |= 32;
                            }
                            this.f27365j.add(Integer.valueOf(dVar.k()));
                        } else if (iN != 50) {
                            if (!i(dVar, eVarJ, fVar, iN)) {
                            }
                        } else {
                            int iD = dVar.d(dVar.k());
                            if ((i10 & 32) != 32 && dVar.b() > 0) {
                                this.f27365j = new ArrayList();
                                i10 |= 32;
                            }
                            while (dVar.b() > 0) {
                                this.f27365j.add(Integer.valueOf(dVar.k()));
                            }
                            dVar.c(iD);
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
                if ((i10 & 16) == 16) {
                    this.f27364h = Collections.unmodifiableList(this.f27364h);
                }
                if ((i10 & 32) == 32) {
                    this.f27365j = Collections.unmodifiableList(this.f27365j);
                }
                try {
                    eVarJ.i();
                } catch (IOException unused) {
                } finally {
                    this.f27358b = bVar.c();
                }
                h();
                throw th2;
            }
        }
        if ((i10 & 16) == 16) {
            this.f27364h = Collections.unmodifiableList(this.f27364h);
        }
        if ((i10 & 32) == 32) {
            this.f27365j = Collections.unmodifiableList(this.f27365j);
        }
        try {
            eVarJ.i();
        } catch (IOException unused2) {
        } finally {
            this.f27358b = bVar.c();
        }
        h();
    }
}
