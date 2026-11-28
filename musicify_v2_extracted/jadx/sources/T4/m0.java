package T4;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.SeparatorsKt$insertEventSeparators$separatorState$1", f = "Separators.kt", l = {604}, m = "invokeSuspend")
public final class m0 extends p150gi.i implements p308oi.q<Object, Object, Continuation<Object>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f21020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f21021c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ E7.o f21022d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(E7.o oVar, Continuation continuation) {
        super(3, continuation);
        this.f21022d = oVar;
    }

    @Override // p308oi.q
    public final Object invoke(Object obj, Object obj2, Continuation<Object> continuation) {
        m0 m0Var = new m0(this.f21022d, continuation);
        m0Var.f21020b = obj;
        m0Var.f21021c = obj2;
        return m0Var.invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f21019a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
            return obj;
        }
        p020ai.r.b(obj);
        Object obj2 = this.f21020b;
        Object obj3 = this.f21021c;
        this.f21020b = null;
        this.f21019a = 1;
        Object objInvoke = this.f21022d.invoke(obj2, obj3, this);
        return objInvoke == aVar ? aVar : objInvoke;
    }
}
