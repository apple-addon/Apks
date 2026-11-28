package T4;

import Qj.InterfaceC1833h;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: T4.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.CachedPagingDataKt$cachedIn$5", f = "CachedPagingData.kt", l = {111}, m = "invokeSuspend")
public final class C2361k extends p150gi.i implements p308oi.q<InterfaceC1833h<? super androidx.paging.W<Object>>, Throwable, Continuation<? super Unit>, Object> {
    @Override // p308oi.q
    public final Object invoke(InterfaceC1833h<? super androidx.paging.W<Object>> interfaceC1833h, Throwable th2, Continuation<? super Unit> continuation) {
        return new C2361k(3, continuation).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        return Unit.f62964a;
    }
}
