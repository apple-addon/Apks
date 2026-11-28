package p402T4;

import ai.C8541r;
import androidx.paging.AbstractC9309b0;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: T4.w0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.paging.SuspendingPagingSourceFactory$create$2", m24904f = "SuspendingPagingSourceFactory.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C6352w0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super AbstractC9309b0<Object, Object>>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C6354x0<Object, Object> f21398a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6352w0(C6354x0<Object, Object> c6354x0, Continuation<? super C6352w0> continuation) {
        super(2, continuation);
        this.f21398a = c6354x0;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C6352w0(this.f21398a, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super AbstractC9309b0<Object, Object>> continuation) {
        return ((C6352w0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        return this.f21398a.f21401b.invoke();
    }
}
