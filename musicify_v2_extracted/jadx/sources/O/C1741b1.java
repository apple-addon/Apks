package O;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: O.b1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.ScrollableNode$onWheelScrollStopped$1", f = "Scrollable.kt", l = {404}, m = "invokeSuspend", v = 1)
public final class C1741b1 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1738a1 f13955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f13956c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1741b1(C1738a1 c1738a1, long j10, Continuation<? super C1741b1> continuation) {
        super(2, continuation);
        this.f13955b = c1738a1;
        this.f13956c = j10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C1741b1(this.f13955b, this.f13956c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C1741b1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f13954a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            m1 m1Var = this.f13955b.f13936p0;
            this.f13954a = 1;
            if (m1Var.b(this.f13956c, true, this) == aVar) {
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
