package T4;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.Pager$flow$2", f = "Pager.kt", l = {}, m = "invokeSuspend")
public final class a0 extends p150gi.i implements p308oi.l<Continuation<? super androidx.paging.b0<Object, Object>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ E7.m f20924a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(E7.m mVar, Continuation continuation) {
        super(1, continuation);
        this.f20924a = mVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new a0(this.f20924a, continuation);
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<? super androidx.paging.b0<Object, Object>> continuation) {
        return ((a0) create(continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        return this.f20924a.invoke();
    }
}
