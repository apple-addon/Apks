package Rj;

import Nj.G;
import Qj.C1836k;
import Qj.InterfaceC1833h;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "kotlinx.coroutines.flow.internal.ChannelFlow$collect$2", f = "ChannelFlow.kt", l = {BR.duration}, m = "invokeSuspend")
public final class e extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f18467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f18468b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1833h<Object> f18469c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g<Object> f18470d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(InterfaceC1833h<Object> interfaceC1833h, g<Object> gVar, Continuation<? super e> continuation) {
        super(2, continuation);
        this.f18469c = interfaceC1833h;
        this.f18470d = gVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        e eVar = new e(this.f18469c, this.f18470d, continuation);
        eVar.f18468b = obj;
        return eVar;
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        Object obj2 = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f18467a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            Pj.v<Object> vVarJ = this.f18470d.j((G) this.f18468b);
            this.f18467a = 1;
            Object objA = C1836k.a(this.f18469c, vVarJ, true, this);
            if (objA != obj2) {
                objA = Unit.f62964a;
            }
            if (objA == obj2) {
                return obj2;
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
