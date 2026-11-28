package Ta;

import I.C1231c;
import I.C1255o;
import I.InterfaceC1249l;
import android.util.Log;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.shaders.MetalShaderAnimationStateKt$animateTo$3", f = "MetalShaderAnimationState.kt", l = {BR.explanation}, m = "invokeSuspend")
public final class J extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Float f21208b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1249l<Float> f21209c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractC2377b f21210d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(Float f10, InterfaceC1249l<Float> interfaceC1249l, AbstractC2377b abstractC2377b, Continuation<? super J> continuation) {
        super(2, continuation);
        this.f21208b = f10;
        this.f21209c = interfaceC1249l;
        this.f21210d = abstractC2377b;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new J(this.f21208b, this.f21209c, this.f21210d, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((J) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        InterfaceC1249l<Float> interfaceC1249l;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f21207a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            Float f10 = this.f21208b;
            if (f10 == null || (interfaceC1249l = this.f21209c) == null) {
                Nj.K.c(Log.e("b", "animateTo() FAILED, null values"));
            } else {
                C1231c<Float, C1255o> c1231c = ((AbstractC2377b.d) this.f21210d).f21269c;
                this.f21207a = 1;
                if (C1231c.c(c1231c, f10, interfaceC1249l, null, this, 12) == aVar) {
                    return aVar;
                }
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
