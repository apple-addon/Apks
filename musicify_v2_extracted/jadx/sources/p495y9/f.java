package p495y9;

import Nj.G;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.retrofit.LoggingInterceptor$handleMachineProvisioning$anisetteSignature$1", f = "MediaApiOkHttp.kt", l = {BR.hideDescription}, m = "invokeSuspend")
public final class f extends i implements p<G, Continuation<? super d.a>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f85112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f85113b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(d dVar, Continuation<? super f> continuation) {
        super(2, continuation);
        this.f85113b = dVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new f(this.f85113b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super d.a> continuation) {
        return ((f) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f85112a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            return obj;
        }
        r.b(obj);
        this.f85112a = 1;
        Object objB = this.f85113b.b(this);
        return objB == aVar ? aVar : objB;
    }
}
