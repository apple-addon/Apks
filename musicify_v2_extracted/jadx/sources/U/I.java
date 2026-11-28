package U;

import O.O0;
import W.n0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.lazy.LazyListState$animateScrollToItem$2", f = "LazyListState.kt", l = {583}, m = "invokeSuspend", v = 1)
public final class I extends p150gi.i implements p308oi.p<O0, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21596a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f21597b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ L f21598c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f21599d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(L l, int i10, Continuation continuation) {
        super(2, continuation);
        this.f21598c = l;
        this.f21599d = i10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        I i10 = new I(this.f21598c, this.f21599d, continuation);
        i10.f21597b = obj;
        return i10;
    }

    @Override // p308oi.p
    public final Object invoke(O0 o10, Continuation<? super Unit> continuation) {
        return ((I) create(o10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f21596a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            O0 o10 = (O0) this.f21597b;
            L l = this.f21598c;
            G g10 = new G(o10, l);
            O1.c cVar = ((z) l.f21608f.getValue()).f21731i;
            this.f21596a = 1;
            if (n0.a(g10, this.f21599d, 100, cVar, this) == aVar) {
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
