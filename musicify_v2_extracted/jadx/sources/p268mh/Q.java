package p268mh;

import Nj.G;
import android.renderscript.Allocation;
import android.renderscript.ScriptIntrinsicBlur;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@e(c = "dev.chrisbanes.haze.RenderScriptBlurEffect$updateSurface$2$2$1", f = "RenderScriptBlurEffect.kt", l = {}, m = "invokeSuspend")
public final class Q extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ U f65531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f65532b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q(U u9, float f10, Continuation<? super Q> continuation) {
        super(2, continuation);
        this.f65531a = u9;
        this.f65532b = f10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new Q(this.f65531a, this.f65532b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((Q) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        r.b(obj);
        U u9 = this.f65531a;
        if (!u9.f65541h) {
            float f10 = this.f65532b;
            if (f10 > 25.0f) {
                f10 = 25.0f;
            }
            ScriptIntrinsicBlur scriptIntrinsicBlur = u9.f65536c;
            scriptIntrinsicBlur.setRadius(f10);
            Allocation allocation = u9.f65538e;
            scriptIntrinsicBlur.forEach(allocation);
            if (!u9.f65541h) {
                allocation.copyTo(u9.f65539f);
            }
        }
        return Unit.f62964a;
    }
}
