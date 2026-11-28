package X;

import I.C1251m;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: X.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.pager.PagerKt$pagerSemantics$performForwardPaging$1", f = "Pager.kt", l = {551}, m = "invokeSuspend", v = 1)
public final class C2698z extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2677d f25365b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2698z(C2677d c2677d, Continuation continuation) {
        super(2, continuation);
        this.f25365b = c2677d;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C2698z(this.f25365b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C2698z) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        Object objF;
        Object obj2 = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f25364a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            this.f25364a = 1;
            float f10 = X.f25267a;
            C2677d c2677d = this.f25365b;
            if (c2677d.l() + 1 >= c2677d.o() || (objF = c2677d.f(c2677d.l() + 1, C1251m.e(0.0f, 0.0f, null, 7), this)) != obj2) {
                objF = Unit.f62964a;
            }
            if (objF == obj2) {
                return obj2;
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
