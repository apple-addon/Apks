package Rj;

import Qj.InterfaceC1833h;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class y<T> implements InterfaceC1833h<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Pj.t f18543a;

    public y(Pj.t tVar) {
        this.f18543a = tVar;
    }

    @Override // Qj.InterfaceC1833h
    public final Object emit(T t9, Continuation<? super Unit> continuation) {
        Object objI = this.f18543a.I(t9, continuation);
        return objI == p129fi.a.COROUTINE_SUSPENDED ? objI : Unit.f62964a;
    }
}
