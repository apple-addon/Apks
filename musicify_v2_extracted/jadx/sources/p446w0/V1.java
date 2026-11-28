package p446w0;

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
@e(c = "androidx.compose.material3.IndicatorLineNode$update$1", f = "TextField.kt", l = {1537}, m = "invokeSuspend")
public final class V1 extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f78677a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ T1 f78678b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V1(T1 t9, Continuation<? super V1> continuation) {
        super(2, continuation);
        this.f78678b = t9;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new V1(this.f78678b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((V1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f78677a;
        if (i10 == 0) {
            r.b(obj);
            this.f78677a = 1;
            if (T1.u2(this.f78678b, this) == aVar) {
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
