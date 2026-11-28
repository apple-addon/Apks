package K2;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.datastore.core.DataStoreImpl$writeActor$3", f = "DataStoreImpl.kt", l = {207}, m = "invokeSuspend")
public final class H extends p150gi.i implements p308oi.p<Z.a<Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f9915b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1585m<Object> f9916c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(C1585m<Object> c1585m, Continuation<? super H> continuation) {
        super(2, continuation);
        this.f9916c = c1585m;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        H h3 = new H(this.f9916c, continuation);
        h3.f9915b = obj;
        return h3;
    }

    @Override // p308oi.p
    public final Object invoke(Z.a<Object> aVar, Continuation<? super Unit> continuation) {
        return ((H) create(aVar, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f9914a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            Z.a aVar2 = (Z.a) this.f9915b;
            this.f9914a = 1;
            if (C1585m.c(this.f9916c, aVar2, this) == aVar) {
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
