package p506z0;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.runtime.Recomposer$join$2", f = "Recomposer.kt", l = {}, m = "invokeSuspend", v = 1)
public final class V0 extends i implements p<U0.d, Continuation<? super Boolean>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f85955a;

    public V0() {
        throw null;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        V0 v9 = new V0(2, continuation);
        v9.f85955a = obj;
        return v9;
    }

    @Override // p308oi.p
    public final Object invoke(U0.d dVar, Continuation<? super Boolean> continuation) {
        return ((V0) create(dVar, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        r.b(obj);
        return Boolean.valueOf(((U0.d) this.f85955a) == U0.d.ShutDown);
    }
}
