package Yi;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n extends p109ej.h implements p109ej.q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final n f27258e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f27259f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p109ej.c f27260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List<c> f27261b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte f27262c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f27263d;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends p109ej.b<n> {
        @Override // p109ej.r
        public final Object a(p109ej.d dVar, p109ej.f fVar) throws p109ej.j {
            return new n(dVar, fVar);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends ej.h.b<n, b> implements p109ej.q {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f27264b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public List<c> f27265c = Collections.EMPTY_LIST;

        @Override // p109ej.a.AbstractC0676a
        /* JADX INFO: renamed from: b */
        public final /* bridge */ /* synthetic */ p109ej.a.AbstractC0676a d0(p109ej.d dVar, p109ej.f fVar) throws Throwable {
            h(dVar, fVar);
            return this;
        }

        @Override // ej.p.a
        public final p109ej.p build() {
            n nVarF = f();
            if (nVarF.isInitialized()) {
                return nVarF;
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
            g((n) hVar);
            return this;
        }

        public final n f() {
            n nVar = new n(this);
            if ((this.f27264b & 1) == 1) {
                this.f27265c = Collections.unmodifiableList(this.f27265c);
                this.f27264b &= -2;
            }
            nVar.f27261b = this.f27265c;
            return nVar;
        }

        public final void g(n nVar) {
            if (nVar == n.f27258e) {
                return;
            }
            if (!nVar.f27261b.isEmpty()) {
                if (this.f27265c.isEmpty()) {
                    this.f27265c = nVar.f27261b;
                    this.f27264b &= -2;
                } else {
                    if ((this.f27264b & 1) != 1) {
                        this.f27265c = new ArrayList(this.f27265c);
                        this.f27264b |= 1;
                    }
                    this.f27265c.addAll(nVar.f27261b);
                }
            }
            this.f57381a = this.f57381a.e(nVar.f27260a);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x001b  */
        public final void h(p109ej.d dVar, p109ej.f fVar) throws Throwable {
            n nVar = null;
            try {
                try {
                    n.f27259f.getClass();
                    g(new n(dVar, fVar));
                } catch (p109ej.j e10) {
                    n nVar2 = (n) e10.f57396a;
                    try {
                        throw e10;
                    } catch (Throwable th2) {
                        th = th2;
                        nVar = nVar2;
                        if (nVar != null) {
                            g(nVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (nVar != null) {
                    g(nVar);
                }
                throw th;
            }
        }
    }

    static {
        n nVar = new n();
        f27258e = nVar;
        nVar.f27261b = Collections.EMPTY_LIST;
    }

    public n(b bVar) {
        this.f27262c = (byte) -1;
        this.f27263d = -1;
        this.f27260a = bVar.f57381a;
    }

    @Override // p109ej.p
    public final void a(p109ej.e eVar) throws IOException {
        getSerializedSize();
        for (int i10 = 0; i10 < this.f27261b.size(); i10++) {
            eVar.o(1, this.f27261b.get(i10));
        }
        eVar.r(this.f27260a);
    }

    @Override // p109ej.p
    public final int getSerializedSize() {
        int i10 = this.f27263d;
        if (i10 != -1) {
            return i10;
        }
        int iD = 0;
        for (int i11 = 0; i11 < this.f27261b.size(); i11++) {
            iD += p109ej.e.d(1, this.f27261b.get(i11));
        }
        int size = this.f27260a.size() + iD;
        this.f27263d = size;
        return size;
    }

    @Override // p109ej.q
    public final boolean isInitialized() {
        byte b10 = this.f27262c;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < this.f27261b.size(); i10++) {
            if (!this.f27261b.get(i10).isInitialized()) {
                this.f27262c = (byte) 0;
                return false;
            }
        }
        this.f27262c = (byte) 1;
        return true;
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

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends p109ej.h implements p109ej.q {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final c f27266h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final a f27267j = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p109ej.c f27268a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f27269b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f27270c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f27271d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public EnumC0306c f27272e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public byte f27273f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f27274g;

        /* JADX INFO: compiled from: MusicApp */
        public static class a extends p109ej.b<c> {
            @Override // p109ej.r
            public final Object a(p109ej.d dVar, p109ej.f fVar) throws p109ej.j {
                return new c(dVar);
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends ej.h.b<c, b> implements p109ej.q {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f27275b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f27277d;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f27276c = -1;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public EnumC0306c f27278e = EnumC0306c.PACKAGE;

            @Override // p109ej.a.AbstractC0676a
            /* JADX INFO: renamed from: b */
            public final /* bridge */ /* synthetic */ p109ej.a.AbstractC0676a d0(p109ej.d dVar, p109ej.f fVar) throws Throwable {
                h(dVar, fVar);
                return this;
            }

            @Override // ej.p.a
            public final p109ej.p build() {
                c cVarF = f();
                if (cVarF.isInitialized()) {
                    return cVarF;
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
                g((c) hVar);
                return this;
            }

            public final c f() {
                c cVar = new c(this);
                int i10 = this.f27275b;
                int i11 = (i10 & 1) != 1 ? 0 : 1;
                cVar.f27270c = this.f27276c;
                if ((i10 & 2) == 2) {
                    i11 |= 2;
                }
                cVar.f27271d = this.f27277d;
                if ((i10 & 4) == 4) {
                    i11 |= 4;
                }
                cVar.f27272e = this.f27278e;
                cVar.f27269b = i11;
                return cVar;
            }

            public final void g(c cVar) {
                if (cVar == c.f27266h) {
                    return;
                }
                int i10 = cVar.f27269b;
                if ((i10 & 1) == 1) {
                    int i11 = cVar.f27270c;
                    this.f27275b = 1 | this.f27275b;
                    this.f27276c = i11;
                }
                if ((i10 & 2) == 2) {
                    int i12 = cVar.f27271d;
                    this.f27275b = 2 | this.f27275b;
                    this.f27277d = i12;
                }
                if ((i10 & 4) == 4) {
                    EnumC0306c enumC0306c = cVar.f27272e;
                    enumC0306c.getClass();
                    this.f27275b = 4 | this.f27275b;
                    this.f27278e = enumC0306c;
                }
                this.f57381a = this.f57381a.e(cVar.f27268a);
            }

            /* JADX WARN: Code duplicated, block: B:14:0x001b  */
            public final void h(p109ej.d dVar, p109ej.f fVar) throws Throwable {
                c cVar = null;
                try {
                    try {
                        c.f27267j.getClass();
                        g(new c(dVar));
                    } catch (p109ej.j e10) {
                        c cVar2 = (c) e10.f57396a;
                        try {
                            throw e10;
                        } catch (Throwable th2) {
                            th = th2;
                            cVar = cVar2;
                            if (cVar != null) {
                                g(cVar);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (cVar != null) {
                        g(cVar);
                    }
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: Yi.n$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public enum EnumC0306c implements ej.i.a {
            CLASS(0),
            PACKAGE(1),
            LOCAL(2);

            private static ej.i.b<EnumC0306c> internalValueMap = new a();
            private final int value;

            /* JADX INFO: renamed from: Yi.n$c$c$a */
            /* JADX INFO: compiled from: MusicApp */
            public static class a implements ej.i.b<EnumC0306c> {
            }

            EnumC0306c(int i10) {
                this.value = i10;
            }

            @Override // ej.i.a
            public final int getNumber() {
                return this.value;
            }
        }

        static {
            c cVar = new c();
            f27266h = cVar;
            cVar.f27270c = -1;
            cVar.f27271d = 0;
            cVar.f27272e = EnumC0306c.PACKAGE;
        }

        public c(b bVar) {
            this.f27273f = (byte) -1;
            this.f27274g = -1;
            this.f27268a = bVar.f57381a;
        }

        @Override // p109ej.p
        public final void a(p109ej.e eVar) throws IOException {
            getSerializedSize();
            if ((this.f27269b & 1) == 1) {
                eVar.m(1, this.f27270c);
            }
            if ((this.f27269b & 2) == 2) {
                eVar.m(2, this.f27271d);
            }
            if ((this.f27269b & 4) == 4) {
                eVar.l(3, this.f27272e.getNumber());
            }
            eVar.r(this.f27268a);
        }

        @Override // p109ej.p
        public final int getSerializedSize() {
            int i10 = this.f27274g;
            if (i10 != -1) {
                return i10;
            }
            int iB = (this.f27269b & 1) == 1 ? p109ej.e.b(1, this.f27270c) : 0;
            if ((this.f27269b & 2) == 2) {
                iB += p109ej.e.b(2, this.f27271d);
            }
            if ((this.f27269b & 4) == 4) {
                iB += p109ej.e.a(3, this.f27272e.getNumber());
            }
            int size = this.f27268a.size() + iB;
            this.f27274g = size;
            return size;
        }

        @Override // p109ej.q
        public final boolean isInitialized() {
            byte b10 = this.f27273f;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            if ((this.f27269b & 2) == 2) {
                this.f27273f = (byte) 1;
                return true;
            }
            this.f27273f = (byte) 0;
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

        public c() {
            this.f27273f = (byte) -1;
            this.f27274g = -1;
            this.f27268a = p109ej.c.f57350a;
        }

        public c(p109ej.d dVar) throws p109ej.j {
            EnumC0306c enumC0306c;
            this.f27273f = (byte) -1;
            this.f27274g = -1;
            this.f27270c = -1;
            boolean z10 = false;
            this.f27271d = 0;
            this.f27272e = EnumC0306c.PACKAGE;
            ej.c.b bVar = new ej.c.b();
            p109ej.e eVarJ = p109ej.e.j(bVar, 1);
            while (!z10) {
                try {
                    try {
                        int iN = dVar.n();
                        if (iN != 0) {
                            if (iN == 8) {
                                this.f27269b |= 1;
                                this.f27270c = dVar.k();
                            } else if (iN == 16) {
                                this.f27269b |= 2;
                                this.f27271d = dVar.k();
                            } else if (iN != 24) {
                                if (!dVar.q(iN, eVarJ)) {
                                }
                            } else {
                                int iK = dVar.k();
                                if (iK == 0) {
                                    enumC0306c = EnumC0306c.CLASS;
                                } else if (iK != 1) {
                                    enumC0306c = iK != 2 ? null : EnumC0306c.LOCAL;
                                } else {
                                    enumC0306c = EnumC0306c.PACKAGE;
                                }
                                if (enumC0306c == null) {
                                    eVarJ.v(iN);
                                    eVarJ.v(iK);
                                } else {
                                    this.f27269b |= 4;
                                    this.f27272e = enumC0306c;
                                }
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
                    try {
                        eVarJ.i();
                    } catch (IOException unused) {
                    } finally {
                        this.f27268a = bVar.c();
                    }
                    throw th2;
                }
            }
            try {
                eVarJ.i();
            } catch (IOException unused2) {
            } finally {
                this.f27268a = bVar.c();
            }
        }
    }

    public n() {
        this.f27262c = (byte) -1;
        this.f27263d = -1;
        this.f27260a = p109ej.c.f57350a;
    }

    public n(p109ej.d dVar, p109ej.f fVar) throws p109ej.j {
        this.f27262c = (byte) -1;
        this.f27263d = -1;
        this.f27261b = Collections.EMPTY_LIST;
        ej.c.b bVar = new ej.c.b();
        p109ej.e eVarJ = p109ej.e.j(bVar, 1);
        boolean z10 = false;
        boolean z11 = false;
        while (!z10) {
            try {
                try {
                    int iN = dVar.n();
                    if (iN != 0) {
                        if (iN != 10) {
                            if (!dVar.q(iN, eVarJ)) {
                            }
                        } else {
                            if (!z11) {
                                this.f27261b = new ArrayList();
                                z11 = true;
                            }
                            this.f27261b.add((c) dVar.g(c.f27267j, fVar));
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
                    this.f27261b = Collections.unmodifiableList(this.f27261b);
                }
                try {
                    eVarJ.i();
                } catch (IOException unused) {
                } finally {
                    this.f27260a = bVar.c();
                }
                throw th2;
            }
        }
        if (z11) {
            this.f27261b = Collections.unmodifiableList(this.f27261b);
        }
        try {
            eVarJ.i();
        } catch (IOException unused2) {
        } finally {
            this.f27260a = bVar.c();
        }
    }
}
