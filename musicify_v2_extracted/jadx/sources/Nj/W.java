package Nj;

import Uj.C2508g;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class W<T> extends Xj.g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13592c;

    public W(int i10) {
        this.f13592c = i10;
    }

    public abstract Continuation<T> b();

    public Throwable e(Object obj) {
        C1726u c1726u = obj instanceof C1726u ? (C1726u) obj : null;
        if (c1726u != null) {
            return c1726u.f13662a;
        }
        return null;
    }

    public final void i(Throwable th2) {
        E.a(b().getContext(), new J("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th2));
    }

    public abstract Object j();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Continuation<T> continuationB = b();
            kotlin.jvm.internal.l.e(continuationB, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            C2508g c2508g = (C2508g) continuationB;
            p150gi.c cVar = c2508g.f22928e;
            Object obj = c2508g.f22930g;
            p108ei.e context = cVar.getContext();
            Object objC = Uj.C.c(context, obj);
            InterfaceC1721r0 interfaceC1721r0 = null;
            U0<?> u0C = objC != Uj.C.f22905a ? A.c(cVar, context, objC) : null;
            try {
                p108ei.e context2 = cVar.getContext();
                Object objJ = j();
                Throwable thE = e(objJ);
                if (thE == null) {
                    int i10 = this.f13592c;
                    boolean z10 = true;
                    if (i10 != 1 && i10 != 2) {
                        z10 = false;
                    }
                    if (z10) {
                        interfaceC1721r0 = (InterfaceC1721r0) context2.get(InterfaceC1721r0.a.f13653a);
                    }
                }
                if (interfaceC1721r0 != null && !interfaceC1721r0.isActive()) {
                    CancellationException cancellationExceptionI = interfaceC1721r0.i();
                    a(cancellationExceptionI);
                    cVar.resumeWith(p020ai.r.a(cancellationExceptionI));
                } else if (thE != null) {
                    cVar.resumeWith(p020ai.r.a(thE));
                } else {
                    cVar.resumeWith(h(objJ));
                }
                Unit unit = Unit.f62964a;
            } finally {
                if (u0C == null || u0C.D0()) {
                    Uj.C.a(context, objC);
                }
            }
        } catch (U e10) {
            E.a(b().getContext(), e10.f13588a);
        } catch (Throwable th2) {
            i(th2);
        }
    }

    public void a(CancellationException cancellationException) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T h(Object obj) {
        return obj;
    }
}
