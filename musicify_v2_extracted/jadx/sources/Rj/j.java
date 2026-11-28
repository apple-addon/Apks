package Rj;

import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j<T> extends i<T, T> {
    public j(InterfaceC1832g interfaceC1832g, p108ei.e eVar, int i10, Pj.a aVar, int i11) {
        super((i11 & 4) != 0 ? -3 : i10, (i11 & 8) != 0 ? Pj.a.SUSPEND : aVar, interfaceC1832g, (i11 & 2) != 0 ? p108ei.f.f57341a : eVar);
    }

    @Override // Rj.g
    public final g<T> g(p108ei.e eVar, int i10, Pj.a aVar) {
        return new j(i10, aVar, this.f18480d, eVar);
    }

    @Override // Rj.g
    public final InterfaceC1832g<T> i() {
        return (InterfaceC1832g<T>) this.f18480d;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // Rj.i
    public final Object k(InterfaceC1833h<? super T> interfaceC1833h, Continuation<? super Unit> continuation) {
        Object objCollect = this.f18480d.collect((InterfaceC1833h<? super S>) interfaceC1833h, continuation);
        return objCollect == p129fi.a.COROUTINE_SUSPENDED ? objCollect : Unit.f62964a;
    }
}
