package p466x0;

import K.O0;
import Nj.G;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p446w0.i6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.material3.internal.BasicTooltipKt$keyboardBehavior$1$1", f = "BasicTooltip.kt", l = {BR.networkBadgeUrl}, m = "invokeSuspend")
public final class I extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f82534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ T0.G f82535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i6 f82536c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(T0.G g10, i6 i6Var, Continuation continuation) {
        super(2, continuation);
        this.f82535b = g10;
        this.f82536c = i6Var;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new I(this.f82535b, this.f82536c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((I) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f82534a;
        T0.G g10 = this.f82535b;
        i6 i6Var = this.f82536c;
        if (i10 == 0) {
            r.b(obj);
            if (g10.a()) {
                O0 o10 = O0.PreventUserInput;
                this.f82534a = 1;
                if (i6Var.c(o10, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        if (i6Var.b() && !g10.a()) {
            i6Var.a();
        }
        return Unit.f62964a;
    }
}
