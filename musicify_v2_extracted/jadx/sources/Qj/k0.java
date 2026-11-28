package Qj;

import Nj.J0;
import java.util.List;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k0<T> implements n0<T>, InterfaceC1832g, Rj.r<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i0 f16132a;

    public k0(i0 i0Var, J0 j10) {
        this.f16132a = i0Var;
    }

    @Override // Rj.r
    public final InterfaceC1832g<T> c(p108ei.e eVar, int i10, Pj.a aVar) {
        return q0.d(this, eVar, i10, aVar);
    }

    @Override // Qj.InterfaceC1832g
    public final Object collect(InterfaceC1833h<? super T> interfaceC1833h, Continuation<?> continuation) {
        return this.f16132a.collect(interfaceC1833h, continuation);
    }

    @Override // Qj.n0
    public final List<T> d() {
        return this.f16132a.d();
    }
}
