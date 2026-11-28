package p292Nj;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p523Z5.C8217d;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Nj.o0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC18777e(m24903c = "kotlinx.coroutines.InterruptibleKt$runInterruptible$2", m24904f = "Interruptible.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C4118o0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<Object>, Object> {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f13821a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C8217d f13822b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4118o0(C8217d c8217d, Continuation continuation) {
        super(2, continuation);
        this.f13822b = c8217d;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C4118o0 c4118o0 = new C4118o0(this.f13822b, continuation);
        c4118o0.f13821a = obj;
        return c4118o0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<Object> continuation) {
        return ((C4118o0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws Throwable {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i10;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        InterfaceC18310e coroutineContext = ((InterfaceC4052G) this.f13821a).getCoroutineContext();
        C8217d c8217d = this.f13822b;
        try {
            C4071P0 c4071p0 = new C4071P0();
            c4071p0.f13752f = C4130u0.m6268l(C4130u0.m6267k(coroutineContext), c4071p0);
            do {
                atomicIntegerFieldUpdater = C4071P0.f13750g;
                i10 = atomicIntegerFieldUpdater.get(c4071p0);
                if (i10 != 0) {
                    if (i10 == 2 || i10 == 3) {
                        break;
                        break;
                    }
                    C4071P0.m6174l(i10);
                    throw null;
                }
            } while (!atomicIntegerFieldUpdater.compareAndSet(c4071p0, i10, 0));
            try {
                return c8217d.invoke();
            } finally {
                c4071p0.m6175k();
            }
        } catch (InterruptedException e10) {
            throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e10);
        }
    }
}
