package p506z0;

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
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.runtime.SnapshotStateKt__ProduceStateKt$produceState$5$1", f = "ProduceState.kt", l = {BR.isActivated}, m = "invokeSuspend", v = 1)
public final class y1 extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f86218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f86219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p<M0<Object>, Continuation<? super Unit>, Object> f86220c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Object> f86221d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public y1(p<? super M0<Object>, ? super Continuation<? super Unit>, ? extends Object> pVar, InterfaceC7000t0<Object> interfaceC7000t0, Continuation<? super y1> continuation) {
        super(2, continuation);
        this.f86220c = pVar;
        this.f86221d = interfaceC7000t0;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        y1 y1Var = new y1(this.f86220c, this.f86221d, continuation);
        y1Var.f86219b = obj;
        return y1Var;
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((y1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f86218a;
        if (i10 == 0) {
            r.b(obj);
            N0 n10 = new N0(this.f86221d, ((G) this.f86219b).getCoroutineContext());
            this.f86218a = 1;
            if (this.f86220c.invoke(n10, this) == aVar) {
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
