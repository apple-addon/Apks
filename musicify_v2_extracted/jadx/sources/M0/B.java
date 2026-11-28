package M0;

import Ck.J;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B extends g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f11857e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f11858f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f11859g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p308oi.l<Object, Unit> f11860h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f11861i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(g gVar, p308oi.l<Object, Unit> lVar, boolean z10, boolean z11) {
        p308oi.l<Object, Unit> lVarE;
        super(0L, l.f11892e);
        J j10 = n.f11906a;
        this.f11857e = gVar;
        this.f11858f = z10;
        this.f11859g = z11;
        this.f11860h = n.k(lVar, (gVar == null || (lVarE = gVar.e()) == null) ? n.f11915j.f11866e : lVarE, z10);
        this.f11861i = F2.a.e();
    }

    @Override // M0.g
    public final void c() {
        g gVar;
        this.f11882c = true;
        if (!this.f11859g || (gVar = this.f11857e) == null) {
            return;
        }
        gVar.c();
    }

    @Override // M0.g
    public final l d() {
        return v().d();
    }

    @Override // M0.g
    public final p308oi.l e() {
        return this.f11860h;
    }

    @Override // M0.g
    public final boolean f() {
        return v().f();
    }

    @Override // M0.g
    public final long g() {
        return v().g();
    }

    @Override // M0.g
    public final p308oi.l<Object, Unit> i() {
        return null;
    }

    @Override // M0.g
    public final void k() {
        H1.a.p();
        throw null;
    }

    @Override // M0.g
    public final void l() {
        H1.a.p();
        throw null;
    }

    @Override // M0.g
    public final void m() {
        v().m();
    }

    @Override // M0.g
    public final void n(w wVar) {
        v().n(wVar);
    }

    @Override // M0.g
    public final g u(p308oi.l<Object, Unit> lVar) {
        p308oi.l<Object, Unit> lVarK = n.k(lVar, this.f11860h, true);
        return !this.f11858f ? n.g(v().u(null), lVarK, true) : v().u(lVarK);
    }

    public final g v() {
        g gVar = this.f11857e;
        return gVar == null ? n.f11915j : gVar;
    }
}
