package Pj;

import Nj.G;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "kotlinx.coroutines.channels.ChannelsKt__ChannelsKt$trySendBlocking$2", f = "Channels.kt", l = {39}, m = "invokeSuspend")
public final class n extends p150gi.i implements p308oi.p<G, Continuation<? super l<? extends Unit>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f15551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ w<Object> f15552c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f15553d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(w<Object> wVar, Object obj, Continuation<? super n> continuation) {
        super(2, continuation);
        this.f15552c = wVar;
        this.f15553d = obj;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        n nVar = new n(this.f15552c, this.f15553d, continuation);
        nVar.f15551b = obj;
        return nVar;
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super l<? extends Unit>> continuation) {
        return ((n) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        Object objA;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f15550a;
        try {
            if (i10 == 0) {
                p020ai.r.b(obj);
                w<Object> wVar = this.f15552c;
                Object obj2 = this.f15553d;
                this.f15550a = 1;
                if (wVar.I(obj2, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            objA = Unit.f62964a;
        } catch (Throwable th2) {
            objA = p020ai.r.a(th2);
        }
        return new l(!(objA instanceof ai.q.a) ? Unit.f62964a : new l.a(p020ai.q.a(objA)));
    }
}
