package Yi;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s extends p109ej.h implements p109ej.q {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final s f27375g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f27376h = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p109ej.c f27377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f27378b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List<p> f27379c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f27380d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte f27381e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f27382f;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends p109ej.b<s> {
        @Override // p109ej.r
        public final Object a(p109ej.d dVar, p109ej.f fVar) throws p109ej.j {
            return new s(dVar, fVar);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends ej.h.b<s, b> implements p109ej.q {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f27383b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public List<p> f27384c = Collections.EMPTY_LIST;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f27385d = -1;

        @Override // p109ej.a.AbstractC0676a
        /* JADX INFO: renamed from: b */
        public final /* bridge */ /* synthetic */ p109ej.a.AbstractC0676a d0(p109ej.d dVar, p109ej.f fVar) throws Throwable {
            h(dVar, fVar);
            return this;
        }

        @Override // ej.p.a
        public final p109ej.p build() {
            s sVarF = f();
            if (sVarF.isInitialized()) {
                return sVarF;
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
            g((s) hVar);
            return this;
        }

        public final s f() {
            s sVar = new s(this);
            int i10 = this.f27383b;
            if ((i10 & 1) == 1) {
                this.f27384c = Collections.unmodifiableList(this.f27384c);
                this.f27383b &= -2;
            }
            sVar.f27379c = this.f27384c;
            int i11 = (i10 & 2) != 2 ? 0 : 1;
            sVar.f27380d = this.f27385d;
            sVar.f27378b = i11;
            return sVar;
        }

        public final void g(s sVar) {
            if (sVar == s.f27375g) {
                return;
            }
            if (!sVar.f27379c.isEmpty()) {
                if (this.f27384c.isEmpty()) {
                    this.f27384c = sVar.f27379c;
                    this.f27383b &= -2;
                } else {
                    if ((this.f27383b & 1) != 1) {
                        this.f27384c = new ArrayList(this.f27384c);
                        this.f27383b |= 1;
                    }
                    this.f27384c.addAll(sVar.f27379c);
                }
            }
            if ((sVar.f27378b & 1) == 1) {
                int i10 = sVar.f27380d;
                this.f27383b |= 2;
                this.f27385d = i10;
            }
            this.f57381a = this.f57381a.e(sVar.f27377a);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x001b  */
        public final void h(p109ej.d dVar, p109ej.f fVar) throws Throwable {
            s sVar = null;
            try {
                try {
                    s.f27376h.getClass();
                    g(new s(dVar, fVar));
                } catch (p109ej.j e10) {
                    s sVar2 = (s) e10.f57396a;
                    try {
                        throw e10;
                    } catch (Throwable th2) {
                        th = th2;
                        sVar = sVar2;
                        if (sVar != null) {
                            g(sVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (sVar != null) {
                    g(sVar);
                }
                throw th;
            }
        }
    }

    static {
        s sVar = new s();
        f27375g = sVar;
        sVar.f27379c = Collections.EMPTY_LIST;
        sVar.f27380d = -1;
    }

    public s(b bVar) {
        this.f27381e = (byte) -1;
        this.f27382f = -1;
        this.f27377a = bVar.f57381a;
    }

    public static b d(s sVar) {
        b bVar = new b();
        bVar.g(sVar);
        return bVar;
    }

    @Override // p109ej.p
    public final void a(p109ej.e eVar) throws IOException {
        getSerializedSize();
        for (int i10 = 0; i10 < this.f27379c.size(); i10++) {
            eVar.o(1, this.f27379c.get(i10));
        }
        if ((this.f27378b & 1) == 1) {
            eVar.m(2, this.f27380d);
        }
        eVar.r(this.f27377a);
    }

    public final b e() {
        return d(this);
    }

    @Override // p109ej.p
    public final int getSerializedSize() {
        int i10 = this.f27382f;
        if (i10 != -1) {
            return i10;
        }
        int iB = 0;
        for (int i11 = 0; i11 < this.f27379c.size(); i11++) {
            iB += p109ej.e.d(1, this.f27379c.get(i11));
        }
        if ((this.f27378b & 1) == 1) {
            iB += p109ej.e.b(2, this.f27380d);
        }
        int size = this.f27377a.size() + iB;
        this.f27382f = size;
        return size;
    }

    @Override // p109ej.q
    public final boolean isInitialized() {
        byte b10 = this.f27381e;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < this.f27379c.size(); i10++) {
            if (!this.f27379c.get(i10).isInitialized()) {
                this.f27381e = (byte) 0;
                return false;
            }
        }
        this.f27381e = (byte) 1;
        return true;
    }

    @Override // p109ej.p
    public final ej.p.a newBuilderForType() {
        return new b();
    }

    @Override // p109ej.p
    public final ej.p.a toBuilder() {
        return d(this);
    }

    public s() {
        this.f27381e = (byte) -1;
        this.f27382f = -1;
        this.f27377a = p109ej.c.f57350a;
    }

    public s(p109ej.d dVar, p109ej.f fVar) throws p109ej.j {
        this.f27381e = (byte) -1;
        this.f27382f = -1;
        this.f27379c = Collections.EMPTY_LIST;
        this.f27380d = -1;
        ej.c.b bVar = new ej.c.b();
        p109ej.e eVarJ = p109ej.e.j(bVar, 1);
        boolean z10 = false;
        boolean z11 = false;
        while (!z10) {
            try {
                try {
                    int iN = dVar.n();
                    if (iN != 0) {
                        if (iN == 10) {
                            if (!z11) {
                                this.f27379c = new ArrayList();
                                z11 = true;
                            }
                            this.f27379c.add((p) dVar.g(p.f27288W, fVar));
                        } else if (iN != 16) {
                            if (!dVar.q(iN, eVarJ)) {
                            }
                        } else {
                            this.f27378b |= 1;
                            this.f27380d = dVar.k();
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
                    this.f27379c = Collections.unmodifiableList(this.f27379c);
                }
                try {
                    eVarJ.i();
                } catch (IOException unused) {
                } finally {
                    this.f27377a = bVar.c();
                }
                throw th2;
            }
        }
        if (z11) {
            this.f27379c = Collections.unmodifiableList(this.f27379c);
        }
        try {
            eVarJ.i();
        } catch (IOException unused2) {
        } finally {
            this.f27377a = bVar.c();
        }
    }
}
