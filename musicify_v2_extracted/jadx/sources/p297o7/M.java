package p297o7;

import Nj.G;
import Qj.o0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.collection.mediaapi.controller.PlaylistHeaderEditTextHelper$typingFinishedOrPaused$1$1", f = "PlaylistHeaderEditTextHelper.kt", l = {40}, m = "invokeSuspend")
public final class M extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f66899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ N f66900b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M(N n10, Continuation<? super M> continuation) {
        super(2, continuation);
        this.f66900b = n10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new M(this.f66900b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((M) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        Object objEmit;
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f66899a;
        if (i10 == 0) {
            r.b(obj);
            N n10 = this.f66900b;
            String str = n10.f66905e;
            if (str == null) {
                str = "";
            }
            this.f66899a = 1;
            o0 o0Var = n10.f66903c;
            if (o0Var == null || (objEmit = o0Var.emit(str, this)) != aVar) {
                objEmit = Unit.f62964a;
            }
            if (objEmit == aVar) {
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
