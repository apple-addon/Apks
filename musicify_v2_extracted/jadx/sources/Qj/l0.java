package Qj;

import Nj.J0;
import java.util.List;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l0<T> implements x0<T>, InterfaceC1832g, Rj.r<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j0 f16135a;

    public l0(j0 j0Var, J0 j10) {
        this.f16135a = j0Var;
    }

    @Override // Rj.r
    public final InterfaceC1832g<T> c(p108ei.e eVar, int i10, Pj.a aVar) {
        return (((i10 < 0 || i10 >= 2) && i10 != -2) || aVar != Pj.a.DROP_OLDEST) ? q0.d(this, eVar, i10, aVar) : this;
    }

    @Override // Qj.InterfaceC1832g
    public final Object collect(InterfaceC1833h<? super T> interfaceC1833h, Continuation<?> continuation) {
        return this.f16135a.collect(interfaceC1833h, continuation);
    }

    @Override // Qj.n0
    public final List<T> d() {
        return this.f16135a.d();
    }

    @Override // Qj.x0
    public final T getValue() {
        return this.f16135a.getValue();
    }
}
