package p132g0;

import Ck.q0;
import O1.j;
import O1.k;
import O1.l;
import O1.n;
import S1.S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q implements S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q0 f58433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l f58434b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public n f58435c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public l f58436d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public j f58437e;

    public q(q0 q0Var) {
        this.f58433a = q0Var;
    }

    @Override // S1.S
    public final long a(k kVar, long j10, n nVar, long j11) {
        j jVar = this.f58437e;
        if (jVar != null) {
            l lVar = this.f58434b;
            if ((lVar == null ? false : l.b(lVar.f14406a, j10)) && this.f58435c == nVar) {
                l lVar2 = this.f58436d;
                if (lVar2 != null ? l.b(lVar2.f14406a, j11) : false) {
                    return jVar.f14400a;
                }
            }
        }
        long jA = this.f58433a.a(kVar, j10, nVar, j11);
        this.f58434b = new l(j10);
        this.f58435c = nVar;
        this.f58436d = new l(j11);
        this.f58437e = new j(jA);
        return jA;
    }
}
