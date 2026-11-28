package X;

import O.O0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.pager.PagerState$scrollToPage$2", f = "PagerState.kt", l = {551}, m = "invokeSuspend", v = 1)
public final class V extends p150gi.i implements p308oi.p<O0, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2677d f25263b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f25264c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V(C2677d c2677d, int i10, Continuation continuation) {
        super(2, continuation);
        this.f25263b = c2677d;
        this.f25264c = i10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new V(this.f25263b, this.f25264c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(O0 o10, Continuation<? super Unit> continuation) {
        return ((V) create(o10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f25262a;
        C2677d c2677d = this.f25263b;
        if (i10 == 0) {
            p020ai.r.b(obj);
            this.f25262a = 1;
            if (c2677d.i(this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        double d10 = 0.0f;
        if (-0.5d > d10 || d10 > 0.5d) {
            R.d.a("pageOffsetFraction 0.0 is not within the range -0.5 to 0.5");
        }
        c2677d.v(0.0f, c2677d.k(this.f25264c), true);
        return Unit.f62964a;
    }
}
