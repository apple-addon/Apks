package T4;

import Qj.InterfaceC1833h;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: T4.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.CachedPagingDataKt$cachedIn$4", f = "CachedPagingData.kt", l = {109}, m = "invokeSuspend")
public final class C2360j extends p150gi.i implements p308oi.p<InterfaceC1833h<? super androidx.paging.W<Object>>, Continuation<? super Unit>, Object> {
    public C2360j() {
        throw null;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C2360j(2, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(InterfaceC1833h<? super androidx.paging.W<Object>> interfaceC1833h, Continuation<? super Unit> continuation) {
        return ((C2360j) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        return Unit.f62964a;
    }
}
