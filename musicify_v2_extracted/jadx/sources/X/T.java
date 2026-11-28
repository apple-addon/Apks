package X;

import K.O0;
import O.N0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.pager.PagerState$requestScrollToPage$1", f = "PagerState.kt", l = {634}, m = "invokeSuspend", v = 1)
public final class T extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2677d f25222b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T(C2677d c2677d, Continuation continuation) {
        super(2, continuation);
        this.f25222b = c2677d;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new T(this.f25222b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((T) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f25221a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            this.f25221a = 1;
            Object objA = this.f25222b.a(O0.Default, new N0(2, null), this);
            if (objA != aVar) {
                objA = Unit.f62964a;
            }
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        return Unit.f62964a;
    }
}
