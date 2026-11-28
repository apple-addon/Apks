package T4;

import Qj.InterfaceC1833h;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.MulticastedPagingData$asPagingData$2", f = "CachedPagingData.kt", l = {53}, m = "invokeSuspend")
public final class F extends p150gi.i implements p308oi.q<InterfaceC1833h<? super androidx.paging.C<Object>>, Throwable, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ G<Object> f20848a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(G<Object> g10, Continuation<? super F> continuation) {
        super(3, continuation);
        this.f20848a = g10;
    }

    @Override // p308oi.q
    public final Object invoke(InterfaceC1833h<? super androidx.paging.C<Object>> interfaceC1833h, Throwable th2, Continuation<? super Unit> continuation) {
        return new F(this.f20848a, continuation).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        this.f20848a.getClass();
        return Unit.f62964a;
    }
}
