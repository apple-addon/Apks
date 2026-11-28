package Ta;

import Nj.C1722s;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.shaders.MetalShaderAnimationManager$waitForAnimationToLaunch$2$result$1", f = "MetalShaderAnimationManager.kt", l = {BR.seekable}, m = "invokeSuspend")
public final class C extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1722s f21180b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(C1722s c1722s, Continuation continuation) {
        super(2, continuation);
        this.f21180b = c1722s;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C(this.f21180b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f21179a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            this.f21179a = 1;
            if (this.f21180b.O(this) == aVar) {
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
