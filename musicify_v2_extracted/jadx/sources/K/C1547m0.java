package K;

import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: K.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.FocusableNode$onFocusStateChange$1", f = "Focusable.kt", l = {BR.isFirst}, m = "invokeSuspend", v = 1)
public final class C1547m0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1545l0 f9744b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1547m0(C1545l0 c1545l0, Continuation<? super C1547m0> continuation) {
        super(2, continuation);
        this.f9744b = c1545l0;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C1547m0(this.f9744b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C1547m0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f9743a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            this.f9743a = 1;
            if (p391t1.c.a(this.f9744b, null, this) == aVar) {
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
