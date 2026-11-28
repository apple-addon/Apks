package Rj;

import Nj.G;
import Qj.InterfaceC1833h;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "kotlinx.coroutines.flow.internal.FlowCoroutineKt$scopedFlow$1$1", f = "FlowCoroutine.kt", l = {47}, m = "invokeSuspend")
public final class q extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f18526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f18527b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f18528c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1833h<Object> f18529d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public q(p308oi.q<? super G, ? super InterfaceC1833h<Object>, ? super Continuation<? super Unit>, ? extends Object> qVar, InterfaceC1833h<Object> interfaceC1833h, Continuation<? super q> continuation) {
        super(2, continuation);
        this.f18528c = (p150gi.i) qVar;
        this.f18529d = interfaceC1833h;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [gi.i, oi.q] */
    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        q qVar = new q(this.f18528c, this.f18529d, continuation);
        qVar.f18527b = obj;
        return qVar;
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((q) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [gi.i, oi.q] */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f18526a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            G g10 = (G) this.f18527b;
            this.f18526a = 1;
            if (this.f18528c.invoke(g10, this.f18529d, this) == aVar) {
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
