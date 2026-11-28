package Ta;

import I.C1231c;
import I.C1255o;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.shaders.MetalShaderAnimationStateKt$launchSnapTo$1", f = "MetalShaderAnimationState.kt", l = {BR.isDigitalMaster}, m = "invokeSuspend")
public final class L extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1231c<Float, C1255o> f21216b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f21217c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L(C1231c<Float, C1255o> c1231c, float f10, Continuation<? super L> continuation) {
        super(2, continuation);
        this.f21216b = c1231c;
        this.f21217c = f10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new L(this.f21216b, this.f21217c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((L) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f21215a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            Float f10 = new Float(this.f21217c);
            this.f21215a = 1;
            if (this.f21216b.e(f10, this) == aVar) {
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
