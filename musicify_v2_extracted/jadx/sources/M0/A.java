package M0;

import Ck.J;
import F.L;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A extends C1640b {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C1640b f11851o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f11852p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f11853q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public p308oi.l<Object, Unit> f11854r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public p308oi.l<Object, Unit> f11855s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final long f11856t;

    /* JADX WARN: Illegal instructions before constructor call */
    public A(C1640b c1640b, p308oi.l<Object, Unit> lVar, p308oi.l<Object, Unit> lVar2, boolean z10, boolean z11) {
        p308oi.l<Object, Unit> lVarI;
        p308oi.l<Object, Unit> lVarE;
        J j10 = n.f11906a;
        super(0L, l.f11892e, n.k(lVar, (c1640b == null || (lVarE = c1640b.e()) == null) ? n.f11915j.f11866e : lVarE, z10), n.l(lVar2, (c1640b == null || (lVarI = c1640b.i()) == null) ? n.f11915j.f11867f : lVarI));
        this.f11851o = c1640b;
        this.f11852p = z10;
        this.f11853q = z11;
        this.f11854r = this.f11866e;
        this.f11855s = this.f11867f;
        this.f11856t = F2.a.e();
    }

    @Override // M0.C1640b
    public final void B(L<w> l) {
        H1.a.p();
        throw null;
    }

    @Override // M0.C1640b
    public final C1640b C(p308oi.l<Object, Unit> lVar, p308oi.l<Object, Unit> lVar2) {
        p308oi.l<Object, Unit> lVarK = n.k(lVar, this.f11854r, true);
        p308oi.l<Object, Unit> lVarL = n.l(lVar2, this.f11855s);
        return !this.f11852p ? new A(D().C(null, lVarL), lVarK, lVarL, false, true) : D().C(lVarK, lVarL);
    }

    public final C1640b D() {
        C1640b c1640b = this.f11851o;
        return c1640b == null ? n.f11915j : c1640b;
    }

    @Override // M0.C1640b, M0.g
    public final void c() {
        C1640b c1640b;
        this.f11882c = true;
        if (!this.f11853q || (c1640b = this.f11851o) == null) {
            return;
        }
        c1640b.c();
    }

    @Override // M0.g
    public final l d() {
        return D().d();
    }

    @Override // M0.C1640b, M0.g
    public final p308oi.l e() {
        return this.f11854r;
    }

    @Override // M0.C1640b, M0.g
    public final boolean f() {
        return D().f();
    }

    @Override // M0.g
    public final long g() {
        return D().g();
    }

    @Override // M0.C1640b, M0.g
    public final int h() {
        return D().h();
    }

    @Override // M0.C1640b, M0.g
    public final p308oi.l<Object, Unit> i() {
        return this.f11855s;
    }

    @Override // M0.C1640b, M0.g
    public final void k() {
        H1.a.p();
        throw null;
    }

    @Override // M0.C1640b, M0.g
    public final void l() {
        H1.a.p();
        throw null;
    }

    @Override // M0.C1640b, M0.g
    public final void m() {
        D().m();
    }

    @Override // M0.C1640b, M0.g
    public final void n(w wVar) {
        D().n(wVar);
    }

    @Override // M0.g
    public final void r(l lVar) {
        H1.a.p();
        throw null;
    }

    @Override // M0.g
    public final void s(long j10) {
        H1.a.p();
        throw null;
    }

    @Override // M0.C1640b, M0.g
    public final void t(int i10) {
        D().t(i10);
    }

    @Override // M0.C1640b, M0.g
    public final g u(p308oi.l<Object, Unit> lVar) {
        p308oi.l<Object, Unit> lVarK = n.k(lVar, this.f11854r, true);
        return !this.f11852p ? n.g(D().u(null), lVarK, true) : D().u(lVarK);
    }

    @Override // M0.C1640b
    public final i w() {
        return D().w();
    }

    @Override // M0.C1640b
    public final L<w> x() {
        return D().x();
    }

    @Override // M0.C1640b
    /* JADX INFO: renamed from: y */
    public final p308oi.l<Object, Unit> e() {
        return this.f11854r;
    }
}
