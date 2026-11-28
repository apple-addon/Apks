package I;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: I.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.animation.core.Animatable$stop$2", f = "Animatable.kt", l = {}, m = "invokeSuspend", v = 1)
public final class C1233d extends p150gi.i implements p308oi.l<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1231c<Object, AbstractC1262s> f6729a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1233d(C1231c<Object, AbstractC1262s> c1231c, Continuation<? super C1233d> continuation) {
        super(1, continuation);
        this.f6729a = c1231c;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C1233d(this.f6729a, continuation);
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((C1233d) create(continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        C1231c.b(this.f6729a);
        return Unit.f62964a;
    }
}
