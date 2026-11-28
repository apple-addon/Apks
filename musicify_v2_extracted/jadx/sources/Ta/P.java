package Ta;

import android.util.Log;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.shaders.MetalShaderAnimationStateKt$snapTo$animationX$1", f = "MetalShaderAnimationState.kt", l = {BR.hasProfile}, m = "invokeSuspend")
public final class P extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Float f21228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractC2377b f21229b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<Unit> f21230c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P(Float f10, AbstractC2377b abstractC2377b, p308oi.a<Unit> aVar, Continuation<? super P> continuation) {
        super(2, continuation);
        this.f21228a = f10;
        this.f21229b = abstractC2377b;
        this.f21230c = aVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new P(this.f21228a, this.f21229b, this.f21230c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((P) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        ((AbstractC2377b.c) this.f21229b).getClass();
        Nj.K.c(Log.e("b", "snapTo() FAILED, null values"));
        this.f21230c.invoke();
        return Unit.f62964a;
    }
}
