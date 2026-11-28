package p446w0;

import K.O0;
import K.Q0;
import K.S0;
import Nj.G;
import Nj.H;
import O.C1743c0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.material3.SliderState$drag$2", f = "Slider.kt", l = {2766}, m = "invokeSuspend")
public final class L4 extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f78358a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ M4 f78359b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ O0 f78360c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1743c0 f78361d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L4(M4 m10, O0 o10, C1743c0 c1743c0, Continuation continuation) {
        super(2, continuation);
        this.f78359b = m10;
        this.f78360c = o10;
        this.f78361d = c1743c0;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new L4(this.f78359b, this.f78360c, this.f78361d, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((L4) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f78358a;
        M4 m10 = this.f78359b;
        if (i10 == 0) {
            r.b(obj);
            m10.f78396n.setValue(Boolean.TRUE);
            this.f78358a = 1;
            C1743c0 c1743c0 = this.f78361d;
            Q0 q2 = m10.f78401s;
            q2.getClass();
            if (H.e(new S0(this.f78360c, q2, c1743c0, m10.f78400r, null), this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        m10.f78396n.setValue(Boolean.FALSE);
        return Unit.f62964a;
    }
}
