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
@e(c = "androidx.compose.runtime.SnapshotStateKt__ProduceStateKt$produceState$1$1", f = "ProduceState.kt", l = {80}, m = "invokeSuspend", v = 1)
public final class v1 extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f86197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f86198b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p<M0<Object>, Continuation<? super Unit>, Object> f86199c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Object> f86200d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public v1(p<? super M0<Object>, ? super Continuation<? super Unit>, ? extends Object> pVar, InterfaceC7000t0<Object> interfaceC7000t0, Continuation<? super v1> continuation) {
        super(2, continuation);
        this.f86199c = pVar;
        this.f86200d = interfaceC7000t0;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        v1 v1Var = new v1(this.f86199c, this.f86200d, continuation);
        v1Var.f86198b = obj;
        return v1Var;
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((v1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f86197a;
        if (i10 == 0) {
            r.b(obj);
            N0 n10 = new N0(this.f86200d, ((G) this.f86198b).getCoroutineContext());
            this.f86197a = 1;
            if (this.f86199c.invoke(n10, this) == aVar) {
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
