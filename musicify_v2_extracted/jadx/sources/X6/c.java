package X6;

import Nj.G;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.account.AccountCoordinator$signIn$3", f = "AccountCoordinator.kt", l = {224}, m = "invokeSuspend")
public final class c extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Zj.c f25858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f25859b;

    public c() {
        throw null;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new c(2, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        Zj.c cVar;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f25859b;
        if (i10 == 0) {
            r.b(obj);
            Zj.c cVar2 = e.f25869g;
            this.f25858a = cVar2;
            this.f25859b = 1;
            if (cVar2.a(this) == aVar) {
                return aVar;
            }
            cVar = cVar2;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cVar = this.f25858a;
            r.b(obj);
        }
        try {
            e.f25870h = null;
            Unit unit = Unit.f62964a;
            return Unit.f62964a;
        } finally {
            cVar.b(null);
        }
    }
}
