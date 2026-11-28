package p331q0;

import Nj.G;
import Q.j;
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
@e(c = "androidx.compose.material.DefaultFloatingActionButtonElevation$elevation$2$1$1$1", f = "FloatingActionButton.kt", l = {BR.nrPlayShareParticipantsText}, m = "invokeSuspend", v = 1)
public final class D extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f68937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ X f68938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f68939c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(X x10, j jVar, Continuation<? super D> continuation) {
        super(2, continuation);
        this.f68938b = x10;
        this.f68939c = jVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new D(this.f68938b, this.f68939c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((D) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f68937a;
        if (i10 == 0) {
            r.b(obj);
            this.f68937a = 1;
            if (this.f68938b.a(this.f68939c, this) == aVar) {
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
