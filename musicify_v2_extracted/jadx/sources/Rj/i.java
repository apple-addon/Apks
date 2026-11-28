package Rj;

import Nj.C1732x;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import Uj.C;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class i<S, T> extends g<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final InterfaceC1832g<S> f18480d;

    public i(int i10, Pj.a aVar, InterfaceC1832g interfaceC1832g, p108ei.e eVar) {
        super(eVar, i10, aVar);
        this.f18480d = interfaceC1832g;
    }

    @Override // Rj.g, Qj.InterfaceC1832g
    public final Object collect(InterfaceC1833h<? super T> interfaceC1833h, Continuation<? super Unit> continuation) {
        if (this.f18475b == -3) {
            p108ei.e context = continuation.getContext();
            Boolean bool = Boolean.FALSE;
            C1732x c1732x = new C1732x(0);
            p108ei.e eVar = this.f18474a;
            p108ei.e eVarPlus = !((Boolean) eVar.fold(bool, c1732x)).booleanValue() ? context.plus(eVar) : Nj.A.a(context, eVar, false);
            if (kotlin.jvm.internal.l.c(eVarPlus, context)) {
                Object objK = k(interfaceC1833h, continuation);
                return objK == p129fi.a.COROUTINE_SUSPENDED ? objK : Unit.f62964a;
            }
            ei.d.a aVar = ei.d.a.f57340a;
            if (kotlin.jvm.internal.l.c(eVarPlus.get(aVar), context.get(aVar))) {
                p108ei.e context2 = continuation.getContext();
                if (!(interfaceC1833h instanceof y) && !(interfaceC1833h instanceof t)) {
                    interfaceC1833h = new B(interfaceC1833h, context2);
                }
                Object objD = E5.c.d(eVarPlus, interfaceC1833h, C.b(eVarPlus), new h(this, null), continuation);
                return objD == p129fi.a.COROUTINE_SUSPENDED ? objD : Unit.f62964a;
            }
        }
        Object objCollect = super.collect(interfaceC1833h, continuation);
        return objCollect == p129fi.a.COROUTINE_SUSPENDED ? objCollect : Unit.f62964a;
    }

    @Override // Rj.g
    public final Object f(Pj.t<? super T> tVar, Continuation<? super Unit> continuation) {
        Object objK = k(new y(tVar), continuation);
        return objK == p129fi.a.COROUTINE_SUSPENDED ? objK : Unit.f62964a;
    }

    public abstract Object k(InterfaceC1833h<? super T> interfaceC1833h, Continuation<? super Unit> continuation);

    @Override // Rj.g
    public final String toString() {
        return this.f18480d + " -> " + super.toString();
    }
}
