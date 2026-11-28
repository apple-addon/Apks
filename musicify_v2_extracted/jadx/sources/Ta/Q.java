package Ta;

import I.C1231c;
import I.C1255o;
import android.util.Log;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.shaders.MetalShaderAnimationStateKt$snapTo$animationY$1", f = "MetalShaderAnimationState.kt", l = {BR.hideDescription}, m = "invokeSuspend")
public final class Q extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Float f21232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AbstractC2377b f21233c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<Unit> f21234d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q(Float f10, AbstractC2377b abstractC2377b, p308oi.a<Unit> aVar, Continuation<? super Q> continuation) {
        super(2, continuation);
        this.f21232b = f10;
        this.f21233c = abstractC2377b;
        this.f21234d = aVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new Q(this.f21232b, this.f21233c, this.f21234d, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((Q) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        C1231c<Float, C1255o> c1231c;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f21231a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            Float f10 = this.f21232b;
            if (f10 == null || (c1231c = ((AbstractC2377b.c) this.f21233c).f21265c) == null) {
                Nj.K.c(Log.e("b", "snapTo() FAILED, null values"));
            } else {
                this.f21231a = 1;
                if (c1231c.e(f10, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        this.f21234d.invoke();
        return Unit.f62964a;
    }
}
