package Ck;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: Ck.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "sh.calvin.reorderable.ReorderableLazyCollectionKt$ReorderableCollectionItem$3$1", f = "ReorderableLazyCollection.kt", l = {}, m = "invokeSuspend")
public final class C1039y extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f2450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ K<?> f2451b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2452c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1039y(boolean z10, K<?> k10, Object obj, Continuation<? super C1039y> continuation) {
        super(2, continuation);
        this.f2450a = z10;
        this.f2451b = k10;
        this.f2452c = obj;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C1039y(this.f2450a, this.f2451b, this.f2452c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C1039y) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        Object obj2 = this.f2452c;
        boolean z10 = this.f2450a;
        K<?> k10 = this.f2451b;
        if (z10) {
            k10.f2234r.add(obj2);
        } else {
            k10.f2234r.remove(obj2);
        }
        return Unit.f62964a;
    }
}
