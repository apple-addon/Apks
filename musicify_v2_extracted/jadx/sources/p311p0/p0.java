package p311p0;

import C4.f;
import E1.B;
import E1.L;
import E1.Z;
import M0.g;
import Nj.C1699g;
import Nj.C1727u0;
import Nj.G;
import Nj.I;
import Nj.J0;
import Sa.C;
import T0.A;
import U0.c;
import android.content.ClipDescription;
import com.apple.android.music.library3.N0;
import kotlin.Pair;
import kotlin.Unit;
import p020ai.r;
import p024b0.C3018k1;
import p024b0.F0;
import p024b0.G0;
import p024b0.InterfaceC3024m1;
import p024b0.O1;
import p024b0.U0;
import p024b0.Z1;
import p024b0.b2;
import p153h0.q;
import p308oi.l;
import p312p1.InterfaceC5669l0;
import p312p1.e1;
import p506z0.C0;
import p507z1.C7015c;
import p507z1.Q;
import p507z1.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p0 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final b f67655A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final a f67656B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f67657C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z1 f67658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public B f67659b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public l<? super L, Unit> f67660c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public U0 f67661d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0 f67662e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Z f67663f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p308oi.a<Unit> f67664g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public InterfaceC5669l0 f67665h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public G f67666i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public InterfaceC5635s f67667j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public e1 f67668k;
    public p069d1.a l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public A f67669m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final C0 f67670n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C0 f67671o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f67672p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public W f67673q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f67674r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final C0 f67675s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final C0 f67676t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f67677u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public L f67678v;
    public d0 w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public W f67679x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final C0 f67680y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final q f67681z;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC5634q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f67682a = true;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public W f67683b;

        public a() {
        }

        @Override // p311p0.InterfaceC5634q
        public final void a() {
            if (this.f67682a) {
                p0.b(p0.this, this.f67683b);
            }
        }

        @Override // p311p0.InterfaceC5634q
        public final boolean b(long j10) {
            U0 u9;
            p0 p0Var = p0.this;
            if (!p0Var.k() || p0Var.n().f3071a.f86347b.length() == 0 || (u9 = p0Var.f67661d) == null || u9.d() == null) {
                return false;
            }
            f(p0Var.n(), j10, false, E.a.f67503a);
            return true;
        }

        @Override // p311p0.InterfaceC5634q
        public final boolean c(long j10, E e10, int i10) {
            U0 u9;
            p0 p0Var = p0.this;
            if (!p0Var.k() || p0Var.n().f3071a.f86347b.length() == 0 || (u9 = p0Var.f67661d) == null || u9.d() == null) {
                return false;
            }
            A a10 = p0Var.f67669m;
            if (a10 != null) {
                A.a(a10);
            }
            p0Var.f67672p = j10;
            p0Var.f67677u = -1;
            p0Var.h(true);
            long jF = f(p0Var.n(), p0Var.f67672p, true, e10);
            if (i10 >= 2) {
                this.f67682a = true;
                this.f67683b = new W(jF);
            }
            return true;
        }

        @Override // p311p0.InterfaceC5634q
        public final boolean d(long j10, E e10) {
            U0 u9;
            p0 p0Var = p0.this;
            if (!p0Var.k() || p0Var.n().f3071a.f86347b.length() == 0 || (u9 = p0Var.f67661d) == null || u9.d() == null) {
                return false;
            }
            f(p0Var.n(), j10, false, e10);
            return true;
        }

        @Override // p311p0.InterfaceC5634q
        public final boolean e(long j10) {
            p0 p0Var = p0.this;
            U0 u9 = p0Var.f67661d;
            if (u9 == null || u9.d() == null || !p0Var.k()) {
                return false;
            }
            p0Var.f67677u = -1;
            A a10 = p0Var.f67669m;
            if (a10 != null) {
                A.a(a10);
            }
            f(p0Var.n(), j10, false, E.a.f67503a);
            return true;
        }

        public final long f(L l, long j10, boolean z10, E e10) {
            long jC = p0.c(p0.this, l, j10, z10, false, e10, false);
            if (!W.b(jC, this.f67683b)) {
                this.f67682a = false;
            }
            p0.this.q(W.d(jC) ? G0.Cursor : G0.Selection);
            return jC;
        }
    }

    public p0() {
        this(null);
    }

    public static final Pair a(p0 p0Var) {
        String str;
        W w;
        C7015c c7015cM = p0Var.m();
        if (c7015cM == null || (str = c7015cM.f86347b) == null || (w = p0Var.f67679x) == null) {
            return null;
        }
        B b10 = p0Var.f67659b;
        long j10 = w.f86329a;
        return new Pair(str, new W(C1727u0.d(b10.b((int) (j10 >> 32)), p0Var.f67659b.b((int) (4294967295L & j10)))));
    }

    public static final void b(p0 p0Var, W w) {
        C7015c c7015cM;
        String str;
        G g10;
        if (w == null) {
            p0Var.getClass();
            return;
        }
        InterfaceC5635s interfaceC5635s = p0Var.f67667j;
        if (interfaceC5635s == null || (c7015cM = p0Var.m()) == null || (str = c7015cM.f86347b) == null) {
            return;
        }
        B b10 = p0Var.f67659b;
        long j10 = w.f86329a;
        long jD = C1727u0.d(b10.b((int) (j10 >> 32)), b10.b((int) (j10 & 4294967295L)));
        if (str.length() <= 0 || W.d(jD) || (g10 = p0Var.f67666i) == null) {
            return;
        }
        C1699g.c(g10, null, null, new o0(interfaceC5635s, str, jD, w, p0Var, b10, null), 3);
    }

    public static final long c(p0 p0Var, L l, long j10, boolean z10, boolean z11, E e10, boolean z12) {
        O1 o1D;
        int i10;
        p069d1.a aVar;
        U0 u9 = p0Var.f67661d;
        if (u9 == null || (o1D = u9.d()) == null) {
            return W.f86327b;
        }
        B b10 = p0Var.f67659b;
        long j11 = l.f3072b;
        int i11 = W.f86328c;
        int iB = b10.b((int) (j11 >> 32));
        B b11 = p0Var.f67659b;
        long j12 = l.f3072b;
        long jD = C1727u0.d(iB, b11.b((int) (j12 & 4294967295L)));
        boolean z13 = false;
        int iB2 = o1D.b(j10, false);
        int i12 = (z11 || z10) ? iB2 : (int) (jD >> 32);
        int i13 = (!z11 || z10) ? iB2 : (int) (jD & 4294967295L);
        d0 d0Var = p0Var.w;
        if (z10 || d0Var == null || (i10 = p0Var.f67677u) == -1) {
            i10 = -1;
        }
        d0 d0VarA = T.a(o1D.f34333a, i12, i13, i10, jD, z10, z11);
        if (d0VarA.b(d0Var)) {
            p0Var.w = d0VarA;
            p0Var.f67677u = iB2;
            D dC = e10.c(d0VarA);
            long jD2 = C1727u0.d(p0Var.f67659b.a(dC.f67497a.f67501b), p0Var.f67659b.a(dC.f67498b.f67501b));
            if (!W.c(jD2, j12)) {
                boolean z14 = W.h(jD2) != W.h(j12) && W.c(C1727u0.d((int) (4294967295L & jD2), (int) (jD2 >> 32)), j12);
                boolean z15 = W.d(jD2) && W.d(j12);
                C7015c c7015c = l.f3071a;
                if (z12 && c7015c.f86347b.length() > 0 && !z14 && !z15 && (aVar = p0Var.l) != null) {
                    aVar.a(9);
                }
                p0Var.f67660c.invoke(e(c7015c, jD2));
                p0Var.f67679x = new W(jD2);
                if (!z12) {
                    p0Var.t(!W.d(jD2));
                }
                U0 u10 = p0Var.f67661d;
                if (u10 != null) {
                    u10.f34405q.setValue(Boolean.valueOf(z12));
                }
                U0 u11 = p0Var.f67661d;
                if (u11 != null) {
                    u11.f34401m.setValue(Boolean.valueOf(!W.d(jD2) && y0.a(p0Var, true)));
                }
                U0 u12 = p0Var.f67661d;
                if (u12 != null) {
                    u12.f34402n.setValue(Boolean.valueOf(!W.d(jD2) && y0.a(p0Var, false)));
                }
                U0 u13 = p0Var.f67661d;
                if (u13 != null) {
                    if (W.d(jD2) && y0.a(p0Var, true)) {
                        z13 = true;
                    }
                    u13.f34403o.setValue(Boolean.valueOf(z13));
                }
                return jD2;
            }
        }
        return j12;
    }

    public static L e(C7015c c7015c, long j10) {
        return new L(c7015c, j10, (W) null);
    }

    public final J0 d(boolean z10) {
        G g10 = this.f67666i;
        if (g10 != null) {
            return C1699g.c(g10, null, I.UNDISPATCHED, new k0(this, z10, null), 1);
        }
        return null;
    }

    public final void f() {
        G g10 = this.f67666i;
        if (g10 != null) {
            C1699g.c(g10, null, I.UNDISPATCHED, new m0(this, null), 1);
        }
    }

    public final void g(c cVar) {
        if (!W.d(n().f3072b)) {
            U0 u9 = this.f67661d;
            O1 o1D = u9 != null ? u9.d() : null;
            int iF = (cVar == null || o1D == null) ? W.f(n().f3072b) : this.f67659b.a(o1D.b(cVar.f21743a, true));
            L lA = L.a(n(), null, C1727u0.d(iF, iF), 5);
            this.f67660c.invoke(lA);
            this.f67679x = new W(lA.f3072b);
        }
        q((cVar == null || n().f3071a.f86347b.length() <= 0) ? G0.None : G0.Cursor);
        t(false);
    }

    public final void h(boolean z10) {
        A a10;
        U0 u9 = this.f67661d;
        if (u9 != null && !u9.b() && (a10 = this.f67669m) != null) {
            A.a(a10);
        }
        this.f67678v = n();
        t(z10);
        q(G0.Selection);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final c i() {
        return (c) this.f67676t.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean j() {
        return ((Boolean) this.f67670n.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean k() {
        return ((Boolean) this.f67671o.getValue()).booleanValue();
    }

    public final long l(boolean z10) {
        O1 o1D;
        long j10;
        U0 u9 = this.f67661d;
        if (u9 == null || (o1D = u9.d()) == null) {
            return 9205357640488583168L;
        }
        Q q2 = o1D.f34333a;
        C7015c c7015cM = m();
        if (c7015cM == null) {
            return 9205357640488583168L;
        }
        if (!kotlin.jvm.internal.l.c(c7015cM.f86347b, q2.f86313a.f86303a.f86347b)) {
            return 9205357640488583168L;
        }
        L lN = n();
        if (z10) {
            long j11 = lN.f3072b;
            int i10 = W.f86328c;
            j10 = j11 >> 32;
        } else {
            long j12 = lN.f3072b;
            int i11 = W.f86328c;
            j10 = j12 & 4294967295L;
        }
        return N0.h(q2, this.f67659b.b((int) j10), z10, W.h(n().f3072b));
    }

    public final C7015c m() {
        C3018k1 c3018k1;
        U0 u9 = this.f67661d;
        if (u9 == null || (c3018k1 = u9.f34390a) == null) {
            return null;
        }
        return c3018k1.f34566a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final L n() {
        return (L) this.f67662e.getValue();
    }

    public final void o() {
        this.f67681z.a();
    }

    public final void p() {
        G g10 = this.f67666i;
        if (g10 != null) {
            C1699g.c(g10, null, I.UNDISPATCHED, new q0(this, null), 1);
        }
    }

    public final void q(G0 g10) {
        U0 u9 = this.f67661d;
        if (u9 != null) {
            if (u9.a() == g10) {
                u9 = null;
            }
            if (u9 != null) {
                u9.f34400k.setValue(g10);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r() {
        U0 u9;
        g gVarA = g.a.a();
        l<Object, Unit> lVarE = gVarA != null ? gVarA.e() : null;
        g gVarB = g.a.b(gVarA);
        try {
            if (k() && ((u9 = this.f67661d) == null || ((Boolean) u9.f34405q.getValue()).booleanValue())) {
                Unit unit = Unit.f62964a;
                g.a.d(gVarA, gVarB, lVarE);
                this.f67681z.b();
                return;
            }
            g.a.d(gVarA, gVarB, lVarE);
        } catch (Throwable th2) {
            g.a.d(gVarA, gVarB, lVarE);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object s(p150gi.c cVar) {
        r0 r0Var;
        if (cVar instanceof r0) {
            r0Var = (r0) cVar;
            int i10 = r0Var.f67694d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                r0Var.f67694d = i10 - Integer.MIN_VALUE;
            } else {
                r0Var = new r0(this, cVar);
            }
        } else {
            r0Var = new r0(this, cVar);
        }
        Object objValueOf = r0Var.f67692b;
        Object obj = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = r0Var.f67694d;
        if (i11 == 0) {
            r.b(objValueOf);
            InterfaceC5669l0 interfaceC5669l0 = this.f67665h;
            if (interfaceC5669l0 != null) {
                r0Var.f67691a = this;
                r0Var.f67694d = 1;
                ClipDescription primaryClipDescription = interfaceC5669l0.c().getPrimaryClipDescription();
                objValueOf = Boolean.valueOf(primaryClipDescription != null && primaryClipDescription.hasMimeType("text/*"));
                if (objValueOf == obj) {
                    return obj;
                }
            }
            return Unit.f62964a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this = r0Var.f67691a;
        r.b(objValueOf);
        Boolean bool = (Boolean) objValueOf;
        bool.getClass();
        this.f67680y.setValue(bool);
        return Unit.f62964a;
    }

    public final void t(boolean z10) {
        U0 u9 = this.f67661d;
        if (u9 != null) {
            u9.l.setValue(Boolean.valueOf(z10));
        }
        if (z10) {
            r();
        } else {
            o();
        }
    }

    public p0(Z1 z10) {
        this.f67658a = z10;
        this.f67659b = b2.f34474a;
        this.f67660c = new C(7);
        this.f67662e = f.h(new L(7, 0L, (String) null));
        this.f67663f = Z.a.f3106a;
        Boolean bool = Boolean.TRUE;
        this.f67670n = f.h(bool);
        this.f67671o = f.h(bool);
        this.f67672p = 0L;
        this.f67674r = 0L;
        this.f67675s = f.h(null);
        this.f67676t = f.h(null);
        this.f67677u = -1;
        this.f67678v = new L(7, 0L, (String) null);
        this.f67680y = f.h(Boolean.FALSE);
        this.f67681z = new q();
        this.f67655A = new b();
        this.f67656B = new a();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC3024m1 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public W f67686b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f67685a = true;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public E f67687c = E.a.f67503a;

        public b() {
        }

        @Override // p024b0.InterfaceC3024m1
        public final void a() {
            f();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p024b0.InterfaceC3024m1
        public final void c(long j10, E e10) {
            long j11;
            O1 o1D;
            O1 o1D2;
            p0 p0Var = p0.this;
            if (p0Var.k()) {
                C0 c10 = p0Var.f67675s;
                if (((F0) c10.getValue()) != null) {
                    return;
                }
                c10.setValue(F0.SelectionEnd);
                p0Var.f67677u = -1;
                this.f67685a = true;
                this.f67687c = e10;
                p0Var.o();
                U0 u9 = p0Var.f67661d;
                if (u9 == null || (o1D2 = u9.d()) == null || !o1D2.c(j10)) {
                    j11 = j10;
                    U0 u10 = p0Var.f67661d;
                    if (u10 != null && (o1D = u10.d()) != null) {
                        int iA = p0Var.f67659b.a(o1D.b(j11, true));
                        L lE = p0.e(p0Var.n().f3071a, C1727u0.d(iA, iA));
                        p0Var.h(false);
                        p069d1.a aVar = p0Var.l;
                        if (aVar != null) {
                            aVar.a(9);
                        }
                        p0Var.f67660c.invoke(lE);
                        p0Var.f67679x = new W(lE.f3072b);
                    }
                    this.f67685a = false;
                } else {
                    if (p0Var.n().f3071a.f86347b.length() == 0) {
                        return;
                    }
                    p0Var.h(false);
                    long jC = p0.c(p0Var, L.a(p0Var.n(), null, W.f86327b, 5), j10, true, false, this.f67687c, true);
                    j11 = j10;
                    p0Var.f67673q = new W(jC);
                    this.f67686b = new W(jC);
                }
                p0Var.q(G0.None);
                p0Var.f67672p = j11;
                p0Var.f67676t.setValue(new c(j11));
                p0Var.f67674r = 0L;
            }
        }

        /* JADX WARN: Code duplicated, block: B:21:0x008e  */
        /* JADX WARN: Code duplicated, block: B:23:0x0092  */
        /* JADX WARN: Code duplicated, block: B:24:0x009a  */
        @Override // p024b0.InterfaceC3024m1
        public final void e(long j10) {
            O1 o1D;
            W w;
            int iB;
            long jC;
            p0 p0Var = p0.this;
            if (!p0Var.k() || p0Var.n().f3071a.f86347b.length() == 0) {
                return;
            }
            p0Var.f67674r = c.f(p0Var.f67674r, j10);
            U0 u9 = p0Var.f67661d;
            if (u9 != null && (o1D = u9.d()) != null) {
                p0Var.f67676t.setValue(new c(c.f(p0Var.f67672p, p0Var.f67674r)));
                if (p0Var.f67673q == null) {
                    c cVarI = p0Var.i();
                    kotlin.jvm.internal.l.d(cVarI);
                    if (o1D.c(cVarI.f21743a)) {
                        w = p0Var.f67673q;
                        if (w != null) {
                            iB = (int) (w.f86329a >> 32);
                        } else {
                            iB = o1D.b(p0Var.f67672p, false);
                        }
                        c cVarI2 = p0Var.i();
                        kotlin.jvm.internal.l.d(cVarI2);
                        int iB2 = o1D.b(cVarI2.f21743a, false);
                        if (p0Var.f67673q != null && iB == iB2) {
                            return;
                        }
                        L lN = p0Var.n();
                        c cVarI3 = p0Var.i();
                        kotlin.jvm.internal.l.d(cVarI3);
                        jC = p0.c(p0Var, lN, cVarI3.f21743a, false, false, this.f67687c, true);
                    } else {
                        int iA = p0Var.f67659b.a(o1D.b(p0Var.f67672p, true));
                        B b10 = p0Var.f67659b;
                        c cVarI4 = p0Var.i();
                        kotlin.jvm.internal.l.d(cVarI4);
                        E e10 = iA == b10.a(o1D.b(cVarI4.f21743a, true)) ? E.a.f67503a : E.a.f67505c;
                        L lN2 = p0Var.n();
                        c cVarI5 = p0Var.i();
                        kotlin.jvm.internal.l.d(cVarI5);
                        jC = p0.c(p0Var, lN2, cVarI5.f21743a, false, false, e10, true);
                    }
                } else {
                    w = p0Var.f67673q;
                    if (w != null) {
                        iB = (int) (w.f86329a >> 32);
                    } else {
                        iB = o1D.b(p0Var.f67672p, false);
                    }
                    c cVarI6 = p0Var.i();
                    kotlin.jvm.internal.l.d(cVarI6);
                    int iB3 = o1D.b(cVarI6.f21743a, false);
                    if (p0Var.f67673q != null) {
                    }
                    L lN3 = p0Var.n();
                    c cVarI7 = p0Var.i();
                    kotlin.jvm.internal.l.d(cVarI7);
                    jC = p0.c(p0Var, lN3, cVarI7.f21743a, false, false, this.f67687c, true);
                }
                this.f67686b = new W(jC);
                if (!W.b(jC, p0Var.f67673q)) {
                    this.f67685a = false;
                }
            }
            p0Var.t(false);
        }

        public final void f() {
            p0 p0Var = p0.this;
            p0Var.f67675s.setValue(null);
            p0Var.f67676t.setValue(null);
            this.f67687c = E.a.f67503a;
            p0Var.t(true);
            W w = this.f67686b;
            boolean zD = W.d(w != null ? w.f86329a : p0Var.n().f3072b);
            p0Var.q(zD ? G0.Cursor : G0.Selection);
            U0 u9 = p0Var.f67661d;
            if (u9 != null) {
                u9.f34401m.setValue(Boolean.valueOf(!zD && y0.a(p0Var, true)));
            }
            U0 u10 = p0Var.f67661d;
            if (u10 != null) {
                u10.f34402n.setValue(Boolean.valueOf(!zD && y0.a(p0Var, false)));
            }
            U0 u11 = p0Var.f67661d;
            if (u11 != null) {
                u11.f34403o.setValue(Boolean.valueOf(zD && y0.a(p0Var, true)));
            }
            if (this.f67685a) {
                p0.b(p0Var, p0Var.f67673q);
            }
            p0Var.f67673q = null;
        }

        @Override // p024b0.InterfaceC3024m1
        public final void onCancel() {
            f();
        }

        @Override // p024b0.InterfaceC3024m1
        public final void b() {
        }

        @Override // p024b0.InterfaceC3024m1
        public final void d() {
        }
    }
}
