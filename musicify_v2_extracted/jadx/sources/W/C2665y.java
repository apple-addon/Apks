package W;

import I.C1231c;
import I.C1257p;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: W.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$cancelPlacementAnimation$1", f = "LazyLayoutItemAnimation.kt", l = {106}, m = "invokeSuspend", v = 1)
public final class C2665y extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f24643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2659s f24644b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2665y(C2659s c2659s, Continuation<? super C2665y> continuation) {
        super(2, continuation);
        this.f24644b = c2659s;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C2665y(this.f24644b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C2665y) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f24643a;
        C2659s c2659s = this.f24644b;
        if (i10 == 0) {
            p020ai.r.b(obj);
            C1231c<O1.j, C1257p> c1231c = c2659s.f24593o;
            O1.j jVar = new O1.j(0L);
            this.f24643a = 1;
            if (c1231c.e(jVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        int i11 = C2659s.f24579t;
        c2659s.g(0L);
        c2659s.f(false);
        return Unit.f62964a;
    }
}
