package p402T4;

import ai.C8541r;
import androidx.paging.AbstractC9309b0;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p095E7.C1016m;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: T4.a0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.paging.Pager$flow$2", m24904f = "Pager.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C6308a0 extends AbstractC18781i implements InterfaceC21233l<Continuation<? super AbstractC9309b0<Object, Object>>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C1016m f21188a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6308a0(C1016m c1016m, Continuation continuation) {
        super(1, continuation);
        this.f21188a = c1016m;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C6308a0(this.f21188a, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super AbstractC9309b0<Object, Object>> continuation) {
        return ((C6308a0) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        return this.f21188a.invoke();
    }
}
