package p195j3;

import Nj.G;
import Nj.S0;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.glance.session.SessionWorkerKt$runSession$6$1", f = "SessionWorker.kt", l = {BR.isSelected}, m = "invokeSuspend", v = 1)
public final class z extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C5088h f60154b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(C5088h c5088h, Continuation<? super z> continuation) {
        super(2, continuation);
        this.f60154b = c5088h;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new z(this.f60154b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((z) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f60153a;
        if (i10 == 0) {
            r.b(obj);
            this.f60153a = 1;
            C5088h c5088h = this.f60154b;
            c5088h.getClass();
            if (S0.d(c5088h.f60069d, new C5087g(c5088h, null), this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        return Unit.f62964a;
    }
}
