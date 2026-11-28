package Ta;

import I.InterfaceC1249l;
import android.util.Log;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.shaders.MetalShaderAnimationStateKt$animateTo$1", f = "MetalShaderAnimationState.kt", l = {BR.duration}, m = "invokeSuspend")
public final class H extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Float f21200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1249l<Float> f21201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AbstractC2377b f21202c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(Float f10, InterfaceC1249l<Float> interfaceC1249l, AbstractC2377b abstractC2377b, Continuation<? super H> continuation) {
        super(2, continuation);
        this.f21200a = f10;
        this.f21201b = interfaceC1249l;
        this.f21202c = abstractC2377b;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new H(this.f21200a, this.f21201b, this.f21202c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((H) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        if (this.f21200a != null && this.f21201b != null) {
            ((AbstractC2377b.c) this.f21202c).getClass();
        }
        Nj.K.c(Log.e("b", "animateTo() FAILED, null values"));
        return Unit.f62964a;
    }
}
