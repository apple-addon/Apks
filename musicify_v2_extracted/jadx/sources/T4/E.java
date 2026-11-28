package T4;

import Qj.InterfaceC1833h;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.MulticastedPagingData$asPagingData$1", f = "CachedPagingData.kt", l = {51}, m = "invokeSuspend")
public final class E extends p150gi.i implements p308oi.p<InterfaceC1833h<? super androidx.paging.C<Object>>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ G<Object> f20847a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(G<Object> g10, Continuation<? super E> continuation) {
        super(2, continuation);
        this.f20847a = g10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new E(this.f20847a, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(InterfaceC1833h<? super androidx.paging.C<Object>> interfaceC1833h, Continuation<? super Unit> continuation) {
        return ((E) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        this.f20847a.getClass();
        return Unit.f62964a;
    }
}
