package Ck;

import com.apple.android.music.library3.Q0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "sh.calvin.reorderable.ReorderableLazyCollectionState$moveItems$2$1", f = "ReorderableLazyCollection.kt", l = {654}, m = "invokeSuspend")
public final class O extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ K<Object> f2259b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O(K<Object> k10, Continuation<? super O> continuation) {
        super(2, continuation);
        this.f2259b = k10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new O(this.f2259b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((O) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f2258a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            Qj.I iF = Q0.F(this.f2259b.f2237u, 2);
            this.f2258a = 1;
            if (Q0.j(iF, this) == aVar) {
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
