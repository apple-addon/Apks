package V;

import O.O0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.lazy.grid.LazyGridState$scrollToItem$2", f = "LazyGridState.kt", l = {}, m = "invokeSuspend", v = 1)
public final class a0 extends p150gi.i implements p308oi.p<O0, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Z f23111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f23112b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(Z z10, int i10, Continuation continuation) {
        super(2, continuation);
        this.f23111a = z10;
        this.f23112b = i10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new a0(this.f23111a, this.f23112b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(O0 o10, Continuation<? super Unit> continuation) {
        return ((a0) create(o10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        this.f23111a.j(this.f23112b, 0, true);
        return Unit.f62964a;
    }
}
