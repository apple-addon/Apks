package O;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.ScrollableNode$setScrollSemanticsActions$2", f = "Scrollable.kt", l = {579}, m = "invokeSuspend", v = 1)
public final class d1 extends p150gi.i implements p308oi.p<U0.c, Continuation<? super U0.c>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ long f13983b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1738a1 f13984c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(C1738a1 c1738a1, Continuation<? super d1> continuation) {
        super(2, continuation);
        this.f13984c = c1738a1;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        d1 d1Var = new d1(this.f13984c, continuation);
        d1Var.f13983b = ((U0.c) obj).f21743a;
        return d1Var;
    }

    @Override // p308oi.p
    public final Object invoke(U0.c cVar, Continuation<? super U0.c> continuation) {
        long j10 = cVar.f21743a;
        d1 d1Var = new d1(this.f13984c, continuation);
        d1Var.f13983b = j10;
        return d1Var.invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f13982a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
            return obj;
        }
        p020ai.r.b(obj);
        long j10 = this.f13983b;
        m1 m1Var = this.f13984c.f13936p0;
        this.f13982a = 1;
        Object objA = R0.a(m1Var, j10, this);
        return objA == aVar ? aVar : objA;
    }
}
