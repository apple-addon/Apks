package p457wb;

import Nj.G;
import Oc.c;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.storeapi.protocolactions.ReAuthOn403ProtocolAction$SignInConsolidator$signIn$2", f = "ReAuthOn403ProtocolAction.kt", l = {87}, m = "invokeSuspend")
public final class w extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f82288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f82289b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ v.b f82290c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(String str, v.b bVar, Continuation<? super w> continuation) {
        super(2, continuation);
        this.f82289b = str;
        this.f82290c = bVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new w(this.f82289b, this.f82290c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((w) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f82288a;
        if (i10 == 0) {
            r.b(obj);
            p280nb.a aVarE = c.h().e();
            this.f82288a = 1;
            if (aVarE.e(this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        this.f82290c.f82287a.set(false);
        return Unit.f62964a;
    }
}
