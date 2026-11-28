package Ck;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "sh.calvin.reorderable.ReorderableLazyCollectionState$moveDraggingItemToEnd$job$1", f = "ReorderableLazyCollection.kt", l = {573}, m = "invokeSuspend")
public final class M extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2247a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ K<Object> f2248b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1027l<Object> f2249c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1027l<Object> f2250d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M(K<Object> k10, InterfaceC1027l<Object> interfaceC1027l, InterfaceC1027l<Object> interfaceC1027l2, Continuation<? super M> continuation) {
        super(2, continuation);
        this.f2248b = k10;
        this.f2249c = interfaceC1027l;
        this.f2250d = interfaceC1027l2;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new M(this.f2248b, this.f2249c, this.f2250d, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((M) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f2247a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            this.f2247a = 1;
            if (K.b(this.f2248b, this.f2249c, this.f2250d, this) == aVar) {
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
