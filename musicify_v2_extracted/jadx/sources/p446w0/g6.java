package p446w0;

import K.O0;
import Nj.G;
import Nj.S0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.l;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.material3.TooltipStateImpl$show$2", f = "Tooltip.kt", l = {1184, 1186}, m = "invokeSuspend")
public final class g6 extends i implements l<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f79172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i6 f79173b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h6 f79174c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ O0 f79175d;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "androidx.compose.material3.TooltipStateImpl$show$2$1", f = "Tooltip.kt", l = {1186}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f79176a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ h6 f79177b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(h6 h6Var, Continuation continuation) {
            super(2, continuation);
            this.f79177b = h6Var;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f79177b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f79176a;
            if (i10 == 0) {
                r.b(obj);
                this.f79176a = 1;
                if (this.f79177b.invoke(this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g6(i6 i6Var, h6 h6Var, O0 o10, Continuation continuation) {
        super(1, continuation);
        this.f79173b = i6Var;
        this.f79174c = h6Var;
        this.f79175d = o10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new g6(this.f79173b, this.f79174c, this.f79175d, continuation);
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((g6) create(continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f79172a;
        O0 o10 = this.f79175d;
        i6 i6Var = this.f79173b;
        try {
            if (i10 == 0) {
                r.b(obj);
                i6Var.getClass();
                a aVar2 = new a(this.f79174c, null);
                this.f79172a = 2;
                if (S0.b(1500L, aVar2, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1 && i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            if (o10 != O0.PreventUserInput) {
                i6Var.a();
            }
            return Unit.f62964a;
        } catch (Throwable th2) {
            if (o10 != O0.PreventUserInput) {
                i6Var.a();
            }
            throw th2;
        }
    }
}
