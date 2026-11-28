package U;

import O.O0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.lazy.LazyListState$scrollToItem$2", f = "LazyListState.kt", l = {}, m = "invokeSuspend", v = 1)
public final class M extends p150gi.i implements p308oi.p<O0, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ L f21631a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f21632b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f21633c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M(L l, int i10, int i11, Continuation<? super M> continuation) {
        super(2, continuation);
        this.f21631a = l;
        this.f21632b = i10;
        this.f21633c = i11;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new M(this.f21631a, this.f21632b, this.f21633c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(O0 o10, Continuation<? super Unit> continuation) {
        return ((M) create(o10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        this.f21631a.l(this.f21632b, this.f21633c, true);
        return Unit.f62964a;
    }
}
