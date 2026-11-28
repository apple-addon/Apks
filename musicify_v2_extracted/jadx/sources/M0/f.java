package M0;

import Ck.J;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f extends g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p308oi.l<Object, Unit> f11878e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11879f;

    public f(long j10, l lVar, p308oi.l<Object, Unit> lVar2) {
        super(j10, lVar);
        this.f11878e = lVar2;
        this.f11879f = 1;
    }

    @Override // M0.g
    public final void c() {
        if (this.f11882c) {
            return;
        }
        l();
        super.c();
    }

    @Override // M0.g
    public final p308oi.l e() {
        return this.f11878e;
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
        this.f11879f++;
    }

    @Override // M0.g
    public final void l() {
        int i10 = this.f11879f - 1;
        this.f11879f = i10;
        if (i10 == 0) {
            a();
        }
    }

    @Override // M0.g
    public final void n(w wVar) {
        J j10 = n.f11906a;
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot");
    }

    @Override // M0.g
    public final g u(p308oi.l<Object, Unit> lVar) {
        n.c(this);
        return new d(this.f11881b, this.f11880a, n.k(lVar, this.f11878e, true), this);
    }

    @Override // M0.g
    public final void m() {
    }
}
