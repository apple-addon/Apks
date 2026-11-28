package Wb;

import Nj.G;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.component.swipeactions.SwipeActionsContainerKt$SwipeActionsContainer$6$1$1$1", f = "SwipeActionsContainer.kt", l = {127}, m = "invokeSuspend")
public final class p extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f24943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ A f24944b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(A a10, Continuation<? super p> continuation) {
        super(2, continuation);
        this.f24944b = a10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new p(this.f24944b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((p) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f24943a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            this.f24943a = 1;
            if (this.f24944b.h(this) == aVar) {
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
