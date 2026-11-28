package p312p1;

import S1.C2122q;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.l;
import p506z0.C6987m0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.ui.platform.InfiniteAnimationPolicyKt$withInfiniteAnimationFrameNanos$2", f = "InfiniteAnimationPolicy.kt", l = {66}, m = "invokeSuspend", v = 1)
public final class E0 extends i implements l<Continuation<Object>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2122q.a f67789b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E0(C2122q.a aVar, Continuation continuation) {
        super(1, continuation);
        this.f67789b = aVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new E0(this.f67789b, continuation);
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<Object> continuation) {
        return ((E0) create(continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f67788a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            return obj;
        }
        r.b(obj);
        this.f67788a = 1;
        Object objO = C6987m0.a(getContext()).o(this.f67789b, this);
        return objO == aVar ? aVar : objO;
    }
}
