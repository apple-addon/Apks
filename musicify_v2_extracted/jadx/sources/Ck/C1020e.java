package Ck;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: Ck.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "sh.calvin.reorderable.DraggableKt$draggable$3$1$1$1$1$1", f = "draggable.kt", l = {36}, m = "invokeSuspend")
public final class C1020e extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Q.k f2313b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Q.b f2314c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1020e(Q.k kVar, Q.b bVar, Continuation<? super C1020e> continuation) {
        super(2, continuation);
        this.f2313b = kVar;
        this.f2314c = bVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C1020e(this.f2313b, this.f2314c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C1020e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f2312a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            Q.k kVar = this.f2313b;
            if (kVar != null) {
                Q.a aVar2 = new Q.a(this.f2314c);
                this.f2312a = 1;
                if (kVar.b(aVar2, this) == aVar) {
                    return aVar;
                }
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
