package I;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p506z0.C6987m0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.animation.core.InfiniteAnimationPolicyKt$withInfiniteAnimationFrameNanos$2", f = "InfiniteAnimationPolicy.kt", l = {32}, m = "invokeSuspend", v = 1)
public final class K extends p150gi.i implements p308oi.l<Continuation<Object>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<Long, Object> f6620b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public K(p308oi.l<? super Long, Object> lVar, Continuation<? super K> continuation) {
        super(1, continuation);
        this.f6620b = lVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new K(this.f6620b, continuation);
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<Object> continuation) {
        return ((K) create(continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f6619a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
            return obj;
        }
        p020ai.r.b(obj);
        this.f6619a = 1;
        Object objO = C6987m0.a(getContext()).o(this.f6620b, this);
        return objO == aVar ? aVar : objO;
    }
}
