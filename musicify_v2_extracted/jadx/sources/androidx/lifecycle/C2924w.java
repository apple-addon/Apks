package androidx.lifecycle;

import Nj.C1727u0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: androidx.lifecycle.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.lifecycle.LifecycleCoroutineScopeImpl$register$1", f = "Lifecycle.kt", l = {}, m = "invokeSuspend", v = 1)
public final class C2924w extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f31595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2925x f31596b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2924w(C2925x c2925x, Continuation<? super C2924w> continuation) {
        super(2, continuation);
        this.f31596b = c2925x;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C2924w c2924w = new C2924w(this.f31596b, continuation);
        c2924w.f31595a = obj;
        return c2924w;
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C2924w) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        Nj.G g10 = (Nj.G) this.f31595a;
        C2925x c2925x = this.f31596b;
        AbstractC2922u abstractC2922u = c2925x.f31597a;
        if (abstractC2922u.b().compareTo(AbstractC2922u.b.INITIALIZED) >= 0) {
            abstractC2922u.a(c2925x);
        } else {
            C1727u0.e(g10.getCoroutineContext(), null);
        }
        return Unit.f62964a;
    }
}
