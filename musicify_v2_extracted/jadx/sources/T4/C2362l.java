package T4;

import Nj.C1725t0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: T4.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.CancelableChannelFlowKt$cancelableChannelFlow$1", f = "CancelableChannelFlow.kt", l = {33}, m = "invokeSuspend")
public final class C2362l extends p150gi.i implements p308oi.p<p0<Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f21006b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1725t0 f21007c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f21008d;

    /* JADX INFO: renamed from: T4.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<Throwable, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p0<Object> f21009a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(p0<Object> p0Var) {
            super(1);
            this.f21009a = p0Var;
        }

        @Override // p308oi.l
        public final Unit invoke(Throwable th2) {
            this.f21009a.H(null);
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C2362l(C1725t0 c1725t0, p308oi.p pVar, Continuation continuation) {
        super(2, continuation);
        this.f21007c = c1725t0;
        this.f21008d = (p150gi.i) pVar;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [gi.i, oi.p] */
    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C2362l c2362l = new C2362l(this.f21007c, this.f21008d, continuation);
        c2362l.f21006b = obj;
        return c2362l;
    }

    @Override // p308oi.p
    public final Object invoke(p0<Object> p0Var, Continuation<? super Unit> continuation) {
        return ((C2362l) create(p0Var, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [gi.i, oi.p] */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f21005a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            p0 p0Var = (p0) this.f21006b;
            this.f21007c.G(new a(p0Var));
            this.f21005a = 1;
            if (this.f21008d.invoke(p0Var, this) == aVar) {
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
