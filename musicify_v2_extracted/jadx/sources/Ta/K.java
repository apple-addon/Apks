package Ta;

import I.C1231c;
import I.C1255o;
import I.InterfaceC1249l;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.shaders.MetalShaderAnimationStateKt$launchAnimateTo$1", f = "MetalShaderAnimationState.kt", l = {BR.isActionModeActive}, m = "invokeSuspend")
public final class K extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1231c<Float, C1255o> f21212b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f21213c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1249l<Float> f21214d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K(C1231c<Float, C1255o> c1231c, float f10, InterfaceC1249l<Float> interfaceC1249l, Continuation<? super K> continuation) {
        super(2, continuation);
        this.f21212b = c1231c;
        this.f21213c = f10;
        this.f21214d = interfaceC1249l;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new K(this.f21212b, this.f21213c, this.f21214d, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((K) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f21211a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            Float f10 = new Float(this.f21213c);
            this.f21211a = 1;
            if (C1231c.c(this.f21212b, f10, this.f21214d, null, this, 12) == aVar) {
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
