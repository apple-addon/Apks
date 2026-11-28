package androidx.lifecycle;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4130u0;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: androidx.lifecycle.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.lifecycle.LifecycleCoroutineScopeImpl$register$1", m24904f = "Lifecycle.kt", m24905l = {}, m24906m = "invokeSuspend", m24907v = 1)
public final class C9189w extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f32060a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9190x f32061b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9189w(C9190x c9190x, Continuation<? super C9189w> continuation) {
        super(2, continuation);
        this.f32061b = c9190x;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C9189w c9189w = new C9189w(this.f32061b, continuation);
        c9189w.f32060a = obj;
        return c9189w;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C9189w) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f32060a;
        C9190x c9190x = this.f32061b;
        AbstractC9187u abstractC9187u = c9190x.f32062a;
        if (abstractC9187u.mo12770b().compareTo(AbstractC9187u.b.INITIALIZED) >= 0) {
            abstractC9187u.mo12769a(c9190x);
        } else {
            C4130u0.m6261e(interfaceC4052G.getCoroutineContext(), null);
        }
        return Unit.f64582a;
    }
}
