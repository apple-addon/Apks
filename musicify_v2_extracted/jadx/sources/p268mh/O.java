package p268mh;

import Nj.G;
import V0.I;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p291o1.C5567i;
import p291o1.C5583s;
import p308oi.p;
import p312p1.C5675o0;
import p506z0.E1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@e(c = "dev.chrisbanes.haze.RenderScriptBlurEffect$drawEffect$2$2", f = "RenderScriptBlurEffect.kt", l = {96}, m = "invokeSuspend")
public final class O extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f65517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ M f65518b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Y0.e f65519c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C f65520d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O(M m10, Y0.e eVar, C c10, Continuation<? super O> continuation) {
        super(2, continuation);
        this.f65518b = m10;
        this.f65519c = eVar;
        this.f65520d = c10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new O(this.f65518b, this.f65519c, this.f65520d, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((O) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f65517a;
        Y0.e eVar = this.f65519c;
        M m10 = this.f65518b;
        if (i10 == 0) {
            r.b(obj);
            float f10 = this.f65520d.f62966a;
            this.f65517a = 1;
            if (M.c(m10, eVar, f10, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        M.a aVar2 = M.f65504h;
        m10.getClass();
        E1 e10 = C5675o0.f67965g;
        C5514k c5514k = m10.f65506a;
        ((I) C5567i.a(c5514k, e10)).a(eVar);
        if (m10.f65511f) {
            C5583s.a(c5514k);
        }
        return Unit.f62964a;
    }
}
