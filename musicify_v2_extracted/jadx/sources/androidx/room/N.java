package androidx.room;

import Sa.C2144s;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.room.TriggerBasedInvalidationTracker$refreshInvalidationAsync$3", f = "InvalidationTracker.kt", l = {389}, m = "invokeSuspend")
public final class N extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I f33671b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C2144s f33672c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N(I i10, C2144s c2144s, Continuation continuation) {
        super(2, continuation);
        this.f33671b = i10;
        this.f33672c = c2144s;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new N(this.f33671b, this.f33672c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((N) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f33670a;
        C2144s c2144s = this.f33672c;
        try {
            if (i10 == 0) {
                p020ai.r.b(obj);
                I i11 = this.f33671b;
                this.f33670a = 1;
                obj = I.b(i11, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            c2144s.invoke();
            return Unit.f62964a;
        } catch (Throwable th2) {
            c2144s.invoke();
            throw th2;
        }
    }
}
