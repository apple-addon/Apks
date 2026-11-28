package O;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: O.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.DraggableNode$drag$2", f = "Draggable.kt", l = {317}, m = "invokeSuspend", v = 1)
public final class C1743c0 extends p150gi.i implements p308oi.p<X, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f13960b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ T.b.a f13961c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1745d0 f13962d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1743c0(T.b.a aVar, C1745d0 c1745d0, Continuation continuation) {
        super(2, continuation);
        this.f13961c = aVar;
        this.f13962d = c1745d0;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C1743c0 c1743c0 = new C1743c0(this.f13961c, this.f13962d, continuation);
        c1743c0.f13960b = obj;
        return c1743c0;
    }

    @Override // p308oi.p
    public final Object invoke(X x10, Continuation<? super Unit> continuation) {
        return ((C1743c0) create(x10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f13959a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            C1740b0 c1740b0 = new C1740b0((X) this.f13960b, 0, this.f13962d);
            this.f13959a = 1;
            if (this.f13961c.invoke(c1740b0, this) == aVar) {
                return aVar;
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
