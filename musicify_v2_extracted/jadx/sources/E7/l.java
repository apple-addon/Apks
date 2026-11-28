package E7;

import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class l implements InterfaceC1832g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3232a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3233b;

    public l(Rj.k kVar) {
        this.f3233b = kVar;
    }

    /* JADX WARN: Type inference failed for: r2v6, types: [gi.i, oi.q] */
    @Override // Qj.InterfaceC1832g
    public final Object collect(InterfaceC1833h interfaceC1833h, Continuation continuation) {
        switch (this.f3232a) {
            case 0:
                Object objCollect = ((Rj.k) this.f3233b).collect(new k(interfaceC1833h), continuation);
                return objCollect == p129fi.a.COROUTINE_SUSPENDED ? objCollect : Unit.f62964a;
            default:
                Rj.q qVar = new Rj.q((p150gi.i) this.f3233b, interfaceC1833h, null);
                Rj.p pVar = new Rj.p(continuation, continuation.getContext());
                Object objL = H1.a.l(pVar, true, pVar, qVar);
                return objL == p129fi.a.COROUTINE_SUSPENDED ? objL : Unit.f62964a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public l(p308oi.q qVar) {
        this.f3233b = (p150gi.i) qVar;
    }
}
