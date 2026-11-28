package p043bj;

import Yi.k;
import Yi.m;
import Yi.p;
import Yi.r;
import com.google.android.exoplayer2.C;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p109ej.e;
import p109ej.f;
import p109ej.h;
import p109ej.i;
import p109ej.j;
import p109ej.o;
import p109ej.q;
import p109ej.v;
import p109ej.x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h.f<Yi.c, b> f36261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h.f<Yi.h, b> f36262b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h.f<Yi.h, Integer> f36263c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final h.f<m, c> f36264d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final h.f<m, Integer> f36265e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final h.f<p, List<Yi.a>> f36266f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final h.f<p, Boolean> f36267g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final h.f<r, List<Yi.a>> f36268h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final h.f<Yi.b, Integer> f36269i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final h.f<Yi.b, List<m>> f36270j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final h.f<Yi.b, Integer> f36271k;
    public static final h.f<Yi.b, Integer> l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final h.f<k, Integer> f36272m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final h.f<k, List<m>> f36273n;

    static {
        Yi.c cVar = Yi.c.f27095j;
        b bVar = b.f36285g;
        x xVar = x.MESSAGE;
        f36261a = h.c(cVar, bVar, bVar, 100, xVar, b.class);
        Yi.h hVar = Yi.h.f27160W;
        f36262b = h.c(hVar, bVar, bVar, 100, xVar, b.class);
        x xVar2 = x.INT32;
        f36263c = h.c(hVar, 0, null, 101, xVar2, Integer.class);
        m mVar = m.f27224W;
        c cVar2 = c.f36296k;
        f36264d = h.c(mVar, cVar2, cVar2, 100, xVar, c.class);
        f36265e = h.c(mVar, 0, null, 101, xVar2, Integer.class);
        p pVar = p.f27287V;
        Yi.a aVar = Yi.a.f26987g;
        f36266f = h.b(pVar, aVar, 100, xVar, Yi.a.class);
        f36267g = h.c(pVar, Boolean.FALSE, null, 101, x.BOOL, Boolean.class);
        f36268h = h.b(r.f27357y, aVar, 100, xVar, Yi.a.class);
        Yi.b bVar2 = Yi.b.f27036l0;
        f36269i = h.c(bVar2, 0, null, 101, xVar2, Integer.class);
        f36270j = h.b(bVar2, mVar, 102, xVar, m.class);
        f36271k = h.c(bVar2, 0, null, 103, xVar2, Integer.class);
        l = h.c(bVar2, 0, null, 104, xVar2, Integer.class);
        k kVar = k.l;
        f36272m = h.c(kVar, 0, null, 101, xVar2, Integer.class);
        f36273n = h.b(kVar, mVar, 102, xVar, m.class);
    }

    /* JADX INFO: renamed from: bj.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0434a extends h implements q {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final C0434a f36274g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final C0435a f36275h = new C0435a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p109ej.c f36276a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f36277b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f36278c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f36279d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public byte f36280e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f36281f;

        /* JADX INFO: renamed from: bj.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C0435a extends p109ej.b<C0434a> {
            @Override // p109ej.r
            public final Object a(p109ej.d dVar, f fVar) throws j {
                return new C0434a(dVar);
            }
        }

        /* JADX INFO: renamed from: bj.a$a$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends h.b<C0434a, b> implements q {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f36282b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f36283c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f36284d;

            @Override // p109ej.a.AbstractC0676a
            /* JADX INFO: renamed from: b */
            public final /* bridge */ /* synthetic */ p109ej.a.AbstractC0676a d0(p109ej.d dVar, f fVar) throws Throwable {
                h(dVar, fVar);
                return this;
            }

            @Override // ej.p.a
            public final p109ej.p build() {
                C0434a c0434aF = f();
                if (c0434aF.isInitialized()) {
                    return c0434aF;
                }
                throw new v();
            }

            @Override // ej.h.b
            /* JADX INFO: renamed from: c */
            public final h.b clone() {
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
            public final /* bridge */ /* synthetic */ ej.p.a d0(p109ej.d dVar, f fVar) throws Throwable {
                h(dVar, fVar);
                return this;
            }

            @Override // ej.h.b
            public final /* bridge */ /* synthetic */ h.b e(h hVar) {
                g((C0434a) hVar);
                return this;
            }

            public final C0434a f() {
                C0434a c0434a = new C0434a(this);
                int i10 = this.f36282b;
                int i11 = (i10 & 1) != 1 ? 0 : 1;
                c0434a.f36278c = this.f36283c;
                if ((i10 & 2) == 2) {
                    i11 |= 2;
                }
                c0434a.f36279d = this.f36284d;
                c0434a.f36277b = i11;
                return c0434a;
            }

            public final void g(C0434a c0434a) {
                if (c0434a == C0434a.f36274g) {
                    return;
                }
                int i10 = c0434a.f36277b;
                if ((i10 & 1) == 1) {
                    int i11 = c0434a.f36278c;
                    this.f36282b = 1 | this.f36282b;
                    this.f36283c = i11;
                }
                if ((i10 & 2) == 2) {
                    int i12 = c0434a.f36279d;
                    this.f36282b = 2 | this.f36282b;
                    this.f36284d = i12;
                }
                this.f57381a = this.f57381a.e(c0434a.f36276a);
            }

            /* JADX WARN: Code duplicated, block: B:14:0x001b  */
            public final void h(p109ej.d dVar, f fVar) throws Throwable {
                C0434a c0434a = null;
                try {
                    try {
                        C0434a.f36275h.getClass();
                        g(new C0434a(dVar));
                    } catch (j e10) {
                        C0434a c0434a2 = (C0434a) e10.f57396a;
                        try {
                            throw e10;
                        } catch (Throwable th2) {
                            th = th2;
                            c0434a = c0434a2;
                            if (c0434a != null) {
                                g(c0434a);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (c0434a != null) {
                        g(c0434a);
                    }
                    throw th;
                }
            }
        }

        static {
            C0434a c0434a = new C0434a();
            f36274g = c0434a;
            c0434a.f36278c = 0;
            c0434a.f36279d = 0;
        }

        public C0434a(b bVar) {
            this.f36280e = (byte) -1;
            this.f36281f = -1;
            this.f36276a = bVar.f57381a;
        }

        @Override // p109ej.p
        public final void a(e eVar) throws IOException {
            getSerializedSize();
            if ((this.f36277b & 1) == 1) {
                eVar.m(1, this.f36278c);
            }
            if ((this.f36277b & 2) == 2) {
                eVar.m(2, this.f36279d);
            }
            eVar.r(this.f36276a);
        }

        @Override // p109ej.p
        public final int getSerializedSize() {
            int i10 = this.f36281f;
            if (i10 != -1) {
                return i10;
            }
            int iB = (this.f36277b & 1) == 1 ? e.b(1, this.f36278c) : 0;
            if ((this.f36277b & 2) == 2) {
                iB += e.b(2, this.f36279d);
            }
            int size = this.f36276a.size() + iB;
            this.f36281f = size;
            return size;
        }

        @Override // p109ej.q
        public final boolean isInitialized() {
            byte b10 = this.f36280e;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            this.f36280e = (byte) 1;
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

        public C0434a() {
            this.f36280e = (byte) -1;
            this.f36281f = -1;
            this.f36276a = p109ej.c.f57350a;
        }

        public C0434a(p109ej.d dVar) throws j {
            this.f36280e = (byte) -1;
            this.f36281f = -1;
            boolean z10 = false;
            this.f36278c = 0;
            this.f36279d = 0;
            ej.c.b bVar = new ej.c.b();
            e eVarJ = e.j(bVar, 1);
            while (!z10) {
                try {
                    try {
                        int iN = dVar.n();
                        if (iN != 0) {
                            if (iN == 8) {
                                this.f36277b |= 1;
                                this.f36278c = dVar.k();
                            } else if (iN != 16) {
                                if (!dVar.q(iN, eVarJ)) {
                                }
                            } else {
                                this.f36277b |= 2;
                                this.f36279d = dVar.k();
                            }
                        }
                        z10 = true;
                    } catch (j e10) {
                        e10.f57396a = this;
                        throw e10;
                    } catch (IOException e11) {
                        j jVar = new j(e11.getMessage());
                        jVar.f57396a = this;
                        throw jVar;
                    }
                } catch (Throwable th2) {
                    try {
                        eVarJ.i();
                    } catch (IOException unused) {
                    } finally {
                        this.f36276a = bVar.c();
                    }
                    throw th2;
                }
            }
            try {
                eVarJ.i();
            } catch (IOException unused2) {
            } finally {
                this.f36276a = bVar.c();
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends h implements q {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final b f36285g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final C0436a f36286h = new C0436a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p109ej.c f36287a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f36288b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f36289c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f36290d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public byte f36291e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f36292f;

        /* JADX INFO: renamed from: bj.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C0436a extends p109ej.b<b> {
            @Override // p109ej.r
            public final Object a(p109ej.d dVar, f fVar) throws j {
                return new b(dVar);
            }
        }

        /* JADX INFO: renamed from: bj.a$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0437b extends h.b<b, C0437b> implements q {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f36293b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f36294c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f36295d;

            @Override // p109ej.a.AbstractC0676a
            /* JADX INFO: renamed from: b */
            public final /* bridge */ /* synthetic */ p109ej.a.AbstractC0676a d0(p109ej.d dVar, f fVar) throws Throwable {
                h(dVar, fVar);
                return this;
            }

            @Override // ej.p.a
            public final p109ej.p build() {
                b bVarF = f();
                if (bVarF.isInitialized()) {
                    return bVarF;
                }
                throw new v();
            }

            @Override // ej.h.b
            /* JADX INFO: renamed from: c */
            public final h.b clone() {
                C0437b c0437b = new C0437b();
                c0437b.g(f());
                return c0437b;
            }

            @Override // ej.h.b
            public final Object clone() throws CloneNotSupportedException {
                C0437b c0437b = new C0437b();
                c0437b.g(f());
                return c0437b;
            }

            @Override // p109ej.a.AbstractC0676a, ej.p.a
            public final /* bridge */ /* synthetic */ ej.p.a d0(p109ej.d dVar, f fVar) throws Throwable {
                h(dVar, fVar);
                return this;
            }

            @Override // ej.h.b
            public final /* bridge */ /* synthetic */ h.b e(h hVar) {
                g((b) hVar);
                return this;
            }

            public final b f() {
                b bVar = new b(this);
                int i10 = this.f36293b;
                int i11 = (i10 & 1) != 1 ? 0 : 1;
                bVar.f36289c = this.f36294c;
                if ((i10 & 2) == 2) {
                    i11 |= 2;
                }
                bVar.f36290d = this.f36295d;
                bVar.f36288b = i11;
                return bVar;
            }

            public final void g(b bVar) {
                if (bVar == b.f36285g) {
                    return;
                }
                int i10 = bVar.f36288b;
                if ((i10 & 1) == 1) {
                    int i11 = bVar.f36289c;
                    this.f36293b = 1 | this.f36293b;
                    this.f36294c = i11;
                }
                if ((i10 & 2) == 2) {
                    int i12 = bVar.f36290d;
                    this.f36293b = 2 | this.f36293b;
                    this.f36295d = i12;
                }
                this.f57381a = this.f57381a.e(bVar.f36287a);
            }

            /* JADX WARN: Code duplicated, block: B:14:0x001b  */
            public final void h(p109ej.d dVar, f fVar) throws Throwable {
                b bVar = null;
                try {
                    try {
                        b.f36286h.getClass();
                        g(new b(dVar));
                    } catch (j e10) {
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

        static {
            b bVar = new b();
            f36285g = bVar;
            bVar.f36289c = 0;
            bVar.f36290d = 0;
        }

        public b(C0437b c0437b) {
            this.f36291e = (byte) -1;
            this.f36292f = -1;
            this.f36287a = c0437b.f57381a;
        }

        public static C0437b d(b bVar) {
            C0437b c0437b = new C0437b();
            c0437b.g(bVar);
            return c0437b;
        }

        @Override // p109ej.p
        public final void a(e eVar) throws IOException {
            getSerializedSize();
            if ((this.f36288b & 1) == 1) {
                eVar.m(1, this.f36289c);
            }
            if ((this.f36288b & 2) == 2) {
                eVar.m(2, this.f36290d);
            }
            eVar.r(this.f36287a);
        }

        @Override // p109ej.p
        public final int getSerializedSize() {
            int i10 = this.f36292f;
            if (i10 != -1) {
                return i10;
            }
            int iB = (this.f36288b & 1) == 1 ? e.b(1, this.f36289c) : 0;
            if ((this.f36288b & 2) == 2) {
                iB += e.b(2, this.f36290d);
            }
            int size = this.f36287a.size() + iB;
            this.f36292f = size;
            return size;
        }

        @Override // p109ej.q
        public final boolean isInitialized() {
            byte b10 = this.f36291e;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            this.f36291e = (byte) 1;
            return true;
        }

        @Override // p109ej.p
        public final ej.p.a newBuilderForType() {
            return new C0437b();
        }

        @Override // p109ej.p
        public final ej.p.a toBuilder() {
            return d(this);
        }

        public b() {
            this.f36291e = (byte) -1;
            this.f36292f = -1;
            this.f36287a = p109ej.c.f57350a;
        }

        public b(p109ej.d dVar) throws j {
            this.f36291e = (byte) -1;
            this.f36292f = -1;
            boolean z10 = false;
            this.f36289c = 0;
            this.f36290d = 0;
            ej.c.b bVar = new ej.c.b();
            e eVarJ = e.j(bVar, 1);
            while (!z10) {
                try {
                    try {
                        int iN = dVar.n();
                        if (iN != 0) {
                            if (iN == 8) {
                                this.f36288b |= 1;
                                this.f36289c = dVar.k();
                            } else if (iN != 16) {
                                if (!dVar.q(iN, eVarJ)) {
                                }
                            } else {
                                this.f36288b |= 2;
                                this.f36290d = dVar.k();
                            }
                        }
                        z10 = true;
                    } catch (j e10) {
                        e10.f57396a = this;
                        throw e10;
                    } catch (IOException e11) {
                        j jVar = new j(e11.getMessage());
                        jVar.f57396a = this;
                        throw jVar;
                    }
                } catch (Throwable th2) {
                    try {
                        eVarJ.i();
                    } catch (IOException unused) {
                    } finally {
                        this.f36287a = bVar.c();
                    }
                    throw th2;
                }
            }
            try {
                eVarJ.i();
            } catch (IOException unused2) {
            } finally {
                this.f36287a = bVar.c();
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends h implements q {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final c f36296k;
        public static final C0438a l = new C0438a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p109ej.c f36297a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f36298b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public C0434a f36299c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public b f36300d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public b f36301e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public b f36302f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public b f36303g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public byte f36304h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f36305j;

        /* JADX INFO: renamed from: bj.a$c$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C0438a extends p109ej.b<c> {
            @Override // p109ej.r
            public final Object a(p109ej.d dVar, f fVar) throws j {
                return new c(dVar, fVar);
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends h.b<c, b> implements q {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f36306b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public C0434a f36307c = C0434a.f36274g;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public b f36308d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public b f36309e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public b f36310f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public b f36311g;

            public b() {
                b bVar = b.f36285g;
                this.f36308d = bVar;
                this.f36309e = bVar;
                this.f36310f = bVar;
                this.f36311g = bVar;
            }

            @Override // p109ej.a.AbstractC0676a
            /* JADX INFO: renamed from: b */
            public final /* bridge */ /* synthetic */ p109ej.a.AbstractC0676a d0(p109ej.d dVar, f fVar) throws Throwable {
                h(dVar, fVar);
                return this;
            }

            @Override // ej.p.a
            public final p109ej.p build() {
                c cVarF = f();
                if (cVarF.isInitialized()) {
                    return cVarF;
                }
                throw new v();
            }

            @Override // ej.h.b
            /* JADX INFO: renamed from: c */
            public final h.b clone() {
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
            public final /* bridge */ /* synthetic */ ej.p.a d0(p109ej.d dVar, f fVar) throws Throwable {
                h(dVar, fVar);
                return this;
            }

            @Override // ej.h.b
            public final /* bridge */ /* synthetic */ h.b e(h hVar) {
                g((c) hVar);
                return this;
            }

            public final c f() {
                c cVar = new c(this);
                int i10 = this.f36306b;
                int i11 = (i10 & 1) != 1 ? 0 : 1;
                cVar.f36299c = this.f36307c;
                if ((i10 & 2) == 2) {
                    i11 |= 2;
                }
                cVar.f36300d = this.f36308d;
                if ((i10 & 4) == 4) {
                    i11 |= 4;
                }
                cVar.f36301e = this.f36309e;
                if ((i10 & 8) == 8) {
                    i11 |= 8;
                }
                cVar.f36302f = this.f36310f;
                if ((i10 & 16) == 16) {
                    i11 |= 16;
                }
                cVar.f36303g = this.f36311g;
                cVar.f36298b = i11;
                return cVar;
            }

            public final void g(c cVar) {
                b bVar;
                b bVar2;
                b bVar3;
                b bVar4;
                C0434a c0434a;
                if (cVar == c.f36296k) {
                    return;
                }
                if ((cVar.f36298b & 1) == 1) {
                    C0434a c0434a2 = cVar.f36299c;
                    if ((this.f36306b & 1) != 1 || (c0434a = this.f36307c) == C0434a.f36274g) {
                        this.f36307c = c0434a2;
                    } else {
                        C0434a.b bVar5 = new C0434a.b();
                        bVar5.g(c0434a);
                        bVar5.g(c0434a2);
                        this.f36307c = bVar5.f();
                    }
                    this.f36306b |= 1;
                }
                if ((cVar.f36298b & 2) == 2) {
                    b bVar6 = cVar.f36300d;
                    if ((this.f36306b & 2) != 2 || (bVar4 = this.f36308d) == b.f36285g) {
                        this.f36308d = bVar6;
                    } else {
                        b.C0437b c0437bD = b.d(bVar4);
                        c0437bD.g(bVar6);
                        this.f36308d = c0437bD.f();
                    }
                    this.f36306b |= 2;
                }
                if ((cVar.f36298b & 4) == 4) {
                    b bVar7 = cVar.f36301e;
                    if ((this.f36306b & 4) != 4 || (bVar3 = this.f36309e) == b.f36285g) {
                        this.f36309e = bVar7;
                    } else {
                        b.C0437b c0437bD2 = b.d(bVar3);
                        c0437bD2.g(bVar7);
                        this.f36309e = c0437bD2.f();
                    }
                    this.f36306b |= 4;
                }
                if ((cVar.f36298b & 8) == 8) {
                    b bVar8 = cVar.f36302f;
                    if ((this.f36306b & 8) != 8 || (bVar2 = this.f36310f) == b.f36285g) {
                        this.f36310f = bVar8;
                    } else {
                        b.C0437b c0437bD3 = b.d(bVar2);
                        c0437bD3.g(bVar8);
                        this.f36310f = c0437bD3.f();
                    }
                    this.f36306b |= 8;
                }
                if ((cVar.f36298b & 16) == 16) {
                    b bVar9 = cVar.f36303g;
                    if ((this.f36306b & 16) != 16 || (bVar = this.f36311g) == b.f36285g) {
                        this.f36311g = bVar9;
                    } else {
                        b.C0437b c0437bD4 = b.d(bVar);
                        c0437bD4.g(bVar9);
                        this.f36311g = c0437bD4.f();
                    }
                    this.f36306b |= 16;
                }
                this.f57381a = this.f57381a.e(cVar.f36297a);
            }

            /* JADX WARN: Code duplicated, block: B:14:0x001b  */
            public final void h(p109ej.d dVar, f fVar) throws Throwable {
                c cVar = null;
                try {
                    try {
                        c.l.getClass();
                        g(new c(dVar, fVar));
                    } catch (j e10) {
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

        static {
            c cVar = new c();
            f36296k = cVar;
            cVar.f36299c = C0434a.f36274g;
            b bVar = b.f36285g;
            cVar.f36300d = bVar;
            cVar.f36301e = bVar;
            cVar.f36302f = bVar;
            cVar.f36303g = bVar;
        }

        public c(b bVar) {
            this.f36304h = (byte) -1;
            this.f36305j = -1;
            this.f36297a = bVar.f57381a;
        }

        @Override // p109ej.p
        public final void a(e eVar) throws IOException {
            getSerializedSize();
            if ((this.f36298b & 1) == 1) {
                eVar.o(1, this.f36299c);
            }
            if ((this.f36298b & 2) == 2) {
                eVar.o(2, this.f36300d);
            }
            if ((this.f36298b & 4) == 4) {
                eVar.o(3, this.f36301e);
            }
            if ((this.f36298b & 8) == 8) {
                eVar.o(4, this.f36302f);
            }
            if ((this.f36298b & 16) == 16) {
                eVar.o(5, this.f36303g);
            }
            eVar.r(this.f36297a);
        }

        @Override // p109ej.p
        public final int getSerializedSize() {
            int i10 = this.f36305j;
            if (i10 != -1) {
                return i10;
            }
            int iD = (this.f36298b & 1) == 1 ? e.d(1, this.f36299c) : 0;
            if ((this.f36298b & 2) == 2) {
                iD += e.d(2, this.f36300d);
            }
            if ((this.f36298b & 4) == 4) {
                iD += e.d(3, this.f36301e);
            }
            if ((this.f36298b & 8) == 8) {
                iD += e.d(4, this.f36302f);
            }
            if ((this.f36298b & 16) == 16) {
                iD += e.d(5, this.f36303g);
            }
            int size = this.f36297a.size() + iD;
            this.f36305j = size;
            return size;
        }

        @Override // p109ej.q
        public final boolean isInitialized() {
            byte b10 = this.f36304h;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            this.f36304h = (byte) 1;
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

        public c() {
            this.f36304h = (byte) -1;
            this.f36305j = -1;
            this.f36297a = p109ej.c.f57350a;
        }

        public c(p109ej.d dVar, f fVar) throws j {
            this.f36304h = (byte) -1;
            this.f36305j = -1;
            this.f36299c = C0434a.f36274g;
            b bVar = b.f36285g;
            this.f36300d = bVar;
            this.f36301e = bVar;
            this.f36302f = bVar;
            this.f36303g = bVar;
            ej.c.b bVar2 = new ej.c.b();
            e eVarJ = e.j(bVar2, 1);
            boolean z10 = false;
            while (!z10) {
                try {
                    try {
                        int iN = dVar.n();
                        if (iN != 0) {
                            b.C0437b c0437bD = null;
                            C0434a.b bVar3 = null;
                            b.C0437b c0437bD2 = null;
                            b.C0437b c0437bD3 = null;
                            b.C0437b c0437bD4 = null;
                            if (iN == 10) {
                                if ((this.f36298b & 1) == 1) {
                                    C0434a c0434a = this.f36299c;
                                    c0434a.getClass();
                                    bVar3 = new C0434a.b();
                                    bVar3.g(c0434a);
                                }
                                C0434a c0434a2 = (C0434a) dVar.g(C0434a.f36275h, fVar);
                                this.f36299c = c0434a2;
                                if (bVar3 != null) {
                                    bVar3.g(c0434a2);
                                    this.f36299c = bVar3.f();
                                }
                                this.f36298b |= 1;
                            } else if (iN == 18) {
                                if ((this.f36298b & 2) == 2) {
                                    b bVar4 = this.f36300d;
                                    bVar4.getClass();
                                    c0437bD2 = b.d(bVar4);
                                }
                                b bVar5 = (b) dVar.g(b.f36286h, fVar);
                                this.f36300d = bVar5;
                                if (c0437bD2 != null) {
                                    c0437bD2.g(bVar5);
                                    this.f36300d = c0437bD2.f();
                                }
                                this.f36298b |= 2;
                            } else if (iN == 26) {
                                if ((this.f36298b & 4) == 4) {
                                    b bVar6 = this.f36301e;
                                    bVar6.getClass();
                                    c0437bD3 = b.d(bVar6);
                                }
                                b bVar7 = (b) dVar.g(b.f36286h, fVar);
                                this.f36301e = bVar7;
                                if (c0437bD3 != null) {
                                    c0437bD3.g(bVar7);
                                    this.f36301e = c0437bD3.f();
                                }
                                this.f36298b |= 4;
                            } else if (iN == 34) {
                                if ((this.f36298b & 8) == 8) {
                                    b bVar8 = this.f36302f;
                                    bVar8.getClass();
                                    c0437bD4 = b.d(bVar8);
                                }
                                b bVar9 = (b) dVar.g(b.f36286h, fVar);
                                this.f36302f = bVar9;
                                if (c0437bD4 != null) {
                                    c0437bD4.g(bVar9);
                                    this.f36302f = c0437bD4.f();
                                }
                                this.f36298b |= 8;
                            } else if (iN != 42) {
                                if (!dVar.q(iN, eVarJ)) {
                                }
                            } else {
                                if ((this.f36298b & 16) == 16) {
                                    b bVar10 = this.f36303g;
                                    bVar10.getClass();
                                    c0437bD = b.d(bVar10);
                                }
                                b bVar11 = (b) dVar.g(b.f36286h, fVar);
                                this.f36303g = bVar11;
                                if (c0437bD != null) {
                                    c0437bD.g(bVar11);
                                    this.f36303g = c0437bD.f();
                                }
                                this.f36298b |= 16;
                            }
                        }
                        z10 = true;
                    } catch (j e10) {
                        e10.f57396a = this;
                        throw e10;
                    } catch (IOException e11) {
                        j jVar = new j(e11.getMessage());
                        jVar.f57396a = this;
                        throw jVar;
                    }
                } catch (Throwable th2) {
                    try {
                        eVarJ.i();
                    } catch (IOException unused) {
                    } finally {
                        this.f36297a = bVar2.c();
                    }
                    throw th2;
                }
            }
            try {
                eVarJ.i();
            } catch (IOException unused2) {
            } finally {
                this.f36297a = bVar2.c();
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends h implements q {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final d f36312g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final C0439a f36313h = new C0439a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p109ej.c f36314a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public List<c> f36315b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public List<Integer> f36316c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f36317d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public byte f36318e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f36319f;

        /* JADX INFO: renamed from: bj.a$d$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C0439a extends p109ej.b<d> {
            @Override // p109ej.r
            public final Object a(p109ej.d dVar, f fVar) throws j {
                return new d(dVar, fVar);
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends h.b<d, b> implements q {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f36320b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public List<c> f36321c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public List<Integer> f36322d;

            public b() {
                List list = Collections.EMPTY_LIST;
                this.f36321c = list;
                this.f36322d = list;
            }

            @Override // p109ej.a.AbstractC0676a
            /* JADX INFO: renamed from: b */
            public final /* bridge */ /* synthetic */ p109ej.a.AbstractC0676a d0(p109ej.d dVar, f fVar) throws Throwable {
                h(dVar, fVar);
                return this;
            }

            @Override // ej.p.a
            public final p109ej.p build() {
                d dVarF = f();
                if (dVarF.isInitialized()) {
                    return dVarF;
                }
                throw new v();
            }

            @Override // ej.h.b
            /* JADX INFO: renamed from: c */
            public final h.b clone() {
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
            public final /* bridge */ /* synthetic */ ej.p.a d0(p109ej.d dVar, f fVar) throws Throwable {
                h(dVar, fVar);
                return this;
            }

            @Override // ej.h.b
            public final /* bridge */ /* synthetic */ h.b e(h hVar) {
                g((d) hVar);
                return this;
            }

            public final d f() {
                d dVar = new d(this);
                if ((this.f36320b & 1) == 1) {
                    this.f36321c = Collections.unmodifiableList(this.f36321c);
                    this.f36320b &= -2;
                }
                dVar.f36315b = this.f36321c;
                if ((this.f36320b & 2) == 2) {
                    this.f36322d = Collections.unmodifiableList(this.f36322d);
                    this.f36320b &= -3;
                }
                dVar.f36316c = this.f36322d;
                return dVar;
            }

            public final void g(d dVar) {
                if (dVar == d.f36312g) {
                    return;
                }
                if (!dVar.f36315b.isEmpty()) {
                    if (this.f36321c.isEmpty()) {
                        this.f36321c = dVar.f36315b;
                        this.f36320b &= -2;
                    } else {
                        if ((this.f36320b & 1) != 1) {
                            this.f36321c = new ArrayList(this.f36321c);
                            this.f36320b |= 1;
                        }
                        this.f36321c.addAll(dVar.f36315b);
                    }
                }
                if (!dVar.f36316c.isEmpty()) {
                    if (this.f36322d.isEmpty()) {
                        this.f36322d = dVar.f36316c;
                        this.f36320b &= -3;
                    } else {
                        if ((this.f36320b & 2) != 2) {
                            this.f36322d = new ArrayList(this.f36322d);
                            this.f36320b |= 2;
                        }
                        this.f36322d.addAll(dVar.f36316c);
                    }
                }
                this.f57381a = this.f57381a.e(dVar.f36314a);
            }

            /* JADX WARN: Code duplicated, block: B:14:0x001b  */
            public final void h(p109ej.d dVar, f fVar) throws Throwable {
                d dVar2 = null;
                try {
                    try {
                        d.f36313h.getClass();
                        g(new d(dVar, fVar));
                    } catch (j e10) {
                        d dVar3 = (d) e10.f57396a;
                        try {
                            throw e10;
                        } catch (Throwable th2) {
                            th = th2;
                            dVar2 = dVar3;
                            if (dVar2 != null) {
                                g(dVar2);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (dVar2 != null) {
                        g(dVar2);
                    }
                    throw th;
                }
            }
        }

        static {
            d dVar = new d();
            f36312g = dVar;
            List list = Collections.EMPTY_LIST;
            dVar.f36315b = list;
            dVar.f36316c = list;
        }

        public d(b bVar) {
            this.f36317d = -1;
            this.f36318e = (byte) -1;
            this.f36319f = -1;
            this.f36314a = bVar.f57381a;
        }

        @Override // p109ej.p
        public final void a(e eVar) throws IOException {
            getSerializedSize();
            for (int i10 = 0; i10 < this.f36315b.size(); i10++) {
                eVar.o(1, this.f36315b.get(i10));
            }
            if (this.f36316c.size() > 0) {
                eVar.v(42);
                eVar.v(this.f36317d);
            }
            for (int i11 = 0; i11 < this.f36316c.size(); i11++) {
                eVar.n(this.f36316c.get(i11).intValue());
            }
            eVar.r(this.f36314a);
        }

        @Override // p109ej.p
        public final int getSerializedSize() {
            int i10 = this.f36319f;
            if (i10 != -1) {
                return i10;
            }
            int iD = 0;
            for (int i11 = 0; i11 < this.f36315b.size(); i11++) {
                iD += e.d(1, this.f36315b.get(i11));
            }
            int iC = 0;
            for (int i12 = 0; i12 < this.f36316c.size(); i12++) {
                iC += e.c(this.f36316c.get(i12).intValue());
            }
            int iC2 = iD + iC;
            if (!this.f36316c.isEmpty()) {
                iC2 = iC2 + 1 + e.c(iC);
            }
            this.f36317d = iC;
            int size = this.f36314a.size() + iC2;
            this.f36319f = size;
            return size;
        }

        @Override // p109ej.q
        public final boolean isInitialized() {
            byte b10 = this.f36318e;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            this.f36318e = (byte) 1;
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
        public static final class c extends h implements q {

            /* JADX INFO: renamed from: H, reason: collision with root package name */
            public static final C0440a f36323H = new C0440a();

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            public static final c f36324y;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final p109ej.c f36325a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f36326b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f36327c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f36328d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public Object f36329e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public EnumC0441c f36330f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public List<Integer> f36331g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public int f36332h;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public List<Integer> f36333j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            public int f36334k;
            public byte l;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            public int f36335x;

            /* JADX INFO: renamed from: bj.a$d$c$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static class C0440a extends p109ej.b<c> {
                @Override // p109ej.r
                public final Object a(p109ej.d dVar, f fVar) throws j {
                    return new c(dVar);
                }
            }

            /* JADX INFO: compiled from: MusicApp */
            public static final class b extends h.b<c, b> implements q {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public int f36336b;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public int f36338d;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public List<Integer> f36341g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public List<Integer> f36342h;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public int f36337c = 1;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public Object f36339e = "";

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public EnumC0441c f36340f = EnumC0441c.NONE;

                public b() {
                    List<Integer> list = Collections.EMPTY_LIST;
                    this.f36341g = list;
                    this.f36342h = list;
                }

                @Override // p109ej.a.AbstractC0676a
                /* JADX INFO: renamed from: b */
                public final /* bridge */ /* synthetic */ p109ej.a.AbstractC0676a d0(p109ej.d dVar, f fVar) throws Throwable {
                    h(dVar, fVar);
                    return this;
                }

                @Override // ej.p.a
                public final p109ej.p build() {
                    c cVarF = f();
                    if (cVarF.isInitialized()) {
                        return cVarF;
                    }
                    throw new v();
                }

                @Override // ej.h.b
                /* JADX INFO: renamed from: c */
                public final h.b clone() {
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
                public final /* bridge */ /* synthetic */ ej.p.a d0(p109ej.d dVar, f fVar) throws Throwable {
                    h(dVar, fVar);
                    return this;
                }

                @Override // ej.h.b
                public final /* bridge */ /* synthetic */ h.b e(h hVar) {
                    g((c) hVar);
                    return this;
                }

                public final c f() {
                    c cVar = new c(this);
                    int i10 = this.f36336b;
                    int i11 = (i10 & 1) != 1 ? 0 : 1;
                    cVar.f36327c = this.f36337c;
                    if ((i10 & 2) == 2) {
                        i11 |= 2;
                    }
                    cVar.f36328d = this.f36338d;
                    if ((i10 & 4) == 4) {
                        i11 |= 4;
                    }
                    cVar.f36329e = this.f36339e;
                    if ((i10 & 8) == 8) {
                        i11 |= 8;
                    }
                    cVar.f36330f = this.f36340f;
                    if ((i10 & 16) == 16) {
                        this.f36341g = Collections.unmodifiableList(this.f36341g);
                        this.f36336b &= -17;
                    }
                    cVar.f36331g = this.f36341g;
                    if ((this.f36336b & 32) == 32) {
                        this.f36342h = Collections.unmodifiableList(this.f36342h);
                        this.f36336b &= -33;
                    }
                    cVar.f36333j = this.f36342h;
                    cVar.f36326b = i11;
                    return cVar;
                }

                public final void g(c cVar) {
                    if (cVar == c.f36324y) {
                        return;
                    }
                    int i10 = cVar.f36326b;
                    if ((i10 & 1) == 1) {
                        int i11 = cVar.f36327c;
                        this.f36336b = 1 | this.f36336b;
                        this.f36337c = i11;
                    }
                    if ((i10 & 2) == 2) {
                        int i12 = cVar.f36328d;
                        this.f36336b = 2 | this.f36336b;
                        this.f36338d = i12;
                    }
                    if ((i10 & 4) == 4) {
                        this.f36336b |= 4;
                        this.f36339e = cVar.f36329e;
                    }
                    if ((i10 & 8) == 8) {
                        EnumC0441c enumC0441c = cVar.f36330f;
                        enumC0441c.getClass();
                        this.f36336b = 8 | this.f36336b;
                        this.f36340f = enumC0441c;
                    }
                    if (!cVar.f36331g.isEmpty()) {
                        if (this.f36341g.isEmpty()) {
                            this.f36341g = cVar.f36331g;
                            this.f36336b &= -17;
                        } else {
                            if ((this.f36336b & 16) != 16) {
                                this.f36341g = new ArrayList(this.f36341g);
                                this.f36336b |= 16;
                            }
                            this.f36341g.addAll(cVar.f36331g);
                        }
                    }
                    if (!cVar.f36333j.isEmpty()) {
                        if (this.f36342h.isEmpty()) {
                            this.f36342h = cVar.f36333j;
                            this.f36336b &= -33;
                        } else {
                            if ((this.f36336b & 32) != 32) {
                                this.f36342h = new ArrayList(this.f36342h);
                                this.f36336b |= 32;
                            }
                            this.f36342h.addAll(cVar.f36333j);
                        }
                    }
                    this.f57381a = this.f57381a.e(cVar.f36325a);
                }

                /* JADX WARN: Code duplicated, block: B:14:0x001b  */
                public final void h(p109ej.d dVar, f fVar) throws Throwable {
                    c cVar = null;
                    try {
                        try {
                            c.f36323H.getClass();
                            g(new c(dVar));
                        } catch (j e10) {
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

            /* JADX INFO: renamed from: bj.a$d$c$c, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public enum EnumC0441c implements i.a {
                NONE(0),
                INTERNAL_TO_CLASS_ID(1),
                DESC_TO_CLASS_ID(2);

                private static i.b<EnumC0441c> internalValueMap = new C0442a();
                private final int value;

                /* JADX INFO: renamed from: bj.a$d$c$c$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: MusicApp */
                public static class C0442a implements i.b<EnumC0441c> {
                }

                EnumC0441c(int i10) {
                    this.value = i10;
                }

                @Override // ej.i.a
                public final int getNumber() {
                    return this.value;
                }
            }

            static {
                c cVar = new c();
                f36324y = cVar;
                cVar.f36327c = 1;
                cVar.f36328d = 0;
                cVar.f36329e = "";
                cVar.f36330f = EnumC0441c.NONE;
                List<Integer> list = Collections.EMPTY_LIST;
                cVar.f36331g = list;
                cVar.f36333j = list;
            }

            public c(b bVar) {
                this.f36332h = -1;
                this.f36334k = -1;
                this.l = (byte) -1;
                this.f36335x = -1;
                this.f36325a = bVar.f57381a;
            }

            @Override // p109ej.p
            public final void a(e eVar) throws IOException {
                p109ej.c oVar;
                getSerializedSize();
                if ((this.f36326b & 1) == 1) {
                    eVar.m(1, this.f36327c);
                }
                if ((this.f36326b & 2) == 2) {
                    eVar.m(2, this.f36328d);
                }
                if ((this.f36326b & 8) == 8) {
                    eVar.l(3, this.f36330f.getNumber());
                }
                if (this.f36331g.size() > 0) {
                    eVar.v(34);
                    eVar.v(this.f36332h);
                }
                for (int i10 = 0; i10 < this.f36331g.size(); i10++) {
                    eVar.n(this.f36331g.get(i10).intValue());
                }
                if (this.f36333j.size() > 0) {
                    eVar.v(42);
                    eVar.v(this.f36334k);
                }
                for (int i11 = 0; i11 < this.f36333j.size(); i11++) {
                    eVar.n(this.f36333j.get(i11).intValue());
                }
                if ((this.f36326b & 4) == 4) {
                    Object obj = this.f36329e;
                    if (obj instanceof String) {
                        try {
                            oVar = new o(((String) obj).getBytes(C.UTF8_NAME));
                            this.f36329e = oVar;
                        } catch (UnsupportedEncodingException e10) {
                            throw new RuntimeException("UTF-8 not supported?", e10);
                        }
                    } else {
                        oVar = (p109ej.c) obj;
                    }
                    eVar.x(6, 2);
                    eVar.v(oVar.size());
                    eVar.r(oVar);
                }
                eVar.r(this.f36325a);
            }

            @Override // p109ej.p
            public final int getSerializedSize() {
                p109ej.c oVar;
                int i10 = this.f36335x;
                if (i10 != -1) {
                    return i10;
                }
                int iB = (this.f36326b & 1) == 1 ? e.b(1, this.f36327c) : 0;
                if ((this.f36326b & 2) == 2) {
                    iB += e.b(2, this.f36328d);
                }
                if ((this.f36326b & 8) == 8) {
                    iB += e.a(3, this.f36330f.getNumber());
                }
                int iC = 0;
                for (int i11 = 0; i11 < this.f36331g.size(); i11++) {
                    iC += e.c(this.f36331g.get(i11).intValue());
                }
                int iC2 = iB + iC;
                if (!this.f36331g.isEmpty()) {
                    iC2 = iC2 + 1 + e.c(iC);
                }
                this.f36332h = iC;
                int iC3 = 0;
                for (int i12 = 0; i12 < this.f36333j.size(); i12++) {
                    iC3 += e.c(this.f36333j.get(i12).intValue());
                }
                int size = iC2 + iC3;
                if (!this.f36333j.isEmpty()) {
                    size = size + 1 + e.c(iC3);
                }
                this.f36334k = iC3;
                if ((this.f36326b & 4) == 4) {
                    Object obj = this.f36329e;
                    if (obj instanceof String) {
                        try {
                            oVar = new o(((String) obj).getBytes(C.UTF8_NAME));
                            this.f36329e = oVar;
                        } catch (UnsupportedEncodingException e10) {
                            throw new RuntimeException("UTF-8 not supported?", e10);
                        }
                    } else {
                        oVar = (p109ej.c) obj;
                    }
                    size += oVar.size() + e.f(oVar.size()) + e.h(6);
                }
                int size2 = this.f36325a.size() + size;
                this.f36335x = size2;
                return size2;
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
                this.l = (byte) 1;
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

            public c() {
                this.f36332h = -1;
                this.f36334k = -1;
                this.l = (byte) -1;
                this.f36335x = -1;
                this.f36325a = p109ej.c.f57350a;
            }

            public c(p109ej.d dVar) throws j {
                EnumC0441c enumC0441c;
                this.f36332h = -1;
                this.f36334k = -1;
                this.l = (byte) -1;
                this.f36335x = -1;
                this.f36327c = 1;
                boolean z10 = false;
                this.f36328d = 0;
                this.f36329e = "";
                this.f36330f = EnumC0441c.NONE;
                List<Integer> list = Collections.EMPTY_LIST;
                this.f36331g = list;
                this.f36333j = list;
                ej.c.b bVar = new ej.c.b();
                e eVarJ = e.j(bVar, 1);
                int i10 = 0;
                while (!z10) {
                    try {
                        try {
                            try {
                                int iN = dVar.n();
                                if (iN != 0) {
                                    if (iN == 8) {
                                        this.f36326b |= 1;
                                        this.f36327c = dVar.k();
                                    } else if (iN == 16) {
                                        this.f36326b |= 2;
                                        this.f36328d = dVar.k();
                                    } else if (iN == 24) {
                                        int iK = dVar.k();
                                        if (iK == 0) {
                                            enumC0441c = EnumC0441c.NONE;
                                        } else if (iK != 1) {
                                            enumC0441c = iK != 2 ? null : EnumC0441c.DESC_TO_CLASS_ID;
                                        } else {
                                            enumC0441c = EnumC0441c.INTERNAL_TO_CLASS_ID;
                                        }
                                        if (enumC0441c == null) {
                                            eVarJ.v(iN);
                                            eVarJ.v(iK);
                                        } else {
                                            this.f36326b |= 8;
                                            this.f36330f = enumC0441c;
                                        }
                                    } else if (iN == 32) {
                                        if ((i10 & 16) != 16) {
                                            this.f36331g = new ArrayList();
                                            i10 |= 16;
                                        }
                                        this.f36331g.add(Integer.valueOf(dVar.k()));
                                    } else if (iN == 34) {
                                        int iD = dVar.d(dVar.k());
                                        if ((i10 & 16) != 16 && dVar.b() > 0) {
                                            this.f36331g = new ArrayList();
                                            i10 |= 16;
                                        }
                                        while (dVar.b() > 0) {
                                            this.f36331g.add(Integer.valueOf(dVar.k()));
                                        }
                                        dVar.c(iD);
                                    } else if (iN == 40) {
                                        if ((i10 & 32) != 32) {
                                            this.f36333j = new ArrayList();
                                            i10 |= 32;
                                        }
                                        this.f36333j.add(Integer.valueOf(dVar.k()));
                                    } else if (iN == 42) {
                                        int iD2 = dVar.d(dVar.k());
                                        if ((i10 & 32) != 32 && dVar.b() > 0) {
                                            this.f36333j = new ArrayList();
                                            i10 |= 32;
                                        }
                                        while (dVar.b() > 0) {
                                            this.f36333j.add(Integer.valueOf(dVar.k()));
                                        }
                                        dVar.c(iD2);
                                    } else if (iN != 50) {
                                        if (!dVar.q(iN, eVarJ)) {
                                        }
                                    } else {
                                        o oVarE = dVar.e();
                                        this.f36326b |= 4;
                                        this.f36329e = oVarE;
                                    }
                                }
                                z10 = true;
                            } catch (IOException e10) {
                                j jVar = new j(e10.getMessage());
                                jVar.f57396a = this;
                                throw jVar;
                            }
                        } catch (j e11) {
                            e11.f57396a = this;
                            throw e11;
                        }
                    } catch (Throwable th2) {
                        if ((i10 & 16) == 16) {
                            this.f36331g = Collections.unmodifiableList(this.f36331g);
                        }
                        if ((i10 & 32) == 32) {
                            this.f36333j = Collections.unmodifiableList(this.f36333j);
                        }
                        try {
                            eVarJ.i();
                        } catch (IOException unused) {
                        } finally {
                            this.f36325a = bVar.c();
                        }
                        throw th2;
                    }
                }
                if ((i10 & 16) == 16) {
                    this.f36331g = Collections.unmodifiableList(this.f36331g);
                }
                if ((i10 & 32) == 32) {
                    this.f36333j = Collections.unmodifiableList(this.f36333j);
                }
                try {
                    eVarJ.i();
                } catch (IOException unused2) {
                } finally {
                    this.f36325a = bVar.c();
                }
            }
        }

        public d() {
            this.f36317d = -1;
            this.f36318e = (byte) -1;
            this.f36319f = -1;
            this.f36314a = p109ej.c.f57350a;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public d(p109ej.d dVar, f fVar) throws j {
            this.f36317d = -1;
            this.f36318e = (byte) -1;
            this.f36319f = -1;
            List list = Collections.EMPTY_LIST;
            this.f36315b = list;
            this.f36316c = list;
            ej.c.b bVar = new ej.c.b();
            e eVarJ = e.j(bVar, 1);
            boolean z10 = false;
            int i10 = 0;
            while (!z10) {
                try {
                    try {
                        int iN = dVar.n();
                        if (iN != 0) {
                            if (iN == 10) {
                                if ((i10 & 1) != 1) {
                                    this.f36315b = new ArrayList();
                                    i10 |= 1;
                                }
                                this.f36315b.add((c) dVar.g(c.f36323H, fVar));
                            } else if (iN == 40) {
                                if ((i10 & 2) != 2) {
                                    this.f36316c = new ArrayList();
                                    i10 |= 2;
                                }
                                this.f36316c.add(Integer.valueOf(dVar.k()));
                            } else if (iN != 42) {
                                if (!dVar.q(iN, eVarJ)) {
                                }
                            } else {
                                int iD = dVar.d(dVar.k());
                                if ((i10 & 2) != 2 && dVar.b() > 0) {
                                    this.f36316c = new ArrayList();
                                    i10 |= 2;
                                }
                                while (dVar.b() > 0) {
                                    this.f36316c.add(Integer.valueOf(dVar.k()));
                                }
                                dVar.c(iD);
                            }
                        }
                        z10 = true;
                    } catch (j e10) {
                        e10.f57396a = this;
                        throw e10;
                    } catch (IOException e11) {
                        j jVar = new j(e11.getMessage());
                        jVar.f57396a = this;
                        throw jVar;
                    }
                } catch (Throwable th2) {
                    if ((i10 & 1) == 1) {
                        this.f36315b = Collections.unmodifiableList(this.f36315b);
                    }
                    if ((i10 & 2) == 2) {
                        this.f36316c = Collections.unmodifiableList(this.f36316c);
                    }
                    try {
                        eVarJ.i();
                    } catch (IOException unused) {
                    } finally {
                        this.f36314a = bVar.c();
                    }
                    throw th2;
                }
            }
            if ((i10 & 1) == 1) {
                this.f36315b = Collections.unmodifiableList(this.f36315b);
            }
            if ((i10 & 2) == 2) {
                this.f36316c = Collections.unmodifiableList(this.f36316c);
            }
            try {
                eVarJ.i();
            } catch (IOException unused2) {
            } finally {
                this.f36314a = bVar.c();
            }
        }
    }
}
