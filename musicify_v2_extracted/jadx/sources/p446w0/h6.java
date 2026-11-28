package p446w0;

import Nj.C1709l;
import com.apple.android.music.library3.W;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.material3.TooltipStateImpl$show$cancellableShow$1", f = "Tooltip.kt", l = {1655}, m = "invokeSuspend")
public final class h6 extends i implements l<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f79216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i6 f79217b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h6(i6 i6Var, Continuation<? super h6> continuation) {
        super(1, continuation);
        this.f79217b = i6Var;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new h6(this.f79217b, continuation);
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((h6) create(continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f79216a;
        if (i10 == 0) {
            r.b(obj);
            i6 i6Var = this.f79217b;
            this.f79216a = 1;
            C1709l c1709l = new C1709l(1, W.c(this));
            c1709l.s();
            i6Var.f79265b.I(Boolean.TRUE);
            i6Var.f79266c = c1709l;
            if (c1709l.r() == aVar) {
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
