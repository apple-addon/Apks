package K2;

import Gj.C1149a;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: K2.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.datastore.core.DataMigrationInitializer$Companion$getInitializer$1", f = "DataMigrationInitializer.kt", l = {33}, m = "invokeSuspend")
public final class C1578f extends p150gi.i implements p308oi.p<X<Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f9986b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List<InterfaceC1577e<Object>> f9987c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1578f(List<? extends InterfaceC1577e<Object>> list, Continuation<? super C1578f> continuation) {
        super(2, continuation);
        this.f9987c = list;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C1578f c1578f = new C1578f(this.f9987c, continuation);
        c1578f.f9986b = obj;
        return c1578f;
    }

    @Override // p308oi.p
    public final Object invoke(X<Object> x10, Continuation<? super Unit> continuation) {
        return ((C1578f) create(x10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f9985a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            X x10 = (X) this.f9986b;
            this.f9985a = 1;
            if (C1149a.e(this.f9987c, x10, this) == aVar) {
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
