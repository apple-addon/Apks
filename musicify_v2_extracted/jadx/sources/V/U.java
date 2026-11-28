package V;

import O.O0;
import W.n0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p506z0.C0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.lazy.grid.LazyGridState$animateScrollToItem$2", f = "LazyGridState.kt", l = {615}, m = "invokeSuspend", v = 1)
public final class U extends p150gi.i implements p308oi.p<O0, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f23069a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f23070b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Z f23071c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U(Z z10, Continuation continuation) {
        super(2, continuation);
        this.f23071c = z10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        U u9 = new U(this.f23071c, continuation);
        u9.f23070b = obj;
        return u9;
    }

    @Override // p308oi.p
    public final Object invoke(O0 o10, Continuation<? super Unit> continuation) {
        return ((U) create(o10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f23069a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            O0 o10 = (O0) this.f23070b;
            Z z10 = this.f23071c;
            O o11 = new O(o10, z10);
            L0.u uVar = Z.w;
            C0 c10 = z10.f23084e;
            int i11 = ((H) c10.getValue()).f22999j * 100;
            O1.c cVar = ((H) c10.getValue()).f22998i;
            this.f23069a = 1;
            if (n0.a(o11, 0, i11, cVar, this) == aVar) {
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
