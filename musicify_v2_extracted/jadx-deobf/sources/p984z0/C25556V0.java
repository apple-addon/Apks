package p984z0;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: z0.V0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.runtime.Recomposer$join$2", m24904f = "Recomposer.kt", m24905l = {}, m24906m = "invokeSuspend", m24907v = 1)
public final class C25556V0 extends AbstractC18781i implements InterfaceC21237p<C25554U0.d, Continuation<? super Boolean>, Object> {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f87863a;

    public C25556V0() {
        throw null;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C25556V0 c25556v0 = new C25556V0(2, continuation);
        c25556v0.f87863a = obj;
        return c25556v0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(C25554U0.d dVar, Continuation<? super Boolean> continuation) {
        return ((C25556V0) create(dVar, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        return Boolean.valueOf(((C25554U0.d) this.f87863a) == C25554U0.d.ShutDown);
    }
}
