package Ta;

import I.C1231c;
import I.C1255o;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.shaders.MetalShaderAnimationStateKt$snapTo$3", f = "MetalShaderAnimationState.kt", l = {BR.iconDrawable}, m = "invokeSuspend")
public final class O extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Float f21225b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AbstractC2377b f21226c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<Unit> f21227d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O(Float f10, AbstractC2377b abstractC2377b, p308oi.a<Unit> aVar, Continuation<? super O> continuation) {
        super(2, continuation);
        this.f21225b = f10;
        this.f21226c = abstractC2377b;
        this.f21227d = aVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new O(this.f21225b, this.f21226c, this.f21227d, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((O) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f21224a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            Float f10 = this.f21225b;
            C1231c<Float, C1255o> c1231c = ((AbstractC2377b.d) this.f21226c).f21269c;
            this.f21224a = 1;
            if (c1231c.e(f10, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        this.f21227d.invoke();
        return Unit.f62964a;
    }
}
