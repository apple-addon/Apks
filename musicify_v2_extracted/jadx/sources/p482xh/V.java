package p482xh;

import Nj.G;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.F;
import kotlin.jvm.internal.l;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p506z0.InterfaceC6995q0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@e(c = "io.morfly.compose.bottomsheet.material3.BottomSheetStateKt$rememberBottomSheetState$3", f = "BottomSheetState.kt", l = {}, m = "invokeSuspend")
public final class V extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ F<C6870o<Object>> f83984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC6995q0 f83985b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V(F<C6870o<Object>> f10, InterfaceC6995q0 interfaceC6995q0, Continuation<? super V> continuation) {
        super(2, continuation);
        this.f83984a = f10;
        this.f83985b = interfaceC6995q0;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new V(this.f83984a, this.f83985b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((V) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        r.b(obj);
        InterfaceC6995q0 interfaceC6995q0 = this.f83985b;
        if (Float.isNaN(interfaceC6995q0.a())) {
            C6870o<Object> c6870o = this.f83984a.f62969a;
            if (c6870o == null) {
                l.m("draggableState");
                throw null;
            }
            C6870o<Object> c6870o2 = c6870o;
            interfaceC6995q0.o(c6870o2.e().c(c6870o2.f84072g.getValue()));
        }
        return Unit.f62964a;
    }
}
