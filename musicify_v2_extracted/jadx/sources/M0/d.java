package M0;

import Ck.J;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p308oi.l<Object, Unit> f11876e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f11877f;

    public d(long j10, l lVar, p308oi.l<Object, Unit> lVar2, g gVar) {
        super(j10, lVar);
        this.f11876e = lVar2;
        this.f11877f = gVar;
        gVar.k();
    }

    @Override // M0.g
    public final void c() {
        if (this.f11882c) {
            return;
        }
        long j10 = this.f11881b;
        g gVar = this.f11877f;
        if (j10 != gVar.g()) {
            a();
        }
        gVar.l();
        super.c();
    }

    @Override // M0.g
    public final p308oi.l e() {
        return this.f11876e;
    }

    @Override // M0.g
    public final boolean f() {
        return true;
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
    public final void n(w wVar) {
        J j10 = n.f11906a;
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot");
    }

    @Override // M0.g
    public final g u(p308oi.l lVar) {
        return new d(this.f11881b, this.f11880a, n.k(lVar, this.f11876e, true), this.f11877f);
    }

    @Override // M0.g
    public final void m() {
    }
}
