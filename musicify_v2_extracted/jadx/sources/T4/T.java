package T4;

import Qj.InterfaceC1833h;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.PageFetcherSnapshotState$consumeAppendGenerationIdAsFlow$1", f = "PageFetcherSnapshotState.kt", l = {}, m = "invokeSuspend")
public final class T extends p150gi.i implements p308oi.p<InterfaceC1833h<? super Integer>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.N<Object, Object> f20908a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T(androidx.paging.N<Object, Object> n10, Continuation<? super T> continuation) {
        super(2, continuation);
        this.f20908a = n10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new T(this.f20908a, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(InterfaceC1833h<? super Integer> interfaceC1833h, Continuation<? super Unit> continuation) {
        return ((T) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        androidx.paging.N<Object, Object> n10 = this.f20908a;
        n10.f32590j.e(new Integer(n10.f32588h));
        return Unit.f62964a;
    }
}
