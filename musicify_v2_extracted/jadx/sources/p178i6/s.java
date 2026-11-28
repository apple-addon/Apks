package p178i6;

import Nj.G;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.B;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p219k6.b;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "coil.request.ViewTargetRequestManager$dispose$1", f = "ViewTargetRequestManager.kt", l = {}, m = "invokeSuspend")
public final class s extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f59672a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(t tVar, Continuation<? super s> continuation) {
        super(2, continuation);
        this.f59672a = tVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new s(this.f59672a, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((s) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        r.b(obj);
        t tVar = this.f59672a;
        r rVar = tVar.f59676d;
        if (rVar != null) {
            rVar.f59671e.a(null);
            b<?> bVar = rVar.f59669c;
            boolean z10 = bVar instanceof B;
            AbstractC2922u abstractC2922u = rVar.f59670d;
            if (z10) {
                abstractC2922u.d((B) bVar);
            }
            abstractC2922u.d(rVar);
        }
        tVar.f59676d = null;
        return Unit.f62964a;
    }
}
