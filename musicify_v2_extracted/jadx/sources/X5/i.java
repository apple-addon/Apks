package X5;

import D1.v;
import Nj.G;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "coil.RealImageLoader$enqueue$job$1", f = "RealImageLoader.kt", l = {113}, m = "invokeSuspend")
public final class i extends p150gi.i implements p<G, Continuation<? super p178i6.h>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n f25810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p178i6.g f25811c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(n nVar, p178i6.g gVar, Continuation<? super i> continuation) {
        super(2, continuation);
        this.f25810b = nVar;
        this.f25811c = gVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new i(this.f25810b, this.f25811c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super p178i6.h> continuation) {
        return ((i) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        v vVar;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f25809a;
        n nVar = this.f25810b;
        if (i10 == 0) {
            r.b(obj);
            this.f25809a = 1;
            obj = n.c(nVar, this.f25811c, 0, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        p178i6.h hVar = (p178i6.h) obj;
        if ((hVar instanceof p178i6.e) && (vVar = nVar.f25838e) != null) {
            vVar.h("RealImageLoader", 6, null, ((p178i6.e) hVar).f59582c);
        }
        return obj;
    }
}
