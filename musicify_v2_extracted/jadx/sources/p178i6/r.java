package p178i6;

import Nj.C1699g;
import Nj.C1708k0;
import Nj.InterfaceC1721r0;
import Nj.Y;
import Uj.q;
import X5.n;
import Xj.c;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.B;
import androidx.lifecycle.C;
import java.util.concurrent.CancellationException;
import p219k6.b;
import p276n6.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f59667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f59668b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b<?> f59669c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AbstractC2922u f59670d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final InterfaceC1721r0 f59671e;

    public r(n nVar, g gVar, b bVar, AbstractC2922u abstractC2922u, InterfaceC1721r0 interfaceC1721r0) {
        this.f59667a = nVar;
        this.f59668b = gVar;
        this.f59669c = bVar;
        this.f59670d = abstractC2922u;
        this.f59671e = interfaceC1721r0;
    }

    @Override // p178i6.m
    public final void m() {
        b<?> bVar = this.f59669c;
        if (bVar.getView().isAttachedToWindow()) {
            return;
        }
        t tVarC = g.c(bVar.getView());
        r rVar = tVarC.f59676d;
        if (rVar != null) {
            rVar.f59671e.a(null);
            b<?> bVar2 = rVar.f59669c;
            boolean z10 = bVar2 instanceof B;
            AbstractC2922u abstractC2922u = rVar.f59670d;
            if (z10) {
                abstractC2922u.d((B) bVar2);
            }
            abstractC2922u.d(rVar);
        }
        tVarC.f59676d = this;
        throw new CancellationException("'ViewTarget.view' must be attached to a window.");
    }

    @Override // androidx.lifecycle.InterfaceC2910h
    public final void onDestroy(C c10) {
        t tVarC = g.c(this.f59669c.getView());
        synchronized (tVarC) {
            InterfaceC1721r0 interfaceC1721r0 = tVarC.f59675c;
            if (interfaceC1721r0 != null) {
                interfaceC1721r0.a(null);
            }
            C1708k0 c1708k0 = C1708k0.f13636a;
            c cVar = Y.f13596a;
            tVarC.f59675c = C1699g.c(c1708k0, q.f22955a.z0(), null, new s(tVarC, null), 2);
            tVarC.f59674b = null;
        }
    }

    @Override // p178i6.m
    public final void start() {
        AbstractC2922u abstractC2922u = this.f59670d;
        abstractC2922u.a(this);
        b<?> bVar = this.f59669c;
        if (bVar instanceof B) {
            B b10 = (B) bVar;
            abstractC2922u.d(b10);
            abstractC2922u.a(b10);
        }
        t tVarC = g.c(bVar.getView());
        r rVar = tVarC.f59676d;
        if (rVar != null) {
            rVar.f59671e.a(null);
            b<?> bVar2 = rVar.f59669c;
            boolean z10 = bVar2 instanceof B;
            AbstractC2922u abstractC2922u2 = rVar.f59670d;
            if (z10) {
                abstractC2922u2.d((B) bVar2);
            }
            abstractC2922u2.d(rVar);
        }
        tVarC.f59676d = this;
    }
}
