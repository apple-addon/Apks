package R3;

import android.util.Pair;
import java.util.Objects;
import p509z3.C7038a;
import p509z3.C7059w;

/* JADX INFO: renamed from: R3.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1868s extends V {
    public final boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final z3.M.d f16807m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final z3.M.b f16808n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public a f16809o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public r f16810p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f16811q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f16812r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f16813s;

    /* JADX INFO: renamed from: R3.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC1865o {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final Object f16814h = new Object();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Object f16815f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final Object f16816g;

        public a(p509z3.M m10, Object obj, Object obj2) {
            super(m10);
            this.f16815f = obj;
            this.f16816g = obj2;
        }

        @Override // R3.AbstractC1865o, p509z3.M
        public final int b(Object obj) {
            Object obj2;
            if (f16814h.equals(obj) && (obj2 = this.f16816g) != null) {
                obj = obj2;
            }
            return this.f16786e.b(obj);
        }

        @Override // R3.AbstractC1865o, p509z3.M
        public final z3.M.b f(int i10, z3.M.b bVar, boolean z10) {
            this.f16786e.f(i10, bVar, z10);
            if (Objects.equals(bVar.f86505b, this.f16816g) && z10) {
                bVar.f86505b = f16814h;
            }
            return bVar;
        }

        @Override // R3.AbstractC1865o, p509z3.M
        public final Object l(int i10) {
            Object objL = this.f16786e.l(i10);
            return Objects.equals(objL, this.f16816g) ? f16814h : objL;
        }

        @Override // R3.AbstractC1865o, p509z3.M
        public final z3.M.d m(int i10, z3.M.d dVar, long j10) {
            this.f16786e.m(i10, dVar, j10);
            if (Objects.equals(dVar.f86532a, this.f16815f)) {
                dVar.f86532a = z3.M.d.f86524r;
            }
            return dVar;
        }
    }

    /* JADX INFO: renamed from: R3.s$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends p509z3.M {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final C7059w f16817e;

        public b(C7059w c7059w) {
            this.f16817e = c7059w;
        }

        @Override // p509z3.M
        public final int b(Object obj) {
            return obj == a.f16814h ? 0 : -1;
        }

        @Override // p509z3.M
        public final z3.M.b f(int i10, z3.M.b bVar, boolean z10) {
            bVar.i(z10 ? 0 : null, z10 ? a.f16814h : null, 0, com.google.android.exoplayer2.C.TIME_UNSET, 0L, C7038a.f86695f, true);
            return bVar;
        }

        @Override // p509z3.M
        public final int h() {
            return 1;
        }

        @Override // p509z3.M
        public final Object l(int i10) {
            return a.f16814h;
        }

        @Override // p509z3.M
        public final z3.M.d m(int i10, z3.M.d dVar, long j10) {
            dVar.b(z3.M.d.f86524r, this.f16817e, null, com.google.android.exoplayer2.C.TIME_UNSET, com.google.android.exoplayer2.C.TIME_UNSET, com.google.android.exoplayer2.C.TIME_UNSET, false, true, null, 0L, com.google.android.exoplayer2.C.TIME_UNSET, 0, 0, 0L);
            dVar.l = true;
            return dVar;
        }

        @Override // p509z3.M
        public final int o() {
            return 1;
        }
    }

    public C1868s(InterfaceC1871v interfaceC1871v, boolean z10) {
        super(interfaceC1871v);
        this.l = z10 && interfaceC1871v.k();
        this.f16807m = new z3.M.d();
        this.f16808n = new z3.M.b();
        p509z3.M mL = interfaceC1871v.l();
        if (mL == null) {
            this.f16809o = new a(new b(interfaceC1871v.b()), z3.M.d.f86524r, a.f16814h);
        } else {
            this.f16809o = new a(mL, null, null);
            this.f16813s = true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x006d  */
    /* JADX WARN: Code duplicated, block: B:37:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:39:? A[RETURN, SYNTHETIC] */
    @Override // R3.V
    public final void A(p509z3.M m10) {
        long j10;
        a aVar;
        InterfaceC1871v.b bVarA;
        a aVar2;
        if (this.f16812r) {
            a aVar3 = this.f16809o;
            this.f16809o = new a(m10, aVar3.f16815f, aVar3.f16816g);
            r rVar = this.f16810p;
            if (rVar != null) {
                E(rVar.f16806h);
            }
        } else {
            if (!m10.p()) {
                z3.M.d dVar = this.f16807m;
                m10.n(0, dVar);
                long j11 = dVar.f86543m;
                Object obj = dVar.f86532a;
                r rVar2 = this.f16810p;
                if (rVar2 != null) {
                    a aVar4 = this.f16809o;
                    Object obj2 = rVar2.f16799a.f16825a;
                    z3.M.b bVar = this.f16808n;
                    aVar4.g(obj2, bVar);
                    long j12 = bVar.f86508e + rVar2.f16800b;
                    this.f16809o.m(0, dVar, 0L);
                    if (j12 != dVar.f86543m) {
                        j10 = j12;
                    } else {
                        j10 = j11;
                    }
                } else {
                    j10 = j11;
                }
                Pair<Object, Long> pairI = m10.i(this.f16807m, this.f16808n, 0, j10);
                Object obj3 = pairI.first;
                long jLongValue = ((Long) pairI.second).longValue();
                if (this.f16813s) {
                    a aVar5 = this.f16809o;
                    aVar = new a(m10, aVar5.f16815f, aVar5.f16816g);
                } else {
                    aVar = new a(m10, obj, obj3);
                }
                this.f16809o = aVar;
                r rVar3 = this.f16810p;
                if (rVar3 != null && E(jLongValue)) {
                    InterfaceC1871v.b bVar2 = rVar3.f16799a;
                    Object obj4 = this.f16809o.f16816g;
                    Object obj5 = bVar2.f16825a;
                    if (obj4 != null && obj5.equals(a.f16814h)) {
                        obj5 = this.f16809o.f16816g;
                    }
                    bVarA = bVar2.a(obj5);
                }
                this.f16813s = true;
                this.f16812r = true;
                s(this.f16809o);
                if (bVarA != null) {
                    r rVar4 = this.f16810p;
                    rVar4.getClass();
                    rVar4.e(bVarA);
                }
            }
            if (this.f16813s) {
                a aVar6 = this.f16809o;
                aVar2 = new a(m10, aVar6.f16815f, aVar6.f16816g);
            } else {
                aVar2 = new a(m10, z3.M.d.f86524r, a.f16814h);
            }
            this.f16809o = aVar2;
        }
        bVarA = null;
        this.f16813s = true;
        this.f16812r = true;
        s(this.f16809o);
        if (bVarA != null) {
            r rVar5 = this.f16810p;
            rVar5.getClass();
            rVar5.e(bVarA);
        }
    }

    @Override // R3.V
    public final void C() {
        if (this.l) {
            return;
        }
        this.f16811q = true;
        B();
    }

    @Override // R3.InterfaceC1871v
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public final r h(InterfaceC1871v.b bVar, V3.b bVar2, long j10) {
        r rVar = new r(bVar, bVar2, j10);
        F3.m.y(rVar.f16802d == null);
        rVar.f16802d = this.f16700k;
        if (!this.f16812r) {
            this.f16810p = rVar;
            if (!this.f16811q) {
                this.f16811q = true;
                B();
            }
            return rVar;
        }
        Object obj = this.f16809o.f16816g;
        Object obj2 = bVar.f16825a;
        if (obj != null && obj2.equals(a.f16814h)) {
            obj2 = this.f16809o.f16816g;
        }
        rVar.e(bVar.a(obj2));
        return rVar;
    }

    public final boolean E(long j10) {
        r rVar = this.f16810p;
        int iB = this.f16809o.b(rVar.f16799a.f16825a);
        if (iB == -1) {
            return false;
        }
        a aVar = this.f16809o;
        z3.M.b bVar = this.f16808n;
        aVar.f(iB, bVar, false);
        long j11 = bVar.f86507d;
        if (j11 != com.google.android.exoplayer2.C.TIME_UNSET && j10 >= j11) {
            j10 = Math.max(0L, j11 - 1);
        }
        rVar.f16806h = j10;
        return true;
    }

    @Override // R3.InterfaceC1871v
    public final boolean g(C7059w c7059w) {
        return this.f16700k.g(c7059w);
    }

    @Override // R3.V, R3.InterfaceC1871v
    public final void i(C7059w c7059w) {
        if (this.f16813s) {
            a aVar = this.f16809o;
            p509z3.M m10 = aVar.f16786e;
            int i10 = S.f16692g;
            this.f16809o = new a(m10 instanceof S ? new S(((S) m10).f16786e, c7059w) : new S(m10, c7059w), aVar.f16815f, aVar.f16816g);
        } else {
            this.f16809o = new a(new b(c7059w), z3.M.d.f86524r, a.f16814h);
        }
        this.f16700k.i(c7059w);
    }

    @Override // R3.InterfaceC1871v
    public final void j(InterfaceC1870u interfaceC1870u) {
        r rVar = (r) interfaceC1870u;
        if (rVar.f16803e != null) {
            InterfaceC1871v interfaceC1871v = rVar.f16802d;
            interfaceC1871v.getClass();
            interfaceC1871v.j(rVar.f16803e);
        }
        if (interfaceC1870u == this.f16810p) {
            this.f16810p = null;
        }
    }

    @Override // R3.AbstractC1857g, R3.AbstractC1851a
    public final void t() {
        this.f16812r = false;
        this.f16811q = false;
        super.t();
    }

    @Override // R3.V
    public final InterfaceC1871v.b z(InterfaceC1871v.b bVar) {
        Object obj = bVar.f16825a;
        Object obj2 = this.f16809o.f16816g;
        if (obj2 != null && obj2.equals(obj)) {
            obj = a.f16814h;
        }
        return bVar.a(obj);
    }
}
