package O;

import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: O.z0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic$userScroll$2", f = "MouseWheelScrollable.kt", l = {BR.friendsSetting}, m = "invokeSuspend", v = 1)
public final class C1788z0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14328a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m1 f14329b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1776t0 f14330c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1788z0(m1 m1Var, C1776t0 c1776t0, Continuation continuation) {
        super(2, continuation);
        this.f14329b = m1Var;
        this.f14330c = c1776t0;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C1788z0(this.f14329b, this.f14330c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C1788z0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f14328a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            K.O0 o10 = K.O0.UserInput;
            this.f14328a = 1;
            if (this.f14329b.f(o10, this.f14330c, this) == aVar) {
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
