package Q;

import Qj.o0;
import Qj.q0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o0 f15575a = q0.b(0, 16, Pj.a.DROP_OLDEST, 1);

    @Override // Q.k
    public final boolean a(j jVar) {
        return this.f15575a.a(jVar);
    }

    @Override // Q.k
    public final Object b(j jVar, Continuation<? super Unit> continuation) throws Throwable {
        Object objEmit = this.f15575a.emit(jVar, continuation);
        return objEmit == p129fi.a.COROUTINE_SUSPENDED ? objEmit : Unit.f62964a;
    }

    @Override // Q.k
    public final o0 c() {
        return this.f15575a;
    }
}
