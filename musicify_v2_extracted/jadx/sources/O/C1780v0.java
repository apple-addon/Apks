package O;

import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: O.v0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic$dispatchMouseWheelScroll$waitNextScrollDelta$2", f = "MouseWheelScrollable.kt", l = {BR.label}, m = "invokeSuspend", v = 1)
public final class C1780v0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super C1767o0.a>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1767o0 f14275b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1780v0(C1767o0 c1767o0, Continuation<? super C1780v0> continuation) {
        super(2, continuation);
        this.f14275b = c1767o0;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C1780v0(this.f14275b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super C1767o0.a> continuation) {
        return ((C1780v0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f14274a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
            return obj;
        }
        p020ai.r.b(obj);
        Pj.c cVar = this.f14275b.f14149e;
        this.f14274a = 1;
        Object objE = Nj.H.e(new C1771q0(cVar, null), this);
        return objE == aVar ? aVar : objE;
    }
}
