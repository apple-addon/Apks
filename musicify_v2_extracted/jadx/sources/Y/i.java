package Y;

import Nj.H;
import O.C1781w;
import O1.l;
import kotlin.Unit;
import p291o1.A;
import p291o1.AbstractC5558d0;
import p291o1.C5571k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i extends O0.i.c implements p391t1.a, A {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public C1781w f26528L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f26529M;

    public static final U0.d r2(i iVar, AbstractC5558d0 abstractC5558d0, p391t1.b bVar) {
        U0.d dVar;
        if (iVar.f14366H && iVar.f26529M) {
            AbstractC5558d0 abstractC5558d0F = C5571k.f(iVar);
            if (!abstractC5558d0.n1().f14366H) {
                abstractC5558d0 = null;
            }
            if (abstractC5558d0 != null && (dVar = (U0.d) bVar.invoke()) != null) {
                return dVar.k(abstractC5558d0F.N(abstractC5558d0, false).f());
            }
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [Y.g] */
    @Override // p391t1.a
    public final Object Y1(final AbstractC5558d0 abstractC5558d0, final p391t1.b bVar, p150gi.c cVar) {
        Object objE = H.e(new h(this, abstractC5558d0, bVar, new p308oi.a() { // from class: Y.g
            @Override // p308oi.a
            public final Object invoke() {
                AbstractC5558d0 abstractC5558d1 = abstractC5558d0;
                p391t1.b bVar2 = bVar;
                i iVar = this.f26510a;
                U0.d dVarR2 = i.r2(iVar, abstractC5558d1, bVar2);
                if (dVarR2 == null) {
                    return null;
                }
                C1781w c1781w = iVar.f26528L;
                if (l.b(c1781w.f14283X, 0L)) {
                    R.d.c("Expected BringIntoViewRequester to not be used before parents are placed.");
                }
                return dVarR2.k(c1781w.u2(dVarR2, c1781w.f14283X, 0L) ^ (-9223372034707292160L));
            }
        }, null), cVar);
        return objE == p129fi.a.COROUTINE_SUSPENDED ? objE : Unit.f62964a;
    }

    @Override // O0.i.c
    public final boolean g2() {
        return false;
    }

    @Override // p291o1.A
    public final void j(p252m1.A a10) {
        this.f26529M = true;
    }
}
