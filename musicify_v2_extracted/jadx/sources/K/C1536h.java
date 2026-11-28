package K;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: K.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.AbstractClickableNode$onFocusChange$2$1", f = "Clickable.kt", l = {1461}, m = "invokeSuspend", v = 1)
public final class C1536h extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractC1526c f9692b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Q.m.b f9693c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1536h(AbstractC1526c abstractC1526c, Q.m.b bVar, Continuation<? super C1536h> continuation) {
        super(2, continuation);
        this.f9692b = abstractC1526c;
        this.f9693c = bVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C1536h(this.f9692b, this.f9693c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C1536h) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f9691a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            Q.k kVar = this.f9692b.f9583Q;
            if (kVar != null) {
                Q.m.a aVar2 = new Q.m.a(this.f9693c);
                this.f9691a = 1;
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
