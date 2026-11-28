package Nj;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: Nj.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "kotlinx.coroutines.InterruptibleKt$runInterruptible$2", f = "Interruptible.kt", l = {}, m = "invokeSuspend")
public final class C1716o0 extends p150gi.i implements p308oi.p<G, Continuation<Object>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f13647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Z5.d f13648b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1716o0(Z5.d dVar, Continuation continuation) {
        super(2, continuation);
        this.f13648b = dVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C1716o0 c1716o0 = new C1716o0(this.f13648b, continuation);
        c1716o0.f13647a = obj;
        return c1716o0;
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<Object> continuation) {
        return ((C1716o0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i10;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        p108ei.e coroutineContext = ((G) this.f13647a).getCoroutineContext();
        Z5.d dVar = this.f13648b;
        try {
            P0 p8 = new P0();
            p8.f13578f = C1727u0.l(C1727u0.k(coroutineContext), p8);
            do {
                atomicIntegerFieldUpdater = P0.f13576g;
                i10 = atomicIntegerFieldUpdater.get(p8);
                if (i10 != 0) {
                    if (i10 == 2 || i10 == 3) {
                        break;
                        break;
                    }
                    P0.l(i10);
                    throw null;
                }
            } while (!atomicIntegerFieldUpdater.compareAndSet(p8, i10, 0));
            try {
                return dVar.invoke();
            } finally {
                p8.k();
            }
        } catch (InterruptedException e10) {
            throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e10);
        }
    }
}
