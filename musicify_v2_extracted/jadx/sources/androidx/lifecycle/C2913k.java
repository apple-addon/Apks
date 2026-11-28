package androidx.lifecycle;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: androidx.lifecycle.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.lifecycle.EmittedSource$disposeNow$2", f = "CoroutineLiveData.kt", l = {}, m = "invokeSuspend", v = 1)
public final class C2913k extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C2912j f31575a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2913k(C2912j c2912j, Continuation<? super C2913k> continuation) {
        super(2, continuation);
        this.f31575a = c2912j;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C2913k(this.f31575a, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C2913k) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        C2912j c2912j = this.f31575a;
        if (!c2912j.f31569c) {
            c2912j.f31568b.removeSource(c2912j.f31567a);
            c2912j.f31569c = true;
        }
        return Unit.f62964a;
    }
}
