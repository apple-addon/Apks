package p506z0;

import Nj.G;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.runtime.SnapshotStateKt__ProduceStateKt$produceState$3$1", f = "ProduceState.kt", l = {141}, m = "invokeSuspend", v = 1)
public final class x1 extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f86212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f86213b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p<M0<Object>, Continuation<? super Unit>, Object> f86214c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Object> f86215d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public x1(p<? super M0<Object>, ? super Continuation<? super Unit>, ? extends Object> pVar, InterfaceC7000t0<Object> interfaceC7000t0, Continuation<? super x1> continuation) {
        super(2, continuation);
        this.f86214c = pVar;
        this.f86215d = interfaceC7000t0;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        x1 x1Var = new x1(this.f86214c, this.f86215d, continuation);
        x1Var.f86213b = obj;
        return x1Var;
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((x1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f86212a;
        if (i10 == 0) {
            r.b(obj);
            N0 n10 = new N0(this.f86215d, ((G) this.f86213b).getCoroutineContext());
            this.f86212a = 1;
            if (this.f86214c.invoke(n10, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        return Unit.f62964a;
    }
}
