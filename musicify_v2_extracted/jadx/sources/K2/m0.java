package K2;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.datastore.core.StorageConnectionKt$readData$2", f = "StorageConnection.kt", l = {74}, m = "invokeSuspend")
public final class m0 extends p150gi.i implements p308oi.q<b0<Object>, Boolean, Continuation<Object>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ b0 f10061b;

    @Override // p308oi.q
    public final Object invoke(b0<Object> b0Var, Boolean bool, Continuation<Object> continuation) {
        bool.getClass();
        m0 m0Var = new m0(3, continuation);
        m0Var.f10061b = b0Var;
        return m0Var.invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f10060a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
            return obj;
        }
        p020ai.r.b(obj);
        b0 b0Var = this.f10061b;
        this.f10060a = 1;
        Object objD = b0Var.d(this);
        return objD == aVar ? aVar : objD;
    }
}
