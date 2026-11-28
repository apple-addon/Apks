package Nj;

import Uj.C2505d;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class H {
    public static final C2505d a(p108ei.e eVar) {
        if (eVar.get(InterfaceC1721r0.a.f13653a) == null) {
            eVar = eVar.plus(C1727u0.c());
        }
        return new C2505d(eVar);
    }

    public static final C2505d b() {
        L0 l0C = Gj.p.c();
        Xj.c cVar = Y.f13596a;
        return new C2505d(ei.e.a.C0675a.c(l0C, Uj.q.f22955a));
    }

    public static final void c(G g10, String str, Throwable th2) {
        d(g10, L0.a.c(str, th2));
    }

    public static final void d(G g10, CancellationException cancellationException) {
        InterfaceC1721r0 interfaceC1721r0 = (InterfaceC1721r0) g10.getCoroutineContext().get(InterfaceC1721r0.a.f13653a);
        if (interfaceC1721r0 != null) {
            interfaceC1721r0.a(cancellationException);
        } else {
            throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + g10).toString());
        }
    }

    public static final <R> Object e(p308oi.p<? super G, ? super Continuation<? super R>, ? extends Object> pVar, Continuation<? super R> continuation) {
        Uj.u uVar = new Uj.u(continuation, continuation.getContext());
        Object objL = H1.a.l(uVar, true, uVar, pVar);
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        return objL;
    }

    public static final void f(G g10) {
        C1727u0.i(g10.getCoroutineContext());
    }

    public static final boolean g(G g10) {
        InterfaceC1721r0 interfaceC1721r0 = (InterfaceC1721r0) g10.getCoroutineContext().get(InterfaceC1721r0.a.f13653a);
        if (interfaceC1721r0 != null) {
            return interfaceC1721r0.isActive();
        }
        return true;
    }
}
