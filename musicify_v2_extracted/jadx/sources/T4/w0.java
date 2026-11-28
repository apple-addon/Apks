package T4;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.SuspendingPagingSourceFactory$create$2", f = "SuspendingPagingSourceFactory.kt", l = {}, m = "invokeSuspend")
public final class w0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super androidx.paging.b0<Object, Object>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x0<Object, Object> f21133a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(x0<Object, Object> x0Var, Continuation<? super w0> continuation) {
        super(2, continuation);
        this.f21133a = x0Var;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new w0(this.f21133a, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super androidx.paging.b0<Object, Object>> continuation) {
        return ((w0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        return this.f21133a.f21136b.invoke();
    }
}
