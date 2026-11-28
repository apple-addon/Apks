package M5;

import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.work.ListenableFutureKt$launchFuture$1$2", f = "ListenableFuture.kt", l = {42}, m = "invokeSuspend")
public final class p extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f12278b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f12279c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ T1.c.a<Object> f12280d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public p(p308oi.p<? super Nj.G, ? super Continuation<Object>, ? extends Object> pVar, T1.c.a<Object> aVar, Continuation<? super p> continuation) {
        super(2, continuation);
        this.f12279c = (p150gi.i) pVar;
        this.f12280d = aVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [gi.i, oi.p] */
    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        p pVar = new p(this.f12279c, this.f12280d, continuation);
        pVar.f12278b = obj;
        return pVar;
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((p) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [gi.i, oi.p] */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f12277a;
        T1.c.a<Object> aVar2 = this.f12280d;
        try {
            if (i10 == 0) {
                p020ai.r.b(obj);
                Nj.G g10 = (Nj.G) this.f12278b;
                ?? r10 = this.f12279c;
                this.f12277a = 1;
                obj = r10.invoke(g10, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            aVar2.a(obj);
        } catch (CancellationException unused) {
            aVar2.b();
        } catch (Throwable th2) {
            aVar2.c(th2);
        }
        return Unit.f62964a;
    }
}
